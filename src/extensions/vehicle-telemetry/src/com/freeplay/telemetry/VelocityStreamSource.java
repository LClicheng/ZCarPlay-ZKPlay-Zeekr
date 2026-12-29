package com.freeplay.telemetry;

import android.content.Context;
import android.os.SystemClock;
import com.shilapi.xcertplay.transport.VehicleGear;
import com.shilapi.xcertplay.transport.VehicleSpeedReading;
import com.shilapi.xcertplay.transport.VehicleSpeedSample;
import com.shilapi.xcertplay.transport.VehicleSpeedSource;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/**
 * 供宿主 ZeekrWheelSpeed / VehicleSpeedLocationProvider 消费的 CarPlay 轮速与档位数据源。
 * 以 10Hz 轮询车速、1Hz 轮询档位，打包为 VehicleSpeedReading 供宿主编码为 $PASCD 发送给 iPhone。
 */
public final class VelocityStreamSource implements VehicleSpeedSource {
    private static final long POLL_INTERVAL_MS = 100L;
    private static final long LATEST_STALE_MS = 2_000L;
    private static final int GEAR_EVERY_READS = 10;
    private static final int MAX_BUFFERED_SAMPLES = 40;

    private final Context appContext;
    private final TelemetryHubController controller;
    private final TelemetryAggregator reader;
    private final LongSupplier clockMs;

    private final ArrayList<VehicleSpeedSample> samples = new ArrayList<>();
    private ScheduledExecutorService executor;
    private AutoCloseable lease;
    private boolean startedReaderDirectly;
    private volatile VehicleGear currentGear;
    private int pollTick;
    private int sessionGen;
    private volatile int speedReads;
    private volatile Double latestMps;
    private volatile long latestSampleAtMs;
    private volatile boolean running;

    public VelocityStreamSource(
            Context context,
            TelemetryHubController controller,
            TelemetryAggregator reader,
            LongSupplier clockMs) {
        Context app = context != null ? context.getApplicationContext() : null;
        this.appContext = app != null ? app : context;
        this.controller = controller;
        this.reader = Objects.requireNonNull(reader, "reader 不能为空");
        this.clockMs = clockMs != null ? clockMs : SystemClock::elapsedRealtime;
    }

    @Override
    public synchronized void start() {
        if (running) {
            return;
        }
        running = true;
        final int myGen = ++sessionGen;
        pollTick = 0;
        currentGear = null;
        latestMps = null;
        latestSampleAtMs = 0L;
        samples.clear();
        try {
            if (controller != null && appContext != null) {
                lease = controller.acquire(appContext, false);
            } else if (appContext != null) {
                reader.fpActivateChannels(appContext);
                startedReaderDirectly = true;
            }
            executor = Executors.newSingleThreadScheduledExecutor(r -> {
                Thread t = new Thread(r, "freeplay-wheelspeed");
                t.setDaemon(true);
                return t;
            });
            executor.scheduleWithFixedDelay(() -> fpTickSampleSafe(myGen), 0L, POLL_INTERVAL_MS, TimeUnit.MILLISECONDS);
        } catch (Throwable t) {
            // 启动异常时彻底回收租约、后端和线程池，防止线程与连接泄露
            running = false;
            ScheduledExecutorService exec = executor;
            executor = null;
            if (exec != null) {
                exec.shutdownNow();
            }
            AutoCloseable activeLease = lease;
            lease = null;
            if (activeLease != null) {
                try {
                    activeLease.close();
                } catch (Throwable ignored) {
                }
            }
            if (startedReaderDirectly) {
                startedReaderDirectly = false;
                reader.fpDeactivateChannels();
            }
            throw t;
        }
    }

    @Override
    public synchronized void stop() {
        if (!running) {
            return;
        }
        running = false;
        sessionGen++;
        ScheduledExecutorService exec = executor;
        executor = null;
        if (exec != null) {
            exec.shutdownNow();
        }
        AutoCloseable activeLease = lease;
        lease = null;
        if (activeLease != null) {
            try {
                activeLease.close();
            } catch (Throwable ignored) {
            }
        }
        if (startedReaderDirectly) {
            startedReaderDirectly = false;
            reader.fpDeactivateChannels();
        }
        samples.clear();
        currentGear = null;
        latestMps = null;
        latestSampleAtMs = 0L;
    }

    @Override
    public synchronized VehicleSpeedReading drain() {
        if (samples.isEmpty()) {
            return null;
        }
        VehicleGear gear = currentGear != null ? currentGear : VehicleGear.DRIVE;
        List<VehicleSpeedSample> copy = new ArrayList<>(samples);
        samples.clear();
        return new VehicleSpeedReading(gear, copy);
    }

    @Override
    public Double latest() {
        if (!running) {
            return null;
        }
        Double spd = latestMps;
        long ts = latestSampleAtMs;
        if (spd == null || ts <= 0L) {
            return null;
        }
        long age = clockMs.getAsLong() - ts;
        return (age >= 0L && age <= LATEST_STALE_MS) ? spd : null;
    }

    @Override
    public synchronized int pendingSampleCount() {
        return samples.size();
    }

    @Override
    public String status() {
        Double speed = latestMps;
        String speedText = speed != null
                ? String.format(Locale.US, "%.1fkm/h", speed * 3.6d)
                : "none";
        VehicleGear gear = currentGear;
        String gearText = gear != null ? String.valueOf(gear.getLetter()) : "D(default)";
        return "running=" + running
                + " reads=" + speedReads
                + " last=" + speedText
                + " gear=" + gearText
                + " [" + reader.fpFormatSummary() + "]";
    }

    /** 供单测同步触发一次采样。 */
    public void fpTickSampleForTest() {
        int curGen;
        synchronized (this) {
            curGen = sessionGen;
        }
        fpTickSampleSafe(curGen);
    }

    private void fpTickSampleSafe(int expectedGen) {
        boolean queryGear;
        synchronized (this) {
            if (!running || sessionGen != expectedGen) {
                return;
            }
            queryGear = (pollTick % GEAR_EVERY_READS == 0);
            pollTick++;
        }
        try {
            if (queryGear) {
                VehicleGear gear = reader.fpQueryGear();
                if (gear != null) {
                    synchronized (this) {
                        if (running && sessionGen == expectedGen) {
                            currentGear = gear;
                        }
                    }
                }
            }

            Float speedMps = reader.fpSampleVelocityMps();
            if (speedMps != null) {
                long now = clockMs.getAsLong();
                double mps = speedMps.doubleValue();
                boolean accepted;
                synchronized (this) {
                    if (!running || sessionGen != expectedGen) {
                        return;
                    }
                    if (samples.size() >= MAX_BUFFERED_SAMPLES) {
                        samples.remove(0);
                    }
                    samples.add(new VehicleSpeedSample(now, mps));
                    latestMps = mps;
                    latestSampleAtMs = now;
                    speedReads++;
                    accepted = true;
                }
                if (accepted && controller != null) {
                    controller.fpForwardVelocity(speedMps);
                }
            }
        } catch (Throwable ignored) {
        }
    }
}
