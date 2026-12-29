package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: EngineSynthCore.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u0007J\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/zcplay/ext/performance/SmoothBiquad;", "", "rate", "", "<init>", "(I)V", "b0", "", "b1", "b2", "a1", "a2", "z1", "z2", "setPeaking", "", "hz", "q", "gainDb", "setLowpass", "process", "x", "clear", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
final class SmoothBiquad {
    private double a1;
    private double a2;
    private double b0 = 1.0d;
    private double b1;
    private double b2;
    private final int rate;
    private double z1;
    private double z2;

    public SmoothBiquad(int i) {
        this.rate = i;
    }

    public final void setPeaking(double hz, double q, double gainDb) {
        double dCoerceIn = RangesKt.coerceIn(hz, 28.0d, ((double) this.rate) * 0.42d);
        double dPow = Math.pow(10.0d, gainDb / 40.0d);
        double d = (dCoerceIn * 6.283185307179586d) / ((double) this.rate);
        double dCos = Math.cos(d);
        double dSin = Math.sin(d) / (Math.max(0.35d, q) * 2.0d);
        double d2 = dSin / dPow;
        double d3 = 1.0d / (d2 + 1.0d);
        double d4 = dSin * dPow;
        this.b0 = (d4 + 1.0d) * d3;
        double d5 = dCos * (-2.0d) * d3;
        this.b1 = d5;
        this.b2 = (1.0d - d4) * d3;
        this.a1 = d5;
        this.a2 = (1.0d - d2) * d3;
    }

    public static /* synthetic */ void setLowpass$default(SmoothBiquad smoothBiquad, double d, double d2, int i, Object obj) {
        if ((i & 2) != 0) {
            d2 = 0.75d;
        }
        smoothBiquad.fpAssignLowpass(d, d2);
    }

    public final void fpAssignLowpass(double d, double d2) {
        double dCoerceIn = (RangesKt.coerceIn(d, 45.0d, ((double) this.rate) * 0.42d) * 6.283185307179586d) / ((double) this.rate);
        double dCos = Math.cos(dCoerceIn);
        double dSin = Math.sin(dCoerceIn) / (Math.max(0.35d, d2) * 2.0d);
        double d3 = 1.0d / (dSin + 1.0d);
        double d4 = 1.0d - dCos;
        double d5 = 0.5d * d4 * d3;
        this.b0 = d5;
        this.b1 = d4 * d3;
        this.b2 = d5;
        this.a1 = dCos * (-2.0d) * d3;
        this.a2 = (1.0d - dSin) * d3;
    }

    public final double process(double x) {
        double d = (this.b0 * x) + this.z1;
        this.z1 = ((this.b1 * x) - (this.a1 * d)) + this.z2;
        this.z2 = (this.b2 * x) - (this.a2 * d);
        return d;
    }

    public final void clear() {
        this.z1 = 0.0d;
        this.z2 = 0.0d;
    }
}
