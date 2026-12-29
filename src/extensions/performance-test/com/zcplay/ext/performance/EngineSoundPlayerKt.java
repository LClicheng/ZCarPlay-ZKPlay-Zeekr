package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: EngineSoundPlayer.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\u001a?\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"resolveSoundPedalLoads", "Lkotlin/Pair;", "", "speedMps", "throttlePct", "brakePct", "lonG", "(DLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lkotlin/Pair;", "ext-performance"}, k = SoundProfile.V8, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class EngineSoundPlayerKt {
    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    public static final Pair<Double, Double> fpLocateSoundPedalLoads(double d, Double d2, Double d3, Double d4) {
        double dDoubleValue;
        double dCoerceIn;
        double dCoerceIn2 = 0.0d;
        if (d4 == null) {
            dDoubleValue = 0.0d;
        } else {
            Double d5 = Math.abs(d4.doubleValue()) <= Double.MAX_VALUE ? d4 : null;
            if (d5 != null) {
                dDoubleValue = d5.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
        }
        if (d2 != null && Math.abs(d2.doubleValue()) <= Double.MAX_VALUE) {
            dCoerceIn = RangesKt.coerceIn(d2.doubleValue() / 100.0d, 0.0d, 1.0d);
        } else if (dDoubleValue > 0.025d) {
            dCoerceIn = RangesKt.coerceIn(dDoubleValue / 0.7d, 0.08d, 1.0d);
        } else {
            dCoerceIn = (d <= 2.0d || dDoubleValue <= -0.04d) ? 0.0d : RangesKt.coerceIn((0.004d * d) + 0.08d, 0.08d, 0.28d);
        }
        if (d3 != null && Math.abs(d3.doubleValue()) <= Double.MAX_VALUE) {
            dCoerceIn2 = RangesKt.coerceIn(d3.doubleValue() / 100.0d, 0.0d, 1.0d);
        } else if (dDoubleValue < -0.05d && d > 0.4d) {
            dCoerceIn2 = RangesKt.coerceIn((-dDoubleValue) / 0.72d, 0.0d, 1.0d);
        }
        return TuplesKt.to(Double.valueOf(dCoerceIn), Double.valueOf(dCoerceIn2));
    }
}
