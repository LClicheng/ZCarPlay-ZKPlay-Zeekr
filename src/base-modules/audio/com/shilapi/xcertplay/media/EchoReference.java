package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: EchoReference.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000e\b\u0000\u0018\u0000 &2\u00020\u0001:\u0001&B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J=\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0002\u0010\u001fJ\u0006\u0010 \u001a\u00020\u0017J\u0016\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\fJ\u0010\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\fH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/media/EchoReference;", "", "sampleRate", "", "capacityMillis", "<init>", "(II)V", "getSampleRate", "()I", "ring", "", "written", "", "anchorSample", "anchorNs", "cursor", "settled", "", "errors", "", "errorAt", "errorCount", "append", "", "pcm", "", "offset", "length", "channels", "pendingFrames", "nowNs", "([BIIILjava/lang/Long;J)V", "reset", "read", "out", "endNs", "steer", "estimate", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class EchoReference {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int ERROR_WINDOW = 10;

    @Deprecated
    public static final long NOT_PLAYING = Long.MIN_VALUE;

    @Deprecated
    public static final int RESYNC_MILLIS = 20;

    @Deprecated
    public static final int SLEW_MILLIS = 5;
    private long anchorNs;
    private long anchorSample;
    private long cursor;
    private int errorAt;
    private int errorCount;
    private final long[] errors;
    private final short[] ring;
    private final int sampleRate;
    private boolean settled;
    private long written;

    public EchoReference(int i, int i2) {
        this.sampleRate = i;
        this.ring = new short[(i * i2) / MediaAudioBuffer.MOST_STABLE_MILLIS];
        this.anchorSample = Long.MIN_VALUE;
        this.cursor = Long.MIN_VALUE;
        this.errors = new long[10];
    }

    public /* synthetic */ EchoReference(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? 2000 : i2);
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final synchronized void append(byte[] pcm, int offset, int length, int channels, Long pendingFrames, long nowNs) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        int i = channels * 2;
        int i2 = length / i;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = (i3 * i) + offset;
            int i5 = 0;
            for (int i6 = 0; i6 < channels; i6++) {
                int i7 = (i6 * 2) + i4;
                i5 += (pcm[i7] & 255) | (pcm[i7 + 1] << 8);
            }
            short[] sArr = this.ring;
            long j = this.written;
            sArr[(int) (j % ((long) sArr.length))] = (short) (i5 / channels);
            this.written = j + 1;
        }
        if (pendingFrames == null) {
            this.anchorSample = Long.MIN_VALUE;
        } else {
            this.anchorSample = this.written - RangesKt.coerceIn(pendingFrames.longValue(), 0L, this.written);
            this.anchorNs = nowNs;
        }
    }

    public final synchronized void reset() {
        this.written = 0L;
        this.anchorSample = Long.MIN_VALUE;
        this.cursor = Long.MIN_VALUE;
    }

    public final synchronized boolean read(short[] out, long endNs) {
        boolean z;
        short s;
        Intrinsics.checkNotNullParameter(out, "out");
        long j = this.anchorSample;
        if (j == Long.MIN_VALUE) {
            this.cursor = Long.MIN_VALUE;
            ArraysKt.fill$default(out, (short) 0, 0, 0, 6, (Object) null);
            return false;
        }
        long jFpOpSteer = fpOpSteer((j + Math.floorDiv((endNs - this.anchorNs) * ((long) this.sampleRate), 1000000000L)) - ((long) out.length));
        this.cursor = ((long) out.length) + jFpOpSteer;
        long jMax = Math.max(0L, this.written - ((long) this.ring.length));
        int length = out.length;
        int i = 0;
        boolean z2 = false;
        while (i < length) {
            long j2 = ((long) i) + jFpOpSteer;
            if (jMax > j2 || j2 >= this.written) {
                z = z2;
                s = 0;
            } else {
                short[] sArr = this.ring;
                s = sArr[(int) (j2 % ((long) sArr.length))];
                z = true;
            }
            out[i] = s;
            i++;
            z2 = z;
        }
        return z2;
    }

    private final long fpOpSteer(long j) {
        long j2 = this.cursor;
        if (j2 == Long.MIN_VALUE) {
            this.cursor = j;
            this.settled = false;
            this.errorCount = 0;
            return j;
        }
        long[] jArr = this.errors;
        int i = this.errorAt;
        jArr[i] = j - j2;
        this.errorAt = (i + 1) % jArr.length;
        int i2 = this.errorCount;
        if (i2 < jArr.length) {
            this.errorCount = i2 + 1;
        }
        if (this.errorCount == jArr.length) {
            long jSum = ArraysKt.sum(jArr) / ((long) this.errors.length);
            if (Math.abs(jSum) > ((long) (this.sampleRate * 20)) / 1000) {
                this.cursor = j;
                this.settled = false;
                this.errorCount = 0;
            } else if (!this.settled) {
                this.cursor += jSum;
                this.settled = true;
                this.errorCount = 0;
            } else if (Math.abs(jSum) > ((long) (this.sampleRate * 5)) / 1000) {
                this.cursor += (long) MathKt.getSign(jSum);
            }
        }
        return this.cursor;
    }

    /* JADX INFO: compiled from: EchoReference.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/media/EchoReference$Companion;", "", "<init>", "()V", "NOT_PLAYING", "", "ERROR_WINDOW", "", "SLEW_MILLIS", "RESYNC_MILLIS", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
