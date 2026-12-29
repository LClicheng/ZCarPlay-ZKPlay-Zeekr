package com.zcplay.ext.performance;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.plugin.sdk.VehicleTelemetryController;
import com.zcplay.shell.api.ServiceDelegate;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PerformanceRuntime.kt */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001`B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\rJ\u0006\u00103\u001a\u000200J\u0016\u00104\u001a\u0002002\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u000fJ\u0018\u00107\u001a\u0002002\u0006\u00105\u001a\u00020\u00112\b\u00106\u001a\u0004\u0018\u00010\u000fJ\u0006\u00108\u001a\u00020,J\r\u00109\u001a\u0004\u0018\u00010#¢\u0006\u0002\u0010:J\u000e\u0010;\u001a\u00020<2\u0006\u00106\u001a\u00020\u000fJ\u000e\u0010=\u001a\u00020>2\u0006\u00106\u001a\u00020\u000fJ2\u0010?\u001a\u00020,2\u0006\u00106\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\u00162\u0006\u0010A\u001a\u00020\u00052\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002000CJ\u0006\u0010D\u001a\u000200J\u0006\u0010E\u001a\u000200J\u0010\u0010F\u001a\u0002002\b\u0010G\u001a\u0004\u0018\u00010\u0005J\u0018\u0010H\u001a\u0004\u0018\u00010I2\u0006\u00106\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020\u0005J\u000e\u0010K\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u000fJO\u0010L\u001a\u0002002\u0006\u00106\u001a\u00020\u000f2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010O2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010O2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010O¢\u0006\u0002\u0010SJ\u0010\u0010T\u001a\u0002002\u0006\u00106\u001a\u00020\u000fH\u0002J\b\u0010U\u001a\u000200H\u0002J\u0010\u0010V\u001a\u0002002\u0006\u0010W\u001a\u00020\u000fH\u0002J\b\u0010X\u001a\u000200H\u0002J\b\u0010Y\u001a\u000200H\u0002J\b\u0010Z\u001a\u000200H\u0002J\b\u0010[\u001a\u000200H\u0002J\u000e\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020_R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u001e\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cRF\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0018\u00010!2\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0018\u00010!@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u0002000/X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"Lcom/zcplay/ext/performance/PerformanceRuntime;", "", "<init>", "()V", "ACTION_KEEP_ALIVE", "", "TAG", "ui", "Landroid/os/Handler;", "io", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "appContext", "Landroid/content/Context;", "attachedScreen", "Lcom/zcplay/ext/performance/Screen;", "session", "Lcom/zcplay/ext/performance/TrackSession;", "activeVehicle", "value", "Lcom/zcplay/ext/performance/Target;", "lastTarget", "getLastTarget", "()Lcom/zcplay/ext/performance/Target;", "lastFullFrame", "getLastFullFrame", "()Ljava/lang/String;", "lastCompactFrame", "getLastCompactFrame", "referenceBest", "getReferenceBest", "Lkotlin/Triple;", "Lcom/zcplay/ext/performance/GateLine;", "", "lastCapturedStage", "getLastCapturedStage", "()Lkotlin/Triple;", "soundEngine", "Lcom/zcplay/ext/performance/EngineSoundPlayer;", "bgSampler", "Lcom/zcplay/ext/performance/BackgroundSoundSampler;", "keepAliveActive", "", "lifecycleRegistered", "lifecycleListener", "Lkotlin/Function0;", "", "attach", "pluginHost", "detach", "attachScreen", "screen", "context", "detachScreen", "isTestActive", "currentSessionHeartbeat", "()Ljava/lang/Double;", "resultsStore", "Lcom/zcplay/ext/performance/Results;", "stageStore", "Lcom/zcplay/ext/performance/CustomStageStore;", "startSession", "target", "referenceBestJson", "onError", "Lkotlin/Function1;", "finishSession", "markStartLine", "abortSession", "reasonMessage", "saveCapturedStage", "Lcom/zcplay/ext/performance/CustomStage;", "name", "soundStateJson", "updateSoundConfig", "enabled", "profile", "", "volume", "bgDriving", "mode", "(Landroid/content/Context;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "pushSoundState", "onPluginsChanged", "syncSoundAndKeepAlive", "app", "stopBackgroundSampler", "stopSoundEngine", "startKeepAliveService", "stopKeepAliveService", "createServiceDelegate", "Lcom/zcplay/shell/api/ServiceDelegate;", "service", "Landroid/app/Service;", "PerformanceKeepAliveDelegate", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class PerformanceRuntime {
    public static final String ACTION_KEEP_ALIVE = "com.zcplay.ext.performance.KEEP_ALIVE";
    private static final String TAG = "ZCarPlay-Performance";
    private static volatile Object activeVehicle;
    private static volatile Context appContext;
    private static volatile Screen attachedScreen;
    private static volatile BackgroundSoundSampler bgSampler;
    private static volatile PluginRuntimeHost host;
    private static volatile boolean keepAliveActive;
    private static volatile Triple<GateLine, GateLine, Double> lastCapturedStage;
    private static volatile String lastCompactFrame;
    private static volatile String lastFullFrame;
    private static volatile Target lastTarget;
    private static boolean lifecycleRegistered;
    private static volatile TrackSession session;
    private static volatile EngineSoundPlayer soundEngine;
    public static final PerformanceRuntime INSTANCE = new PerformanceRuntime();
    private static final Handler ui = new Handler(Looper.getMainLooper());
    private static final ExecutorService io = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda12
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return PerformanceRuntime.io$lambda$1(runnable);
        }
    });
    private static volatile String referenceBest = "null";
    private static final Function0<Unit> lifecycleListener = new Function0() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda13
        public final Object invoke() {
            return PerformanceRuntime.lifecycleListener$lambda$3();
        }
    };

    private PerformanceRuntime() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread io$lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "zkperf-runtime-io");
        thread.setDaemon(true);
        return thread;
    }

    public final Target fpFetchFinalDest() {
        return lastTarget;
    }

    public final String fpFetchFinalCompleteSlice() {
        return lastFullFrame;
    }

    public final String fpFetchFinalMiniSlice() {
        return lastCompactFrame;
    }

    public final String fpFetchReferenceBest() {
        return referenceBest;
    }

    public final Triple<GateLine, GateLine, Double> fpFetchFinalCapturedStage() {
        return lastCapturedStage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lifecycleListener$lambda$3() {
        ui.post(new Runnable() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                PerformanceRuntime.lifecycleListener$lambda$3$lambda$2();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lifecycleListener$lambda$3$lambda$2() throws JSONException {
        INSTANCE.fpOpOnPluginsChanged();
    }

    public final void attach(PluginRuntimeHost pluginHost) {
        Intrinsics.checkNotNullParameter(pluginHost, "pluginHost");
        host = pluginHost;
        appContext = pluginHost.getApplicationContext();
        if (!lifecycleRegistered) {
            lifecycleRegistered = true;
            PluginRegistry.INSTANCE.addPluginLifecycleListener(lifecycleListener);
        }
        ui.post(new Runnable() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                PerformanceRuntime.attach$lambda$4();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attach$lambda$4() {
        Context context = appContext;
        if (context == null) {
            return;
        }
        INSTANCE.fpReconcileSoundAndKeepAlive(context);
    }

    public final void detach() {
        Unit unit;
        if (lifecycleRegistered) {
            lifecycleRegistered = false;
            PluginRegistry.INSTANCE.removePluginLifecycleListener(lifecycleListener);
        }
        TrackSession trackSession = session;
        session = null;
        activeVehicle = null;
        try {
            Result.Companion companion = Result.Companion;
            PerformanceRuntime performanceRuntime = this;
            if (trackSession != null) {
                trackSession.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        fpHaltBgSampler();
        fpHaltSoundEngine();
        stopKeepAliveService();
        lastFullFrame = null;
        lastCompactFrame = null;
        lastTarget = null;
        lastCapturedStage = null;
        referenceBest = "null";
        attachedScreen = null;
        host = null;
        appContext = null;
        fpShutdownIo();
    }

    public final void fpMountSurface(Screen screen, Context context) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(context, "context");
        attachedScreen = screen;
        if (appContext == null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                applicationContext = context;
            }
            appContext = applicationContext;
        }
        Context applicationContext2 = context.getApplicationContext();
        if (applicationContext2 != null) {
            context = applicationContext2;
        }
        fpReconcileSoundAndKeepAlive(context);
    }

    public final void fpUnmountSurface(Screen screen, Context context) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(screen, "screen");
        if (attachedScreen == screen) {
            attachedScreen = null;
        }
        if ((context == null || (applicationContext = context.getApplicationContext()) == null) && (applicationContext = appContext) == null) {
            return;
        }
        fpReconcileSoundAndKeepAlive(applicationContext);
    }

    public final boolean fpVerifyTestLive() {
        return session != null;
    }

    public final Double fpActiveSessHeartbeat() {
        TrackSession trackSession = session;
        if (trackSession != null) {
            return Double.valueOf(trackSession.getHeartbeat());
        }
        return null;
    }

    public final Results fpResultsRepo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new Results(new File(context.getNoBackupFilesDir(), "performance/v1"));
    }

    public final CustomStageStore fpStageRepo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new CustomStageStore(new File(context.getNoBackupFilesDir(), "performance/v1/stages.json"));
    }

    public final boolean startSession(Context context, Target target, String referenceBestJson, Function1<? super String, Unit> onError) {
        TrackSession trackSession;
        Object obj;
        String message;
        TrackSession trackSession2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(referenceBestJson, "referenceBestJson");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Context applicationContext = context.getApplicationContext();
        final Context context2 = applicationContext == null ? context : applicationContext;
        appContext = context2;
        if (session != null) {
            return false;
        }
        final VehicleTelemetryController vehicleTelemetryControllerFpOpWheels = SamplingKt.fpOpWheels();
        if (vehicleTelemetryControllerFpOpWheels == null) {
            onError.invoke(SamplingKt.fpAxleHint(true ^ PerformanceLanguageKt.fpOpPerformanceChinese(context2)));
            return false;
        }
        if (!PluginRegistry.INSTANCE.isExtensionLoaded(SamplingKt.PERFORMANCE)) {
            onError.invoke("性能测试授权已结束");
            return false;
        }
        fpHaltBgSampler();
        lastTarget = target;
        referenceBest = referenceBestJson;
        TrackSession trackSession3 = null;
        lastCapturedStage = null;
        final Results resultsFpResultsRepo = fpResultsRepo(context2);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new TrackSession(context2, vehicleTelemetryControllerFpOpWheels, target, PerformancePrefs.INSTANCE.fpPullFractionalPedals(context2), new Function1() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda7
            public final Object invoke(Object obj2) {
                return PerformanceRuntime.startSession$lambda$7(objectRef, (DriveSnapshot) obj2);
            }
        }, new Function0() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda8
            public final Object invoke() {
                return PerformanceRuntime.startSession$lambda$9(objectRef);
            }
        }, new Function2() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda9
            public final Object invoke(Object obj2, Object obj3) {
                return PerformanceRuntime.startSession$lambda$16(objectRef, vehicleTelemetryControllerFpOpWheels, context2, resultsFpResultsRepo, (String) obj2, ((Boolean) obj3).booleanValue());
            }
        });
        if (objectRef.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("track");
            trackSession = null;
        } else {
            trackSession = (TrackSession) objectRef.element;
        }
        session = trackSession;
        activeVehicle = vehicleTelemetryControllerFpOpWheels;
        try {
            Result.Companion companion = Result.Companion;
            PerformanceRuntime performanceRuntime = this;
            if (objectRef.element == null) {
                Intrinsics.throwUninitializedPropertyAccessException("track");
                trackSession2 = null;
            } else {
                trackSession2 = (TrackSession) objectRef.element;
            }
            trackSession2.open();
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            session = null;
            activeVehicle = null;
            try {
                Result.Companion companion3 = Result.Companion;
                PerformanceRuntime performanceRuntime2 = this;
                if (objectRef.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("track");
                } else {
                    trackSession3 = (TrackSession) objectRef.element;
                }
                trackSession3.close();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 == null || (message = th3.getMessage()) == null) {
                message = "车辆服务不可用";
            }
            onError.invoke(message);
            fpReconcileSoundAndKeepAlive(context2);
            return false;
        }
        fpReconcileSoundAndKeepAlive(context2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startSession$lambda$7(Ref.ObjectRef objectRef, DriveSnapshot driveSnapshot) {
        TrackSession trackSession;
        EngineSoundPlayer engineSoundPlayer;
        Intrinsics.checkNotNullParameter(driveSnapshot, "it");
        TrackSession trackSession2 = session;
        if (objectRef.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("track");
            trackSession = null;
        } else {
            trackSession = (TrackSession) objectRef.element;
        }
        if (trackSession2 == trackSession && (engineSoundPlayer = soundEngine) != null) {
            engineSoundPlayer.fpPatchDriveSignal(driveSnapshot);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EngineSoundPlayer startSession$lambda$9(Ref.ObjectRef objectRef) {
        TrackSession trackSession;
        EngineSoundPlayer engineSoundPlayer = soundEngine;
        TrackSession trackSession2 = session;
        if (objectRef.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("track");
            trackSession = null;
        } else {
            trackSession = (TrackSession) objectRef.element;
        }
        if (trackSession2 == trackSession) {
            return engineSoundPlayer;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startSession$lambda$16(final Ref.ObjectRef objectRef, final VehicleTelemetryController vehicleTelemetryController, final Context context, final Results results, final String str, final boolean z) {
        Intrinsics.checkNotNullParameter(str, "frame");
        ui.post(new Runnable() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                PerformanceRuntime.startSession$lambda$16$lambda$15(objectRef, str, z, vehicleTelemetryController, context, results);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSession$lambda$16$lambda$15(Ref.ObjectRef objectRef, final String str, boolean z, VehicleTelemetryController vehicleTelemetryController, Context context, final Results results) {
        TrackSession trackSession;
        TrackSession trackSession2;
        TrackSession trackSession3;
        TrackSession trackSession4;
        Object obj;
        if (objectRef.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("track");
            trackSession = null;
        } else {
            trackSession = (TrackSession) objectRef.element;
        }
        if (trackSession != session) {
            return;
        }
        String strFpToMiniDashSlice = ResultsKt.fpToMiniDashSlice(str);
        PerformanceRuntime performanceRuntime = INSTANCE;
        lastFullFrame = str;
        lastCompactFrame = strFpToMiniDashSlice;
        if (z) {
            if (objectRef.element == null) {
                Intrinsics.throwUninitializedPropertyAccessException("track");
                trackSession2 = null;
            } else {
                trackSession2 = (TrackSession) objectRef.element;
            }
            Pair<GateLine, GateLine> pairFpOpCapturedStageCandidate = trackSession2.fpOpCapturedStageCandidate();
            if (objectRef.element == null) {
                Intrinsics.throwUninitializedPropertyAccessException("track");
                trackSession3 = null;
            } else {
                trackSession3 = (TrackSession) objectRef.element;
            }
            double dFpOpCapturedDistanceM = trackSession3.fpOpCapturedDistanceM();
            if (pairFpOpCapturedStageCandidate != null) {
                lastCapturedStage = new Triple<>(pairFpOpCapturedStageCandidate.getFirst(), pairFpOpCapturedStageCandidate.getSecond(), Double.valueOf(dFpOpCapturedDistanceM));
            }
            if (objectRef.element == null) {
                Intrinsics.throwUninitializedPropertyAccessException("track");
                trackSession4 = null;
            } else {
                trackSession4 = (TrackSession) objectRef.element;
            }
            trackSession4.close();
            session = null;
            activeVehicle = null;
            if (!PluginRegistry.INSTANCE.isExtensionLoaded(SamplingKt.PERFORMANCE)) {
                performanceRuntime.fpAbortSess("性能测试授权已结束");
                return;
            }
            if (SamplingKt.fpOpWheels() != vehicleTelemetryController) {
                performanceRuntime.fpAbortSess(SamplingKt.fpAxleHint(!PerformanceLanguageKt.fpOpPerformanceChinese(context)));
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(new JSONObject(str).optString("phase"));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = "";
            }
            if (Intrinsics.areEqual((String) obj, "DONE")) {
                io.execute(new Runnable() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda14
                    @Override // java.lang.Runnable
                    public final void run() {
                        PerformanceRuntime.startSession$lambda$16$lambda$15$lambda$14(results, str);
                    }
                });
            }
            Screen screen = attachedScreen;
            if (screen != null) {
                screen.onRuntimeFrame(str, strFpToMiniDashSlice, true);
            }
            INSTANCE.fpReconcileSoundAndKeepAlive(context);
            return;
        }
        Screen screen2 = attachedScreen;
        if (screen2 != null) {
            screen2.onRuntimeFrame(str, strFpToMiniDashSlice, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSession$lambda$16$lambda$15$lambda$14(Results results, String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            results.save(str);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            ui.post(new Runnable() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    PerformanceRuntime.startSession$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSession$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12() {
        Screen screen = attachedScreen;
        if (screen != null) {
            screen.onRuntimeToast("保存成绩失败，请检查可用空间");
        }
    }

    public final void finishSession() {
        TrackSession trackSession = session;
        if (trackSession != null) {
            trackSession.finish();
        }
    }

    public final void fpFlagLaunchLine() {
        TrackSession trackSession = session;
        if (trackSession != null) {
            trackSession.fpFlagLaunchLine();
        }
    }

    public final void fpAbortSess(String str) {
        Screen screen;
        Unit unit;
        TrackSession trackSession = session;
        session = null;
        activeVehicle = null;
        try {
            Result.Companion companion = Result.Companion;
            PerformanceRuntime performanceRuntime = this;
            if (trackSession != null) {
                trackSession.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        lastFullFrame = null;
        lastCompactFrame = null;
        Context context = appContext;
        if (context != null) {
            fpReconcileSoundAndKeepAlive(context);
        }
        if (str == null || (screen = attachedScreen) == null) {
            return;
        }
        screen.onRuntimeAborted(str);
    }

    public final CustomStage fpStoreCapturedStage(Context context, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "name");
        Triple<GateLine, GateLine, Double> triple = lastCapturedStage;
        if (triple == null) {
            return null;
        }
        CustomStage customStageSave = fpStageRepo(context).save(str, (GateLine) triple.getFirst(), (GateLine) triple.getSecond(), ((Number) triple.getThird()).doubleValue());
        lastCapturedStage = null;
        return customStageSave;
    }

    public final String fpSoundPhaseJson(Context context) throws JSONException {
        String activeChannelLabel;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        boolean zFpPullSoundEnabled = PerformancePrefs.INSTANCE.fpPullSoundEnabled(context);
        int iFpPullSoundProfile = PerformancePrefs.INSTANCE.fpPullSoundProfile(context);
        int iFpPullSoundGain = PerformancePrefs.INSTANCE.fpPullSoundGain(context);
        boolean zFpPullSoundBgDriving = PerformancePrefs.INSTANCE.fpPullSoundBgDriving(context);
        boolean zFpVerifySpatialUpmixInstalled = EngineSoundPlayer.INSTANCE.fpVerifySpatialUpmixInstalled();
        EngineSoundPlayer engineSoundPlayer = soundEngine;
        if (engineSoundPlayer == null || (activeChannelLabel = engineSoundPlayer.getActiveChannelLabel()) == null) {
            activeChannelLabel = "待机";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enabled", zFpPullSoundEnabled);
        jSONObject.put("profile", iFpPullSoundProfile);
        jSONObject.put("volume", iFpPullSoundGain);
        jSONObject.put("mode", PerformancePrefs.INSTANCE.fpPullDriveProfile(context).ordinal());
        jSONObject.put("bgDriving", zFpPullSoundBgDriving);
        jSONObject.put("surroundLoaded", zFpVerifySpatialUpmixInstalled);
        jSONObject.put("channel", activeChannelLabel);
        boolean z = false;
        if (engineSoundPlayer != null && engineSoundPlayer.isRunning()) {
            z = true;
        }
        jSONObject.put("running", z);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ void updateSoundConfig$default(PerformanceRuntime performanceRuntime, Context context, Boolean bool, Integer num, Integer num2, Boolean bool2, Integer num3, int i, Object obj) throws JSONException {
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        if ((i & 16) != 0) {
            bool2 = null;
        }
        if ((i & 32) != 0) {
            num3 = null;
        }
        performanceRuntime.fpPatchSoundSpec(context, bool, num, num2, bool2, num3);
    }

    public final void fpPatchSoundSpec(Context context, Boolean bool, Integer num, Integer num2, Boolean bool2, Integer num3) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        appContext = context;
        if (bool != null) {
            PerformancePrefs.INSTANCE.fpStoreSoundEnabled(context, bool.booleanValue());
        }
        if (num3 != null) {
            PerformancePrefs.INSTANCE.fpStoreDriveProfile(context, DriveMode.INSTANCE.fromId(num3.intValue()));
        }
        if (num != null) {
            PerformancePrefs.INSTANCE.fpStoreSoundProfile(context, num.intValue());
        }
        if (num2 != null) {
            PerformancePrefs.INSTANCE.fpStoreSoundGain(context, num2.intValue());
        }
        if (bool2 != null) {
            PerformancePrefs.INSTANCE.fpStoreSoundBgDriving(context, bool2.booleanValue());
        }
        fpReconcileSoundAndKeepAlive(context);
        fpOfferSoundPhase(context);
    }

    private final void fpOfferSoundPhase(Context context) throws JSONException {
        final Screen screen = attachedScreen;
        if (screen == null) {
            return;
        }
        final String strFpSoundPhaseJson = fpSoundPhaseJson(context);
        ui.post(new Runnable() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                screen.onSoundStateChanged(strFpSoundPhaseJson);
            }
        });
    }

    private final void fpOpOnPluginsChanged() throws JSONException {
        Context context = appContext;
        if (context == null) {
            return;
        }
        if (!PluginRegistry.INSTANCE.isExtensionLoaded(SamplingKt.PERFORMANCE) || SamplingKt.fpOpWheels() == null) {
            if (session != null) {
                fpAbortSess(SamplingKt.fpOpWheels() == null ? SamplingKt.fpAxleHint(!PerformanceLanguageKt.fpOpPerformanceChinese(context)) : "性能测试授权已结束");
            }
            fpHaltBgSampler();
            fpHaltSoundEngine();
            stopKeepAliveService();
            return;
        }
        EngineSoundPlayer engineSoundPlayer = soundEngine;
        if (engineSoundPlayer != null) {
            engineSoundPlayer.fpOpPluginsChanged();
        }
        fpReconcileSoundAndKeepAlive(context);
        fpOfferSoundPhase(context);
    }

    private final void fpReconcileSoundAndKeepAlive(final Context context) {
        boolean zIsExtensionLoaded = PluginRegistry.INSTANCE.isExtensionLoaded(SamplingKt.PERFORMANCE);
        VehicleTelemetryController vehicleTelemetryControllerFpOpWheels = zIsExtensionLoaded ? SamplingKt.fpOpWheels() : null;
        boolean z = session != null;
        boolean z2 = attachedScreen != null;
        boolean zFpPullSoundEnabled = PerformancePrefs.INSTANCE.fpPullSoundEnabled(context);
        boolean zFpPullSoundBgDriving = PerformancePrefs.INSTANCE.fpPullSoundBgDriving(context);
        int iFpPullSoundProfile = PerformancePrefs.INSTANCE.fpPullSoundProfile(context);
        int iFpPullSoundGain = PerformancePrefs.INSTANCE.fpPullSoundGain(context);
        if (zIsExtensionLoaded && vehicleTelemetryControllerFpOpWheels != null && zFpPullSoundEnabled && (z || zFpPullSoundBgDriving || z2)) {
            EngineSoundPlayer engineSoundPlayer = soundEngine;
            if (engineSoundPlayer == null) {
                engineSoundPlayer = new EngineSoundPlayer(context, host, new Function1() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return PerformanceRuntime.syncSoundAndKeepAlive$lambda$22(context, (String) obj);
                    }
                });
                soundEngine = engineSoundPlayer;
            }
            engineSoundPlayer.fpPatchPrefs(iFpPullSoundProfile, iFpPullSoundGain, PerformancePrefs.INSTANCE.fpPullDriveProfile(context));
            engineSoundPlayer.start();
            if (!z && bgSampler == null) {
                final EngineSoundPlayer engineSoundPlayer2 = engineSoundPlayer;
                BackgroundSoundSampler backgroundSoundSampler = new BackgroundSoundSampler(context, vehicleTelemetryControllerFpOpWheels, new Function0() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return Boolean.valueOf(PerformanceRuntime.syncSoundAndKeepAlive$lambda$24(context));
                    }
                }, new Function3() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PerformanceRuntime.syncSoundAndKeepAlive$lambda$25(engineSoundPlayer2, ((Long) obj).longValue(), (Double) obj2, (Double) obj3);
                    }
                }, new Function1() { // from class: com.zcplay.ext.performance.PerformanceRuntime$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj) {
                        return PerformanceRuntime.syncSoundAndKeepAlive$lambda$26(engineSoundPlayer2, (DriveSnapshot) obj);
                    }
                });
                if (backgroundSoundSampler.start()) {
                    bgSampler = backgroundSoundSampler;
                } else {
                    backgroundSoundSampler.close();
                }
            }
        } else {
            fpHaltBgSampler();
            fpHaltSoundEngine();
        }
        if (zIsExtensionLoaded && (z || (vehicleTelemetryControllerFpOpWheels != null && zFpPullSoundEnabled && zFpPullSoundBgDriving))) {
            startKeepAliveService();
        } else {
            stopKeepAliveService();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit syncSoundAndKeepAlive$lambda$22(Context context, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(str, "it");
        INSTANCE.fpOfferSoundPhase(context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean syncSoundAndKeepAlive$lambda$24(Context context) {
        return PerformancePrefs.INSTANCE.fpPullFractionalPedals(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit syncSoundAndKeepAlive$lambda$25(EngineSoundPlayer engineSoundPlayer, long j, Double d, Double d2) {
        if (session == null && soundEngine == engineSoundPlayer) {
            engineSoundPlayer.fpPatchPedals(j, d, d2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit syncSoundAndKeepAlive$lambda$26(EngineSoundPlayer engineSoundPlayer, DriveSnapshot driveSnapshot) {
        Intrinsics.checkNotNullParameter(driveSnapshot, "it");
        if (session == null && soundEngine == engineSoundPlayer) {
            engineSoundPlayer.fpPatchDriveSignal(driveSnapshot);
        }
        return Unit.INSTANCE;
    }

    private final void fpHaltBgSampler() {
        BackgroundSoundSampler backgroundSoundSampler = bgSampler;
        Unit unit = null;
        bgSampler = null;
        try {
            Result.Companion companion = Result.Companion;
            PerformanceRuntime performanceRuntime = this;
            if (backgroundSoundSampler != null) {
                backgroundSoundSampler.close();
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void fpHaltSoundEngine() {
        EngineSoundPlayer engineSoundPlayer = soundEngine;
        Unit unit = null;
        soundEngine = null;
        try {
            Result.Companion companion = Result.Companion;
            PerformanceRuntime performanceRuntime = this;
            if (engineSoundPlayer != null) {
                engineSoundPlayer.stop();
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void startKeepAliveService() {
        PluginRuntimeHost pluginRuntimeHost;
        Object obj;
        if (keepAliveActive || (pluginRuntimeHost = host) == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            PerformanceRuntime performanceRuntime = this;
            obj = Result.constructor-impl(Boolean.valueOf(PluginRuntimeHost.startPluginForegroundService$default(pluginRuntimeHost, SamplingKt.PERFORMANCE, ACTION_KEEP_ALIVE, (Bundle) null, 4, (Object) null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        if (((Boolean) obj).booleanValue()) {
            keepAliveActive = true;
        }
    }

    private final void stopKeepAliveService() {
        if (keepAliveActive) {
            keepAliveActive = false;
            try {
                Result.Companion companion = Result.Companion;
                PerformanceRuntime performanceRuntime = this;
                PluginRuntimeHost pluginRuntimeHost = host;
                Result.constructor-impl(pluginRuntimeHost != null ? Boolean.valueOf(pluginRuntimeHost.stopPluginService(SamplingKt.PERFORMANCE)) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    public final ServiceDelegate createServiceDelegate(Service service) {
        Intrinsics.checkNotNullParameter(service, "service");
        return new PerformanceKeepAliveDelegate(service);
    }

    /* JADX INFO: compiled from: PerformanceRuntime.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/zcplay/ext/performance/PerformanceRuntime$PerformanceKeepAliveDelegate;", "Lcom/zcplay/shell/api/ServiceDelegate;", "service", "Landroid/app/Service;", "<init>", "(Landroid/app/Service;)V", "onStartCommand", "", "intent", "Landroid/content/Intent;", "flags", "startId", "onDestroy", "", "promoteForeground", "Companion", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
    private static final class PerformanceKeepAliveDelegate implements ServiceDelegate {
        private static final String CHANNEL_ID = "zcplay_performance_fg";
        private static final int NOTIF_ID = 1514885190;
        private final Service service;

        public PerformanceKeepAliveDelegate(Service service) {
            Intrinsics.checkNotNullParameter(service, "service");
            this.service = service;
        }

        public IBinder onBind(Intent intent) {
            return super.onBind(intent);
        }

        public void onCreate() {
            super.onCreate();
        }

        public void onTaskRemoved(Intent intent) {
            super.onTaskRemoved(intent);
        }

        public boolean onUnbind(Intent intent) {
            return super.onUnbind(intent);
        }

        public int onStartCommand(Intent intent, int flags, int startId) {
            promoteForeground();
            return 2;
        }

        public void onDestroy() {
            PerformanceRuntime performanceRuntime = PerformanceRuntime.INSTANCE;
            PerformanceRuntime.keepAliveActive = false;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0063  */
        private final void promoteForeground() {
            Object obj;
            int iIntValue;
            Notification.Builder builder;
            String str;
            NotificationManager notificationManager;
            Unit unit = null;
            try {
                Result.Companion companion = Result.Companion;
                PerformanceKeepAliveDelegate performanceKeepAliveDelegate = this;
                boolean zFpOpPerformanceChinese = PerformanceLanguageKt.fpOpPerformanceChinese(this.service);
                if (Build.VERSION.SDK_INT >= 26 && (notificationManager = (NotificationManager) this.service.getSystemService(NotificationManager.class)) != null && notificationManager.getNotificationChannel(CHANNEL_ID) == null) {
                    NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, zFpOpPerformanceChinese ? "性能测试与模拟声浪" : "ZCarPlay Performance & Engine Sound", 1);
                    notificationChannel.setShowBadge(false);
                    notificationChannel.setSound(null, null);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
                ApplicationInfo applicationInfo = this.service.getApplicationInfo();
                if (applicationInfo != null) {
                    Integer numValueOf = Integer.valueOf(applicationInfo.icon);
                    if (numValueOf.intValue() == 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = R.drawable.ic_media_play;
                    }
                } else {
                    iIntValue = R.drawable.ic_media_play;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    builder = new Notification.Builder(this.service, CHANNEL_ID);
                } else {
                    builder = new Notification.Builder(this.service);
                }
                if (PerformanceRuntime.session != null) {
                    str = zFpOpPerformanceChinese ? "性能测试后台记录中" : "ZCarPlay Performance active";
                } else {
                    str = zFpOpPerformanceChinese ? "驾驶模拟声浪运行中" : "Engine sound active";
                }
                Notification notificationBuild = builder.setContentTitle(str).setSmallIcon(iIntValue).setOngoing(true).build();
                Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
                if (Build.VERSION.SDK_INT < 29) {
                    this.service.startForeground(NOTIF_ID, notificationBuild);
                } else {
                    int iCoerceAtLeast = RangesKt.coerceAtLeast(this.service.getForegroundServiceType(), 0) & 219;
                    int i = iCoerceAtLeast | 1;
                    try {
                        this.service.startForeground(NOTIF_ID, notificationBuild, iCoerceAtLeast | 3);
                    } catch (RuntimeException unused) {
                        this.service.startForeground(NOTIF_ID, notificationBuild, i);
                    }
                }
                PerformanceRuntime performanceRuntime = PerformanceRuntime.INSTANCE;
                PerformanceRuntime.keepAliveActive = true;
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    PerformanceKeepAliveDelegate performanceKeepAliveDelegate2 = this;
                    PluginRuntimeHost pluginRuntimeHost = PerformanceRuntime.host;
                    if (pluginRuntimeHost != null) {
                        pluginRuntimeHost.log("ZCarPlay-Performance", "Keep-alive FGS failed: " + th2.getClass().getSimpleName() + ": " + th2.getMessage());
                        unit = Unit.INSTANCE;
                    }
                    Result.constructor-impl(unit);
                } catch (Throwable th3) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th3));
                }
            }
        }
    }
}
