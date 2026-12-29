package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayDisplaySettings.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J6\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u000eJ\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010 \u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J(\u0010!\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayDisplaySettings;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MIN_FPS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_FPS", "FPS_STEP", "DEFAULT_FPS", "MIN_WIDTH_PHYSICAL_MM", "MAX_WIDTH_PHYSICAL_MM", "WIDTH_PHYSICAL_MM_STEP", "DEFAULT_WIDTH_PHYSICAL_MM", "DEFAULT_PHYSICAL_SIZE_BASIS", "Lcom/shilapi/xcertplay/airplay/AirPlayPhysicalSizeBasis;", "getDEFAULT_PHYSICAL_SIZE_BASIS", "()Lcom/shilapi/xcertplay/airplay/AirPlayPhysicalSizeBasis;", "MIN_REPORTED_PHYSICAL_MM", "MAX_REPORTED_PHYSICAL_MM", "sanitizeFps", "value", "sanitizeWidthPhysicalMm", "sanitizeReportedPhysicalMm", "resolvePhysicalSizeMm", "Lcom/shilapi/xcertplay/airplay/AirPlayPhysicalSizeMm;", "currentWidthPixels", "currentHeightPixels", "maximumWidthPixels", "maximumHeightPixels", "referenceMillimeters", "basis", "fpsProgress", "widthPhysicalMmProgress", "snapToStep", "minimum", "maximum", "step", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayDisplaySettings {
    public static final int DEFAULT_FPS = 60;
    public static final int DEFAULT_WIDTH_PHYSICAL_MM = 200;
    public static final int FPS_STEP = 5;
    public static final int MAX_FPS = 60;
    public static final int MAX_REPORTED_PHYSICAL_MM = 2000;
    public static final int MAX_WIDTH_PHYSICAL_MM = 400;
    public static final int MIN_FPS = 30;
    public static final int MIN_REPORTED_PHYSICAL_MM = 1;
    public static final int MIN_WIDTH_PHYSICAL_MM = 100;
    public static final int WIDTH_PHYSICAL_MM_STEP = 5;
    public static final com.shilapi.xcertplay.airplay.AirPlayDisplaySettings INSTANCE = new com.shilapi.xcertplay.airplay.AirPlayDisplaySettings();
    private static final com.shilapi.xcertplay.airplay.AirPlayPhysicalSizeBasis DEFAULT_PHYSICAL_SIZE_BASIS = com.shilapi.xcertplay.airplay.AirPlayPhysicalSizeBasis.WIDTH;

    /* JADX INFO: compiled from: AirPlayDisplaySettings.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.airplay.AirPlayPhysicalSizeBasis.values().length];
            try {
                iArr[com.shilapi.xcertplay.airplay.AirPlayPhysicalSizeBasis.WIDTH.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.airplay.AirPlayPhysicalSizeBasis.HEIGHT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AirPlayDisplaySettings() {
    }

    public final com.shilapi.xcertplay.airplay.AirPlayPhysicalSizeBasis fpFetchBasis() {
        return DEFAULT_PHYSICAL_SIZE_BASIS;
    }

    public final int fpOpSanitizeFps(int i) {
        return fpOpSnapToStep(i, 30, 60, 5);
    }

    public final int fpSanitizeSpanPhysicalMm(int i) {
        return fpOpSnapToStep(i, 100, 400, 5);
    }

    public final int fpOpSanitizeReportedPhysicalMm(int i) {
        return kotlin.ranges.RangesKt.coerceIn(i, 1, 2000);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.shilapi.xcertplay.airplay.AirPlayPhysicalSizeMm fpLocatePhysicalDimMm(int i, int i2, int i3, int i4, int i5, com.shilapi.xcertplay.airplay.AirPlayPhysicalSizeBasis airPlayPhysicalSizeBasis) throws kotlin.NoWhenBranchMatchedException {
        double d;
        double d2;
        double d3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayPhysicalSizeBasis, "basis");
        if (i <= 0 || i2 <= 0) {
            throw new java.lang.IllegalArgumentException("Current display dimensions must be positive".toString());
        }
        if (i3 <= 0 || i4 <= 0) {
            throw new java.lang.IllegalArgumentException("Maximum display dimensions must be positive".toString());
        }
        int i6 = com.shilapi.xcertplay.airplay.AirPlayDisplaySettings.WhenMappings.$EnumSwitchMapping$0[airPlayPhysicalSizeBasis.ordinal()];
        if (i6 == 1) {
            d = i;
            d2 = i3;
        } else {
            if (i6 != 2) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            d = i2;
            d2 = i4;
        }
        double dCoerceAtLeast = ((double) kotlin.ranges.RangesKt.coerceAtLeast(i5, 1)) * (d / d2);
        int i7 = com.shilapi.xcertplay.airplay.AirPlayDisplaySettings.WhenMappings.$EnumSwitchMapping$0[airPlayPhysicalSizeBasis.ordinal()];
        if (i7 == 1) {
            d3 = (((double) i2) * dCoerceAtLeast) / ((double) i);
        } else {
            if (i7 != 2) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            d3 = dCoerceAtLeast;
            dCoerceAtLeast = (((double) i) * dCoerceAtLeast) / ((double) i2);
        }
        return new com.shilapi.xcertplay.airplay.AirPlayPhysicalSizeMm(fpOpSanitizeReportedPhysicalMm((int) java.lang.Math.round(dCoerceAtLeast)), fpOpSanitizeReportedPhysicalMm((int) java.lang.Math.round(d3)));
    }

    public final int fpOpFpsProgress(int i) {
        return (fpOpSanitizeFps(i) - 30) / 5;
    }

    public final int fpSpanPhysicalMmProgress(int i) {
        return (fpSanitizeSpanPhysicalMm(i) - 100) / 5;
    }

    private final int fpOpSnapToStep(int i, int i2, int i3, int i4) {
        return ((((kotlin.ranges.RangesKt.coerceIn(i, i2, i3) - i2) + (i4 / 2)) / i4) * i4) + i2;
    }
}
