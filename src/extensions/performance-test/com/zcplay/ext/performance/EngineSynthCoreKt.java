package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: EngineSynthCore.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¨\u0006\u0003"}, d2 = {"softSat", "", "x", "ext-performance"}, k = SoundProfile.V8, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class EngineSynthCoreKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final double fpOpSoftSat(double d) {
        double dCoerceIn = RangesKt.coerceIn(d, -3.0d, 3.0d);
        double d2 = dCoerceIn * dCoerceIn;
        return (dCoerceIn * (d2 + 27.0d)) / ((d2 * 9.0d) + 27.0d);
    }
}
