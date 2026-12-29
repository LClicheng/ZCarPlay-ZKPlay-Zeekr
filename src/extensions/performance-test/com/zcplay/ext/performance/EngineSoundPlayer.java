package com.zcplay.ext.performance;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioPlaybackConfiguration;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.zcplay.plugin.sdk.GenericPcmProcessor;
import com.zcplay.plugin.sdk.PcmUpmixerSession;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.plugin.sdk.SurroundLayoutSpec;
import com.zcplay.plugin.sdk.SurroundLevelsSpec;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: EngineSoundPlayer.kt */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000 `2\u00020\u0001:\u0001`B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u00132\u0006\u0010;\u001a\u00020\u0016J\u000e\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u0018J'\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020,2\b\u0010@\u001a\u0004\u0018\u00010\u001a2\b\u0010A\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010BJ\u0006\u0010C\u001a\u00020\tJ\u0006\u0010D\u001a\u00020.J\u0006\u0010E\u001a\u00020\tJ\u0006\u0010F\u001a\u00020\tJ\b\u0010G\u001a\u00020\tH\u0002J \u0010H\u001a\u00020.2\u0006\u0010I\u001a\u00020\"2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\u0013H\u0002J\b\u0010M\u001a\u00020.H\u0002J\u0016\u0010N\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020.\u0018\u00010OH\u0002J\u0010\u0010P\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020\u0013H\u0002J\b\u0010R\u001a\u00020\tH\u0002J\u0010\u0010S\u001a\u00020.2\u0006\u0010I\u001a\u00020\"H\u0002J\u0018\u0010T\u001a\u00020.2\u0006\u0010U\u001a\u00020\u00132\u0006\u0010V\u001a\u00020.H\u0002J\u0012\u0010W\u001a\u00020\t2\b\b\u0002\u0010X\u001a\u00020.H\u0002J\u0010\u0010Y\u001a\u00020\t2\u0006\u0010Z\u001a\u00020\bH\u0002J\b\u0010[\u001a\u00020\tH\u0002J\u001c\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020.0O2\u0006\u0010]\u001a\u00020,H\u0002J\u0010\u0010^\u001a\u00020\t2\u0006\u0010_\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"Lcom/zcplay/ext/performance/EngineSoundPlayer;", "", "appContext", "Landroid/content/Context;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "onChannelLabelChanged", "Lkotlin/Function1;", "", "", "<init>", "(Landroid/content/Context;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;Lkotlin/jvm/functions/Function1;)V", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "synth", "Lcom/zcplay/ext/performance/EngineSynthCore;", "workerThread", "Ljava/lang/Thread;", "desiredProfile", "", "desiredVolume", "desiredMode", "Lcom/zcplay/ext/performance/DriveMode;", "latest", "Lcom/zcplay/ext/performance/DriveSnapshot;", "duck", "", "refresh", "configurationChanged", "value", "activeChannelLabel", "getActiveChannelLabel", "()Ljava/lang/String;", "track", "Landroid/media/AudioTrack;", "dspChain", "", "Lcom/zcplay/plugin/sdk/GenericPcmProcessor;", "upmixer", "Lcom/zcplay/plugin/sdk/PcmUpmixerSession;", "activeMask", "activeChannels", "routeKey", "lastRouteCheck", "", "forceStereo", "", "lastStats", "bridgeResolved", "fPriorityVoice", "Ljava/lang/reflect/Field;", "fNavActive", "fLastNavEnded", "navWasActive", "lastSeenNavEndMs", "pendingNavRefreshAtMs", "updateSettings", "profile", "volumePercent", "mode", "updateDriveSignal", "signal", "updatePedals", "time", "throttle", "brake", "(JLjava/lang/Double;Ljava/lang/Double;)V", "pluginsChanged", "isRunning", "start", "stop", "audioLoop", "writeBlock", "t", "pcm", "", "length", "openInitialRoute", "discoverPreferredOutputLayout", "Lkotlin/Pair;", "devicePriority", "type", "recordCurrentRouteKey", "checkRoute", "open", "mask", "compatibility", "releaseOutput", "notify", "setChannelLabel", "label", "resolveBridgeFields", "pollAudioCoexistence", "nowMs", "log", "msg", "Companion", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class EngineSoundPlayer {
    private static final int BLOCK_FRAMES = 480;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long MIX_NAV_REFRESH_SETTLE_MS = 300;
    private static final double NAV_DUCK_GAIN = 0.25d;
    private static final long ROUTE_CHECK_INTERVAL_MS = 3000;
    private static final int SAMPLE_RATE = 48000;
    private static final String TAG = "ZK-PerfSound";
    private volatile String activeChannelLabel;
    private int activeChannels;
    private int activeMask;
    private final Context appContext;
    private boolean bridgeResolved;
    private final AtomicBoolean configurationChanged;
    private volatile DriveMode desiredMode;
    private volatile int desiredProfile;
    private volatile int desiredVolume;
    private List<? extends GenericPcmProcessor> dspChain;
    private volatile double duck;
    private Field fLastNavEnded;
    private Field fNavActive;
    private Field fPriorityVoice;
    private boolean forceStereo;
    private final PluginRuntimeHost host;
    private long lastRouteCheck;
    private long lastSeenNavEndMs;
    private long lastStats;
    private volatile DriveSnapshot latest;
    private boolean navWasActive;
    private final Function1<String, Unit> onChannelLabelChanged;
    private long pendingNavRefreshAtMs;
    private final AtomicBoolean refresh;
    private String routeKey;
    private final AtomicBoolean running;
    private final EngineSynthCore synth;
    private volatile AudioTrack track;
    private PcmUpmixerSession upmixer;
    private Thread workerThread;

    /* JADX INFO: Access modifiers changed from: private */
    public final int fpNodePriority(int i) {
        if (i == 2) {
            return 2;
        }
        if (i == 19) {
            return 4;
        }
        if (i == 21) {
            return 1;
        }
        if (i == 5 || i == 6) {
            return 4;
        }
        return (i == 9 || i == 10) ? 3 : 99;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EngineSoundPlayer(Context context, PluginRuntimeHost pluginRuntimeHost, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.appContext = context;
        this.host = pluginRuntimeHost;
        this.onChannelLabelChanged = function1;
        this.running = new AtomicBoolean();
        this.synth = new EngineSynthCore(48000);
        this.desiredVolume = 65;
        this.desiredMode = DriveMode.SPORT;
        this.duck = 1.0d;
        this.refresh = new AtomicBoolean();
        this.configurationChanged = new AtomicBoolean();
        this.activeChannelLabel = "待机";
        this.dspChain = CollectionsKt.emptyList();
        this.activeMask = 12;
        this.activeChannels = 2;
        this.routeKey = "";
    }

    public /* synthetic */ EngineSoundPlayer(Context context, PluginRuntimeHost pluginRuntimeHost, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : pluginRuntimeHost, (i & 4) != 0 ? null : function1);
    }

    /* JADX INFO: compiled from: EngineSoundPlayer.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/zcplay/ext/performance/EngineSoundPlayer$Companion;", "", "<init>", "()V", "TAG", "", "SAMPLE_RATE", "", "BLOCK_FRAMES", "NAV_DUCK_GAIN", "", "MIX_NAV_REFRESH_SETTLE_MS", "", "ROUTE_CHECK_INTERVAL_MS", "isSurroundUpmixInstalled", "", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean fpVerifySpatialUpmixInstalled() {
            return PluginRegistry.INSTANCE.isExtensionLoaded("music_surround_upmix");
        }
    }

    public final String getActiveChannelLabel() {
        return this.activeChannelLabel;
    }

    public final void fpPatchPrefs(int i, int i2, DriveMode driveMode) {
        Intrinsics.checkNotNullParameter(driveMode, "mode");
        this.desiredProfile = SoundProfile.INSTANCE.normalize(i);
        this.desiredVolume = RangesKt.coerceIn(i2, 10, 100);
        this.desiredMode = driveMode;
    }

    public final synchronized void fpPatchDriveSignal(DriveSnapshot driveSnapshot) {
        Intrinsics.checkNotNullParameter(driveSnapshot, "signal");
        DriveSnapshot driveSnapshot2 = this.latest;
        this.latest = (driveSnapshot2 == null || driveSnapshot2.fpFetchPedalClk() <= driveSnapshot.fpFetchPedalClk()) ? driveSnapshot : DriveSnapshot.copy$default(driveSnapshot, 0L, driveSnapshot2.fpFetchPedalClk(), 0.0d, driveSnapshot2.getThrottle(), driveSnapshot2.fpFetchBrake(), null, null, 101, null);
    }

    public final synchronized void fpPatchPedals(long j, Double d, Double d2) {
        DriveSnapshot driveSnapshot = this.latest;
        if (driveSnapshot == null) {
            return;
        }
        if (j >= driveSnapshot.fpFetchPedalClk() && driveSnapshot.fresh(j)) {
            this.latest = DriveSnapshot.copy$default(driveSnapshot, 0L, j, 0.0d, d, d2, null, null, 101, null);
        }
    }

    public final void fpOpPluginsChanged() {
        this.configurationChanged.set(true);
    }

    public final boolean isRunning() {
        return this.running.get();
    }

    public final synchronized void start() {
        if (this.running.compareAndSet(false, true)) {
            Thread thread = new Thread(new Runnable() { // from class: com.zcplay.ext.performance.EngineSoundPlayer$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f$0.fpSoundLoop();
                }
            }, "zkperf-engine");
            thread.setDaemon(true);
            thread.start();
            this.workerThread = thread;
        }
    }

    public final synchronized void stop() {
        Unit unit;
        this.running.set(false);
        try {
            Result.Companion companion = Result.Companion;
            EngineSoundPlayer engineSoundPlayer = this;
            AudioTrack audioTrack = this.track;
            if (audioTrack != null) {
                audioTrack.pause();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        Thread thread = this.workerThread;
        if (thread != null) {
            thread.interrupt();
        }
        this.latest = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread audioLoop$lambda$3(Runnable runnable) {
        Thread thread = new Thread(runnable, "zkperf-coexistence");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x01d3 A[Catch: Exception -> 0x039c, InterruptedException -> 0x039e, all -> 0x03cf, TryCatch #10 {all -> 0x03cf, blocks: (B:79:0x0167, B:83:0x017e, B:89:0x0198, B:93:0x01b1, B:95:0x01c4, B:98:0x01cd, B:107:0x01e2, B:124:0x0239, B:127:0x0242, B:129:0x024a, B:138:0x0278, B:143:0x0294, B:145:0x029a, B:147:0x02a2, B:149:0x02a8, B:151:0x02ac, B:153:0x02b1, B:154:0x02b6, B:156:0x02c0, B:158:0x02c8, B:162:0x02d8, B:163:0x02e1, B:142:0x0291, B:115:0x0215, B:118:0x0221, B:120:0x0231, B:168:0x0353, B:170:0x0357, B:114:0x020b, B:100:0x01d3, B:92:0x01ad, B:54:0x0101, B:58:0x0110, B:62:0x0118, B:65:0x0124, B:68:0x0134, B:72:0x0147, B:74:0x014d, B:199:0x03ac, B:174:0x036e, B:179:0x037a, B:180:0x037d, B:182:0x0383, B:184:0x0387, B:185:0x038a), top: B:230:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:117:0x0220  */
    /* JADX WARN: Code duplicated, block: B:126:0x0241  */
    /* JADX WARN: Code duplicated, block: B:129:0x024a A[Catch: Exception -> 0x039c, InterruptedException -> 0x039e, all -> 0x03cf, TRY_LEAVE, TryCatch #10 {all -> 0x03cf, blocks: (B:79:0x0167, B:83:0x017e, B:89:0x0198, B:93:0x01b1, B:95:0x01c4, B:98:0x01cd, B:107:0x01e2, B:124:0x0239, B:127:0x0242, B:129:0x024a, B:138:0x0278, B:143:0x0294, B:145:0x029a, B:147:0x02a2, B:149:0x02a8, B:151:0x02ac, B:153:0x02b1, B:154:0x02b6, B:156:0x02c0, B:158:0x02c8, B:162:0x02d8, B:163:0x02e1, B:142:0x0291, B:115:0x0215, B:118:0x0221, B:120:0x0231, B:168:0x0353, B:170:0x0357, B:114:0x020b, B:100:0x01d3, B:92:0x01ad, B:54:0x0101, B:58:0x0110, B:62:0x0118, B:65:0x0124, B:68:0x0134, B:72:0x0147, B:74:0x014d, B:199:0x03ac, B:174:0x036e, B:179:0x037a, B:180:0x037d, B:182:0x0383, B:184:0x0387, B:185:0x038a), top: B:230:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:141:0x028c  */
    /* JADX WARN: Code duplicated, block: B:145:0x029a A[Catch: Exception -> 0x039c, InterruptedException -> 0x039e, all -> 0x03cf, TryCatch #10 {all -> 0x03cf, blocks: (B:79:0x0167, B:83:0x017e, B:89:0x0198, B:93:0x01b1, B:95:0x01c4, B:98:0x01cd, B:107:0x01e2, B:124:0x0239, B:127:0x0242, B:129:0x024a, B:138:0x0278, B:143:0x0294, B:145:0x029a, B:147:0x02a2, B:149:0x02a8, B:151:0x02ac, B:153:0x02b1, B:154:0x02b6, B:156:0x02c0, B:158:0x02c8, B:162:0x02d8, B:163:0x02e1, B:142:0x0291, B:115:0x0215, B:118:0x0221, B:120:0x0231, B:168:0x0353, B:170:0x0357, B:114:0x020b, B:100:0x01d3, B:92:0x01ad, B:54:0x0101, B:58:0x0110, B:62:0x0118, B:65:0x0124, B:68:0x0134, B:72:0x0147, B:74:0x014d, B:199:0x03ac, B:174:0x036e, B:179:0x037a, B:180:0x037d, B:182:0x0383, B:184:0x0387, B:185:0x038a), top: B:230:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:147:0x02a2 A[Catch: Exception -> 0x039c, InterruptedException -> 0x039e, all -> 0x03cf, TRY_LEAVE, TryCatch #10 {all -> 0x03cf, blocks: (B:79:0x0167, B:83:0x017e, B:89:0x0198, B:93:0x01b1, B:95:0x01c4, B:98:0x01cd, B:107:0x01e2, B:124:0x0239, B:127:0x0242, B:129:0x024a, B:138:0x0278, B:143:0x0294, B:145:0x029a, B:147:0x02a2, B:149:0x02a8, B:151:0x02ac, B:153:0x02b1, B:154:0x02b6, B:156:0x02c0, B:158:0x02c8, B:162:0x02d8, B:163:0x02e1, B:142:0x0291, B:115:0x0215, B:118:0x0221, B:120:0x0231, B:168:0x0353, B:170:0x0357, B:114:0x020b, B:100:0x01d3, B:92:0x01ad, B:54:0x0101, B:58:0x0110, B:62:0x0118, B:65:0x0124, B:68:0x0134, B:72:0x0147, B:74:0x014d, B:199:0x03ac, B:174:0x036e, B:179:0x037a, B:180:0x037d, B:182:0x0383, B:184:0x0387, B:185:0x038a), top: B:230:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02b6 A[Catch: Exception -> 0x039c, InterruptedException -> 0x039e, all -> 0x03cf, TryCatch #10 {all -> 0x03cf, blocks: (B:79:0x0167, B:83:0x017e, B:89:0x0198, B:93:0x01b1, B:95:0x01c4, B:98:0x01cd, B:107:0x01e2, B:124:0x0239, B:127:0x0242, B:129:0x024a, B:138:0x0278, B:143:0x0294, B:145:0x029a, B:147:0x02a2, B:149:0x02a8, B:151:0x02ac, B:153:0x02b1, B:154:0x02b6, B:156:0x02c0, B:158:0x02c8, B:162:0x02d8, B:163:0x02e1, B:142:0x0291, B:115:0x0215, B:118:0x0221, B:120:0x0231, B:168:0x0353, B:170:0x0357, B:114:0x020b, B:100:0x01d3, B:92:0x01ad, B:54:0x0101, B:58:0x0110, B:62:0x0118, B:65:0x0124, B:68:0x0134, B:72:0x0147, B:74:0x014d, B:199:0x03ac, B:174:0x036e, B:179:0x037a, B:180:0x037d, B:182:0x0383, B:184:0x0387, B:185:0x038a), top: B:230:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:156:0x02c0 A[Catch: Exception -> 0x039c, InterruptedException -> 0x039e, all -> 0x03cf, TryCatch #10 {all -> 0x03cf, blocks: (B:79:0x0167, B:83:0x017e, B:89:0x0198, B:93:0x01b1, B:95:0x01c4, B:98:0x01cd, B:107:0x01e2, B:124:0x0239, B:127:0x0242, B:129:0x024a, B:138:0x0278, B:143:0x0294, B:145:0x029a, B:147:0x02a2, B:149:0x02a8, B:151:0x02ac, B:153:0x02b1, B:154:0x02b6, B:156:0x02c0, B:158:0x02c8, B:162:0x02d8, B:163:0x02e1, B:142:0x0291, B:115:0x0215, B:118:0x0221, B:120:0x0231, B:168:0x0353, B:170:0x0357, B:114:0x020b, B:100:0x01d3, B:92:0x01ad, B:54:0x0101, B:58:0x0110, B:62:0x0118, B:65:0x0124, B:68:0x0134, B:72:0x0147, B:74:0x014d, B:199:0x03ac, B:174:0x036e, B:179:0x037a, B:180:0x037d, B:182:0x0383, B:184:0x0387, B:185:0x038a), top: B:230:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:158:0x02c8 A[Catch: Exception -> 0x039c, InterruptedException -> 0x039e, all -> 0x03cf, TryCatch #10 {all -> 0x03cf, blocks: (B:79:0x0167, B:83:0x017e, B:89:0x0198, B:93:0x01b1, B:95:0x01c4, B:98:0x01cd, B:107:0x01e2, B:124:0x0239, B:127:0x0242, B:129:0x024a, B:138:0x0278, B:143:0x0294, B:145:0x029a, B:147:0x02a2, B:149:0x02a8, B:151:0x02ac, B:153:0x02b1, B:154:0x02b6, B:156:0x02c0, B:158:0x02c8, B:162:0x02d8, B:163:0x02e1, B:142:0x0291, B:115:0x0215, B:118:0x0221, B:120:0x0231, B:168:0x0353, B:170:0x0357, B:114:0x020b, B:100:0x01d3, B:92:0x01ad, B:54:0x0101, B:58:0x0110, B:62:0x0118, B:65:0x0124, B:68:0x0134, B:72:0x0147, B:74:0x014d, B:199:0x03ac, B:174:0x036e, B:179:0x037a, B:180:0x037d, B:182:0x0383, B:184:0x0387, B:185:0x038a), top: B:230:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:159:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:173:0x036a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0374  */
    /* JADX WARN: Code duplicated, block: B:177:0x0376  */
    /* JADX WARN: Code duplicated, block: B:182:0x0383 A[Catch: InterruptedException -> 0x0397, Exception -> 0x039c, all -> 0x03cf, TRY_LEAVE, TryCatch #10 {all -> 0x03cf, blocks: (B:79:0x0167, B:83:0x017e, B:89:0x0198, B:93:0x01b1, B:95:0x01c4, B:98:0x01cd, B:107:0x01e2, B:124:0x0239, B:127:0x0242, B:129:0x024a, B:138:0x0278, B:143:0x0294, B:145:0x029a, B:147:0x02a2, B:149:0x02a8, B:151:0x02ac, B:153:0x02b1, B:154:0x02b6, B:156:0x02c0, B:158:0x02c8, B:162:0x02d8, B:163:0x02e1, B:142:0x0291, B:115:0x0215, B:118:0x0221, B:120:0x0231, B:168:0x0353, B:170:0x0357, B:114:0x020b, B:100:0x01d3, B:92:0x01ad, B:54:0x0101, B:58:0x0110, B:62:0x0118, B:65:0x0124, B:68:0x0134, B:72:0x0147, B:74:0x014d, B:199:0x03ac, B:174:0x036e, B:179:0x037a, B:180:0x037d, B:182:0x0383, B:184:0x0387, B:185:0x038a), top: B:230:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:228:0x01f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x03c8 A[EDGE_INSN: B:244:0x03c8->B:200:0x03c8 BREAK  A[LOOP:0: B:14:0x0083->B:187:0x0394], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ab A[Catch: all -> 0x03a5, Exception -> 0x03a9, InterruptedException -> 0x03df, TRY_LEAVE, TryCatch #5 {InterruptedException -> 0x03df, blocks: (B:3:0x000c, B:8:0x004b, B:13:0x0073, B:14:0x0083, B:16:0x008b, B:18:0x0093, B:20:0x0099, B:21:0x009f, B:22:0x00a1, B:25:0x00ab, B:29:0x00b6, B:12:0x006a, B:7:0x0042), top: B:222:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00be A[Catch: InterruptedException -> 0x0367, all -> 0x03a5, Exception -> 0x03a9, TRY_ENTER, TryCatch #11 {InterruptedException -> 0x0367, blocks: (B:27:0x00b3, B:32:0x00be, B:34:0x00c8, B:36:0x00d0, B:38:0x00d4, B:43:0x00df), top: B:231:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8 A[Catch: InterruptedException -> 0x0367, all -> 0x03a5, Exception -> 0x03a9, TryCatch #11 {InterruptedException -> 0x0367, blocks: (B:27:0x00b3, B:32:0x00be, B:34:0x00c8, B:36:0x00d0, B:38:0x00d4, B:43:0x00df), top: B:231:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df A[Catch: InterruptedException -> 0x0367, all -> 0x03a5, Exception -> 0x03a9, TRY_LEAVE, TryCatch #11 {InterruptedException -> 0x0367, blocks: (B:27:0x00b3, B:32:0x00be, B:34:0x00c8, B:36:0x00d0, B:38:0x00d4, B:43:0x00df), top: B:231:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0101 A[Catch: Exception -> 0x039c, InterruptedException -> 0x039e, all -> 0x03cf, TRY_ENTER, TryCatch #10 {all -> 0x03cf, blocks: (B:79:0x0167, B:83:0x017e, B:89:0x0198, B:93:0x01b1, B:95:0x01c4, B:98:0x01cd, B:107:0x01e2, B:124:0x0239, B:127:0x0242, B:129:0x024a, B:138:0x0278, B:143:0x0294, B:145:0x029a, B:147:0x02a2, B:149:0x02a8, B:151:0x02ac, B:153:0x02b1, B:154:0x02b6, B:156:0x02c0, B:158:0x02c8, B:162:0x02d8, B:163:0x02e1, B:142:0x0291, B:115:0x0215, B:118:0x0221, B:120:0x0231, B:168:0x0353, B:170:0x0357, B:114:0x020b, B:100:0x01d3, B:92:0x01ad, B:54:0x0101, B:58:0x0110, B:62:0x0118, B:65:0x0124, B:68:0x0134, B:72:0x0147, B:74:0x014d, B:199:0x03ac, B:174:0x036e, B:179:0x037a, B:180:0x037d, B:182:0x0383, B:184:0x0387, B:185:0x038a), top: B:230:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:56:0x010e  */
    /* JADX WARN: Code duplicated, block: B:57:0x010f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:61:0x0117  */
    /* JADX WARN: Code duplicated, block: B:63:0x0121  */
    /* JADX WARN: Code duplicated, block: B:65:0x0124 A[Catch: Exception -> 0x039c, InterruptedException -> 0x039e, all -> 0x03cf, TryCatch #10 {all -> 0x03cf, blocks: (B:79:0x0167, B:83:0x017e, B:89:0x0198, B:93:0x01b1, B:95:0x01c4, B:98:0x01cd, B:107:0x01e2, B:124:0x0239, B:127:0x0242, B:129:0x024a, B:138:0x0278, B:143:0x0294, B:145:0x029a, B:147:0x02a2, B:149:0x02a8, B:151:0x02ac, B:153:0x02b1, B:154:0x02b6, B:156:0x02c0, B:158:0x02c8, B:162:0x02d8, B:163:0x02e1, B:142:0x0291, B:115:0x0215, B:118:0x0221, B:120:0x0231, B:168:0x0353, B:170:0x0357, B:114:0x020b, B:100:0x01d3, B:92:0x01ad, B:54:0x0101, B:58:0x0110, B:62:0x0118, B:65:0x0124, B:68:0x0134, B:72:0x0147, B:74:0x014d, B:199:0x03ac, B:174:0x036e, B:179:0x037a, B:180:0x037d, B:182:0x0383, B:184:0x0387, B:185:0x038a), top: B:230:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0130  */
    /* JADX WARN: Code duplicated, block: B:68:0x0134 A[Catch: Exception -> 0x039c, InterruptedException -> 0x039e, all -> 0x03cf, TryCatch #10 {all -> 0x03cf, blocks: (B:79:0x0167, B:83:0x017e, B:89:0x0198, B:93:0x01b1, B:95:0x01c4, B:98:0x01cd, B:107:0x01e2, B:124:0x0239, B:127:0x0242, B:129:0x024a, B:138:0x0278, B:143:0x0294, B:145:0x029a, B:147:0x02a2, B:149:0x02a8, B:151:0x02ac, B:153:0x02b1, B:154:0x02b6, B:156:0x02c0, B:158:0x02c8, B:162:0x02d8, B:163:0x02e1, B:142:0x0291, B:115:0x0215, B:118:0x0221, B:120:0x0231, B:168:0x0353, B:170:0x0357, B:114:0x020b, B:100:0x01d3, B:92:0x01ad, B:54:0x0101, B:58:0x0110, B:62:0x0118, B:65:0x0124, B:68:0x0134, B:72:0x0147, B:74:0x014d, B:199:0x03ac, B:174:0x036e, B:179:0x037a, B:180:0x037d, B:182:0x0383, B:184:0x0387, B:185:0x038a), top: B:230:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0141  */
    /* JADX WARN: Code duplicated, block: B:71:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x0160  */
    /* JADX WARN: Code duplicated, block: B:81:0x0173  */
    /* JADX WARN: Code duplicated, block: B:82:0x0179  */
    /* JADX WARN: Code duplicated, block: B:88:0x0196  */
    /* JADX WARN: Code duplicated, block: B:91:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ad A[Catch: Exception -> 0x039c, InterruptedException -> 0x039e, all -> 0x03cf, TryCatch #10 {all -> 0x03cf, blocks: (B:79:0x0167, B:83:0x017e, B:89:0x0198, B:93:0x01b1, B:95:0x01c4, B:98:0x01cd, B:107:0x01e2, B:124:0x0239, B:127:0x0242, B:129:0x024a, B:138:0x0278, B:143:0x0294, B:145:0x029a, B:147:0x02a2, B:149:0x02a8, B:151:0x02ac, B:153:0x02b1, B:154:0x02b6, B:156:0x02c0, B:158:0x02c8, B:162:0x02d8, B:163:0x02e1, B:142:0x0291, B:115:0x0215, B:118:0x0221, B:120:0x0231, B:168:0x0353, B:170:0x0357, B:114:0x020b, B:100:0x01d3, B:92:0x01ad, B:54:0x0101, B:58:0x0110, B:62:0x0118, B:65:0x0124, B:68:0x0134, B:72:0x0147, B:74:0x014d, B:199:0x03ac, B:174:0x036e, B:179:0x037a, B:180:0x037d, B:182:0x0383, B:184:0x0387, B:185:0x038a), top: B:230:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01c4 A[Catch: Exception -> 0x039c, InterruptedException -> 0x039e, all -> 0x03cf, TryCatch #10 {all -> 0x03cf, blocks: (B:79:0x0167, B:83:0x017e, B:89:0x0198, B:93:0x01b1, B:95:0x01c4, B:98:0x01cd, B:107:0x01e2, B:124:0x0239, B:127:0x0242, B:129:0x024a, B:138:0x0278, B:143:0x0294, B:145:0x029a, B:147:0x02a2, B:149:0x02a8, B:151:0x02ac, B:153:0x02b1, B:154:0x02b6, B:156:0x02c0, B:158:0x02c8, B:162:0x02d8, B:163:0x02e1, B:142:0x0291, B:115:0x0215, B:118:0x0221, B:120:0x0231, B:168:0x0353, B:170:0x0357, B:114:0x020b, B:100:0x01d3, B:92:0x01ad, B:54:0x0101, B:58:0x0110, B:62:0x0118, B:65:0x0124, B:68:0x0134, B:72:0x0147, B:74:0x014d, B:199:0x03ac, B:174:0x036e, B:179:0x037a, B:180:0x037d, B:182:0x0383, B:184:0x0387, B:185:0x038a), top: B:230:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01c9  */
    public final void fpSoundLoop() throws Throwable {
        int i;
        Object obj;
        byte[] bArr;
        double d;
        boolean z;
        boolean z2;
        boolean z3;
        DriveSnapshot driveSnapshot;
        double dDoubleValue;
        double dDoubleValue2;
        AudioTrack audioTrack;
        DriveSnapshot driveSnapshot2;
        boolean z4;
        boolean z5;
        Pair<Double, Double> pairFpLocateSoundPedalLoads;
        DriveSnapshot driveSnapshot3;
        Double throttle;
        Double throttle2;
        Double dFpFetchBrake;
        boolean z6;
        double d2;
        double d3;
        double d4;
        PcmUpmixerSession pcmUpmixerSession;
        int i2;
        double speed;
        GearState gear;
        boolean z7;
        int iRender;
        Object obj2;
        byte[] bArr2;
        int i3;
        byte[] bArr3;
        int i4;
        long jMax;
        long jMax2;
        int i5;
        byte[] bArr4;
        int i6;
        int i7;
        boolean z8;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.zcplay.ext.performance.EngineSoundPlayer$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return EngineSoundPlayer.audioLoop$lambda$3(runnable);
            }
        });
        boolean z9 = false;
        try {
            try {
                try {
                    File fileAssetsDirFor = PluginRegistry.INSTANCE.assetsDirFor(SamplingKt.PERFORMANCE);
                    this.synth.fpAssignFlatSamples(EngineClips.INSTANCE.load(fileAssetsDirFor, "flat6"));
                    this.synth.fpAssignV8Samples(EngineClips.INSTANCE.load(fileAssetsDirFor, "v8"));
                    this.synth.reset();
                    try {
                        Result.Companion companion = Result.Companion;
                        EngineSoundPlayer engineSoundPlayer = this;
                        audioLoop$poll(this);
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new Runnable() { // from class: com.zcplay.ext.performance.EngineSoundPlayer$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            EngineSoundPlayer.audioLoop$lambda$6(this.f$0);
                        }
                    }, 60L, 80L, TimeUnit.MILLISECONDS);
                    try {
                        Result.Companion companion3 = Result.Companion;
                        EngineSoundPlayer engineSoundPlayer2 = this;
                        Process.setThreadPriority(-16);
                        Result.constructor-impl(Unit.INSTANCE);
                        while (true) {
                            if (!this.running.get()) {
                                scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                break;
                            }
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            if (this.track == null) {
                                if (!fpEnterInitialCourse()) {
                                    Thread.sleep(250L);
                                } else {
                                    this.lastRouteCheck = jElapsedRealtime;
                                    audioTrack = this.track;
                                    if (audioTrack == null) {
                                        if (!this.refresh.getAndSet(z9)) {
                                            scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                            i7 = this.activeMask;
                                            if (this.upmixer != null) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            z9 = false;
                                            releaseOutput$default(this, false, 1, null);
                                            if (!open(i7, z8)) {
                                                this.forceStereo = true;
                                                open(12, false);
                                            }
                                            this.routeKey = "";
                                            this.lastRouteCheck = jElapsedRealtime;
                                            d = d;
                                            scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                        } else {
                                            if (this.configurationChanged.getAndSet(false)) {
                                                scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                                i7 = this.activeMask;
                                                if (this.upmixer != null) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                z9 = false;
                                                releaseOutput$default(this, false, 1, null);
                                                if (!open(i7, z8)) {
                                                    this.forceStereo = true;
                                                    open(12, false);
                                                }
                                                this.routeKey = "";
                                                this.lastRouteCheck = jElapsedRealtime;
                                                d = d;
                                                scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                            } else {
                                                if (jElapsedRealtime - this.lastRouteCheck >= ROUTE_CHECK_INTERVAL_MS) {
                                                    this.lastRouteCheck = jElapsedRealtime;
                                                    if (fpAuditCourse(audioTrack)) {
                                                    }
                                                }
                                                driveSnapshot2 = this.latest;
                                                if (driveSnapshot2 == null) {
                                                    z4 = false;
                                                } else {
                                                    z4 = false;
                                                }
                                                if (z4) {
                                                    Intrinsics.checkNotNull(driveSnapshot2);
                                                    if (driveSnapshot2.fpOpPedalFresh(jElapsedRealtime)) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                } else {
                                                    z5 = false;
                                                }
                                                if (driveSnapshot2 != driveSnapshot) {
                                                    if (z4) {
                                                        Intrinsics.checkNotNull(driveSnapshot2);
                                                        double speed2 = driveSnapshot2.getSpeed();
                                                        throttle2 = driveSnapshot2.getThrottle();
                                                        if (!z5) {
                                                            throttle2 = null;
                                                        }
                                                        dFpFetchBrake = driveSnapshot2.fpFetchBrake();
                                                        if (!z5) {
                                                            dFpFetchBrake = null;
                                                        }
                                                        pairFpLocateSoundPedalLoads = EngineSoundPlayerKt.fpLocateSoundPedalLoads(speed2, throttle2, dFpFetchBrake, driveSnapshot2.getG());
                                                    } else {
                                                        pairFpLocateSoundPedalLoads = null;
                                                    }
                                                    if (pairFpLocateSoundPedalLoads != null) {
                                                        dDoubleValue = ((Number) pairFpLocateSoundPedalLoads.getFirst()).doubleValue();
                                                    } else {
                                                        dDoubleValue = 0.0d;
                                                    }
                                                    if (pairFpLocateSoundPedalLoads != null) {
                                                        dDoubleValue2 = ((Number) pairFpLocateSoundPedalLoads.getSecond()).doubleValue();
                                                    } else {
                                                        dDoubleValue2 = 0.0d;
                                                    }
                                                    if (z5) {
                                                        z3 = false;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    z2 = z5;
                                                    driveSnapshot3 = driveSnapshot2;
                                                    z = z4;
                                                } else {
                                                    if (z4) {
                                                        Intrinsics.checkNotNull(driveSnapshot2);
                                                        double speed3 = driveSnapshot2.getSpeed();
                                                        throttle2 = driveSnapshot2.getThrottle();
                                                        if (!z5) {
                                                            throttle2 = null;
                                                        }
                                                        dFpFetchBrake = driveSnapshot2.fpFetchBrake();
                                                        if (!z5) {
                                                            dFpFetchBrake = null;
                                                        }
                                                        pairFpLocateSoundPedalLoads = EngineSoundPlayerKt.fpLocateSoundPedalLoads(speed3, throttle2, dFpFetchBrake, driveSnapshot2.getG());
                                                    } else {
                                                        pairFpLocateSoundPedalLoads = null;
                                                    }
                                                    if (pairFpLocateSoundPedalLoads != null) {
                                                        dDoubleValue = ((Number) pairFpLocateSoundPedalLoads.getFirst()).doubleValue();
                                                    } else {
                                                        dDoubleValue = 0.0d;
                                                    }
                                                    if (pairFpLocateSoundPedalLoads != null) {
                                                        dDoubleValue2 = ((Number) pairFpLocateSoundPedalLoads.getSecond()).doubleValue();
                                                    } else {
                                                        dDoubleValue2 = 0.0d;
                                                    }
                                                    if (z5) {
                                                        z3 = false;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    z2 = z5;
                                                    driveSnapshot3 = driveSnapshot2;
                                                    z = z4;
                                                }
                                                z6 = z3;
                                                double d5 = dDoubleValue2;
                                                double d6 = this.duck - d;
                                                if (this.duck < d) {
                                                    d2 = 0.35d;
                                                } else {
                                                    d2 = 0.1d;
                                                }
                                                d3 = d + (d2 * d6);
                                                if (this.duck == 0.0d) {
                                                    d4 = d3;
                                                } else {
                                                    d4 = d3;
                                                }
                                                this.synth.setProfile(this.desiredProfile);
                                                this.synth.setMode(this.desiredMode);
                                                pcmUpmixerSession = this.upmixer;
                                                if (pcmUpmixerSession != null) {
                                                    i2 = 12;
                                                } else {
                                                    i2 = this.activeMask;
                                                }
                                                double d7 = d4;
                                                double d8 = ((double) this.desiredVolume) * 0.0085d * d7;
                                                EngineSynthCore engineSynthCore = this.synth;
                                                if (driveSnapshot2 != null) {
                                                    speed = driveSnapshot2.getSpeed();
                                                } else {
                                                    speed = 0.0d;
                                                }
                                                if (driveSnapshot2 != null) {
                                                    gear = GearState.UNKNOWN;
                                                } else {
                                                    gear = GearState.UNKNOWN;
                                                }
                                                GearState gearState = gear;
                                                if (z4) {
                                                    z7 = false;
                                                } else {
                                                    z7 = false;
                                                }
                                                double d9 = dDoubleValue;
                                                iRender = engineSynthCore.render(bArr, 480, i2, speed, d9, d5, gearState, d8, z7, z6);
                                                if (pcmUpmixerSession == null) {
                                                    bArr2 = bArr;
                                                } else {
                                                    Result.Companion companion4 = Result.Companion;
                                                    EngineSoundPlayer engineSoundPlayer3 = this;
                                                    obj2 = Result.constructor-impl(Integer.valueOf(pcmUpmixerSession.process(bArr, 0, iRender)));
                                                    if (Result.isFailure-impl(obj2)) {
                                                        obj2 = -1;
                                                    }
                                                    iRender = ((Number) obj2).intValue();
                                                    byte[] output = pcmUpmixerSession.getOutput();
                                                    if (iRender == this.activeChannels * 960) {
                                                    }
                                                    this.forceStereo = true;
                                                    releaseOutput$default(this, false, 1, null);
                                                    driveSnapshot = driveSnapshot3;
                                                    dDoubleValue = d9;
                                                    dDoubleValue2 = d5;
                                                    z3 = z6;
                                                    scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                                    d = d7;
                                                }
                                                i3 = iRender;
                                                if (!this.synth.isSilent()) {
                                                    i5 = 0;
                                                    while (i5 < this.dspChain.size()) {
                                                        int i8 = i5 + 1;
                                                        GenericPcmProcessor genericPcmProcessor = this.dspChain.get(i5);
                                                        Result.Companion companion5 = Result.Companion;
                                                        EngineSoundPlayer engineSoundPlayer4 = this;
                                                        genericPcmProcessor.processInPlace(bArr2, 0, i3, 48000, this.activeChannels);
                                                        bArr4 = bArr2;
                                                        i6 = i3;
                                                        Result.constructor-impl(Unit.INSTANCE);
                                                        bArr2 = bArr4;
                                                        i5 = i8;
                                                        i3 = i6;
                                                    }
                                                    bArr3 = bArr2;
                                                    i4 = i3;
                                                } else {
                                                    bArr3 = bArr2;
                                                    i4 = i3;
                                                    ArraysKt.fill(bArr3, (byte) 0, 0, i4);
                                                }
                                                if (writeBlock(audioTrack, bArr3, i4)) {
                                                    if (this.running.get()) {
                                                        break;
                                                        break;
                                                    }
                                                    log("Output write failed, reopening stereo");
                                                    i = 1;
                                                    this.forceStereo = true;
                                                    obj = null;
                                                    z9 = false;
                                                    releaseOutput$default(this, false, 1, null);
                                                    Thread.sleep(60L);
                                                } else {
                                                    if (jElapsedRealtime - this.lastStats >= 5000) {
                                                        this.lastStats = jElapsedRealtime;
                                                        jMax = -1;
                                                        if (driveSnapshot2 != null) {
                                                            jMax2 = Math.max(0L, jElapsedRealtime - driveSnapshot2.fpFetchArrival());
                                                        } else {
                                                            jMax2 = -1;
                                                        }
                                                        if (driveSnapshot2 != null) {
                                                            jMax = Math.max(0L, jElapsedRealtime - driveSnapshot2.fpFetchPedalClk());
                                                        }
                                                        log("Engine sound layout=" + this.activeChannelLabel + " profile=" + this.desiredProfile + " mode=" + this.desiredMode + " gear=" + this.synth.getVirtualGear() + " rpm=" + MathKt.roundToInt(this.synth.getCurrentRpm()) + " pedalAgeMs=" + jMax + " speedAgeMs=" + jMax2 + " underruns=" + audioTrack.getUnderrunCount());
                                                    }
                                                    driveSnapshot = driveSnapshot3;
                                                    dDoubleValue = d9;
                                                    dDoubleValue2 = d5;
                                                    z3 = z6;
                                                    scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                                    d = d7;
                                                }
                                                driveSnapshot = driveSnapshot3;
                                                dDoubleValue = d9;
                                                dDoubleValue2 = d5;
                                                z3 = z6;
                                                scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                                d = d7;
                                            }
                                            scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdownNow();
                                        }
                                    }
                                    z9 = false;
                                }
                                scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                d = d;
                                scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                z9 = false;
                            } else {
                                audioTrack = this.track;
                                if (audioTrack == null) {
                                    scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                    d = d;
                                    scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                } else if (!this.refresh.getAndSet(z9)) {
                                    scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                    i7 = this.activeMask;
                                    if (this.upmixer != null) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    z9 = false;
                                    releaseOutput$default(this, false, 1, null);
                                    if (!open(i7, z8)) {
                                        this.forceStereo = true;
                                        open(12, false);
                                    }
                                    this.routeKey = "";
                                    this.lastRouteCheck = jElapsedRealtime;
                                    d = d;
                                    scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                } else {
                                    try {
                                        if (this.configurationChanged.getAndSet(false)) {
                                            scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                            i7 = this.activeMask;
                                            if (this.upmixer != null) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            z9 = false;
                                            try {
                                                releaseOutput$default(this, false, 1, null);
                                                try {
                                                    if (!open(i7, z8)) {
                                                        this.forceStereo = true;
                                                        try {
                                                            open(12, false);
                                                        } catch (InterruptedException unused) {
                                                            i = 1;
                                                            obj = null;
                                                            scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdownNow();
                                                            releaseOutput$default(this, z9, i, obj);
                                                            this.running.set(z9);
                                                        }
                                                    }
                                                    this.routeKey = "";
                                                    this.lastRouteCheck = jElapsedRealtime;
                                                    d = d;
                                                    scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                                } catch (InterruptedException unused2) {
                                                    i = 1;
                                                    obj = null;
                                                    scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdownNow();
                                                    releaseOutput$default(this, z9, i, obj);
                                                    this.running.set(z9);
                                                }
                                            } catch (InterruptedException unused3) {
                                                obj = null;
                                                i = 1;
                                            }
                                        } else {
                                            if (jElapsedRealtime - this.lastRouteCheck >= ROUTE_CHECK_INTERVAL_MS) {
                                                this.lastRouteCheck = jElapsedRealtime;
                                                if (fpAuditCourse(audioTrack)) {
                                                    scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                                    d = d;
                                                    scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                                }
                                            }
                                            driveSnapshot2 = this.latest;
                                            if (driveSnapshot2 == null && driveSnapshot2.fresh(jElapsedRealtime)) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (z4) {
                                                Intrinsics.checkNotNull(driveSnapshot2);
                                                if (driveSnapshot2.fpOpPedalFresh(jElapsedRealtime)) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                            } else {
                                                z5 = false;
                                            }
                                            if (driveSnapshot2 != driveSnapshot && z2 == z5 && z4 == z) {
                                                driveSnapshot3 = driveSnapshot;
                                            } else {
                                                if (z4) {
                                                    Intrinsics.checkNotNull(driveSnapshot2);
                                                    double speed4 = driveSnapshot2.getSpeed();
                                                    throttle2 = driveSnapshot2.getThrottle();
                                                    if (!z5) {
                                                        throttle2 = null;
                                                    }
                                                    dFpFetchBrake = driveSnapshot2.fpFetchBrake();
                                                    if (!z5) {
                                                        dFpFetchBrake = null;
                                                    }
                                                    pairFpLocateSoundPedalLoads = EngineSoundPlayerKt.fpLocateSoundPedalLoads(speed4, throttle2, dFpFetchBrake, driveSnapshot2.getG());
                                                } else {
                                                    pairFpLocateSoundPedalLoads = null;
                                                }
                                                if (pairFpLocateSoundPedalLoads != null) {
                                                    dDoubleValue = ((Number) pairFpLocateSoundPedalLoads.getFirst()).doubleValue();
                                                } else {
                                                    dDoubleValue = 0.0d;
                                                }
                                                if (pairFpLocateSoundPedalLoads != null) {
                                                    dDoubleValue2 = ((Number) pairFpLocateSoundPedalLoads.getSecond()).doubleValue();
                                                } else {
                                                    dDoubleValue2 = 0.0d;
                                                }
                                                if (z5 || driveSnapshot2 == null || (throttle = driveSnapshot2.getThrottle()) == null || Math.abs(throttle.doubleValue()) > Double.MAX_VALUE) {
                                                    z3 = false;
                                                } else {
                                                    z3 = true;
                                                }
                                                z2 = z5;
                                                driveSnapshot3 = driveSnapshot2;
                                                z = z4;
                                            }
                                            z6 = z3;
                                            double d10 = dDoubleValue2;
                                            try {
                                                try {
                                                    double d11 = this.duck - d;
                                                    if (this.duck < d) {
                                                        d2 = 0.35d;
                                                    } else {
                                                        d2 = 0.1d;
                                                    }
                                                    d3 = d + (d2 * d11);
                                                    if (this.duck == 0.0d || d3 >= 5.0E-4d) {
                                                        d4 = d3;
                                                    } else {
                                                        d4 = 0.0d;
                                                    }
                                                    this.synth.setProfile(this.desiredProfile);
                                                    this.synth.setMode(this.desiredMode);
                                                    pcmUpmixerSession = this.upmixer;
                                                    if (pcmUpmixerSession != null) {
                                                        i2 = 12;
                                                    } else {
                                                        i2 = this.activeMask;
                                                    }
                                                    double d12 = d4;
                                                    double d13 = ((double) this.desiredVolume) * 0.0085d * d12;
                                                    EngineSynthCore engineSynthCore2 = this.synth;
                                                    if (driveSnapshot2 != null) {
                                                        speed = driveSnapshot2.getSpeed();
                                                    } else {
                                                        speed = 0.0d;
                                                    }
                                                    if (driveSnapshot2 != null || (gear = driveSnapshot2.getGear()) == null) {
                                                        gear = GearState.UNKNOWN;
                                                    }
                                                    GearState gearState2 = gear;
                                                    if (z4 || d12 <= 0.0d) {
                                                        z7 = false;
                                                    } else {
                                                        z7 = true;
                                                    }
                                                    double d14 = dDoubleValue;
                                                    iRender = engineSynthCore2.render(bArr, 480, i2, speed, d14, d10, gearState2, d13, z7, z6);
                                                    if (pcmUpmixerSession == null) {
                                                        bArr2 = bArr;
                                                    } else {
                                                        try {
                                                            Result.Companion companion6 = Result.Companion;
                                                            EngineSoundPlayer engineSoundPlayer5 = this;
                                                            obj2 = Result.constructor-impl(Integer.valueOf(pcmUpmixerSession.process(bArr, 0, iRender)));
                                                        } catch (Throwable th2) {
                                                            Result.Companion companion7 = Result.Companion;
                                                            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                                                        }
                                                        if (Result.isFailure-impl(obj2)) {
                                                            obj2 = -1;
                                                        }
                                                        iRender = ((Number) obj2).intValue();
                                                        byte[] output2 = pcmUpmixerSession.getOutput();
                                                        if (iRender == this.activeChannels * 960 || iRender > output2.length) {
                                                            this.forceStereo = true;
                                                            releaseOutput$default(this, false, 1, null);
                                                        } else {
                                                            bArr2 = output2;
                                                        }
                                                        driveSnapshot = driveSnapshot3;
                                                        dDoubleValue = d14;
                                                        dDoubleValue2 = d10;
                                                        z3 = z6;
                                                        scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                                        d = d12;
                                                    }
                                                    i3 = iRender;
                                                    if (!this.synth.isSilent()) {
                                                        i5 = 0;
                                                        while (i5 < this.dspChain.size()) {
                                                            int i9 = i5 + 1;
                                                            GenericPcmProcessor genericPcmProcessor2 = this.dspChain.get(i5);
                                                            try {
                                                                Result.Companion companion8 = Result.Companion;
                                                                EngineSoundPlayer engineSoundPlayer6 = this;
                                                                genericPcmProcessor2.processInPlace(bArr2, 0, i3, 48000, this.activeChannels);
                                                                bArr4 = bArr2;
                                                                i6 = i3;
                                                                try {
                                                                    Result.constructor-impl(Unit.INSTANCE);
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    Result.Companion companion9 = Result.Companion;
                                                                    Result.constructor-impl(ResultKt.createFailure(th));
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                bArr4 = bArr2;
                                                                i6 = i3;
                                                            }
                                                            bArr2 = bArr4;
                                                            i5 = i9;
                                                            i3 = i6;
                                                        }
                                                        bArr3 = bArr2;
                                                        i4 = i3;
                                                    } else {
                                                        bArr3 = bArr2;
                                                        i4 = i3;
                                                        try {
                                                            ArraysKt.fill(bArr3, (byte) 0, 0, i4);
                                                        } catch (InterruptedException unused4) {
                                                            z9 = false;
                                                            i = 1;
                                                            obj = null;
                                                        }
                                                    }
                                                    if (writeBlock(audioTrack, bArr3, i4)) {
                                                        if (jElapsedRealtime - this.lastStats >= 5000) {
                                                            this.lastStats = jElapsedRealtime;
                                                            jMax = -1;
                                                            if (driveSnapshot2 != null) {
                                                                jMax2 = Math.max(0L, jElapsedRealtime - driveSnapshot2.fpFetchArrival());
                                                            } else {
                                                                jMax2 = -1;
                                                            }
                                                            if (driveSnapshot2 != null && z6) {
                                                                jMax = Math.max(0L, jElapsedRealtime - driveSnapshot2.fpFetchPedalClk());
                                                            }
                                                            log("Engine sound layout=" + this.activeChannelLabel + " profile=" + this.desiredProfile + " mode=" + this.desiredMode + " gear=" + this.synth.getVirtualGear() + " rpm=" + MathKt.roundToInt(this.synth.getCurrentRpm()) + " pedalAgeMs=" + jMax + " speedAgeMs=" + jMax2 + " underruns=" + audioTrack.getUnderrunCount());
                                                        }
                                                        driveSnapshot = driveSnapshot3;
                                                        dDoubleValue = d14;
                                                        dDoubleValue2 = d10;
                                                        z3 = z6;
                                                        scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                                        d = d12;
                                                    } else {
                                                        if (this.running.get()) {
                                                            break;
                                                        }
                                                        log("Output write failed, reopening stereo");
                                                        i = 1;
                                                        try {
                                                            this.forceStereo = true;
                                                            obj = null;
                                                            z9 = false;
                                                            try {
                                                                releaseOutput$default(this, false, 1, null);
                                                                Thread.sleep(60L);
                                                            } catch (InterruptedException unused5) {
                                                            }
                                                        } catch (InterruptedException unused6) {
                                                            obj = null;
                                                            z9 = false;
                                                        }
                                                    }
                                                    driveSnapshot = driveSnapshot3;
                                                    dDoubleValue = d14;
                                                    dDoubleValue2 = d10;
                                                    z3 = z6;
                                                    scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                                    d = d12;
                                                } catch (Exception e) {
                                                    e = e;
                                                    log("Sound output stopped: " + e.getClass().getSimpleName());
                                                }
                                            } catch (InterruptedException unused7) {
                                                i = 1;
                                                obj = null;
                                                z9 = false;
                                                scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdownNow();
                                                releaseOutput$default(this, z9, i, obj);
                                                this.running.set(z9);
                                            }
                                        }
                                    } catch (InterruptedException unused8) {
                                        scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                                    }
                                    scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdownNow();
                                }
                                z9 = false;
                            }
                            releaseOutput$default(this, z9, i, obj);
                            this.running.set(z9);
                        }
                    } catch (Throwable th5) {
                        Result.Companion companion10 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th5));
                    }
                    bArr = new byte[30720];
                    d = this.duck;
                    z = false;
                    z2 = false;
                    z3 = false;
                    driveSnapshot = null;
                    dDoubleValue = 0.0d;
                    dDoubleValue2 = 0.0d;
                } catch (InterruptedException unused9) {
                    scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                }
            } catch (Exception e2) {
                e = e2;
                scheduledExecutorServiceNewSingleThreadScheduledExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
            } catch (Throwable th6) {
                th = th6;
                ScheduledExecutorService scheduledExecutorService = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                scheduledExecutorService.shutdownNow();
                releaseOutput$default(this, false, 1, null);
                this.running.set(false);
                throw th;
            }
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdownNow();
            i = 1;
            obj = null;
            z9 = false;
            releaseOutput$default(this, z9, i, obj);
            this.running.set(z9);
        } catch (Throwable th7) {
            th = th7;
        }
    }

    private static final void audioLoop$poll(EngineSoundPlayer engineSoundPlayer) {
        Pair<Double, Boolean> pairFpSampleSoundCoexistence = engineSoundPlayer.fpSampleSoundCoexistence(SystemClock.elapsedRealtime());
        double dDoubleValue = ((Number) pairFpSampleSoundCoexistence.component1()).doubleValue();
        boolean zBooleanValue = ((Boolean) pairFpSampleSoundCoexistence.component2()).booleanValue();
        engineSoundPlayer.duck = dDoubleValue;
        if (zBooleanValue) {
            engineSoundPlayer.refresh.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void audioLoop$lambda$6(EngineSoundPlayer engineSoundPlayer) {
        if (engineSoundPlayer.running.get()) {
            try {
                Result.Companion companion = Result.Companion;
                audioLoop$poll(engineSoundPlayer);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    private final boolean writeBlock(AudioTrack t, byte[] pcm, int length) {
        int i = 0;
        while (this.running.get() && i < length) {
            int iWrite = t.write(pcm, i, length - i, 0);
            if (iWrite <= 0 || iWrite % (this.activeChannels * 2) != 0) {
                return false;
            }
            i += iWrite;
        }
        return i == length;
    }

    private final boolean fpEnterInitialCourse() {
        if (!this.forceStereo) {
            Pair<Integer, Boolean> pairFpDiscoverPreferredOutGrid = fpDiscoverPreferredOutGrid();
            if (pairFpDiscoverPreferredOutGrid != null && open(((Number) pairFpDiscoverPreferredOutGrid.component1()).intValue(), ((Boolean) pairFpDiscoverPreferredOutGrid.component2()).booleanValue())) {
                fpCaptureActiveCourseTok();
                return true;
            }
            if (INSTANCE.fpVerifySpatialUpmixInstalled() && open(SoundLayouts.SURROUND_714, false)) {
                fpCaptureActiveCourseTok();
                return true;
            }
        }
        if (!open(12, false)) {
            return false;
        }
        fpCaptureActiveCourseTok();
        return true;
    }

    private final Pair<Integer, Boolean> fpDiscoverPreferredOutGrid() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object next;
        try {
            Result.Companion companion = Result.Companion;
            EngineSoundPlayer engineSoundPlayer = this;
            Object systemService = this.appContext.getSystemService("audio");
            obj = Result.constructor-impl(systemService instanceof AudioManager ? (AudioManager) systemService : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        AudioManager audioManager = (AudioManager) obj;
        if (audioManager == null) {
            return null;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            EngineSoundPlayer engineSoundPlayer2 = this;
            obj2 = Result.constructor-impl(audioManager.getDevices(2));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        AudioDeviceInfo[] audioDeviceInfoArr = (AudioDeviceInfo[]) obj2;
        if (audioDeviceInfoArr == null) {
            return null;
        }
        for (AudioDeviceInfo audioDeviceInfo : ArraysKt.sortedWith(audioDeviceInfoArr, new Comparator() { // from class: com.zcplay.ext.performance.EngineSoundPlayer$discoverPreferredOutputLayout$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(this.this$0.fpNodePriority(((AudioDeviceInfo) t).getType())), Integer.valueOf(this.this$0.fpNodePriority(((AudioDeviceInfo) t2).getType())));
            }
        })) {
            if (fpNodePriority(audioDeviceInfo.getType()) < 90) {
                try {
                    Result.Companion companion5 = Result.Companion;
                    EngineSoundPlayer engineSoundPlayer3 = this;
                    obj3 = Result.constructor-impl(audioDeviceInfo.getChannelMasks());
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.Companion;
                    obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
                }
                boolean z = false;
                int[] iArr = new int[0];
                if (Result.isFailure-impl(obj3)) {
                    obj3 = iArr;
                }
                Intrinsics.checkNotNullExpressionValue(obj3, "getOrDefault(...)");
                int[] iArr2 = (int[]) obj3;
                try {
                    Result.Companion companion7 = Result.Companion;
                    EngineSoundPlayer engineSoundPlayer4 = this;
                    obj4 = Result.constructor-impl(audioDeviceInfo.getChannelCounts());
                } catch (Throwable th4) {
                    Result.Companion companion8 = Result.Companion;
                    obj4 = Result.constructor-impl(ResultKt.createFailure(th4));
                }
                int[] iArr3 = new int[0];
                if (Result.isFailure-impl(obj4)) {
                    obj4 = iArr3;
                }
                Intrinsics.checkNotNullExpressionValue(obj4, "getOrDefault(...)");
                Iterator<T> it = SoundLayouts.INSTANCE.candidates(iArr2, (int[]) obj4).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((Number) next).intValue() == 12);
                Integer num = (Integer) next;
                if (num != null) {
                    if (iArr2.length == 0 && INSTANCE.fpVerifySpatialUpmixInstalled()) {
                        z = true;
                    }
                    return TuplesKt.to(num, Boolean.valueOf(z));
                }
            }
        }
        return null;
    }

    private final void fpCaptureActiveCourseTok() {
        Object obj;
        Object obj2;
        Object obj3;
        try {
            Result.Companion companion = Result.Companion;
            EngineSoundPlayer engineSoundPlayer = this;
            AudioTrack audioTrack = this.track;
            obj = Result.constructor-impl(audioTrack != null ? audioTrack.getRoutedDevice() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) (Result.isFailure-impl(obj) ? null : obj);
        if (audioDeviceInfo == null) {
            return;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            EngineSoundPlayer engineSoundPlayer2 = this;
            obj2 = Result.constructor-impl(audioDeviceInfo.getChannelMasks());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        int[] iArr = new int[0];
        if (Result.isFailure-impl(obj2)) {
            obj2 = iArr;
        }
        Intrinsics.checkNotNullExpressionValue(obj2, "getOrDefault(...)");
        int[] iArr2 = (int[]) obj2;
        try {
            Result.Companion companion5 = Result.Companion;
            EngineSoundPlayer engineSoundPlayer3 = this;
            obj3 = Result.constructor-impl(audioDeviceInfo.getChannelCounts());
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        int[] iArr3 = new int[0];
        if (Result.isFailure-impl(obj3)) {
            obj3 = iArr3;
        }
        Intrinsics.checkNotNullExpressionValue(obj3, "getOrDefault(...)");
        this.routeKey = audioDeviceInfo.getId() + ":" + Arrays.hashCode(iArr2) + ":" + Arrays.hashCode((int[]) obj3);
    }

    private final boolean fpAuditCourse(AudioTrack audioTrack) {
        Object obj;
        Object obj2;
        Object obj3;
        int iIntValue;
        try {
            Result.Companion companion = Result.Companion;
            EngineSoundPlayer engineSoundPlayer = this;
            obj = Result.constructor-impl(audioTrack.getRoutedDevice());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
        if (audioDeviceInfo == null) {
            return false;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            EngineSoundPlayer engineSoundPlayer2 = this;
            obj2 = Result.constructor-impl(audioDeviceInfo.getChannelMasks());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        int[] iArr = new int[0];
        if (Result.isFailure-impl(obj2)) {
            obj2 = iArr;
        }
        Intrinsics.checkNotNullExpressionValue(obj2, "getOrDefault(...)");
        int[] iArr2 = (int[]) obj2;
        try {
            Result.Companion companion5 = Result.Companion;
            EngineSoundPlayer engineSoundPlayer3 = this;
            obj3 = Result.constructor-impl(audioDeviceInfo.getChannelCounts());
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        int[] iArr3 = new int[0];
        if (Result.isFailure-impl(obj3)) {
            obj3 = iArr3;
        }
        Intrinsics.checkNotNullExpressionValue(obj3, "getOrDefault(...)");
        int[] iArr4 = (int[]) obj3;
        String str = audioDeviceInfo.getId() + ":" + Arrays.hashCode(iArr2) + ":" + Arrays.hashCode(iArr4);
        if (Intrinsics.areEqual(str, this.routeKey)) {
            return false;
        }
        if (this.routeKey.length() > 0) {
            this.forceStereo = false;
        }
        this.routeKey = str;
        Iterator<Integer> it = SoundLayouts.INSTANCE.candidates(iArr2, iArr4).iterator();
        while (it.hasNext() && (iIntValue = it.next().intValue()) != this.activeMask) {
            if (!this.forceStereo || iIntValue == 12) {
                if (open(iIntValue, iArr2.length == 0 && INSTANCE.fpVerifySpatialUpmixInstalled())) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean open(int mask, boolean compatibility) {
        Object obj;
        int iIntValue;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int iBitCount = Integer.bitCount(mask);
        int i = iBitCount * 2;
        String strName = SoundLayouts.INSTANCE.name(mask);
        try {
            Result.Companion companion = Result.Companion;
            EngineSoundPlayer engineSoundPlayer = this;
            obj = Result.constructor-impl(Integer.valueOf(AudioTrack.getMinBufferSize(48000, mask, 2)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        PcmUpmixerSession pcmUpmixerSession = null;
        pcmUpmixerSession = null;
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num == null || (iIntValue = num.intValue()) <= 0) {
            return false;
        }
        int iFpOpRingFrames = EngineAudioBufferPlan.INSTANCE.fpOpRingFrames(iIntValue, iBitCount);
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
        try {
            Result.Companion companion3 = Result.Companion;
            EngineSoundPlayer engineSoundPlayer2 = this;
            obj2 = Result.constructor-impl(new AudioFormat.Builder().setSampleRate(48000).setChannelMask(mask).setEncoding(2).build());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        AudioFormat audioFormat = (AudioFormat) obj2;
        if (audioFormat == null) {
            return false;
        }
        try {
            Result.Companion companion5 = Result.Companion;
            EngineSoundPlayer engineSoundPlayer3 = this;
            obj3 = Result.constructor-impl(new AudioTrack.Builder().setAudioAttributes(audioAttributesBuild).setAudioFormat(audioFormat).setBufferSizeInBytes(iFpOpRingFrames * i).setTransferMode(1).build());
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        if (Result.isFailure-impl(obj3)) {
            obj3 = null;
        }
        AudioTrack audioTrack = (AudioTrack) obj3;
        if (audioTrack == null) {
            return false;
        }
        if (audioTrack.getState() != 1 || audioTrack.getChannelCount() != iBitCount) {
            try {
                Result.Companion companion7 = Result.Companion;
                EngineSoundPlayer engineSoundPlayer4 = this;
                audioTrack.release();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th4));
            }
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int iFpLaunchThresholdFrames = EngineAudioBufferPlan.INSTANCE.fpLaunchThresholdFrames(audioTrack.getBufferSizeInFrames());
            try {
                Result.Companion companion9 = Result.Companion;
                EngineSoundPlayer engineSoundPlayer5 = this;
                Result.constructor-impl(Integer.valueOf(audioTrack.setStartThresholdInFrames(iFpLaunchThresholdFrames)));
            } catch (Throwable th5) {
                Result.Companion companion10 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th5));
            }
        }
        if (this.running.get()) {
            try {
                Result.Companion companion11 = Result.Companion;
                EngineSoundPlayer engineSoundPlayer6 = this;
                audioTrack.play();
                obj4 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th6) {
                Result.Companion companion12 = Result.Companion;
                obj4 = Result.constructor-impl(ResultKt.createFailure(th6));
            }
            if (!Result.isFailure-impl(obj4)) {
                releaseOutput(false);
                this.track = audioTrack;
                this.activeChannels = iBitCount;
                this.activeMask = mask;
                if (compatibility && iBitCount > 2) {
                    try {
                        Result.Companion companion13 = Result.Companion;
                        EngineSoundPlayer engineSoundPlayer7 = this;
                        obj6 = Result.constructor-impl(PluginRegistry.INSTANCE.createPcmUpmixer(48000, new SurroundLayoutSpec(iBitCount, mask, strName), new SurroundLevelsSpec(100, 100, 100, 0, 75, 0), mask));
                    } catch (Throwable th7) {
                        Result.Companion companion14 = Result.Companion;
                        obj6 = Result.constructor-impl(ResultKt.createFailure(th7));
                    }
                    pcmUpmixerSession = (PcmUpmixerSession) (Result.isFailure-impl(obj6) ? null : obj6);
                }
                this.upmixer = pcmUpmixerSession;
                try {
                    Result.Companion companion15 = Result.Companion;
                    EngineSoundPlayer engineSoundPlayer8 = this;
                    obj5 = Result.constructor-impl(PluginRegistry.INSTANCE.createGenericPcmProcessors(this.appContext, 48000, iBitCount));
                } catch (Throwable th8) {
                    Result.Companion companion16 = Result.Companion;
                    obj5 = Result.constructor-impl(ResultKt.createFailure(th8));
                }
                List listEmptyList = CollectionsKt.emptyList();
                if (Result.isFailure-impl(obj5)) {
                    obj5 = listEmptyList;
                }
                this.dspChain = (List) obj5;
                if (this.upmixer != null) {
                    strName = strName + " · 上混";
                }
                fpAssignChCaption(strName);
                log("Engine sound opened " + this.activeChannelLabel + " mask=" + mask + " frames=" + audioTrack.getBufferSizeInFrames() + " dsp=" + this.dspChain.size());
                return true;
            }
        }
        try {
            Result.Companion companion17 = Result.Companion;
            EngineSoundPlayer engineSoundPlayer9 = this;
            audioTrack.release();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th9) {
            Result.Companion companion18 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th9));
        }
        return false;
    }

    static /* synthetic */ void releaseOutput$default(EngineSoundPlayer engineSoundPlayer, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        engineSoundPlayer.releaseOutput(z);
    }

    private final void releaseOutput(boolean notify) {
        Unit unit;
        Object obj;
        AudioTrack audioTrack = this.track;
        this.track = null;
        if (audioTrack != null) {
            try {
                Result.Companion companion = Result.Companion;
                EngineSoundPlayer engineSoundPlayer = this;
                audioTrack.pause();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.Companion;
                EngineSoundPlayer engineSoundPlayer2 = this;
                audioTrack.flush();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            try {
                Result.Companion companion5 = Result.Companion;
                EngineSoundPlayer engineSoundPlayer3 = this;
                audioTrack.release();
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            Result.box-impl(obj);
        }
        try {
            Result.Companion companion7 = Result.Companion;
            EngineSoundPlayer engineSoundPlayer4 = this;
            PcmUpmixerSession pcmUpmixerSession = this.upmixer;
            if (pcmUpmixerSession != null) {
                pcmUpmixerSession.reset();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th4));
        }
        this.upmixer = null;
        for (GenericPcmProcessor genericPcmProcessor : this.dspChain) {
            try {
                Result.Companion companion9 = Result.Companion;
                EngineSoundPlayer engineSoundPlayer5 = this;
                genericPcmProcessor.close();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th5) {
                Result.Companion companion10 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th5));
            }
        }
        this.dspChain = CollectionsKt.emptyList();
        if (notify) {
            fpAssignChCaption("待机");
        }
    }

    private final void fpAssignChCaption(String str) {
        Unit unit;
        if (Intrinsics.areEqual(this.activeChannelLabel, str)) {
            return;
        }
        this.activeChannelLabel = str;
        try {
            Result.Companion companion = Result.Companion;
            EngineSoundPlayer engineSoundPlayer = this;
            Function1<String, Unit> function1 = this.onChannelLabelChanged;
            if (function1 != null) {
                function1.invoke(str);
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

    private final void fpLocateRelayFields() {
        if (this.bridgeResolved) {
            return;
        }
        this.bridgeResolved = true;
        try {
            Result.Companion companion = Result.Companion;
            EngineSoundPlayer engineSoundPlayer = this;
            Class<?> cls = Class.forName("com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge");
            this.fPriorityVoice = cls.getField("carPlayPriorityVoiceActive");
            this.fNavActive = cls.getField("carPlayNavigationActive");
            this.fLastNavEnded = cls.getField("lastCarPlayNavEndedAtMs");
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:145:0x01d9  */
    private final Pair<Double, Boolean> fpSampleSoundCoexistence(long j) {
        Object obj;
        Object obj2;
        boolean z;
        Object obj3;
        Object obj4;
        Object obj5;
        double d;
        fpLocateRelayFields();
        try {
            Result.Companion companion = Result.Companion;
            EngineSoundPlayer engineSoundPlayer = this;
            Object systemService = this.appContext.getSystemService("audio");
            obj = Result.constructor-impl(systemService instanceof AudioManager ? (AudioManager) systemService : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        AudioManager audioManager = (AudioManager) obj;
        boolean z2 = true;
        try {
            Result.Companion companion3 = Result.Companion;
            EngineSoundPlayer engineSoundPlayer2 = this;
            int mode = audioManager != null ? audioManager.getMode() : 0;
            obj2 = Result.constructor-impl(Boolean.valueOf(mode == 2 || mode == 3 || mode == 1));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = false;
        }
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (Build.VERSION.SDK_INT < 26 || audioManager == null) {
            z = false;
        } else {
            try {
                Result.Companion companion5 = Result.Companion;
                EngineSoundPlayer engineSoundPlayer3 = this;
                Iterator<AudioPlaybackConfiguration> it = audioManager.getActivePlaybackConfigurations().iterator();
                z = false;
                while (it.hasNext()) {
                    try {
                        AudioAttributes audioAttributes = it.next().getAudioAttributes();
                        Integer numValueOf = audioAttributes != null ? Integer.valueOf(audioAttributes.getUsage()) : null;
                        if (numValueOf != null && numValueOf.intValue() == 12) {
                            z = true;
                        } else {
                            if (numValueOf == null || numValueOf.intValue() != 2) {
                                if (numValueOf == null || numValueOf.intValue() != 3) {
                                    if (numValueOf != null && numValueOf.intValue() == 16) {
                                    }
                                }
                            }
                            zBooleanValue = true;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion6 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
        }
        try {
            Result.Companion companion7 = Result.Companion;
            EngineSoundPlayer engineSoundPlayer4 = this;
            Field field = this.fPriorityVoice;
            obj3 = Result.constructor-impl(Boolean.valueOf(field != null && field.getBoolean(null)));
        } catch (Throwable th5) {
            Result.Companion companion8 = Result.Companion;
            obj3 = Result.constructor-impl(ResultKt.createFailure(th5));
        }
        if (Result.isFailure-impl(obj3)) {
            obj3 = false;
        }
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        try {
            Result.Companion companion9 = Result.Companion;
            EngineSoundPlayer engineSoundPlayer5 = this;
            Field field2 = this.fNavActive;
            obj4 = Result.constructor-impl(Boolean.valueOf(field2 != null && field2.getBoolean(null)));
        } catch (Throwable th6) {
            Result.Companion companion10 = Result.Companion;
            obj4 = Result.constructor-impl(ResultKt.createFailure(th6));
        }
        if (Result.isFailure-impl(obj4)) {
            obj4 = false;
        }
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        try {
            Result.Companion companion11 = Result.Companion;
            EngineSoundPlayer engineSoundPlayer6 = this;
            Field field3 = this.fLastNavEnded;
            obj5 = Result.constructor-impl(Long.valueOf(field3 != null ? field3.getLong(null) : 0L));
        } catch (Throwable th7) {
            Result.Companion companion12 = Result.Companion;
            obj5 = Result.constructor-impl(ResultKt.createFailure(th7));
        }
        if (Result.isFailure-impl(obj5)) {
            obj5 = 0L;
        }
        long jLongValue = ((Number) obj5).longValue();
        boolean z3 = zBooleanValue || zBooleanValue2;
        boolean z4 = !z3 && (z || zBooleanValue3);
        if (z4) {
            this.navWasActive = true;
            this.pendingNavRefreshAtMs = 0L;
        } else {
            boolean z5 = jLongValue > this.lastSeenNavEndMs && jLongValue > 0;
            if (this.navWasActive || z5) {
                this.navWasActive = false;
                if (z5) {
                    this.lastSeenNavEndMs = jLongValue;
                }
                this.pendingNavRefreshAtMs = MIX_NAV_REFRESH_SETTLE_MS + j;
            }
            long j2 = this.pendingNavRefreshAtMs;
            if (j2 > 0 && j >= j2 && !z3) {
                this.pendingNavRefreshAtMs = 0L;
            }
            if (z3) {
                d = 0.0d;
            } else if (z4) {
                d = 0.25d;
            } else {
                d = 1.0d;
            }
            return TuplesKt.to(Double.valueOf(d), Boolean.valueOf(z2));
        }
        z2 = false;
        if (z3) {
            d = 0.0d;
        } else if (z4) {
            d = 0.25d;
        } else {
            d = 1.0d;
        }
        return TuplesKt.to(Double.valueOf(d), Boolean.valueOf(z2));
    }

    private final void log(String msg) {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            EngineSoundPlayer engineSoundPlayer = this;
            PluginRuntimeHost pluginRuntimeHost = this.host;
            if (pluginRuntimeHost != null) {
                pluginRuntimeHost.log(TAG, msg);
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
