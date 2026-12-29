package com.zcplay.ext.megaphone;

import android.R;
import android.app.Activity;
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
import android.widget.Toast;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.shell.api.ServiceDelegate;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MegaphoneRuntime.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001EB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u0011J\u0006\u0010\"\u001a\u00020\u000fJ\u0006\u0010#\u001a\u00020\u0019J\u0006\u0010$\u001a\u00020\u0015J\u0012\u0010%\u001a\u00020\u000e2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0013J \u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0(2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rJ\u000e\u0010*\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0013J\u000e\u0010+\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u0013J\u000e\u0010,\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0013J\u000e\u0010-\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0013J\u0010\u0010.\u001a\u00020\u000f2\b\b\u0002\u0010/\u001a\u00020\u0019J \u00100\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00132\u0006\u00101\u001a\u00020\b2\b\b\u0002\u00102\u001a\u00020\u0019J \u00103\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00132\u0006\u00104\u001a\u00020\b2\b\b\u0002\u00102\u001a\u00020\u0019J\u000e\u00105\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u0013J\u000e\u00106\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u0013J\u000e\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:J\u0012\u0010;\u001a\u00020\u000f2\b\u0010&\u001a\u0004\u0018\u00010\u0013H\u0002J\u0018\u0010<\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010=\u001a\u00020>H\u0002J\u0018\u0010?\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010@\u001a\u00020\u0005H\u0002J\u0010\u0010A\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u0005H\u0002J\b\u0010C\u001a\u00020\u000fH\u0002J\b\u0010D\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneRuntime;", "", "<init>", "()V", "ACTION_KEEP_ALIVE", "", "TAG", "REQ_RECORD_AUDIO", "", "uiHandler", "Landroid/os/Handler;", "listeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lkotlin/Function1;", "Lcom/zcplay/ext/megaphone/MegaphoneSnapshot;", "", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "appContext", "Landroid/content/Context;", "state", "Lcom/zcplay/ext/megaphone/MegaphoneState;", "levelPercent", "routeSummary", "keepAliveActive", "", "activeEngine", "Lcom/zcplay/ext/megaphone/MegaphoneEngine;", "liveVolume", "liveBoost", "activeToast", "Landroid/widget/Toast;", "attach", "pluginHost", "detach", "isActive", "currentState", "snapshot", "context", "addListener", "Lkotlin/Function0;", "listener", "hasRecordAudioPermission", "requestRecordAudioPermission", "toggleSpeaking", "startSpeaking", "stopSpeaking", "notifySettings", "setVolume", "volume", "notifyHostSettings", "setBoost", "boost", "onSpeakersUpdated", "onConfigChanged", "createServiceDelegate", "Lcom/zcplay/shell/api/ServiceDelegate;", "service", "Landroid/app/Service;", "dispatchSnapshot", "reportStopReasonIfNeeded", "reason", "Lcom/zcplay/ext/megaphone/MegaphoneStopReason;", "showToast", "message", "logInfo", "msg", "startKeepAliveService", "stopKeepAliveService", "MegaphoneKeepAliveDelegate", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphoneRuntime {
    public static final String ACTION_KEEP_ALIVE = "com.zcplay.ext.megaphone.KEEP_ALIVE";
    private static final int REQ_RECORD_AUDIO = 9271;
    private static final String TAG = "ZCarPlay-Megaphone";
    private static volatile MegaphoneEngine activeEngine;
    private static Toast activeToast;
    private static volatile Context appContext;
    private static volatile PluginRuntimeHost host;
    private static volatile boolean keepAliveActive;
    private static volatile int levelPercent;
    public static final MegaphoneRuntime INSTANCE = new MegaphoneRuntime();
    private static final Handler uiHandler = new Handler(Looper.getMainLooper());
    private static final CopyOnWriteArraySet<Function1<MegaphoneSnapshot, Unit>> listeners = new CopyOnWriteArraySet<>();
    private static volatile MegaphoneState state = MegaphoneState.IDLE;
    private static volatile String routeSummary = "";
    private static volatile int liveVolume = 100;
    private static volatile int liveBoost = 1;

    /* JADX INFO: compiled from: MegaphoneRuntime.kt */
    @Metadata(k = MegaphonePrefs.BOOST_MAX, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MegaphoneStopReason.values().length];
            try {
                iArr[MegaphoneStopReason.USER_STOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MegaphoneStopReason.NO_MIC_PERMISSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MegaphoneStopReason.NO_SPEAKER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MegaphoneStopReason.SPEAKER_ROUTE_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MegaphoneStopReason.MIC_OPEN_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MegaphoneStopReason.IO_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private MegaphoneRuntime() {
    }

    public final void attach(PluginRuntimeHost pluginHost) {
        Intrinsics.checkNotNullParameter(pluginHost, "pluginHost");
        host = pluginHost;
        appContext = pluginHost.getApplicationContext();
    }

    public final void detach() {
        fpHaltSpeaking(false);
        listeners.clear();
        host = null;
        appContext = null;
    }

    public final boolean isActive() {
        return state != MegaphoneState.IDLE;
    }

    public final MegaphoneState currentState() {
        return state;
    }

    public static /* synthetic */ MegaphoneSnapshot snapshot$default(MegaphoneRuntime megaphoneRuntime, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = appContext;
        }
        return megaphoneRuntime.snapshot(context);
    }

    public final MegaphoneSnapshot snapshot(Context context) {
        if (context == null) {
            context = appContext;
        }
        return new MegaphoneSnapshot(state, state == MegaphoneState.SPEAKING ? levelPercent : 0, routeSummary, context != null ? MegaphonePrefs.INSTANCE.fpPullGain(context) : 100, context != null ? MegaphonePrefs.INSTANCE.fpPullBoost(context) : 1);
    }

    public final Function0<Unit> addListener(final Function1<? super MegaphoneSnapshot, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        listeners.add(listener);
        return new Function0() { // from class: com.zcplay.ext.megaphone.MegaphoneRuntime$$ExternalSyntheticLambda8
            public final Object invoke() {
                return MegaphoneRuntime.addListener$lambda$0(listener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addListener$lambda$0(Function1 function1) {
        listeners.remove(function1);
        return Unit.INSTANCE;
    }

    public final boolean fpHoldsCaptureSoundGrant(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            MegaphoneRuntime megaphoneRuntime = this;
            obj = Result.constructor-impl(Boolean.valueOf(context.checkSelfPermission("android.permission.RECORD_AUDIO") == 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final void fpReqCaptureSoundGrant(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zFpHornChinese = MegaphonePrefsKt.fpHornChinese(context);
        if (context instanceof Activity) {
            try {
                Result.Companion companion = Result.Companion;
                MegaphoneRuntime megaphoneRuntime = this;
                ((Activity) context).requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, REQ_RECORD_AUDIO);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        fpPresentHint(context, zFpHornChinese ? "请先授予麦克风权限后再使用车外喊话" : "Please grant microphone permission first");
    }

    public final boolean fpFlipSpeaking(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (state != MegaphoneState.IDLE) {
            stopSpeaking$default(this, false, 1, null);
            return false;
        }
        return fpLaunchSpeaking(context);
    }

    public final boolean fpLaunchSpeaking(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        final Context context2 = applicationContext == null ? context : applicationContext;
        if (appContext == null) {
            appContext = context2;
        }
        if (state != MegaphoneState.IDLE) {
            return true;
        }
        if (!fpHoldsCaptureSoundGrant(context)) {
            fpReqCaptureSoundGrant(context);
            return false;
        }
        List<String> listFpPullSpeakers = MegaphonePrefs.INSTANCE.fpPullSpeakers(context2);
        boolean z = !MegaphonePrefs.INSTANCE.fpVerifySpeakersCustomized(context2);
        liveVolume = MegaphonePrefs.INSTANCE.fpPullGain(context2);
        liveBoost = MegaphonePrefs.INSTANCE.fpPullBoost(context2);
        state = MegaphoneState.STARTING;
        levelPercent = 0;
        routeSummary = "";
        fpRouteSnapshot(context2);
        startKeepAliveService();
        final MegaphoneEngine megaphoneEngine = new MegaphoneEngine(new Function0() { // from class: com.zcplay.ext.megaphone.MegaphoneRuntime$$ExternalSyntheticLambda1
            public final Object invoke() {
                return Integer.valueOf(MegaphoneRuntime.liveVolume);
            }
        }, new Function0() { // from class: com.zcplay.ext.megaphone.MegaphoneRuntime$$ExternalSyntheticLambda2
            public final Object invoke() {
                return Integer.valueOf(MegaphoneRuntime.liveBoost);
            }
        }, new Function1() { // from class: com.zcplay.ext.megaphone.MegaphoneRuntime$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return MegaphoneRuntime.startSpeaking$lambda$5((String) obj);
            }
        });
        activeEngine = megaphoneEngine;
        boolean zStart = megaphoneEngine.start(context2, listFpPullSpeakers, z, new Function1() { // from class: com.zcplay.ext.megaphone.MegaphoneRuntime$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return MegaphoneRuntime.startSpeaking$lambda$7(megaphoneEngine, context2, (String) obj);
            }
        }, new Function1() { // from class: com.zcplay.ext.megaphone.MegaphoneRuntime$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return MegaphoneRuntime.startSpeaking$lambda$8(megaphoneEngine, context2, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.zcplay.ext.megaphone.MegaphoneRuntime$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return MegaphoneRuntime.startSpeaking$lambda$10(megaphoneEngine, context2, context, (MegaphoneStopReason) obj);
            }
        });
        if (!zStart) {
            activeEngine = null;
            state = MegaphoneState.IDLE;
            levelPercent = 0;
            stopKeepAliveService();
            fpRouteSnapshot(context2);
        }
        return zStart;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startSpeaking$lambda$5(String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        INSTANCE.fpTraceMeta(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startSpeaking$lambda$7(MegaphoneEngine megaphoneEngine, Context context, String str) {
        Unit unit;
        Intrinsics.checkNotNullParameter(str, "route");
        if (activeEngine != megaphoneEngine) {
            return Unit.INSTANCE;
        }
        MegaphoneRuntime megaphoneRuntime = INSTANCE;
        state = MegaphoneState.SPEAKING;
        routeSummary = str;
        megaphoneRuntime.fpRouteSnapshot(context);
        try {
            Result.Companion companion = Result.Companion;
            PluginRuntimeHost pluginRuntimeHost = host;
            if (pluginRuntimeHost != null) {
                pluginRuntimeHost.notifySettingsChanged();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startSpeaking$lambda$8(MegaphoneEngine megaphoneEngine, Context context, int i) {
        if (activeEngine != megaphoneEngine || state != MegaphoneState.SPEAKING) {
            return Unit.INSTANCE;
        }
        MegaphoneRuntime megaphoneRuntime = INSTANCE;
        levelPercent = i;
        megaphoneRuntime.fpRouteSnapshot(context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit startSpeaking$lambda$10(MegaphoneEngine megaphoneEngine, Context context, Context context2, MegaphoneStopReason megaphoneStopReason) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(megaphoneStopReason, "reason");
        if (activeEngine == megaphoneEngine) {
            MegaphoneRuntime megaphoneRuntime = INSTANCE;
            Unit unit = null;
            activeEngine = null;
            state = MegaphoneState.IDLE;
            levelPercent = 0;
            routeSummary = "";
            megaphoneRuntime.stopKeepAliveService();
            megaphoneRuntime.fpRouteSnapshot(context);
            try {
                Result.Companion companion = Result.Companion;
                PluginRuntimeHost pluginRuntimeHost = host;
                if (pluginRuntimeHost != null) {
                    pluginRuntimeHost.notifySettingsChanged();
                    unit = Unit.INSTANCE;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        INSTANCE.fpDigestHaltReasonIfNeeded(context2, megaphoneStopReason);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void stopSpeaking$default(MegaphoneRuntime megaphoneRuntime, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        megaphoneRuntime.fpHaltSpeaking(z);
    }

    public final void fpHaltSpeaking(boolean z) {
        Unit unit;
        MegaphoneEngine megaphoneEngine = activeEngine;
        Unit unit2 = null;
        activeEngine = null;
        boolean z2 = (state == MegaphoneState.IDLE && megaphoneEngine == null) ? false : true;
        state = MegaphoneState.IDLE;
        levelPercent = 0;
        routeSummary = "";
        try {
            Result.Companion companion = Result.Companion;
            MegaphoneRuntime megaphoneRuntime = this;
            if (megaphoneEngine != null) {
                megaphoneEngine.stop();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        stopKeepAliveService();
        if (z2) {
            fpRouteSnapshot(appContext);
            if (z) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    MegaphoneRuntime megaphoneRuntime2 = this;
                    PluginRuntimeHost pluginRuntimeHost = host;
                    if (pluginRuntimeHost != null) {
                        pluginRuntimeHost.notifySettingsChanged();
                        unit2 = Unit.INSTANCE;
                    }
                    Result.constructor-impl(unit2);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
            }
        }
    }

    public static /* synthetic */ void setVolume$default(MegaphoneRuntime megaphoneRuntime, Context context, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        megaphoneRuntime.setVolume(context, i, z);
    }

    public final void setVolume(Context context, int volume, boolean notifyHostSettings) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (appContext == null) {
            appContext = context;
        }
        int iFpBoundGain = MegaphonePrefs.INSTANCE.fpBoundGain(volume);
        liveVolume = iFpBoundGain;
        if (MegaphonePrefs.INSTANCE.fpPullGain(context) != iFpBoundGain) {
            MegaphonePrefs.INSTANCE.fpStoreGain(context, iFpBoundGain);
            fpRouteSnapshot(context);
        }
        if (notifyHostSettings) {
            try {
                Result.Companion companion = Result.Companion;
                MegaphoneRuntime megaphoneRuntime = this;
                PluginRuntimeHost pluginRuntimeHost = host;
                if (pluginRuntimeHost != null) {
                    pluginRuntimeHost.notifySettingsChanged();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    public static /* synthetic */ void setBoost$default(MegaphoneRuntime megaphoneRuntime, Context context, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        megaphoneRuntime.fpAssignBoost(context, i, z);
    }

    public final void fpAssignBoost(Context context, int i, boolean z) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (appContext == null) {
            appContext = context;
        }
        int iFpBoundBoost = MegaphonePrefs.INSTANCE.fpBoundBoost(i);
        liveBoost = iFpBoundBoost;
        if (MegaphonePrefs.INSTANCE.fpPullBoost(context) != iFpBoundBoost) {
            MegaphonePrefs.INSTANCE.fpStoreBoost(context, iFpBoundBoost);
            fpRouteSnapshot(context);
        }
        if (z) {
            try {
                Result.Companion companion = Result.Companion;
                MegaphoneRuntime megaphoneRuntime = this;
                PluginRuntimeHost pluginRuntimeHost = host;
                if (pluginRuntimeHost != null) {
                    pluginRuntimeHost.notifySettingsChanged();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    public final void fpOpOnSpeakersUpdated(Context context) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        if (state != MegaphoneState.IDLE) {
            fpHaltSpeaking(false);
            fpLaunchSpeaking(context);
        } else {
            fpRouteSnapshot(context);
        }
        try {
            Result.Companion companion = Result.Companion;
            MegaphoneRuntime megaphoneRuntime = this;
            PluginRuntimeHost pluginRuntimeHost = host;
            if (pluginRuntimeHost != null) {
                pluginRuntimeHost.notifySettingsChanged();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final void fpOnSpecChanged(Context context) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (appContext == null) {
            appContext = context;
        }
        if (!MegaphonePrefs.INSTANCE.loadEnabled(context) && state != MegaphoneState.IDLE) {
            fpHaltSpeaking(false);
        } else {
            fpRouteSnapshot(context);
        }
        try {
            Result.Companion companion = Result.Companion;
            MegaphoneRuntime megaphoneRuntime = this;
            PluginRuntimeHost pluginRuntimeHost = host;
            if (pluginRuntimeHost != null) {
                pluginRuntimeHost.notifySettingsChanged();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final ServiceDelegate createServiceDelegate(Service service) {
        Intrinsics.checkNotNullParameter(service, "service");
        return new MegaphoneKeepAliveDelegate(service);
    }

    private final void fpRouteSnapshot(Context context) {
        final MegaphoneSnapshot megaphoneSnapshotSnapshot = snapshot(context);
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            Iterator<Function1<MegaphoneSnapshot, Unit>> it = listeners.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Function1<MegaphoneSnapshot, Unit> next = it.next();
                try {
                    Result.Companion companion = Result.Companion;
                    MegaphoneRuntime megaphoneRuntime = this;
                    next.invoke(megaphoneSnapshotSnapshot);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            return;
        }
        uiHandler.post(new Runnable() { // from class: com.zcplay.ext.megaphone.MegaphoneRuntime$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MegaphoneRuntime.dispatchSnapshot$lambda$19(megaphoneSnapshotSnapshot);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchSnapshot$lambda$19(MegaphoneSnapshot megaphoneSnapshot) {
        Iterator<Function1<MegaphoneSnapshot, Unit>> it = listeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Function1<MegaphoneSnapshot, Unit> next = it.next();
            try {
                Result.Companion companion = Result.Companion;
                next.invoke(megaphoneSnapshot);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpDigestHaltReasonIfNeeded(Context context, MegaphoneStopReason megaphoneStopReason) throws NoWhenBranchMatchedException {
        String str;
        boolean zFpHornChinese = MegaphonePrefsKt.fpHornChinese(context);
        switch (WhenMappings.$EnumSwitchMapping$0[megaphoneStopReason.ordinal()]) {
            case MegaphonePrefs.BOOST_NORMAL /* 1 */:
                str = null;
                break;
            case MegaphonePrefs.BOOST_HIGH /* 2 */:
                str = !zFpHornChinese ? "Microphone permission required" : "缺少麦克风权限，无法开启车外喊话";
                break;
            case MegaphonePrefs.BOOST_MAX /* 3 */:
                str = !zFpHornChinese ? "No outside speaker bus found" : "未找到车外扬声器通道，请在设置中检查通道选择";
                break;
            case MegaphoneCabinMic.SILENT_PEAK /* 4 */:
                str = !zFpHornChinese ? "Failed to route to outside speaker" : "车外扬声器通道绑定失败，请在设置中重新选择";
                break;
            case 5:
                str = !zFpHornChinese ? "Cabin microphone is busy or unavailable" : "车内麦克风正被占用或打开失败，请稍后重试";
                break;
            case 6:
                str = !zFpHornChinese ? "Exterior megaphone audio interrupted" : "车外喊话音频流已中断";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (str == null) {
            return;
        }
        fpTraceMeta("Stopped with reason=" + megaphoneStopReason);
        fpPresentHint(context, str);
    }

    private final void fpPresentHint(final Context context, final String str) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        uiHandler.post(new Runnable() { // from class: com.zcplay.ext.megaphone.MegaphoneRuntime$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                MegaphoneRuntime.showToast$lambda$23(context, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showToast$lambda$23(Context context, String str) {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            Toast toast = activeToast;
            if (toast != null) {
                toast.cancel();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            Toast toastMakeText = Toast.makeText(context, str, 0);
            toastMakeText.show();
            activeToast = toastMakeText;
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpTraceMeta(String str) {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            MegaphoneRuntime megaphoneRuntime = this;
            PluginRuntimeHost pluginRuntimeHost = host;
            if (pluginRuntimeHost != null) {
                pluginRuntimeHost.log(TAG, str);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void startKeepAliveService() {
        Object obj;
        PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost == null || keepAliveActive) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            MegaphoneRuntime megaphoneRuntime = this;
            obj = Result.constructor-impl(Boolean.valueOf(PluginRuntimeHost.startPluginForegroundService$default(pluginRuntimeHost, "megaphone", ACTION_KEEP_ALIVE, (Bundle) null, 4, (Object) null)));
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
                MegaphoneRuntime megaphoneRuntime = this;
                PluginRuntimeHost pluginRuntimeHost = host;
                Result.constructor-impl(pluginRuntimeHost != null ? Boolean.valueOf(pluginRuntimeHost.stopPluginService("megaphone")) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: compiled from: MegaphoneRuntime.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneRuntime$MegaphoneKeepAliveDelegate;", "Lcom/zcplay/shell/api/ServiceDelegate;", "service", "Landroid/app/Service;", "<init>", "(Landroid/app/Service;)V", "onStartCommand", "", "intent", "Landroid/content/Intent;", "flags", "startId", "onDestroy", "", "promoteForeground", "Companion", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
    private static final class MegaphoneKeepAliveDelegate implements ServiceDelegate {
        private static final String CHANNEL_ID = "zcplay_megaphone_fg";
        private static final int NOTIF_ID = 1514884432;
        private final Service service;

        public MegaphoneKeepAliveDelegate(Service service) {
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
            MegaphoneRuntime megaphoneRuntime = MegaphoneRuntime.INSTANCE;
            MegaphoneRuntime.keepAliveActive = false;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0060  */
        private final void promoteForeground() {
            Object obj;
            int iIntValue;
            Notification.Builder builder;
            NotificationManager notificationManager;
            try {
                Result.Companion companion = Result.Companion;
                MegaphoneKeepAliveDelegate megaphoneKeepAliveDelegate = this;
                boolean zFpHornChinese = MegaphonePrefsKt.fpHornChinese(this.service);
                if (Build.VERSION.SDK_INT >= 26 && (notificationManager = (NotificationManager) this.service.getSystemService(NotificationManager.class)) != null && notificationManager.getNotificationChannel(CHANNEL_ID) == null) {
                    NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, zFpHornChinese ? "车外喊话" : "Exterior Megaphone", 1);
                    notificationChannel.setShowBadge(false);
                    notificationChannel.setSound(null, null);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
                ApplicationInfo applicationInfo = this.service.getApplicationInfo();
                if (applicationInfo != null) {
                    Integer numValueOf = Integer.valueOf(applicationInfo.icon);
                    Integer num = numValueOf.intValue() != 0 ? numValueOf : null;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = R.drawable.ic_btn_speak_now;
                    }
                } else {
                    iIntValue = R.drawable.ic_btn_speak_now;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    builder = new Notification.Builder(this.service, CHANNEL_ID);
                } else {
                    builder = new Notification.Builder(this.service);
                }
                Notification notificationBuild = builder.setContentTitle(zFpHornChinese ? "车外喊话进行中" : "Exterior megaphone active").setSmallIcon(iIntValue).setOngoing(true).build();
                Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
                if (Build.VERSION.SDK_INT >= 29) {
                    try {
                        this.service.startForeground(NOTIF_ID, notificationBuild, (RangesKt.coerceAtLeast(this.service.getForegroundServiceType(), 0) & 219) | 128);
                    } catch (RuntimeException unused) {
                        this.service.startForeground(NOTIF_ID, notificationBuild, (RangesKt.coerceAtLeast(this.service.getForegroundServiceType(), 0) & 219) | 1);
                    }
                } else {
                    this.service.startForeground(NOTIF_ID, notificationBuild);
                }
                MegaphoneRuntime megaphoneRuntime = MegaphoneRuntime.INSTANCE;
                MegaphoneRuntime.keepAliveActive = true;
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                MegaphoneRuntime.INSTANCE.fpTraceMeta("Keep-alive FGS failed: " + th2.getClass().getSimpleName() + ": " + th2.getMessage());
            }
        }
    }
}
