package com.zcplay.ext.cardsp;

import kotlin.Metadata;

/* JADX INFO: compiled from: CarDspBass.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0003J\u0006\u0010!\u001a\u00020\u001eR\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u000e\u0010\u001c\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/zcplay/ext/cardsp/DetectorBand;", "", "hz", "", "q", "sr", "<init>", "(DDD)V", "w", "alpha", "b", "a1", "a2", "zl", "zr", "ll", "rr", "left", "getLeft", "()D", "setLeft", "(D)V", "right", "getRight", "setRight", "power", "getPower", "setPower", "rms", "read", "", "l", "r", "reset", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
final class DetectorBand {
    private final double a1;
    private final double a2;
    private final double alpha;
    private final double b;
    private double left;
    private double ll;
    private double power;
    private double right;
    private final double rms;
    private double rr;
    private final double w;
    private double zl;
    private double zr;

    public DetectorBand(double d, double d2, double d3) {
        double d4 = (d * 6.283185307179586d) / d3;
        this.w = d4;
        double dSin = Math.sin(d4) / (d2 * 2.0d);
        this.alpha = dSin;
        this.b = dSin / (dSin + 1.0d);
        this.a1 = (Math.cos(d4) * (-2.0d)) / (dSin + 1.0d);
        this.a2 = (1.0d - dSin) / (dSin + 1.0d);
        this.rms = 1.0d - Math.exp((-1.0d) / (d3 * 0.024d));
    }

    public final double getLeft() {
        return this.left;
    }

    public final void setLeft(double d) {
        this.left = d;
    }

    public final double getRight() {
        return this.right;
    }

    public final void setRight(double d) {
        this.right = d;
    }

    public final void fpAssignPower(double d) {
        this.power = d;
    }

    public final double getPower() {
        return this.power;
    }

    public final void read(double l, double r) {
        double d = this.b;
        double d2 = (d * l) + this.zl;
        this.left = d2;
        double d3 = (d * r) + this.zr;
        this.right = d3;
        double d4 = this.ll;
        double d5 = this.a1;
        this.zl = d4 - (d5 * d2);
        this.zr = this.rr - (d5 * d3);
        double d6 = (-d) * l;
        double d7 = this.a2;
        this.ll = d6 - (d7 * d2);
        this.rr = ((-d) * r) - (d7 * d3);
        double d8 = this.power;
        this.power = d8 + (this.rms * ((((d2 * d2) + (d3 * d3)) * 0.5d) - d8));
    }

    public final void reset() {
        this.zl = 0.0d;
        this.zr = 0.0d;
        this.ll = 0.0d;
        this.rr = 0.0d;
        this.power = 0.0d;
    }
}
