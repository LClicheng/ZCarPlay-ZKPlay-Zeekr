package com.zcplay.ext.cinema;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioPlaybackConfiguration;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.zcplay.plugin.sdk.GenericPcmProcessor;
import com.zcplay.plugin.sdk.PcmUpmixerSession;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.SurroundLayoutSpec;
import com.zcplay.plugin.sdk.SurroundLevelsSpec;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaAudioPipeline.kt */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u001f\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 w2\u00020\u0001:\u0001wB\u00ad\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\b\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\b\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010F\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u000eH\u0002J\u0012\u0010H\u001a\u00020\u00062\b\b\u0002\u0010I\u001a\u00020\u0015H\u0002J \u0010J\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u0015H\u0002J\u0015\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u00020\fH\u0000¢\u0006\u0002\bNJ\r\u0010O\u001a\u00020\u0006H\u0000¢\u0006\u0002\bPJ\u000e\u0010Q\u001a\u00020\n2\u0006\u0010R\u001a\u00020\fJ\u0006\u0010S\u001a\u00020\nJ\r\u0010T\u001a\u00020EH\u0000¢\u0006\u0002\bUJ\r\u0010V\u001a\u00020\u0006H\u0000¢\u0006\u0002\bWJ\b\u0010X\u001a\u00020\nH\u0002J\u0018\u0010Y\u001a\u00020\n2\u0006\u0010Z\u001a\u00020E2\u0006\u0010[\u001a\u00020\u0006H\u0002J\u001a\u0010\\\u001a\u00020\n2\u0006\u0010]\u001a\u00020\u00152\b\b\u0002\u0010^\u001a\u00020\u0006H\u0002J\b\u0010_\u001a\u00020\nH\u0002J\b\u0010`\u001a\u00020\nH\u0002J\u0017\u0010a\u001a\u00020\u00062\b\b\u0002\u0010I\u001a\u00020\u0015H\u0000¢\u0006\u0002\bbJ6\u0010c\u001a\u00020\n2\u0006\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020\f2\u0006\u0010g\u001a\u00020\f2\u0006\u0010h\u001a\u00020\f2\u000e\b\u0002\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J*\u0010j\u001a\u00020\n2\u0006\u0010h\u001a\u00020\f2\u0006\u0010k\u001a\u00020\u00062\u0006\u0010l\u001a\u00020\f2\b\b\u0002\u0010m\u001a\u00020\u0006H\u0002J\u001a\u0010n\u001a\u0004\u0018\u00010\u001f2\u0006\u0010h\u001a\u00020\f2\u0006\u0010o\u001a\u00020pH\u0002J\b\u0010q\u001a\u00020\nH\u0002J\u0006\u0010r\u001a\u00020\nJ\u0017\u0010s\u001a\u0004\u0018\u00010\f2\u0006\u0010t\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010uJ\b\u0010v\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010<\u001a\u00020\f2\u0006\u0010;\u001a\u00020\f@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u000e\u0010?\u001a\u00020@X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010A\u001a\u00020\t2\u0006\u0010;\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u000e\u0010D\u001a\u00020EX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006x"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaAudioPipeline;", "", "context", "Landroid/content/Context;", "surroundEnabledProvider", "Lkotlin/Function0;", "", "onLog", "Lkotlin/Function1;", "", "", "audioFocusModeProvider", "", "systemAudioSnapshotProvider", "Lcom/zcplay/ext/cinema/CinemaSystemAudioSnapshot;", "surroundInstalledProvider", "onMuteStateChanged", "carPlayBridgeProvider", "Lcom/zcplay/ext/cinema/CarPlayAudioCoexistenceSnapshot;", "onExternalMediaActiveChanged", "nowMsProvider", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "mainHandler$delegate", "Lkotlin/Lazy;", "track", "Landroid/media/AudioTrack;", "focusRequest", "Landroid/media/AudioFocusRequest;", "legacyFocusListener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "upmixer", "Lcom/zcplay/plugin/sdk/PcmUpmixerSession;", "dspChain", "", "Lcom/zcplay/plugin/sdk/GenericPcmProcessor;", "activeSampleRate", "activeChannels", "activeSurroundFlag", "activeFocusMode", "interruptedByNavigation", "interruptedByTransient", "hadFocusLossDuringNav", "needsTrackRefreshAfterNavLoss", "permanentLossConfirmed", "recoveryAttempts", "focusHeld", "focusRegisteredWithSystem", "manualReclaimUntilMs", "lastNotifiedMuted", "mixModeNavWasActive", "lastMixNavProbeMs", "lastSeenCarPlayNavEndMs", "pendingMixRefreshAfterNavMs", "value", "systemAbandonCallCountForTest", "getSystemAbandonCallCountForTest$ext_airplay_cinema", "()I", "recoveryRunnable", "Ljava/lang/Runnable;", "activeChannelLabel", "getActiveChannelLabel", "()Ljava/lang/String;", "focusGain", "", "hasOtherExternalMediaActive", "snap", "isCarPlayAudioActiveNow", "nowMs", "isCarPlayOrExternalMediaBlocking", "bridge", "handleAudioFocusChange", "focusChange", "handleAudioFocusChange$ext_airplay_cinema", "pollNavigationRecoveryStep", "pollNavigationRecoveryStep$ext_airplay_cinema", "onFocusModeChanged", "newMode", "reclaimAudioFocusManually", "currentFocusGain", "currentFocusGain$ext_airplay_cinema", "isMutedByFocusLoss", "isMutedByFocusLoss$ext_airplay_cinema", "publishExternalMixActiveStateLocked", "setFocusGainLocked", "gain", "mutedByFocus", "scheduleRecoveryWatchdog", "delayMs", "resetCounter", "cancelRecoveryWatchdog", "runRecoveryPoll", "checkMixModeNavigationTransition", "checkMixModeNavigationTransition$ext_airplay_cinema", "writeStereoPcm16", "pcm", "", "offset", "length", "sampleRate", "current", "reconfigure", "wantSurround", "wantFocusMode", "isTrackRefreshOnly", "tryBuildAudioTrack", "spec", "Lcom/zcplay/plugin/sdk/SurroundLayoutSpec;", "releaseTrackAndDspOnly", "release", "requestMediaFocus", "reclaiming", "(Z)Ljava/lang/Integer;", "abandonMediaFocus", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaAudioPipeline {
    private static final long CARPLAY_MUSIC_GRANT_GRACE_MS = 3500;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long MANUAL_RECLAIM_GRACE_MS = 1500;
    public static final int MASK_5_1 = 252;
    public static final int MASK_7_1_4 = 743676;
    public static final int MASK_STEREO = 12;
    private static final int MAX_RECOVERY_ATTEMPTS = 40;
    private static final long MIX_NAV_CHECK_INTERVAL_MS = 250;
    private static final long MIX_NAV_REFRESH_SETTLE_MS = 300;
    public static final float NAV_DUCK_GAIN = 0.3f;
    private static final long NAV_END_SETTLE_MS = 250;
    private static final long NAV_RECOVERY_INITIAL_DELAY_MS = 500;
    private static final long NAV_RECOVERY_POLL_INTERVAL_MS = 450;
    public static final String SURROUND_UPMIX_EXTENSION_ID = "music_surround_upmix";
    private volatile String activeChannelLabel;
    private int activeChannels;
    private int activeFocusMode;
    private int activeSampleRate;
    private boolean activeSurroundFlag;
    private final Function0<Integer> audioFocusModeProvider;
    private final Function0<CarPlayAudioCoexistenceSnapshot> carPlayBridgeProvider;
    private final Context context;
    private List<? extends GenericPcmProcessor> dspChain;
    private volatile float focusGain;
    private boolean focusHeld;
    private boolean focusRegisteredWithSystem;
    private AudioFocusRequest focusRequest;
    private boolean hadFocusLossDuringNav;
    private boolean interruptedByNavigation;
    private boolean interruptedByTransient;
    private long lastMixNavProbeMs;
    private boolean lastNotifiedMuted;
    private long lastSeenCarPlayNavEndMs;
    private AudioManager.OnAudioFocusChangeListener legacyFocusListener;

    /* JADX INFO: renamed from: mainHandler$delegate, reason: from kotlin metadata */
    private final Lazy mainHandler;
    private long manualReclaimUntilMs;
    private boolean mixModeNavWasActive;
    private boolean needsTrackRefreshAfterNavLoss;
    private final Function0<Long> nowMsProvider;
    private final Function1<Boolean, Unit> onExternalMediaActiveChanged;
    private final Function1<String, Unit> onLog;
    private final Function1<Boolean, Unit> onMuteStateChanged;
    private long pendingMixRefreshAfterNavMs;
    private boolean permanentLossConfirmed;
    private int recoveryAttempts;
    private final Runnable recoveryRunnable;
    private final Function0<Boolean> surroundEnabledProvider;
    private final Function0<Boolean> surroundInstalledProvider;
    private int systemAbandonCallCountForTest;
    private final Function0<CinemaSystemAudioSnapshot> systemAudioSnapshotProvider;
    private AudioTrack track;
    private PcmUpmixerSession upmixer;

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _init_$lambda$0() {
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean writeStereoPcm16$lambda$23() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CinemaAudioPipeline(Context context, Function0<Boolean> function0, Function1<? super String, Unit> function1, Function0<Integer> function2, Function0<CinemaSystemAudioSnapshot> function3, Function0<Boolean> function4, Function1<? super Boolean, Unit> function5, Function0<CarPlayAudioCoexistenceSnapshot> function6, Function1<? super Boolean, Unit> function7, Function0<Long> function8) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "surroundEnabledProvider");
        Intrinsics.checkNotNullParameter(function1, "onLog");
        Intrinsics.checkNotNullParameter(function2, "audioFocusModeProvider");
        Intrinsics.checkNotNullParameter(function3, "systemAudioSnapshotProvider");
        Intrinsics.checkNotNullParameter(function4, "surroundInstalledProvider");
        Intrinsics.checkNotNullParameter(function5, "onMuteStateChanged");
        Intrinsics.checkNotNullParameter(function6, "carPlayBridgeProvider");
        Intrinsics.checkNotNullParameter(function7, "onExternalMediaActiveChanged");
        Intrinsics.checkNotNullParameter(function8, "nowMsProvider");
        this.context = context;
        this.surroundEnabledProvider = function0;
        this.onLog = function1;
        this.audioFocusModeProvider = function2;
        this.systemAudioSnapshotProvider = function3;
        this.surroundInstalledProvider = function4;
        this.onMuteStateChanged = function5;
        this.carPlayBridgeProvider = function6;
        this.onExternalMediaActiveChanged = function7;
        this.nowMsProvider = function8;
        this.mainHandler = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.cinema.CinemaAudioPipeline$$ExternalSyntheticLambda0
            public final Object invoke() {
                return CinemaAudioPipeline.mainHandler_delegate$lambda$8(this.f$0);
            }
        });
        this.dspChain = CollectionsKt.emptyList();
        this.activeFocusMode = 1;
        this.recoveryRunnable = new Runnable() { // from class: com.zcplay.ext.cinema.CinemaAudioPipeline$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fpRunRescueSample();
            }
        };
        this.activeChannelLabel = "待机";
        this.focusGain = 1.0f;
    }

    public /* synthetic */ CinemaAudioPipeline(final Context context, Function0 function0, Function1 function1, Function0 function2, Function0 function3, Function0 function4, Function1 function5, Function0 function6, Function1 function7, Function0 function8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function0, function1, (i & 8) != 0 ? new Function0() { // from class: com.zcplay.ext.cinema.CinemaAudioPipeline$$ExternalSyntheticLambda3
            public final Object invoke() {
                return Integer.valueOf(CinemaAudioPipeline._init_$lambda$0());
            }
        } : function2, (i & 16) != 0 ? new Function0() { // from class: com.zcplay.ext.cinema.CinemaAudioPipeline$$ExternalSyntheticLambda4
            public final Object invoke() {
                return CinemaAudioPipeline._init_$lambda$1(context);
            }
        } : function3, (i & 32) != 0 ? new Function0() { // from class: com.zcplay.ext.cinema.CinemaAudioPipeline$$ExternalSyntheticLambda5
            public final Object invoke() {
                return Boolean.valueOf(CinemaAudioPipeline._init_$lambda$2());
            }
        } : function4, (i & 64) != 0 ? new Function1() { // from class: com.zcplay.ext.cinema.CinemaAudioPipeline$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return CinemaAudioPipeline._init_$lambda$3(((Boolean) obj).booleanValue());
            }
        } : function5, (i & 128) != 0 ? new Function0() { // from class: com.zcplay.ext.cinema.CinemaAudioPipeline$$ExternalSyntheticLambda7
            public final Object invoke() {
                return CinemaAudioPipeline._init_$lambda$4();
            }
        } : function6, (i & 256) != 0 ? new Function1() { // from class: com.zcplay.ext.cinema.CinemaAudioPipeline$$ExternalSyntheticLambda8
            public final Object invoke(Object obj) {
                return CinemaAudioPipeline._init_$lambda$5(((Boolean) obj).booleanValue());
            }
        } : function7, (i & 512) != 0 ? new Function0() { // from class: com.zcplay.ext.cinema.CinemaAudioPipeline$$ExternalSyntheticLambda9
            public final Object invoke() {
                return Long.valueOf(System.currentTimeMillis());
            }
        } : function8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaSystemAudioSnapshot _init_$lambda$1(Context context) {
        return INSTANCE.fpProbeSysSound(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$2() {
        return INSTANCE.fpVerifySpatialUpmixModInstalled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarPlayAudioCoexistenceSnapshot _init_$lambda$4() {
        return CinemaCarPlayBridge.INSTANCE.fpScanSnapshot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$5(boolean z) {
        CinemaCarPlayBridge.INSTANCE.fpAssignFlipSoundLive(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: CinemaAudioPipeline.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/zcplay/ext/cinema/CinemaAudioPipeline$Companion;", "", "<init>", "()V", "SURROUND_UPMIX_EXTENSION_ID", "", "MASK_7_1_4", "", "MASK_5_1", "MASK_STEREO", "NAV_DUCK_GAIN", "", "NAV_RECOVERY_INITIAL_DELAY_MS", "", "NAV_RECOVERY_POLL_INTERVAL_MS", "NAV_END_SETTLE_MS", "CARPLAY_MUSIC_GRANT_GRACE_MS", "MANUAL_RECLAIM_GRACE_MS", "MAX_RECOVERY_ATTEMPTS", "MIX_NAV_CHECK_INTERVAL_MS", "MIX_NAV_REFRESH_SETTLE_MS", "isSurroundUpmixPluginInstalled", "", "layout714", "Lcom/zcplay/plugin/sdk/SurroundLayoutSpec;", "layout51", "defaultCinemaLevels", "Lcom/zcplay/plugin/sdk/SurroundLevelsSpec;", "probeSystemAudio", "Lcom/zcplay/ext/cinema/CinemaSystemAudioSnapshot;", "context", "Landroid/content/Context;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean fpVerifySpatialUpmixModInstalled() {
            return PluginRegistry.INSTANCE.isExtensionLoaded(CinemaAudioPipeline.SURROUND_UPMIX_EXTENSION_ID);
        }

        public final SurroundLayoutSpec fpGrid714() {
            return new SurroundLayoutSpec(12, CinemaAudioPipeline.MASK_7_1_4, "7.1.4");
        }

        public final SurroundLayoutSpec fpGrid51() {
            return new SurroundLayoutSpec(6, CinemaAudioPipeline.MASK_5_1, "5.1");
        }

        public final SurroundLevelsSpec fpBaseTheaterLevels() {
            return new SurroundLevelsSpec(100, 100, 105, 1, 100, 0);
        }

        public final CinemaSystemAudioSnapshot fpProbeSysSound(Context context) {
            Object obj;
            Object obj2;
            Throwable th;
            int i;
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                Object systemService = context.getSystemService("audio");
                obj = Result.constructor-impl(systemService instanceof AudioManager ? (AudioManager) systemService : null);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            AudioManager audioManager = (AudioManager) (Result.isFailure-impl(obj) ? null : obj);
            if (audioManager == null) {
                return new CinemaSystemAudioSnapshot(false, false, 0, 7, null);
            }
            boolean z = false;
            try {
                Result.Companion companion4 = Result.Companion;
                Companion companion5 = this;
                int mode = audioManager.getMode();
                obj2 = Result.constructor-impl(Boolean.valueOf(mode == 2 || mode == 3 || mode == 1));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = false;
            }
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    Result.Companion companion7 = Result.Companion;
                    Companion companion8 = this;
                    Iterator<AudioPlaybackConfiguration> it = audioManager.getActivePlaybackConfigurations().iterator();
                    i = 0;
                    while (it.hasNext()) {
                        try {
                            AudioAttributes audioAttributes = it.next().getAudioAttributes();
                            if (audioAttributes != null) {
                                int usage = audioAttributes.getUsage();
                                if (usage != 1) {
                                    if (usage != 2 && usage != 3) {
                                        if (usage == 12) {
                                            z = true;
                                        } else if (usage != 16) {
                                        }
                                    }
                                    zBooleanValue = true;
                                } else {
                                    i++;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            Result.Companion companion9 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                    }
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th5) {
                    th = th5;
                    i = 0;
                }
            } else {
                i = 0;
            }
            return new CinemaSystemAudioSnapshot(z, zBooleanValue, i);
        }
    }

    private final Handler fpFetchMainProc() {
        return (Handler) this.mainHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler mainHandler_delegate$lambda$8(CinemaAudioPipeline cinemaAudioPipeline) {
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

    public final String getActiveChannelLabel() {
        return this.activeChannelLabel;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    private final boolean fpHoldsOtherOuterMediaLive(CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot) {
        int i;
        Object obj;
        AudioTrack audioTrack = this.track;
        if (audioTrack == null || this.focusGain <= 0.001f || this.permanentLossConfirmed) {
            i = 0;
        } else {
            try {
                Result.Companion companion = Result.Companion;
                CinemaAudioPipeline cinemaAudioPipeline = this;
                obj = Result.constructor-impl(Boolean.valueOf(audioTrack.getPlayState() == 3));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = true;
            }
            if (((Boolean) obj).booleanValue()) {
                i = 1;
            } else {
                i = 0;
            }
        }
        return cinemaSystemAudioSnapshot.fpFetchLiveMediaTrackTally() > i;
    }

    static /* synthetic */ boolean isCarPlayAudioActiveNow$default(CinemaAudioPipeline cinemaAudioPipeline, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = ((Number) cinemaAudioPipeline.nowMsProvider.invoke()).longValue();
        }
        return cinemaAudioPipeline.fpVerifyAutoStreamSoundLiveNow(j);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    private final boolean fpVerifyAutoStreamSoundLiveNow(long j) {
        Object obj;
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
            CinemaAudioPipeline cinemaAudioPipeline = this;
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

    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    private final boolean fpVerifyAutoStreamOrOuterMediaBlocking(CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot, CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot, long j) {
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
        return carPlayAudioCoexistenceSnapshot.fpFetchAutoStreamMediaLive() || z || fpHoldsOtherOuterMediaLive(cinemaSystemAudioSnapshot);
    }

    public final synchronized void handleAudioFocusChange$ext_airplay_cinema(int focusChange) {
        Object obj;
        Object obj2;
        if (((Number) this.audioFocusModeProvider.invoke()).intValue() == 1) {
            fpAssignSelGainLocked(1.0f, false);
            return;
        }
        long jLongValue = ((Number) this.nowMsProvider.invoke()).longValue();
        try {
            Result.Companion companion = Result.Companion;
            CinemaAudioPipeline cinemaAudioPipeline = this;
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
            CinemaAudioPipeline cinemaAudioPipeline2 = this;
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
        if (focusChange != -3) {
            if (focusChange == -2) {
                this.focusHeld = false;
                this.permanentLossConfirmed = false;
                this.interruptedByTransient = true;
                if (cinemaSystemAudioSnapshot2.getPriorityVoiceActive() || carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive()) {
                    this.interruptedByNavigation = false;
                    fpAssignSelGainLocked(0.0f, true);
                    scheduleRecoveryWatchdog$default(this, 900L, false, 2, null);
                    this.onLog.invoke("Cinema audio focus LOSS_TRANSIENT (priorityVoice=true) -> mute 0%");
                } else {
                    this.interruptedByNavigation = true;
                    fpAssignSelGainLocked(0.3f, false);
                    scheduleRecoveryWatchdog$default(this, 500L, false, 2, null);
                    this.onLog.invoke("Cinema audio focus LOSS_TRANSIENT (bridgeNav=" + carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamNavLive() + ", sysNav=" + cinemaSystemAudioSnapshot2.fpFetchNavLive() + ") -> duck 30% & arm recovery");
                }
            } else if (focusChange == -1) {
                this.focusRegisteredWithSystem = false;
                this.focusRequest = null;
                this.legacyFocusListener = null;
                this.focusHeld = false;
                boolean z = cinemaSystemAudioSnapshot2.getPriorityVoiceActive() || carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive();
                boolean zFpVerifyAutoStreamOrOuterMediaBlocking = fpVerifyAutoStreamOrOuterMediaBlocking(cinemaSystemAudioSnapshot2, carPlayAudioCoexistenceSnapshot2, jLongValue);
                if (!z && !zFpVerifyAutoStreamOrOuterMediaBlocking && (carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamNavLive() || cinemaSystemAudioSnapshot2.fpFetchNavLive())) {
                    this.interruptedByNavigation = true;
                    this.interruptedByTransient = true;
                    this.hadFocusLossDuringNav = true;
                    this.permanentLossConfirmed = false;
                    fpAssignSelGainLocked(0.3f, false);
                    scheduleRecoveryWatchdog$default(this, 500L, false, 2, null);
                    this.onLog.invoke("Cinema audio focus LOSS during navigation (bridgeNav=" + carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamNavLive() + ", sysNav=" + cinemaSystemAudioSnapshot2.fpFetchNavLive() + ") -> duck 30% & arm recovery (no abandon)");
                } else {
                    fpAbortRescueWatchdog();
                    this.interruptedByNavigation = false;
                    this.interruptedByTransient = false;
                    this.hadFocusLossDuringNav = false;
                    this.needsTrackRefreshAfterNavLoss = false;
                    this.permanentLossConfirmed = true;
                    fpDropTrackAndDspOnly();
                    fpAssignSelGainLocked(0.0f, true);
                    this.onLog.invoke("Cinema audio focus LOSS -> released AudioTrack & yielded permanently without abandon (carPlayMedia=" + carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamMediaLive() + ", sysMedia=" + cinemaSystemAudioSnapshot2.fpFetchLiveMediaTrackTally() + ")");
                }
            } else if (focusChange == 1) {
                fpAbortRescueWatchdog();
                this.interruptedByNavigation = false;
                this.interruptedByTransient = false;
                this.hadFocusLossDuringNav = false;
                this.permanentLossConfirmed = false;
                this.focusHeld = true;
                this.focusRegisteredWithSystem = true;
                fpAssignSelGainLocked(1.0f, false);
                this.onLog.invoke("Cinema audio focus GAIN -> restore 100%");
            }
        } else if (cinemaSystemAudioSnapshot2.getPriorityVoiceActive() || carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive()) {
            this.interruptedByNavigation = false;
            this.interruptedByTransient = true;
            this.permanentLossConfirmed = false;
            fpAssignSelGainLocked(0.0f, true);
            scheduleRecoveryWatchdog$default(this, 900L, false, 2, null);
            this.onLog.invoke("Cinema audio focus CAN_DUCK during priority voice -> mute 0%");
        } else {
            this.interruptedByNavigation = true;
            this.interruptedByTransient = true;
            this.permanentLossConfirmed = false;
            fpAssignSelGainLocked(0.3f, false);
            scheduleRecoveryWatchdog$default(this, 500L, false, 2, null);
            this.onLog.invoke("Cinema audio focus CAN_DUCK (bridgeNav=" + carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamNavLive() + ", sysNav=" + cinemaSystemAudioSnapshot2.fpFetchNavLive() + ") -> duck 30%");
        }
    }

    /* JADX WARN: Code duplicated, block: B:83:0x015e A[Catch: all -> 0x01aa, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x0017, B:9:0x001f, B:11:0x0023, B:13:0x0027, B:16:0x002d, B:21:0x0056, B:24:0x0067, B:29:0x0087, B:32:0x009f, B:34:0x00a9, B:37:0x00b1, B:39:0x00b7, B:42:0x00bf, B:44:0x00c5, B:47:0x00eb, B:49:0x00f5, B:53:0x0104, B:55:0x0108, B:58:0x0112, B:60:0x0121, B:62:0x0125, B:75:0x014b, B:77:0x0151, B:83:0x015e, B:85:0x0165, B:80:0x0156, B:65:0x012c, B:67:0x0132, B:69:0x0136, B:84:0x0162, B:88:0x0189, B:90:0x018d, B:93:0x0197, B:95:0x019b, B:28:0x007d, B:20:0x004c, B:98:0x01a5, B:17:0x0039, B:25:0x006a), top: B:104:0x0005, inners: #1, #2 }] */
    public final synchronized boolean pollNavigationRecoveryStep$ext_airplay_cinema() {
        Object obj;
        Object obj2;
        int i;
        if (((Number) this.audioFocusModeProvider.invoke()).intValue() == 1) {
            fpAbortRescueWatchdog();
            fpAssignSelGainLocked(1.0f, false);
            return true;
        }
        if (!this.permanentLossConfirmed && (this.interruptedByNavigation || this.interruptedByTransient)) {
            long jLongValue = ((Number) this.nowMsProvider.invoke()).longValue();
            try {
                Result.Companion companion = Result.Companion;
                CinemaAudioPipeline cinemaAudioPipeline = this;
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
                CinemaAudioPipeline cinemaAudioPipeline2 = this;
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
                    if (fpVerifyAutoStreamOrOuterMediaBlocking(cinemaSystemAudioSnapshot2, carPlayAudioCoexistenceSnapshot2, jLongValue)) {
                        fpAbortRescueWatchdog();
                        this.focusHeld = false;
                        this.focusRegisteredWithSystem = false;
                        this.focusRequest = null;
                        this.legacyFocusListener = null;
                        this.interruptedByNavigation = false;
                        this.interruptedByTransient = false;
                        this.hadFocusLossDuringNav = false;
                        this.needsTrackRefreshAfterNavLoss = false;
                        this.permanentLossConfirmed = true;
                        fpDropTrackAndDspOnly();
                        fpAssignSelGainLocked(0.0f, true);
                        this.onLog.invoke("Cinema audio recovery aborted: CarPlay/external media active, yielding cleanly without abandon");
                        return false;
                    }
                    if (carPlayAudioCoexistenceSnapshot2.fpFetchFinalAutoStreamNavEndedAtMs() > 0) {
                        long jFpFetchFinalAutoStreamNavEndedAtMs = jLongValue - carPlayAudioCoexistenceSnapshot2.fpFetchFinalAutoStreamNavEndedAtMs();
                        if (0 <= jFpFetchFinalAutoStreamNavEndedAtMs && jFpFetchFinalAutoStreamNavEndedAtMs < 250) {
                            int i2 = this.recoveryAttempts;
                            if (i2 < 40) {
                                this.recoveryAttempts = i2 + 1;
                                fpQueueRescueWatchdog(MIX_NAV_REFRESH_SETTLE_MS, false);
                            }
                            return false;
                        }
                    }
                    boolean z = this.hadFocusLossDuringNav;
                    this.interruptedByNavigation = false;
                    this.interruptedByTransient = false;
                    this.hadFocusLossDuringNav = false;
                    fpAbortRescueWatchdog();
                    if (!this.focusHeld && this.track != null) {
                        Integer numFpReqMediaSel = fpReqMediaSel(true);
                        if (numFpReqMediaSel != null && numFpReqMediaSel.intValue() == 0 && (i = this.recoveryAttempts) < 40) {
                            this.interruptedByNavigation = true;
                            this.interruptedByTransient = true;
                            this.hadFocusLossDuringNav = z;
                            this.recoveryAttempts = i + 1;
                            fpQueueRescueWatchdog(600L, false);
                            return false;
                        }
                        if (z && numFpReqMediaSel != null && numFpReqMediaSel.intValue() == 1) {
                            this.needsTrackRefreshAfterNavLoss = true;
                        }
                        if (numFpReqMediaSel != null && numFpReqMediaSel.intValue() == 1) {
                            fpAssignSelGainLocked(1.0f, false);
                        } else if (numFpReqMediaSel == null) {
                            fpAssignSelGainLocked(1.0f, false);
                        }
                    } else {
                        fpAssignSelGainLocked(1.0f, false);
                    }
                    this.onLog.invoke("Cinema audio auto-recovered 100% after navigation ended (focusHeld=" + this.focusHeld + ", refreshAfterLoss=" + this.needsTrackRefreshAfterNavLoss + ")");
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

    public final synchronized void fpOnSelProfileChanged(int i) {
        Object obj;
        Object obj2;
        if (i == 1) {
            fpAbortRescueWatchdog();
            this.permanentLossConfirmed = false;
            this.interruptedByNavigation = false;
            this.interruptedByTransient = false;
            this.hadFocusLossDuringNav = false;
            this.needsTrackRefreshAfterNavLoss = false;
            if (this.focusRegisteredWithSystem) {
                fpAbandonMediaSel();
            }
            this.focusHeld = false;
            fpAssignSelGainLocked(1.0f, false);
        } else {
            this.mixModeNavWasActive = false;
            this.pendingMixRefreshAfterNavMs = 0L;
            fpPublishOuterMixLivePhaseLocked();
            if (this.track != null && !this.focusHeld) {
                long jLongValue = ((Number) this.nowMsProvider.invoke()).longValue();
                try {
                    Result.Companion companion = Result.Companion;
                    CinemaAudioPipeline cinemaAudioPipeline = this;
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
                    CinemaAudioPipeline cinemaAudioPipeline2 = this;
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
                if (fpVerifyAutoStreamOrOuterMediaBlocking(cinemaSystemAudioSnapshot2, carPlayAudioCoexistenceSnapshot2, jLongValue) || cinemaSystemAudioSnapshot2.getPriorityVoiceActive() || carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive()) {
                    this.permanentLossConfirmed = true;
                    fpDropTrackAndDspOnly();
                    fpAssignSelGainLocked(0.0f, true);
                    this.onLog.invoke("Cinema switched to smart-nav while CarPlay/external media active -> yielded cleanly");
                } else {
                    fpReqMediaSel(false);
                }
            }
        }
    }

    public final synchronized void fpReclaimSoundSelManually() {
        fpAbortRescueWatchdog();
        this.permanentLossConfirmed = false;
        this.interruptedByNavigation = false;
        this.interruptedByTransient = false;
        this.hadFocusLossDuringNav = false;
        this.needsTrackRefreshAfterNavLoss = false;
        this.manualReclaimUntilMs = ((Number) this.nowMsProvider.invoke()).longValue() + MANUAL_RECLAIM_GRACE_MS;
        if (((Number) this.audioFocusModeProvider.invoke()).intValue() == 1) {
            fpAssignSelGainLocked(1.0f, false);
        } else {
            fpReqMediaSel(true);
            fpAssignSelGainLocked(1.0f, false);
        }
    }

    /* JADX INFO: renamed from: currentFocusGain$ext_airplay_cinema, reason: from getter */
    public final float getFocusGain() {
        return this.focusGain;
    }

    public final boolean isMutedByFocusLoss$ext_airplay_cinema() {
        return this.focusGain <= 0.001f || this.permanentLossConfirmed;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    private final void fpPublishOuterMixLivePhaseLocked() {
        boolean z;
        if (this.track != null && !this.permanentLossConfirmed && this.focusGain > 0.001f) {
            z = ((Number) this.audioFocusModeProvider.invoke()).intValue() == 1;
        }
        this.onExternalMediaActiveChanged.invoke(Boolean.valueOf(z));
    }

    private final void fpAssignSelGainLocked(float f, boolean z) {
        this.focusGain = RangesKt.coerceIn(f, 0.0f, 1.0f);
        try {
            Result.Companion companion = Result.Companion;
            CinemaAudioPipeline cinemaAudioPipeline = this;
            AudioTrack audioTrack = this.track;
            Result.constructor-impl(audioTrack != null ? Integer.valueOf(audioTrack.setVolume(this.focusGain)) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        fpPublishOuterMixLivePhaseLocked();
        if (this.lastNotifiedMuted != z) {
            this.lastNotifiedMuted = z;
            try {
                Result.Companion companion3 = Result.Companion;
                CinemaAudioPipeline cinemaAudioPipeline2 = this;
                this.onMuteStateChanged.invoke(Boolean.valueOf(z));
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
    }

    static /* synthetic */ void scheduleRecoveryWatchdog$default(CinemaAudioPipeline cinemaAudioPipeline, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        cinemaAudioPipeline.fpQueueRescueWatchdog(j, z);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpRunRescueSample() {
        pollNavigationRecoveryStep$ext_airplay_cinema();
    }

    public static /* synthetic */ boolean checkMixModeNavigationTransition$ext_airplay_cinema$default(CinemaAudioPipeline cinemaAudioPipeline, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = ((Number) cinemaAudioPipeline.nowMsProvider.invoke()).longValue();
        }
        return cinemaAudioPipeline.checkMixModeNavigationTransition$ext_airplay_cinema(j);
    }

    public final synchronized boolean checkMixModeNavigationTransition$ext_airplay_cinema(long nowMs) {
        Object obj;
        Object obj2;
        if (((Number) this.audioFocusModeProvider.invoke()).intValue() != 1) {
            this.mixModeNavWasActive = false;
            this.pendingMixRefreshAfterNavMs = 0L;
            return false;
        }
        if (nowMs - this.lastMixNavProbeMs < 250) {
            return false;
        }
        this.lastMixNavProbeMs = nowMs;
        try {
            Result.Companion companion = Result.Companion;
            CinemaAudioPipeline cinemaAudioPipeline = this;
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
            CinemaAudioPipeline cinemaAudioPipeline2 = this;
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
            boolean z = carPlayAudioCoexistenceSnapshot2.fpFetchFinalAutoStreamNavEndedAtMs() > this.lastSeenCarPlayNavEndMs && carPlayAudioCoexistenceSnapshot2.fpFetchFinalAutoStreamNavEndedAtMs() > 0;
            if (this.mixModeNavWasActive || z) {
                this.mixModeNavWasActive = false;
                if (z) {
                    this.lastSeenCarPlayNavEndMs = carPlayAudioCoexistenceSnapshot2.fpFetchFinalAutoStreamNavEndedAtMs();
                }
                this.pendingMixRefreshAfterNavMs = Math.max(nowMs, carPlayAudioCoexistenceSnapshot2.fpFetchFinalAutoStreamNavEndedAtMs()) + MIX_NAV_REFRESH_SETTLE_MS;
            }
            long j = this.pendingMixRefreshAfterNavMs;
            if (j > 0 && nowMs >= j) {
                this.pendingMixRefreshAfterNavMs = 0L;
                if (!carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive() && !cinemaSystemAudioSnapshot2.getPriorityVoiceActive() && !fpVerifyAutoStreamOrOuterMediaBlocking(cinemaSystemAudioSnapshot2, carPlayAudioCoexistenceSnapshot2, nowMs)) {
                    this.onLog.invoke("Cinema mix-only mode: navigation ended + settled, refreshing AudioTrack to keep SA8295 AudioPatch awake");
                    return true;
                }
            }
            return false;
        }
        this.mixModeNavWasActive = true;
        this.pendingMixRefreshAfterNavMs = 0L;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void writeStereoPcm16$default(CinemaAudioPipeline cinemaAudioPipeline, byte[] bArr, int i, int i2, int i3, Function0 function0, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            function0 = new Function0() { // from class: com.zcplay.ext.cinema.CinemaAudioPipeline$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return Boolean.valueOf(CinemaAudioPipeline.writeStereoPcm16$lambda$23());
                }
            };
        }
        cinemaAudioPipeline.fpEmitStereoPcm16(bArr, i, i2, i3, function0);
    }

    public final void fpEmitStereoPcm16(byte[] bArr, int i, int i2, int i3, Function0<Boolean> function0) {
        byte[] output;
        int i4;
        int iProcess;
        Object obj;
        int i5 = i3;
        Intrinsics.checkNotNullParameter(bArr, "pcm");
        Intrinsics.checkNotNullParameter(function0, "current");
        synchronized (this) {
            if (((Boolean) function0.invoke()).booleanValue()) {
                if (i2 <= 0 || i5 <= 0) {
                    return;
                }
                int iIntValue = ((Number) this.audioFocusModeProvider.invoke()).intValue();
                if (iIntValue == 0 && this.permanentLossConfirmed) {
                    return;
                }
                int i6 = 0;
                boolean z = ((Boolean) this.surroundEnabledProvider.invoke()).booleanValue() && ((Boolean) this.surroundInstalledProvider.invoke()).booleanValue();
                AudioTrack audioTrack = this.track;
                boolean z2 = audioTrack != null && this.needsTrackRefreshAfterNavLoss;
                if (z2) {
                    this.needsTrackRefreshAfterNavLoss = false;
                }
                boolean z3 = z2 || (!z2 && audioTrack != null && iIntValue == 1 && checkMixModeNavigationTransition$ext_airplay_cinema$default(this, 0L, 1, null));
                if (this.track == null || this.activeSampleRate != i5 || this.activeSurroundFlag != z || this.activeFocusMode != iIntValue || z3) {
                    fpOpReconfigure(i5, z, iIntValue, z3);
                }
                AudioTrack audioTrack2 = this.track;
                if (audioTrack2 == null) {
                    return;
                }
                if (this.focusGain <= 0.001f) {
                    return;
                }
                PcmUpmixerSession pcmUpmixerSession = this.upmixer;
                if (pcmUpmixerSession != null) {
                    iProcess = pcmUpmixerSession.process(bArr, i, i2);
                    output = pcmUpmixerSession.getOutput();
                    i4 = 0;
                } else {
                    output = bArr;
                    i4 = i;
                    iProcess = i2;
                }
                if (iProcess <= 0) {
                    return;
                }
                for (GenericPcmProcessor genericPcmProcessor : this.dspChain) {
                    try {
                        Result.Companion companion = Result.Companion;
                        CinemaAudioPipeline cinemaAudioPipeline = this;
                        genericPcmProcessor.processInPlace(output, i4, iProcess, i5, this.activeChannels);
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    i5 = i3;
                }
                Unit unit = Unit.INSTANCE;
                long jNanoTime = System.nanoTime() + 120000000;
                while (i6 < iProcess) {
                    synchronized (this) {
                        if (this.track != audioTrack2 || !((Boolean) function0.invoke()).booleanValue() || this.focusGain <= 0.001f) {
                            return;
                        }
                        try {
                            Result.Companion companion3 = Result.Companion;
                            CinemaAudioPipeline cinemaAudioPipeline2 = this;
                            obj = Result.constructor-impl(Integer.valueOf(audioTrack2.write(output, i4 + i6, iProcess - i6, 1)));
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th2));
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = -3;
                        }
                        int iIntValue2 = ((Number) obj).intValue();
                        if (iIntValue2 < 0) {
                            this.onLog.invoke("Cinema audio write failed code=" + iIntValue2);
                            fpDropTrackAndDspOnly();
                            return;
                        }
                        i6 += iIntValue2;
                        if (iIntValue2 == 0) {
                            if (System.nanoTime() >= jNanoTime) {
                                this.onLog.invoke("Cinema audio stalled pending=" + (iProcess - i6));
                                synchronized (this) {
                                    if (this.track == audioTrack2) {
                                        fpDropTrackAndDspOnly();
                                    }
                                    Unit unit2 = Unit.INSTANCE;
                                }
                                return;
                            }
                            try {
                                Thread.sleep(3L);
                            } catch (InterruptedException unused) {
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    static /* synthetic */ void reconfigure$default(CinemaAudioPipeline cinemaAudioPipeline, int i, boolean z, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z2 = false;
        }
        cinemaAudioPipeline.fpOpReconfigure(i, z, i2, z2);
    }

    private final void fpOpReconfigure(int i, boolean z, int i2, boolean z2) {
        List<SurroundLayoutSpec> listListOf;
        PcmUpmixerSession pcmUpmixerSessionCreatePcmUpmixer;
        List<? extends GenericPcmProcessor> listEmptyList;
        Object obj;
        Object obj2;
        boolean z3 = true;
        boolean z4 = z2 || (i2 == 0 && this.focusHeld && this.focusRegisteredWithSystem);
        if (z4) {
            fpDropTrackAndDspOnly();
        } else {
            release();
        }
        this.activeSampleRate = i;
        this.activeSurroundFlag = z;
        this.activeFocusMode = i2;
        long jLongValue = ((Number) this.nowMsProvider.invoke()).longValue();
        boolean z5 = jLongValue < this.manualReclaimUntilMs;
        if (!z2 && !z5 && i2 == 0) {
            try {
                Result.Companion companion = Result.Companion;
                CinemaAudioPipeline cinemaAudioPipeline = this;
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
                CinemaAudioPipeline cinemaAudioPipeline2 = this;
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
            if (fpVerifyAutoStreamOrOuterMediaBlocking(cinemaSystemAudioSnapshot2, carPlayAudioCoexistenceSnapshot2, jLongValue) || cinemaSystemAudioSnapshot2.getPriorityVoiceActive() || carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive()) {
                this.permanentLossConfirmed = true;
                this.focusHeld = false;
                fpAssignSelGainLocked(0.0f, true);
                Function1<String, Unit> function1 = this.onLog;
                boolean zFpFetchAutoStreamMediaLive = carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamMediaLive();
                int iFpFetchLiveMediaTrackTally = cinemaSystemAudioSnapshot2.fpFetchLiveMediaTrackTally();
                if (!cinemaSystemAudioSnapshot2.getPriorityVoiceActive() && !carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive()) {
                    z3 = false;
                }
                function1.invoke("Cinema audio deferred: CarPlay/external media or voice already active (bridgeMedia=" + zFpFetchAutoStreamMediaLive + ", sysMedia=" + iFpFetchLiveMediaTrackTally + ", voice=" + z3 + ")");
                return;
            }
        }
        boolean z6 = z && ((Boolean) this.surroundInstalledProvider.invoke()).booleanValue();
        if (z6) {
            Companion companion5 = INSTANCE;
            listListOf = CollectionsKt.listOf(new SurroundLayoutSpec[]{companion5.fpGrid714(), companion5.fpGrid51(), new SurroundLayoutSpec(2, 12, "2.0")});
        } else {
            listListOf = CollectionsKt.listOf(new SurroundLayoutSpec(2, 12, "2.0"));
        }
        for (SurroundLayoutSpec surroundLayoutSpec : listListOf) {
            if (surroundLayoutSpec.getChannels() > 2) {
                pcmUpmixerSessionCreatePcmUpmixer = PluginRegistry.INSTANCE.createPcmUpmixer(i, surroundLayoutSpec, INSTANCE.fpBaseTheaterLevels(), surroundLayoutSpec.getMask());
                if (pcmUpmixerSessionCreatePcmUpmixer == null) {
                    continue;
                }
            } else {
                pcmUpmixerSessionCreatePcmUpmixer = null;
            }
            AudioTrack audioTrackFpAttemptComposeSoundTrack = fpAttemptComposeSoundTrack(i, surroundLayoutSpec);
            if (audioTrackFpAttemptComposeSoundTrack != null) {
                if (!z4) {
                    if (i2 == 0) {
                        fpReqMediaSel(false);
                    } else {
                        this.focusHeld = false;
                        fpAssignSelGainLocked(1.0f, false);
                    }
                }
                this.track = audioTrackFpAttemptComposeSoundTrack;
                this.upmixer = pcmUpmixerSessionCreatePcmUpmixer;
                this.activeChannels = surroundLayoutSpec.getChannels();
                this.activeChannelLabel = surroundLayoutSpec.getLabel();
                if (z6) {
                    listEmptyList = PluginRegistry.INSTANCE.createGenericPcmProcessors(this.context, i, surroundLayoutSpec.getChannels());
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                this.dspChain = listEmptyList;
                audioTrackFpAttemptComposeSoundTrack.setVolume(this.focusGain);
                audioTrackFpAttemptComposeSoundTrack.play();
                fpPublishOuterMixLivePhaseLocked();
                this.onLog.invoke("Cinema AudioTrack opened " + surroundLayoutSpec.getLabel() + " (" + surroundLayoutSpec.getChannels() + "ch @ " + i + "Hz, dsp=" + this.dspChain.size() + ", focusMode=" + i2 + ", refresh=" + z2 + ")");
                return;
            }
        }
        this.activeChannelLabel = "待机";
        this.onLog.invoke("Cinema AudioTrack failed to open for sr=" + i);
    }

    private final AudioTrack fpAttemptComposeSoundTrack(int i, SurroundLayoutSpec surroundLayoutSpec) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            CinemaAudioPipeline cinemaAudioPipeline = this;
            AudioTrack audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(i).setChannelMask(surroundLayoutSpec.getMask()).build()).setBufferSizeInBytes(Math.max(RangesKt.coerceAtLeast(AudioTrack.getMinBufferSize(i, surroundLayoutSpec.getChannels() <= 2 ? 12 : surroundLayoutSpec.getMask(), 2), ((surroundLayoutSpec.getChannels() * i) * 2) / 25) * 3, Math.max(((surroundLayoutSpec.getChannels() * i) * 2) / 4, surroundLayoutSpec.getChannels() * 4096))).setTransferMode(1).build();
            Intrinsics.checkNotNullExpressionValue(audioTrackBuild, "build(...)");
            if (audioTrackBuild.getState() != 1) {
                audioTrackBuild.release();
                audioTrackBuild = null;
            }
            obj = Result.constructor-impl(audioTrackBuild);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (AudioTrack) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final void fpDropTrackAndDspOnly() {
        AudioTrack audioTrack = this.track;
        this.track = null;
        this.onExternalMediaActiveChanged.invoke(false);
        if (audioTrack != null) {
            try {
                Result.Companion companion = Result.Companion;
                CinemaAudioPipeline cinemaAudioPipeline = this;
                audioTrack.pause();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.Companion;
                CinemaAudioPipeline cinemaAudioPipeline2 = this;
                audioTrack.flush();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            try {
                Result.Companion companion5 = Result.Companion;
                CinemaAudioPipeline cinemaAudioPipeline3 = this;
                audioTrack.release();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
        }
        PcmUpmixerSession pcmUpmixerSession = this.upmixer;
        if (pcmUpmixerSession != null) {
            pcmUpmixerSession.reset();
        }
        this.upmixer = null;
        for (GenericPcmProcessor genericPcmProcessor : this.dspChain) {
            try {
                Result.Companion companion7 = Result.Companion;
                CinemaAudioPipeline cinemaAudioPipeline4 = this;
                genericPcmProcessor.close();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th4));
            }
        }
        this.dspChain = CollectionsKt.emptyList();
        this.activeSampleRate = 0;
        this.activeChannels = 0;
        this.activeChannelLabel = "待机";
    }

    public final synchronized void release() {
        fpAbortRescueWatchdog();
        fpDropTrackAndDspOnly();
        fpAbandonMediaSel();
        this.interruptedByNavigation = false;
        this.interruptedByTransient = false;
        this.hadFocusLossDuringNav = false;
        this.needsTrackRefreshAfterNavLoss = false;
        this.permanentLossConfirmed = false;
        this.manualReclaimUntilMs = 0L;
        this.mixModeNavWasActive = false;
        this.lastMixNavProbeMs = 0L;
        this.pendingMixRefreshAfterNavMs = 0L;
        this.focusHeld = false;
        fpAssignSelGainLocked(1.0f, false);
    }

    private final Integer fpReqMediaSel(boolean z) {
        int iRequestAudioFocus;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Integer num = null;
        try {
            Result.Companion companion = Result.Companion;
            CinemaAudioPipeline cinemaAudioPipeline = this;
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
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.zcplay.ext.cinema.CinemaAudioPipeline$$ExternalSyntheticLambda10
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i) {
                    this.f$0.handleAudioFocusChange$ext_airplay_cinema(i);
                }
            };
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
            boolean z2 = false;
            try {
                if (i != 1) {
                    float f = 0.3f;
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
                        if (cinemaSystemAudioSnapshot2.getPriorityVoiceActive() || carPlayAudioCoexistenceSnapshot2.fpFetchAutoStreamPrioritySpeechLive()) {
                            fpAssignSelGainLocked(0.0f, true);
                        } else {
                            fpAssignSelGainLocked(0.3f, false);
                        }
                        scheduleRecoveryWatchdog$default(this, 500L, false, 2, null);
                    } else {
                        this.focusHeld = false;
                        this.focusRegisteredWithSystem = false;
                        this.focusRequest = null;
                        this.legacyFocusListener = null;
                        try {
                            Result.Companion companion6 = Result.Companion;
                            obj3 = Result.constructor-impl((CinemaSystemAudioSnapshot) this.systemAudioSnapshotProvider.invoke());
                        } catch (Throwable th3) {
                            Result.Companion companion7 = Result.Companion;
                            obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
                        }
                        CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot3 = new CinemaSystemAudioSnapshot(false, false, 0, 7, null);
                        if (Result.isFailure-impl(obj3)) {
                            obj3 = cinemaSystemAudioSnapshot3;
                        }
                        CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot4 = (CinemaSystemAudioSnapshot) obj3;
                        try {
                            Result.Companion companion8 = Result.Companion;
                            obj4 = Result.constructor-impl((CarPlayAudioCoexistenceSnapshot) this.carPlayBridgeProvider.invoke());
                        } catch (Throwable th4) {
                            Result.Companion companion9 = Result.Companion;
                            obj4 = Result.constructor-impl(ResultKt.createFailure(th4));
                        }
                        CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot3 = new CarPlayAudioCoexistenceSnapshot(false, false, false, false, 0L, 0L, 63, null);
                        if (Result.isFailure-impl(obj4)) {
                            obj4 = carPlayAudioCoexistenceSnapshot3;
                        }
                        CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot4 = (CarPlayAudioCoexistenceSnapshot) obj4;
                        if (cinemaSystemAudioSnapshot4.getPriorityVoiceActive() || carPlayAudioCoexistenceSnapshot4.fpFetchAutoStreamPrioritySpeechLive() || cinemaSystemAudioSnapshot4.fpFetchNavLive() || carPlayAudioCoexistenceSnapshot4.fpFetchAutoStreamNavLive()) {
                            this.interruptedByTransient = true;
                            if (!cinemaSystemAudioSnapshot4.getPriorityVoiceActive() && !carPlayAudioCoexistenceSnapshot4.fpFetchAutoStreamPrioritySpeechLive()) {
                                z2 = true;
                            }
                            this.interruptedByNavigation = z2;
                            if (!z2) {
                                f = 0.0f;
                            }
                            fpAssignSelGainLocked(f, !z2);
                            scheduleRecoveryWatchdog$default(this, 500L, false, 2, null);
                        } else if (!z) {
                            this.permanentLossConfirmed = true;
                            fpAssignSelGainLocked(0.0f, true);
                        } else {
                            fpAssignSelGainLocked(0.0f, true);
                        }
                    }
                } else {
                    this.focusHeld = true;
                    this.focusRegisteredWithSystem = true;
                    this.permanentLossConfirmed = false;
                    fpAssignSelGainLocked(1.0f, false);
                }
                this.onLog.invoke("Cinema audio focus request(reclaiming=" + z + ") result=" + i + " gain=" + this.focusGain + " registered=" + this.focusRegisteredWithSystem);
                Result.constructor-impl(Unit.INSTANCE);
                return numValueOf;
            } catch (Throwable th5) {
                th = th5;
                num = numValueOf;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        Result.Companion companion10 = Result.Companion;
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
                CinemaAudioPipeline cinemaAudioPipeline = this;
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
