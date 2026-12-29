package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MicrophoneFramePacer.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/media/MicrophoneFramePacer;", "", "frameMillis", "", "<init>", "(I)V", "frameNanos", "", "next", "Ljava/lang/Long;", "delayNanos", "now", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class MicrophoneFramePacer {
    private final long frameNanos;
    private Long next;

    public MicrophoneFramePacer(int i) {
        this.frameNanos = ((long) RangesKt.coerceAtLeast(i, 1)) * 1000000;
    }

    public final long fpWaitNanos(long j) {
        Long l = this.next;
        long jLongValue = l != null ? l.longValue() : j;
        this.next = Long.valueOf(Math.max(jLongValue, j) + this.frameNanos);
        return RangesKt.coerceIn(jLongValue - j, 0L, this.frameNanos);
    }
}
