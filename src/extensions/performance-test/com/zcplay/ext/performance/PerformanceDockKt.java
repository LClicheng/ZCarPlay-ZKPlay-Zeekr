package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PerformanceDock.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\u001a<\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0000\u001aR\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u0004H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"DOCK_ENABLED", "", "resolveRememberedPerformancePosition", "Lkotlin/Pair;", "", "saved", "Lcom/zcplay/ext/performance/RememberedPerformanceButtonPosition;", "liveWidthPx", "liveHeightPx", "buttonWidthPx", "buttonHeightPx", "performanceRectOverlaps", "", "ax", "ay", "aw", "ah", "bx", "by", "bw", "bh", "padPx", "ext-performance"}, k = SoundProfile.V8, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class PerformanceDockKt {
    public static final String DOCK_ENABLED = "performance_carplay_button";

    public static final boolean fpOpPerformanceRectOverlaps(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        return i < (i7 + i5) + i9 && (i + i3) + i9 > i5 && i2 < (i8 + i6) + i9 && (i2 + i4) + i9 > i6;
    }

    public static final Pair<Integer, Integer> fpLocateRememberedPerformancePos(RememberedPerformanceButtonPosition rememberedPerformanceButtonPosition, int i, int i2, int i3, int i4) {
        int iCoerceIn;
        int iCoerceIn2;
        Intrinsics.checkNotNullParameter(rememberedPerformanceButtonPosition, "saved");
        if (i <= 0 || i2 <= 0) {
            return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(rememberedPerformanceButtonPosition.getLeftPx(), 0)), Integer.valueOf(RangesKt.coerceAtLeast(rememberedPerformanceButtonPosition.getTopPx(), 0)));
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i - i3, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i2 - i4, 0);
        if (rememberedPerformanceButtonPosition.getViewWidthPx() > 0 && Math.abs(i - rememberedPerformanceButtonPosition.getViewWidthPx()) > 2) {
            int iRoundToInt = MathKt.roundToInt(Math.min(rememberedPerformanceButtonPosition.getViewWidthPx() * 0.25f, i3 * 2.2f));
            if (rememberedPerformanceButtonPosition.getLeftPx() <= iRoundToInt && rememberedPerformanceButtonPosition.getLeftPx() <= rememberedPerformanceButtonPosition.getRightDistPx()) {
                iCoerceIn = RangesKt.coerceIn(rememberedPerformanceButtonPosition.getLeftPx(), 0, iCoerceAtLeast);
            } else if (rememberedPerformanceButtonPosition.getRightDistPx() <= iRoundToInt) {
                iCoerceIn = RangesKt.coerceIn(iCoerceAtLeast - rememberedPerformanceButtonPosition.getRightDistPx(), 0, iCoerceAtLeast);
            } else {
                iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(RangesKt.coerceIn(rememberedPerformanceButtonPosition.getNormX(), 0.0f, 1.0f) * iCoerceAtLeast), 0, iCoerceAtLeast);
            }
        } else {
            iCoerceIn = RangesKt.coerceIn(rememberedPerformanceButtonPosition.getLeftPx(), 0, iCoerceAtLeast);
        }
        if (rememberedPerformanceButtonPosition.getViewHeightPx() > 0 && Math.abs(i2 - rememberedPerformanceButtonPosition.getViewHeightPx()) > 2) {
            int iRoundToInt2 = MathKt.roundToInt(Math.min(rememberedPerformanceButtonPosition.getViewHeightPx() * 0.25f, i4 * 2.2f));
            if (rememberedPerformanceButtonPosition.getTopPx() <= iRoundToInt2 && rememberedPerformanceButtonPosition.getTopPx() <= rememberedPerformanceButtonPosition.getBottomDistPx()) {
                iCoerceIn2 = RangesKt.coerceIn(rememberedPerformanceButtonPosition.getTopPx(), 0, iCoerceAtLeast2);
            } else if (rememberedPerformanceButtonPosition.getBottomDistPx() <= iRoundToInt2) {
                iCoerceIn2 = RangesKt.coerceIn(iCoerceAtLeast2 - rememberedPerformanceButtonPosition.getBottomDistPx(), 0, iCoerceAtLeast2);
            } else {
                iCoerceIn2 = RangesKt.coerceIn(MathKt.roundToInt(RangesKt.coerceIn(rememberedPerformanceButtonPosition.getNormY(), 0.0f, 1.0f) * iCoerceAtLeast2), 0, iCoerceAtLeast2);
            }
        } else {
            iCoerceIn2 = RangesKt.coerceIn(rememberedPerformanceButtonPosition.getTopPx(), 0, iCoerceAtLeast2);
        }
        return TuplesKt.to(Integer.valueOf(iCoerceIn), Integer.valueOf(iCoerceIn2));
    }
}
