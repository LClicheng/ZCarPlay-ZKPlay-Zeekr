package com.zcplay.ext.performance;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.VehicleReadingSnapshot;
import com.zcplay.plugin.sdk.VehicleTelemetryController;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Sampling.kt */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u00032\u00020\u0004Bk\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012\u0012\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0006\u0010J\u001a\u00020\u0010J\b\u0010K\u001a\u00020\fH\u0002J\b\u0010L\u001a\u00020\u0010H\u0002J\u0018\u0010M\u001a\u00020\u00102\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020(H\u0016J\u0010\u0010Q\u001a\u00020\u00102\u0006\u0010N\u001a\u00020OH\u0016J\u0010\u0010R\u001a\u00020\u00102\u0006\u0010S\u001a\u00020*H\u0016J\u0010\u0010T\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0016H\u0016J\u0010\u0010V\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0016H\u0016J$\u0010W\u001a\u00020\u00102\b\u0010U\u001a\u0004\u0018\u00010\u00162\u0006\u0010X\u001a\u00020;2\b\u0010\"\u001a\u0004\u0018\u00010YH\u0017J\b\u0010Z\u001a\u00020\u0010H\u0002J\b\u0010[\u001a\u00020\u0010H\u0002J\u0006\u0010\\\u001a\u00020\u0010J\u0006\u0010]\u001a\u00020\u0010J\u0014\u0010^\u001a\u0010\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020`\u0018\u00010_J\u0006\u0010a\u001a\u00020&J\u0006\u0010b\u001a\u00020cJ\b\u0010d\u001a\u00020\u0010H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n !*\u0004\u0018\u00010 0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\n !*\u0004\u0018\u00010 0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010#\u001a\n !*\u0004\u0018\u00010$0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00100\u001a\u00020&2\u0006\u0010/\u001a\u00020&@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0016\u00103\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010=\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0004\n\u0002\u0010>R\u000e\u0010?\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010A\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0004\n\u0002\u0010>R\u0012\u0010B\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0004\n\u0002\u0010>R\u0012\u0010C\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0004\n\u0002\u0010>R\u0012\u0010D\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0004\n\u0002\u0010>R\u000e\u0010E\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006e"}, d2 = {"Lcom/zcplay/ext/performance/TrackSession;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Landroid/content/ServiceConnection;", "Landroid/location/LocationListener;", "app", "Landroid/content/Context;", "vehicle", "Lcom/zcplay/plugin/sdk/VehicleTelemetryController;", "target", "Lcom/zcplay/ext/performance/Target;", "fractionalPedals", "", "onDriveSignal", "Lkotlin/Function1;", "Lcom/zcplay/ext/performance/DriveSnapshot;", "", "sound", "Lkotlin/Function0;", "Lcom/zcplay/ext/performance/EngineSoundPlayer;", "send", "Lkotlin/Function2;", "", "<init>", "(Landroid/content/Context;Lcom/zcplay/plugin/sdk/VehicleTelemetryController;Lcom/zcplay/ext/performance/Target;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "getTarget", "()Lcom/zcplay/ext/performance/Target;", "engine", "Lcom/zcplay/ext/performance/RaceEngine;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "speed", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "extras", "loc", "Landroid/location/LocationManager;", "created", "", "service", "Landroid/os/IBinder;", "position", "Landroid/location/Location;", "aux", "Lcom/zcplay/ext/performance/Reading;", "finishRequested", "markStartRequested", "value", "heartbeat", "getHeartbeat", "()D", "lease", "bound", "lastDispatch", "lastData", "lastSlow", "lastGearRead", "lastPoll", "extrasTick", "", "pedalTick", "temp", "Ljava/lang/Double;", "gear", "Lcom/zcplay/ext/performance/GearState;", "lastX", "lastY", "prevX", "prevY", "xLive", "yLive", "thValid", "brValid", "rebindScheduled", "open", "bindCarService", "scheduleRebind", "onServiceConnected", "name", "Landroid/content/ComponentName;", "binder", "onServiceDisconnected", "onLocationChanged", "location", "onProviderEnabled", "provider", "onProviderDisabled", "onStatusChanged", "status", "Landroid/os/Bundle;", "readExtras", "sample", "finish", "markStartLine", "capturedStageCandidate", "Lkotlin/Pair;", "Lcom/zcplay/ext/performance/GateLine;", "capturedDistanceM", "currentPhase", "Lcom/zcplay/ext/performance/Phase;", "close", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class TrackSession implements AutoCloseable, ServiceConnection, LocationListener {
    private final Context app;
    private volatile Reading aux;
    private boolean bound;
    private boolean brValid;
    private final AtomicBoolean closed;
    private final double created;
    private final RaceEngine engine;
    private final ScheduledExecutorService extras;
    private int extrasTick;
    private volatile boolean finishRequested;
    private final boolean fractionalPedals;
    private GearState gear;
    private volatile double heartbeat;
    private double lastData;
    private double lastDispatch;
    private double lastGearRead;
    private double lastPoll;
    private double lastSlow;
    private Double lastX;
    private Double lastY;
    private AutoCloseable lease;
    private final LocationManager loc;
    private volatile boolean markStartRequested;
    private final Function1<DriveSnapshot, Unit> onDriveSignal;
    private int pedalTick;
    private volatile Location position;
    private Double prevX;
    private Double prevY;
    private boolean rebindScheduled;
    private final Function2<String, Boolean, Unit> send;
    private volatile IBinder service;
    private final Function0<EngineSoundPlayer> sound;
    private final ScheduledExecutorService speed;
    private final Target target;
    private Double temp;
    private boolean thValid;
    private final VehicleTelemetryController vehicle;
    private boolean xLive;
    private boolean yLive;

    @Override // android.location.LocationListener
    public void onProviderEnabled(String provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // android.location.LocationListener
    @Deprecated(message = "Legacy Android")
    public void onStatusChanged(String provider, int status, Bundle extras) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TrackSession(Context context, VehicleTelemetryController vehicleTelemetryController, Target target, boolean z, Function1<? super DriveSnapshot, Unit> function1, Function0<EngineSoundPlayer> function0, Function2<? super String, ? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(context, "app");
        Intrinsics.checkNotNullParameter(vehicleTelemetryController, "vehicle");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(function0, "sound");
        Intrinsics.checkNotNullParameter(function2, "send");
        this.app = context;
        this.vehicle = vehicleTelemetryController;
        this.target = target;
        this.fractionalPedals = z;
        this.onDriveSignal = function1;
        this.sound = function0;
        this.send = function2;
        this.engine = new RaceEngine(target);
        this.closed = new AtomicBoolean();
        this.speed = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.zcplay.ext.performance.TrackSession$$ExternalSyntheticLambda3
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return TrackSession.speed$lambda$1(runnable);
            }
        });
        this.extras = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.zcplay.ext.performance.TrackSession$$ExternalSyntheticLambda4
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return TrackSession.extras$lambda$3(runnable);
            }
        });
        this.loc = (LocationManager) context.getSystemService(LocationManager.class);
        double dFpOpNowSeconds = SamplingKt.fpOpNowSeconds();
        this.created = dFpOpNowSeconds;
        this.aux = new Reading(0.0d, 0.0d, null, null, null, null, null, null, null, null, false, null, 4092, null);
        this.heartbeat = dFpOpNowSeconds;
        this.lastSlow = -5.0d;
        this.lastGearRead = -5.0d;
        this.lastPoll = -1.0d;
        this.gear = GearState.UNKNOWN;
    }

    public final Target getTarget() {
        return this.target;
    }

    public /* synthetic */ TrackSession(Context context, VehicleTelemetryController vehicleTelemetryController, Target target, boolean z, Function1 function1, AnonymousClass1 anonymousClass1, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, vehicleTelemetryController, target, z, (i & 16) != 0 ? null : function1, (i & 32) != 0 ? new Function0() { // from class: com.zcplay.ext.performance.TrackSession.1
            public final Void invoke() {
                return null;
            }
        } : anonymousClass1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread speed$lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "zkperf-speed");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread extras$lambda$3(Runnable runnable) {
        Thread thread = new Thread(runnable, "zkperf-extras");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: renamed from: fpFetchHeartbeat, reason: from getter */
    public final double getHeartbeat() {
        return this.heartbeat;
    }

    public final void open() {
        Object obj;
        LocationManager locationManager;
        VehicleTelemetryController vehicleTelemetryControllerFpOpWheels = SamplingKt.fpOpWheels();
        VehicleTelemetryController vehicleTelemetryController = this.vehicle;
        boolean z = true;
        if (vehicleTelemetryControllerFpOpWheels != vehicleTelemetryController) {
            throw new IllegalStateException(SamplingKt.wheelHint$default(false, 1, null).toString());
        }
        if (!vehicleTelemetryController.isVehicleServicePresent(this.app)) {
            throw new IllegalArgumentException("未找到车辆数据服务".toString());
        }
        this.lease = this.vehicle.acquire(this.app, false);
        boolean zFpWireAutoSvc = fpWireAutoSvc();
        this.bound = zFpWireAutoSvc;
        if (!zFpWireAutoSvc) {
            throw new IllegalStateException("车辆服务连接失败".toString());
        }
        try {
            Result.Companion companion = Result.Companion;
            TrackSession trackSession = this;
            if (this.app.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 && (locationManager = this.loc) != null && locationManager.isProviderEnabled("gps")) {
                this.loc.requestLocationUpdates("gps", 200L, 0.0f, this, Looper.getMainLooper());
            } else {
                z = false;
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (this.engine.getTarget().getEvent() == Event.LAP && !this.engine.getTarget().fpVerifyFreeStage() && !zBooleanValue) {
            throw new IllegalStateException("圈速模式需要开启 GPS 并授予精确定位".toString());
        }
        this.extras.scheduleWithFixedDelay(new Runnable() { // from class: com.zcplay.ext.performance.TrackSession$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TrackSession.open$lambda$10(this.f$0);
            }
        }, 10L, 15L, TimeUnit.MILLISECONDS);
        this.speed.scheduleWithFixedDelay(new Runnable() { // from class: com.zcplay.ext.performance.TrackSession$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                TrackSession.open$lambda$13(this.f$0);
            }
        }, 0L, 20L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void open$lambda$10(TrackSession trackSession) {
        if (trackSession.closed.get()) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            trackSession.fpScanExtras();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void open$lambda$13(TrackSession trackSession) {
        Object obj;
        if (trackSession.closed.get() || trackSession.engine.getTerminal()) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            trackSession.sample();
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            trackSession.engine.fail("读取信号异常，测试停止");
            trackSession.send.invoke(ResultsKt.fpToSlice(trackSession.engine), true);
        }
    }

    private final boolean fpWireAutoSvc() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            TrackSession trackSession = this;
            obj = Result.constructor-impl(Boolean.valueOf(this.app.bindService(new Intent().setComponent(new ComponentName(TrackSensor.PACKAGE, TrackSensor.SERVICE_CLASS)), this, 1)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    private final void fpQueueRebind() {
        if (this.closed.get() || this.rebindScheduled) {
            return;
        }
        this.rebindScheduled = true;
        this.extras.schedule(new Runnable() { // from class: com.zcplay.ext.performance.TrackSession$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                TrackSession.scheduleRebind$lambda$16(this.f$0);
            }
        }, 500L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleRebind$lambda$16(TrackSession trackSession) {
        trackSession.rebindScheduled = false;
        if (trackSession.closed.get() || trackSession.service != null) {
            return;
        }
        if (trackSession.bound) {
            try {
                Result.Companion companion = Result.Companion;
                trackSession.app.unbindService(trackSession);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        trackSession.bound = trackSession.fpWireAutoSvc();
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
        fpQueueRebind();
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.position = new Location(location);
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.position = null;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:132:0x020e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0188  */
    private final void fpScanExtras() {
        Double d;
        Double dValueOf;
        Double dValueOf2;
        Float batteryPercent;
        IBinder iBinder = this.service;
        if (iBinder == null) {
            return;
        }
        double dFpOpNowSeconds = SamplingKt.fpOpNowSeconds();
        EngineSoundPlayer engineSoundPlayer = (EngineSoundPlayer) this.sound.invoke();
        int i = this.pedalTick;
        this.pedalTick = i + 1;
        boolean z = i % 3 == 0;
        if (z || engineSoundPlayer != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Double extras$read = readExtras$read(this, iBinder, TrackSensor.THROTTLE);
            Double dFpCanonPedalPercent = SamplingKt.fpCanonPedalPercent(extras$read, this.fractionalPedals);
            if (extras$read != null && !Intrinsics.areEqual(extras$read, 1.0d) && dFpCanonPedalPercent != null) {
                this.thValid = true;
            }
            if (!z) {
                if (this.closed.get() || engineSoundPlayer == null) {
                    return;
                }
                if (!this.thValid) {
                    dFpCanonPedalPercent = null;
                }
                engineSoundPlayer.fpPatchPedals(jElapsedRealtime, dFpCanonPedalPercent, dFpOpNowSeconds - this.aux.getT() < 0.1d ? this.aux.fpFetchBrake() : null);
                return;
            }
            int i2 = this.extrasTick;
            this.extrasTick = i2 + 1;
            Double extras$read2 = readExtras$read(this, iBinder, TrackSensor.BRAKE);
            Double dFpCanonPedalPercent2 = SamplingKt.fpCanonPedalPercent(extras$read2, this.fractionalPedals);
            if (extras$read2 != null && !Intrinsics.areEqual(extras$read2, 1.0d) && dFpCanonPedalPercent2 != null) {
                this.brValid = true;
            }
            if (!this.closed.get() && engineSoundPlayer != null) {
                engineSoundPlayer.fpPatchPedals(jElapsedRealtime, this.thValid ? dFpCanonPedalPercent : null, this.brValid ? dFpCanonPedalPercent2 : null);
            }
            if (i2 % 2 == 0) {
                Double extras$read3 = readExtras$read(this, iBinder, TrackSensor.LON_ACCEL);
                if (extras$read3 == null || Math.abs(extras$read3.doubleValue()) >= 30.0d) {
                    extras$read3 = null;
                }
                Double extras$read4 = readExtras$read(this, iBinder, TrackSensor.LAT_ACCEL);
                if (extras$read4 == null || Math.abs(extras$read4.doubleValue()) >= 30.0d) {
                    extras$read4 = null;
                }
                if (extras$read3 != null && this.prevX != null) {
                    double dDoubleValue = extras$read3.doubleValue();
                    Double d2 = this.prevX;
                    Intrinsics.checkNotNull(d2);
                    if (Math.abs(dDoubleValue - d2.doubleValue()) > 0.002d) {
                        this.xLive = true;
                    }
                }
                if (extras$read4 != null && this.prevY != null) {
                    double dDoubleValue2 = extras$read4.doubleValue();
                    Double d3 = this.prevY;
                    Intrinsics.checkNotNull(d3);
                    if (Math.abs(dDoubleValue2 - d3.doubleValue()) > 0.002d) {
                        this.yLive = true;
                    }
                }
                this.prevX = extras$read3;
                this.prevY = extras$read4;
                this.lastX = extras$read3;
                this.lastY = extras$read4;
            }
            if (dFpOpNowSeconds - this.lastGearRead >= 0.25d) {
                GearState gearStateFpUnpackShift = TrackSensor.INSTANCE.fpUnpackShift(this.closed.get() ? null : TrackSensor.INSTANCE.readEvent(iBinder, TrackSensor.GEAR));
                if (gearStateFpUnpackShift != GearState.UNKNOWN) {
                    this.gear = gearStateFpUnpackShift;
                }
                this.lastGearRead = dFpOpNowSeconds;
            }
            if (dFpOpNowSeconds - this.lastSlow >= 2.0d) {
                Double extras$read5 = readExtras$read(this, iBinder, TrackSensor.BATTERY_TEMP);
                if (extras$read5 != null) {
                    double dDoubleValue3 = extras$read5.doubleValue();
                    if (-50.0d > dDoubleValue3 || dDoubleValue3 > 100.0d || dDoubleValue3 == 1.0d) {
                        extras$read5 = null;
                    }
                } else {
                    extras$read5 = null;
                }
                this.temp = extras$read5;
                this.lastSlow = dFpOpNowSeconds;
            }
            VehicleReadingSnapshot latestReading = this.vehicle.getLatestReading();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - latestReading.getElapsedMillis();
            if (0 > jElapsedRealtime2 || jElapsedRealtime2 >= 15001) {
                latestReading = null;
            }
            if (latestReading == null || (batteryPercent = latestReading.getBatteryPercent()) == null) {
                d = null;
            } else {
                Double dValueOf3 = Double.valueOf(batteryPercent.floatValue());
                double dDoubleValue4 = dValueOf3.doubleValue();
                if (0.0d > dDoubleValue4 || dDoubleValue4 > 100.0d) {
                    d = null;
                } else {
                    d = dValueOf3;
                }
            }
            Double d4 = this.lastX;
            if (d4 != null) {
                d4.doubleValue();
                if (!this.xLive) {
                    d4 = null;
                }
                if (d4 != null) {
                    dValueOf = Double.valueOf(d4.doubleValue() / 9.80665d);
                } else {
                    dValueOf = null;
                }
            } else {
                dValueOf = null;
            }
            Double d5 = this.lastY;
            if (d5 != null) {
                d5.doubleValue();
                if (!this.yLive) {
                    d5 = null;
                }
                if (d5 != null) {
                    dValueOf2 = Double.valueOf(d5.doubleValue() / 9.80665d);
                } else {
                    dValueOf2 = null;
                }
            } else {
                dValueOf2 = null;
            }
            this.aux = new Reading(dFpOpNowSeconds, 0.0d, dValueOf, dValueOf2, this.thValid ? dFpCanonPedalPercent : null, this.brValid ? dFpCanonPedalPercent2 : null, null, this.temp, d, null, this.gear == GearState.REVERSE, this.gear, 576, null);
        }
    }

    private static final Double readExtras$read(TrackSession trackSession, IBinder iBinder, int i) {
        Float f;
        if (trackSession.closed.get() || (f = TrackSensor.INSTANCE.read(iBinder, i)) == null) {
            return null;
        }
        return Double.valueOf(f.floatValue());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x014e  */
    private final void sample() throws NoWhenBranchMatchedException {
        Fix fix;
        Double dValueOf;
        Reading reading;
        Function1<DriveSnapshot, Unit> function1;
        Double dFpFetchLonG;
        IBinder iBinder;
        Float f;
        double dFpOpNowSeconds = SamplingKt.fpOpNowSeconds();
        if (dFpOpNowSeconds - this.lastPoll < 0.009d) {
            return;
        }
        this.lastPoll = dFpOpNowSeconds;
        if (!PluginRegistry.INSTANCE.isExtensionLoaded(SamplingKt.PERFORMANCE)) {
            this.engine.fail("性能测试授权已结束");
        } else if (SamplingKt.fpActiveAxleCtl() != this.vehicle) {
            this.engine.fail(SamplingKt.wheelHint$default(false, 1, null));
        }
        if (this.markStartRequested) {
            this.markStartRequested = false;
            this.engine.fpReqCustomLaunchLine();
        }
        Double dValueOf2 = (this.engine.getTerminal() || (iBinder = this.service) == null || (f = TrackSensor.INSTANCE.read(iBinder, TrackSensor.SPEED)) == null) ? null : Double.valueOf(f.floatValue());
        double dFpOpNowSeconds2 = SamplingKt.fpOpNowSeconds();
        if (this.closed.get()) {
            return;
        }
        this.heartbeat = dFpOpNowSeconds2;
        if (dValueOf2 != null && RangesKt.rangeTo(0.0d, 90.0d).contains(dValueOf2) && dFpOpNowSeconds2 - dFpOpNowSeconds < 0.25d) {
            double d = (dFpOpNowSeconds + dFpOpNowSeconds2) * 0.5d;
            Location location = this.position;
            double d2 = -0.05d;
            if (location != null) {
                double elapsedRealtimeNanos = d - (location.getElapsedRealtimeNanos() / 1.0E9d);
                if (-0.05d > elapsedRealtimeNanos || elapsedRealtimeNanos > 3.5d || !location.hasAccuracy() || location.getAccuracy() > 35.0f) {
                    location = null;
                }
            } else {
                location = null;
            }
            if (location != null) {
                fix = new Fix(location.getElapsedRealtimeNanos() / 1.0E9d, location.getLatitude(), location.getLongitude(), location.getAccuracy(), location.hasBearing() ? Double.valueOf(location.getBearing()) : null);
            } else {
                d2 = -0.05d;
                fix = null;
            }
            if (location == null) {
                dValueOf = null;
            } else {
                if (location.hasAltitude()) {
                    double altitude = location.getAltitude();
                    if (-500.0d > altitude || altitude > 9000.0d || (Build.VERSION.SDK_INT >= 26 && location.hasVerticalAccuracy() && location.getVerticalAccuracyMeters() > 15.0f)) {
                        location = null;
                    }
                } else {
                    location = null;
                }
                if (location != null) {
                    dValueOf = Double.valueOf(location.getAltitude());
                } else {
                    dValueOf = null;
                }
            }
            Reading reading2 = this.aux;
            double t = d - reading2.getT();
            if (d2 > t || t > 0.5d) {
                reading2 = null;
            }
            if (reading2 == null) {
                GearState gearState = this.gear;
                reading = new Reading(d, dValueOf2.doubleValue(), null, null, null, null, null, null, null, null, gearState == GearState.REVERSE, gearState, 1020, null);
            } else {
                reading = reading2;
            }
            Reading readingCopy = reading.copy((3516 & 1) != 0 ? reading.t : d, (3516 & 2) != 0 ? reading.speed : dValueOf2.doubleValue(), (3516 & 4) != 0 ? reading.lonG : null, (3516 & 8) != 0 ? reading.latG : null, (3516 & 16) != 0 ? reading.throttle : null, (3516 & 32) != 0 ? reading.brake : null, (3516 & 64) != 0 ? reading.altitude : dValueOf, (3516 & 128) != 0 ? reading.temp : null, (3516 & 256) != 0 ? reading.battery : null, (3516 & 512) != 0 ? reading.fix : fix, (3516 & 1024) != 0 ? reading.reversing : false, (3516 & 2048) != 0 ? reading.gear : null);
            this.engine.feed(readingCopy);
            this.lastData = dFpOpNowSeconds2;
            if (!this.closed.get() && this.sound.invoke() != null && (function1 = this.onDriveSignal) != null) {
                double d3 = 1000;
                long j = (long) (d * d3);
                long t2 = (long) (d3 * reading.getT());
                double dDoubleValue = dValueOf2.doubleValue();
                Double throttle = readingCopy.getThrottle();
                Double dFpFetchBrake = readingCopy.fpFetchBrake();
                Double dFpFetchLonG2 = readingCopy.fpFetchLonG();
                if (dFpFetchLonG2 == null) {
                    Point point = this.engine.getPoint();
                    dFpFetchLonG = point != null ? point.fpFetchLonG() : null;
                } else {
                    dFpFetchLonG = dFpFetchLonG2;
                }
                function1.invoke(new DriveSnapshot(j, t2, dDoubleValue, throttle, dFpFetchBrake, dFpFetchLonG, readingCopy.getGear()));
            }
        } else {
            double d4 = this.engine.getPhase() == Phase.RUN ? 1.2d : 4.0d;
            double d5 = this.lastData;
            if ((d5 > 0.0d && dFpOpNowSeconds2 - d5 > d4) || (d5 == 0.0d && dFpOpNowSeconds2 - this.created > 8.0d)) {
                this.engine.fail("未收到连续有效轮速，请检查车况插件与车辆服务");
            }
        }
        if (this.finishRequested) {
            this.finishRequested = false;
            this.engine.fpCustomFinish();
        }
        if (this.engine.getTerminal() || dFpOpNowSeconds2 - this.lastDispatch >= 0.075d) {
            this.lastDispatch = dFpOpNowSeconds2;
            this.send.invoke(ResultsKt.fpToSlice(this.engine), Boolean.valueOf(this.engine.getTerminal()));
        }
    }

    public final void finish() {
        this.finishRequested = true;
    }

    public final void fpFlagLaunchLine() {
        this.markStartRequested = true;
    }

    public final Pair<GateLine, GateLine> fpOpCapturedStageCandidate() {
        GateLine capturedFinishGate;
        GateLine capturedStartGate = this.engine.getCapturedStartGate();
        if (capturedStartGate == null || (capturedFinishGate = this.engine.getCapturedFinishGate()) == null) {
            return null;
        }
        return TuplesKt.to(capturedStartGate, capturedFinishGate);
    }

    public final double fpOpCapturedDistanceM() {
        Point point = this.engine.getPoint();
        if (point != null) {
            return point.getDistance();
        }
        return 0.0d;
    }

    public final Phase fpActivePhase() {
        return this.engine.getPhase();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Unit unit;
        Unit unit2;
        if (this.closed.compareAndSet(false, true)) {
            this.speed.shutdownNow();
            this.extras.shutdownNow();
            this.service = null;
            try {
                Result.Companion companion = Result.Companion;
                TrackSession trackSession = this;
                LocationManager locationManager = this.loc;
                if (locationManager != null) {
                    locationManager.removeUpdates(this);
                    unit2 = Unit.INSTANCE;
                } else {
                    unit2 = null;
                }
                Result.constructor-impl(unit2);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (this.bound) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    TrackSession trackSession2 = this;
                    this.app.unbindService(this);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
            }
            this.bound = false;
            try {
                Result.Companion companion5 = Result.Companion;
                TrackSession trackSession3 = this;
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
        }
    }
}
