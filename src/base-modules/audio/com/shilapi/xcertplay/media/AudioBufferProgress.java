package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AudioBufferProgress.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003J\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0003J6\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioBufferProgress;", "", "frameBytes", "", "<init>", "(I)V", "writtenBytes", "", "playedFrames", "lastHead", "written", "", "bytes", "queuedBytes", "rawHead", "shouldRebuffer", "", "isMedia", "playing", "underrunSinceStart", "compressedQueueEmpty", "floorBytes", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class AudioBufferProgress {
    private final int frameBytes;
    private long lastHead;
    private long playedFrames;
    private long writtenBytes;

    public AudioBufferProgress(int i) {
        this.frameBytes = i;
    }

    public final void written(int bytes) {
        this.writtenBytes += (long) bytes;
    }

    public final long fpOpQueuedBytes(int i) {
        long j = ((long) i) & 4294967295L;
        long j2 = this.playedFrames + (4294967295L & (j - this.lastHead));
        this.playedFrames = j2;
        this.lastHead = j;
        return RangesKt.coerceAtLeast(this.writtenBytes - (j2 * ((long) this.frameBytes)), 0L);
    }

    public final boolean fpOpShouldRebuffer(boolean z, boolean z2, boolean z3, boolean z4, int i, long j) {
        return z && z2 && z3 && z4 && fpOpQueuedBytes(i) <= j;
    }
}
