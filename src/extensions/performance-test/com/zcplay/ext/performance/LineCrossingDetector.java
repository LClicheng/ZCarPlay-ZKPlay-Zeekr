package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RaceEngine.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fJ'\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zcplay/ext/performance/LineCrossingDetector;", "", "line", "Lcom/zcplay/ext/performance/GateLine;", "<init>", "(Lcom/zcplay/ext/performance/GateLine;)V", "last", "Lcom/zcplay/ext/performance/Fix;", "before", "", "side", "reset", "", "check", "f", "v", "maxGapSec", "(Lcom/zcplay/ext/performance/Fix;DD)Ljava/lang/Double;", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class LineCrossingDetector {
    private double before;
    private Fix last;
    private final GateLine line;
    private double side;

    public LineCrossingDetector(GateLine gateLine) {
        Intrinsics.checkNotNullParameter(gateLine, "line");
        this.line = gateLine;
    }

    public final void reset() {
        this.last = null;
        this.before = 0.0d;
        this.side = 0.0d;
    }

    public static /* synthetic */ Double check$default(LineCrossingDetector lineCrossingDetector, Fix fix, double d, double d2, int i, Object obj) {
        if ((i & 4) != 0) {
            d2 = 3.5d;
        }
        return lineCrossingDetector.check(fix, d, d2);
    }

    public final Double check(Fix f, double v, double maxGapSec) {
        Intrinsics.checkNotNullParameter(f, "f");
        double error = f.getError();
        Double dValueOf = null;
        if (0.0d <= error && error <= 15.0d) {
            Fix fix = this.last;
            if ((fix != null ? fix.getT() : -1.0d) < f.getT()) {
                Pair<Double, Double> pairFpOpProjectToGate = RaceEngineKt.fpOpProjectToGate(this.line, f.fpFetchLat(), f.fpFetchLon());
                double dDoubleValue = ((Number) pairFpOpProjectToGate.component1()).doubleValue();
                double dDoubleValue2 = ((Number) pairFpOpProjectToGate.component2()).doubleValue();
                Fix fix2 = this.last;
                boolean z = f.getBearing() == null || RaceEngineKt.fpOpHeadingDeltaDeg(f.getBearing().doubleValue(), this.line.getBearing()) <= 75.0d;
                if (fix2 != null && z && this.before < 0.0d && dDoubleValue >= 0.0d && f.getT() - fix2.getT() <= maxGapSec && v > 1.5d && dDoubleValue - this.before <= ((f.getT() - fix2.getT()) * 110.0d) + 8.0d) {
                    double d = this.before;
                    double dCoerceIn = RangesKt.coerceIn((-d) / (dDoubleValue - d), 0.0d, 1.0d);
                    double d2 = this.side;
                    if (Math.abs(d2 + ((dDoubleValue2 - d2) * dCoerceIn)) <= this.line.fpFetchHalfSpanM()) {
                        dValueOf = Double.valueOf(fix2.getT() + ((f.getT() - fix2.getT()) * dCoerceIn));
                    }
                }
                this.last = f;
                this.before = dDoubleValue;
                this.side = dDoubleValue2;
            }
        }
        return dValueOf;
    }
}
