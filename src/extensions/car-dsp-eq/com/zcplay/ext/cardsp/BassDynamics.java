package com.zcplay.ext.cardsp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CarDspBass.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0003J\u0006\u0010 \u001a\u00020\u0019R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006!"}, d2 = {"Lcom/zcplay/ext/cardsp/BassDynamics;", "", "sr", "", "<init>", "(D)V", "deep", "Lcom/zcplay/ext/cardsp/DetectorBand;", "body", "reference", "deepDepth", "bodyDepth", "attack58", "attack115", "release58", "release115", "cut58", "cut115", "reduction58", "", "getReduction58", "()F", "reduction115", "getReduction115", "process", "", "left", "", "right", "n", "", "mix", "reset", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BassDynamics {
    private final double attack115;
    private final double attack58;
    private final DetectorBand body;
    private double cut115;
    private double cut58;
    private final DetectorBand deep;
    private final DetectorBand reference;
    private final double release115;
    private final double release58;
    private final double deepDepth = 1.0d - CarDspResponseModel.INSTANCE.fpOpDbToLinear(-3.5d);
    private final double bodyDepth = 1.0d - CarDspResponseModel.INSTANCE.fpOpDbToLinear(-2.5d);

    public BassDynamics(double d) {
        this.deep = new DetectorBand(58.0d, 1.0d, d);
        this.body = new DetectorBand(115.0d, 1.1d, d);
        this.reference = new DetectorBand(1000.0d, 0.75d, d);
        this.attack58 = 1.0d - Math.exp((-1.0d) / (0.03d * d));
        this.attack115 = 1.0d - Math.exp((-1.0d) / (0.04d * d));
        this.release58 = 1.0d - Math.exp((-1.0d) / (0.3d * d));
        this.release115 = 1.0d - Math.exp((-1.0d) / (0.24d * d));
    }

    public final float fpFetchReduction58() {
        return -CarDspResponseModel.INSTANCE.fpOpLinearToDb(1.0d - this.cut58);
    }

    public final float fpFetchReduction115() {
        return -CarDspResponseModel.INSTANCE.fpOpLinearToDb(1.0d - this.cut115);
    }

    public final void process(double[] left, double[] right, int n, double mix) {
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        for (int i = 0; i < n; i++) {
            double d = left[i];
            double d2 = right[i];
            this.deep.read(d, d2);
            this.body.read(d, d2);
            this.reference.read(d, d2);
            double dMax = Math.max(0.019600000000000003d, this.reference.getPower() * 2.0d);
            double d3 = 0.09d + dMax;
            double dCoerceIn = this.deepDepth * RangesKt.coerceIn((this.deep.getPower() - dMax) / d3, 0.0d, 1.0d);
            double dCoerceIn2 = this.bodyDepth * RangesKt.coerceIn((this.body.getPower() - dMax) / d3, 0.0d, 1.0d);
            double d4 = this.cut58;
            double d5 = d4 + ((dCoerceIn - d4) * (dCoerceIn > d4 ? this.attack58 : this.release58));
            this.cut58 = d5;
            double d6 = this.cut115;
            this.cut115 = d6 + ((dCoerceIn2 - d6) * (dCoerceIn2 > d6 ? this.attack115 : this.release115));
            left[i] = left[i] - (((d5 * this.deep.getLeft()) + (this.cut115 * this.body.getLeft())) * mix);
            right[i] = right[i] - (((this.cut58 * this.deep.getRight()) + (this.cut115 * this.body.getRight())) * mix);
        }
    }

    public final void reset() {
        this.deep.reset();
        this.body.reset();
        this.reference.reset();
        this.cut58 = 0.0d;
        this.cut115 = 0.0d;
    }
}
