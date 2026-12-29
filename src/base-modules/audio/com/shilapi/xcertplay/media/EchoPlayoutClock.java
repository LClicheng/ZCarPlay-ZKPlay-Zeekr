package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: EchoPlayoutClock.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/media/EchoPlayoutClock;", "", "sampleRate", "", "<init>", "(I)V", "value", "", "hardwareTimestampUsed", "getHardwareTimestampUsed", "()Z", "pendingFrames", "", "written", "playbackHead", "nowNs", "timestampFrame", "timestampNs", "(JJJLjava/lang/Long;Ljava/lang/Long;)J", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class EchoPlayoutClock {
    private boolean hardwareTimestampUsed;
    private final int sampleRate;

    public EchoPlayoutClock(int i) {
        this.sampleRate = i;
    }

    /* JADX INFO: renamed from: fpFetchHardwareTimestampUsed, reason: from getter */
    public final boolean getHardwareTimestampUsed() {
        return this.hardwareTimestampUsed;
    }

    public static /* synthetic */ long pendingFrames$default(EchoPlayoutClock echoPlayoutClock, long j, long j2, long j3, Long l, Long l2, int i, Object obj) {
        if ((i & 8) != 0) {
            l = null;
        }
        if ((i & 16) != 0) {
            l2 = null;
        }
        return echoPlayoutClock.fpQueuedFrames(j, j2, j3, l, l2);
    }

    public final long fpQueuedFrames(long j, long j2, long j3, Long l, Long l2) {
        Long lValueOf = null;
        Long lValueOf2 = l2 != null ? Long.valueOf(j3 - l2.longValue()) : null;
        if (this.sampleRate > 0 && l != null && l.longValue() >= 0 && l2 != null && l2.longValue() > 0 && lValueOf2 != null && new LongRange(-500000000L, 1000000000L).contains(lValueOf2.longValue())) {
            lValueOf = Long.valueOf(l.longValue() + ((lValueOf2.longValue() * ((long) this.sampleRate)) / 1000000000));
        }
        boolean z = lValueOf != null && new LongRange(0L, ((long) (this.sampleRate / 2)) + j).contains(lValueOf.longValue());
        this.hardwareTimestampUsed = z;
        if (z) {
            if (lValueOf == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            j2 = lValueOf.longValue();
        }
        return RangesKt.coerceAtLeast(j - RangesKt.coerceIn(j2, 0L, j), 0L);
    }
}
