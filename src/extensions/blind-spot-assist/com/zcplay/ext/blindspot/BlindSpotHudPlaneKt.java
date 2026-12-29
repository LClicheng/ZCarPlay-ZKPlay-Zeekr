package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotHudPlane.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"encodeHudFrame", "", "Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;", BlindSpotExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotHudPlaneKt {
    public static final String fpPackHudSlice(BlindSpotViewportRect blindSpotViewportRect) {
        Intrinsics.checkNotNullParameter(blindSpotViewportRect, "<this>");
        return blindSpotViewportRect.getLeft() + "," + blindSpotViewportRect.getTop() + "," + blindSpotViewportRect.getWidth() + "," + blindSpotViewportRect.getHeight();
    }
}
