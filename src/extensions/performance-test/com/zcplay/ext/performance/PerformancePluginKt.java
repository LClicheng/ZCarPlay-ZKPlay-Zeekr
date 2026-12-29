package com.zcplay.ext.performance;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PerformancePlugin.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\u001a2\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0000¨\u0006\t"}, d2 = {"clusterBounds", "Lcom/zcplay/ext/performance/Bounds;", "w", "", "h", "r", "", "fitMode", "", "ext-performance"}, k = SoundProfile.V8, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class PerformancePluginKt {
    public static /* synthetic */ Bounds clusterBounds$default(int i, int i2, List list, String str, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            str = ClusterFitMode.AUTO;
        }
        return fpDashBounds(i, i2, list, str);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    public static final Bounds fpDashBounds(int i, int i2, List<Integer> list, String str) {
        Intrinsics.checkNotNullParameter(str, "fitMode");
        if (i == 1920 && i2 == 720 && list != null && list.size() == 4) {
            int iIntValue = list.get(2).intValue();
            int iIntValue2 = list.get(0).intValue();
            if (iIntValue2 < 0 || iIntValue2 >= iIntValue) {
                list = CollectionsKt.listOf(new Integer[]{0, 0, Integer.valueOf(i), Integer.valueOf(i2)});
            } else {
                int iIntValue3 = list.get(3).intValue();
                int iIntValue4 = list.get(1).intValue();
                if (iIntValue4 < 0 || iIntValue4 >= iIntValue3 || list.get(2).intValue() > i || list.get(3).intValue() > i2) {
                    list = CollectionsKt.listOf(new Integer[]{0, 0, Integer.valueOf(i), Integer.valueOf(i2)});
                }
            }
        } else {
            list = CollectionsKt.listOf(new Integer[]{0, 0, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(list.get(2).intValue() - list.get(0).intValue(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(list.get(3).intValue() - list.get(1).intValue(), 1);
        String strNormalize = ClusterFitMode.INSTANCE.normalize(str);
        double d = iCoerceAtLeast2;
        double d2 = ((double) iCoerceAtLeast) / d;
        if (Intrinsics.areEqual(strNormalize, ClusterFitMode.CENTER_16_9) || (Intrinsics.areEqual(strNormalize, ClusterFitMode.AUTO) && d2 > 2.85d)) {
            int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt((d * 16.0d) / 9.0d), 1, iCoerceAtLeast);
            return new Bounds(list.get(0).intValue() + ((iCoerceAtLeast - iCoerceIn) / 2), list.get(1).intValue() + (0 / 2), iCoerceIn, iCoerceAtLeast2);
        }
        return new Bounds(list.get(0).intValue(), list.get(1).intValue(), iCoerceAtLeast, iCoerceAtLeast2);
    }
}
