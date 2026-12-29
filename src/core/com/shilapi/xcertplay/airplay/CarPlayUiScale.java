package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: CarPlayUiScale.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlayUiScale;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DEFAULT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "presets", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getPresets", "()Ljava/util/List;", "sanitize", "percent", "label", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "apply", "Lcom/shilapi/xcertplay/airplay/AirPlayDisplayConfig;", "display", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayUiScale {
    public static final int DEFAULT = 100;
    public static final com.shilapi.xcertplay.airplay.CarPlayUiScale INSTANCE = new com.shilapi.xcertplay.airplay.CarPlayUiScale();
    private static final java.util.List<java.lang.Integer> presets = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{75, 85, 100, 115});

    private CarPlayUiScale() {
    }

    public final java.util.List<java.lang.Integer> fpFetchPresets() {
        return presets;
    }

    public final int sanitize(int percent) {
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(percent);
        if (!presets.contains(java.lang.Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 100;
    }

    public final java.lang.String label(int percent) {
        int iSanitize = sanitize(percent);
        if (iSanitize == 75) {
            return "Smaller";
        }
        if (iSanitize == 85) {
            return "Small";
        }
        if (iSanitize == 115) {
            return "Large";
        }
        return "Default";
    }

    public final com.shilapi.xcertplay.airplay.AirPlayDisplayConfig apply(com.shilapi.xcertplay.airplay.AirPlayDisplayConfig display, int percent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(display, "display");
        int iSanitize = sanitize(percent);
        if (iSanitize != 100) {
            if (display.fpFetchSpanPixels() <= 0 || display.fpFetchTallPixels() <= 0) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            int iApply$pixels = apply$pixels(iSanitize, display.fpFetchSpanPixels());
            int iApply$pixels2 = apply$pixels(iSanitize, display.fpFetchTallPixels());
            if (iSanitize >= 100 || (java.lang.Math.max(iApply$pixels, iApply$pixels2) <= 3840 && java.lang.Math.min(iApply$pixels, iApply$pixels2) <= 2160)) {
                return com.shilapi.xcertplay.airplay.AirPlayDisplayConfig.copy$default(display, iApply$pixels, iApply$pixels2, null, null, 0, 0, apply$insets(iApply$pixels2, display, iApply$pixels, display.fpFetchWidgetArea()), apply$insets(iApply$pixels2, display, iApply$pixels, display.fpFetchGuardedArea()), null, null, null, null, 0, null, false, false, 65340, null);
            }
        }
        return display;
    }

    private static final int apply$pixels(int i, int i2) {
        long j = ((((long) i2) * ((long) 100)) / ((long) i)) + 1;
        long j2 = 2;
        return (int) ((j / j2) * j2);
    }

    private static final com.shilapi.xcertplay.airplay.AirPlayInsets apply$insets(int i, com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfig, int i2, com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets) {
        if (airPlayInsets == null) {
            return null;
        }
        double d = i;
        double d2 = i2;
        return airPlayInsets.copy(kotlin.math.MathKt.roundToInt((((double) airPlayInsets.getTop()) * d) / ((double) airPlayDisplayConfig.fpFetchTallPixels())), kotlin.math.MathKt.roundToInt((((double) airPlayInsets.getBottom()) * d) / ((double) airPlayDisplayConfig.fpFetchTallPixels())), kotlin.math.MathKt.roundToInt((((double) airPlayInsets.getLeft()) * d2) / ((double) airPlayDisplayConfig.fpFetchSpanPixels())), kotlin.math.MathKt.roundToInt((((double) airPlayInsets.getRight()) * d2) / ((double) airPlayDisplayConfig.fpFetchSpanPixels())));
    }
}
