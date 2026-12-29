package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BlindSpotUiTheme.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a:\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0000\u001aP\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0000¨\u0006\u0010"}, d2 = {"resolveBlindSpotFloatingWindowBounds", "Lcom/zcplay/ext/blindspot/ResolvedBlindSpotWindowRect;", "saved", "Lcom/zcplay/ext/blindspot/RememberedBlindSpotWindowBounds;", "viewportW", "", "viewportH", "minW", "minH", "marginPx", "computeResizedBlindSpotWindowRect", "startRect", "corner", "Lcom/zcplay/ext/blindspot/BlindSpotResizeCorner;", "dx", "dy", BlindSpotExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotUiThemeKt {

    /* JADX INFO: compiled from: BlindSpotUiTheme.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BlindSpotResizeCorner.values().length];
            try {
                iArr[BlindSpotResizeCorner.BOTTOM_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BlindSpotResizeCorner.BOTTOM_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ResolvedBlindSpotWindowRect fpLocateSideZoneFloatViewportBounds(RememberedBlindSpotWindowBounds rememberedBlindSpotWindowBounds, int i, int i2, int i3, int i4, int i5) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i2, 1);
        int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i5, 0), Math.min(iCoerceAtLeast, iCoerceAtLeast2) / 10);
        int i6 = iCoerceAtMost * 2;
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(iCoerceAtLeast - i6, 1);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(iCoerceAtLeast2 - i6, 1);
        int iCoerceIn = RangesKt.coerceIn(i3, 1, iCoerceAtLeast3);
        int iCoerceIn2 = RangesKt.coerceIn(i4, 1, iCoerceAtLeast4);
        if (rememberedBlindSpotWindowBounds == null || rememberedBlindSpotWindowBounds.getWidthPx() <= 0 || rememberedBlindSpotWindowBounds.getHeightPx() <= 0) {
            int iCoerceIn3 = RangesKt.coerceIn(MathKt.roundToInt(iCoerceAtLeast * 0.56f), iCoerceIn, iCoerceAtLeast3);
            int iCoerceIn4 = RangesKt.coerceIn(MathKt.roundToInt((iCoerceIn3 * 9.0f) / 16.0f), iCoerceIn2, RangesKt.coerceIn(MathKt.roundToInt(iCoerceAtLeast2 * 0.66f), iCoerceIn2, iCoerceAtLeast4));
            int i7 = iCoerceAtLeast - iCoerceIn3;
            int i8 = iCoerceAtLeast2 - iCoerceIn4;
            return new ResolvedBlindSpotWindowRect(RangesKt.coerceIn(MathKt.roundToInt(i7 * 0.56f), iCoerceAtMost, RangesKt.coerceAtLeast(i7 - iCoerceAtMost, iCoerceAtMost)), RangesKt.coerceIn(MathKt.roundToInt(i8 * 0.48f), iCoerceAtMost, RangesKt.coerceAtLeast(i8 - iCoerceAtMost, iCoerceAtMost)), iCoerceIn3, iCoerceIn4);
        }
        float viewportWidthPx = rememberedBlindSpotWindowBounds.getViewportWidthPx() > 0 ? iCoerceAtLeast / rememberedBlindSpotWindowBounds.getViewportWidthPx() : 1.0f;
        float viewportHeightPx = rememberedBlindSpotWindowBounds.getViewportHeightPx() > 0 ? iCoerceAtLeast2 / rememberedBlindSpotWindowBounds.getViewportHeightPx() : 1.0f;
        int iCoerceIn5 = RangesKt.coerceIn(MathKt.roundToInt(rememberedBlindSpotWindowBounds.getWidthPx() * viewportWidthPx), iCoerceIn, iCoerceAtLeast3);
        int iCoerceIn6 = RangesKt.coerceIn(MathKt.roundToInt(rememberedBlindSpotWindowBounds.getHeightPx() * viewportHeightPx), iCoerceIn2, iCoerceAtLeast4);
        return new ResolvedBlindSpotWindowRect(RangesKt.coerceIn(MathKt.roundToInt(rememberedBlindSpotWindowBounds.getLeftPx() * viewportWidthPx), iCoerceAtMost, RangesKt.coerceAtLeast((iCoerceAtLeast - iCoerceIn5) - iCoerceAtMost, iCoerceAtMost)), RangesKt.coerceIn(MathKt.roundToInt(rememberedBlindSpotWindowBounds.getTopPx() * viewportHeightPx), iCoerceAtMost, RangesKt.coerceAtLeast((iCoerceAtLeast2 - iCoerceIn6) - iCoerceAtMost, iCoerceAtMost)), iCoerceIn5, iCoerceIn6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final ResolvedBlindSpotWindowRect fpDeriveResizedSideZoneViewportRect(ResolvedBlindSpotWindowRect resolvedBlindSpotWindowRect, BlindSpotResizeCorner blindSpotResizeCorner, int i, int i2, int i3, int i4, int i5, int i6, int i7) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(resolvedBlindSpotWindowRect, "startRect");
        Intrinsics.checkNotNullParameter(blindSpotResizeCorner, "corner");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i3, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i4, 1);
        int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i7, 0), Math.min(iCoerceAtLeast, iCoerceAtLeast2) / 10);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast((iCoerceAtLeast2 - resolvedBlindSpotWindowRect.getTop()) - iCoerceAtMost, 1);
        int iCoerceIn = RangesKt.coerceIn(resolvedBlindSpotWindowRect.getHeight() + i2, RangesKt.coerceIn(i6, 1, iCoerceAtLeast3), iCoerceAtLeast3);
        int i8 = WhenMappings.$EnumSwitchMapping$0[blindSpotResizeCorner.ordinal()];
        if (i8 == 1) {
            int iCoerceAtLeast4 = RangesKt.coerceAtLeast((iCoerceAtLeast - resolvedBlindSpotWindowRect.getLeft()) - iCoerceAtMost, 1);
            return new ResolvedBlindSpotWindowRect(resolvedBlindSpotWindowRect.getLeft(), resolvedBlindSpotWindowRect.getTop(), RangesKt.coerceIn(resolvedBlindSpotWindowRect.getWidth() + i, RangesKt.coerceIn(i5, 1, iCoerceAtLeast4), iCoerceAtLeast4), iCoerceIn);
        }
        if (i8 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int iCoerceIn2 = RangesKt.coerceIn(resolvedBlindSpotWindowRect.getLeft() + resolvedBlindSpotWindowRect.getWidth(), iCoerceAtMost + 1, iCoerceAtLeast - iCoerceAtMost);
        int iCoerceAtLeast5 = RangesKt.coerceAtLeast(iCoerceIn2 - iCoerceAtMost, 1);
        int iCoerceIn3 = RangesKt.coerceIn(resolvedBlindSpotWindowRect.getWidth() - i, RangesKt.coerceIn(i5, 1, iCoerceAtLeast5), iCoerceAtLeast5);
        return new ResolvedBlindSpotWindowRect(RangesKt.coerceIn(iCoerceIn2 - iCoerceIn3, iCoerceAtMost, RangesKt.coerceAtLeast((iCoerceAtLeast - iCoerceIn3) - iCoerceAtMost, iCoerceAtMost)), resolvedBlindSpotWindowRect.getTop(), iCoerceIn3, iCoerceIn);
    }
}
