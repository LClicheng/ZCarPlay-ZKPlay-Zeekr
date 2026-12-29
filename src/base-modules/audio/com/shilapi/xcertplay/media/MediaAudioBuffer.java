package com.shilapi.xcertplay.media;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MediaAudioBuffer.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J.\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005J\u001e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/shilapi/xcertplay/media/MediaAudioBuffer;", "", "<init>", "()V", "DEFAULT_MILLIS", "", "MOST_STABLE_MILLIS", "wirelessPresets", "", "getWirelessPresets", "()Ljava/util/List;", "wiredPresets", "getWiredPresets", "presets", "getPresets", "HEADROOM_MILLIS", "MIN_TRACK_BUFFER_BYTES", "MIN_START_BUFFER_BYTES", "sanitize", "millis", "sanitizeWireless", "sanitizeWired", "plan", "Lcom/shilapi/xcertplay/media/MediaAudioBuffer$Plan;", "isMedia", "", "sampleRate", "channels", "minBufferBytes", "mediaMillis", "startBytesFor", "plannedStartBytes", "actualCapacityBytes", "writeChunkBytes", "Plan", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class MediaAudioBuffer {
    public static final int DEFAULT_MILLIS = 300;
    private static final int HEADROOM_MILLIS = 200;
    public static final MediaAudioBuffer INSTANCE = new MediaAudioBuffer();
    private static final int MIN_START_BUFFER_BYTES = 4096;
    private static final int MIN_TRACK_BUFFER_BYTES = 16384;
    public static final int MOST_STABLE_MILLIS = 1000;
    private static final List<Integer> presets;
    private static final List<Integer> wiredPresets;
    private static final List<Integer> wirelessPresets;

    private MediaAudioBuffer() {
    }

    static {
        List<Integer> listListOf = CollectionsKt.listOf(new Integer[]{300, 500, Integer.valueOf(MOST_STABLE_MILLIS)});
        wirelessPresets = listListOf;
        List<Integer> listPlus = CollectionsKt.plus(CollectionsKt.listOf(new Integer[]{50, 100, 150, Integer.valueOf(HEADROOM_MILLIS)}), RangesKt.step(new IntRange(300, MOST_STABLE_MILLIS), 100));
        wiredPresets = listPlus;
        presets = CollectionsKt.sorted(CollectionsKt.distinct(CollectionsKt.plus(listPlus, listListOf)));
    }

    public final List<Integer> getWirelessPresets() {
        return wirelessPresets;
    }

    public final List<Integer> getWiredPresets() {
        return wiredPresets;
    }

    public final List<Integer> fpFetchPresets() {
        return presets;
    }

    public final int sanitize(int millis) {
        Integer numValueOf = Integer.valueOf(millis);
        if (!presets.contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 300;
    }

    public final int sanitizeWireless(int millis) {
        Integer numValueOf = Integer.valueOf(millis);
        if (!wirelessPresets.contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 300;
    }

    public final int sanitizeWired(int millis) {
        Integer numValueOf = Integer.valueOf(millis);
        if (!wiredPresets.contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 300;
    }

    /* JADX INFO: compiled from: MediaAudioBuffer.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/media/MediaAudioBuffer$Plan;", "", "trackBufferBytes", "", "startBytes", "<init>", "(II)V", "getTrackBufferBytes", "()I", "getStartBytes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final /* data */ class Plan {
        private final int startBytes;
        private final int trackBufferBytes;

        public static /* synthetic */ Plan copy$default(Plan plan, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = plan.trackBufferBytes;
            }
            if ((i3 & 2) != 0) {
                i2 = plan.startBytes;
            }
            return plan.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTrackBufferBytes() {
            return this.trackBufferBytes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStartBytes() {
            return this.startBytes;
        }

        public final Plan copy(int trackBufferBytes, int startBytes) {
            return new Plan(trackBufferBytes, startBytes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Plan)) {
                return false;
            }
            Plan plan = (Plan) other;
            return this.trackBufferBytes == plan.trackBufferBytes && this.startBytes == plan.startBytes;
        }

        public int hashCode() {
            return (Integer.hashCode(this.trackBufferBytes) * 31) + Integer.hashCode(this.startBytes);
        }

        public String toString() {
            return "Plan(trackBufferBytes=" + this.trackBufferBytes + ", startBytes=" + this.startBytes + ")";
        }

        public Plan(int i, int i2) {
            this.trackBufferBytes = i;
            this.startBytes = i2;
        }

        public final int fpFetchLaunchBytes() {
            return this.startBytes;
        }

        public final int fpFetchTrackRingBytes() {
            return this.trackBufferBytes;
        }
    }

    public final Plan plan(boolean isMedia, int sampleRate, int channels, int minBufferBytes, int mediaMillis) {
        Plan plan = new Plan(Math.max(minBufferBytes * 4, MIN_TRACK_BUFFER_BYTES), Math.max(minBufferBytes, 4096));
        if (!isMedia) {
            return plan;
        }
        long jCoerceAtLeast = ((long) sampleRate) * ((long) RangesKt.coerceAtLeast(channels, 1)) * ((long) 2);
        long jSanitize = ((long) sanitize(mediaMillis)) * jCoerceAtLeast;
        long j = MOST_STABLE_MILLIS;
        return new Plan(Math.max((int) ((jCoerceAtLeast * ((long) (sanitize(mediaMillis) + HEADROOM_MILLIS))) / j), plan.fpFetchTrackRingBytes()), Math.max((int) (jSanitize / j), plan.fpFetchLaunchBytes()));
    }

    public final int fpLaunchBytesFor(int i, int i2, int i3) {
        return i2 <= 0 ? i : RangesKt.coerceAtLeast(Math.min(i, i2 - i3), i3);
    }
}
