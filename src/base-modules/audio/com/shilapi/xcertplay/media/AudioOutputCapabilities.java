package com.shilapi.xcertplay.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.util.Range;
import android.view.Surface;
import com.shilapi.xcertplay.airplay.AudioCodecKind;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AudioOutputCapabilities.kt */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0006DEFGHIB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dJ\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dJ*\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150)2\u0006\u0010*\u001a\u00020\u00152\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020-0,J\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00150\u001dJ$\u00100\u001a\u00020-2\u0006\u00101\u001a\u0002022\u0014\b\u0002\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020-0,J'\u00103\u001a\u00020-2\u0006\u00104\u001a\u00020\u000e2\u0006\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u00020$H\u0000¢\u0006\u0002\b8J\u0015\u00109\u001a\u00020-2\u0006\u00104\u001a\u00020\u000eH\u0000¢\u0006\u0002\b:J\u0015\u0010;\u001a\u00020-2\u0006\u00104\u001a\u00020\u000eH\u0000¢\u0006\u0002\b<J\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00190\u001dR\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020$0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010%\u001a\n '*\u0004\u0018\u00010&0&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00190?¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u000e\u0010B\u001a\u00020CX\u0082T¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioOutputCapabilities;", "", "<init>", "()V", "value", "Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$Snapshot;", "snapshot", "getSnapshot", "()Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$Snapshot;", "activeMedia", "Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$ActiveMedia;", "mediaRoutedSpeech", "playingMedia", "Ljava/util/LinkedHashMap;", "Landroid/media/AudioTrack;", "Lkotlin/collections/LinkedHashMap;", "currentMedia", "Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$MediaPlayback;", "getCurrentMedia", "()Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$MediaPlayback;", "activeOutputChannels", "", "getActiveOutputChannels", "()I", "activeInput", "", "getActiveInput", "()Ljava/lang/String;", "manualMusicLayouts", "", "Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$Layout;", "manualApacLayouts", "probing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "activeTracks", "Ljava/util/concurrent/ConcurrentHashMap;", "", "worker", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "requestMusicPlaybackRoute", "Ljava/util/concurrent/Future;", "mediaChannel", "report", "Lkotlin/Function1;", "", "candidates", "deviceMasks", "request", "context", "Landroid/content/Context;", "playing", "track", "source", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "audibleSpeech", "playing$shared", "trackOpened", "trackOpened$shared", "trackClosed", "trackClosed$shared", "reportLines", "DOLBY_MIMES", "", "getDOLBY_MIMES", "()Ljava/util/Set;", "MEDIA_ROUTED_SPEECH_IDLE_MILLIS", "", "Layout", "DolbyDecoder", "AacDecoder", "Snapshot", "MediaPlayback", "ActiveMedia", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class AudioOutputCapabilities {
    private static final long MEDIA_ROUTED_SPEECH_IDLE_MILLIS = 3000;
    private static volatile ActiveMedia activeMedia;
    private static volatile ActiveMedia mediaRoutedSpeech;
    public static final AudioOutputCapabilities INSTANCE = new AudioOutputCapabilities();
    private static volatile Snapshot snapshot = new Snapshot(CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, 8, null);
    private static final LinkedHashMap<AudioTrack, ActiveMedia> playingMedia = new LinkedHashMap<>();
    private static final AtomicBoolean probing = new AtomicBoolean();
    private static final ConcurrentHashMap<AudioTrack, Boolean> activeTracks = new ConcurrentHashMap<>();
    private static final ExecutorService worker = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.shilapi.xcertplay.media.AudioOutputCapabilities$$ExternalSyntheticLambda1
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return AudioOutputCapabilities.worker$lambda$9(runnable);
        }
    });
    private static final Set<String> DOLBY_MIMES = SetsKt.setOf(new String[]{"audio/ac3", "audio/eac3", "audio/eac3-joc"});

    /* JADX INFO: compiled from: AudioOutputCapabilities.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$Layout;", "", "mask", "", "label", "", "<init>", "(ILjava/lang/String;)V", "getMask", "()I", "getLabel", "()Ljava/lang/String;", "channels", "getChannels", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final /* data */ class Layout {
        private final String label;
        private final int mask;

        public static /* synthetic */ Layout copy$default(Layout layout, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = layout.mask;
            }
            if ((i2 & 2) != 0) {
                str = layout.label;
            }
            return layout.copy(i, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getMask() {
            return this.mask;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final Layout copy(int mask, String label) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new Layout(mask, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Layout)) {
                return false;
            }
            Layout layout = (Layout) other;
            return this.mask == layout.mask && Intrinsics.areEqual(this.label, layout.label);
        }

        public int hashCode() {
            return (Integer.hashCode(this.mask) * 31) + this.label.hashCode();
        }

        public String toString() {
            return "Layout(mask=" + this.mask + ", label=" + this.label + ")";
        }

        public Layout(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "label");
            this.mask = i;
            this.label = str;
        }

        public final int getChannels() {
            return Integer.bitCount(this.mask);
        }

        public final String getLabel() {
            return this.label;
        }

        public final int getMask() {
            return this.mask;
        }
    }

    private AudioOutputCapabilities() {
    }

    /* JADX INFO: compiled from: AudioOutputCapabilities.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$DolbyDecoder;", "", "mime", "", "name", "configuredChannels", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getMime", "()Ljava/lang/String;", "getName", "getConfiguredChannels", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final /* data */ class DolbyDecoder {
        private final int configuredChannels;
        private final String mime;
        private final String name;

        public static /* synthetic */ DolbyDecoder copy$default(DolbyDecoder dolbyDecoder, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = dolbyDecoder.mime;
            }
            if ((i2 & 2) != 0) {
                str2 = dolbyDecoder.name;
            }
            if ((i2 & 4) != 0) {
                i = dolbyDecoder.configuredChannels;
            }
            return dolbyDecoder.copy(str, str2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMime() {
            return this.mime;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getConfiguredChannels() {
            return this.configuredChannels;
        }

        public final DolbyDecoder copy(String mime, String name, int configuredChannels) {
            Intrinsics.checkNotNullParameter(mime, "mime");
            Intrinsics.checkNotNullParameter(name, "name");
            return new DolbyDecoder(mime, name, configuredChannels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DolbyDecoder)) {
                return false;
            }
            DolbyDecoder dolbyDecoder = (DolbyDecoder) other;
            return Intrinsics.areEqual(this.mime, dolbyDecoder.mime) && Intrinsics.areEqual(this.name, dolbyDecoder.name) && this.configuredChannels == dolbyDecoder.configuredChannels;
        }

        public int hashCode() {
            return (((this.mime.hashCode() * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.configuredChannels);
        }

        public String toString() {
            return "DolbyDecoder(mime=" + this.mime + ", name=" + this.name + ", configuredChannels=" + this.configuredChannels + ")";
        }

        public DolbyDecoder(String str, String str2, int i) {
            Intrinsics.checkNotNullParameter(str, "mime");
            Intrinsics.checkNotNullParameter(str2, "name");
            this.mime = str;
            this.name = str2;
            this.configuredChannels = i;
        }

        public final int getConfiguredChannels() {
            return this.configuredChannels;
        }

        public final String getMime() {
            return this.mime;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: AudioOutputCapabilities.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$AacDecoder;", "", "name", "", "configuredChannels", "", "<init>", "(Ljava/lang/String;I)V", "getName", "()Ljava/lang/String;", "getConfiguredChannels", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final /* data */ class AacDecoder {
        private final int configuredChannels;
        private final String name;

        public static /* synthetic */ AacDecoder copy$default(AacDecoder aacDecoder, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = aacDecoder.name;
            }
            if ((i2 & 2) != 0) {
                i = aacDecoder.configuredChannels;
            }
            return aacDecoder.copy(str, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getConfiguredChannels() {
            return this.configuredChannels;
        }

        public final AacDecoder copy(String name, int configuredChannels) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new AacDecoder(name, configuredChannels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AacDecoder)) {
                return false;
            }
            AacDecoder aacDecoder = (AacDecoder) other;
            return Intrinsics.areEqual(this.name, aacDecoder.name) && this.configuredChannels == aacDecoder.configuredChannels;
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + Integer.hashCode(this.configuredChannels);
        }

        public String toString() {
            return "AacDecoder(name=" + this.name + ", configuredChannels=" + this.configuredChannels + ")";
        }

        public AacDecoder(String str, int i) {
            Intrinsics.checkNotNullParameter(str, "name");
            this.name = str;
            this.configuredChannels = i;
        }

        public final int getConfiguredChannels() {
            return this.configuredChannels;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: AudioOutputCapabilities.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003JC\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0017HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000e¨\u0006#"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$Snapshot;", "", "layouts", "", "Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$Layout;", "dolby", "Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$DolbyDecoder;", "complete", "", "aac", "Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$AacDecoder;", "<init>", "(Ljava/util/List;Ljava/util/List;ZLjava/util/List;)V", "getLayouts", "()Ljava/util/List;", "getDolby", "getComplete", "()Z", "getAac", "highest", "getHighest", "()Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$Layout;", "multichannelAacChannels", "", "getMultichannelAacChannels", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final /* data */ class Snapshot {
        private final List<AacDecoder> aac;
        private final boolean complete;
        private final List<DolbyDecoder> dolby;
        private final List<Layout> layouts;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, List list, List list2, boolean z, List list3, int i, Object obj) {
            if ((i & 1) != 0) {
                list = snapshot.layouts;
            }
            if ((i & 2) != 0) {
                list2 = snapshot.dolby;
            }
            if ((i & 4) != 0) {
                z = snapshot.complete;
            }
            if ((i & 8) != 0) {
                list3 = snapshot.aac;
            }
            return snapshot.copy(list, list2, z, list3);
        }

        public final List<Layout> component1() {
            return this.layouts;
        }

        public final List<DolbyDecoder> component2() {
            return this.dolby;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getComplete() {
            return this.complete;
        }

        public final List<AacDecoder> component4() {
            return this.aac;
        }

        public final Snapshot copy(List<Layout> layouts, List<DolbyDecoder> dolby, boolean complete, List<AacDecoder> aac) {
            Intrinsics.checkNotNullParameter(layouts, "layouts");
            Intrinsics.checkNotNullParameter(dolby, "dolby");
            Intrinsics.checkNotNullParameter(aac, "aac");
            return new Snapshot(layouts, dolby, complete, aac);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return Intrinsics.areEqual(this.layouts, snapshot.layouts) && Intrinsics.areEqual(this.dolby, snapshot.dolby) && this.complete == snapshot.complete && Intrinsics.areEqual(this.aac, snapshot.aac);
        }

        public int hashCode() {
            return (((((this.layouts.hashCode() * 31) + this.dolby.hashCode()) * 31) + Boolean.hashCode(this.complete)) * 31) + this.aac.hashCode();
        }

        public String toString() {
            return "Snapshot(layouts=" + this.layouts + ", dolby=" + this.dolby + ", complete=" + this.complete + ", aac=" + this.aac + ")";
        }

        public Snapshot(List<Layout> list, List<DolbyDecoder> list2, boolean z, List<AacDecoder> list3) {
            Intrinsics.checkNotNullParameter(list, "layouts");
            Intrinsics.checkNotNullParameter(list2, "dolby");
            Intrinsics.checkNotNullParameter(list3, "aac");
            this.layouts = list;
            this.dolby = list2;
            this.complete = z;
            this.aac = list3;
        }

        public final List<Layout> fpFetchLayouts() {
            return this.layouts;
        }

        public final boolean getComplete() {
            return this.complete;
        }

        public final List<DolbyDecoder> getDolby() {
            return this.dolby;
        }

        public /* synthetic */ Snapshot(List list, List list2, boolean z, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, list2, z, (i & 8) != 0 ? CollectionsKt.emptyList() : list3);
        }

        public final List<AacDecoder> fpFetchAac() {
            return this.aac;
        }

        public final Layout getHighest() {
            return (Layout) CollectionsKt.firstOrNull(this.layouts);
        }

        public final List<Integer> getMultichannelAacChannels() {
            List<AacDecoder> list = this.aac;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((AacDecoder) it.next()).getConfiguredChannels()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                int iIntValue = ((Number) obj).intValue();
                Layout highest = getHighest();
                if (iIntValue <= (highest != null ? highest.getChannels() : 0)) {
                    arrayList2.add(obj);
                }
            }
            return CollectionsKt.sortedDescending(CollectionsKt.distinct(arrayList2));
        }
    }

    public final Snapshot getSnapshot() {
        return snapshot;
    }

    /* JADX INFO: compiled from: AudioOutputCapabilities.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$MediaPlayback;", "", "inputChannels", "", "inputCodec", "Lcom/shilapi/xcertplay/airplay/AudioCodecKind;", "outputChannels", "<init>", "(ILcom/shilapi/xcertplay/airplay/AudioCodecKind;I)V", "getInputChannels", "()I", "getInputCodec", "()Lcom/shilapi/xcertplay/airplay/AudioCodecKind;", "getOutputChannels", "codecLabel", "", "getCodecLabel", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final /* data */ class MediaPlayback {
        private final int inputChannels;
        private final AudioCodecKind inputCodec;
        private final int outputChannels;

        /* JADX INFO: compiled from: AudioOutputCapabilities.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AudioCodecKind.values().length];
                try {
                    iArr[AudioCodecKind.AAC_LC.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AudioCodecKind.LPCM.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AudioCodecKind.OPUS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AudioCodecKind.AC3.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AudioCodecKind.EAC3.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AudioCodecKind.EAC3_JOC.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AudioCodecKind.APAC.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public static /* synthetic */ MediaPlayback copy$default(MediaPlayback mediaPlayback, int i, AudioCodecKind audioCodecKind, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = mediaPlayback.inputChannels;
            }
            if ((i3 & 2) != 0) {
                audioCodecKind = mediaPlayback.inputCodec;
            }
            if ((i3 & 4) != 0) {
                i2 = mediaPlayback.outputChannels;
            }
            return mediaPlayback.copy(i, audioCodecKind, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getInputChannels() {
            return this.inputChannels;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AudioCodecKind getInputCodec() {
            return this.inputCodec;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getOutputChannels() {
            return this.outputChannels;
        }

        public final MediaPlayback copy(int inputChannels, AudioCodecKind inputCodec, int outputChannels) {
            Intrinsics.checkNotNullParameter(inputCodec, "inputCodec");
            return new MediaPlayback(inputChannels, inputCodec, outputChannels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediaPlayback)) {
                return false;
            }
            MediaPlayback mediaPlayback = (MediaPlayback) other;
            return this.inputChannels == mediaPlayback.inputChannels && this.inputCodec == mediaPlayback.inputCodec && this.outputChannels == mediaPlayback.outputChannels;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.inputChannels) * 31) + this.inputCodec.hashCode()) * 31) + Integer.hashCode(this.outputChannels);
        }

        public String toString() {
            return "MediaPlayback(inputChannels=" + this.inputChannels + ", inputCodec=" + this.inputCodec + ", outputChannels=" + this.outputChannels + ")";
        }

        public MediaPlayback(int i, AudioCodecKind audioCodecKind, int i2) {
            Intrinsics.checkNotNullParameter(audioCodecKind, "inputCodec");
            this.inputChannels = i;
            this.inputCodec = audioCodecKind;
            this.outputChannels = i2;
        }

        public final AudioCodecKind fpFetchInCodec() {
            return this.inputCodec;
        }

        public final int getInputChannels() {
            return this.inputChannels;
        }

        public final int getOutputChannels() {
            return this.outputChannels;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final String getCodecLabel() throws NoWhenBranchMatchedException {
            switch (WhenMappings.$EnumSwitchMapping$0[this.inputCodec.ordinal()]) {
                case 1:
                    return "AAC-LC";
                case 2:
                    return "LPCM";
                case 3:
                    return "Opus";
                case 4:
                    return "AC-3";
                case 5:
                    return "E-AC-3";
                case 6:
                    return "E-AC-3 JOC";
                case 7:
                    return "APAC";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* JADX INFO: compiled from: AudioOutputCapabilities.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$ActiveMedia;", "", "track", "Landroid/media/AudioTrack;", "playback", "Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$MediaPlayback;", "audibleAt", "", "<init>", "(Landroid/media/AudioTrack;Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$MediaPlayback;J)V", "getTrack", "()Landroid/media/AudioTrack;", "getPlayback", "()Lcom/shilapi/xcertplay/media/AudioOutputCapabilities$MediaPlayback;", "getAudibleAt", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final /* data */ class ActiveMedia {
        private final long audibleAt;
        private final MediaPlayback playback;
        private final AudioTrack track;

        public static /* synthetic */ ActiveMedia copy$default(ActiveMedia activeMedia, AudioTrack audioTrack, MediaPlayback mediaPlayback, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                audioTrack = activeMedia.track;
            }
            if ((i & 2) != 0) {
                mediaPlayback = activeMedia.playback;
            }
            if ((i & 4) != 0) {
                j = activeMedia.audibleAt;
            }
            return activeMedia.copy(audioTrack, mediaPlayback, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AudioTrack getTrack() {
            return this.track;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MediaPlayback getPlayback() {
            return this.playback;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getAudibleAt() {
            return this.audibleAt;
        }

        public final ActiveMedia copy(AudioTrack track, MediaPlayback playback, long audibleAt) {
            Intrinsics.checkNotNullParameter(track, "track");
            Intrinsics.checkNotNullParameter(playback, "playback");
            return new ActiveMedia(track, playback, audibleAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActiveMedia)) {
                return false;
            }
            ActiveMedia activeMedia = (ActiveMedia) other;
            return Intrinsics.areEqual(this.track, activeMedia.track) && Intrinsics.areEqual(this.playback, activeMedia.playback) && this.audibleAt == activeMedia.audibleAt;
        }

        public int hashCode() {
            return (((this.track.hashCode() * 31) + this.playback.hashCode()) * 31) + Long.hashCode(this.audibleAt);
        }

        public String toString() {
            return "ActiveMedia(track=" + this.track + ", playback=" + this.playback + ", audibleAt=" + this.audibleAt + ")";
        }

        public ActiveMedia(AudioTrack audioTrack, MediaPlayback mediaPlayback, long j) {
            Intrinsics.checkNotNullParameter(audioTrack, "track");
            Intrinsics.checkNotNullParameter(mediaPlayback, "playback");
            this.track = audioTrack;
            this.playback = mediaPlayback;
            this.audibleAt = j;
        }

        public /* synthetic */ ActiveMedia(AudioTrack audioTrack, MediaPlayback mediaPlayback, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(audioTrack, mediaPlayback, (i & 4) != 0 ? 0L : j);
        }

        public final long fpFetchAudibleAt() {
            return this.audibleAt;
        }

        public final MediaPlayback fpFetchPlayback() {
            return this.playback;
        }

        public final AudioTrack getTrack() {
            return this.track;
        }
    }

    public final MediaPlayback getCurrentMedia() {
        MediaPlayback mediaPlaybackFpFetchPlayback;
        ActiveMedia activeMedia2 = activeMedia;
        if (activeMedia2 != null && (mediaPlaybackFpFetchPlayback = activeMedia2.fpFetchPlayback()) != null) {
            return mediaPlaybackFpFetchPlayback;
        }
        ActiveMedia activeMedia3 = mediaRoutedSpeech;
        if (activeMedia3 != null) {
            if (SystemClock.elapsedRealtime() - activeMedia3.fpFetchAudibleAt() >= 3000) {
                activeMedia3 = null;
            }
            if (activeMedia3 != null) {
                return activeMedia3.fpFetchPlayback();
            }
        }
        return null;
    }

    public final int fpFetchLiveOutChannels() {
        MediaPlayback currentMedia = getCurrentMedia();
        if (currentMedia != null) {
            return currentMedia.getOutputChannels();
        }
        return 0;
    }

    public final String fpFetchLiveIn() {
        AudioCodecKind audioCodecKindFpFetchInCodec;
        String strName;
        MediaPlayback currentMedia = getCurrentMedia();
        return (currentMedia == null || (audioCodecKindFpFetchInCodec = currentMedia.fpFetchInCodec()) == null || (strName = audioCodecKindFpFetchInCodec.name()) == null) ? "none" : strName;
    }

    public final List<Layout> manualMusicLayouts() {
        Object obj;
        AudioDeviceInfo routedDevice;
        int[] channelMasks;
        ActiveMedia activeMedia2 = activeMedia;
        ArrayList arrayListEmptyList = null;
        AudioTrack track = activeMedia2 != null ? activeMedia2.getTrack() : null;
        try {
            Result.Companion companion = Result.Companion;
            AudioOutputCapabilities audioOutputCapabilities = this;
            if (track != null && (routedDevice = track.getRoutedDevice()) != null && (channelMasks = routedDevice.getChannelMasks()) != null) {
                ArrayList arrayList = new ArrayList();
                for (int i : channelMasks) {
                    if (AudioOutputCapabilitiesKt.fpVerifyTrackOutMask(i)) {
                        arrayList.add(Integer.valueOf(i));
                    }
                }
                arrayListEmptyList = arrayList;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            obj = Result.constructor-impl(arrayListEmptyList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        List list = (List) obj;
        List<Layout> listFpFetchLayouts = snapshot.fpFetchLayouts();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listFpFetchLayouts) {
            if (AudioOutputCapabilitiesKt.fpVerifyTrackOutMask(((Layout) obj2).getMask())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = arrayList2;
        List list2 = list;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            arrayList4.add(new Layout(iIntValue, MusicSurroundLayout.INSTANCE.fpOpFromMask(iIntValue).getLabel()));
        }
        List listPlus = CollectionsKt.plus(CollectionsKt.plus(arrayList3, arrayList4), new Layout(12, "stereo"));
        HashSet hashSet = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : listPlus) {
            if (hashSet.add(Integer.valueOf(((Layout) obj3).getMask()))) {
                arrayList5.add(obj3);
            }
        }
        return CollectionsKt.sortedWith(arrayList5, new Comparator() { // from class: com.shilapi.xcertplay.media.AudioOutputCapabilities$manualMusicLayouts$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((AudioOutputCapabilities.Layout) t2).getChannels()), Integer.valueOf(((AudioOutputCapabilities.Layout) t).getChannels()));
            }
        });
    }

    public final List<Layout> manualApacLayouts() {
        List<Layout> listManualMusicLayouts = manualMusicLayouts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listManualMusicLayouts) {
            if (!AudioOutputCapabilitiesKt.fpCustomApacFormats(((Layout) obj).getMask()).isEmpty()) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (hashSet.add(Integer.valueOf(((Layout) obj2).getChannels()))) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread worker$lambda$9(Runnable runnable) {
        Thread thread = new Thread(runnable, "zcplay-audio-capabilities");
        thread.setDaemon(true);
        return thread;
    }

    public final Future<Integer> requestMusicPlaybackRoute(final int mediaChannel, final Function1<? super String, Unit> report) {
        Intrinsics.checkNotNullParameter(report, "report");
        Future<Integer> futureSubmit = worker.submit(new Callable() { // from class: com.shilapi.xcertplay.media.AudioOutputCapabilities$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AudioOutputCapabilities.requestMusicPlaybackRoute$lambda$12(report, mediaChannel);
            }
        });
        Intrinsics.checkNotNullExpressionValue(futureSubmit, "submit(...)");
        return futureSubmit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer requestMusicPlaybackRoute$lambda$12(Function1 function1, int i) throws Throwable {
        AudioTrack track;
        Object obj;
        MediaBusLayouts mediaBusLayouts = new MediaBusLayouts();
        ActiveMedia activeMedia2 = activeMedia;
        Object obj2 = null;
        if (activeMedia2 != null && (track = activeMedia2.getTrack()) != null) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(MediaBusLayouts.observe$default(mediaBusLayouts, track, false, 2, null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            obj2 = (String) (Result.isFailure-impl(obj) ? null : obj);
        }
        if (obj2 != null) {
            function1.invoke(obj2);
        }
        if (mediaBusLayouts.fpFetchChLimit() == null && activeTracks.isEmpty()) {
            AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
            Intrinsics.checkNotNull(audioAttributesBuild);
            String strPrime = mediaBusLayouts.prime(48000, i, audioAttributesBuild);
            if (strPrime != null) {
                function1.invoke(strPrime);
            }
        }
        return mediaBusLayouts.fpFetchChLimit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List candidates$default(AudioOutputCapabilities audioOutputCapabilities, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        return audioOutputCapabilities.candidates(list);
    }

    public final List<Layout> candidates(List<Integer> deviceMasks) {
        Object obj;
        Intrinsics.checkNotNullParameter(deviceMasks, "deviceMasks");
        Field[] fields = AudioFormat.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields, "getFields(...)");
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            String name = field.getName();
            Intrinsics.checkNotNull(name);
            Layout layout = null;
            if (StringsKt.startsWith$default(name, "CHANNEL_OUT_", false, 2, (Object) null)) {
                String str = name;
                if (!StringsKt.contains$default(str, "HAPTIC", false, 2, (Object) null) && !StringsKt.contains$default(str, "ALL", false, 2, (Object) null) && !StringsKt.contains$default(str, "DEFAULT", false, 2, (Object) null) && !Intrinsics.areEqual(name, "CHANNEL_OUT_7POINT1") && Intrinsics.areEqual(field.getType(), Integer.TYPE)) {
                    try {
                        Result.Companion companion = Result.Companion;
                        obj = Result.constructor-impl(Integer.valueOf(field.getInt(null)));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    Integer num = (Integer) obj;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        if (Integer.bitCount(iIntValue) >= 2 || Intrinsics.areEqual(name, "CHANNEL_OUT_MONO")) {
                            String lowerCase = StringsKt.replace$default(StringsKt.removePrefix(name, "CHANNEL_OUT_"), "POINT", ".", false, 4, (Object) null).toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            layout = new Layout(iIntValue, lowerCase);
                        }
                    }
                }
            }
            if (layout != null) {
                arrayList.add(layout);
            }
        }
        List listPlus = CollectionsKt.plus(arrayList, CollectionsKt.listOf(new Layout[]{new Layout(205215996, "9.1.6"), new Layout(202070268, "9.1.4"), new Layout(743676, "7.1.4"), new Layout(3152124, "7.1.2"), new Layout(737532, "5.1.4"), new Layout(6396, "7.1"), new Layout(3145980, "5.1.2"), new Layout(252, "5.1"), new Layout(12, "stereo"), new Layout(4, "mono")}));
        List<Integer> list = deviceMasks;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            arrayList2.add(new Layout(iIntValue2, Integer.bitCount(iIntValue2) + "ch"));
        }
        List listPlus2 = CollectionsKt.plus(listPlus, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listPlus2) {
            Layout layout2 = (Layout) obj2;
            if (layout2.getMask() > 0 && (layout2.getMask() & 3) == 0 && (layout2.getChannels() > 1 || layout2.getMask() == 4)) {
                arrayList3.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (hashSet.add(Integer.valueOf(((Layout) obj3).getMask()))) {
                arrayList4.add(obj3);
            }
        }
        return CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.shilapi.xcertplay.media.AudioOutputCapabilities$candidates$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((AudioOutputCapabilities.Layout) t2).getChannels()), Integer.valueOf(((AudioOutputCapabilities.Layout) t).getChannels()));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void request$default(AudioOutputCapabilities audioOutputCapabilities, Context context, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.shilapi.xcertplay.media.AudioOutputCapabilities$$ExternalSyntheticLambda2
                public final Object invoke(Object obj2) {
                    return AudioOutputCapabilities.request$lambda$20((String) obj2);
                }
            };
        }
        audioOutputCapabilities.request(context, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$20(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    public final void request(Context context, final Function1<? super String, Unit> report) {
        String label;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(report, "report");
        if (snapshot.getComplete()) {
            Layout highest = snapshot.getHighest();
            if (highest == null || (label = highest.getLabel()) == null) {
                label = "none";
            }
            Layout highest2 = snapshot.getHighest();
            report.invoke("Audio capability: cached highestLayout=" + label + " highestChannels=" + (highest2 != null ? highest2.getChannels() : 0));
            for (DolbyDecoder dolbyDecoder : snapshot.getDolby()) {
                report.invoke("Dolby capability: cached decoder=" + dolbyDecoder.getName() + " mime=" + dolbyDecoder.getMime() + " configuredInputChannels=" + dolbyDecoder.getConfiguredChannels());
            }
            for (AacDecoder aacDecoder : snapshot.fpFetchAac()) {
                report.invoke("AAC capability: cached decoder=" + aacDecoder.getName() + " configuredInputChannels=" + aacDecoder.getConfiguredChannels());
            }
            return;
        }
        if (probing.compareAndSet(false, true)) {
            final Context applicationContext = context.getApplicationContext();
            worker.execute(new Runnable() { // from class: com.shilapi.xcertplay.media.AudioOutputCapabilities$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    AudioOutputCapabilities.request$lambda$39(applicationContext, report);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:190:0x050d A[Catch: all -> 0x0518, TryCatch #34 {all -> 0x0518, blocks: (B:188:0x0506, B:190:0x050d, B:192:0x0514), top: B:418:0x0506, outer: #20 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x0513  */
    /* JADX WARN: Code duplicated, block: B:198:0x0529 A[Catch: all -> 0x0534, TryCatch #10 {all -> 0x0534, blocks: (B:196:0x0522, B:198:0x0529, B:200:0x0530), top: B:371:0x0522, outer: #20 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x052f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v30, types: [android.media.MediaCrypto, android.view.Surface] */
    public static final void request$lambda$39(Context context, Function1 function1) {
        Object obj;
        String label;
        Object obj2;
        Iterator it;
        MediaCodec mediaCodecCreateByCodecName;
        Unit unit;
        Unit unit2;
        Unit unit3;
        Unit unit4;
        Unit unit5;
        Unit unit6;
        Iterator it2;
        MediaCodec mediaCodecCreateByCodecName2;
        Unit unit7;
        Unit unit8;
        Unit unit9;
        Unit unit10;
        Unit unit11;
        Unit unit12;
        AudioTrack audioTrackBuild;
        Unit unit13;
        Object objCreateFailure;
        Unit unit14;
        Unit unit15;
        Object obj3;
        AudioDeviceInfo[] devices;
        try {
            Object systemService = context.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            int i = 2;
            try {
                Result.Companion companion = Result.Companion;
                List list = (audioManager == null || (devices = audioManager.getDevices(2)) == null) ? null : ArraysKt.toList(devices);
                if (list == null) {
                    list = CollectionsKt.emptyList();
                }
                obj = Result.constructor-impl(list);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.isFailure-impl(obj)) {
                obj = listEmptyList;
            }
            List<AudioDeviceInfo> list2 = (List) obj;
            ArrayList arrayList = new ArrayList();
            for (AudioDeviceInfo audioDeviceInfo : list2) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    int[] channelMasks = audioDeviceInfo.getChannelMasks();
                    Intrinsics.checkNotNullExpressionValue(channelMasks, "getChannelMasks(...)");
                    obj3 = Result.constructor-impl(ArraysKt.toList(channelMasks));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj3 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                List listEmptyList2 = CollectionsKt.emptyList();
                if (Result.isFailure-impl(obj3)) {
                    obj3 = listEmptyList2;
                }
                CollectionsKt.addAll(arrayList, (Iterable) obj3);
            }
            ArrayList arrayList2 = arrayList;
            for (AudioDeviceInfo audioDeviceInfo2 : list2) {
                try {
                    Result.Companion companion5 = Result.Companion;
                    int id = audioDeviceInfo2.getId();
                    int type = audioDeviceInfo2.getType();
                    int[] channelCounts = audioDeviceInfo2.getChannelCounts();
                    Intrinsics.checkNotNullExpressionValue(channelCounts, "getChannelCounts(...)");
                    String strJoinToString$default = ArraysKt.joinToString$default(channelCounts, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
                    int[] channelMasks2 = audioDeviceInfo2.getChannelMasks();
                    Intrinsics.checkNotNullExpressionValue(channelMasks2, "getChannelMasks(...)");
                    String strJoinToString$default2 = ArraysKt.joinToString$default(channelMasks2, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
                    int[] encodings = audioDeviceInfo2.getEncodings();
                    Intrinsics.checkNotNullExpressionValue(encodings, "getEncodings(...)");
                    String strJoinToString$default3 = ArraysKt.joinToString$default(encodings, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
                    StringBuilder sb = new StringBuilder();
                    try {
                        sb.append("Audio capability: device id=");
                        sb.append(id);
                        sb.append(" type=");
                        sb.append(type);
                        sb.append(" channels=");
                        sb.append(strJoinToString$default);
                        sb.append(" masks=");
                        sb.append(strJoinToString$default2);
                        sb.append(" encodings=");
                        sb.append(strJoinToString$default3);
                        function1.invoke(sb.toString());
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion6 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            Object obj4 = null;
            ArrayList arrayList3 = new ArrayList();
            for (Layout layout : INSTANCE.candidates(arrayList2)) {
                if (!activeTracks.isEmpty()) {
                    function1.invoke("Audio capability: probe deferred during playback");
                    probing.set(false);
                    return;
                }
                try {
                    int minBufferSize = AudioTrack.getMinBufferSize(48000, layout.getMask(), i);
                    if (minBufferSize <= 0) {
                        function1.invoke("Audio capability: rejected layout=" + layout.getLabel() + " channels=" + layout.getChannels() + " minBuffer=" + minBufferSize);
                        try {
                            Result.Companion companion7 = Result.Companion;
                            Result.constructor-impl((Object) null);
                        } catch (Throwable th5) {
                            Result.Companion companion8 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th5));
                        }
                    } else {
                        audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(i).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(i).setSampleRate(48000).setChannelMask(layout.getMask()).build()).setBufferSizeInBytes(Math.max(minBufferSize, (layout.getChannels() * 96000) / 10)).setTransferMode(1).build();
                        try {
                            if (audioTrackBuild.getState() != 1 || audioTrackBuild.getChannelCount() != layout.getChannels()) {
                                throw new IllegalStateException("Check failed.");
                            }
                            arrayList3.add(layout);
                            function1.invoke("Audio capability: accepted layout=" + layout.getLabel() + " channels=" + audioTrackBuild.getChannelCount() + " mask=" + layout.getMask() + " rate=" + audioTrackBuild.getSampleRate());
                            try {
                                Result.Companion companion9 = Result.Companion;
                                if (audioTrackBuild != null) {
                                    audioTrackBuild.release();
                                    unit15 = Unit.INSTANCE;
                                } else {
                                    unit15 = null;
                                }
                                Result.constructor-impl(unit15);
                            } catch (Throwable th6) {
                                Result.Companion companion10 = Result.Companion;
                                objCreateFailure = ResultKt.createFailure(th6);
                                Result.constructor-impl(objCreateFailure);
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            try {
                                function1.invoke("Audio capability: rejected layout=" + layout.getLabel() + " channels=" + layout.getChannels() + " reason=" + th.getClass().getSimpleName());
                                try {
                                    Result.Companion companion11 = Result.Companion;
                                    AudioTrack audioTrack = audioTrackBuild;
                                    if (audioTrackBuild != null) {
                                        audioTrackBuild.release();
                                        unit14 = Unit.INSTANCE;
                                    } else {
                                        unit14 = null;
                                    }
                                    Result.constructor-impl(unit14);
                                } catch (Throwable th8) {
                                    Result.Companion companion12 = Result.Companion;
                                    objCreateFailure = ResultKt.createFailure(th8);
                                    Result.constructor-impl(objCreateFailure);
                                }
                            } catch (Throwable th9) {
                                try {
                                    Result.Companion companion13 = Result.Companion;
                                    AudioTrack audioTrack2 = audioTrackBuild;
                                    if (audioTrackBuild != null) {
                                        audioTrackBuild.release();
                                        unit13 = Unit.INSTANCE;
                                    } else {
                                        unit13 = null;
                                    }
                                    Result.constructor-impl(unit13);
                                    throw th9;
                                } catch (Throwable th10) {
                                    Result.Companion companion14 = Result.Companion;
                                    Result.constructor-impl(ResultKt.createFailure(th10));
                                    throw th9;
                                }
                            }
                        }
                        i = 2;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    audioTrackBuild = null;
                }
                try {
                    function1.invoke("Audio capability: probe failed reason=" + th.getClass().getSimpleName());
                } finally {
                    probing.set(false);
                }
            }
            MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
            Intrinsics.checkNotNullExpressionValue(codecInfos, "getCodecInfos(...)");
            ArrayList arrayList4 = new ArrayList();
            for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                if (!mediaCodecInfo.isEncoder()) {
                    arrayList4.add(mediaCodecInfo);
                }
            }
            ArrayList arrayList5 = arrayList4;
            ArrayList arrayList6 = new ArrayList();
            List listListOf = CollectionsKt.listOf(new Integer[]{8, 6});
            ArrayList arrayList7 = new ArrayList();
            for (Object obj5 : listListOf) {
                int iIntValue = ((Number) obj5).intValue();
                Layout layout2 = (Layout) CollectionsKt.firstOrNull(arrayList3);
                if (iIntValue <= (layout2 != null ? layout2.getChannels() : 0)) {
                    arrayList7.add(obj5);
                }
            }
            Iterator it3 = arrayList7.iterator();
            while (it3.hasNext()) {
                int iIntValue2 = ((Number) it3.next()).intValue();
                ArrayList arrayList8 = new ArrayList();
                for (Object obj6 : arrayList5) {
                    ArrayList arrayList9 = arrayList5;
                    ArrayList arrayList10 = arrayList6;
                    String[] supportedTypes = ((MediaCodecInfo) obj6).getSupportedTypes();
                    Intrinsics.checkNotNullExpressionValue(supportedTypes, "getSupportedTypes(...)");
                    if (ArraysKt.contains(supportedTypes, "audio/mp4a-latm")) {
                        arrayList8.add(obj6);
                    }
                    arrayList5 = arrayList9;
                    arrayList6 = arrayList10;
                }
                ArrayList arrayList11 = arrayList5;
                ArrayList arrayList12 = arrayList6;
                Iterator it4 = arrayList8.iterator();
                while (it4.hasNext()) {
                    MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) it4.next();
                    if (!activeTracks.isEmpty()) {
                        probing.set(false);
                        return;
                    }
                    try {
                        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", 48000, iIntValue2);
                        Intrinsics.checkNotNullExpressionValue(mediaFormatCreateAudioFormat, "createAudioFormat(...)");
                        if (mediaCodecInfo2.getCapabilitiesForType("audio/mp4a-latm").isFormatSupported(mediaFormatCreateAudioFormat)) {
                            mediaFormatCreateAudioFormat.setInteger("is-adts", 1);
                            mediaFormatCreateAudioFormat.setInteger("pcm-encoding", 2);
                            it2 = it4;
                            try {
                                mediaFormatCreateAudioFormat.setByteBuffer("csd-0", ByteBuffer.wrap(MediaCodecSupport.INSTANCE.aacAudioSpecificConfig(48000, iIntValue2)));
                                mediaCodecCreateByCodecName2 = MediaCodec.createByCodecName(mediaCodecInfo2.getName());
                                ?? r11 = obj4;
                                try {
                                    mediaCodecCreateByCodecName2.configure(mediaFormatCreateAudioFormat, (Surface) r11, (MediaCrypto) r11, 0);
                                    mediaCodecCreateByCodecName2.start();
                                    String name = mediaCodecInfo2.getName();
                                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                    arrayList12.add(new AacDecoder(name, iIntValue2));
                                    function1.invoke("AAC capability: configure-start ok decoder=" + mediaCodecInfo2.getName() + " inputChannels=" + iIntValue2 + " rate=48000; not decoded-output-proof");
                                    try {
                                        Result.Companion companion15 = Result.Companion;
                                        if (mediaCodecCreateByCodecName2 != 0) {
                                            mediaCodecCreateByCodecName2.stop();
                                            unit12 = Unit.INSTANCE;
                                        } else {
                                            unit12 = null;
                                        }
                                        Result.constructor-impl(unit12);
                                    } catch (Throwable th12) {
                                        Result.Companion companion16 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th12));
                                    }
                                    try {
                                        Result.Companion companion17 = Result.Companion;
                                        if (mediaCodecCreateByCodecName2 != 0) {
                                            mediaCodecCreateByCodecName2.release();
                                            unit11 = Unit.INSTANCE;
                                        } else {
                                            unit11 = null;
                                        }
                                        Result.constructor-impl(unit11);
                                        break;
                                    } catch (Throwable th13) {
                                        Result.Companion companion18 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th13));
                                        break;
                                    }
                                } catch (Throwable th14) {
                                    th = th14;
                                    try {
                                        function1.invoke("AAC capability: configure-start rejected decoder=" + mediaCodecInfo2.getName() + " channels=" + iIntValue2 + " reason=" + th.getClass().getSimpleName());
                                        try {
                                            Result.Companion companion19 = Result.Companion;
                                            MediaCodec mediaCodec = mediaCodecCreateByCodecName2;
                                            if (mediaCodecCreateByCodecName2 != 0) {
                                                mediaCodecCreateByCodecName2.stop();
                                                unit10 = Unit.INSTANCE;
                                            } else {
                                                unit10 = null;
                                            }
                                            Result.constructor-impl(unit10);
                                        } catch (Throwable th15) {
                                            Result.Companion companion20 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th15));
                                        }
                                        try {
                                            Result.Companion companion21 = Result.Companion;
                                            MediaCodec mediaCodec2 = mediaCodecCreateByCodecName2;
                                            if (mediaCodecCreateByCodecName2 != 0) {
                                                mediaCodecCreateByCodecName2.release();
                                                unit9 = Unit.INSTANCE;
                                            } else {
                                                unit9 = null;
                                            }
                                            Result.constructor-impl(unit9);
                                        } catch (Throwable th16) {
                                            Result.Companion companion22 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th16));
                                        }
                                        it4 = it2;
                                        obj4 = null;
                                    } catch (Throwable th17) {
                                        try {
                                            Result.Companion companion23 = Result.Companion;
                                            MediaCodec mediaCodec3 = mediaCodecCreateByCodecName2;
                                            if (mediaCodecCreateByCodecName2 != 0) {
                                                mediaCodecCreateByCodecName2.stop();
                                                unit8 = Unit.INSTANCE;
                                            } else {
                                                unit8 = null;
                                            }
                                            Result.constructor-impl(unit8);
                                        } catch (Throwable th18) {
                                            Result.Companion companion24 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th18));
                                        }
                                        try {
                                            Result.Companion companion25 = Result.Companion;
                                            MediaCodec mediaCodec4 = mediaCodecCreateByCodecName2;
                                            if (mediaCodecCreateByCodecName2 != 0) {
                                                mediaCodecCreateByCodecName2.release();
                                                unit7 = Unit.INSTANCE;
                                            } else {
                                                unit7 = null;
                                            }
                                            Result.constructor-impl(unit7);
                                            throw th17;
                                        } catch (Throwable th19) {
                                            Result.Companion companion26 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th19));
                                            throw th17;
                                        }
                                    }
                                }
                            } catch (Throwable th20) {
                                th = th20;
                                mediaCodecCreateByCodecName2 = 0;
                                function1.invoke("AAC capability: configure-start rejected decoder=" + mediaCodecInfo2.getName() + " channels=" + iIntValue2 + " reason=" + th.getClass().getSimpleName());
                                Result.Companion companion110 = Result.Companion;
                                MediaCodec mediaCodec5 = mediaCodecCreateByCodecName2;
                                if (mediaCodecCreateByCodecName2 != 0) {
                                    mediaCodecCreateByCodecName2.stop();
                                    unit10 = Unit.INSTANCE;
                                } else {
                                    unit10 = null;
                                }
                                Result.constructor-impl(unit10);
                                Result.Companion companion27 = Result.Companion;
                                MediaCodec mediaCodec6 = mediaCodecCreateByCodecName2;
                                if (mediaCodecCreateByCodecName2 != 0) {
                                    mediaCodecCreateByCodecName2.release();
                                    unit9 = Unit.INSTANCE;
                                } else {
                                    unit9 = null;
                                }
                                Result.constructor-impl(unit9);
                                it4 = it2;
                                obj4 = null;
                            }
                        } else {
                            try {
                                Result.Companion companion28 = Result.Companion;
                                Result.constructor-impl(obj4);
                            } catch (Throwable th21) {
                                Result.Companion companion29 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th21));
                            }
                            try {
                                Result.Companion companion30 = Result.Companion;
                                Result.constructor-impl(obj4);
                            } catch (Throwable th22) {
                                Result.Companion companion31 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th22));
                            }
                        }
                    } catch (Throwable th23) {
                        th = th23;
                        it2 = it4;
                    }
                    function1.invoke("Audio capability: probe failed reason=" + th.getClass().getSimpleName());
                }
                arrayList5 = arrayList11;
                arrayList6 = arrayList12;
                obj4 = null;
            }
            ArrayList arrayList13 = arrayList5;
            ArrayList arrayList14 = arrayList6;
            ArrayList arrayList15 = new ArrayList();
            Iterator it5 = arrayList13.iterator();
            while (it5.hasNext()) {
                MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) it5.next();
                String[] supportedTypes2 = mediaCodecInfo3.getSupportedTypes();
                Intrinsics.checkNotNullExpressionValue(supportedTypes2, "getSupportedTypes(...)");
                String[] strArr = supportedTypes2;
                ArrayList arrayList16 = new ArrayList();
                int length = strArr.length;
                int i2 = 0;
                while (i2 < length) {
                    ArrayList arrayList17 = arrayList15;
                    String str = strArr[i2];
                    Iterator it6 = it5;
                    ArrayList arrayList18 = arrayList3;
                    if (DOLBY_MIMES.contains(str)) {
                        arrayList16.add(str);
                    }
                    i2++;
                    arrayList15 = arrayList17;
                    it5 = it6;
                    arrayList3 = arrayList18;
                }
                ArrayList arrayList19 = arrayList15;
                Iterator it7 = it5;
                ArrayList arrayList20 = arrayList3;
                Iterator it8 = arrayList16.iterator();
                while (it8.hasNext()) {
                    String str2 = (String) it8.next();
                    try {
                        Result.Companion companion32 = Result.Companion;
                        obj2 = Result.constructor-impl(mediaCodecInfo3.getCapabilitiesForType(str2).getAudioCapabilities());
                    } catch (Throwable th24) {
                        Result.Companion companion33 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th24));
                    }
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    MediaCodecInfo.AudioCapabilities audioCapabilities = (MediaCodecInfo.AudioCapabilities) obj2;
                    if (audioCapabilities != null) {
                        int maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
                        String name2 = mediaCodecInfo3.getName();
                        Range<Integer>[] supportedSampleRateRanges = audioCapabilities.getSupportedSampleRateRanges();
                        Intrinsics.checkNotNullExpressionValue(supportedSampleRateRanges, "getSupportedSampleRateRanges(...)");
                        function1.invoke("Dolby capability: decoder=" + name2 + " mime=" + str2 + " maxInputChannels=" + maxInputChannelCount + " rates=" + ArraysKt.joinToString$default(supportedSampleRateRanges, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                        ArrayList arrayList21 = arrayList20;
                        ArrayList arrayList22 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList21, 10));
                        Iterator it9 = arrayList21.iterator();
                        while (it9.hasNext()) {
                            arrayList22.add(Integer.valueOf(((Layout) it9.next()).getChannels()));
                        }
                        Iterator it10 = CollectionsKt.sortedDescending(CollectionsKt.distinct(CollectionsKt.plus(arrayList22, Integer.valueOf(maxInputChannelCount)))).iterator();
                        while (it10.hasNext()) {
                            int iIntValue3 = ((Number) it10.next()).intValue();
                            if (!activeTracks.isEmpty()) {
                                probing.set(false);
                                return;
                            }
                            try {
                                MediaFormat mediaFormatCreateAudioFormat2 = MediaFormat.createAudioFormat(str2, 48000, iIntValue3);
                                Intrinsics.checkNotNullExpressionValue(mediaFormatCreateAudioFormat2, "createAudioFormat(...)");
                                if (mediaCodecInfo3.getCapabilitiesForType(str2).isFormatSupported(mediaFormatCreateAudioFormat2)) {
                                    mediaCodecCreateByCodecName = MediaCodec.createByCodecName(mediaCodecInfo3.getName());
                                    it = it8;
                                    try {
                                        mediaCodecCreateByCodecName.configure(mediaFormatCreateAudioFormat2, (Surface) null, (MediaCrypto) null, 0);
                                        mediaCodecCreateByCodecName.start();
                                        Intrinsics.checkNotNull(str2);
                                        String name3 = mediaCodecInfo3.getName();
                                        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                                        arrayList19.add(new DolbyDecoder(str2, name3, iIntValue3));
                                        function1.invoke("Dolby capability: configure-start ok decoder=" + mediaCodecInfo3.getName() + " mime=" + str2 + " inputChannels=" + iIntValue3 + " decodedOutput=not-yet-received");
                                        try {
                                            Result.Companion companion34 = Result.Companion;
                                            if (mediaCodecCreateByCodecName != null) {
                                                mediaCodecCreateByCodecName.stop();
                                                unit6 = Unit.INSTANCE;
                                            } else {
                                                unit6 = null;
                                            }
                                            Result.constructor-impl(unit6);
                                        } catch (Throwable th25) {
                                            Result.Companion companion35 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th25));
                                        }
                                        try {
                                            Result.Companion companion36 = Result.Companion;
                                            if (mediaCodecCreateByCodecName != null) {
                                                mediaCodecCreateByCodecName.release();
                                                unit5 = Unit.INSTANCE;
                                            } else {
                                                unit5 = null;
                                            }
                                            Result.constructor-impl(unit5);
                                        } catch (Throwable th26) {
                                            Result.Companion companion37 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th26));
                                        }
                                        it8 = it;
                                        break;
                                    } catch (Throwable th27) {
                                        th = th27;
                                        try {
                                            String name4 = mediaCodecInfo3.getName();
                                            String simpleName = th.getClass().getSimpleName();
                                            StringBuilder sb2 = new StringBuilder();
                                            MediaCodecInfo mediaCodecInfo4 = mediaCodecInfo3;
                                            sb2.append("Dolby capability: configure-start rejected decoder=");
                                            sb2.append(name4);
                                            sb2.append(" mime=");
                                            sb2.append(str2);
                                            sb2.append(" channels=");
                                            sb2.append(iIntValue3);
                                            sb2.append(" reason=");
                                            sb2.append(simpleName);
                                            function1.invoke(sb2.toString());
                                            try {
                                                Result.Companion companion38 = Result.Companion;
                                                MediaCodec mediaCodec7 = mediaCodecCreateByCodecName;
                                                if (mediaCodecCreateByCodecName != null) {
                                                    mediaCodecCreateByCodecName.stop();
                                                    unit4 = Unit.INSTANCE;
                                                } else {
                                                    unit4 = null;
                                                }
                                                Result.constructor-impl(unit4);
                                            } catch (Throwable th28) {
                                                Result.Companion companion39 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th28));
                                            }
                                            try {
                                                Result.Companion companion40 = Result.Companion;
                                                MediaCodec mediaCodec8 = mediaCodecCreateByCodecName;
                                                if (mediaCodecCreateByCodecName != null) {
                                                    mediaCodecCreateByCodecName.release();
                                                    unit3 = Unit.INSTANCE;
                                                } else {
                                                    unit3 = null;
                                                }
                                                Result.constructor-impl(unit3);
                                            } catch (Throwable th29) {
                                                Result.Companion companion41 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th29));
                                            }
                                            it8 = it;
                                            mediaCodecInfo3 = mediaCodecInfo4;
                                        } catch (Throwable th30) {
                                            try {
                                                Result.Companion companion42 = Result.Companion;
                                                MediaCodec mediaCodec9 = mediaCodecCreateByCodecName;
                                                if (mediaCodecCreateByCodecName != null) {
                                                    mediaCodecCreateByCodecName.stop();
                                                    unit2 = Unit.INSTANCE;
                                                } else {
                                                    unit2 = null;
                                                }
                                                Result.constructor-impl(unit2);
                                            } catch (Throwable th31) {
                                                Result.Companion companion43 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th31));
                                            }
                                            try {
                                                Result.Companion companion44 = Result.Companion;
                                                MediaCodec mediaCodec10 = mediaCodecCreateByCodecName;
                                                if (mediaCodecCreateByCodecName != null) {
                                                    mediaCodecCreateByCodecName.release();
                                                    unit = Unit.INSTANCE;
                                                } else {
                                                    unit = null;
                                                }
                                                Result.constructor-impl(unit);
                                                throw th30;
                                            } catch (Throwable th32) {
                                                Result.Companion companion45 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th32));
                                                throw th30;
                                            }
                                        }
                                    }
                                } else {
                                    try {
                                        Result.Companion companion46 = Result.Companion;
                                        Result.constructor-impl((Object) null);
                                    } catch (Throwable th33) {
                                        Result.Companion companion47 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th33));
                                    }
                                    try {
                                        Result.Companion companion48 = Result.Companion;
                                        Result.constructor-impl((Object) null);
                                    } catch (Throwable th34) {
                                        Result.Companion companion49 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th34));
                                    }
                                }
                            } catch (Throwable th35) {
                                th = th35;
                                it = it8;
                                mediaCodecCreateByCodecName = null;
                            }
                            function1.invoke("Audio capability: probe failed reason=" + th.getClass().getSimpleName());
                        }
                    }
                }
                arrayList15 = arrayList19;
                it5 = it7;
                arrayList3 = arrayList20;
            }
            ArrayList arrayList23 = arrayList15;
            snapshot = new Snapshot(arrayList3, arrayList23, true, arrayList14);
            Layout highest = snapshot.getHighest();
            if (highest == null || (label = highest.getLabel()) == null) {
                label = "none";
            }
            Layout highest2 = snapshot.getHighest();
            function1.invoke("Audio capability: complete highestLayout=" + label + " highestChannels=" + (highest2 != null ? highest2.getChannels() : 0) + " aacInputs=" + snapshot.getMultichannelAacChannels() + " dolbyDecoders=" + arrayList23.size() + "; capability-is-not-playback");
        } catch (Throwable th36) {
            function1.invoke("Audio capability: probe failed reason=" + th36.getClass().getSimpleName());
        }
    }

    public static /* synthetic */ void playing$shared$default(AudioOutputCapabilities audioOutputCapabilities, AudioTrack audioTrack, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        audioOutputCapabilities.playing$shared(audioTrack, audioFormat, z);
    }

    public final synchronized void playing$shared(AudioTrack track, com.shilapi.xcertplay.airplay.AudioFormat source, boolean audibleSpeech) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(source, "source");
        if (activeTracks.containsKey(track)) {
            if (Intrinsics.areEqual(source.getAudioType(), "media")) {
                MediaPlayback mediaPlayback = new MediaPlayback(source.getChannels(), source.getCodec(), track.getChannelCount());
                LinkedHashMap<AudioTrack, ActiveMedia> linkedHashMap = playingMedia;
                ActiveMedia activeMedia2 = linkedHashMap.get(track);
                if (!Intrinsics.areEqual(activeMedia2 != null ? activeMedia2.fpFetchPlayback() : null, mediaPlayback)) {
                    linkedHashMap.put(track, new ActiveMedia(track, mediaPlayback, 0L, 4, null));
                }
                Collection<ActiveMedia> collectionValues = linkedHashMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                activeMedia = (ActiveMedia) CollectionsKt.last(collectionValues);
            } else if (source.getSpeechUsesMediaOutput() && audibleSpeech) {
                mediaRoutedSpeech = new ActiveMedia(track, new MediaPlayback(source.getChannels(), source.getCodec(), track.getChannelCount()), SystemClock.elapsedRealtime());
            }
        }
    }

    public final void trackOpened$shared(AudioTrack track) {
        Intrinsics.checkNotNullParameter(track, "track");
        activeTracks.put(track, true);
    }

    public final synchronized void trackClosed$shared(AudioTrack track) {
        Intrinsics.checkNotNullParameter(track, "track");
        activeTracks.remove(track);
        LinkedHashMap<AudioTrack, ActiveMedia> linkedHashMap = playingMedia;
        linkedHashMap.remove(track);
        ActiveMedia activeMedia2 = activeMedia;
        if ((activeMedia2 != null ? activeMedia2.getTrack() : null) == track) {
            Collection<ActiveMedia> collectionValues = linkedHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            activeMedia = (ActiveMedia) CollectionsKt.lastOrNull(collectionValues);
        }
        ActiveMedia activeMedia3 = mediaRoutedSpeech;
        if ((activeMedia3 != null ? activeMedia3.getTrack() : null) == track) {
            mediaRoutedSpeech = null;
        }
    }

    public final List<String> reportLines() {
        String label;
        AudioCodecKind audioCodecKindFpFetchInCodec;
        Snapshot snapshot2 = snapshot;
        MediaPlayback currentMedia = getCurrentMedia();
        boolean complete = snapshot2.getComplete();
        Layout highest = snapshot2.getHighest();
        int channels = highest != null ? highest.getChannels() : 0;
        Layout highest2 = snapshot2.getHighest();
        if (highest2 == null || (label = highest2.getLabel()) == null) {
            label = "unknown";
        }
        String str = "Audio capabilities: complete=" + complete + " highestChannels=" + channels + " highestLayout=" + label;
        if (currentMedia == null || (audioCodecKindFpFetchInCodec = currentMedia.fpFetchInCodec()) == null) {
            audioCodecKindFpFetchInCodec = "none";
        }
        List listListOf = CollectionsKt.listOf(new String[]{str, "Audio current: input=" + audioCodecKindFpFetchInCodec + " inputChannels=" + (currentMedia != null ? currentMedia.getInputChannels() : 0) + " outputChannels=" + (currentMedia != null ? currentMedia.getOutputChannels() : 0)});
        List<Layout> listFpFetchLayouts = snapshot2.fpFetchLayouts();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFpFetchLayouts, 10));
        for (Layout layout : listFpFetchLayouts) {
            arrayList.add("PCM layout: " + layout.getLabel() + " channels=" + layout.getChannels() + " mask=" + layout.getMask() + " verified=AudioTrack-initialized");
        }
        List listPlus = CollectionsKt.plus(listListOf, arrayList);
        List<DolbyDecoder> dolby = snapshot2.getDolby();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(dolby, 10));
        for (DolbyDecoder dolbyDecoder : dolby) {
            arrayList2.add("Dolby decoder: " + dolbyDecoder.getName() + " mime=" + dolbyDecoder.getMime() + " configuredInputChannels=" + dolbyDecoder.getConfiguredChannels() + " verified=configure-start; not decoded-output-proof");
        }
        List listPlus2 = CollectionsKt.plus(listPlus, arrayList2);
        List<AacDecoder> listFpFetchAac = snapshot2.fpFetchAac();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFpFetchAac, 10));
        for (AacDecoder aacDecoder : listFpFetchAac) {
            arrayList3.add("AAC decoder: " + aacDecoder.getName() + " configuredInputChannels=" + aacDecoder.getConfiguredChannels() + " verified=configure-start; not decoded-output-proof");
        }
        return CollectionsKt.plus(listPlus2, arrayList3);
    }

    public final Set<String> fpFetchMimes() {
        return DOLBY_MIMES;
    }
}
