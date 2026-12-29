package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: SafeArea.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J \u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007J.\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007J0\u0010\u0014\u001a\u00020\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007J \u0010\u0018\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J \u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002J \u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0002¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlaySafeArea;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "full", "Lcom/shilapi/xcertplay/airplay/SafeAreaRect;", "widthPixels", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "heightPixels", "default", "resolve", "mapping", "activityWidthPixels", "activityHeightPixels", "scaleRect", "rect", "sourceWidthPixels", "sourceHeightPixels", "targetWidthPixels", "targetHeightPixels", "toInsets", "Lcom/shilapi/xcertplay/airplay/AirPlayInsets;", "displayWidthPixels", "displayHeightPixels", "alignDimensionsToEven", "scaleCoordinate", "coordinate", "source", "target", "roundFraction", "value", "numerator", "denominator", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlaySafeArea {
    public static final com.shilapi.xcertplay.airplay.AirPlaySafeArea INSTANCE = new com.shilapi.xcertplay.airplay.AirPlaySafeArea();

    private AirPlaySafeArea() {
    }

    public final com.shilapi.xcertplay.airplay.SafeAreaRect full(int widthPixels, int heightPixels) {
        if (widthPixels <= 0 || heightPixels <= 0) {
            throw new java.lang.IllegalArgumentException("Activity dimensions must be positive".toString());
        }
        return new com.shilapi.xcertplay.airplay.SafeAreaRect(0, 0, widthPixels, heightPixels);
    }

    /* JADX INFO: renamed from: default, reason: not valid java name */
    public final com.shilapi.xcertplay.airplay.SafeAreaRect m470default(int widthPixels, int heightPixels) {
        if (widthPixels <= 0 || heightPixels <= 0) {
            throw new java.lang.IllegalArgumentException("Activity dimensions must be positive".toString());
        }
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn(fpOpRoundFraction(widthPixels, 1, 4), 0, widthPixels - 1);
        int iCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(fpOpRoundFraction(heightPixels, 1, 4), 0, heightPixels - 1);
        return new com.shilapi.xcertplay.airplay.SafeAreaRect(iCoerceIn, iCoerceIn2, kotlin.ranges.RangesKt.coerceIn(fpOpRoundFraction(widthPixels, 3, 4), iCoerceIn + 1, widthPixels), kotlin.ranges.RangesKt.coerceIn(fpOpRoundFraction(heightPixels, 3, 4), iCoerceIn2 + 1, heightPixels));
    }

    public final com.shilapi.xcertplay.airplay.SafeAreaRect resolve(com.shilapi.xcertplay.airplay.SafeAreaRect mapping, int activityWidthPixels, int activityHeightPixels) {
        com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRectFpBoundTo;
        return (mapping == null || (safeAreaRectFpBoundTo = mapping.fpBoundTo(activityWidthPixels, activityHeightPixels)) == null) ? full(activityWidthPixels, activityHeightPixels) : safeAreaRectFpBoundTo;
    }

    public final com.shilapi.xcertplay.airplay.SafeAreaRect fpOpScaleRect(com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect, int i, int i2, int i3, int i4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(safeAreaRect, "rect");
        if (i <= 0 || i2 <= 0) {
            throw new java.lang.IllegalArgumentException("Source dimensions must be positive".toString());
        }
        if (i3 <= 0 || i4 <= 0) {
            throw new java.lang.IllegalArgumentException("Target dimensions must be positive".toString());
        }
        com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRectFpBoundTo = safeAreaRect.fpBoundTo(i, i2);
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn(fpOpScaleCoordinate(safeAreaRectFpBoundTo.getLeft(), i, i3), 0, i3 - 1);
        int iCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(fpOpScaleCoordinate(safeAreaRectFpBoundTo.getTop(), i2, i4), 0, i4 - 1);
        return new com.shilapi.xcertplay.airplay.SafeAreaRect(iCoerceIn, iCoerceIn2, kotlin.ranges.RangesKt.coerceIn(fpOpScaleCoordinate(safeAreaRectFpBoundTo.getRight(), i, i3), iCoerceIn + 1, i3), kotlin.ranges.RangesKt.coerceIn(fpOpScaleCoordinate(safeAreaRectFpBoundTo.getBottom(), i2, i4), iCoerceIn2 + 1, i4));
    }

    public final com.shilapi.xcertplay.airplay.AirPlayInsets fpOpToInsets(com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect, int i, int i2, int i3, int i4) {
        if (i <= 0 || i2 <= 0) {
            throw new java.lang.IllegalArgumentException("Activity dimensions must be positive".toString());
        }
        if (i3 <= 0 || i4 <= 0) {
            throw new java.lang.IllegalArgumentException("Display dimensions must be positive".toString());
        }
        com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRectResolve = resolve(safeAreaRect, i, i2);
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn(fpOpScaleCoordinate(safeAreaRectResolve.getLeft(), i, i3), 0, i3 - 1);
        int iCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(fpOpScaleCoordinate(safeAreaRectResolve.getTop(), i2, i4), 0, i4 - 1);
        com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRectFpOpAlignDimensionsToEven = fpOpAlignDimensionsToEven(new com.shilapi.xcertplay.airplay.SafeAreaRect(iCoerceIn, iCoerceIn2, kotlin.ranges.RangesKt.coerceIn(fpOpScaleCoordinate(safeAreaRectResolve.getRight(), i, i3), iCoerceIn + 1, i3), kotlin.ranges.RangesKt.coerceIn(fpOpScaleCoordinate(safeAreaRectResolve.getBottom(), i2, i4), iCoerceIn2 + 1, i4)), i3, i4);
        return new com.shilapi.xcertplay.airplay.AirPlayInsets(safeAreaRectFpOpAlignDimensionsToEven.getTop(), i4 - safeAreaRectFpOpAlignDimensionsToEven.getBottom(), safeAreaRectFpOpAlignDimensionsToEven.getLeft(), i3 - safeAreaRectFpOpAlignDimensionsToEven.getRight());
    }

    private final com.shilapi.xcertplay.airplay.SafeAreaRect fpOpAlignDimensionsToEven(com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect, int i, int i2) {
        int left = safeAreaRect.getLeft();
        int top = safeAreaRect.getTop();
        int right = safeAreaRect.getRight();
        int bottom = safeAreaRect.getBottom();
        if ((right - left) % 2 != 0) {
            if (right < i) {
                right++;
            } else {
                left--;
            }
        }
        if ((bottom - top) % 2 != 0) {
            if (bottom < i2) {
                bottom++;
            } else {
                top--;
            }
        }
        return new com.shilapi.xcertplay.airplay.SafeAreaRect(kotlin.ranges.RangesKt.coerceIn(left, 0, i - 1), kotlin.ranges.RangesKt.coerceIn(top, 0, i2 - 1), kotlin.ranges.RangesKt.coerceIn(right, left + 1, i), kotlin.ranges.RangesKt.coerceIn(bottom, top + 1, i2));
    }

    private final int fpOpScaleCoordinate(int i, int i2, int i3) {
        long j = ((long) i) * ((long) i3);
        long j2 = i2;
        return (int) ((j + (j2 / 2)) / j2);
    }

    private final int fpOpRoundFraction(int i, int i2, int i3) {
        long j = ((long) i) * ((long) i2);
        long j2 = i3;
        return (int) ((j + (j2 / 2)) / j2);
    }
}
