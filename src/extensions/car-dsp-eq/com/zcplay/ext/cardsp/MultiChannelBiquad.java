package com.zcplay.ext.cardsp;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CarDspBiquad.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b!\b\u0000\u0018\u0000 42\u00020\u0001:\u00014B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0013\u001a\u00020\u0014J&\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007J&\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007J&\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007J \u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0007J\u0016\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0007J\u001e\u0010!\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0003J.\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0003JN\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0003J\u0006\u00102\u001a\u00020\u0014J\u0016\u00103\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/zcplay/ext/cardsp/MultiChannelBiquad;", "", "maxChannels", "", "<init>", "(I)V", "b0", "", "b1", "b2", "a1", "a2", "isIdentity", "", "isFlat", "()Z", "z1", "", "z2", "setIdentity", "", "setPeaking", "sampleRate", "freqHz", "q", "gainDb", "setLowShelf", "slope", "setHighShelf", "setHighPass", "processSample", "channel", "x", "processBlock", "samples", "count", "processPairBlock", "chA", "bufA", "chB", "bufB", "processQuadBlock", "c0", "buf0", "c1", "buf1", "c2", "buf2", "c3", "buf3", "reset", "magnitudeSquared", "Companion", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MultiChannelBiquad {
    public static final int MAX_CHANNELS = 12;
    private double a1;
    private double a2;
    private double b0;
    private double b1;
    private double b2;
    private boolean isIdentity;
    private final double[] z1;
    private final double[] z2;

    public MultiChannelBiquad() {
        this(0, 1, null);
    }

    public MultiChannelBiquad(int i) {
        this.b0 = 1.0d;
        this.isIdentity = true;
        this.z1 = new double[i];
        this.z2 = new double[i];
    }

    public /* synthetic */ MultiChannelBiquad(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 12 : i);
    }

    /* JADX INFO: renamed from: fpVerifyFlat, reason: from getter */
    public final boolean getIsIdentity() {
        return this.isIdentity;
    }

    public final void setIdentity() {
        this.b0 = 1.0d;
        this.b1 = 0.0d;
        this.b2 = 0.0d;
        this.a1 = 0.0d;
        this.a2 = 0.0d;
        this.isIdentity = true;
    }

    public final void setPeaking(double sampleRate, double freqHz, double q, double gainDb) {
        if (Math.abs(gainDb) < 0.01d || freqHz <= 10.0d || freqHz >= 0.48d * sampleRate) {
            setIdentity();
            return;
        }
        double dPow = Math.pow(10.0d, gainDb / 40.0d);
        double d = (freqHz * 6.283185307179586d) / sampleRate;
        double dCos = Math.cos(d);
        double dSin = Math.sin(d) / (RangesKt.coerceAtLeast(q, 0.2d) * 2.0d);
        double d2 = dSin * dPow;
        double d3 = dSin / dPow;
        double d4 = 1.0d / (d3 + 1.0d);
        this.b0 = (d2 + 1.0d) * d4;
        double d5 = dCos * (-2.0d) * d4;
        this.b1 = d5;
        this.b2 = (1.0d - d2) * d4;
        this.a1 = d5;
        this.a2 = (1.0d - d3) * d4;
        this.isIdentity = false;
    }

    public final void fpAssignLowShelf(double d, double d2, double d3, double d4) {
        if (Math.abs(d4) < 0.01d || d2 <= 10.0d || d2 >= 0.48d * d) {
            setIdentity();
            return;
        }
        double dPow = Math.pow(10.0d, d4 / 40.0d);
        double d5 = (6.283185307179586d * d2) / d;
        double dCos = Math.cos(d5);
        double dSqrt = Math.sqrt(dPow) * 2.0d * Math.sin(d5) * 0.5d * Math.sqrt((((1.0d / dPow) + dPow) * ((1.0d / RangesKt.coerceIn(d3, 0.2d, 1.5d)) - 1.0d)) + 2.0d);
        double d6 = dPow + 1.0d;
        double d7 = dPow - 1.0d;
        double d8 = d7 * dCos;
        double d9 = d6 - d8;
        double d10 = dCos * d6;
        double d11 = 2.0d * dPow * (d7 - d10);
        double d12 = d6 + d8;
        double d13 = 1.0d / (d12 + dSqrt);
        this.b0 = (d9 + dSqrt) * dPow * d13;
        this.b1 = d11 * d13;
        this.b2 = dPow * (d9 - dSqrt) * d13;
        this.a1 = (d7 + d10) * (-2.0d) * d13;
        this.a2 = (d12 - dSqrt) * d13;
        this.isIdentity = false;
    }

    public final void fpAssignHighShelf(double d, double d2, double d3, double d4) {
        if (Math.abs(d4) < 0.01d || d2 <= 10.0d || d2 >= 0.48d * d) {
            setIdentity();
            return;
        }
        double dPow = Math.pow(10.0d, d4 / 40.0d);
        double d5 = (6.283185307179586d * d2) / d;
        double dCos = Math.cos(d5);
        double dSqrt = Math.sqrt(dPow) * 2.0d * Math.sin(d5) * 0.5d * Math.sqrt((((1.0d / dPow) + dPow) * ((1.0d / RangesKt.coerceIn(d3, 0.2d, 1.5d)) - 1.0d)) + 2.0d);
        double d6 = dPow + 1.0d;
        double d7 = dPow - 1.0d;
        double d8 = d7 * dCos;
        double d9 = d6 + d8;
        double d10 = dCos * d6;
        double d11 = (-2.0d) * dPow * (d7 + d10);
        double d12 = d6 - d8;
        double d13 = 1.0d / (d12 + dSqrt);
        this.b0 = (d9 + dSqrt) * dPow * d13;
        this.b1 = d11 * d13;
        this.b2 = dPow * (d9 - dSqrt) * d13;
        this.a1 = (d7 - d10) * 2.0d * d13;
        this.a2 = (d12 - dSqrt) * d13;
        this.isIdentity = false;
    }

    public static /* synthetic */ void setHighPass$default(MultiChannelBiquad multiChannelBiquad, double d, double d2, double d3, int i, Object obj) {
        if ((i & 4) != 0) {
            d3 = 0.70710678d;
        }
        multiChannelBiquad.fpAssignHighPass(d, d2, d3);
    }

    public final void fpAssignHighPass(double d, double d2, double d3) {
        if (d2 <= 5.0d || d2 >= 0.45d * d) {
            setIdentity();
            return;
        }
        double d4 = (d2 * 6.283185307179586d) / d;
        double dCos = Math.cos(d4);
        double dSin = Math.sin(d4) / (RangesKt.coerceAtLeast(d3, 0.3d) * 2.0d);
        double d5 = 1.0d / (dSin + 1.0d);
        double d6 = dCos + 1.0d;
        double d7 = 0.5d * d6 * d5;
        this.b0 = d7;
        this.b1 = (-d6) * d5;
        this.b2 = d7;
        this.a1 = dCos * (-2.0d) * d5;
        this.a2 = (1.0d - dSin) * d5;
        this.isIdentity = false;
    }

    public final double processSample(int channel, double x) {
        if (this.isIdentity) {
            return x;
        }
        double[] dArr = this.z1;
        double d = (this.b0 * x) + dArr[channel];
        double d2 = (this.b1 * x) - (this.a1 * d);
        double[] dArr2 = this.z2;
        dArr[channel] = d2 + dArr2[channel];
        dArr2[channel] = (this.b2 * x) - (this.a2 * d);
        return d;
    }

    public final void processBlock(int channel, double[] samples, int count) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        if (this.isIdentity || count <= 0) {
            return;
        }
        double d = this.b0;
        double d2 = this.b1;
        double d3 = this.b2;
        double d4 = this.a1;
        double d5 = this.a2;
        double d6 = this.z1[channel];
        double d7 = this.z2[channel];
        for (int i = 0; i < count; i++) {
            double d8 = samples[i];
            double d9 = (d * d8) + d6;
            d6 = ((d2 * d8) - (d4 * d9)) + d7;
            d7 = (d8 * d3) - (d5 * d9);
            samples[i] = d9;
        }
        this.z1[channel] = d6;
        this.z2[channel] = d7;
    }

    public final void fpOpProcessPairBlock(int i, double[] dArr, int i2, double[] dArr2, int i3) {
        Intrinsics.checkNotNullParameter(dArr, "bufA");
        Intrinsics.checkNotNullParameter(dArr2, "bufB");
        if (this.isIdentity || i3 <= 0) {
            return;
        }
        double d = this.b0;
        double d2 = this.b1;
        double d3 = this.b2;
        double d4 = this.a1;
        double d5 = this.a2;
        double[] dArr3 = this.z1;
        double d6 = dArr3[i];
        double[] dArr4 = this.z2;
        double d7 = dArr4[i];
        double d8 = dArr3[i2];
        double d9 = dArr4[i2];
        int i4 = 0;
        while (i4 < i3) {
            double d10 = dArr[i4];
            double d11 = dArr2[i4];
            double d12 = (d * d10) + d6;
            double d13 = (d * d11) + d8;
            d8 = ((d2 * d11) - (d4 * d13)) + d9;
            dArr[i4] = d12;
            dArr2[i4] = d13;
            i4++;
            d6 = ((d2 * d10) - (d4 * d12)) + d7;
            d7 = (d10 * d3) - (d5 * d12);
            d9 = (d11 * d3) - (d5 * d13);
        }
        double[] dArr5 = this.z1;
        dArr5[i] = d6;
        double[] dArr6 = this.z2;
        dArr6[i] = d7;
        dArr5[i2] = d8;
        dArr6[i2] = d9;
    }

    public final void fpOpProcessQuadBlock(int i, double[] dArr, int i2, double[] dArr2, int i3, double[] dArr3, int i4, double[] dArr4, int i5) {
        Intrinsics.checkNotNullParameter(dArr, "buf0");
        Intrinsics.checkNotNullParameter(dArr2, "buf1");
        Intrinsics.checkNotNullParameter(dArr3, "buf2");
        Intrinsics.checkNotNullParameter(dArr4, "buf3");
        if (this.isIdentity || i5 <= 0) {
            return;
        }
        double d = this.b0;
        double d2 = this.b1;
        double d3 = this.b2;
        double d4 = this.a1;
        double d5 = this.a2;
        double[] dArr5 = this.z1;
        double d6 = dArr5[i];
        double[] dArr6 = this.z2;
        double d7 = dArr6[i];
        double d8 = dArr5[i2];
        double d9 = dArr6[i2];
        double d10 = dArr5[i3];
        double d11 = dArr6[i3];
        double d12 = dArr5[i4];
        double d13 = dArr6[i4];
        int i6 = 0;
        while (i6 < i5) {
            double d14 = dArr[i6];
            double d15 = dArr2[i6];
            double d16 = dArr3[i6];
            double d17 = dArr4[i6];
            double d18 = (d * d14) + d6;
            double d19 = (d * d15) + d8;
            double d20 = (d * d16) + d10;
            double d21 = (d * d17) + d12;
            double d22 = ((d2 * d14) - (d4 * d18)) + d7;
            double d23 = ((d2 * d15) - (d4 * d19)) + d9;
            double d24 = ((d2 * d16) - (d4 * d20)) + d11;
            d12 = ((d2 * d17) - (d4 * d21)) + d13;
            double d25 = (d14 * d3) - (d5 * d18);
            double d26 = (d15 * d3) - (d5 * d19);
            double d27 = (d16 * d3) - (d5 * d20);
            double d28 = (d17 * d3) - (d5 * d21);
            dArr[i6] = d18;
            dArr2[i6] = d19;
            dArr3[i6] = d20;
            dArr4[i6] = d21;
            i6++;
            d6 = d22;
            d8 = d23;
            d10 = d24;
            d7 = d25;
            d9 = d26;
            d11 = d27;
            d13 = d28;
        }
        double[] dArr7 = this.z1;
        dArr7[i] = d6;
        double[] dArr8 = this.z2;
        dArr8[i] = d7;
        dArr7[i2] = d8;
        dArr8[i2] = d9;
        dArr7[i3] = d10;
        dArr8[i3] = d11;
        dArr7[i4] = d12;
        dArr8[i4] = d13;
    }

    public final void reset() {
        ArraysKt.fill$default(this.z1, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.z2, 0.0d, 0, 0, 6, (Object) null);
    }

    public final double fpOpMagnitudeSquared(double d, double d2) {
        if (this.isIdentity) {
            return 1.0d;
        }
        double d3 = (6.283185307179586d * d) / d2;
        double dCos = Math.cos(d3);
        double d4 = 2.0d * d3;
        double dCos2 = Math.cos(d4);
        double dSin = Math.sin(d3);
        double dSin2 = Math.sin(d4);
        double d5 = this.b0;
        double d6 = this.b1;
        double d7 = this.b2;
        double d8 = d5 + (d6 * dCos) + (d7 * dCos2);
        double d9 = -((d6 * dSin) + (d7 * dSin2));
        double d10 = this.a1;
        double d11 = this.a2;
        double d12 = (dCos * d10) + 1.0d + (dCos2 * d11);
        double d13 = -((d10 * dSin) + (d11 * dSin2));
        return RangesKt.coerceAtLeast(((d8 * d8) + (d9 * d9)) / RangesKt.coerceAtLeast((d12 * d12) + (d13 * d13), 1.0E-18d), 1.0E-12d);
    }
}
