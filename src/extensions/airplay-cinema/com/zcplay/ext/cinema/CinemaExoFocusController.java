package com.zcplay.ext.cinema;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaAudioPipeline.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b)\b\u0000\u0018\u0000 V2\u00020\u0001:\u0001VB»\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\b\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\b\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\r\u00104\u001a\u00020\tH\u0000¢\u0006\u0002\b5J\r\u00106\u001a\u00020\u000eH\u0000¢\u0006\u0002\b7J \u00108\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u0017H\u0002J\u0012\u0010<\u001a\u00020\u000e2\b\b\u0002\u0010;\u001a\u00020\u0017H\u0002J\b\u0010=\u001a\u00020\nH\u0002J\u0018\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\t2\u0006\u0010@\u001a\u00020\u000eH\u0002J\u0010\u0010A\u001a\u00020\u000e2\b\b\u0002\u0010B\u001a\u00020\u000eJ\u000e\u0010C\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u000eJ\u000e\u0010E\u001a\u00020\n2\u0006\u0010F\u001a\u00020\u0006J\u0006\u0010G\u001a\u00020\nJ\u0015\u0010H\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u0006H\u0000¢\u0006\u0002\bJJ\r\u0010K\u001a\u00020\u000eH\u0000¢\u0006\u0002\bLJ\u0006\u0010M\u001a\u00020\nJ\u001a\u0010N\u001a\u00020\n2\u0006\u0010O\u001a\u00020\u00172\b\b\u0002\u0010P\u001a\u00020\u000eH\u0002J\b\u0010Q\u001a\u00020\nH\u0002J\u0017\u0010R\u001a\u0004\u0018\u00010\u00062\u0006\u0010S\u001a\u00020\u000eH\u0002¢\u0006\u0002\u0010TJ\b\u0010U\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0006@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u00103¨\u0006W"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaExoFocusController;", "", "context", "Landroid/content/Context;", "audioFocusModeProvider", "Lkotlin/Function0;", "", "onGainChanged", "Lkotlin/Function1;", "", "", "onPauseForYield", "onResumeAfterReclaim", "onMuteStateChanged", "", "onLog", "", "systemAudioSnapshotProvider", "Lcom/zcplay/ext/cinema/CinemaSystemAudioSnapshot;", "carPlayBridgeProvider", "Lcom/zcplay/ext/cinema/CarPlayAudioCoexistenceSnapshot;", "onExternalMixActiveChanged", "nowMsProvider", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "mainHandler$delegate", "Lkotlin/Lazy;", "focusRequest", "Landroid/media/AudioFocusRequest;", "legacyFocusListener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "focusHeld", "focusRegisteredWithSystem", "interruptedByNavigation", "interruptedByTransient", "permanentLossConfirmed", "recoveryAttempts", "playbackActive", "manualReclaimUntilMs", "lastNotifiedMuted", "recoveryRunnable", "Ljava/lang/Runnable;", "focusGain", "value", "systemAbandonCallCountForTest", "getSystemAbandonCallCountForTest$ext_airplay_cinema", "()I", "currentFocusGain", "currentFocusGain$ext_airplay_cinema", "isMutedByFocusLoss", "isMutedByFocusLoss$ext_airplay_cinema", "isCarPlayMediaBlocking", "snap", "bridge", "nowMs", "isCarPlayAudioActiveNow", "publishExternalMixStateLocked", "setGainLocked", "gain", "muted", "onPlaybackRequested", "manualReclaim", "onPlaybackStoppedOrPaused", "releaseFocus", "onFocusModeChanged", "newMode", "reclaimManually", "handleAudioFocusChange", "focusChange", "handleAudioFocusChange$ext_airplay_cinema", "pollNavigationRecoveryStep", "pollNavigationRecoveryStep$ext_airplay_cinema", "release", "scheduleRecoveryWatchdog", "delayMs", "resetCounter", "cancelRecoveryWatchdog", "requestMediaFocus", "reclaiming", "(Z)Ljava/lang/Integer;", "abandonMediaFocus", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaExoFocusController {
    private static final long CARPLAY_MUSIC_GRANT_GRACE_MS = 3500;
    private static final long MANUAL_RECLAIM_GRACE_MS = 1500;
    private static final int MAX_RECOVERY_ATTEMPTS = 40;
    private static final float NAV_DUCK_GAIN = 0.3f;
    private static final long NAV_END_SETTLE_MS = 250;
    private static final long NAV_RECOVERY_INITIAL_DELAY_MS = 500;
    private static final long NAV_RECOVERY_POLL_INTERVAL_MS = 450;
    private final Function0<Integer> audioFocusModeProvider;
    private final Function0<CarPlayAudioCoexistenceSnapshot> carPlayBridgeProvider;
    private final Context context;
    private volatile float focusGain;
    private boolean focusHeld;
    private boolean focusRegisteredWithSystem;
    private AudioFocusRequest focusRequest;
    private boolean interruptedByNavigation;
    private boolean interruptedByTransient;
    private boolean lastNotifiedMuted;
    private AudioManager.OnAudioFocusChangeListener legacyFocusListener;

    /* JADX INFO: renamed from: mainHandler$delegate, reason: from kotlin metadata */
    private final Lazy mainHandler;
    private long manualReclaimUntilMs;
    private final Function0<Long> nowMsProvider;
    private final Function1<Boolean, Unit> onExternalMixActiveChanged;
    private final Function1<Float, Unit> onGainChanged;
    private final Function1<String, Unit> onLog;
    private final Function1<Boolean, Unit> onMuteStateChanged;
    private final Function0<Unit> onPauseForYield;
    private final Function0<Unit> onResumeAfterReclaim;
    private boolean permanentLossConfirmed;
    private boolean playbackActive;
    private int recoveryAttempts;
    private final Runnable recoveryRunnable;
    private int systemAbandonCallCountForTest;
    private final Function0<CinemaSystemAudioSnapshot> systemAudioSnapshotProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public CinemaExoFocusController(Context context, Function0<Integer> function0, Function1<? super Float, Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Function1<? super Boolean, Unit> function4, Function1<? super String, Unit> function5, Function0<CinemaSystemAudioSnapshot> function6, Function0<CarPlayAudioCoexistenceSnapshot> function7, Function1<? super Boolean, Unit> function8, Function0<Long> function9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "audioFocusModeProvider");
        Intrinsics.checkNotNullParameter(function1, "onGainChanged");
        Intrinsics.checkNotNullParameter(function2, "onPauseForYield");
        Intrinsics.checkNotNullParameter(function3, "onResumeAfterReclaim");
        Intrinsics.checkNotNullParameter(function4, "onMuteStateChanged");
        Intrinsics.checkNotNullParameter(function5, "onLog");
        Intrinsics.checkNotNullParameter(function6, "systemAudioSnapshotProvider");
        Intrinsics.checkNotNullParameter(function7, "carPlayBridgeProvider");
        Intrinsics.checkNotNullParameter(function8, "onExternalMixActiveChanged");
        Intrinsics.checkNotNullParameter(function9, "nowMsProvider");
        this.context = context;
        this.audioFocusModeProvider = function0;
        this.onGainChanged = function1;
        this.onPauseForYield = function2;
        this.onResumeAfterReclaim = function3;
        this.onMuteStateChanged = function4;
        this.onLog = function5;
        this.systemAudioSnapshotProvider = function6;
        this.carPlayBridgeProvider = function7;
        this.onExternalMixActiveChanged = function8;
        this.nowMsProvider = function9;
        this.mainHandler = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.cinema.CinemaExoFocusController$$ExternalSyntheticLambda5
            public final Object invoke() {
                return CinemaExoFocusController.mainHandler_delegate$lambda$5(this.f$0);
            }
        });
        this.recoveryRunnable = new Runnable() { // from class: com.zcplay.ext.cinema.CinemaExoFocusController$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.pollNavigationRecoveryStep$ext_airplay_cinema();
            }
        };
        this.focusGain = 1.0f;
    }

    public /* synthetic */ CinemaExoFocusController(final Context context, Function0 function0, Function1 function1, Function0 function2, Function0 function3, Function1 function4, Function1 function5, Function0 function6, Function0 function7, Function1 function8, Function0 function9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function0, function1, function2, function3, function4, function5, (i & 128) != 0 ? new Function0() { // from class: com.zcplay.ext.cinema.CinemaExoFocusController$$ExternalSyntheticLambda1
            public final Object invoke() {
                return CinemaExoFocusController._init_$lambda$0(context);
            }
        } : function6, (i & 256) != 0 ? new Function0() { // from class: com.zcplay.ext.cinema.CinemaExoFocusController$$ExternalSyntheticLambda2
            public final Object invoke() {
                return CinemaExoFocusController._init_$lambda$1();
            }
        } : function7, (i & 512) != 0 ? new Function1() { // from class: com.zcplay.ext.cinema.CinemaExoFocusController$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return CinemaExoFocusController._init_$lambda$2(((Boolean) obj).booleanValue());
            }
        } : function8, (i & 1024) != 0 ? new Function0() { // from class: com.zcplay.ext.cinema.CinemaExoFocusController$$ExternalSyntheticLambda4
            public final Object invoke() {
                return Long.valueOf(System.currentTimeMillis());
            }
        } : function9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaSystemAudioSnapshot _init_$lambda$0(Context context) {
        return CinemaAudioPipeline.INSTANCE.fpProbeSysSound(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarPlayAudioCoexistenceSnapshot _init_$lambda$1() {
        return CinemaCarPlayBridge.INSTANCE.fpScanSnapshot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(boolean z) {
        CinemaCarPlayBridge.INSTANCE.fpAssignExoSoundLive(z);
        return Unit.INSTANCE;
    }

    private final Handler fpFetchMainProc() {
        return (Handler) this.mainHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler mainHandler_delegate$lambda$5(CinemaExoFocusController cinemaExoFocusController) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Looper mainLooper = Looper.getMainLooper();
            obj = Result.constructor-impl(mainLooper != null ? new Handler(mainLooper) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (Handler) (Result.isFailure-impl(obj) ? null : obj);
    }

    /* JADX INFO: renamed from: getSystemAbandonCallCountForTest$ext_airplay_cinema, reason: from getter */
    public final int getSystemAbandonCallCountForTest() {
        return this.systemAbandonCallCountForTest;
    }

    /* JADX INFO: renamed from: currentFocusGain$ext_airplay_cinema, reason: from getter */
    public final float getFocusGain() {
        return this.focusGain;
    }

    public final boolean isMutedByFocusLoss$ext_airplay_cinema() {
        return this.focusGain <= 0.001f || this.permanentLossConfirmed;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    private final boolean fpVerifyAutoStreamMediaBlocking(CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot, CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot, long j) {
        boolean z;
        if (carPlayAudioCoexistenceSnapshot.fpFetchFinalAutoStreamTrackGrantedAtMs() > 0) {
            long jFpFetchFinalAutoStreamTrackGrantedAtMs = j - carPlayAudioCoexistenceSnapshot.fpFetchFinalAutoStreamTrackGrantedAtMs();
            if (0 > jFpFetchFinalAutoStreamTrackGrantedAtMs || jFpFetchFinalAutoStreamTrackGrantedAtMs >= 3501) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        return carPlayAudioCoexistenceSnapshot.fpFetchAutoStreamMediaLive() || z || cinemaSystemAudioSnapshot.fpFetchLiveMediaTrackTally() > ((!this.playbackActive || (this.focusGain > 0.001f ? 1 : (this.focusGain == 0.001f ? 0 : -1)) <= 0 || this.permanentLossConfirmed) ? 0 : 1);
    }

    static /* synthetic */ boolean isCarPlayAudioActiveNow$default(CinemaExoFocusController cinemaExoFocusController, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = ((Number) cinemaExoFocusController.nowMsProvider.invoke()).longValue();
        }
        return cinemaExoFocusController.fpVerifyAutoStreamSoundLiveNow(j);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    private final boolean fpVerifyAutoStreamSoundLiveNow(long j) {
        Object obj;
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
            CinemaExoFocusController cinemaExoFocusController = this;
            obj = Result.constructor-impl((CarPlayAudioCoexistenceSnapshot) this.carPlayBridgeProvider.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot = new CarPlayAudioCoexistenceSnapshot(false, false, false, false, 0L, 0L, 63, null);
        if (Result.isFailure-impl(obj)) {
            obj = carPlayAudioCoexistenceSnapshot;
        }
        CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot2 = (CarPlayAudioCoexistenceSnapshot) obj;
        if (carPlayAudioCoexistenceSnapshot2.fpFetchFinalAutoStreamTrackGrantedAtMs() > 0) {
            long jFpFetchFinalAutoStreamTrackGrantedAtMs = j - carPlayAudioCoexistenceSnapshot2.fpFetchFinalAutoStreamTrackGrantedAtMs();
            if (0 > jFpFetchFinalAutoStreamTrackGrantedAtMs || jFpFetchFinalAutoStreamTrackGrantedAtMs >= 3501) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        return carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamMediaLive() || carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamNavLive() || carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive() || z;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    private final void fpPublishOuterMixPhaseLocked() {
        boolean z;
        if (this.playbackActive && !this.permanentLossConfirmed && this.focusGain > 0.001f) {
            z = ((Number) this.audioFocusModeProvider.invoke()).intValue() == 1;
        }
        this.onExternalMixActiveChanged.invoke(Boolean.valueOf(z));
    }

    private final void fpAssignGainLocked(float f, boolean z) {
        this.focusGain = RangesKt.coerceIn(f, 0.0f, 1.0f);
        fpPublishOuterMixPhaseLocked();
        try {
            Result.Companion companion = Result.Companion;
            CinemaExoFocusController cinemaExoFocusController = this;
            this.onGainChanged.invoke(Float.valueOf(this.focusGain));
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (this.lastNotifiedMuted != z) {
            this.lastNotifiedMuted = z;
            try {
                Result.Companion companion3 = Result.Companion;
                CinemaExoFocusController cinemaExoFocusController2 = this;
                this.onMuteStateChanged.invoke(Boolean.valueOf(z));
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
    }

    public static /* synthetic */ boolean onPlaybackRequested$default(CinemaExoFocusController cinemaExoFocusController, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return cinemaExoFocusController.fpOpOnPlaybackRequested(z);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040 A[Catch: all -> 0x0114, TryCatch #2 {, blocks: (B:6:0x0006, B:7:0x0020, B:9:0x0031, B:11:0x0040, B:12:0x0043, B:15:0x004a, B:17:0x0059, B:25:0x007e, B:28:0x008f, B:33:0x00af, B:36:0x00c7, B:38:0x00cf, B:40:0x00d5, B:42:0x00db, B:32:0x00a5, B:24:0x0074, B:45:0x00ed, B:47:0x00f3, B:50:0x00f8, B:51:0x00fc, B:54:0x0103, B:56:0x0109, B:21:0x0061, B:29:0x0092), top: B:68:0x0006, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x004a A[Catch: all -> 0x0114, TRY_ENTER, TryCatch #2 {, blocks: (B:6:0x0006, B:7:0x0020, B:9:0x0031, B:11:0x0040, B:12:0x0043, B:15:0x004a, B:17:0x0059, B:25:0x007e, B:28:0x008f, B:33:0x00af, B:36:0x00c7, B:38:0x00cf, B:40:0x00d5, B:42:0x00db, B:32:0x00a5, B:24:0x0074, B:45:0x00ed, B:47:0x00f3, B:50:0x00f8, B:51:0x00fc, B:54:0x0103, B:56:0x0109, B:21:0x0061, B:29:0x0092), top: B:68:0x0006, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x008e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc A[Catch: all -> 0x0114, TryCatch #2 {, blocks: (B:6:0x0006, B:7:0x0020, B:9:0x0031, B:11:0x0040, B:12:0x0043, B:15:0x004a, B:17:0x0059, B:25:0x007e, B:28:0x008f, B:33:0x00af, B:36:0x00c7, B:38:0x00cf, B:40:0x00d5, B:42:0x00db, B:32:0x00a5, B:24:0x0074, B:45:0x00ed, B:47:0x00f3, B:50:0x00f8, B:51:0x00fc, B:54:0x0103, B:56:0x0109, B:21:0x0061, B:29:0x0092), top: B:68:0x0006, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0102 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x0103 A[Catch: all -> 0x0114, TryCatch #2 {, blocks: (B:6:0x0006, B:7:0x0020, B:9:0x0031, B:11:0x0040, B:12:0x0043, B:15:0x004a, B:17:0x0059, B:25:0x007e, B:28:0x008f, B:33:0x00af, B:36:0x00c7, B:38:0x00cf, B:40:0x00d5, B:42:0x00db, B:32:0x00a5, B:24:0x0074, B:45:0x00ed, B:47:0x00f3, B:50:0x00f8, B:51:0x00fc, B:54:0x0103, B:56:0x0109, B:21:0x0061, B:29:0x0092), top: B:68:0x0006, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0031 A[Catch: all -> 0x0114, TryCatch #2 {, blocks: (B:6:0x0006, B:7:0x0020, B:9:0x0031, B:11:0x0040, B:12:0x0043, B:15:0x004a, B:17:0x0059, B:25:0x007e, B:28:0x008f, B:33:0x00af, B:36:0x00c7, B:38:0x00cf, B:40:0x00d5, B:42:0x00db, B:32:0x00a5, B:24:0x0074, B:45:0x00ed, B:47:0x00f3, B:50:0x00f8, B:51:0x00fc, B:54:0x0103, B:56:0x0109, B:21:0x0061, B:29:0x0092), top: B:68:0x0006, inners: #0, #1 }] */
    public final synchronized boolean fpOpOnPlaybackRequested(boolean z) {
        long jLongValue;
        Integer numFpReqMediaSel;
        Object obj;
        CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot;
        CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot2;
        Object obj2;
        CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot;
        CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot2;
        if (z) {
            this.manualReclaimUntilMs = ((Number) this.nowMsProvider.invoke()).longValue() + MANUAL_RECLAIM_GRACE_MS;
            this.permanentLossConfirmed = false;
            this.interruptedByNavigation = false;
            this.interruptedByTransient = false;
            fpAbortRescueWatchdog();
            if (((Number) this.audioFocusModeProvider.invoke()).intValue() == 1) {
                fpAbortRescueWatchdog();
                this.permanentLossConfirmed = false;
                this.interruptedByNavigation = false;
                this.interruptedByTransient = false;
                this.playbackActive = true;
                if (this.focusRegisteredWithSystem) {
                    fpAbandonMediaSel();
                }
                this.focusHeld = false;
                fpAssignGainLocked(1.0f, false);
                return true;
            }
            jLongValue = ((Number) this.nowMsProvider.invoke()).longValue();
            if (!z && jLongValue >= this.manualReclaimUntilMs) {
                try {
                    Result.Companion companion = Result.Companion;
                    CinemaExoFocusController cinemaExoFocusController = this;
                    obj = Result.constructor-impl((CinemaSystemAudioSnapshot) this.systemAudioSnapshotProvider.invoke());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                cinemaSystemAudioSnapshot = new CinemaSystemAudioSnapshot(false, false, 0, 7, null);
                if (Result.isFailure-impl(obj)) {
                    obj = cinemaSystemAudioSnapshot;
                }
                cinemaSystemAudioSnapshot2 = (CinemaSystemAudioSnapshot) obj;
                try {
                    Result.Companion companion3 = Result.Companion;
                    CinemaExoFocusController cinemaExoFocusController2 = this;
                    obj2 = Result.constructor-impl((CarPlayAudioCoexistenceSnapshot) this.carPlayBridgeProvider.invoke());
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                carPlayAudioCoexistenceSnapshot = new CarPlayAudioCoexistenceSnapshot(false, false, false, false, 0L, 0L, 63, null);
                if (Result.isFailure-impl(obj2)) {
                    obj2 = carPlayAudioCoexistenceSnapshot;
                }
                carPlayAudioCoexistenceSnapshot2 = (CarPlayAudioCoexistenceSnapshot) obj2;
                if (!fpVerifyAutoStreamMediaBlocking(cinemaSystemAudioSnapshot2, carPlayAudioCoexistenceSnapshot2, jLongValue) || cinemaSystemAudioSnapshot2.getPriorityVoiceActive() || carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive()) {
                    this.permanentLossConfirmed = true;
                    this.playbackActive = false;
                    this.focusHeld = false;
                    fpAssignGainLocked(0.0f, true);
                    this.onLog.invoke("Cinema ExoPlayer deferred: CarPlay/external media or voice active");
                    return false;
                }
            }
            this.playbackActive = true;
            if (this.focusHeld || !this.focusRegisteredWithSystem) {
                numFpReqMediaSel = fpReqMediaSel(z);
                if (numFpReqMediaSel == null && numFpReqMediaSel.intValue() == 0) {
                    this.playbackActive = false;
                    this.permanentLossConfirmed = true;
                    fpAssignGainLocked(0.0f, true);
                    return false;
                }
            } else {
                fpAssignGainLocked(1.0f, false);
            }
            return true;
        }
        if (((Number) this.audioFocusModeProvider.invoke()).intValue() == 1) {
            fpAbortRescueWatchdog();
            this.permanentLossConfirmed = false;
            this.interruptedByNavigation = false;
            this.interruptedByTransient = false;
            this.playbackActive = true;
            if (this.focusRegisteredWithSystem) {
                fpAbandonMediaSel();
            }
            this.focusHeld = false;
            fpAssignGainLocked(1.0f, false);
            return true;
        }
        jLongValue = ((Number) this.nowMsProvider.invoke()).longValue();
        if (!z) {
            Result.Companion companion5 = Result.Companion;
            CinemaExoFocusController cinemaExoFocusController3 = this;
            obj = Result.constructor-impl((CinemaSystemAudioSnapshot) this.systemAudioSnapshotProvider.invoke());
            cinemaSystemAudioSnapshot = new CinemaSystemAudioSnapshot(false, false, 0, 7, null);
            if (Result.isFailure-impl(obj)) {
                obj = cinemaSystemAudioSnapshot;
            }
            cinemaSystemAudioSnapshot2 = (CinemaSystemAudioSnapshot) obj;
            Result.Companion companion6 = Result.Companion;
            CinemaExoFocusController cinemaExoFocusController4 = this;
            obj2 = Result.constructor-impl((CarPlayAudioCoexistenceSnapshot) this.carPlayBridgeProvider.invoke());
            carPlayAudioCoexistenceSnapshot = new CarPlayAudioCoexistenceSnapshot(false, false, false, false, 0L, 0L, 63, null);
            if (Result.isFailure-impl(obj2)) {
                obj2 = carPlayAudioCoexistenceSnapshot;
            }
            carPlayAudioCoexistenceSnapshot2 = (CarPlayAudioCoexistenceSnapshot) obj2;
            if (!fpVerifyAutoStreamMediaBlocking(cinemaSystemAudioSnapshot2, carPlayAudioCoexistenceSnapshot2, jLongValue)) {
            }
            this.permanentLossConfirmed = true;
            this.playbackActive = false;
            this.focusHeld = false;
            fpAssignGainLocked(0.0f, true);
            this.onLog.invoke("Cinema ExoPlayer deferred: CarPlay/external media or voice active");
            return false;
        }
        this.playbackActive = true;
        if (this.focusHeld) {
            numFpReqMediaSel = fpReqMediaSel(z);
            if (numFpReqMediaSel == null) {
                this.playbackActive = false;
                this.permanentLossConfirmed = true;
                fpAssignGainLocked(0.0f, true);
                return false;
            }
        } else {
            numFpReqMediaSel = fpReqMediaSel(z);
            if (numFpReqMediaSel == null) {
                this.playbackActive = false;
                this.permanentLossConfirmed = true;
                fpAssignGainLocked(0.0f, true);
                return false;
            }
        }
        return true;
        throw th;
    }

    public final synchronized void fpOpOnPlaybackStoppedOrPaused(boolean z) {
        this.playbackActive = false;
        fpPublishOuterMixPhaseLocked();
        if (z) {
            fpAbortRescueWatchdog();
            fpAbandonMediaSel();
            this.focusHeld = false;
            this.interruptedByNavigation = false;
            this.interruptedByTransient = false;
        }
    }

    public final synchronized void fpOnSelProfileChanged(int i) {
        try {
            if (i == 1) {
                fpAbortRescueWatchdog();
                this.permanentLossConfirmed = false;
                this.interruptedByNavigation = false;
                this.interruptedByTransient = false;
                if (this.focusRegisteredWithSystem) {
                    fpAbandonMediaSel();
                }
                this.focusHeld = false;
                fpAssignGainLocked(1.0f, false);
            } else if (this.playbackActive) {
                fpOpOnPlaybackRequested(false);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void fpOpReclaimManually() {
        try {
            if (fpOpOnPlaybackRequested(true)) {
                try {
                    Result.Companion companion = Result.Companion;
                    CinemaExoFocusController cinemaExoFocusController = this;
                    this.onResumeAfterReclaim.invoke();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void handleAudioFocusChange$ext_airplay_cinema(int focusChange) {
        Object obj;
        Object obj2;
        if (((Number) this.audioFocusModeProvider.invoke()).intValue() == 1) {
            fpAssignGainLocked(1.0f, false);
            return;
        }
        long jLongValue = ((Number) this.nowMsProvider.invoke()).longValue();
        try {
            Result.Companion companion = Result.Companion;
            CinemaExoFocusController cinemaExoFocusController = this;
            obj = Result.constructor-impl((CinemaSystemAudioSnapshot) this.systemAudioSnapshotProvider.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot = new CinemaSystemAudioSnapshot(false, false, 0, 7, null);
        if (Result.isFailure-impl(obj)) {
            obj = cinemaSystemAudioSnapshot;
        }
        CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot2 = (CinemaSystemAudioSnapshot) obj;
        try {
            Result.Companion companion3 = Result.Companion;
            CinemaExoFocusController cinemaExoFocusController2 = this;
            obj2 = Result.constructor-impl((CarPlayAudioCoexistenceSnapshot) this.carPlayBridgeProvider.invoke());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot = new CarPlayAudioCoexistenceSnapshot(false, false, false, false, 0L, 0L, 63, null);
        if (Result.isFailure-impl(obj2)) {
            obj2 = carPlayAudioCoexistenceSnapshot;
        }
        CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot2 = (CarPlayAudioCoexistenceSnapshot) obj2;
        float f = 0.0f;
        if (focusChange == -3) {
            boolean z = cinemaSystemAudioSnapshot2.getPriorityVoiceActive() || carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive();
            this.interruptedByTransient = true;
            this.interruptedByNavigation = !z;
            this.permanentLossConfirmed = false;
            if (!z) {
                f = 0.3f;
            }
            fpAssignGainLocked(f, z);
            scheduleRecoveryWatchdog$default(this, z ? 900L : 500L, false, 2, null);
        } else if (focusChange == -2) {
            this.focusHeld = false;
            this.interruptedByTransient = true;
            this.permanentLossConfirmed = false;
            boolean z2 = cinemaSystemAudioSnapshot2.getPriorityVoiceActive() || carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive();
            this.interruptedByNavigation = !z2;
            if (!z2) {
                f = 0.3f;
            }
            fpAssignGainLocked(f, z2);
            scheduleRecoveryWatchdog$default(this, z2 ? 900L : 500L, false, 2, null);
        } else if (focusChange == -1) {
            this.focusRegisteredWithSystem = false;
            this.focusRequest = null;
            this.legacyFocusListener = null;
            this.focusHeld = false;
            boolean z3 = cinemaSystemAudioSnapshot2.getPriorityVoiceActive() || carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive();
            boolean zFpVerifyAutoStreamMediaBlocking = fpVerifyAutoStreamMediaBlocking(cinemaSystemAudioSnapshot2, carPlayAudioCoexistenceSnapshot2, jLongValue);
            if (!z3 && !zFpVerifyAutoStreamMediaBlocking && (carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamNavLive() || cinemaSystemAudioSnapshot2.fpFetchNavLive())) {
                this.interruptedByNavigation = true;
                this.interruptedByTransient = true;
                this.permanentLossConfirmed = false;
                fpAssignGainLocked(0.3f, false);
                scheduleRecoveryWatchdog$default(this, 500L, false, 2, null);
                this.onLog.invoke("Cinema ExoPlayer focus LOSS during navigation -> duck 30% & arm recovery (no abandon)");
            } else {
                fpAbortRescueWatchdog();
                this.interruptedByNavigation = false;
                this.interruptedByTransient = false;
                this.permanentLossConfirmed = true;
                this.playbackActive = false;
                fpAssignGainLocked(0.0f, true);
                try {
                    Result.Companion companion5 = Result.Companion;
                    CinemaExoFocusController cinemaExoFocusController3 = this;
                    this.onPauseForYield.invoke();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th3));
                }
                this.onLog.invoke("Cinema ExoPlayer focus LOSS -> paused & yielded cleanly without abandon");
            }
        } else if (focusChange == 1) {
            fpAbortRescueWatchdog();
            this.interruptedByNavigation = false;
            this.interruptedByTransient = false;
            this.permanentLossConfirmed = false;
            this.focusHeld = true;
            this.focusRegisteredWithSystem = true;
            fpAssignGainLocked(1.0f, false);
            this.onLog.invoke("Cinema ExoPlayer focus GAIN -> restore 100%");
        }
    }

    public final synchronized boolean pollNavigationRecoveryStep$ext_airplay_cinema() {
        Object obj;
        Object obj2;
        int i;
        if (((Number) this.audioFocusModeProvider.invoke()).intValue() == 1) {
            fpAbortRescueWatchdog();
            fpAssignGainLocked(1.0f, false);
            return true;
        }
        if (!this.permanentLossConfirmed && (this.interruptedByNavigation || this.interruptedByTransient)) {
            long jLongValue = ((Number) this.nowMsProvider.invoke()).longValue();
            try {
                Result.Companion companion = Result.Companion;
                CinemaExoFocusController cinemaExoFocusController = this;
                obj = Result.constructor-impl((CinemaSystemAudioSnapshot) this.systemAudioSnapshotProvider.invoke());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot = new CinemaSystemAudioSnapshot(false, false, 0, 7, null);
            if (Result.isFailure-impl(obj)) {
                obj = cinemaSystemAudioSnapshot;
            }
            CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot2 = (CinemaSystemAudioSnapshot) obj;
            try {
                Result.Companion companion3 = Result.Companion;
                CinemaExoFocusController cinemaExoFocusController2 = this;
                obj2 = Result.constructor-impl((CarPlayAudioCoexistenceSnapshot) this.carPlayBridgeProvider.invoke());
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot = new CarPlayAudioCoexistenceSnapshot(false, false, false, false, 0L, 0L, 63, null);
            if (Result.isFailure-impl(obj2)) {
                obj2 = carPlayAudioCoexistenceSnapshot;
            }
            CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot2 = (CarPlayAudioCoexistenceSnapshot) obj2;
            if (!carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamNavLive() && !cinemaSystemAudioSnapshot2.fpFetchNavLive()) {
                if (!carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive() && !cinemaSystemAudioSnapshot2.getPriorityVoiceActive()) {
                    if (fpVerifyAutoStreamMediaBlocking(cinemaSystemAudioSnapshot2, carPlayAudioCoexistenceSnapshot2, jLongValue)) {
                        fpAbortRescueWatchdog();
                        this.focusHeld = false;
                        this.focusRegisteredWithSystem = false;
                        this.focusRequest = null;
                        this.legacyFocusListener = null;
                        this.interruptedByNavigation = false;
                        this.interruptedByTransient = false;
                        this.permanentLossConfirmed = true;
                        this.playbackActive = false;
                        fpAssignGainLocked(0.0f, true);
                        try {
                            Result.Companion companion5 = Result.Companion;
                            CinemaExoFocusController cinemaExoFocusController3 = this;
                            this.onPauseForYield.invoke();
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion6 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th3));
                        }
                        this.onLog.invoke("Cinema ExoPlayer nav recovery aborted: CarPlay/external media active (no abandon)");
                        return false;
                    }
                    if (carPlayAudioCoexistenceSnapshot2.fpFetchFinalAutoStreamNavEndedAtMs() > 0) {
                        long jFpFetchFinalAutoStreamNavEndedAtMs = jLongValue - carPlayAudioCoexistenceSnapshot2.fpFetchFinalAutoStreamNavEndedAtMs();
                        if (0 <= jFpFetchFinalAutoStreamNavEndedAtMs && jFpFetchFinalAutoStreamNavEndedAtMs < NAV_END_SETTLE_MS) {
                            int i2 = this.recoveryAttempts;
                            if (i2 < 40) {
                                this.recoveryAttempts = i2 + 1;
                                fpQueueRescueWatchdog(300L, false);
                            }
                            return false;
                        }
                    }
                    this.interruptedByNavigation = false;
                    this.interruptedByTransient = false;
                    fpAbortRescueWatchdog();
                    if (!this.focusHeld && this.playbackActive) {
                        Integer numFpReqMediaSel = fpReqMediaSel(true);
                        if (numFpReqMediaSel != null && numFpReqMediaSel.intValue() == 0 && (i = this.recoveryAttempts) < 40) {
                            this.interruptedByNavigation = true;
                            this.interruptedByTransient = true;
                            this.recoveryAttempts = i + 1;
                            fpQueueRescueWatchdog(600L, false);
                            return false;
                        }
                        if ((numFpReqMediaSel != null && numFpReqMediaSel.intValue() == 1) || numFpReqMediaSel == null) {
                            fpAssignGainLocked(1.0f, false);
                        }
                    } else {
                        fpAssignGainLocked(1.0f, false);
                    }
                    return true;
                }
                int i3 = this.recoveryAttempts;
                if (i3 < 40) {
                    this.recoveryAttempts = i3 + 1;
                    fpQueueRescueWatchdog(900L, false);
                }
                return false;
            }
            int i4 = this.recoveryAttempts;
            if (i4 < 40) {
                this.recoveryAttempts = i4 + 1;
                fpQueueRescueWatchdog(NAV_RECOVERY_POLL_INTERVAL_MS, false);
            }
            return false;
        }
        fpAbortRescueWatchdog();
        return false;
    }

    public final synchronized void release() {
        fpAbortRescueWatchdog();
        this.playbackActive = false;
        fpAbandonMediaSel();
        this.focusHeld = false;
        this.interruptedByNavigation = false;
        this.interruptedByTransient = false;
        this.permanentLossConfirmed = false;
        this.manualReclaimUntilMs = 0L;
        fpAssignGainLocked(1.0f, false);
    }

    static /* synthetic */ void scheduleRecoveryWatchdog$default(CinemaExoFocusController cinemaExoFocusController, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        cinemaExoFocusController.fpQueueRescueWatchdog(j, z);
    }

    private final void fpQueueRescueWatchdog(long j, boolean z) {
        if (z) {
            this.recoveryAttempts = 0;
        }
        Handler handlerFpFetchMainProc = fpFetchMainProc();
        if (handlerFpFetchMainProc != null) {
            handlerFpFetchMainProc.removeCallbacks(this.recoveryRunnable);
            handlerFpFetchMainProc.postDelayed(this.recoveryRunnable, j);
        }
    }

    private final void fpAbortRescueWatchdog() {
        this.recoveryAttempts = 0;
        Handler handlerFpFetchMainProc = fpFetchMainProc();
        if (handlerFpFetchMainProc != null) {
            handlerFpFetchMainProc.removeCallbacks(this.recoveryRunnable);
        }
    }

    private final Integer fpReqMediaSel(boolean z) {
        int iRequestAudioFocus;
        Object obj;
        Object obj2;
        Integer num = null;
        try {
            Result.Companion companion = Result.Companion;
            CinemaExoFocusController cinemaExoFocusController = this;
            Context applicationContext = this.context.getApplicationContext();
            if (applicationContext == null) {
                applicationContext = this.context;
            }
            Object systemService = applicationContext.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager == null) {
                return null;
            }
            if (this.focusRegisteredWithSystem) {
                fpAbandonMediaSel();
            }
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.zcplay.ext.cinema.CinemaExoFocusController$$ExternalSyntheticLambda0
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i) {
                    this.f$0.handleAudioFocusChange$ext_airplay_cinema(i);
                }
            };
            boolean z2 = true;
            if (Build.VERSION.SDK_INT >= 26) {
                AudioFocusRequest.Builder acceptsDelayedFocusGain = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setWillPauseWhenDucked(true).setAcceptsDelayedFocusGain(true);
                Intrinsics.checkNotNullExpressionValue(acceptsDelayedFocusGain, "setAcceptsDelayedFocusGain(...)");
                Handler handlerFpFetchMainProc = fpFetchMainProc();
                if (handlerFpFetchMainProc != null) {
                    acceptsDelayedFocusGain.setOnAudioFocusChangeListener(onAudioFocusChangeListener, handlerFpFetchMainProc);
                } else {
                    acceptsDelayedFocusGain.setOnAudioFocusChangeListener(onAudioFocusChangeListener);
                }
                AudioFocusRequest audioFocusRequestBuild = acceptsDelayedFocusGain.build();
                this.focusRequest = audioFocusRequestBuild;
                iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequestBuild);
            } else {
                this.legacyFocusListener = onAudioFocusChangeListener;
                iRequestAudioFocus = audioManager.requestAudioFocus(onAudioFocusChangeListener, 3, 1);
            }
            int i = iRequestAudioFocus;
            Integer numValueOf = Integer.valueOf(i);
            try {
                if (i != 1) {
                    float f = 0.0f;
                    if (i == 2) {
                        this.focusHeld = false;
                        this.focusRegisteredWithSystem = true;
                        this.interruptedByTransient = true;
                        try {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl((CinemaSystemAudioSnapshot) this.systemAudioSnapshotProvider.invoke());
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot = new CinemaSystemAudioSnapshot(false, false, 0, 7, null);
                        if (Result.isFailure-impl(obj)) {
                            obj = cinemaSystemAudioSnapshot;
                        }
                        CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot2 = (CinemaSystemAudioSnapshot) obj;
                        try {
                            Result.Companion companion4 = Result.Companion;
                            obj2 = Result.constructor-impl((CarPlayAudioCoexistenceSnapshot) this.carPlayBridgeProvider.invoke());
                        } catch (Throwable th2) {
                            Result.Companion companion5 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                        }
                        CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot = new CarPlayAudioCoexistenceSnapshot(false, false, false, false, 0L, 0L, 63, null);
                        if (Result.isFailure-impl(obj2)) {
                            obj2 = carPlayAudioCoexistenceSnapshot;
                        }
                        CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot2 = (CarPlayAudioCoexistenceSnapshot) obj2;
                        if (!cinemaSystemAudioSnapshot2.getPriorityVoiceActive() && !carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive()) {
                            z2 = false;
                        }
                        if (!z2) {
                            f = 0.3f;
                        }
                        fpAssignGainLocked(f, z2);
                        scheduleRecoveryWatchdog$default(this, 500L, false, 2, null);
                    } else {
                        this.focusHeld = false;
                        this.focusRegisteredWithSystem = false;
                        this.focusRequest = null;
                        this.legacyFocusListener = null;
                        fpAssignGainLocked(0.0f, true);
                    }
                } else {
                    this.focusHeld = true;
                    this.focusRegisteredWithSystem = true;
                    this.permanentLossConfirmed = false;
                    fpAssignGainLocked(1.0f, false);
                }
                this.onLog.invoke("Cinema ExoPlayer focus request(reclaiming=" + z + ") result=" + i + " gain=" + this.focusGain);
                Result.constructor-impl(Unit.INSTANCE);
                return numValueOf;
            } catch (Throwable th3) {
                th = th3;
                num = numValueOf;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        Result.Companion companion6 = Result.Companion;
        Result.constructor-impl(ResultKt.createFailure(th));
        return num;
    }

    private final void fpAbandonMediaSel() {
        boolean z = this.focusRegisteredWithSystem;
        this.focusRegisteredWithSystem = false;
        AudioFocusRequest audioFocusRequest = this.focusRequest;
        Integer numValueOf = null;
        this.focusRequest = null;
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.legacyFocusListener;
        this.legacyFocusListener = null;
        if (z) {
            if (isCarPlayAudioActiveNow$default(this, 0L, 1, null)) {
                this.onLog.invoke("Cinema skip system abandonAudioFocus while CarPlay audio active");
                return;
            }
            this.systemAbandonCallCountForTest++;
            try {
                Result.Companion companion = Result.Companion;
                CinemaExoFocusController cinemaExoFocusController = this;
                Context applicationContext = this.context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = this.context;
                }
                Object systemService = applicationContext.getSystemService("audio");
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (audioManager == null) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    if (audioFocusRequest != null) {
                        numValueOf = Integer.valueOf(audioManager.abandonAudioFocusRequest(audioFocusRequest));
                    }
                } else if (onAudioFocusChangeListener != null) {
                    numValueOf = Integer.valueOf(audioManager.abandonAudioFocus(onAudioFocusChangeListener));
                }
                Result.constructor-impl(numValueOf);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }
}
