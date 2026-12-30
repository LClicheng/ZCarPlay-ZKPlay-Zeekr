package com.shilapi.xcertplay;

/**
 * Split-screen scaling and responsive layout math (pure JVM, zero Android dependencies).
 * Prevents integer-division scaling jumps on 2560x1464 Zeekr 8295 displays, caps auto scale
 * so 2/3 split screen never zooms larger than full screen, and keeps 1/3 portrait split screen
 * in compact single-column mode.
 */
public final class SplitScreenPolicy {
    public static final int AUTO_BASE_SW_DP = 720;
    public static final float MAX_AUTO_SCALE = 1.5f;
    public static final int LANDSCAPE_WIDE_THRESHOLD_DP = 960;
    public static final int LANDSCAPE_MIN_EFFECTIVE_WIDTH_DP = 880;
    public static final int COMPACT_PORTRAIT_MAX_WIDTH_DP = 960;
    public static final int DSP_WIDE_MIN_WIDTH_DP = 1040;
    public static final int DSP_CONTOUR_TWO_COL_MIN_WIDTH_DP = 620;
    public static final int CINEMA_WIDE_MIN_WIDTH_DP = 760;
    public static final double CARPLAY_MAX_ASPECT_MISMATCH = 1.25d;

    private SplitScreenPolicy() {
    }

    /** Computes interface scale without integer-division jump, capping Auto mode at 1.5x. */
    public static float fpComputeScale(int choice, int smallestWidthDp) {
        return fpComputeScale(choice, smallestWidthDp, 0, 0);
    }

    /**
     * Computes interface scale capping Auto mode at 1.5x and preventing wide landscape
     * split-screen windows (e.g., 1650-1700x1464 at 240dpi) from scaling below 880dp width.
     */
    public static float fpComputeScale(int choice, int smallestWidthDp, int screenWidthDp, int screenHeightDp) {
        if (choice != 0) {
            return choice / 100.0f;
        }
        if (smallestWidthDp <= AUTO_BASE_SW_DP) {
            return 1.0f;
        }
        float scale = Math.min(((float) smallestWidthDp) / ((float) AUTO_BASE_SW_DP), MAX_AUTO_SCALE);
        if (screenHeightDp > 0 && screenWidthDp >= screenHeightDp && screenWidthDp >= LANDSCAPE_WIDE_THRESHOLD_DP) {
            scale = Math.min(scale, ((float) screenWidthDp) / ((float) LANDSCAPE_MIN_EFFECTIVE_WIDTH_DP));
        }
        return Math.max(1.0f, scale);
    }

    /** Computes extension overlay/page auto scale from live window dimensions in px. */
    public static float fpComputeWindowAutoScale(int choice, int widthPx, int heightPx, float rawDensity) {
        float safeDensity = Math.max(rawDensity, 0.75f);
        if (choice == 100 || choice == 125 || choice == 150 || choice == 200) {
            return choice / 100.0f;
        }
        if (widthPx <= 0 || heightPx <= 0) {
            return 1.0f;
        }
        float widthDp = ((float) widthPx) / safeDensity;
        float heightDp = ((float) heightPx) / safeDensity;
        float minDp = Math.min(widthDp, heightDp);
        if (minDp <= (float) AUTO_BASE_SW_DP) {
            return 1.0f;
        }
        float scale = Math.min(Math.max(minDp / (float) AUTO_BASE_SW_DP, 1.0f), MAX_AUTO_SCALE);
        if (widthDp >= heightDp && widthDp >= (float) LANDSCAPE_WIDE_THRESHOLD_DP) {
            scale = Math.min(scale, widthDp / (float) LANDSCAPE_MIN_EFFECTIVE_WIDTH_DP);
        }
        return Math.max(1.0f, scale);
    }

    /**
     * Converts reported Configuration dp bounds back to system-density dp when Android reports
     * metrics scaled by an Activity's overridden densityDpi, preventing resize feedback loops.
     * Returns {screenWidthDp, screenHeightDp, smallestScreenWidthDp}.
     */
    public static int[] fpRescaleDpToSystemDensity(
            int screenWidthDp,
            int screenHeightDp,
            int smallestWidthDp,
            int reportedDensityDpi,
            int systemDensityDpi) {
        if (reportedDensityDpi <= 0 || systemDensityDpi <= 0 || reportedDensityDpi == systemDensityDpi) {
            return new int[] { screenWidthDp, screenHeightDp, smallestWidthDp };
        }
        float factor = ((float) reportedDensityDpi) / ((float) systemDensityDpi);
        return new int[] {
                screenWidthDp > 0 ? Math.round(screenWidthDp * factor) : screenWidthDp,
                screenHeightDp > 0 ? Math.round(screenHeightDp * factor) : screenHeightDp,
                smallestWidthDp > 0 ? Math.round(smallestWidthDp * factor) : smallestWidthDp
        };
    }

    /** Identifies narrow portrait 1/3 split-screen strips even when user forced 100% scale. */
    public static boolean fpIsCompactPortraitSplit(int widthDp, int heightDp) {
        return widthDp > 0 && heightDp > widthDp && widthDp < COMPACT_PORTRAIT_MAX_WIDTH_DP;
    }

    /** Mirrors SettingsLayoutPolicy.isExpanded with the compact portrait split-screen guard. */
    public static boolean fpIsExpanded(int widthDp, int heightDp, float fontScale) {
        if (fpIsCompactPortraitSplit(widthDp, heightDp)) {
            return false;
        }
        float safeFont = Math.max(fontScale, 1.0f);
        return ((float) widthDp) >= 840.0f * safeFont && heightDp >= 400;
    }

    /** Determines whether HeroActionsRow should stack Connect/Disconnect buttons vertically. */
    public static boolean fpShouldStackHeroActions(
            boolean wideOrArt,
            int availableWidthPx,
            int connectMeasuredWidthPx,
            int disconnectMeasuredWidthPx,
            int gapPx) {
        if (wideOrArt || availableWidthPx <= 0 || availableWidthPx == Integer.MAX_VALUE) {
            return false;
        }
        int neededPerButton = Math.max(connectMeasuredWidthPx, disconnectMeasuredWidthPx);
        return (neededPerButton * 2) + gapPx > availableWidthPx;
    }

    /** Computes aspect-ratio distance matching CarPlayViewAreas. */
    public static double fpAspectDistance(int areaW, int areaH, int winW, int winH) {
        if (areaW <= 0 || areaH <= 0 || winW <= 0 || winH <= 0) {
            return Double.POSITIVE_INFINITY;
        }
        double areaRatio = ((double) areaW) / ((double) areaH);
        double winRatio = ((double) winW) / ((double) winH);
        return Math.abs(Math.log(areaRatio / winRatio));
    }

    public static boolean fpAspectFitsCarPlay(int areaW, int areaH, int winW, int winH) {
        return fpAspectDistance(areaW, areaH, winW, winH) <= Math.log(CARPLAY_MAX_ASPECT_MISMATCH);
    }

    /** Computes resized dialog pixel bounds matching per-dialog ratios and optional maxWidthDp. */
    public static int[] fpComputeDialogSizePx(
            int winW,
            int winH,
            float density,
            float wideWidthRatio,
            float narrowWidthRatio,
            int maxWidthDp,
            float heightRatio) {
        float safeDensity = Math.max(density, 0.75f);
        int safeW = Math.max(winW, 320);
        int safeH = Math.max(winH, 240);
        boolean wide = (((float) safeW) / safeDensity) >= 720.0f && safeW > safeH;
        float ratio = wide ? wideWidthRatio : narrowWidthRatio;
        int targetW = Math.round(safeW * ratio);
        if (maxWidthDp > 0) {
            targetW = Math.min(targetW, Math.round(maxWidthDp * safeDensity));
        }
        int maxAllowedW = Math.round(safeW * 0.96f);
        targetW = Math.min(targetW, maxAllowedW);
        targetW = Math.max(targetW, Math.min(Math.round(240.0f * safeDensity), maxAllowedW));
        int targetH = Math.max(Math.round(200.0f * safeDensity), Math.round(safeH * heightRatio));
        targetH = Math.min(targetH, safeH);
        return new int[] { targetW, targetH };
    }
}
