package com.zcplay.ext.blindspot;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.plugin.sdk.VehicleTelemetryController;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BlindSpotSignalMonitor.kt */
@Metadata(d1 = {"\u0000«\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001:\b\u0000\u0018\u0000 Y2\u00020\u0001:\u0001YB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u00101\u001a\u00020\u0013J\u0006\u0010<\u001a\u00020\bJ\u000e\u0010=\u001a\u00020\t2\u0006\u0010>\u001a\u00020?J\u000e\u0010@\u001a\u00020\t2\u0006\u0010A\u001a\u00020?J\u0006\u0010B\u001a\u00020\tJ\b\u0010C\u001a\u000205H\u0002J\u0010\u0010D\u001a\u00020\t2\u0006\u0010E\u001a\u00020FH\u0002J\u0010\u0010G\u001a\u00020\t2\u0006\u0010H\u001a\u00020FH\u0002J\b\u0010I\u001a\u00020\tH\u0002J\u0010\u0010J\u001a\u00020\t2\u0006\u0010K\u001a\u00020&H\u0002J\u0012\u0010L\u001a\u0004\u0018\u00010\b2\u0006\u0010K\u001a\u00020&H\u0002J\u0010\u0010M\u001a\u00020\t2\u0006\u0010K\u001a\u00020&H\u0002J\b\u0010N\u001a\u00020\tH\u0002J\b\u0010O\u001a\u00020\tH\u0002J\u0010\u0010P\u001a\u00020\t2\u0006\u0010Q\u001a\u00020\u0019H\u0002J\u001e\u0010R\u001a\u00020\t2\u0006\u0010S\u001a\u00020T2\f\u0010U\u001a\b\u0012\u0002\b\u0003\u0018\u00010VH\u0002J\u0010\u0010W\u001a\u00020\t2\u0006\u0010X\u001a\u00020\bH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \r*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010 \u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\n\u0018\u00010#j\u0004\u0018\u0001`$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0004\n\u0002\u0010;¨\u0006Z"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotSignalMonitor;", "", "context", "Landroid/content/Context;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "onStateChanged", "Lkotlin/Function1;", "Lcom/zcplay/ext/blindspot/BlindSpotLiveState;", "", "<init>", "(Landroid/content/Context;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;Lkotlin/jvm/functions/Function1;)V", "appContext", "kotlin.jvm.PlatformType", "mainHandler", "Landroid/os/Handler;", "stateMachine", "Lcom/zcplay/ext/blindspot/BlindSpotStateMachine;", "started", "", "bound", "observerRegistered", "ioExec", "Ljava/util/concurrent/ExecutorService;", "currentRemoteBinder", "Landroid/os/IBinder;", "activeDeathRecipient", "Landroid/os/IBinder$DeathRecipient;", "pilotProxy", "pilotUnregisterMethod", "Ljava/lang/reflect/Method;", "pilotWatcherProxy", "telemetrySpeedUnsub", "Lkotlin/Function0;", "onDemandTelemetryHandle", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "boundAtMs", "", "lastPilotCallbackAtMs", "latestTelemetrySpeedKmh", "", "lastTelemetrySpeedAtMs", "latestPilotSpeedKmh", "lastPilotSpeedAtMs", "signalActiveOrPending", "lastActiveSpeedPostAtMs", "activeSpeedSyncPending", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isObserverReady", "lastEmitted", "lastSpeedOnlyEmitAtMs", "activeSpeedSyncRunnable", "Ljava/lang/Runnable;", "tickRunnable", "rebindRunnable", "heartbeatRunnable", "pilotConnection", "com/zcplay/ext/blindspot/BlindSpotSignalMonitor$pilotConnection$1", "Lcom/zcplay/ext/blindspot/BlindSpotSignalMonitor$pilotConnection$1;", "currentState", "updateConfig", "config", "Lcom/zcplay/ext/blindspot/BlindSpotStateConfig;", "start", "initialConfig", "stop", "detachCurrentBindingRunnable", "scheduleCleanRebind", "reason", "", "log", "msg", "subscribeOptionalTelemetrySpeed", "maybeScheduleActiveSpeedSync", "nowMs", "syncCachedSpeedIntoStateMachine", "ensureOnDemandTelemetryIfNeeded", "releaseOnDemandTelemetryIfHeld", "scheduleBindAsync", "initPilotObserverOnWorker", "binder", "writeDefaultReturnValue", "reply", "Landroid/os/Parcel;", "returnType", "Ljava/lang/Class;", "dispatchStateIfNeeded", "next", "Companion", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotSignalMonitor {
    private static final long ACTIVE_SPEED_POST_MIN_INTERVAL_MS = 150;
    private static final long CONNECT_OBSERVER_TIMEOUT_MS = 8000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long HEARTBEAT_CHECK_INTERVAL_MS = 5000;
    private static final long HUD_SPEED_EMIT_MIN_INTERVAL_MS = 400;
    private static final long ON_DEMAND_TELEMETRY_STALE_MS = 1500;
    private static final String PILOT_DESC = "com.zeekr.autopilot.library.IPilotService";
    private static final String PILOT_PKG = "com.zeekr.autopilotservice";
    private static final String PILOT_SVC = "com.zeekr.autopilot.library.pilot.service.PilotService";
    private static final String PILOT_WATCHER_DESC = "com.zeekr.autopilot.library.IPilotWatcher";
    private static final long REBIND_BACKOFF_MS = 2500;
    private static final long SPEED_FRESH_WINDOW_MS = 3000;
    private static final String TAG = "ZCarPlay-BlindSpotSig";
    private static volatile Companion.CachedPilotReflection cachedReflection;
    private static volatile boolean reflectionAttempted;
    private volatile IBinder.DeathRecipient activeDeathRecipient;
    private final AtomicBoolean activeSpeedSyncPending;
    private final Runnable activeSpeedSyncRunnable;
    private final Context appContext;
    private volatile boolean bound;
    private volatile long boundAtMs;
    private volatile IBinder currentRemoteBinder;
    private final Runnable heartbeatRunnable;
    private final PluginRuntimeHost host;
    private volatile ExecutorService ioExec;
    private volatile long lastActiveSpeedPostAtMs;
    private BlindSpotLiveState lastEmitted;
    private volatile long lastPilotCallbackAtMs;
    private volatile long lastPilotSpeedAtMs;
    private long lastSpeedOnlyEmitAtMs;
    private volatile long lastTelemetrySpeedAtMs;
    private volatile float latestPilotSpeedKmh;
    private volatile float latestTelemetrySpeedKmh;
    private final Handler mainHandler;
    private volatile boolean observerRegistered;
    private volatile AutoCloseable onDemandTelemetryHandle;
    private final Function1<BlindSpotLiveState, Unit> onStateChanged;
    private final BlindSpotSignalMonitor$pilotConnection$1 pilotConnection;
    private volatile Object pilotProxy;
    private volatile Method pilotUnregisterMethod;
    private volatile Object pilotWatcherProxy;
    private final Runnable rebindRunnable;
    private volatile boolean signalActiveOrPending;
    private volatile boolean started;
    private final BlindSpotStateMachine stateMachine;
    private volatile Function0<Unit> telemetrySpeedUnsub;
    private final Runnable tickRunnable;

    /* JADX WARN: Multi-variable type inference failed */
    public BlindSpotSignalMonitor(Context context, PluginRuntimeHost pluginRuntimeHost, Function1<? super BlindSpotLiveState, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "onStateChanged");
        this.host = pluginRuntimeHost;
        this.onStateChanged = function1;
        this.appContext = context.getApplicationContext();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.stateMachine = new BlindSpotStateMachine(null, 1, null);
        this.latestTelemetrySpeedKmh = Float.NaN;
        this.latestPilotSpeedKmh = Float.NaN;
        this.activeSpeedSyncPending = new AtomicBoolean(false);
        this.lastEmitted = new BlindSpotLiveState(null, 0.0f, false, false, false, 0L, 0L, 0L, null, 511, null);
        this.activeSpeedSyncRunnable = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotSignalMonitor.activeSpeedSyncRunnable$lambda$1(this.f$0);
            }
        };
        this.tickRunnable = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotSignalMonitor.tickRunnable$lambda$2(this.f$0);
            }
        };
        this.rebindRunnable = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotSignalMonitor.rebindRunnable$lambda$3(this.f$0);
            }
        };
        this.heartbeatRunnable = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$heartbeatRunnable$1
            /* JADX WARN: Code duplicated, block: B:29:0x0096  */
            /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
            /* JADX WARN: Code duplicated, block: B:40:0x00cd  */
            @Override // java.lang.Runnable
            public void run() {
                if (this.this$0.started) {
                    if (this.this$0.telemetrySpeedUnsub == null) {
                        this.this$0.fpSubscribeOptionalTelemetryVel();
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (!this.this$0.observerRegistered || this.this$0.lastPilotCallbackAtMs <= 0) {
                        if (this.this$0.bound || this.this$0.observerRegistered || this.this$0.boundAtMs <= 0 || jElapsedRealtime - this.this$0.boundAtMs <= 8000) {
                            if (!this.this$0.bound && !this.this$0.observerRegistered) {
                                this.this$0.mainHandler.removeCallbacks(this.this$0.rebindRunnable);
                                this.this$0.mainHandler.postDelayed(this.this$0.rebindRunnable, 2500L);
                            }
                        } else {
                            this.this$0.fpQueueTidyRebind("observer-register-timeout");
                        }
                    } else {
                        IBinder iBinder = this.this$0.currentRemoteBinder;
                        boolean z = iBinder != null && iBinder.isBinderAlive();
                        long j = jElapsedRealtime - this.this$0.lastPilotCallbackAtMs;
                        long j2 = jElapsedRealtime - this.this$0.lastTelemetrySpeedAtMs;
                        if (!BlindSpotRecoveryKt.fpNeedsSideZoneRebind(z, j, 0 <= j2 && j2 < 3001 && this.this$0.latestTelemetrySpeedKmh > 0.5f, this.this$0.signalActiveOrPending)) {
                            if (this.this$0.bound) {
                                if (!this.this$0.bound) {
                                    this.this$0.mainHandler.removeCallbacks(this.this$0.rebindRunnable);
                                    this.this$0.mainHandler.postDelayed(this.this$0.rebindRunnable, 2500L);
                                }
                            } else if (!this.this$0.bound) {
                                this.this$0.mainHandler.removeCallbacks(this.this$0.rebindRunnable);
                                this.this$0.mainHandler.postDelayed(this.this$0.rebindRunnable, 2500L);
                            }
                        } else {
                            BlindSpotSignalMonitor blindSpotSignalMonitor = this.this$0;
                            blindSpotSignalMonitor.fpQueueTidyRebind("heartbeat-silence-" + ((jElapsedRealtime - blindSpotSignalMonitor.lastPilotCallbackAtMs) / 1000) + "s");
                        }
                    }
                    this.this$0.mainHandler.postDelayed(this, 5000L);
                }
            }
        };
        this.pilotConnection = new BlindSpotSignalMonitor$pilotConnection$1(this);
    }

    public static final /* synthetic */ void access$initPilotObserverOnWorker(BlindSpotSignalMonitor blindSpotSignalMonitor, IBinder iBinder) {
        blindSpotSignalMonitor.fpBootPilotObserverOnWorker(iBinder);
    }

    /* JADX INFO: compiled from: BlindSpotSignalMonitor.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002J\u000e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotSignalMonitor$Companion;", "", "<init>", "()V", "TAG", "", "PILOT_PKG", "PILOT_SVC", "PILOT_DESC", "PILOT_WATCHER_DESC", "REBIND_BACKOFF_MS", "", "SPEED_FRESH_WINDOW_MS", "ON_DEMAND_TELEMETRY_STALE_MS", "ACTIVE_SPEED_POST_MIN_INTERVAL_MS", "HUD_SPEED_EMIT_MIN_INTERVAL_MS", "HEARTBEAT_CHECK_INTERVAL_MS", "CONNECT_OBSERVER_TIMEOUT_MS", "cachedReflection", "Lcom/zcplay/ext/blindspot/BlindSpotSignalMonitor$Companion$CachedPilotReflection;", "reflectionAttempted", "", "resolveCachedReflection", "appContext", "Landroid/content/Context;", "logFn", "Lkotlin/Function1;", "", "isPilotServiceAvailable", "context", "CachedPilotReflection", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: compiled from: BlindSpotSignalMonitor.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\r\u0010\"\u001a\u0006\u0012\u0002\b\u00030\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\u0019\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u000fHÆ\u0003J{\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\b\u0002\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u000fHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\fHÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR!\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00060"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotSignalMonitor$Companion$CachedPilotReflection;", "", "classLoader", "Ljava/lang/ClassLoader;", "iPilotAsInterface", "Ljava/lang/reflect/Method;", "iWatcher", "Ljava/lang/Class;", "regMethod", "unregMethod", "getSpeedMethod", "txUnityFunc", "", "txCarSpeed", "methodReturnTypes", "", "<init>", "(Ljava/lang/ClassLoader;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;IILjava/util/Map;)V", "getClassLoader", "()Ljava/lang/ClassLoader;", "getIPilotAsInterface", "()Ljava/lang/reflect/Method;", "getIWatcher", "()Ljava/lang/Class;", "getRegMethod", "getUnregMethod", "getGetSpeedMethod", "getTxUnityFunc", "()I", "getTxCarSpeed", "getMethodReturnTypes", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
        private static final /* data */ class CachedPilotReflection {
            private final ClassLoader classLoader;
            private final Method getSpeedMethod;
            private final Method iPilotAsInterface;
            private final Class<?> iWatcher;
            private final Map<Integer, Class<?>> methodReturnTypes;
            private final Method regMethod;
            private final int txCarSpeed;
            private final int txUnityFunc;
            private final Method unregMethod;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CachedPilotReflection copy$default(CachedPilotReflection cachedPilotReflection, ClassLoader classLoader, Method method, Class cls, Method method2, Method method3, Method method4, int i, int i2, Map map, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    classLoader = cachedPilotReflection.classLoader;
                }
                if ((i3 & 2) != 0) {
                    method = cachedPilotReflection.iPilotAsInterface;
                }
                if ((i3 & 4) != 0) {
                    cls = cachedPilotReflection.iWatcher;
                }
                if ((i3 & 8) != 0) {
                    method2 = cachedPilotReflection.regMethod;
                }
                if ((i3 & 16) != 0) {
                    method3 = cachedPilotReflection.unregMethod;
                }
                if ((i3 & 32) != 0) {
                    method4 = cachedPilotReflection.getSpeedMethod;
                }
                if ((i3 & 64) != 0) {
                    i = cachedPilotReflection.txUnityFunc;
                }
                if ((i3 & 128) != 0) {
                    i2 = cachedPilotReflection.txCarSpeed;
                }
                if ((i3 & 256) != 0) {
                    map = cachedPilotReflection.methodReturnTypes;
                }
                int i4 = i2;
                Map map2 = map;
                Method method5 = method4;
                int i5 = i;
                Method method6 = method3;
                Class cls2 = cls;
                return cachedPilotReflection.copy(classLoader, method, cls2, method2, method6, method5, i5, i4, map2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ClassLoader getClassLoader() {
                return this.classLoader;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Method getIPilotAsInterface() {
                return this.iPilotAsInterface;
            }

            public final Class<?> component3() {
                return this.iWatcher;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Method getRegMethod() {
                return this.regMethod;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final Method getUnregMethod() {
                return this.unregMethod;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final Method getGetSpeedMethod() {
                return this.getSpeedMethod;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final int getTxUnityFunc() {
                return this.txUnityFunc;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final int getTxCarSpeed() {
                return this.txCarSpeed;
            }

            public final Map<Integer, Class<?>> component9() {
                return this.methodReturnTypes;
            }

            public final CachedPilotReflection copy(ClassLoader classLoader, Method iPilotAsInterface, Class<?> iWatcher, Method regMethod, Method unregMethod, Method getSpeedMethod, int txUnityFunc, int txCarSpeed, Map<Integer, ? extends Class<?>> methodReturnTypes) {
                Intrinsics.checkNotNullParameter(classLoader, "classLoader");
                Intrinsics.checkNotNullParameter(iPilotAsInterface, "iPilotAsInterface");
                Intrinsics.checkNotNullParameter(iWatcher, "iWatcher");
                Intrinsics.checkNotNullParameter(regMethod, "regMethod");
                Intrinsics.checkNotNullParameter(methodReturnTypes, "methodReturnTypes");
                return new CachedPilotReflection(classLoader, iPilotAsInterface, iWatcher, regMethod, unregMethod, getSpeedMethod, txUnityFunc, txCarSpeed, methodReturnTypes);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CachedPilotReflection)) {
                    return false;
                }
                CachedPilotReflection cachedPilotReflection = (CachedPilotReflection) other;
                return Intrinsics.areEqual(this.classLoader, cachedPilotReflection.classLoader) && Intrinsics.areEqual(this.iPilotAsInterface, cachedPilotReflection.iPilotAsInterface) && Intrinsics.areEqual(this.iWatcher, cachedPilotReflection.iWatcher) && Intrinsics.areEqual(this.regMethod, cachedPilotReflection.regMethod) && Intrinsics.areEqual(this.unregMethod, cachedPilotReflection.unregMethod) && Intrinsics.areEqual(this.getSpeedMethod, cachedPilotReflection.getSpeedMethod) && this.txUnityFunc == cachedPilotReflection.txUnityFunc && this.txCarSpeed == cachedPilotReflection.txCarSpeed && Intrinsics.areEqual(this.methodReturnTypes, cachedPilotReflection.methodReturnTypes);
            }

            public int hashCode() {
                int iHashCode = ((((((this.classLoader.hashCode() * 31) + this.iPilotAsInterface.hashCode()) * 31) + this.iWatcher.hashCode()) * 31) + this.regMethod.hashCode()) * 31;
                Method method = this.unregMethod;
                int iHashCode2 = (iHashCode + (method == null ? 0 : method.hashCode())) * 31;
                Method method2 = this.getSpeedMethod;
                return ((((((iHashCode2 + (method2 != null ? method2.hashCode() : 0)) * 31) + Integer.hashCode(this.txUnityFunc)) * 31) + Integer.hashCode(this.txCarSpeed)) * 31) + this.methodReturnTypes.hashCode();
            }

            public String toString() {
                return "CachedPilotReflection(classLoader=" + this.classLoader + ", iPilotAsInterface=" + this.iPilotAsInterface + ", iWatcher=" + this.iWatcher + ", regMethod=" + this.regMethod + ", unregMethod=" + this.unregMethod + ", getSpeedMethod=" + this.getSpeedMethod + ", txUnityFunc=" + this.txUnityFunc + ", txCarSpeed=" + this.txCarSpeed + ", methodReturnTypes=" + this.methodReturnTypes + ")";
            }

            /* JADX WARN: Multi-variable type inference failed */
            public CachedPilotReflection(ClassLoader classLoader, Method method, Class<?> cls, Method method2, Method method3, Method method4, int i, int i2, Map<Integer, ? extends Class<?>> map) {
                Intrinsics.checkNotNullParameter(classLoader, "classLoader");
                Intrinsics.checkNotNullParameter(method, "iPilotAsInterface");
                Intrinsics.checkNotNullParameter(cls, "iWatcher");
                Intrinsics.checkNotNullParameter(method2, "regMethod");
                Intrinsics.checkNotNullParameter(map, "methodReturnTypes");
                this.classLoader = classLoader;
                this.iPilotAsInterface = method;
                this.iWatcher = cls;
                this.regMethod = method2;
                this.unregMethod = method3;
                this.getSpeedMethod = method4;
                this.txUnityFunc = i;
                this.txCarSpeed = i2;
                this.methodReturnTypes = map;
            }

            public final ClassLoader getClassLoader() {
                return this.classLoader;
            }

            public final Method fpFetchIPilotAsInterface() {
                return this.iPilotAsInterface;
            }

            public final Class<?> fpFetchIWatcher() {
                return this.iWatcher;
            }

            public final Method fpFetchRegMethod() {
                return this.regMethod;
            }

            public final Method fpFetchUnregMethod() {
                return this.unregMethod;
            }

            public final Method fpFetchFetchVelMethod() {
                return this.getSpeedMethod;
            }

            public final int fpFetchTxUnityFunc() {
                return this.txUnityFunc;
            }

            public final int fpFetchTxAutoVel() {
                return this.txCarSpeed;
            }

            public final Map<Integer, Class<?>> fpFetchMethodReturnTypes() {
                return this.methodReturnTypes;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final synchronized CachedPilotReflection fpLocateCachedReflection(Context context, Function1<? super String, Unit> function1) {
            CachedPilotReflection cachedPilotReflection;
            CachedPilotReflection cachedPilotReflection2;
            Method method;
            Method method2;
            Method method3;
            Iterator it;
            HashMap map;
            CachedPilotReflection cachedPilotReflection3 = BlindSpotSignalMonitor.cachedReflection;
            if (cachedPilotReflection3 != null) {
                return cachedPilotReflection3;
            }
            if (BlindSpotSignalMonitor.reflectionAttempted) {
                return null;
            }
            BlindSpotSignalMonitor.reflectionAttempted = true;
            try {
                ClassLoader classLoader = context.createPackageContext(BlindSpotSignalMonitor.PILOT_PKG, 3).getClassLoader();
                Class<?> clsLoadClass = classLoader.loadClass(BlindSpotSignalMonitor.PILOT_DESC);
                Method method4 = classLoader.loadClass("com.zeekr.autopilot.library.IPilotService$Stub").getMethod("asInterface", IBinder.class);
                Class<?> clsLoadClass2 = classLoader.loadClass(BlindSpotSignalMonitor.PILOT_WATCHER_DESC);
                Class<?> clsLoadClass3 = classLoader.loadClass("com.zeekr.autopilot.library.IPilotWatcher$Stub");
                Method[] methods = clsLoadClass.getMethods();
                Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                Method[] methodArr = methods;
                int length = methodArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        method = null;
                        break;
                    }
                    method = methodArr[i];
                    Method method5 = method;
                    if (Intrinsics.areEqual(method5.getName(), "registerObserver") && method5.getParameterTypes().length == 1 && Intrinsics.areEqual(method5.getParameterTypes()[0], clsLoadClass2)) {
                        break;
                    }
                    i++;
                }
                Method method6 = method;
                if (method6 == null) {
                    return null;
                }
                Method[] methods2 = clsLoadClass.getMethods();
                Intrinsics.checkNotNullExpressionValue(methods2, "getMethods(...)");
                Method[] methodArr2 = methods2;
                int length2 = methodArr2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        method2 = null;
                        break;
                    }
                    try {
                        method2 = methodArr2[i2];
                        Method method7 = method2;
                        if (Intrinsics.areEqual(method7.getName(), "unregisterObserver") && method7.getParameterTypes().length == 1 && Intrinsics.areEqual(method7.getParameterTypes()[0], clsLoadClass2)) {
                            break;
                        }
                        i2++;
                    } catch (Throwable th) {
                        th = th;
                        cachedPilotReflection = null;
                    }
                }
                Method method8 = method2;
                Method[] methods3 = clsLoadClass.getMethods();
                Intrinsics.checkNotNullExpressionValue(methods3, "getMethods(...)");
                Method[] methodArr3 = methods3;
                int length3 = methodArr3.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length3) {
                        method3 = null;
                        break;
                    }
                    method3 = methodArr3[i3];
                    Method method9 = method3;
                    if (Intrinsics.areEqual(method9.getName(), "getCurrentCarSpeed")) {
                        Class<?>[] parameterTypes = method9.getParameterTypes();
                        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                        if (parameterTypes.length == 0) {
                            break;
                        }
                    }
                    i3++;
                }
                Method method10 = method3;
                HashMap map2 = new HashMap();
                Method[] declaredMethods = clsLoadClass2.getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
                Method[] methodArr4 = declaredMethods;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(methodArr4.length), 16));
                for (Method method11 : methodArr4) {
                    linkedHashMap.put(method11.getName(), method11);
                }
                Iterator it2 = ArrayIteratorKt.iterator(clsLoadClass3.getDeclaredFields());
                int i4 = -1;
                int i5 = -1;
                while (it2.hasNext()) {
                    Field field = (Field) it2.next();
                    if (Modifier.isStatic(field.getModifiers()) && Intrinsics.areEqual(field.getType(), Integer.TYPE)) {
                        String name = field.getName();
                        Intrinsics.checkNotNull(name);
                        it = it2;
                        map = map2;
                        if (StringsKt.startsWith$default(name, "TRANSACTION_", false, 2, (Object) null)) {
                            field.setAccessible(true);
                            int i6 = field.getInt(null);
                            String strRemovePrefix = StringsKt.removePrefix(name, "TRANSACTION_");
                            Method method12 = (Method) linkedHashMap.get(strRemovePrefix);
                            if (method12 != null) {
                                map.put(Integer.valueOf(i6), method12.getReturnType());
                            }
                            if (Intrinsics.areEqual(strRemovePrefix, "onUnityFunctionValueChanged")) {
                                it2 = it;
                                i5 = i6;
                            } else if (Intrinsics.areEqual(strRemovePrefix, "onCarSpeedChanged")) {
                                it2 = it;
                                i4 = i6;
                            }
                        }
                        map2 = map;
                    } else {
                        it = it2;
                        map = map2;
                    }
                    it2 = it;
                    map2 = map;
                }
                HashMap map3 = map2;
                if (i5 < 0) {
                    function1.invoke("Turn-signal watcher callback transaction not found");
                    return null;
                }
                cachedPilotReflection = null;
                try {
                    Intrinsics.checkNotNull(classLoader);
                    Intrinsics.checkNotNull(method4);
                    Intrinsics.checkNotNull(clsLoadClass2);
                    CachedPilotReflection cachedPilotReflection4 = new CachedPilotReflection(classLoader, method4, clsLoadClass2, method6, method8, method10, i5, i4, map3);
                    Companion companion = BlindSpotSignalMonitor.INSTANCE;
                    BlindSpotSignalMonitor.cachedReflection = cachedPilotReflection4;
                    cachedPilotReflection2 = cachedPilotReflection4;
                } catch (Throwable th2) {
                    th = th2;
                    function1.invoke("Resolve pilot reflection failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                    cachedPilotReflection2 = cachedPilotReflection;
                }
                return cachedPilotReflection2;
            } catch (Throwable th3) {
                th = th3;
                cachedPilotReflection = null;
            }
            function1.invoke("Resolve pilot reflection failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
            cachedPilotReflection2 = cachedPilotReflection;
            return cachedPilotReflection2;
        }

        public final boolean fpVerifyPilotSvcAvailable(Context context) {
            Object obj;
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                PackageManager packageManager = context.getPackageManager();
                Intent component = new Intent().setComponent(new ComponentName(BlindSpotSignalMonitor.PILOT_PKG, BlindSpotSignalMonitor.PILOT_SVC));
                Intrinsics.checkNotNullExpressionValue(component, "setComponent(...)");
                obj = Result.constructor-impl(Boolean.valueOf(packageManager.resolveService(component, 65536) != null));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = false;
            }
            return ((Boolean) obj).booleanValue();
        }
    }

    public final boolean fpVerifyObserverPrimed() {
        return this.started && this.observerRegistered;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void activeSpeedSyncRunnable$lambda$1(BlindSpotSignalMonitor blindSpotSignalMonitor) {
        BlindSpotLiveState blindSpotLiveStateFpReconcileCachedVelIntoPhaseMachine;
        blindSpotSignalMonitor.activeSpeedSyncPending.set(false);
        if (blindSpotSignalMonitor.started && blindSpotSignalMonitor.signalActiveOrPending && (blindSpotLiveStateFpReconcileCachedVelIntoPhaseMachine = blindSpotSignalMonitor.fpReconcileCachedVelIntoPhaseMachine(SystemClock.elapsedRealtime())) != null) {
            blindSpotSignalMonitor.fpRoutePhaseIfNeeded(blindSpotLiveStateFpReconcileCachedVelIntoPhaseMachine);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tickRunnable$lambda$2(BlindSpotSignalMonitor blindSpotSignalMonitor) {
        if (blindSpotSignalMonitor.started) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            blindSpotSignalMonitor.fpReconcileCachedVelIntoPhaseMachine(jElapsedRealtime);
            blindSpotSignalMonitor.fpRoutePhaseIfNeeded(blindSpotSignalMonitor.stateMachine.onTick(jElapsedRealtime));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rebindRunnable$lambda$3(BlindSpotSignalMonitor blindSpotSignalMonitor) {
        if (!blindSpotSignalMonitor.started || blindSpotSignalMonitor.bound) {
            return;
        }
        blindSpotSignalMonitor.fpQueueWireAsync();
    }

    /* JADX INFO: renamed from: fpActivePhase, reason: from getter */
    public final BlindSpotLiveState getLastEmitted() {
        return this.lastEmitted;
    }

    public final void updateConfig(final BlindSpotStateConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.mainHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotSignalMonitor.updateConfig$lambda$4(this.f$0, config);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateConfig$lambda$4(BlindSpotSignalMonitor blindSpotSignalMonitor, BlindSpotStateConfig blindSpotStateConfig) {
        blindSpotSignalMonitor.fpRoutePhaseIfNeeded(blindSpotSignalMonitor.stateMachine.updateConfig(blindSpotStateConfig, SystemClock.elapsedRealtime()));
    }

    public final void start(final BlindSpotStateConfig initialConfig) {
        Intrinsics.checkNotNullParameter(initialConfig, "initialConfig");
        if (this.started) {
            updateConfig(initialConfig);
            return;
        }
        this.started = true;
        this.lastPilotCallbackAtMs = 0L;
        this.lastPilotSpeedAtMs = 0L;
        this.latestPilotSpeedKmh = Float.NaN;
        this.lastTelemetrySpeedAtMs = 0L;
        this.latestTelemetrySpeedKmh = Float.NaN;
        this.signalActiveOrPending = false;
        this.lastActiveSpeedPostAtMs = 0L;
        this.activeSpeedSyncPending.set(false);
        this.boundAtMs = 0L;
        this.ioExec = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda5
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return BlindSpotSignalMonitor.start$lambda$6(runnable);
            }
        });
        this.mainHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotSignalMonitor.start$lambda$7(this.f$0, initialConfig);
            }
        });
        fpSubscribeOptionalTelemetryVel();
        fpQueueWireAsync();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread start$lambda$6(Runnable runnable) {
        Thread thread = new Thread(runnable, "zcarplay-blindspot-ipc");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$7(BlindSpotSignalMonitor blindSpotSignalMonitor, BlindSpotStateConfig blindSpotStateConfig) {
        blindSpotSignalMonitor.fpRoutePhaseIfNeeded(blindSpotSignalMonitor.stateMachine.updateConfig(blindSpotStateConfig, SystemClock.elapsedRealtime()));
        blindSpotSignalMonitor.mainHandler.removeCallbacks(blindSpotSignalMonitor.heartbeatRunnable);
        blindSpotSignalMonitor.mainHandler.postDelayed(blindSpotSignalMonitor.heartbeatRunnable, HEARTBEAT_CHECK_INTERVAL_MS);
    }

    public final void stop() {
        Object obj;
        Unit unit;
        if (this.started) {
            this.started = false;
            this.signalActiveOrPending = false;
            this.activeSpeedSyncPending.set(false);
            this.mainHandler.removeCallbacks(this.activeSpeedSyncRunnable);
            this.mainHandler.removeCallbacks(this.tickRunnable);
            this.mainHandler.removeCallbacks(this.rebindRunnable);
            this.mainHandler.removeCallbacks(this.heartbeatRunnable);
            Function0<Unit> function0 = this.telemetrySpeedUnsub;
            this.telemetrySpeedUnsub = null;
            try {
                Result.Companion companion = Result.Companion;
                BlindSpotSignalMonitor blindSpotSignalMonitor = this;
                if (function0 != null) {
                    function0.invoke();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            final AutoCloseable autoCloseable = this.onDemandTelemetryHandle;
            this.onDemandTelemetryHandle = null;
            ExecutorService executorService = this.ioExec;
            this.ioExec = null;
            final Runnable runnableFpUnmountActiveBindingRunnable = fpUnmountActiveBindingRunnable();
            Runnable runnable = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    BlindSpotSignalMonitor.stop$lambda$10(this.f$0, runnableFpUnmountActiveBindingRunnable, autoCloseable);
                }
            };
            if (executorService != null) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    BlindSpotSignalMonitor blindSpotSignalMonitor2 = this;
                    executorService.execute(runnable);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
                try {
                    Result.Companion companion5 = Result.Companion;
                    BlindSpotSignalMonitor blindSpotSignalMonitor3 = this;
                    executorService.shutdown();
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th3));
                }
                Result.box-impl(obj);
            } else {
                runnable.run();
            }
            this.mainHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    BlindSpotSignalMonitor.stop$lambda$13(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$10(BlindSpotSignalMonitor blindSpotSignalMonitor, Runnable runnable, AutoCloseable autoCloseable) {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            if (autoCloseable != null) {
                autoCloseable.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$13(BlindSpotSignalMonitor blindSpotSignalMonitor) {
        BlindSpotLiveState blindSpotLiveStateReset = blindSpotSignalMonitor.stateMachine.reset(SystemClock.elapsedRealtime());
        blindSpotSignalMonitor.lastEmitted = blindSpotLiveStateReset;
        blindSpotSignalMonitor.onStateChanged.invoke(blindSpotLiveStateReset);
    }

    private final Runnable fpUnmountActiveBindingRunnable() {
        final IBinder iBinder = this.currentRemoteBinder;
        final IBinder.DeathRecipient deathRecipient = this.activeDeathRecipient;
        final Object obj = this.pilotProxy;
        final Method method = this.pilotUnregisterMethod;
        final Object obj2 = this.pilotWatcherProxy;
        final boolean z = this.bound;
        this.currentRemoteBinder = null;
        this.activeDeathRecipient = null;
        this.pilotProxy = null;
        this.pilotUnregisterMethod = null;
        this.pilotWatcherProxy = null;
        this.bound = false;
        this.observerRegistered = false;
        this.boundAtMs = 0L;
        this.lastPilotCallbackAtMs = 0L;
        return new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotSignalMonitor.detachCurrentBindingRunnable$lambda$17(iBinder, deathRecipient, this, obj, method, obj2, z);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void detachCurrentBindingRunnable$lambda$17(IBinder iBinder, IBinder.DeathRecipient deathRecipient, BlindSpotSignalMonitor blindSpotSignalMonitor, Object obj, Method method, Object obj2, boolean z) {
        if (iBinder != null && deathRecipient != null) {
            try {
                Result.Companion companion = Result.Companion;
                Result.constructor-impl(Boolean.valueOf(iBinder.unlinkToDeath(deathRecipient, 0)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        if (obj != null && method != null && obj2 != null) {
            try {
                Result.Companion companion3 = Result.Companion;
                Result.constructor-impl(method.invoke(obj, obj2));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
        if (z) {
            try {
                Result.Companion companion5 = Result.Companion;
                blindSpotSignalMonitor.appContext.unbindService(blindSpotSignalMonitor.pilotConnection);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpQueueTidyRebind(String str) {
        Object obj;
        if (this.started) {
            log("Turn-signal channel interrupted (" + str + "); rebinding cleanly");
            Runnable runnableFpUnmountActiveBindingRunnable = fpUnmountActiveBindingRunnable();
            ExecutorService executorService = this.ioExec;
            if (executorService != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    BlindSpotSignalMonitor blindSpotSignalMonitor = this;
                    executorService.execute(runnableFpUnmountActiveBindingRunnable);
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Result.box-impl(obj);
            } else {
                runnableFpUnmountActiveBindingRunnable.run();
            }
            this.mainHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    BlindSpotSignalMonitor.scheduleCleanRebind$lambda$19(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleCleanRebind$lambda$19(BlindSpotSignalMonitor blindSpotSignalMonitor) {
        if (blindSpotSignalMonitor.started) {
            blindSpotSignalMonitor.fpRoutePhaseIfNeeded(blindSpotSignalMonitor.stateMachine.reset(SystemClock.elapsedRealtime()));
            blindSpotSignalMonitor.mainHandler.removeCallbacks(blindSpotSignalMonitor.rebindRunnable);
            blindSpotSignalMonitor.mainHandler.postDelayed(blindSpotSignalMonitor.rebindRunnable, REBIND_BACKOFF_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String msg) {
        BlindSpotDiagLog.INSTANCE.i(this.host, TAG, msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpSubscribeOptionalTelemetryVel() {
        if (this.telemetrySpeedUnsub != null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotSignalMonitor blindSpotSignalMonitor = this;
            VehicleTelemetryController vehicleTelemetryControllerVehicleTelemetry = PluginRegistry.INSTANCE.vehicleTelemetry();
            if (vehicleTelemetryControllerVehicleTelemetry == null) {
                return;
            }
            this.telemetrySpeedUnsub = vehicleTelemetryControllerVehicleTelemetry.observeSpeed(new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda12
                public final Object invoke(Object obj) {
                    return BlindSpotSignalMonitor.subscribeOptionalTelemetrySpeed$lambda$21$lambda$20(this.f$0, ((Float) obj).floatValue());
                }
            });
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit subscribeOptionalTelemetrySpeed$lambda$21$lambda$20(BlindSpotSignalMonitor blindSpotSignalMonitor, float f) {
        if (!blindSpotSignalMonitor.started) {
            return Unit.INSTANCE;
        }
        float fFpTelemetryVelMpsToKmh = BlindSpotSignalMonitorKt.fpTelemetryVelMpsToKmh(f);
        if (Math.abs(fFpTelemetryVelMpsToKmh) > Float.MAX_VALUE || fFpTelemetryVelMpsToKmh < 0.0f || fFpTelemetryVelMpsToKmh > 350.0f) {
            return Unit.INSTANCE;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        blindSpotSignalMonitor.latestTelemetrySpeedKmh = fFpTelemetryVelMpsToKmh;
        blindSpotSignalMonitor.lastTelemetrySpeedAtMs = jElapsedRealtime;
        if (!blindSpotSignalMonitor.signalActiveOrPending) {
            return Unit.INSTANCE;
        }
        blindSpotSignalMonitor.fpMaybeQueueLiveVelReconcile(jElapsedRealtime);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpMaybeQueueLiveVelReconcile(long j) {
        if (j - this.lastActiveSpeedPostAtMs >= ACTIVE_SPEED_POST_MIN_INTERVAL_MS && this.activeSpeedSyncPending.compareAndSet(false, true)) {
            this.lastActiveSpeedPostAtMs = j;
            this.mainHandler.post(this.activeSpeedSyncRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BlindSpotLiveState fpReconcileCachedVelIntoPhaseMachine(long j) {
        ResolvedBlindSpotSpeed resolvedBlindSpotSpeedFpSelectBestSideZoneVel = BlindSpotSignalMonitorKt.fpSelectBestSideZoneVel(this.latestTelemetrySpeedKmh, this.lastTelemetrySpeedAtMs, this.latestPilotSpeedKmh, this.lastPilotSpeedAtMs, j, SPEED_FRESH_WINDOW_MS);
        if (resolvedBlindSpotSpeedFpSelectBestSideZoneVel == null) {
            return null;
        }
        return this.stateMachine.fpOnVelChanged(resolvedBlindSpotSpeedFpSelectBestSideZoneVel.fpFetchVelKmh(), j, resolvedBlindSpotSpeedFpSelectBestSideZoneVel.getSource());
    }

    private final void fpGuardOnDemandTelemetryIfNeeded(long j) {
        Object obj;
        ExecutorService executorService;
        if (this.onDemandTelemetryHandle != null) {
            return;
        }
        if (this.lastTelemetrySpeedAtMs <= 0 || j - this.lastTelemetrySpeedAtMs > ON_DEMAND_TELEMETRY_STALE_MS) {
            if (this.telemetrySpeedUnsub == null) {
                fpSubscribeOptionalTelemetryVel();
            }
            try {
                Result.Companion companion = Result.Companion;
                BlindSpotSignalMonitor blindSpotSignalMonitor = this;
                obj = Result.constructor-impl(PluginRegistry.INSTANCE.vehicleTelemetry());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            final VehicleTelemetryController vehicleTelemetryController = (VehicleTelemetryController) obj;
            if (vehicleTelemetryController == null || (executorService = this.ioExec) == null) {
                return;
            }
            try {
                Result.Companion companion3 = Result.Companion;
                BlindSpotSignalMonitor blindSpotSignalMonitor2 = this;
                executorService.execute(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        BlindSpotSignalMonitor.ensureOnDemandTelemetryIfNeeded$lambda$25$lambda$24(this.f$0, vehicleTelemetryController);
                    }
                });
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensureOnDemandTelemetryIfNeeded$lambda$25$lambda$24(BlindSpotSignalMonitor blindSpotSignalMonitor, VehicleTelemetryController vehicleTelemetryController) {
        if (blindSpotSignalMonitor.started && blindSpotSignalMonitor.signalActiveOrPending && blindSpotSignalMonitor.onDemandTelemetryHandle == null) {
            try {
                Result.Companion companion = Result.Companion;
                Context context = blindSpotSignalMonitor.appContext;
                Intrinsics.checkNotNullExpressionValue(context, "appContext");
                blindSpotSignalMonitor.onDemandTelemetryHandle = vehicleTelemetryController.acquire(context, true);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    private final void fpDropOnDemandTelemetryIfHeld() {
        final AutoCloseable autoCloseable = this.onDemandTelemetryHandle;
        if (autoCloseable == null) {
            return;
        }
        this.onDemandTelemetryHandle = null;
        ExecutorService executorService = this.ioExec;
        if (executorService != null) {
            try {
                Result.Companion companion = Result.Companion;
                BlindSpotSignalMonitor blindSpotSignalMonitor = this;
                executorService.execute(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda11
                    @Override // java.lang.Runnable
                    public final void run() {
                        BlindSpotSignalMonitor.releaseOnDemandTelemetryIfHeld$lambda$28$lambda$27(this.f$0, autoCloseable);
                    }
                });
                Result.constructor-impl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
                return;
            }
        }
        try {
            Result.Companion companion3 = Result.Companion;
            BlindSpotSignalMonitor blindSpotSignalMonitor2 = this;
            autoCloseable.close();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void releaseOnDemandTelemetryIfHeld$lambda$28$lambda$27(BlindSpotSignalMonitor blindSpotSignalMonitor, AutoCloseable autoCloseable) {
        try {
            Result.Companion companion = Result.Companion;
            autoCloseable.close();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void fpQueueWireAsync() {
        ExecutorService executorService = this.ioExec;
        if (executorService == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotSignalMonitor.scheduleBindAsync$lambda$30(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleBindAsync$lambda$30(BlindSpotSignalMonitor blindSpotSignalMonitor) {
        if (!blindSpotSignalMonitor.started || blindSpotSignalMonitor.bound) {
            return;
        }
        try {
            Intent component = new Intent().setComponent(new ComponentName(PILOT_PKG, PILOT_SVC));
            Intrinsics.checkNotNullExpressionValue(component, "setComponent(...)");
            boolean zBindService = blindSpotSignalMonitor.appContext.bindService(component, blindSpotSignalMonitor.pilotConnection, 1);
            blindSpotSignalMonitor.bound = zBindService;
            if (zBindService) {
                blindSpotSignalMonitor.boundAtMs = SystemClock.elapsedRealtime();
                blindSpotSignalMonitor.log("Bound to passive vehicle turn-signal channel");
            } else {
                blindSpotSignalMonitor.log("Passive turn-signal channel unavailable on this head unit");
            }
        } catch (Throwable th) {
            blindSpotSignalMonitor.bound = false;
            blindSpotSignalMonitor.log("Passive turn-signal bind skipped: " + th.getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpBootPilotObserverOnWorker(IBinder iBinder) {
        Throwable th;
        Object obj;
        if (this.started && (this.currentRemoteBinder != iBinder || !this.observerRegistered)) {
            try {
                Companion companion = INSTANCE;
                Context context = this.appContext;
                Intrinsics.checkNotNullExpressionValue(context, "appContext");
                Companion.CachedPilotReflection cachedPilotReflectionFpLocateCachedReflection = companion.fpLocateCachedReflection(context, new BlindSpotSignalMonitor$initPilotObserverOnWorker$ref$1(this));
                if (cachedPilotReflectionFpLocateCachedReflection != null) {
                    Object objInvoke = cachedPilotReflectionFpLocateCachedReflection.fpFetchIPilotAsInterface().invoke(null, iBinder);
                    if (objInvoke != null) {
                        int iFpFetchTxUnityFunc = cachedPilotReflectionFpLocateCachedReflection.fpFetchTxUnityFunc();
                        int iFpFetchTxAutoVel = cachedPilotReflectionFpLocateCachedReflection.fpFetchTxAutoVel();
                        Map<Integer, Class<?>> mapFpFetchMethodReturnTypes = cachedPilotReflectionFpLocateCachedReflection.fpFetchMethodReturnTypes();
                        IBinder iBinder2 = this.currentRemoteBinder;
                        IBinder.DeathRecipient deathRecipient = this.activeDeathRecipient;
                        if (iBinder2 != null && deathRecipient != null) {
                            try {
                                Result.Companion companion2 = Result.Companion;
                                BlindSpotSignalMonitor blindSpotSignalMonitor = this;
                                Result.constructor-impl(Boolean.valueOf(iBinder2.unlinkToDeath(deathRecipient, 0)));
                            } catch (Throwable th2) {
                                try {
                                    Result.Companion companion3 = Result.Companion;
                                    Result.constructor-impl(ResultKt.createFailure(th2));
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        }
                        IBinder.DeathRecipient deathRecipient2 = new IBinder.DeathRecipient() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda7
                            @Override // android.os.IBinder.DeathRecipient
                            public final void binderDied() {
                                this.f$0.fpQueueTidyRebind("binderDied");
                            }
                        };
                        try {
                            Result.Companion companion4 = Result.Companion;
                            BlindSpotSignalMonitor blindSpotSignalMonitor2 = this;
                            iBinder.linkToDeath(deathRecipient2, 0);
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th4) {
                            Result.Companion companion5 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th4));
                        }
                        this.currentRemoteBinder = iBinder;
                        this.activeDeathRecipient = deathRecipient2;
                        try {
                            final BlindSpotSignalMonitor$initPilotObserverOnWorker$watcherBinder$1 blindSpotSignalMonitor$initPilotObserverOnWorker$watcherBinder$1 = new BlindSpotSignalMonitor$initPilotObserverOnWorker$watcherBinder$1(this, deathRecipient2, mapFpFetchMethodReturnTypes, iFpFetchTxUnityFunc, iFpFetchTxAutoVel);
                            blindSpotSignalMonitor$initPilotObserverOnWorker$watcherBinder$1.attachInterface(null, PILOT_WATCHER_DESC);
                            Object objNewProxyInstance = Proxy.newProxyInstance(cachedPilotReflectionFpLocateCachedReflection.getClassLoader(), new Class[]{cachedPilotReflectionFpLocateCachedReflection.fpFetchIWatcher()}, new InvocationHandler() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$$ExternalSyntheticLambda8
                                @Override // java.lang.reflect.InvocationHandler
                                public final Object invoke(Object obj2, Method method, Object[] objArr) {
                                    return BlindSpotSignalMonitor.initPilotObserverOnWorker$lambda$34(blindSpotSignalMonitor$initPilotObserverOnWorker$watcherBinder$1, obj2, method, objArr);
                                }
                            });
                            this.pilotProxy = objInvoke;
                            this.pilotUnregisterMethod = cachedPilotReflectionFpLocateCachedReflection.fpFetchUnregMethod();
                            this.pilotWatcherProxy = objNewProxyInstance;
                            cachedPilotReflectionFpLocateCachedReflection.fpFetchRegMethod().invoke(objInvoke, objNewProxyInstance);
                            this.observerRegistered = true;
                            this.lastPilotCallbackAtMs = SystemClock.elapsedRealtime();
                            log("Passive turn-signal observer registered (txUnity=" + iFpFetchTxUnityFunc + ", txSpeed=" + iFpFetchTxAutoVel + ")");
                            Method methodFpFetchFetchVelMethod = cachedPilotReflectionFpLocateCachedReflection.fpFetchFetchVelMethod();
                            if (methodFpFetchFetchVelMethod != null) {
                                try {
                                    Result.Companion companion6 = Result.Companion;
                                    BlindSpotSignalMonitor blindSpotSignalMonitor3 = this;
                                    obj = Result.constructor-impl(methodFpFetchFetchVelMethod.invoke(objInvoke, null));
                                } catch (Throwable th5) {
                                    Result.Companion companion7 = Result.Companion;
                                    obj = Result.constructor-impl(ResultKt.createFailure(th5));
                                }
                                if (Result.isFailure-impl(obj)) {
                                    obj = null;
                                }
                                Number number = obj instanceof Number ? (Number) obj : null;
                                Float fValueOf = number != null ? Float.valueOf(number.floatValue()) : null;
                                if (fValueOf == null || Math.abs(fValueOf.floatValue()) > Float.MAX_VALUE) {
                                    return;
                                }
                                float fFpPilotVelMpsToKmh = BlindSpotSignalMonitorKt.fpPilotVelMpsToKmh(fValueOf.floatValue());
                                if (Math.abs(fFpPilotVelMpsToKmh) > Float.MAX_VALUE || 0.0f > fFpPilotVelMpsToKmh || fFpPilotVelMpsToKmh > 350.0f) {
                                    return;
                                }
                                this.latestPilotSpeedKmh = fFpPilotVelMpsToKmh;
                                this.lastPilotSpeedAtMs = SystemClock.elapsedRealtime();
                                return;
                            }
                            return;
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    }
                    th = th;
                    log("Init passive turn-signal observer failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                }
            } catch (Throwable th7) {
                th = th7;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Object initPilotObserverOnWorker$lambda$34(BlindSpotSignalMonitor$initPilotObserverOnWorker$watcherBinder$1 blindSpotSignalMonitor$initPilotObserverOnWorker$watcherBinder$1, Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1776922004:
                    if (name.equals("toString")) {
                        return "ZCarPlayBlindSpotWatcher";
                    }
                    break;
                case -1772511108:
                    if (name.equals("asBinder")) {
                        return blindSpotSignalMonitor$initPilotObserverOnWorker$watcherBinder$1;
                    }
                    break;
                case -1295482945:
                    if (name.equals("equals")) {
                        return Boolean.valueOf(obj == (objArr != null ? ArraysKt.firstOrNull(objArr) : null));
                    }
                    break;
                case 147696667:
                    if (name.equals("hashCode")) {
                        return Integer.valueOf(System.identityHashCode(obj));
                    }
                    break;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpEmitBaseReturnVal(Parcel parcel, Class<?> cls) {
        if (cls == null || Intrinsics.areEqual(cls, Void.TYPE)) {
            return;
        }
        if (Intrinsics.areEqual(cls, Boolean.TYPE) || Intrinsics.areEqual(cls, Integer.TYPE) || Intrinsics.areEqual(cls, Byte.TYPE) || Intrinsics.areEqual(cls, Short.TYPE)) {
            parcel.writeInt(0);
            return;
        }
        if (Intrinsics.areEqual(cls, Long.TYPE)) {
            parcel.writeLong(0L);
            return;
        }
        if (Intrinsics.areEqual(cls, Float.TYPE)) {
            parcel.writeFloat(0.0f);
            return;
        }
        if (Intrinsics.areEqual(cls, Double.TYPE)) {
            parcel.writeDouble(0.0d);
        } else if (Intrinsics.areEqual(cls, String.class)) {
            parcel.writeString("");
        } else {
            parcel.writeInt(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpRoutePhaseIfNeeded(BlindSpotLiveState blindSpotLiveState) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        boolean z2 = blindSpotLiveState.fpFetchLiveSide() != BlindSpotSide.NONE;
        this.signalActiveOrPending = z2 || blindSpotLiveState.fpFetchUpcomingTickAtMs() > 0;
        if (z2) {
            fpGuardOnDemandTelemetryIfNeeded(jElapsedRealtime);
        } else {
            fpDropOnDemandTelemetryIfHeld();
        }
        this.mainHandler.removeCallbacks(this.tickRunnable);
        if (blindSpotLiveState.fpFetchUpcomingTickAtMs() > 0) {
            long jFpFetchUpcomingTickAtMs = blindSpotLiveState.fpFetchUpcomingTickAtMs() - jElapsedRealtime;
            if (jFpFetchUpcomingTickAtMs <= 0) {
                this.mainHandler.post(this.tickRunnable);
            } else {
                this.mainHandler.postDelayed(this.tickRunnable, RangesKt.coerceAtLeast(jFpFetchUpcomingTickAtMs, 1L));
            }
        }
        boolean z3 = blindSpotLiveState.fpFetchLiveSide() != this.lastEmitted.fpFetchLiveSide();
        boolean z4 = blindSpotLiveState.fpFetchLowVelPipLive() != this.lastEmitted.fpFetchLowVelPipLive();
        boolean z5 = blindSpotLiveState.fpFetchHazardSuppressed() != this.lastEmitted.fpFetchHazardSuppressed();
        boolean z6 = z2 && (blindSpotLiveState.fpFetchVelKnown() != this.lastEmitted.fpFetchVelKnown() || (blindSpotLiveState.fpFetchVelKnown() && Math.abs(MathKt.roundToInt(blindSpotLiveState.fpFetchVelKmh()) - MathKt.roundToInt(this.lastEmitted.fpFetchVelKmh())) >= 1)) && jElapsedRealtime - this.lastSpeedOnlyEmitAtMs >= HUD_SPEED_EMIT_MIN_INTERVAL_MS;
        if (z2 && blindSpotLiveState.fpFetchFinalLampOnMs() > this.lastEmitted.fpFetchFinalLampOnMs()) {
            z = true;
        }
        if (z3 || z4 || z5 || z6 || z) {
            this.lastEmitted = blindSpotLiveState;
            this.lastSpeedOnlyEmitAtMs = jElapsedRealtime;
            this.onStateChanged.invoke(blindSpotLiveState);
        }
    }
}
