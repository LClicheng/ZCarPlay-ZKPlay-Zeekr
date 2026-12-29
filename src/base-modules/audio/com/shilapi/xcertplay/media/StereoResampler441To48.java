package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ApacStreamEnvelope.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0011J\u001e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/media/StereoResampler441To48;", "", "<init>", "()V", "hasPrev", "", "prevL", "", "prevR", "phase", "", "value", "", "output", "getOutput", "()[B", "reset", "", "process", "input", "offset", "bytes", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class StereoResampler441To48 {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final double STEP = 0.91875d;
    private boolean hasPrev;
    private byte[] output = new byte[0];
    private double phase;
    private int prevL;
    private int prevR;

    public final byte[] getOutput() {
        return this.output;
    }

    public final void reset() {
        this.hasPrev = false;
        this.prevL = 0;
        this.prevR = 0;
        this.phase = 0.0d;
    }

    public final int process(byte[] input, int offset, int bytes) {
        Intrinsics.checkNotNullParameter(input, "input");
        int i = bytes / 4;
        int i2 = 0;
        if (i <= 0) {
            return 0;
        }
        int i3 = ((int) (((((long) i) * 48000) / 44100) + 4)) * 4;
        if (this.output.length < i3) {
            this.output = new byte[i3];
        }
        if (!this.hasPrev) {
            this.prevL = process$sampleL(this, offset, input, 0);
            this.prevR = process$sampleR(this, offset, input, 0);
            this.hasPrev = true;
        }
        double d = this.phase;
        int i4 = i - 1;
        double d2 = i4;
        while (d <= d2) {
            int iFloor = (int) Math.floor(d);
            double d3 = d - ((double) iFloor);
            int i5 = iFloor + 1;
            if (i5 >= i) {
                i5 = i4;
            }
            int iProcess$sampleL = process$sampleL(this, offset, input, iFloor);
            int iProcess$sampleR = process$sampleR(this, offset, input, iFloor);
            int iProcess$sampleL2 = process$sampleL(this, offset, input, i5);
            int iProcess$sampleR2 = process$sampleR(this, offset, input, i5);
            int i6 = i2;
            double d4 = d;
            int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(((double) iProcess$sampleL) + (((double) (iProcess$sampleL2 - iProcess$sampleL)) * d3)), -32768, 32767);
            int iCoerceIn2 = RangesKt.coerceIn(MathKt.roundToInt(((double) iProcess$sampleR) + (((double) (iProcess$sampleR2 - iProcess$sampleR)) * d3)), -32768, 32767);
            byte[] bArr = this.output;
            bArr[i6] = (byte) iCoerceIn;
            bArr[i6 + 1] = (byte) (iCoerceIn >> 8);
            bArr[i6 + 2] = (byte) iCoerceIn2;
            bArr[i6 + 3] = (byte) (iCoerceIn2 >> 8);
            d = d4 + 0.91875d;
            i2 = i6 + 4;
        }
        int i7 = i2;
        this.prevL = process$sampleL(this, offset, input, i4);
        this.prevR = process$sampleR(this, offset, input, i4);
        this.phase = d - ((double) i);
        return i7;
    }

    private static final int process$sampleL(StereoResampler441To48 stereoResampler441To48, int i, byte[] bArr, int i2) {
        if (i2 < 0) {
            return stereoResampler441To48.prevL;
        }
        int i3 = i + (i2 * 4);
        return (short) ((bArr[i3] & 255) | (bArr[i3 + 1] << 8));
    }

    private static final int process$sampleR(StereoResampler441To48 stereoResampler441To48, int i, byte[] bArr, int i2) {
        if (i2 < 0) {
            return stereoResampler441To48.prevR;
        }
        int i3 = i + (i2 * 4);
        return (short) ((bArr[i3 + 2] & 255) | (bArr[i3 + 3] << 8));
    }

    /* JADX INFO: compiled from: ApacStreamEnvelope.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/media/StereoResampler441To48$Companion;", "", "<init>", "()V", "STEP", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
