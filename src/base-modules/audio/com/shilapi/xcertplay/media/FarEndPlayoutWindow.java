package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: FarEndPlayoutWindow.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u0000  2\u00020\u0001:\u0001 B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JE\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0003¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0003J\u0006\u0010\u001a\u001a\u00020\rJ \u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0002J\u0010\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/media/FarEndPlayoutWindow;", "", "preGuardNs", "", "acousticTailNs", "<init>", "(JJ)V", "starts", "", "ends", "count", "", "onWrittenPcm", "", "pcm", "", "offset", "length", "channels", "sampleRate", "pendingFrames", "nowNs", "([BIIIILjava/lang/Long;J)V", "isActive", "", "atNs", "reset", "recordWindowLocked", "windowStart", "windowEnd", "pruneExpiredLocked", "referenceNs", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class FarEndPlayoutWindow {
    public static final int ACTIVE_PEAK_THRESHOLD = 2600;
    public static final double ACTIVE_RMS_THRESHOLD = 820.0d;
    private static final long COALESCE_GAP_NS = 40000000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long DEFAULT_ACOUSTIC_TAIL_NS = 250000000;
    public static final long DEFAULT_PRE_GUARD_NS = 20000000;
    private static final long EXPIRED_RETENTION_NS = 500000000;
    private static final long MAX_PLAUSIBLE_QUEUE_SECONDS = 2;
    private static final int MAX_WINDOWS = 16;
    private static final long NANOS_PER_SECOND = 1000000000;
    private final long acousticTailNs;
    private int count;
    private final long[] ends;
    private final long preGuardNs;
    private final long[] starts;

    public FarEndPlayoutWindow() {
        this(0L, 0L, 3, null);
    }

    public FarEndPlayoutWindow(long j, long j2) {
        this.preGuardNs = j;
        this.acousticTailNs = j2;
        this.starts = new long[16];
        this.ends = new long[16];
    }

    public /* synthetic */ FarEndPlayoutWindow(long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 20000000L : j, (i & 2) != 0 ? DEFAULT_ACOUSTIC_TAIL_NS : j2);
    }

    public final synchronized void fpOpOnWrittenPcm(byte[] bArr, int i, int i2, int i3, int i4, Long l, long j) {
        Intrinsics.checkNotNullParameter(bArr, "pcm");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i3, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i4, 8000);
        int i5 = iCoerceAtLeast * 2;
        int iCoerceAtMost = RangesKt.coerceAtMost(i + i2, bArr.length);
        if (i >= 0 && iCoerceAtMost > i) {
            int i6 = (iCoerceAtMost - i) / i5;
            if (i6 <= 0) {
                return;
            }
            double d = 0.0d;
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                int i9 = (i8 * i5) + i;
                int i10 = 0;
                for (int i11 = 0; i11 < iCoerceAtLeast; i11++) {
                    int i12 = (i11 * 2) + i9;
                    i10 += (bArr[i12 + 1] << 8) | (bArr[i12] & 255);
                }
                int i13 = i10 / iCoerceAtLeast;
                int iAbs = Math.abs(i13);
                if (iAbs > i7) {
                    i7 = iAbs;
                }
                double d2 = i13;
                d += d2 * d2;
            }
            if (Math.sqrt(d / ((double) i6)) >= 820.0d || i7 >= 2600) {
                long j2 = iCoerceAtLeast2;
                long j3 = i6;
                long jCoerceIn = RangesKt.coerceIn(l != null ? l.longValue() : i6, j3, MAX_PLAUSIBLE_QUEUE_SECONDS * j2);
                fpCaptureViewportLocked((j + ((RangesKt.coerceAtLeast(jCoerceIn - j3, 0L) * 1000000000) / j2)) - this.preGuardNs, j + ((jCoerceIn * 1000000000) / j2) + this.acousticTailNs, j);
            }
        }
    }

    public final synchronized boolean isActive(long atNs) {
        fpOpPruneExpiredLocked(atNs);
        int i = this.count;
        for (int i2 = 0; i2 < i; i2++) {
            long j = this.starts[i2];
            if (atNs <= this.ends[i2] && j <= atNs) {
                return true;
            }
        }
        return false;
    }

    public final synchronized void reset() {
        this.count = 0;
    }

    private final void fpCaptureViewportLocked(long j, long j2, long j3) {
        fpOpPruneExpiredLocked(j3);
        int i = this.count;
        if (i > 0) {
            int i2 = i - 1;
            if (j <= this.ends[i2] + COALESCE_GAP_NS) {
                long[] jArr = this.starts;
                long j4 = jArr[i2];
                if (j2 >= j4 - COALESCE_GAP_NS) {
                    jArr[i2] = Math.min(j4, j);
                    long[] jArr2 = this.ends;
                    jArr2[i2] = Math.max(jArr2[i2], j2);
                    return;
                }
            }
        }
        if (i == 16) {
            long[] jArr3 = this.starts;
            System.arraycopy(jArr3, 1, jArr3, 0, 15);
            long[] jArr4 = this.ends;
            System.arraycopy(jArr4, 1, jArr4, 0, 15);
            this.count--;
        }
        long[] jArr5 = this.starts;
        int i3 = this.count;
        jArr5[i3] = j;
        this.ends[i3] = j2;
        this.count = i3 + 1;
    }

    private final void fpOpPruneExpiredLocked(long j) {
        long j2 = j - 500000000;
        int i = this.count;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            long[] jArr = this.ends;
            if (jArr[i3] >= j2) {
                if (i2 != i3) {
                    long[] jArr2 = this.starts;
                    jArr2[i2] = jArr2[i3];
                    jArr[i2] = jArr[i3];
                }
                i2++;
            }
        }
        this.count = i2;
    }

    /* JADX INFO: compiled from: FarEndPlayoutWindow.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0017\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/media/FarEndPlayoutWindow$Companion;", "", "<init>", "()V", "MAX_WINDOWS", "", "NANOS_PER_SECOND", "", "MAX_PLAUSIBLE_QUEUE_SECONDS", "COALESCE_GAP_NS", "EXPIRED_RETENTION_NS", "ACTIVE_RMS_THRESHOLD", "", "ACTIVE_PEAK_THRESHOLD", "DEFAULT_PRE_GUARD_NS", "DEFAULT_ACOUSTIC_TAIL_NS", "isSpeechFrame", "", "samples", "", "isSpeechFrame$shared", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isSpeechFrame$shared(short[] samples) {
            Intrinsics.checkNotNullParameter(samples, "samples");
            if (samples.length == 0) {
                return false;
            }
            double d = 0.0d;
            int i = 0;
            for (short s : samples) {
                int iAbs = Math.abs((int) s);
                if (iAbs > i) {
                    i = iAbs;
                }
                double d2 = s;
                d += d2 * d2;
            }
            return Math.sqrt(d / ((double) samples.length)) >= 820.0d || i >= 2600;
        }
    }
}
