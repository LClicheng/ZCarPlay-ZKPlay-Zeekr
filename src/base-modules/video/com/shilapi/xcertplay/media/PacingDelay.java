package com.shilapi.xcertplay.media;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PacingDelay.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0016\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0003R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/media/PacingDelay;", "", "initialNanos", "", "minNanos", "maxNanos", "window", "", "percentile", "refreshEvery", "marginNanos", "risePerFrame", "fallPerFrame", "<init>", "(JJJIIIJJJ)V", "needs", "", "count", "next", "frames", "value", "nanos", "getNanos", "()J", "goal", "onFrame", "", "neededNanos", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PacingDelay {
    private int count;
    private final long fallPerFrame;
    private int frames;
    private long goal;
    private final long marginNanos;
    private final long maxNanos;
    private final long minNanos;
    private long nanos;
    private final long[] needs;
    private int next;
    private final int percentile;
    private final int refreshEvery;
    private final long risePerFrame;
    private final int window;

    public PacingDelay(long j, long j2, long j3, int i, int i2, int i3, long j4, long j5, long j6) {
        this.minNanos = j2;
        this.maxNanos = j3;
        this.window = i;
        this.percentile = i2;
        this.refreshEvery = i3;
        this.marginNanos = j4;
        this.risePerFrame = j5;
        this.fallPerFrame = j6;
        this.needs = new long[i];
        long jCoerceIn = RangesKt.coerceIn(j, j2, j3);
        this.nanos = jCoerceIn;
        this.goal = jCoerceIn;
    }

    public /* synthetic */ PacingDelay(long j, long j2, long j3, int i, int i2, int i3, long j4, long j5, long j6, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i4 & 2) != 0 ? 30000000L : j2, (i4 & 4) != 0 ? 200000000L : j3, (i4 & 8) != 0 ? 120 : i, (i4 & 16) != 0 ? 90 : i2, (i4 & 32) != 0 ? 15 : i3, (i4 & 64) != 0 ? 20000000L : j4, (i4 & 128) != 0 ? 1000000L : j5, (i4 & 256) != 0 ? 500000L : j6);
    }

    public final long getNanos() {
        return this.nanos;
    }

    public final void onFrame(long neededNanos) {
        this.needs[this.next] = RangesKt.coerceIn(neededNanos, 0L, this.maxNanos);
        int i = this.next + 1;
        int i2 = this.window;
        this.next = i % i2;
        int i3 = this.count;
        if (i3 < i2) {
            this.count = i3 + 1;
        }
        int i4 = this.frames + 1;
        this.frames = i4;
        if (i4 % this.refreshEvery == 0) {
            long[] jArrCopyOf = Arrays.copyOf(this.needs, this.count);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            ArraysKt.sort(jArrCopyOf);
            this.goal = RangesKt.coerceIn(jArrCopyOf[((this.count - 1) * this.percentile) / 100] + this.marginNanos, this.minNanos, this.maxNanos);
        }
        long j = this.nanos;
        this.nanos = j + RangesKt.coerceIn(this.goal - j, -this.fallPerFrame, this.risePerFrame);
    }
}
