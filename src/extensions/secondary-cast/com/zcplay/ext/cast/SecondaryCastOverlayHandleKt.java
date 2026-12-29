package com.zcplay.ext.cast;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SecondaryCastOverlayHandle.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¨\u0006\n"}, d2 = {"computeCastPanelSizePx", "Lkotlin/Pair;", "", "availWidthPx", "availHeightPx", "density", "", "computeCastGridMetrics", "Lcom/zcplay/ext/cast/CastGridMetrics;", "panelWidthPx", SecondaryCastExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SecondaryCastOverlayHandleKt {
    public static final Pair<Integer, Integer> fpDeriveMirrorPanelDimPx(int i, int i2, float f) {
        float f2;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i2, 1);
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f, 0.75f);
        float f3 = iCoerceAtLeast;
        float f4 = f3 / fCoerceAtLeast;
        float f5 = iCoerceAtLeast2;
        float f6 = f5 / fCoerceAtLeast;
        float f7 = 0.86f;
        if (f4 >= 1200.0f) {
            f2 = 0.8f;
        } else if (f4 >= 840.0f) {
            f2 = 0.86f;
        } else {
            f2 = f4 >= 560.0f ? 0.92f : 0.95f;
        }
        if (f6 < 720.0f) {
            f7 = f6 >= 520.0f ? 0.9f : 0.94f;
        }
        int iRoundToInt = MathKt.roundToInt((f4 < 560.0f ? 10.0f : 18.0f) * fCoerceAtLeast);
        int iRoundToInt2 = MathKt.roundToInt((f6 >= 520.0f ? 16.0f : 10.0f) * fCoerceAtLeast);
        int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(iCoerceAtLeast - (iRoundToInt * 2), Math.min(iCoerceAtLeast, MathKt.roundToInt(f3 * 0.92f))), iCoerceAtLeast);
        int iCoerceAtMost2 = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(iCoerceAtLeast2 - (iRoundToInt2 * 2), Math.min(iCoerceAtLeast2, MathKt.roundToInt(0.92f * f5))), iCoerceAtLeast2);
        return TuplesKt.to(Integer.valueOf(RangesKt.coerceIn(MathKt.roundToInt(f3 * f2), Math.min(iCoerceAtMost, MathKt.roundToInt(280.0f * fCoerceAtLeast)), iCoerceAtMost)), Integer.valueOf(RangesKt.coerceIn(MathKt.roundToInt(f5 * f7), Math.min(iCoerceAtMost2, MathKt.roundToInt(fCoerceAtLeast * 240.0f)), iCoerceAtMost2)));
    }

    public static final CastGridMetrics fpDeriveMirrorGridMetrics(int i, float f) {
        int i2;
        float f2;
        float f3;
        float fCoerceAtLeast = i / RangesKt.coerceAtLeast(f, 0.75f);
        boolean z = fCoerceAtLeast < 640.0f;
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(fCoerceAtLeast - (z ? 44.0f : 64.0f), 220.0f);
        if (fCoerceAtLeast2 >= 1040.0f) {
            i2 = 92;
        } else if (fCoerceAtLeast2 >= 820.0f) {
            i2 = 84;
        } else if (fCoerceAtLeast2 >= 600.0f) {
            i2 = 78;
        } else if (fCoerceAtLeast2 >= 420.0f) {
            i2 = 72;
        } else {
            i2 = fCoerceAtLeast2 >= 300.0f ? 68 : 62;
        }
        if (i2 >= 84) {
            f2 = 14.5f;
        } else if (i2 >= 78) {
            f2 = 14.0f;
        } else {
            f2 = i2 >= 72 ? 13.5f : 13.0f;
        }
        if (fCoerceAtLeast2 >= 1040.0f) {
            f3 = 184.0f;
        } else if (fCoerceAtLeast2 >= 820.0f) {
            f3 = 168.0f;
        } else if (fCoerceAtLeast2 >= 600.0f) {
            f3 = 152.0f;
        } else {
            f3 = fCoerceAtLeast2 >= 420.0f ? 136.0f : 114.0f;
        }
        return new CastGridMetrics(RangesKt.coerceIn((int) (fCoerceAtLeast2 / f3), 2, fCoerceAtLeast2 >= 1040.0f ? 6 : 5), i2, f2, z);
    }
}
