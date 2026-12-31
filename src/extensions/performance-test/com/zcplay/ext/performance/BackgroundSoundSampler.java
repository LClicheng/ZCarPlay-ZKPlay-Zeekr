package com.zcplay.ext.performance;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.SystemClock;
import com.zcplay.plugin.sdk.VehicleTelemetryController;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B]\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\"\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f0\f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010*\u001a\u00020\nJ\u0018\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u001bH\u0016J\u0010\u0010/\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-H\u0016J\b\u00100\u001a\u00020\u000fH\u0002J\b\u00101\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0019*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\"\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010#R\u000e\u0010$\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010'\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010#R\u000e\u0010(\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010)\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010#¨\u00062"}, d2 = {"Lcom/zcplay/ext/performance/BackgroundSoundSampler;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Landroid/content/ServiceConnection;", "app", "Landroid/content/Context;", "vehicle", "Lcom/zcplay/plugin/sdk/VehicleTelemetryController;", "fractionalPedalsProvider", "Lkotlin/Function0;", "", "onPedals", "Lkotlin/Function3;", "", "", "", "onSignal", "Lkotlin/Function1;", "Lcom/zcplay/ext/performance/DriveSnapshot;", "<init>", "(Landroid/content/Context;Lcom/zcplay/plugin/sdk/VehicleTelemetryController;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "exec", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "service", "Landroid/os/IBinder;", "lease", "bound", "tick", "", "thValid", "brValid", "lastBrake", "Ljava/lang/Double;", "lastBrakeTime", "lastGear", "Lcom/zcplay/ext/performance/GearState;", "prevSpeed", "prevSpeedAt", "estLonG", "start", "onServiceConnected", "name", "Landroid/content/ComponentName;", "binder", "onServiceDisconnected", "poll", "close", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class BackgroundSoundSampler implements AutoCloseable, ServiceConnection {
    private final Context app;
    private boolean bound;
    private boolean brValid;
    private final AtomicBoolean closed;
    private Double estLonG;
    private final ScheduledExecutorService exec;
    private final Function0<Boolean> fractionalPedalsProvider;
    private Double lastBrake;
    private long lastBrakeTime;
    private GearState lastGear;
    private AutoCloseable lease;
    private final Function3<Long, Double, Double, Unit> onPedals;
    private final Function1<DriveSnapshot, Unit> onSignal;
    private Double prevSpeed;
    private double prevSpeedAt;
    private volatile IBinder service;
    private final PerfSamplerThrottle throttle = new PerfSamplerThrottle();
    private boolean thValid;
    private int tick;
    private final VehicleTelemetryController vehicle;

    public BackgroundSoundSampler(Context context, VehicleTelemetryController vehicleTelemetryController, Function0<Boolean> function0, Function3<? super Long, ? super Double, ? super Double, Unit> function3, Function1<? super DriveSnapshot, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "app");
        Intrinsics.checkNotNullParameter(vehicleTelemetryController, "vehicle");
        Intrinsics.checkNotNullParameter(function0, "fractionalPedalsProvider");
        Intrinsics.checkNotNullParameter(function3, "onPedals");
        Intrinsics.checkNotNullParameter(function1, "onSignal");
        this.app = context;
        this.vehicle = vehicleTelemetryController;
        this.fractionalPedalsProvider = function0;
        this.onPedals = function3;
        this.onSignal = function1;
        this.closed = new AtomicBoolean();
        this.exec = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.zcplay.ext.performance.BackgroundSoundSampler$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return BackgroundSoundSampler.exec$lambda$1(runnable);
            }
        });
        this.lastBrakeTime = -1L;
        this.lastGear = GearState.UNKNOWN;
    }

    public static final Thread exec$lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "zkperf-bgsound");
        thread.setDaemon(true);
        return thread;
    }

    public final boolean start() {
        Object obj;
        Object obj2;
        Unit unit;
        if (!this.closed.get()) {
            VehicleTelemetryController vehicleTelemetryControllerFpOpWheels = SamplingKt.fpOpWheels();
            VehicleTelemetryController vehicleTelemetryController = this.vehicle;
            if (vehicleTelemetryControllerFpOpWheels == vehicleTelemetryController && vehicleTelemetryController.isVehicleServicePresent(this.app)) {
                try {
                    Result.Companion companion = Result.Companion;
                    BackgroundSoundSampler backgroundSoundSampler = this;
                    obj = Result.constructor-impl(this.vehicle.acquire(this.app, false));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                this.lease = (AutoCloseable) obj;
                try {
                    Result.Companion companion3 = Result.Companion;
                    BackgroundSoundSampler backgroundSoundSampler2 = this;
                    obj2 = Result.constructor-impl(Boolean.valueOf(this.app.bindService(new Intent().setComponent(new ComponentName(TrackSensor.PACKAGE, TrackSensor.SERVICE_CLASS)), this, 1)));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = false;
                }
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                this.bound = zBooleanValue;
                if (!zBooleanValue) {
                    try {
                        Result.Companion companion5 = Result.Companion;
                        BackgroundSoundSampler backgroundSoundSampler3 = this;
                        AutoCloseable autoCloseable = this.lease;
                        if (autoCloseable != null) {
                            autoCloseable.close();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.constructor-impl(unit);
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                    this.lease = null;
                    return false;
                }
                this.exec.scheduleWithFixedDelay(new Runnable() { // from class: com.zcplay.ext.performance.BackgroundSoundSampler$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        BackgroundSoundSampler.start$lambda$6(this.f$0);
                    }
                }, 0L, 15L, TimeUnit.MILLISECONDS);
                return true;
            }
        }
        return false;
    }

    public static final void start$lambda$6(BackgroundSoundSampler backgroundSoundSampler) {
        if (backgroundSoundSampler.closed.get()) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            backgroundSoundSampler.poll();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder binder) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(binder, "binder");
        if (this.closed.get()) {
            return;
        }
        this.service = binder;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.service = null;
        this.throttle.reset();
        if (this.closed.get()) {
            return;
        }
        this.exec.schedule(new Runnable() { // from class: com.zcplay.ext.performance.BackgroundSoundSampler$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                BackgroundSoundSampler.onServiceDisconnected$lambda$9(this.f$0);
            }
        }, 600L, TimeUnit.MILLISECONDS);
    }

    public static final void onServiceDisconnected$lambda$9(BackgroundSoundSampler backgroundSoundSampler) {
        Object obj;
        if (backgroundSoundSampler.closed.get() || backgroundSoundSampler.service != null) {
            return;
        }
        if (backgroundSoundSampler.bound) {
            try {
                Result.Companion companion = Result.Companion;
                backgroundSoundSampler.app.unbindService(backgroundSoundSampler);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        try {
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(Boolean.valueOf(backgroundSoundSampler.app.bindService(new Intent().setComponent(new ComponentName(TrackSensor.PACKAGE, TrackSensor.SERVICE_CLASS)), backgroundSoundSampler, 1)));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        backgroundSoundSampler.bound = ((Boolean) obj).booleanValue();
    }

    private final void poll() {
        Float f;
        GearState gearStateFpUnpackShift;
        IBinder iBinder = this.service;
        if (iBinder == null) {
            return;
        }
        double dFpOpNowSeconds = SamplingKt.fpOpNowSeconds();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int pollAction = this.throttle.pollAction(jElapsedRealtime, this.lastGear == GearState.PARK, this.prevSpeed);
        if (pollAction == PerfSamplerThrottle.ACTION_SKIP) {
            return;
        }
        int i;
        if (pollAction == PerfSamplerThrottle.ACTION_WAKE_FULL) {
            i = 0;
            this.tick = 1;
        } else {
            i = this.tick;
            this.tick = i + 1;
        }
        boolean zBooleanValue = ((Boolean) this.fractionalPedalsProvider.invoke()).booleanValue();
        Float f2 = TrackSensor.INSTANCE.read(iBinder, TrackSensor.THROTTLE);
        Double dValueOf = f2 != null ? Double.valueOf(f2.floatValue()) : null;
        Double dFpCanonPedalPercent = SamplingKt.fpCanonPedalPercent(dValueOf, zBooleanValue);
        if (dValueOf != null && !Intrinsics.areEqual(dValueOf, 1.0d) && dFpCanonPedalPercent != null) {
            this.thValid = true;
        }
        if (!this.thValid) {
            dFpCanonPedalPercent = null;
        }
        this.throttle.recordThrottle(dFpCanonPedalPercent);
        if (!this.closed.get()) {
            Function3<Long, Double, Double, Unit> function3 = this.onPedals;
            Long lValueOf = Long.valueOf(jElapsedRealtime);
            Double d = this.lastBrake;
            long j = jElapsedRealtime - this.lastBrakeTime;
            if (0 > j || j >= 101) {
                d = null;
            }
            function3.invoke(lValueOf, dFpCanonPedalPercent, d);
        }
        if (i % 2 == 0 && (f = TrackSensor.INSTANCE.read(iBinder, TrackSensor.SPEED)) != null) {
            Double dValueOf2 = Double.valueOf(f.floatValue());
            double dDoubleValue = dValueOf2.doubleValue();
            if (0.0d > dDoubleValue || dDoubleValue > 90.0d) {
                dValueOf2 = null;
            }
            if (dValueOf2 != null) {
                Double d2 = dFpCanonPedalPercent;
                double dDoubleValue2 = dValueOf2.doubleValue();
                Float f3 = TrackSensor.INSTANCE.read(iBinder, TrackSensor.BRAKE);
                Double dValueOf3 = f3 != null ? Double.valueOf(f3.floatValue()) : null;
                Double dFpCanonPedalPercent2 = SamplingKt.fpCanonPedalPercent(dValueOf3, zBooleanValue);
                if (dValueOf3 != null && !Intrinsics.areEqual(dValueOf3, 1.0d) && dFpCanonPedalPercent2 != null) {
                    this.brValid = true;
                }
                if (!this.brValid) {
                    dFpCanonPedalPercent2 = null;
                }
                this.lastBrake = dFpCanonPedalPercent2;
                this.lastBrakeTime = jElapsedRealtime;
                if (i % 12 == 0 && (gearStateFpUnpackShift = TrackSensor.INSTANCE.fpUnpackShift(TrackSensor.INSTANCE.readEvent(iBinder, TrackSensor.GEAR))) != GearState.UNKNOWN) {
                    this.lastGear = gearStateFpUnpackShift;
                }
                Double d3 = this.prevSpeed;
                if (d3 != null && dFpOpNowSeconds - this.prevSpeedAt >= 0.06d) {
                    Double dValueOf4 = Double.valueOf(((dDoubleValue2 - d3.doubleValue()) / (dFpOpNowSeconds - this.prevSpeedAt)) / 9.80665d);
                    if (Math.abs(dValueOf4.doubleValue()) >= 3.0d) {
                        dValueOf4 = null;
                    }
                    this.estLonG = dValueOf4;
                    this.prevSpeed = dValueOf2;
                    this.prevSpeedAt = dFpOpNowSeconds;
                } else if (d3 == null) {
                    this.prevSpeed = dValueOf2;
                    this.prevSpeedAt = dFpOpNowSeconds;
                }
                if (this.closed.get()) {
                    return;
                }
                this.onSignal.invoke(new DriveSnapshot(jElapsedRealtime, jElapsedRealtime, dDoubleValue2, d2, this.lastBrake, this.estLonG, this.lastGear));
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Unit unit;
        if (this.closed.compareAndSet(false, true)) {
            this.exec.shutdownNow();
            this.service = null;
            if (this.bound) {
                try {
                    Result.Companion companion = Result.Companion;
                    BackgroundSoundSampler backgroundSoundSampler = this;
                    this.app.unbindService(this);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            this.bound = false;
            try {
                Result.Companion companion3 = Result.Companion;
                BackgroundSoundSampler backgroundSoundSampler2 = this;
                AutoCloseable autoCloseable = this.lease;
                if (autoCloseable != null) {
                    autoCloseable.close();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            this.lease = null;
        }
    }
}
