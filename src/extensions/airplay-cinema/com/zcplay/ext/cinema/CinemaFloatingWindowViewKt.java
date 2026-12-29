package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaFloatingWindowView.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a:\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0000\u001aP\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0000\u001a8\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0000\u001aP\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0000\u001a\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0000¨\u0006\u001b"}, d2 = {"resolveFloatingWindowBounds", "Lcom/zcplay/ext/cinema/ResolvedCinemaWindowRect;", "saved", "Lcom/zcplay/ext/cinema/RememberedCinemaWindowBounds;", "viewportW", "", "viewportH", "minW", "minH", "marginPx", "computeResizedCinemaWindowRect", "startRect", "corner", "Lcom/zcplay/ext/cinema/CinemaResizeCorner;", "dx", "dy", "computePresetCinemaWindowRect", "presetIndex", "computeAspectSnappedWindowRect", "currentRect", "videoW", "videoH", "rotationDegrees", "cinemaCompactControls", "", "windowWidthPx", "wideMinimumPx", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CinemaFloatingWindowViewKt {

    /* JADX INFO: compiled from: CinemaFloatingWindowView.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CinemaResizeCorner.values().length];
            try {
                iArr[CinemaResizeCorner.BOTTOM_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CinemaResizeCorner.BOTTOM_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean fpTheaterMiniControls(int i, int i2) {
        return i < i2;
    }

    public static final ResolvedCinemaWindowRect fpLocateFloatViewportBounds(RememberedCinemaWindowBounds rememberedCinemaWindowBounds, int i, int i2, int i3, int i4, int i5) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i2, 1);
        int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i5, 0), Math.min(iCoerceAtLeast, iCoerceAtLeast2) / 10);
        int i6 = iCoerceAtMost * 2;
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(iCoerceAtLeast - i6, 1);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(iCoerceAtLeast2 - i6, 1);
        int iCoerceIn = RangesKt.coerceIn(i3, 1, iCoerceAtLeast3);
        int iCoerceIn2 = RangesKt.coerceIn(i4, 1, iCoerceAtLeast4);
        if (rememberedCinemaWindowBounds == null || rememberedCinemaWindowBounds.getWidthPx() <= 0 || rememberedCinemaWindowBounds.getHeightPx() <= 0) {
            int iCoerceIn3 = RangesKt.coerceIn(MathKt.roundToInt(iCoerceAtLeast * 0.62f), iCoerceIn, iCoerceAtLeast3);
            int iCoerceIn4 = RangesKt.coerceIn(MathKt.roundToInt(iCoerceAtLeast2 * 0.7f), iCoerceIn2, iCoerceAtLeast4);
            int i7 = iCoerceAtLeast - iCoerceIn3;
            int i8 = iCoerceAtLeast2 - iCoerceIn4;
            return new ResolvedCinemaWindowRect(RangesKt.coerceIn(MathKt.roundToInt(i7 * 0.56f), iCoerceAtMost, RangesKt.coerceAtLeast(i7 - iCoerceAtMost, iCoerceAtMost)), RangesKt.coerceIn(MathKt.roundToInt(i8 * 0.5f), iCoerceAtMost, RangesKt.coerceAtLeast(i8 - iCoerceAtMost, iCoerceAtMost)), iCoerceIn3, iCoerceIn4);
        }
        float viewportWidthPx = rememberedCinemaWindowBounds.getViewportWidthPx() > 0 ? iCoerceAtLeast / rememberedCinemaWindowBounds.getViewportWidthPx() : 1.0f;
        float viewportHeightPx = rememberedCinemaWindowBounds.getViewportHeightPx() > 0 ? iCoerceAtLeast2 / rememberedCinemaWindowBounds.getViewportHeightPx() : 1.0f;
        int iCoerceIn5 = RangesKt.coerceIn(MathKt.roundToInt(rememberedCinemaWindowBounds.getWidthPx() * viewportWidthPx), iCoerceIn, iCoerceAtLeast3);
        int iCoerceIn6 = RangesKt.coerceIn(MathKt.roundToInt(rememberedCinemaWindowBounds.getHeightPx() * viewportHeightPx), iCoerceIn2, iCoerceAtLeast4);
        return new ResolvedCinemaWindowRect(RangesKt.coerceIn(MathKt.roundToInt(rememberedCinemaWindowBounds.getLeftPx() * viewportWidthPx), iCoerceAtMost, RangesKt.coerceAtLeast((iCoerceAtLeast - iCoerceIn5) - iCoerceAtMost, iCoerceAtMost)), RangesKt.coerceIn(MathKt.roundToInt(rememberedCinemaWindowBounds.getTopPx() * viewportHeightPx), iCoerceAtMost, RangesKt.coerceAtLeast((iCoerceAtLeast2 - iCoerceIn6) - iCoerceAtMost, iCoerceAtMost)), iCoerceIn5, iCoerceIn6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final ResolvedCinemaWindowRect fpDeriveResizedTheaterViewportRect(ResolvedCinemaWindowRect resolvedCinemaWindowRect, CinemaResizeCorner cinemaResizeCorner, int i, int i2, int i3, int i4, int i5, int i6, int i7) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(resolvedCinemaWindowRect, "startRect");
        Intrinsics.checkNotNullParameter(cinemaResizeCorner, "corner");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i3, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i4, 1);
        int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i7, 0), Math.min(iCoerceAtLeast, iCoerceAtLeast2) / 10);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast((iCoerceAtLeast2 - resolvedCinemaWindowRect.getTop()) - iCoerceAtMost, 1);
        int iCoerceIn = RangesKt.coerceIn(resolvedCinemaWindowRect.getHeight() + i2, RangesKt.coerceIn(i6, 1, iCoerceAtLeast3), iCoerceAtLeast3);
        int i8 = WhenMappings.$EnumSwitchMapping$0[cinemaResizeCorner.ordinal()];
        if (i8 == 1) {
            int iCoerceAtLeast4 = RangesKt.coerceAtLeast((iCoerceAtLeast - resolvedCinemaWindowRect.getLeft()) - iCoerceAtMost, 1);
            return new ResolvedCinemaWindowRect(resolvedCinemaWindowRect.getLeft(), resolvedCinemaWindowRect.getTop(), RangesKt.coerceIn(resolvedCinemaWindowRect.getWidth() + i, RangesKt.coerceIn(i5, 1, iCoerceAtLeast4), iCoerceAtLeast4), iCoerceIn);
        }
        if (i8 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int iCoerceIn2 = RangesKt.coerceIn(resolvedCinemaWindowRect.getLeft() + resolvedCinemaWindowRect.getWidth(), iCoerceAtMost + 1, iCoerceAtLeast - iCoerceAtMost);
        int iCoerceAtLeast5 = RangesKt.coerceAtLeast(iCoerceIn2 - iCoerceAtMost, 1);
        int iCoerceIn3 = RangesKt.coerceIn(resolvedCinemaWindowRect.getWidth() - i, RangesKt.coerceIn(i5, 1, iCoerceAtLeast5), iCoerceAtLeast5);
        return new ResolvedCinemaWindowRect(RangesKt.coerceIn(iCoerceIn2 - iCoerceIn3, iCoerceAtMost, RangesKt.coerceAtLeast((iCoerceAtLeast - iCoerceIn3) - iCoerceAtMost, iCoerceAtMost)), resolvedCinemaWindowRect.getTop(), iCoerceIn3, iCoerceIn);
    }

    public static final ResolvedCinemaWindowRect fpDeriveTuneTheaterViewportRect(int i, int i2, int i3, int i4, int i5, int i6) {
        Pair pair;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i2, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i3, 1);
        int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i6, 0), Math.min(iCoerceAtLeast, iCoerceAtLeast2) / 10);
        int i7 = iCoerceAtMost * 2;
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(iCoerceAtLeast - i7, 1);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(iCoerceAtLeast2 - i7, 1);
        int iCoerceIn = RangesKt.coerceIn(i4, 1, iCoerceAtLeast3);
        int iCoerceIn2 = RangesKt.coerceIn(i5, 1, iCoerceAtLeast4);
        int i8 = i % 3;
        if (i8 == 1) {
            pair = TuplesKt.to(Float.valueOf(0.84f), Float.valueOf(0.88f));
        } else if (i8 == 2) {
            pair = TuplesKt.to(Float.valueOf(0.44f), Float.valueOf(0.5f));
        } else {
            pair = TuplesKt.to(Float.valueOf(0.62f), Float.valueOf(0.7f));
        }
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        int iCoerceIn3 = RangesKt.coerceIn(MathKt.roundToInt(iCoerceAtLeast * fFloatValue), iCoerceIn, iCoerceAtLeast3);
        int iCoerceIn4 = RangesKt.coerceIn(MathKt.roundToInt(iCoerceAtLeast2 * fFloatValue2), iCoerceIn2, iCoerceAtLeast4);
        int i9 = iCoerceAtLeast - iCoerceIn3;
        int i10 = iCoerceAtLeast2 - iCoerceIn4;
        return new ResolvedCinemaWindowRect(RangesKt.coerceIn(MathKt.roundToInt(i9 * 0.54f), iCoerceAtMost, RangesKt.coerceAtLeast(i9 - iCoerceAtMost, iCoerceAtMost)), RangesKt.coerceIn(MathKt.roundToInt(i10 * 0.5f), iCoerceAtMost, RangesKt.coerceAtLeast(i10 - iCoerceAtMost, iCoerceAtMost)), iCoerceIn3, iCoerceIn4);
    }

    public static final ResolvedCinemaWindowRect fpDeriveAspectSnappedViewportRect(ResolvedCinemaWindowRect resolvedCinemaWindowRect, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(resolvedCinemaWindowRect, "currentRect");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i4, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i5, 1);
        int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i8, 0), Math.min(iCoerceAtLeast, iCoerceAtLeast2) / 10);
        int i9 = iCoerceAtMost * 2;
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(iCoerceAtLeast - i9, 1);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(iCoerceAtLeast2 - i9, 1);
        int iCoerceIn = RangesKt.coerceIn(i6, 1, iCoerceAtLeast3);
        int iCoerceIn2 = RangesKt.coerceIn(i7, 1, iCoerceAtLeast4);
        int iFpCanonTheaterRotationDegrees = CinemaUiViewsKt.fpCanonTheaterRotationDegrees(i3);
        float fCoerceAtLeast = RangesKt.coerceAtLeast((iFpCanonTheaterRotationDegrees == 90 || iFpCanonTheaterRotationDegrees == 270) ? i2 : i, 1);
        if (iFpCanonTheaterRotationDegrees != 90 && iFpCanonTheaterRotationDegrees != 270) {
            i = i2;
        }
        float fCoerceAtLeast2 = fCoerceAtLeast / RangesKt.coerceAtLeast(i, 1);
        int iCoerceIn3 = RangesKt.coerceIn(resolvedCinemaWindowRect.getWidth(), iCoerceIn, iCoerceAtLeast3);
        int iCoerceIn4 = RangesKt.coerceIn(resolvedCinemaWindowRect.getHeight(), iCoerceIn2, iCoerceAtLeast4);
        float f = iCoerceIn3;
        float f2 = iCoerceIn4;
        if (fCoerceAtLeast2 > f / f2) {
            iCoerceIn4 = MathKt.roundToInt(f / fCoerceAtLeast2);
        } else {
            iCoerceIn3 = MathKt.roundToInt(f2 * fCoerceAtLeast2);
        }
        int iCoerceIn5 = RangesKt.coerceIn(iCoerceIn3, iCoerceIn, iCoerceAtLeast3);
        int iCoerceIn6 = RangesKt.coerceIn(iCoerceIn4, iCoerceIn2, iCoerceAtLeast4);
        return new ResolvedCinemaWindowRect(RangesKt.coerceIn(MathKt.roundToInt((resolvedCinemaWindowRect.getLeft() + (resolvedCinemaWindowRect.getWidth() / 2.0f)) - (iCoerceIn5 / 2.0f)), iCoerceAtMost, RangesKt.coerceAtLeast((iCoerceAtLeast - iCoerceIn5) - iCoerceAtMost, iCoerceAtMost)), RangesKt.coerceIn(MathKt.roundToInt((resolvedCinemaWindowRect.getTop() + (resolvedCinemaWindowRect.getHeight() / 2.0f)) - (iCoerceIn6 / 2.0f)), iCoerceAtMost, RangesKt.coerceAtLeast((iCoerceAtLeast2 - iCoerceIn6) - iCoerceAtMost, iCoerceAtMost)), iCoerceIn5, iCoerceIn6);
    }
}
