package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: EngineSoundField.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bJN\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/zcplay/ext/performance/EngineSoundField;", "", "<init>", "()V", "history", "", "positions", "", "bias", "outBias", "cursor", "", "bass", "", "reflLp", "reflected", "rear", "", "sides", "hasSub", "mask", "count", "reset", "", "configure", "layout", "write", "out", "", "offset", "frontEngine", "motor", "intake", "pipeL", "pipeR", "vibration", "gain", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class EngineSoundField {
    private double bass;
    private int count;
    private int cursor;
    private boolean hasSub;
    private boolean rear;
    private double reflLp;
    private double reflected;
    private boolean sides;
    private final double[] history = new double[2048];
    private final int[] positions = new int[32];
    private final double[] bias = new double[32];
    private final double[] outBias = new double[32];
    private int mask = -1;

    public final void reset() {
        ArraysKt.fill$default(this.history, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.bias, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.outBias, 0.0d, 0, 0, 6, (Object) null);
        this.cursor = 0;
        this.bass = 0.0d;
        this.reflLp = 0.0d;
        this.reflected = 0.0d;
    }

    public final int configure(int layout) {
        if (layout == this.mask) {
            return this.count;
        }
        if (layout <= 0 || (layout & 3) != 0 || (layout & 12) != 12) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.mask = layout;
        this.count = 0;
        for (int i = 2; i < 31; i++) {
            if (((1 << i) & layout) != 0) {
                int[] iArr = this.positions;
                int i2 = this.count;
                this.count = i2 + 1;
                iArr[i2] = i;
            }
        }
        int i3 = this.mask;
        this.rear = (i3 & 192) == 192;
        this.sides = (i3 & 6144) == 6144;
        this.hasSub = (i3 & 32) != 0;
        return this.count;
    }

    public final int write(byte[] out, int offset, boolean frontEngine, double motor, double intake, double pipeL, double pipeR, double vibration, double gain) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        Intrinsics.checkNotNullParameter(out, "out");
        double d6 = (pipeL + pipeR) * 0.5d;
        double d7 = motor + (intake * 0.42d);
        double d8 = this.bass;
        double d9 = d8 + (((vibration + (0.34d * d6)) - d8) * 0.0155d);
        this.bass = d9;
        double d10 = this.reflLp;
        double d11 = d10 + ((((0.45d * d7) + (0.55d * d6)) - d10) * 0.105d);
        this.reflLp = d11;
        double[] dArr = this.history;
        int i = this.cursor;
        double d12 = (dArr[(i - 211) & 2047] * 0.48d) + (dArr[(i - 499) & 2047] * 0.24d);
        double d13 = (dArr[(i - 277) & 2047] * 0.48d) + (dArr[(i - 613) & 2047] * 0.24d);
        double d14 = this.reflected;
        double d15 = d14 + ((dArr[(i - 1181) & 2047] - d14) * 0.14d);
        this.reflected = d15;
        dArr[i] = d11 + (d15 * 0.12d);
        boolean z = true;
        this.cursor = (i + 1) & 2047;
        int i2 = 0;
        if (!this.rear && !this.sides) {
            z = false;
        }
        double d16 = (frontEngine ? 0.92d : 0.62d) * d7;
        double d17 = d7 * (frontEngine ? 0.44d : 0.94d);
        double d18 = z ? 0.0d : 0.72d * d17;
        double d19 = frontEngine ? 0.78d : 0.52d;
        double d20 = d6 + ((pipeL - d6) * d19);
        double d21 = d6 + ((pipeR - d6) * d19);
        double d22 = (this.hasSub ? 0.18d : 0.42d) * d9;
        double d23 = z ? frontEngine ? 0.42d : 0.36d : 0.84d;
        double d24 = d16 + d18;
        double d25 = d24 + (d20 * d23) + (d12 * 0.14d) + d22;
        double d26 = d24 + (d23 * d21) + (d13 * 0.14d) + d22;
        double d27 = d17 + (d20 * 0.86d) + (d12 * 0.12d) + d22;
        double d28 = d17 + (d21 * 0.86d) + (d13 * 0.12d) + d22;
        double d29 = d22 * 0.4d;
        double d30 = (d12 * 0.32d) + (d15 * 0.16d) + (pipeL * 0.3d) + d29;
        double d31 = (d13 * 0.32d) + (d15 * 0.16d) + (pipeR * 0.3d) + d29;
        double d32 = d9 * (frontEngine ? 0.98d : 0.78d);
        int i3 = offset;
        while (i2 < this.count) {
            int i4 = i2 + 1;
            int i5 = this.positions[i2];
            switch (i5) {
                case SoundProfile.V8 /* 2 */:
                    i3 = i3;
                    i5 = i5;
                    d = d25;
                    break;
                case 3:
                    i3 = i3;
                    i5 = i5;
                    d = d26;
                    break;
                case 4:
                    i3 = i3;
                    i5 = i5;
                    d = d16 * 0.38d;
                    break;
                case 5:
                case 25:
                    i3 = i3;
                    i5 = i5;
                    d = d32;
                    break;
                case 6:
                    i3 = i3;
                    i5 = i5;
                    break;
                case 7:
                    i3 = i3;
                    i5 = i5;
                    break;
                case 8:
                case 26:
                    d2 = d25 * 0.42d;
                    d3 = d30 * 0.32d;
                    d = d3 + d2;
                    break;
                case 9:
                case 27:
                    d2 = d26 * 0.42d;
                    d3 = d31 * 0.32d;
                    d = d3 + d2;
                    break;
                case 10:
                    i3 = i3;
                    i5 = i5;
                    d = (d27 + d28) * 0.3d;
                    break;
                case 11:
                    i3 = i3;
                    i5 = i5;
                    d = !this.rear ? d27 : d30;
                    break;
                case SoundLayouts.STEREO /* 12 */:
                    i3 = i3;
                    i5 = i5;
                    d = !this.rear ? d28 : d31;
                    break;
                case 13:
                case 15:
                case 18:
                case 23:
                default:
                    i3 = i3;
                    i5 = i5;
                    d = (d12 + d13 + this.reflected) * 0.12d;
                    break;
                case 14:
                case 17:
                case 20:
                case 22:
                    d4 = 0.22d * d12;
                    d5 = this.reflected;
                    d = d4 + (d5 * 0.14d);
                    break;
                case 16:
                case 19:
                case 21:
                case 24:
                    d4 = 0.22d * d13;
                    d5 = this.reflected;
                    d = d4 + (d5 * 0.14d);
                    break;
            }
            double[] dArr2 = this.bias;
            double d33 = dArr2[i5];
            double d34 = d33 + ((d - d33) * 0.00235d);
            dArr2[i5] = d34;
            double dCoerceIn = RangesKt.coerceIn((d - d34) * gain, -3.0d, 3.0d);
            double d35 = (((dCoerceIn * dCoerceIn) + 27.0d) * dCoerceIn) / (((9.0d * dCoerceIn) * dCoerceIn) + 27.0d);
            double[] dArr3 = this.outBias;
            double d36 = dArr3[i5];
            double d37 = d36 + ((gain == 0.0d ? 0.008d : 0.00235d) * (d35 - d36));
            dArr3[i5] = d37;
            if (gain == 0.0d && Math.abs(d37) < 1.0E-5d) {
                this.outBias[i5] = 0.0d;
            }
            int iRoundToInt = MathKt.roundToInt(RangesKt.coerceIn(d35 - this.outBias[i5], -1.0d, 1.0d) * 29200.0d);
            out[i3] = (byte) iRoundToInt;
            out[i3 + 1] = (byte) (iRoundToInt >> 8);
            i2 = i4;
            i3 += 2;
        }
        return i3;
    }
}
