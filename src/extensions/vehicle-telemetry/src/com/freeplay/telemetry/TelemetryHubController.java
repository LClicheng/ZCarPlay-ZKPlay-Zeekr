package com.freeplay.telemetry;

import android.content.Context;
import android.os.SystemClock;
import com.zcplay.plugin.sdk.VehiclePanelViewHandle;
import com.zcplay.plugin.sdk.VehicleReadingSnapshot;
import com.zcplay.plugin.sdk.VehicleTelemetryController;
import java.util.Collections;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.LongSupplier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/**
 * VehicleTelemetryController 核心实现。
 * 管理引用计数租约、慢速车况快照轮询（1Hz）、高速轮速广播（10Hz）与 CarPlay 轮速源创建。
 */
public final class TelemetryHubController implements VehicleTelemetryController {
    private static final long SNAPSHOT_POLL_MS = 1000L;
    private static final long SPEED_POLL_MS = 100L;
    private static final long SPEED_REPLAY_FRESH_MS = 2000L;

    private final TelemetryAggregator reader;
    private final LongSupplier clockMs;

    private final Object lifecycleLock = new Object();
    private volatile int totalLeases;
    private volatile int speedLeases;
    private boolean channelsActivatedWithContext;
    private ScheduledExecutorService executor;
    private ScheduledFuture<?> snapshotTask;
    private ScheduledFuture<?> speedTask;

    private final CopyOnWriteArrayList<Function1<? super VehicleReadingSnapshot, Unit>> snapshotListeners =
            new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<Function1<? super Float, Unit>> speedListeners =
            new CopyOnWriteArrayList<>();
    private final Set<VelocityStreamSource> activeWheelSources =
            Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));

    private volatile Float latestSpeedMps;
    private volatile long latestSpeedAtMs;
    private volatile long snapshotReads;
    private volatile long speedReads;

    public TelemetryHubController() {
        this(TelemetryAggregator.fpCreatePipeline(SystemClock::elapsedRealtime), SystemClock::elapsedRealtime);
    }

    public TelemetryHubController(TelemetryAggregator reader, LongSupplier clockMs) {
        this.reader = Objects.requireNonNull(reader, "reader 不能为空");
        this.clockMs = clockMs != null ? clockMs : SystemClock::elapsedRealtime;
    }

    @Override
    public boolean isVehicleServicePresent(Context context) {
        return reader.fpDetectAnyChannel(fpUnwrapContext(context));
    }

    @Override
    public AutoCloseable acquire(Context context, boolean speed) {
        Context appCtx = fpUnwrapContext(context);
        synchronized (lifecycleLock) {
            boolean firstLease = (totalLeases == 0);
            totalLeases++;
            if (speed) {
                speedLeases++;
            }
            try {
                if (firstLease || (!channelsActivatedWithContext && appCtx != null)) {
                    reader.fpActivateChannels(appCtx);
                    if (appCtx != null) {
                        channelsActivatedWithContext = true;
                    }
                }
                if (firstLease) {
                    fpEnsureSchedulerLocked();
                    snapshotTask = executor.scheduleWithFixedDelay(
                            this::fpRunTelemetryTick, 0L, SNAPSHOT_POLL_MS, TimeUnit.MILLISECONDS);
                }
                if (speed && speedTask == null) {
                    fpEnsureSchedulerLocked();
                    speedTask = executor.scheduleWithFixedDelay(
                            this::fpRunVelocityTick, 0L, SPEED_POLL_MS, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable t) {
                // 启动失败时完整回滚租约与线程，避免引用计数与后台线程泄露
                totalLeases = Math.max(0, totalLeases - 1);
                if (speed) {
                    speedLeases = Math.max(0, speedLeases - 1);
                }
                if (speedLeases == 0 && speedTask != null) {
                    speedTask.cancel(false);
                    speedTask = null;
                }
                if (totalLeases == 0) {
                    channelsActivatedWithContext = false;
                    fpCancelTasksLocked();
                    reader.fpDeactivateChannels();
                }
                throw t;
            }
        }
        final AtomicBoolean closed = new AtomicBoolean(false);
        return () -> {
            if (closed.compareAndSet(false, true)) {
                fpDecrementLease(speed);
            }
        };
    }

    @Override
    public VehicleReadingSnapshot getLatestReading() {
        VehicleReadingSnapshot current = reader.fpCachedTelemetry();
        return current != null ? current : new VehicleReadingSnapshot();
    }

    @Override
    public Function0<Unit> observe(Function1<? super VehicleReadingSnapshot, Unit> listener) {
        if (listener == null) {
            return () -> Unit.INSTANCE;
        }
        snapshotListeners.add(listener);
        VehicleReadingSnapshot current = getLatestReading();
        if (current.getHasAnything()) {
            try {
                listener.invoke(current);
            } catch (Throwable ignored) {
            }
        }
        final AtomicBoolean removed = new AtomicBoolean(false);
        return () -> {
            if (removed.compareAndSet(false, true)) {
                snapshotListeners.remove(listener);
            }
            return Unit.INSTANCE;
        };
    }

    @Override
    public Function0<Unit> observeSpeed(Function1<? super Float, Unit> listener) {
        if (listener == null) {
            return () -> Unit.INSTANCE;
        }
        speedListeners.add(listener);
        Float speed = latestSpeedMps;
        long age = clockMs.getAsLong() - latestSpeedAtMs;
        if (speed != null && age >= 0L && age <= SPEED_REPLAY_FRESH_MS) {
            try {
                listener.invoke(speed);
            } catch (Throwable ignored) {
            }
        }
        final AtomicBoolean removed = new AtomicBoolean(false);
        return () -> {
            if (removed.compareAndSet(false, true)) {
                speedListeners.remove(listener);
            }
            return Unit.INSTANCE;
        };
    }

    @Override
    public Object createWheelSpeedSource(Context context) {
        VelocityStreamSource source = new VelocityStreamSource(context, this, reader, clockMs);
        activeWheelSources.add(source);
        return source;
    }

    @Override
    public VehiclePanelViewHandle createVehiclePanel(
            Context context, boolean darkMode, Function0<Unit> onCollapse) {
        Objects.requireNonNull(context, "createVehiclePanel 的 context 不能为空");
        return new CabinStatusPanel(context, darkMode, onCollapse);
    }

    @Override
    public String status() {
        Float spd = latestSpeedMps;
        String spdText = spd != null ? String.format(Locale.US, "%.1fkm/h", spd * 3.6f) : "none";
        return "leases=" + totalLeases
                + " speedLeases=" + speedLeases
                + " snapReads=" + snapshotReads
                + " speedReads=" + speedReads
                + " lastSpeed=" + spdText
                + " " + reader.fpFormatSummary();
    }

    /** 插件卸载时彻底释放后台线程、轮速源与监听集合。 */
    public void fpTeardown() {
        VelocityStreamSource[] snapshot;
        synchronized (activeWheelSources) {
            snapshot = activeWheelSources.toArray(new VelocityStreamSource[0]);
            activeWheelSources.clear();
        }
        for (VelocityStreamSource source : snapshot) {
            if (source != null) {
                try {
                    source.stop();
                } catch (Throwable ignored) {
                }
            }
        }
        synchronized (lifecycleLock) {
            totalLeases = 0;
            speedLeases = 0;
            channelsActivatedWithContext = false;
            latestSpeedMps = null;
            latestSpeedAtMs = 0L;
            fpCancelTasksLocked();
            reader.fpDeactivateChannels();
        }
        snapshotListeners.clear();
        speedListeners.clear();
    }

    private static Context fpUnwrapContext(Context context) {
        if (context == null) {
            return null;
        }
        Context app = context.getApplicationContext();
        return app != null ? app : context;
    }

    /** 当 CarPlay 轮速源独立采到车速时，同步共享给 observeSpeed 订阅者避免重复采样浪费。 */
    void fpForwardVelocity(float speedMps) {
        Float normalized = SignalCatalog.fpClampVelocityMps(speedMps);
        if (normalized == null) {
            return;
        }
        latestSpeedMps = normalized;
        latestSpeedAtMs = clockMs.getAsLong();
        speedReads++;
        fpBroadcastVelocity(normalized);
    }

    /** 供单测同步触发一次车况与车速采样。 */
    public void fpTriggerTelemetryForTest() {
        fpRunTelemetryTick();
    }

    public void fpTriggerVelocityForTest() {
        fpRunVelocityTick();
    }

    private void fpDecrementLease(boolean speed) {
        synchronized (lifecycleLock) {
            if (totalLeases > 0) {
                totalLeases--;
            }
            if (speed && speedLeases > 0) {
                speedLeases--;
            }
            if (speedLeases == 0 && speedTask != null) {
                speedTask.cancel(false);
                speedTask = null;
            }
            if (totalLeases == 0) {
                channelsActivatedWithContext = false;
                fpCancelTasksLocked();
                reader.fpDeactivateChannels();
            }
        }
    }

    private void fpEnsureSchedulerLocked() {
        if (executor == null || executor.isShutdown()) {
            executor = Executors.newSingleThreadScheduledExecutor(r -> {
                Thread t = new Thread(r, "freeplay-vehicle-telemetry");
                t.setDaemon(true);
                return t;
            });
        }
    }

    private void fpCancelTasksLocked() {
        if (snapshotTask != null) {
            snapshotTask.cancel(false);
            snapshotTask = null;
        }
        if (speedTask != null) {
            speedTask.cancel(false);
            speedTask = null;
        }
        if (executor != null) {
            executor.shutdownNow();
            executor = null;
        }
    }

    private void fpRunTelemetryTick() {
        try {
            VehicleReadingSnapshot snap = reader.fpCaptureTelemetry();
            if (snap != null && snap.getHasAnything()) {
                snapshotReads++;
                fpBroadcastTelemetry(snap);
            }
        } catch (Throwable ignored) {
        }
    }

    private void fpRunVelocityTick() {
        try {
            Float speedMps = reader.fpSampleVelocityMps();
            if (speedMps != null) {
                latestSpeedMps = speedMps;
                latestSpeedAtMs = clockMs.getAsLong();
                speedReads++;
                fpBroadcastVelocity(speedMps);
            }
        } catch (Throwable ignored) {
        }
    }

    private void fpBroadcastTelemetry(VehicleReadingSnapshot snapshot) {
        for (Function1<? super VehicleReadingSnapshot, Unit> listener : snapshotListeners) {
            try {
                listener.invoke(snapshot);
            } catch (Throwable ignored) {
            }
        }
    }

    private void fpBroadcastVelocity(float speedMps) {
        for (Function1<? super Float, Unit> listener : speedListeners) {
            try {
                listener.invoke(speedMps);
            } catch (Throwable ignored) {
            }
        }
    }
}
