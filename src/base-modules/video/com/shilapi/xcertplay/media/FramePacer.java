package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: FramePacer.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/media/FramePacer;", "", "window", "", "percentile", "refreshEvery", "slewPerSecond", "", "resetNanos", "", "maxEarlyNanos", "<init>", "(IIIDJJ)V", "residuals", "Lkotlin/collections/ArrayDeque;", "frames", "candidate", "offset", "lastArrivalNanos", "localTime", "senderNanos", "arrivalNanos", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FramePacer {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long ONE_SECOND = 1000000000;
    private long candidate;
    private int frames;
    private long lastArrivalNanos;
    private final long maxEarlyNanos;
    private long offset;
    private final int percentile;
    private final int refreshEvery;
    private final long resetNanos;
    private final ArrayDeque<Long> residuals;
    private final double slewPerSecond;
    private final int window;

    public FramePacer() {
        this(0, 0, 0, 0.0d, 0L, 0L, 63, null);
    }

    public FramePacer(int i, int i2, int i3, double d, long j, long j2) {
        this.window = i;
        this.percentile = i2;
        this.refreshEvery = i3;
        this.slewPerSecond = d;
        this.resetNanos = j;
        this.maxEarlyNanos = j2;
        this.residuals = new ArrayDeque<>();
        this.offset = Long.MIN_VALUE;
    }

    public /* synthetic */ FramePacer(int i, int i2, int i3, double d, long j, long j2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 240 : i, (i4 & 2) != 0 ? 5 : i2, (i4 & 4) != 0 ? 30 : i3, (i4 & 8) != 0 ? 0.002d : d, (i4 & 16) != 0 ? VideoDecoder.STILL_GAP_NS : j, (i4 & 32) != 0 ? 100000000L : j2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0080  */
    public final long localTime(long senderNanos, long arrivalNanos) {
        this.residuals.addLast(Long.valueOf(arrivalNanos - senderNanos));
        if (this.residuals.size() > this.window) {
            this.residuals.removeFirst();
        }
        int i = this.frames;
        int i2 = this.refreshEvery;
        boolean z = i < i2;
        if (z || i % i2 == 0) {
            long[] longArray = CollectionsKt.toLongArray(this.residuals);
            ArraysKt.sort(longArray);
            this.candidate = longArray[((longArray.length - 1) * this.percentile) / 100];
        }
        this.frames++;
        long j = this.offset;
        if (j == Long.MIN_VALUE || z) {
            this.offset = this.candidate;
        } else {
            long j2 = this.candidate;
            if (j2 - j > this.resetNanos || j - j2 > this.maxEarlyNanos) {
                this.offset = this.candidate;
            } else {
                long jCoerceAtLeast = (long) (RangesKt.coerceAtLeast(arrivalNanos - this.lastArrivalNanos, 0L) * this.slewPerSecond);
                long j3 = this.offset;
                this.offset = j3 + RangesKt.coerceIn(this.candidate - j3, -jCoerceAtLeast, jCoerceAtLeast);
            }
        }
        this.lastArrivalNanos = arrivalNanos;
        long j4 = this.offset + senderNanos;
        long j5 = this.maxEarlyNanos;
        long j6 = j4 - arrivalNanos;
        if (-1000000000 > j6 || j6 > j5) {
            return 0L;
        }
        return j4;
    }

    /* JADX INFO: compiled from: FramePacer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/media/FramePacer$Companion;", "", "<init>", "()V", "ONE_SECOND", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
