package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BlindSpotHudProjectionLayout.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000\u001a\"\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0001H\u0000\u001a\"\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0000¨\u0006\u0013"}, d2 = {"usesBlindSpotHudProjection", "", "displayId", "", "physicalWidth", "physicalHeight", "name", "", "note", "blindSpotHudBounds", "Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;", "width", "height", "onLeft", "blindSpotHudFrame", "blindSpotHudRadius", "", "w", "h", BlindSpotExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotHudProjectionLayoutKt {
    private static final boolean usesBlindSpotHudProjection$nearMode(int i, float f, int i2, int i3, int i4) {
        return ((float) Math.abs(i - i3)) <= ((float) i3) * f && ((float) Math.abs(i2 - i4)) <= ((float) i4) * f;
    }

    public static final boolean fpUsesSideZoneHudProjection(int i, int i2, int i3, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "note");
        if (i <= 0 || i3 <= 0 || i2 <= i3 || i2 > 1280 * 1.01f || i3 > 640 * 1.01f) {
            return false;
        }
        return usesBlindSpotHudProjection$nearMode(i2, 0.01f, i3, 1280, 640) || usesBlindSpotHudProjection$nearMode(i2, 0.01f, i3, 1024, 576) || usesBlindSpotHudProjection$hudLabel(str) || usesBlindSpotHudProjection$hudLabel(str2);
    }

    private static final boolean usesBlindSpotHudProjection$hudLabel(String str) {
        String str2 = str;
        return StringsKt.contains(str2, "HUD", true) || StringsKt.contains$default(str2, "抬头", false, 2, (Object) null) || StringsKt.contains$default(str2, "抬显", false, 2, (Object) null);
    }

    public static /* synthetic */ BlindSpotViewportRect blindSpotHudBounds$default(int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = false;
        }
        return fpSideZoneHudBounds(i, i2, z);
    }

    public static final BlindSpotViewportRect fpSideZoneHudBounds(int i, int i2, boolean z) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i2, 1);
        float f = iCoerceAtLeast;
        float f2 = 0.32f * f * 0.76f;
        int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(f2), 1, iCoerceAtLeast);
        int iCoerceIn2 = RangesKt.coerceIn(MathKt.roundToInt((f * 0.83f) + (iCoerceIn / 2.0f)), iCoerceIn, iCoerceAtLeast);
        int iCoerceIn3 = RangesKt.coerceIn(MathKt.roundToInt(f2 * 1.3f), 1, iCoerceIn2);
        float f3 = iCoerceAtLeast2;
        int iCoerceIn4 = RangesKt.coerceIn(MathKt.roundToInt(0.45f * f3 * 0.76f), 1, iCoerceAtLeast2);
        return new BlindSpotViewportRect(z ? iCoerceAtLeast - iCoerceIn2 : iCoerceIn2 - iCoerceIn3, RangesKt.coerceIn(MathKt.roundToInt((f3 * 0.48f) - (iCoerceIn4 / 2.0f)), 0, iCoerceAtLeast2 - iCoerceIn4), iCoerceIn3, iCoerceIn4);
    }

    public static /* synthetic */ BlindSpotViewportRect blindSpotHudFrame$default(int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = false;
        }
        return fpSideZoneHudSlice(i, i2, z);
    }

    public static final BlindSpotViewportRect fpSideZoneHudSlice(int i, int i2, boolean z) {
        return new BlindSpotHudPlane(RangesKt.coerceAtLeast(i, 1), RangesKt.coerceAtLeast(i2, 1)).fpBaseSlice(z);
    }

    public static final float fpSideZoneHudRadius(int i, int i2) {
        return Math.min(i, i2) * 0.065f;
    }
}
