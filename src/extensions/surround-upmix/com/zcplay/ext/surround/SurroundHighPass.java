package com.zcplay.ext.surround;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicSurroundUpmixerEngine.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zcplay/ext/surround/SurroundHighPass;", "", "rate", "", "hz", "", "<init>", "(ID)V", "w", "alpha", "b", "a1", "a2", "z1", "z2", "process", "", "x", "reset", "", "ext-surround-upmix"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class SurroundHighPass {
    private final double a1;
    private final double a2;
    private final double alpha;
    private final double b;
    private final double w;
    private double z1;
    private double z2;

    public SurroundHighPass(int i, double d) {
        double dMin = Math.min(d / ((double) i), 0.4d) * 6.283185307179586d;
        this.w = dMin;
        double dSin = Math.sin(dMin) / Math.sqrt(2.0d);
        this.alpha = dSin;
        this.b = ((Math.cos(dMin) + 1.0d) * 0.5d) / (dSin + 1.0d);
        this.a1 = (Math.cos(dMin) * (-2.0d)) / (dSin + 1.0d);
        this.a2 = (1.0d - dSin) / (dSin + 1.0d);
    }

    public final float process(float x) {
        double d = this.b * ((double) x);
        double d2 = this.z1 + d;
        this.z1 = (this.z2 - (2.0d * d)) - (this.a1 * d2);
        this.z2 = d - (this.a2 * d2);
        return (float) d2;
    }

    public final void reset() {
        this.z1 = 0.0d;
        this.z2 = 0.0d;
    }
}
