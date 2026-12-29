package com.shilapi.xcertplay.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import com.shilapi.xcertplay.DiagnosticLog;
import com.shilapi.xcertplay.DiagnosticReportingState;
import com.shilapi.xcertplay.compat.AudioFocusRequestCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AudioFocusCoordinator.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000 G2\u00020\u0001:\u0002FGB\u0092\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012M\b\u0002\u0010\f\u001aG\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020%H\u0002J\u0018\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\tH\u0002J\u001e\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u001e2\u0006\u00105\u001a\u000206J\u000e\u00107\u001a\u00020\n2\u0006\u00103\u001a\u00020\u0018J\u000e\u00108\u001a\u00020\n2\u0006\u0010/\u001a\u000200J\u000e\u00109\u001a\u00020\n2\u0006\u0010:\u001a\u000200J\u0017\u0010;\u001a\u0004\u0018\u00010 2\b\u00103\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010<J\u0006\u0010=\u001a\u00020\u0005J\u0006\u0010>\u001a\u00020\nJ\u0012\u0010?\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010@\u001a\u00020\nH\u0002J\u0010\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020 H\u0002J\u0018\u0010C\u001a\u00020\n2\u0006\u00103\u001a\u00020\u00182\u0006\u0010D\u001a\u00020\u0019H\u0002J\f\u0010E\u001a\u000200*\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000RS\u0010\f\u001aG\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\n0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017j\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\u00020'8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006H"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioFocusCoordinator;", "", "context", "Landroid/content/Context;", "enabled", "", "muteMediaOnTransientLoss", "report", "Lkotlin/Function1;", "", "", "mediaFocusManagedExternally", "onPriorityVoiceChanged", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "active", "mediaSpeechReleased", "mediaAvailable", "<init>", "(Landroid/content/Context;ZZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function3;)V", "manager", "Landroid/media/AudioManager;", "Ljava/util/LinkedHashMap;", "Landroid/media/AudioTrack;", "Lcom/shilapi/xcertplay/media/AudioFocusCoordinator$Entry;", "Lkotlin/collections/LinkedHashMap;", "request", "Lcom/shilapi/xcertplay/compat/AudioFocusRequestCompat;", "requestedChannel", "Lcom/shilapi/xcertplay/media/AudioChannel;", "mediaVolume", "", "duckedVolume", "ducking", "closed", "focusGeneration", "", "currentListener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "priorityVoiceActive", "listener", "getListener$shared", "()Landroid/media/AudioManager$OnAudioFocusChangeListener;", "listenerFor", "generation", "applyMediaFocusChangeLocked", "change", "", "lease", "acquire", "track", "channel", "attributes", "Landroid/media/AudioAttributes;", "release", "onExternalFocusChange", "setMusicDuckPercent", "percent", "mediaGain", "(Landroid/media/AudioTrack;)Ljava/lang/Float;", "hasPriorityVoice", "close", "publishPriorityVoice", "refreshRequest", "setMediaVolume", "volume", "applyMediaVolume", "entry", "focusPriority", "Entry", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class AudioFocusCoordinator {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final float DUCKED_VOLUME = 0.5f;

    @Deprecated
    public static final float FULL_VOLUME = 1.0f;

    @Deprecated
    public static final String TAG = "DiPlay-AudioFocus";
    private final LinkedHashMap<AudioTrack, Entry> active;
    private boolean closed;
    private AudioManager.OnAudioFocusChangeListener currentListener;
    private float duckedVolume;
    private boolean ducking;
    private final boolean enabled;
    private long focusGeneration;
    private final AudioManager manager;
    private final boolean mediaFocusManagedExternally;
    private float mediaVolume;
    private final boolean muteMediaOnTransientLoss;
    private final Function3<Boolean, Boolean, Boolean, Unit> onPriorityVoiceChanged;
    private boolean priorityVoiceActive;
    private final Function1<String, Unit> report;
    private AudioFocusRequestCompat request;
    private AudioChannel requestedChannel;

    /* JADX INFO: compiled from: AudioFocusCoordinator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AudioChannel.values().length];
            try {
                iArr[AudioChannel.MEDIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AudioChannel.PHONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AudioChannel.ASSISTANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AudioChannel.NAVIGATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AudioFocusCoordinator(Context context, boolean z, boolean z2, Function1<? super String, Unit> function1, boolean z3, Function3<? super Boolean, ? super Boolean, ? super Boolean, Unit> function3) {
        Intrinsics.checkNotNullParameter(function1, "report");
        Intrinsics.checkNotNullParameter(function3, "onPriorityVoiceChanged");
        this.enabled = z;
        this.muteMediaOnTransientLoss = z2;
        this.report = function1;
        this.mediaFocusManagedExternally = z3;
        this.onPriorityVoiceChanged = function3;
        Object systemService = context != null ? context.getSystemService("audio") : null;
        this.manager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        this.active = new LinkedHashMap<>();
        this.mediaVolume = 1.0f;
        this.duckedVolume = 0.5f;
        this.currentListener = fpSinkFor(this.focusGeneration);
    }

    public /* synthetic */ AudioFocusCoordinator(Context context, boolean z, boolean z2, Function1 function1, boolean z3, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, z, (i & 4) != 0 ? true : z2, (i & 8) != 0 ? new Function1() { // from class: com.shilapi.xcertplay.media.AudioFocusCoordinator$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return AudioFocusCoordinator._init_$lambda$0((String) obj);
            }
        } : function1, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? new Function3() { // from class: com.shilapi.xcertplay.media.AudioFocusCoordinator$$ExternalSyntheticLambda2
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AudioFocusCoordinator._init_$lambda$1(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
            }
        } : function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(boolean z, boolean z2, boolean z3) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: AudioFocusCoordinator.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioFocusCoordinator$Entry;", "", "channel", "Lcom/shilapi/xcertplay/media/AudioChannel;", "attributes", "Landroid/media/AudioAttributes;", "appliedVolume", "", "<init>", "(Lcom/shilapi/xcertplay/media/AudioChannel;Landroid/media/AudioAttributes;F)V", "getChannel", "()Lcom/shilapi/xcertplay/media/AudioChannel;", "getAttributes", "()Landroid/media/AudioAttributes;", "getAppliedVolume", "()F", "setAppliedVolume", "(F)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final /* data */ class Entry {
        private float appliedVolume;
        private final AudioAttributes attributes;
        private final AudioChannel channel;

        public static /* synthetic */ Entry copy$default(Entry entry, AudioChannel audioChannel, AudioAttributes audioAttributes, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                audioChannel = entry.channel;
            }
            if ((i & 2) != 0) {
                audioAttributes = entry.attributes;
            }
            if ((i & 4) != 0) {
                f = entry.appliedVolume;
            }
            return entry.copy(audioChannel, audioAttributes, f);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AudioChannel getChannel() {
            return this.channel;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AudioAttributes getAttributes() {
            return this.attributes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getAppliedVolume() {
            return this.appliedVolume;
        }

        public final Entry copy(AudioChannel channel, AudioAttributes attributes, float appliedVolume) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            return new Entry(channel, attributes, appliedVolume);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return this.channel == entry.channel && Intrinsics.areEqual(this.attributes, entry.attributes) && Float.compare(this.appliedVolume, entry.appliedVolume) == 0;
        }

        public int hashCode() {
            return (((this.channel.hashCode() * 31) + this.attributes.hashCode()) * 31) + Float.hashCode(this.appliedVolume);
        }

        public String toString() {
            return "Entry(channel=" + this.channel + ", attributes=" + this.attributes + ", appliedVolume=" + this.appliedVolume + ")";
        }

        public Entry(AudioChannel audioChannel, AudioAttributes audioAttributes, float f) {
            Intrinsics.checkNotNullParameter(audioChannel, "channel");
            Intrinsics.checkNotNullParameter(audioAttributes, "attributes");
            this.channel = audioChannel;
            this.attributes = audioAttributes;
            this.appliedVolume = f;
        }

        public /* synthetic */ Entry(AudioChannel audioChannel, AudioAttributes audioAttributes, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(audioChannel, audioAttributes, (i & 4) != 0 ? 1.0f : f);
        }

        public final void fpAssignAppliedGain(float f) {
            this.appliedVolume = f;
        }

        public final float fpFetchAppliedGain() {
            return this.appliedVolume;
        }

        public final AudioAttributes getAttributes() {
            return this.attributes;
        }

        public final AudioChannel getChannel() {
            return this.channel;
        }
    }

    /* JADX INFO: renamed from: getListener$shared, reason: from getter */
    public final AudioManager.OnAudioFocusChangeListener getCurrentListener() {
        return this.currentListener;
    }

    private final AudioManager.OnAudioFocusChangeListener fpSinkFor(final long j) {
        return new AudioManager.OnAudioFocusChangeListener() { // from class: com.shilapi.xcertplay.media.AudioFocusCoordinator$$ExternalSyntheticLambda0
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                AudioFocusCoordinator.listenerFor$lambda$5(this.f$0, j, i);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenerFor$lambda$5(AudioFocusCoordinator audioFocusCoordinator, long j, int i) {
        String strName;
        String strName2;
        synchronized (audioFocusCoordinator) {
            if (audioFocusCoordinator.closed || !audioFocusCoordinator.enabled || j != audioFocusCoordinator.focusGeneration || (!audioFocusCoordinator.mediaFocusManagedExternally && (audioFocusCoordinator.request == null || audioFocusCoordinator.active.isEmpty()))) {
                try {
                    Result.Companion companion = Result.Companion;
                    Function1<String, Unit> function1 = audioFocusCoordinator.report;
                    boolean z = true;
                    boolean z2 = j != audioFocusCoordinator.focusGeneration;
                    if (audioFocusCoordinator.request != null) {
                        z = false;
                    }
                    function1.invoke("Audio: focus change=" + i + " dropped stale=" + z2 + " noRequest=" + z + " activeTracks=" + audioFocusCoordinator.active.size());
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                Unit unit = Unit.INSTANCE;
            } else {
                if (audioFocusCoordinator.mediaFocusManagedExternally) {
                    try {
                        Result.Companion companion3 = Result.Companion;
                        Function1<String, Unit> function2 = audioFocusCoordinator.report;
                        int size = audioFocusCoordinator.active.size();
                        AudioChannel audioChannel = audioFocusCoordinator.requestedChannel;
                        if (audioChannel == null || (strName = audioChannel.name()) == null) {
                            strName = "none";
                        }
                        function2.invoke("Audio: voice focus change=" + i + " activeTracks=" + size + " lease=" + strName + " priorityVoice=" + audioFocusCoordinator.priorityVoiceActive);
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                } else {
                    AudioChannel audioChannel2 = audioFocusCoordinator.requestedChannel;
                    if (audioChannel2 == null || (strName2 = audioChannel2.name()) == null) {
                        strName2 = "internal";
                    }
                    audioFocusCoordinator.fpCommitMediaSelChangeLocked(i, strName2);
                }
                Unit unit2 = Unit.INSTANCE;
            }
            throw th;
        }
    }

    private final void fpCommitMediaSelChangeLocked(int i, String str) {
        try {
            Result.Companion companion = Result.Companion;
            AudioFocusCoordinator audioFocusCoordinator = this;
            this.report.invoke("Audio: focus change=" + i + " activeTracks=" + this.active.size() + " lease=" + str + " priorityVoice=" + this.priorityVoiceActive);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (i == -3) {
            this.ducking = true;
            fpAssignMediaGain(this.duckedVolume);
            return;
        }
        if (i == -2) {
            this.ducking = false;
            if (this.muteMediaOnTransientLoss) {
                DiagnosticLog.i("DiPlay-AudioFocus", "Audio: muting media during transient focus loss");
                fpAssignMediaGain(0.0f);
                return;
            }
            return;
        }
        if (i != -1) {
            if (i != 1) {
                return;
            }
            this.ducking = false;
            fpAssignMediaGain(1.0f);
            return;
        }
        if (this.mediaFocusManagedExternally) {
            this.ducking = false;
            fpAssignMediaGain(0.0f);
        }
    }

    public final synchronized void acquire(AudioTrack track, AudioChannel channel, AudioAttributes attributes) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        if (!this.closed && this.enabled && this.manager != null && channel != AudioChannel.NAVIGATION) {
            this.active.put(track, new Entry(channel, attributes, 0.0f, 4, null));
            fpSyncReq();
            publishPriorityVoice$default(this, false, 1, null);
            fpCommitMediaGain(track, (Entry) MapsKt.getValue(this.active, track));
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    public final synchronized void release(AudioTrack track) {
        boolean z;
        Intrinsics.checkNotNullParameter(track, "track");
        Entry entryRemove = this.active.remove(track);
        if (entryRemove == null) {
            return;
        }
        fpSyncReq();
        if (entryRemove.getChannel() == AudioChannel.ASSISTANT) {
            z = true;
            if (entryRemove.getAttributes().getUsage() != 1) {
                z = false;
            }
        } else {
            z = false;
        }
        fpPublishPrioritySpeech(z);
    }

    public final synchronized void onExternalFocusChange(int change) {
        if (!this.closed && this.enabled) {
            fpCommitMediaSelChangeLocked(change, "external");
        }
    }

    public final synchronized void setMusicDuckPercent(int percent) {
        this.duckedVolume = RangesKt.coerceIn(percent, 0, 100) / 100.0f;
        try {
            Result.Companion companion = Result.Companion;
            AudioFocusCoordinator audioFocusCoordinator = this;
            this.report.invoke("Audio: music duck configured=" + RangesKt.coerceIn(percent, 0, 100) + "% active=" + this.ducking + " gain=" + this.mediaVolume);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (this.ducking) {
            fpAssignMediaGain(this.duckedVolume);
        }
    }

    public final synchronized Float fpOpMediaGain(AudioTrack audioTrack) {
        Float fValueOf;
        Entry entry = this.active.get(audioTrack);
        fValueOf = null;
        if (entry != null) {
            if (entry.getChannel() != AudioChannel.MEDIA) {
                entry = null;
            }
            if (entry != null) {
                fValueOf = Float.valueOf(entry.fpFetchAppliedGain());
            }
        }
        return fValueOf;
    }

    public final synchronized boolean hasPriorityVoice() {
        return this.priorityVoiceActive;
    }

    public final synchronized void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.active.clear();
        fpSyncReq();
        publishPriorityVoice$default(this, false, 1, null);
    }

    static /* synthetic */ void publishPriorityVoice$default(AudioFocusCoordinator audioFocusCoordinator, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        audioFocusCoordinator.fpPublishPrioritySpeech(z);
    }

    private final void fpPublishPrioritySpeech(boolean z) {
        boolean z2;
        boolean z3;
        Collection<Entry> collectionValues = this.active.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<Entry> collection = collectionValues;
        boolean z4 = true;
        if (collection.isEmpty()) {
            z2 = false;
        } else {
            Iterator<T> it = collection.iterator();
            while (true) {
                if (it.hasNext()) {
                    Entry entry = (Entry) it.next();
                    if (entry.getChannel() == AudioChannel.PHONE || entry.getChannel() == AudioChannel.ASSISTANT) {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
            }
        }
        if (z2 == this.priorityVoiceActive) {
            return;
        }
        this.priorityVoiceActive = z2;
        Collection<Entry> collectionValues2 = this.active.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        Collection<Entry> collection2 = collectionValues2;
        if (!collection2.isEmpty()) {
            Iterator<T> it2 = collection2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z3 = false;
                    break;
                } else if (((Entry) it2.next()).getChannel() == AudioChannel.MEDIA) {
                    z3 = true;
                    break;
                }
            }
        } else {
            z3 = false;
            break;
        }
        try {
            Result.Companion companion = Result.Companion;
            AudioFocusCoordinator audioFocusCoordinator = this;
            Function3<Boolean, Boolean, Boolean, Unit> function3 = this.onPriorityVoiceChanged;
            Boolean boolValueOf = Boolean.valueOf(z2);
            if (z2 || !z) {
                z4 = false;
            }
            function3.invoke(boolValueOf, Boolean.valueOf(z4), Boolean.valueOf(z3));
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpSyncReq() throws NoWhenBranchMatchedException {
        Object next;
        int i;
        AudioFocusRequestCompat audioFocusRequestCompat;
        Collection<Entry> collectionValues = this.active.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            Entry entry = (Entry) obj;
            if (!this.mediaFocusManagedExternally || entry.getChannel() != AudioChannel.MEDIA) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iFpSelPriority = fpSelPriority(((Entry) next).getChannel());
                do {
                    Object next2 = it.next();
                    int iFpSelPriority2 = fpSelPriority(((Entry) next2).getChannel());
                    if (iFpSelPriority < iFpSelPriority2) {
                        next = next2;
                        iFpSelPriority = iFpSelPriority2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Entry entry2 = (Entry) next;
        if (entry2 == null) {
            long j = this.focusGeneration + 1;
            this.focusGeneration = j;
            AudioFocusRequestCompat audioFocusRequestCompat2 = this.request;
            this.request = null;
            this.requestedChannel = null;
            if (this.mediaFocusManagedExternally) {
                this.currentListener = fpSinkFor(j);
            }
            if (this.closed || (!this.mediaFocusManagedExternally && this.active.isEmpty())) {
                this.mediaVolume = 1.0f;
            }
            AudioManager audioManager = this.manager;
            if (audioManager == null || audioFocusRequestCompat2 == null) {
                return;
            }
            audioFocusRequestCompat2.abandon(audioManager);
            return;
        }
        if (this.request == null || this.requestedChannel != entry2.getChannel()) {
            this.focusGeneration++;
            AudioManager audioManager2 = this.manager;
            if (audioManager2 != null && (audioFocusRequestCompat = this.request) != null) {
                audioFocusRequestCompat.abandon(audioManager2);
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[entry2.getChannel().ordinal()];
            if (i2 != 1) {
                int i3 = 2;
                if (i2 != 2) {
                    i3 = 3;
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return;
                    }
                }
                i = i3;
            } else {
                i = 1;
            }
            this.currentListener = fpSinkFor(this.focusGeneration);
            AudioFocusRequestCompat audioFocusRequestCompat3 = new AudioFocusRequestCompat(i, entry2.getAttributes(), this.currentListener, new Handler(Looper.getMainLooper()), false, entry2.getChannel() == AudioChannel.MEDIA, 16, (DefaultConstructorMarker) null);
            this.request = audioFocusRequestCompat3;
            this.requestedChannel = entry2.getChannel();
            AudioManager audioManager3 = this.manager;
            Integer numValueOf = audioManager3 != null ? Integer.valueOf(audioFocusRequestCompat3.request(audioManager3)) : null;
            if (numValueOf != null && numValueOf.intValue() == 1 && !this.mediaFocusManagedExternally) {
                this.ducking = false;
                fpAssignMediaGain(1.0f);
            }
            if (DiagnosticReportingState.INSTANCE.isEnabled()) {
                String str = "Audio: focus requested channel=" + entry2.getChannel() + " gain=" + i + " granted=" + numValueOf + " activeTracks=" + this.active.size() + " usage=" + entry2.getAttributes().getUsage() + " contentType=" + entry2.getAttributes().getContentType();
                DiagnosticLog.i("DiPlay-AudioFocus", str);
                try {
                    Result.Companion companion = Result.Companion;
                    AudioFocusCoordinator audioFocusCoordinator = this;
                    this.report.invoke(str);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
        }
    }

    private final void fpAssignMediaGain(float f) {
        if (this.mediaVolume != f) {
            try {
                Result.Companion companion = Result.Companion;
                AudioFocusCoordinator audioFocusCoordinator = this;
                this.report.invoke("Audio: media gain=" + f + " activeTracks=" + this.active.size());
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        this.mediaVolume = f;
        for (Map.Entry<AudioTrack, Entry> entry : this.active.entrySet()) {
            fpCommitMediaGain(entry.getKey(), entry.getValue());
        }
    }

    private final void fpCommitMediaGain(AudioTrack audioTrack, Entry entry) {
        Object obj;
        Object obj2;
        Object obj3;
        boolean zBooleanValue;
        Object obj4;
        if (entry.getChannel() != AudioChannel.MEDIA || entry.fpFetchAppliedGain() == this.mediaVolume) {
            return;
        }
        boolean z = true;
        try {
            Result.Companion companion = Result.Companion;
            AudioFocusCoordinator audioFocusCoordinator = this;
            obj = Result.constructor-impl(Boolean.valueOf(audioTrack.getChannelCount() > 2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        if (((Boolean) obj).booleanValue()) {
            try {
                Result.Companion companion3 = Result.Companion;
                AudioFocusCoordinator audioFocusCoordinator2 = this;
                obj2 = Result.constructor-impl(Boolean.valueOf(audioTrack.setVolume(this.mediaVolume) == 0));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.exceptionOrNull-impl(obj2) != null) {
                try {
                    Result.Companion companion5 = Result.Companion;
                    float f = this.mediaVolume;
                    if (audioTrack.setStereoVolume(f, f) != 0) {
                        z = false;
                    }
                    obj3 = Result.constructor-impl(Boolean.valueOf(z));
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.Companion;
                    obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
                }
                obj2 = obj3;
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = false;
            }
            zBooleanValue = ((Boolean) obj2).booleanValue();
        } else {
            try {
                Result.Companion companion7 = Result.Companion;
                AudioFocusCoordinator audioFocusCoordinator3 = this;
                float f2 = this.mediaVolume;
                if (audioTrack.setStereoVolume(f2, f2) != 0) {
                    z = false;
                }
                obj4 = Result.constructor-impl(Boolean.valueOf(z));
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.Companion;
                obj4 = Result.constructor-impl(ResultKt.createFailure(th4));
            }
            if (Result.isFailure-impl(obj4)) {
                obj4 = false;
            }
            zBooleanValue = ((Boolean) obj4).booleanValue();
        }
        if (zBooleanValue) {
            entry.fpAssignAppliedGain(this.mediaVolume);
        }
        try {
            Result.Companion companion9 = Result.Companion;
            AudioFocusCoordinator audioFocusCoordinator4 = this;
            this.report.invoke("Audio: music output gain=" + this.mediaVolume + " applied=" + zBooleanValue + " configuredDuck=" + this.duckedVolume + " ducking=" + this.ducking);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th5) {
            Result.Companion companion10 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th5));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final int fpSelPriority(AudioChannel audioChannel) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[audioChannel.ordinal()];
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 3) {
            return 1;
        }
        if (i == 4) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: compiled from: AudioFocusCoordinator.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioFocusCoordinator$Companion;", "", "<init>", "()V", "TAG", "", "FULL_VOLUME", "", "DUCKED_VOLUME", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
