package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: CarPlayDisplayScale.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0005J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlayDisplayScale;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MIN_TENTHS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_TENTHS", "DEFAULT_TENTHS", "MIN_PERCENT", "MAX_PERCENT", "sanitize", "tenths", "label", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "apply", "Lcom/shilapi/xcertplay/airplay/AirPlayDisplayConfig;", "display", "applyPercent", "percent", "scalePixels", "pixels", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayDisplayScale {
    public static final int DEFAULT_TENTHS = 10;
    public static final com.shilapi.xcertplay.airplay.CarPlayDisplayScale INSTANCE = new com.shilapi.xcertplay.airplay.CarPlayDisplayScale();
    public static final int MAX_PERCENT = 160;
    public static final int MAX_TENTHS = 10;
    public static final int MIN_PERCENT = 30;
    public static final int MIN_TENTHS = 3;

    private CarPlayDisplayScale() {
    }

    public final int sanitize(int tenths) {
        return kotlin.ranges.RangesKt.coerceIn(tenths, 3, 10);
    }

    public final java.lang.String label(int tenths) {
        int iSanitize = sanitize(tenths);
        return (iSanitize / 10) + "." + (iSanitize % 10) + "x";
    }

    public final com.shilapi.xcertplay.airplay.AirPlayDisplayConfig apply(com.shilapi.xcertplay.airplay.AirPlayDisplayConfig display, int tenths) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(display, "display");
        int iSanitize = sanitize(tenths);
        return com.shilapi.xcertplay.airplay.AirPlayDisplayConfig.copy$default(display, fpOpScalePixels(display.fpFetchSpanPixels(), iSanitize), fpOpScalePixels(display.fpFetchTallPixels(), iSanitize), null, null, 0, 0, null, null, null, null, null, null, 0, null, false, false, com.shilapi.xcertplay.transport.Iap2LocationMessages.STOP_LOCATION_INFORMATION, null);
    }

    public final com.shilapi.xcertplay.airplay.AirPlayDisplayConfig fpCommitPercent(com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfig, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayDisplayConfig, "display");
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn(i, 30, MAX_PERCENT);
        return com.shilapi.xcertplay.airplay.AirPlayDisplayConfig.copy$default(airPlayDisplayConfig, applyPercent$scale(iCoerceIn, airPlayDisplayConfig.fpFetchSpanPixels()), applyPercent$scale(iCoerceIn, airPlayDisplayConfig.fpFetchTallPixels()), null, null, 0, 0, null, null, null, null, null, null, 0, null, false, false, com.shilapi.xcertplay.transport.Iap2LocationMessages.STOP_LOCATION_INFORMATION, null);
    }

    private static final int applyPercent$scale(int i, int i2) {
        if (i2 <= 0) {
            throw new java.lang.IllegalArgumentException("pixels must be positive".toString());
        }
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast((int) (((((long) i2) * ((long) i)) + 50) / 100), 1);
        return iCoerceAtLeast % 2 == 0 ? iCoerceAtLeast : iCoerceAtLeast + 1;
    }

    private final int fpOpScalePixels(int i, int i2) {
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("pixels must be positive".toString());
        }
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast((int) (((((long) i) * ((long) i2)) + 5) / 10), 1);
        return iCoerceAtLeast % 2 == 0 ? iCoerceAtLeast : iCoerceAtLeast + 1;
    }
}
