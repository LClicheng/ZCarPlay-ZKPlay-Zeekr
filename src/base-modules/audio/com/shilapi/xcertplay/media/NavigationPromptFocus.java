package com.shilapi.xcertplay.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.shilapi.xcertplay.DiagnosticLog;
import com.shilapi.xcertplay.compat.AudioFocusRequestCompat;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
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

/* JADX INFO: compiled from: NavigationPromptFocus.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0000\u0018\u0000 F2\u00020\u0001:\u0002EFBm\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u00101\u001a\u00020\rJ\b\u00102\u001a\u00020\u0005H\u0002J\u0006\u00103\u001a\u00020\rJ\u0006\u00104\u001a\u00020\rJ\u000e\u00105\u001a\u00020\r2\u0006\u00106\u001a\u00020\u0001J\u000e\u00107\u001a\u00020\r2\u0006\u00106\u001a\u00020\u0001J \u00108\u001a\u00020\r2\u0006\u00106\u001a\u00020\u00012\u0006\u00109\u001a\u00020\u000f2\b\b\u0002\u0010:\u001a\u00020\u0005J\u000e\u0010;\u001a\u00020\r2\u0006\u00106\u001a\u00020\u0001J\u0006\u0010<\u001a\u00020\rJ\u0010\u0010=\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010>\u001a\u00020\r2\u0006\u0010?\u001a\u00020\f2\u0006\u0010@\u001a\u00020\u000fH\u0002J\b\u0010A\u001a\u00020\rH\u0002J\u0010\u0010B\u001a\u00020\r2\u0006\u0010@\u001a\u00020\u000fH\u0002J\b\u0010C\u001a\u00020\rH\u0002J\u0010\u0010D\u001a\u00020\r2\u0006\u0010?\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020&0%j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020&`'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/shilapi/xcertplay/media/NavigationPromptFocus;", "", "context", "Landroid/content/Context;", "promptFocusEnabled", "", "audioFocusEnabled", "attributes", "Lkotlin/Function0;", "Landroid/media/AudioAttributes;", "report", "Lkotlin/Function1;", "", "", "releaseDelayMillis", "", "timeoutMillis", "owner", "Lcom/shilapi/xcertplay/media/NavigationFocusOwner;", "<init>", "(Landroid/content/Context;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;JJLkotlin/jvm/functions/Function0;)V", "manager", "Landroid/media/AudioManager;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "listener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "request", "Lcom/shilapi/xcertplay/compat/AudioFocusRequestCompat;", "requestHeld", "blockedByExternalLoss", "delegated", "playback", "Ljava/util/LinkedHashMap;", "Lcom/shilapi/xcertplay/media/NavigationPromptFocus$Playback;", "Lkotlin/collections/LinkedHashMap;", "generation", "lastDuck", "unducked", "pendingRelease", "Ljava/lang/Runnable;", "pendingReleaseReason", "pendingWatchdog", "skipReported", "closed", "onDuck", "ensureFocus", "onUnduck", "preemptForPriorityVoice", "onAudioData", "token", "onPlaybackStarted", "onPlaybackProgress", "bufferedMillis", "audible", "onPlaybackEnded", "close", "requestFocus", "scheduleRelease", "reason", "delayMillis", "cancelRelease", "scheduleWatchdog", "cancelWatchdog", "release", "Playback", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class NavigationPromptFocus {
    public static final long RELEASE_DELAY_MILLIS = 1000;
    public static final long SILENT_HOLD_TIMEOUT_MILLIS = 3000;
    public static final String TAG = "DiPlay-AudioFocus";
    public static final long TIMEOUT_MILLIS = 500;
    public static final long UNDUCK_SILENT_TAIL_MILLIS = 180;
    private final Function0<AudioAttributes> attributes;
    private final boolean audioFocusEnabled;
    private boolean blockedByExternalLoss;
    private boolean closed;
    private NavigationFocusOwner delegated;
    private long generation;

    /* JADX INFO: renamed from: handler$delegate, reason: from kotlin metadata */
    private final Lazy handler;
    private long lastDuck;
    private final AudioManager.OnAudioFocusChangeListener listener;
    private final AudioManager manager;
    private final Function0<NavigationFocusOwner> owner;
    private Runnable pendingRelease;
    private String pendingReleaseReason;
    private Runnable pendingWatchdog;
    private final LinkedHashMap<Object, Playback> playback;
    private final boolean promptFocusEnabled;
    private final long releaseDelayMillis;
    private final Function1<String, Unit> report;
    private AudioFocusRequestCompat request;
    private boolean requestHeld;
    private boolean skipReported;
    private final long timeoutMillis;
    private boolean unducked;

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationPromptFocus(Context context, boolean z, boolean z2, Function0<AudioAttributes> function0, Function1<? super String, Unit> function1, long j, long j2, Function0<? extends NavigationFocusOwner> function2) {
        Intrinsics.checkNotNullParameter(function0, "attributes");
        Intrinsics.checkNotNullParameter(function1, "report");
        this.promptFocusEnabled = z;
        this.audioFocusEnabled = z2;
        this.attributes = function0;
        this.report = function1;
        this.releaseDelayMillis = j;
        this.timeoutMillis = j2;
        this.owner = function2;
        Object systemService = context != null ? context.getSystemService("audio") : null;
        this.manager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        this.handler = LazyKt.lazy(new Function0() { // from class: com.shilapi.xcertplay.media.NavigationPromptFocus$$ExternalSyntheticLambda0
            public final Object invoke() {
                return NavigationPromptFocus.handler_delegate$lambda$1();
            }
        });
        this.listener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.shilapi.xcertplay.media.NavigationPromptFocus$$ExternalSyntheticLambda1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                NavigationPromptFocus.listener$lambda$4(this.f$0, i);
            }
        };
        this.playback = new LinkedHashMap<>();
    }

    public /* synthetic */ NavigationPromptFocus(Context context, boolean z, boolean z2, Function0 function0, Function1 function1, long j, long j2, Function0 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, z, z2, function0, (i & 16) != 0 ? new Function1() { // from class: com.shilapi.xcertplay.media.NavigationPromptFocus$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return NavigationPromptFocus._init_$lambda$0((String) obj);
            }
        } : function1, (i & 32) != 0 ? 1000L : j, (i & 64) != 0 ? 500L : j2, (i & 128) != 0 ? null : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    private final Handler getHandler() {
        return (Handler) this.handler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler handler_delegate$lambda$1() {
        return new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listener$lambda$4(NavigationPromptFocus navigationPromptFocus, int i) {
        try {
            Result.Companion companion = Result.Companion;
            navigationPromptFocus.report.invoke("Audio: navigation prompt focus change=" + i);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (i == -1) {
            synchronized (navigationPromptFocus) {
                if (navigationPromptFocus.requestHeld && navigationPromptFocus.delegated == null) {
                    navigationPromptFocus.blockedByExternalLoss = true;
                    navigationPromptFocus.release("focus-loss");
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: NavigationPromptFocus.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/media/NavigationPromptFocus$Playback;", "", "generation", "", "lastActivity", "lastAudibleActivity", "bufferedUntil", "started", "", "<init>", "(JJJJZ)V", "getGeneration", "()J", "setGeneration", "(J)V", "getLastActivity", "setLastActivity", "getLastAudibleActivity", "setLastAudibleActivity", "getBufferedUntil", "setBufferedUntil", "getStarted", "()Z", "setStarted", "(Z)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    static final /* data */ class Playback {
        private long bufferedUntil;
        private long generation;
        private long lastActivity;
        private long lastAudibleActivity;
        private boolean started;

        public static /* synthetic */ Playback copy$default(Playback playback, long j, long j2, long j3, long j4, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                j = playback.generation;
            }
            long j5 = j;
            if ((i & 2) != 0) {
                j2 = playback.lastActivity;
            }
            return playback.copy(j5, j2, (i & 4) != 0 ? playback.lastAudibleActivity : j3, (i & 8) != 0 ? playback.bufferedUntil : j4, (i & 16) != 0 ? playback.started : z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getLastActivity() {
            return this.lastActivity;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getLastAudibleActivity() {
            return this.lastAudibleActivity;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getBufferedUntil() {
            return this.bufferedUntil;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getStarted() {
            return this.started;
        }

        public final Playback copy(long generation, long lastActivity, long lastAudibleActivity, long bufferedUntil, boolean started) {
            return new Playback(generation, lastActivity, lastAudibleActivity, bufferedUntil, started);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Playback)) {
                return false;
            }
            Playback playback = (Playback) other;
            return this.generation == playback.generation && this.lastActivity == playback.lastActivity && this.lastAudibleActivity == playback.lastAudibleActivity && this.bufferedUntil == playback.bufferedUntil && this.started == playback.started;
        }

        public int hashCode() {
            return (((((((Long.hashCode(this.generation) * 31) + Long.hashCode(this.lastActivity)) * 31) + Long.hashCode(this.lastAudibleActivity)) * 31) + Long.hashCode(this.bufferedUntil)) * 31) + Boolean.hashCode(this.started);
        }

        public String toString() {
            return "Playback(generation=" + this.generation + ", lastActivity=" + this.lastActivity + ", lastAudibleActivity=" + this.lastAudibleActivity + ", bufferedUntil=" + this.bufferedUntil + ", started=" + this.started + ")";
        }

        public Playback(long j, long j2, long j3, long j4, boolean z) {
            this.generation = j;
            this.lastActivity = j2;
            this.lastAudibleActivity = j3;
            this.bufferedUntil = j4;
            this.started = z;
        }

        public final void fpAssignGeneration(long j) {
            this.generation = j;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final void fpAssignFinalActivity(long j) {
            this.lastActivity = j;
        }

        public final long getLastActivity() {
            return this.lastActivity;
        }

        public final void fpAssignFinalAudibleActivity(long j) {
            this.lastAudibleActivity = j;
        }

        public final long fpFetchFinalAudibleActivity() {
            return this.lastAudibleActivity;
        }

        public final void fpAssignBufferedUntil(long j) {
            this.bufferedUntil = j;
        }

        public final long fpFetchBufferedUntil() {
            return this.bufferedUntil;
        }

        public final boolean getStarted() {
            return this.started;
        }

        public final void setStarted(boolean z) {
            this.started = z;
        }
    }

    public final synchronized void onDuck() {
        try {
            if (!this.closed && this.promptFocusEnabled) {
                if (!this.audioFocusEnabled) {
                    if (!this.skipReported) {
                        this.skipReported = true;
                        try {
                            Result.Companion companion = Result.Companion;
                            NavigationPromptFocus navigationPromptFocus = this;
                            this.report.invoke("Audio: navigation prompt focus skipped audioFocus=off");
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                    }
                    return;
                }
                fpAbortDrop();
                fpAbortWatchdog();
                this.generation++;
                long jUptimeMillis = SystemClock.uptimeMillis();
                this.lastDuck = jUptimeMillis;
                this.unducked = false;
                this.blockedByExternalLoss = false;
                Collection<Playback> collectionValues = this.playback.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                for (Playback playback : collectionValues) {
                    playback.fpAssignGeneration(this.generation);
                    playback.fpAssignFinalActivity(jUptimeMillis);
                    playback.fpAssignFinalAudibleActivity(jUptimeMillis);
                }
                if (fpGuardSel()) {
                    fpQueueWatchdog(this.timeoutMillis);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private final boolean fpGuardSel() {
        Object obj;
        NavigationFocusOwner navigationFocusOwner = this.delegated;
        if (navigationFocusOwner != null && !navigationFocusOwner.isNavigationFocusActive()) {
            this.delegated = null;
        }
        if (this.requestHeld || this.delegated != null) {
            return true;
        }
        Function0<NavigationFocusOwner> function0 = this.owner;
        NavigationFocusOwner navigationFocusOwner2 = function0 != null ? (NavigationFocusOwner) function0.invoke() : null;
        if (navigationFocusOwner2 != null) {
            if (!navigationFocusOwner2.beginNavigationFocus((AudioAttributes) this.attributes.invoke())) {
                return false;
            }
            this.delegated = navigationFocusOwner2;
            try {
                Result.Companion companion = Result.Companion;
                NavigationPromptFocus navigationPromptFocus = this;
                this.report.invoke("Audio: navigation prompt focus delegated to session");
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Result.box-impl(obj);
            return true;
        }
        AudioManager audioManager = this.manager;
        return audioManager != null && requestFocus(audioManager);
    }

    public final synchronized void onUnduck() {
        if (!this.closed && (this.requestHeld || this.delegated != null)) {
            this.unducked = true;
            fpQueueDrop("unduck", this.releaseDelayMillis);
        }
    }

    public final synchronized void preemptForPriorityVoice() {
        if (!this.closed && (this.requestHeld || this.delegated != null)) {
            release("priority-voice");
        }
    }

    public final synchronized void onAudioData(Object token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (!this.closed && this.promptFocusEnabled && this.audioFocusEnabled && !this.blockedByExternalLoss) {
            if (!this.requestHeld && this.delegated == null && (this.unducked || NavigationPlayback.INSTANCE.snapshot().getPriorityVoiceActive())) {
                return;
            }
            if (fpGuardSel()) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                LinkedHashMap<Object, Playback> linkedHashMap = this.playback;
                Playback playback = linkedHashMap.get(token);
                if (playback == null) {
                    playback = new Playback(this.generation, jUptimeMillis, jUptimeMillis, jUptimeMillis, false);
                    linkedHashMap.put(token, playback);
                }
                Playback playback2 = playback;
                playback2.fpAssignGeneration(this.generation);
                playback2.fpAssignFinalActivity(jUptimeMillis);
                if (!this.unducked || !Intrinsics.areEqual(this.pendingReleaseReason, "unduck-silent")) {
                    fpAbortDrop();
                }
                if (this.pendingWatchdog == null) {
                    fpQueueWatchdog(this.timeoutMillis);
                }
            }
        }
    }

    public final synchronized void onPlaybackStarted(Object token) {
        Intrinsics.checkNotNullParameter(token, "token");
        onAudioData(token);
        Playback playback = this.playback.get(token);
        if (playback != null) {
            playback.setStarted(true);
        }
    }

    public static /* synthetic */ void onPlaybackProgress$default(NavigationPromptFocus navigationPromptFocus, Object obj, long j, boolean z, int i, Object obj2) {
        if ((i & 4) != 0) {
            z = true;
        }
        navigationPromptFocus.onPlaybackProgress(obj, j, z);
    }

    public final synchronized void onPlaybackProgress(Object token, long bufferedMillis, boolean audible) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (!this.closed && this.promptFocusEnabled && this.audioFocusEnabled && !this.blockedByExternalLoss) {
            if (!this.requestHeld && this.delegated == null) {
                if (audible && !NavigationPlayback.INSTANCE.snapshot().getPriorityVoiceActive()) {
                    this.unducked = false;
                    if (!fpGuardSel()) {
                        return;
                    }
                }
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jCoerceIn = RangesKt.coerceIn(bufferedMillis, 0L, 30000L);
            LinkedHashMap<Object, Playback> linkedHashMap = this.playback;
            Playback playback = linkedHashMap.get(token);
            if (playback == null) {
                playback = new Playback(this.generation, jUptimeMillis, jUptimeMillis, jUptimeMillis, true);
                linkedHashMap.put(token, playback);
            }
            Playback playback2 = playback;
            playback2.setStarted(true);
            playback2.fpAssignFinalActivity(jUptimeMillis);
            if (audible) {
                playback2.fpAssignGeneration(this.generation);
                playback2.fpAssignFinalAudibleActivity(jUptimeMillis);
                playback2.fpAssignBufferedUntil(jUptimeMillis + jCoerceIn);
                fpAbortDrop();
                if (this.pendingWatchdog == null) {
                    fpQueueWatchdog(this.timeoutMillis);
                }
                return;
            }
            if (jCoerceIn > 0) {
                playback2.fpAssignBufferedUntil(Math.max(playback2.fpFetchBufferedUntil(), jUptimeMillis + jCoerceIn));
            }
            if (this.unducked) {
                long jCoerceAtLeast = RangesKt.coerceAtLeast(playback2.fpFetchBufferedUntil() - jUptimeMillis, 0L);
                if (!Intrinsics.areEqual(this.pendingReleaseReason, "unduck-silent")) {
                    fpQueueDrop("unduck-silent", Math.max(180L, jCoerceAtLeast));
                }
            } else if (jUptimeMillis - playback2.fpFetchFinalAudibleActivity() >= SILENT_HOLD_TIMEOUT_MILLIS && jUptimeMillis >= playback2.fpFetchBufferedUntil()) {
                release("silent-timeout");
            } else {
                if (this.pendingWatchdog == null) {
                    fpQueueWatchdog(this.timeoutMillis);
                }
            }
        }
    }

    public final synchronized void onPlaybackEnded(Object token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Playback playbackRemove = this.playback.remove(token);
        if (playbackRemove == null) {
            return;
        }
        if (!this.closed && this.playback.isEmpty() && (this.unducked || playbackRemove.getGeneration() == this.generation)) {
            release("playback-ended");
        }
    }

    public final synchronized void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        release("closed");
        this.request = null;
    }

    private final boolean requestFocus(AudioManager manager) {
        AudioFocusRequestCompat audioFocusRequestCompat;
        Object obj;
        AudioAttributes audioAttributes = (AudioAttributes) this.attributes.invoke();
        AudioFocusRequestCompat audioFocusRequestCompat2 = this.request;
        if (audioFocusRequestCompat2 == null) {
            audioFocusRequestCompat = new AudioFocusRequestCompat(3, audioAttributes, this.listener, getHandler(), false, false, 48, (DefaultConstructorMarker) null);
            this.request = audioFocusRequestCompat;
        } else {
            audioFocusRequestCompat = audioFocusRequestCompat2;
        }
        try {
            Result.Companion companion = Result.Companion;
            NavigationPromptFocus navigationPromptFocus = this;
            obj = Result.constructor-impl(Integer.valueOf(audioFocusRequestCompat.request(manager)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = 0;
        }
        int iIntValue = ((Number) obj).intValue();
        boolean z = iIntValue == 1;
        this.requestHeld = z;
        if (!z) {
            try {
                Result.Companion companion3 = Result.Companion;
                NavigationPromptFocus navigationPromptFocus2 = this;
                Result.constructor-impl(Integer.valueOf(audioFocusRequestCompat.abandon(manager)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
        String str = "Audio: navigation prompt focus requested gain=3 usage=" + audioAttributes.getUsage() + " contentType=" + audioAttributes.getContentType() + " granted=" + iIntValue;
        DiagnosticLog.i("DiPlay-AudioFocus", str);
        try {
            Result.Companion companion5 = Result.Companion;
            NavigationPromptFocus navigationPromptFocus3 = this;
            this.report.invoke(str);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpQueueDrop(final String str, long j) {
        fpAbortDrop();
        Runnable runnable = new Runnable() { // from class: com.shilapi.xcertplay.media.NavigationPromptFocus$scheduleRelease$task$1
            /* JADX WARN: Code duplicated, block: B:23:0x0064 A[Catch: all -> 0x00d3, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x0014, B:10:0x0027, B:13:0x0031, B:14:0x0035, B:16:0x003b, B:18:0x0047, B:20:0x0053, B:21:0x005c, B:23:0x0064, B:32:0x00b0, B:34:0x00b4, B:38:0x00bf, B:39:0x00c6, B:26:0x0082, B:27:0x0092, B:29:0x0098, B:40:0x00cc, B:41:0x00cf), top: B:47:0x0005 }] */
            /* JADX WARN: Code duplicated, block: B:25:0x0081  */
            /* JADX WARN: Code duplicated, block: B:26:0x0082 A[Catch: all -> 0x00d3, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x0014, B:10:0x0027, B:13:0x0031, B:14:0x0035, B:16:0x003b, B:18:0x0047, B:20:0x0053, B:21:0x005c, B:23:0x0064, B:32:0x00b0, B:34:0x00b4, B:38:0x00bf, B:39:0x00c6, B:26:0x0082, B:27:0x0092, B:29:0x0098, B:40:0x00cc, B:41:0x00cf), top: B:47:0x0005 }] */
            /* JADX WARN: Code duplicated, block: B:29:0x0098 A[Catch: all -> 0x00d3, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x0014, B:10:0x0027, B:13:0x0031, B:14:0x0035, B:16:0x003b, B:18:0x0047, B:20:0x0053, B:21:0x005c, B:23:0x0064, B:32:0x00b0, B:34:0x00b4, B:38:0x00bf, B:39:0x00c6, B:26:0x0082, B:27:0x0092, B:29:0x0098, B:40:0x00cc, B:41:0x00cf), top: B:47:0x0005 }] */
            /* JADX WARN: Code duplicated, block: B:34:0x00b4 A[Catch: all -> 0x00d3, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x0014, B:10:0x0027, B:13:0x0031, B:14:0x0035, B:16:0x003b, B:18:0x0047, B:20:0x0053, B:21:0x005c, B:23:0x0064, B:32:0x00b0, B:34:0x00b4, B:38:0x00bf, B:39:0x00c6, B:26:0x0082, B:27:0x0092, B:29:0x0098, B:40:0x00cc, B:41:0x00cf), top: B:47:0x0005 }] */
            /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
            /* JADX WARN: Code duplicated, block: B:38:0x00bf A[Catch: all -> 0x00d3, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x0014, B:10:0x0027, B:13:0x0031, B:14:0x0035, B:16:0x003b, B:18:0x0047, B:20:0x0053, B:21:0x005c, B:23:0x0064, B:32:0x00b0, B:34:0x00b4, B:38:0x00bf, B:39:0x00c6, B:26:0x0082, B:27:0x0092, B:29:0x0098, B:40:0x00cc, B:41:0x00cf), top: B:47:0x0005 }] */
            /* JADX WARN: Code duplicated, block: B:39:0x00c6 A[Catch: all -> 0x00d3, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x0014, B:10:0x0027, B:13:0x0031, B:14:0x0035, B:16:0x003b, B:18:0x0047, B:20:0x0053, B:21:0x005c, B:23:0x0064, B:32:0x00b0, B:34:0x00b4, B:38:0x00bf, B:39:0x00c6, B:26:0x0082, B:27:0x0092, B:29:0x0098, B:40:0x00cc, B:41:0x00cf), top: B:47:0x0005 }] */
            /* JADX WARN: Code duplicated, block: B:40:0x00cc A[Catch: all -> 0x00d3, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x0014, B:10:0x0027, B:13:0x0031, B:14:0x0035, B:16:0x003b, B:18:0x0047, B:20:0x0053, B:21:0x005c, B:23:0x0064, B:32:0x00b0, B:34:0x00b4, B:38:0x00bf, B:39:0x00c6, B:26:0x0082, B:27:0x0092, B:29:0x0098, B:40:0x00cc, B:41:0x00cf), top: B:47:0x0005 }] */
            /* JADX WARN: Code duplicated, block: B:53:0x00ae A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:55:0x0092 A[SYNTHETIC] */
            @Override // java.lang.Runnable
            public void run() {
                long jUptimeMillis;
                Iterator it;
                Long lValueOf;
                Long l;
                long jLongValue;
                NavigationPromptFocus navigationPromptFocus = this.this$0;
                String str2 = str;
                synchronized (navigationPromptFocus) {
                    if (navigationPromptFocus.pendingRelease == this) {
                        Long lValueOf2 = null;
                        if (Intrinsics.areEqual(str2, "unduck")) {
                            Collection collectionValues = navigationPromptFocus.playback.values();
                            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                            Collection collection = collectionValues;
                            if (!(collection instanceof Collection) || !collection.isEmpty()) {
                                Iterator it2 = collection.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (((NavigationPromptFocus.Playback) it2.next()).getStarted()) {
                                            navigationPromptFocus.pendingRelease = null;
                                            navigationPromptFocus.pendingReleaseReason = null;
                                            if (navigationPromptFocus.pendingWatchdog == null) {
                                                navigationPromptFocus.fpQueueWatchdog(navigationPromptFocus.timeoutMillis);
                                            }
                                        }
                                    }
                                }
                            }
                            if (Intrinsics.areEqual(str2, "unduck-silent")) {
                                navigationPromptFocus.release(str2);
                            } else {
                                jUptimeMillis = SystemClock.uptimeMillis();
                                Collection collectionValues2 = navigationPromptFocus.playback.values();
                                Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                                it = collectionValues2.iterator();
                                if (!it.hasNext()) {
                                    lValueOf2 = Long.valueOf(((NavigationPromptFocus.Playback) it.next()).fpFetchBufferedUntil());
                                    while (it.hasNext()) {
                                        lValueOf = Long.valueOf(((NavigationPromptFocus.Playback) it.next()).fpFetchBufferedUntil());
                                        if (lValueOf2.compareTo(lValueOf) < 0) {
                                            lValueOf2 = lValueOf;
                                        }
                                    }
                                }
                                l = lValueOf2;
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                if (jLongValue > jUptimeMillis) {
                                    navigationPromptFocus.fpQueueDrop("unduck-silent", jLongValue - jUptimeMillis);
                                } else {
                                    navigationPromptFocus.release("unduck-silent");
                                }
                            }
                        } else if (Intrinsics.areEqual(str2, "unduck-silent")) {
                            navigationPromptFocus.release(str2);
                        } else {
                            jUptimeMillis = SystemClock.uptimeMillis();
                            Collection collectionValues3 = navigationPromptFocus.playback.values();
                            Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
                            it = collectionValues3.iterator();
                            if (!it.hasNext()) {
                                lValueOf2 = Long.valueOf(((NavigationPromptFocus.Playback) it.next()).fpFetchBufferedUntil());
                                while (it.hasNext()) {
                                    lValueOf = Long.valueOf(((NavigationPromptFocus.Playback) it.next()).fpFetchBufferedUntil());
                                    if (lValueOf2.compareTo(lValueOf) < 0) {
                                        lValueOf2 = lValueOf;
                                    }
                                }
                            }
                            l = lValueOf2;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            if (jLongValue > jUptimeMillis) {
                                navigationPromptFocus.fpQueueDrop("unduck-silent", jLongValue - jUptimeMillis);
                            } else {
                                navigationPromptFocus.release("unduck-silent");
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        };
        this.pendingRelease = runnable;
        this.pendingReleaseReason = str;
        getHandler().postDelayed(runnable, RangesKt.coerceAtLeast(j, 1L));
    }

    private final void fpAbortDrop() {
        Runnable runnable = this.pendingRelease;
        if (runnable != null) {
            getHandler().removeCallbacks(runnable);
        }
        this.pendingRelease = null;
        this.pendingReleaseReason = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpQueueWatchdog(long j) {
        fpAbortWatchdog();
        Runnable runnable = new Runnable() { // from class: com.shilapi.xcertplay.media.NavigationPromptFocus$scheduleWatchdog$task$1
            /* JADX WARN: Code duplicated, block: B:31:0x009c  */
            /* JADX WARN: Code duplicated, block: B:32:0x009d A[Catch: all -> 0x0106, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:9:0x0011, B:11:0x001f, B:13:0x002b, B:15:0x003e, B:28:0x0073, B:18:0x0048, B:19:0x004c, B:21:0x0052, B:23:0x005e, B:25:0x006a, B:29:0x007a, B:38:0x00e5, B:40:0x00e9, B:42:0x00f0, B:44:0x00f8, B:45:0x00fd, B:32:0x009d, B:33:0x00ba, B:35:0x00c0, B:46:0x0102), top: B:52:0x0003 }] */
            /* JADX WARN: Code duplicated, block: B:35:0x00c0 A[Catch: all -> 0x0106, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:9:0x0011, B:11:0x001f, B:13:0x002b, B:15:0x003e, B:28:0x0073, B:18:0x0048, B:19:0x004c, B:21:0x0052, B:23:0x005e, B:25:0x006a, B:29:0x007a, B:38:0x00e5, B:40:0x00e9, B:42:0x00f0, B:44:0x00f8, B:45:0x00fd, B:32:0x009d, B:33:0x00ba, B:35:0x00c0, B:46:0x0102), top: B:52:0x0003 }] */
            /* JADX WARN: Code duplicated, block: B:40:0x00e9 A[Catch: all -> 0x0106, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:9:0x0011, B:11:0x001f, B:13:0x002b, B:15:0x003e, B:28:0x0073, B:18:0x0048, B:19:0x004c, B:21:0x0052, B:23:0x005e, B:25:0x006a, B:29:0x007a, B:38:0x00e5, B:40:0x00e9, B:42:0x00f0, B:44:0x00f8, B:45:0x00fd, B:32:0x009d, B:33:0x00ba, B:35:0x00c0, B:46:0x0102), top: B:52:0x0003 }] */
            /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
            /* JADX WARN: Code duplicated, block: B:44:0x00f8 A[Catch: all -> 0x0106, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:9:0x0011, B:11:0x001f, B:13:0x002b, B:15:0x003e, B:28:0x0073, B:18:0x0048, B:19:0x004c, B:21:0x0052, B:23:0x005e, B:25:0x006a, B:29:0x007a, B:38:0x00e5, B:40:0x00e9, B:42:0x00f0, B:44:0x00f8, B:45:0x00fd, B:32:0x009d, B:33:0x00ba, B:35:0x00c0, B:46:0x0102), top: B:52:0x0003 }] */
            /* JADX WARN: Code duplicated, block: B:45:0x00fd A[Catch: all -> 0x0106, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:9:0x0011, B:11:0x001f, B:13:0x002b, B:15:0x003e, B:28:0x0073, B:18:0x0048, B:19:0x004c, B:21:0x0052, B:23:0x005e, B:25:0x006a, B:29:0x007a, B:38:0x00e5, B:40:0x00e9, B:42:0x00f0, B:44:0x00f8, B:45:0x00fd, B:32:0x009d, B:33:0x00ba, B:35:0x00c0, B:46:0x0102), top: B:52:0x0003 }] */
            /* JADX WARN: Code duplicated, block: B:59:0x00e3 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:61:0x00ba A[SYNTHETIC] */
            @Override // java.lang.Runnable
            public void run() {
                Iterator it;
                Long lValueOf;
                Long l;
                long jLongValue;
                long jMax;
                NavigationPromptFocus navigationPromptFocus = this.this$0;
                synchronized (navigationPromptFocus) {
                    if (!navigationPromptFocus.closed && navigationPromptFocus.pendingWatchdog == this) {
                        Long lValueOf2 = null;
                        navigationPromptFocus.pendingWatchdog = null;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        if (navigationPromptFocus.unducked || navigationPromptFocus.playback.isEmpty()) {
                            long j2 = navigationPromptFocus.lastDuck + navigationPromptFocus.timeoutMillis;
                            Collection collectionValues = navigationPromptFocus.playback.values();
                            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                            it = collectionValues.iterator();
                            if (!it.hasNext()) {
                                NavigationPromptFocus.Playback playback = (NavigationPromptFocus.Playback) it.next();
                                lValueOf2 = Long.valueOf(Math.max(playback.getLastActivity() + navigationPromptFocus.timeoutMillis, playback.fpFetchBufferedUntil()));
                                while (it.hasNext()) {
                                    NavigationPromptFocus.Playback playback2 = (NavigationPromptFocus.Playback) it.next();
                                    lValueOf = Long.valueOf(Math.max(playback2.getLastActivity() + navigationPromptFocus.timeoutMillis, playback2.fpFetchBufferedUntil()));
                                    if (lValueOf2.compareTo(lValueOf) < 0) {
                                        lValueOf2 = lValueOf;
                                    }
                                }
                            }
                            l = lValueOf2;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            jMax = Math.max(j2, jLongValue);
                            if (jMax > jUptimeMillis) {
                                navigationPromptFocus.fpQueueWatchdog(jMax - jUptimeMillis);
                            } else {
                                navigationPromptFocus.release("data-timeout");
                            }
                        } else {
                            Collection collectionValues2 = navigationPromptFocus.playback.values();
                            Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                            Collection collection = collectionValues2;
                            if (!(collection instanceof Collection) || !collection.isEmpty()) {
                                Iterator it2 = collection.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        NavigationPromptFocus.Playback playback3 = (NavigationPromptFocus.Playback) it2.next();
                                        if (!playback3.getStarted() || jUptimeMillis - playback3.fpFetchFinalAudibleActivity() < NavigationPromptFocus.SILENT_HOLD_TIMEOUT_MILLIS || jUptimeMillis < playback3.fpFetchBufferedUntil()) {
                                            long j3 = navigationPromptFocus.lastDuck + navigationPromptFocus.timeoutMillis;
                                            Collection collectionValues3 = navigationPromptFocus.playback.values();
                                            Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
                                            it = collectionValues3.iterator();
                                            if (!it.hasNext()) {
                                                NavigationPromptFocus.Playback playback4 = (NavigationPromptFocus.Playback) it.next();
                                                lValueOf2 = Long.valueOf(Math.max(playback4.getLastActivity() + navigationPromptFocus.timeoutMillis, playback4.fpFetchBufferedUntil()));
                                                while (it.hasNext()) {
                                                    NavigationPromptFocus.Playback playback5 = (NavigationPromptFocus.Playback) it.next();
                                                    lValueOf = Long.valueOf(Math.max(playback5.getLastActivity() + navigationPromptFocus.timeoutMillis, playback5.fpFetchBufferedUntil()));
                                                    if (lValueOf2.compareTo(lValueOf) < 0) {
                                                        lValueOf2 = lValueOf;
                                                    }
                                                }
                                            }
                                            l = lValueOf2;
                                            if (l != null) {
                                                jLongValue = l.longValue();
                                            } else {
                                                jLongValue = 0;
                                            }
                                            jMax = Math.max(j3, jLongValue);
                                            if (jMax > jUptimeMillis) {
                                                navigationPromptFocus.fpQueueWatchdog(jMax - jUptimeMillis);
                                            } else {
                                                navigationPromptFocus.release("data-timeout");
                                            }
                                        }
                                    }
                                }
                            }
                            navigationPromptFocus.release("silent-timeout");
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        };
        this.pendingWatchdog = runnable;
        getHandler().postDelayed(runnable, RangesKt.coerceAtLeast(j, 1L));
    }

    private final void fpAbortWatchdog() {
        Runnable runnable = this.pendingWatchdog;
        if (runnable != null) {
            getHandler().removeCallbacks(runnable);
        }
        this.pendingWatchdog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void release(String reason) {
        Object obj;
        fpAbortDrop();
        fpAbortWatchdog();
        this.playback.clear();
        NavigationFocusOwner navigationFocusOwner = this.delegated;
        Object obj2 = null;
        this.delegated = null;
        if (navigationFocusOwner != null) {
            navigationFocusOwner.endNavigationFocus();
            try {
                Result.Companion companion = Result.Companion;
                NavigationPromptFocus navigationPromptFocus = this;
                this.report.invoke("Audio: navigation prompt focus returned to session reason=" + reason);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        if (this.requestHeld) {
            this.requestHeld = false;
            AudioFocusRequestCompat audioFocusRequestCompat = this.request;
            if (audioFocusRequestCompat == null) {
                return;
            }
            AudioManager audioManager = this.manager;
            if (audioManager != null) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    NavigationPromptFocus navigationPromptFocus2 = this;
                    obj = Result.constructor-impl(Integer.valueOf(audioFocusRequestCompat.abandon(audioManager)));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                obj2 = (Integer) (Result.isFailure-impl(obj) ? null : obj);
            }
            String str = "Audio: navigation prompt focus released reason=" + reason + " result=" + obj2;
            DiagnosticLog.i("DiPlay-AudioFocus", str);
            try {
                Result.Companion companion5 = Result.Companion;
                NavigationPromptFocus navigationPromptFocus3 = this;
                this.report.invoke(str);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
        }
    }
}
