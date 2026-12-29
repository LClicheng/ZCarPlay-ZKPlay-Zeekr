package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PcmSignalMeter.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/media/PcmSignalMeter;", "", "<init>", "()V", "peak", "", "squareSum", "", "samples", "", "nonzero", "append", "data", "", "offset", "length", "drainSummary", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class PcmSignalMeter {
    private long nonzero;
    private int peak;
    private long samples;
    private double squareSum;

    public final int append(byte[] data, int offset, int length) {
        Intrinsics.checkNotNullParameter(data, "data");
        int i = (length + offset) - 1;
        int iMax = 0;
        while (offset < i) {
            int i2 = (data[offset] & 255) | (data[offset + 1] << 8);
            iMax = Math.max(iMax, Math.abs(i2));
            double d = i2;
            this.squareSum += d * d;
            if (i2 != 0) {
                this.nonzero++;
            }
            this.samples++;
            offset += 2;
        }
        this.peak = Math.max(this.peak, iMax);
        return iMax;
    }

    public final String fpDrainBrief() {
        long j = this.samples;
        int iSqrt = j == 0 ? 0 : (int) Math.sqrt(this.squareSum / j);
        String str = "peakDbfs=" + MicrophoneCaptureStats.INSTANCE.peakDbfs$shared(this.peak) + " rmsDbfs=" + MicrophoneCaptureStats.INSTANCE.peakDbfs$shared(iSqrt) + " samples=" + this.samples + " nonzeroSamples=" + this.nonzero;
        this.peak = 0;
        this.squareSum = 0.0d;
        this.samples = 0L;
        this.nonzero = 0L;
        return str;
    }
}
