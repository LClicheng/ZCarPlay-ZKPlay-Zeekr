package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaFloatingOverlayView.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\u001a<\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0000\u001aR\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u0002H\u0000¨\u0006\u0014"}, d2 = {"resolveRememberedCinemaPosition", "Lkotlin/Pair;", "", "saved", "Lcom/zcplay/ext/cinema/RememberedCinemaButtonPosition;", "liveWidthPx", "liveHeightPx", "buttonWidthPx", "buttonHeightPx", "cinemaRectOverlaps", "", "ax", "ay", "aw", "ah", "bx", "by", "bw", "bh", "padPx", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CinemaFloatingOverlayViewKt {
    public static final boolean fpTheaterRectOverlaps(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        return i < (i7 + i5) + i9 && (i + i3) + i9 > i5 && i2 < (i8 + i6) + i9 && (i2 + i4) + i9 > i6;
    }

    public static final Pair<Integer, Integer> fpLocateRememberedTheaterPos(RememberedCinemaButtonPosition rememberedCinemaButtonPosition, int i, int i2, int i3, int i4) {
        int iCoerceIn;
        int iCoerceIn2;
        Intrinsics.checkNotNullParameter(rememberedCinemaButtonPosition, "saved");
        if (i <= 0 || i2 <= 0) {
            return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(rememberedCinemaButtonPosition.getLeftPx(), 0)), Integer.valueOf(RangesKt.coerceAtLeast(rememberedCinemaButtonPosition.getTopPx(), 0)));
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i - i3, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i2 - i4, 0);
        if (rememberedCinemaButtonPosition.getViewWidthPx() > 0 && Math.abs(i - rememberedCinemaButtonPosition.getViewWidthPx()) > 2) {
            int iRoundToInt = MathKt.roundToInt(Math.min(rememberedCinemaButtonPosition.getViewWidthPx() * 0.25f, i3 * 2.2f));
            if (rememberedCinemaButtonPosition.getLeftPx() <= iRoundToInt && rememberedCinemaButtonPosition.getLeftPx() <= rememberedCinemaButtonPosition.getRightDistPx()) {
                iCoerceIn = RangesKt.coerceIn(rememberedCinemaButtonPosition.getLeftPx(), 0, iCoerceAtLeast);
            } else if (rememberedCinemaButtonPosition.getRightDistPx() <= iRoundToInt) {
                iCoerceIn = RangesKt.coerceIn(iCoerceAtLeast - rememberedCinemaButtonPosition.getRightDistPx(), 0, iCoerceAtLeast);
            } else {
                iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(RangesKt.coerceIn(rememberedCinemaButtonPosition.getNormX(), 0.0f, 1.0f) * iCoerceAtLeast), 0, iCoerceAtLeast);
            }
        } else {
            iCoerceIn = RangesKt.coerceIn(rememberedCinemaButtonPosition.getLeftPx(), 0, iCoerceAtLeast);
        }
        if (rememberedCinemaButtonPosition.getViewHeightPx() > 0 && Math.abs(i2 - rememberedCinemaButtonPosition.getViewHeightPx()) > 2) {
            int iRoundToInt2 = MathKt.roundToInt(Math.min(rememberedCinemaButtonPosition.getViewHeightPx() * 0.25f, i4 * 2.2f));
            if (rememberedCinemaButtonPosition.getTopPx() <= iRoundToInt2 && rememberedCinemaButtonPosition.getTopPx() <= rememberedCinemaButtonPosition.getBottomDistPx()) {
                iCoerceIn2 = RangesKt.coerceIn(rememberedCinemaButtonPosition.getTopPx(), 0, iCoerceAtLeast2);
            } else if (rememberedCinemaButtonPosition.getBottomDistPx() <= iRoundToInt2) {
                iCoerceIn2 = RangesKt.coerceIn(iCoerceAtLeast2 - rememberedCinemaButtonPosition.getBottomDistPx(), 0, iCoerceAtLeast2);
            } else {
                iCoerceIn2 = RangesKt.coerceIn(MathKt.roundToInt(RangesKt.coerceIn(rememberedCinemaButtonPosition.getNormY(), 0.0f, 1.0f) * iCoerceAtLeast2), 0, iCoerceAtLeast2);
            }
        } else {
            iCoerceIn2 = RangesKt.coerceIn(rememberedCinemaButtonPosition.getTopPx(), 0, iCoerceAtLeast2);
        }
        return TuplesKt.to(Integer.valueOf(iCoerceIn), Integer.valueOf(iCoerceIn2));
    }
}
