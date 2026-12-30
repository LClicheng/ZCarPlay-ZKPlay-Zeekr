package com.zcplay.ext.streaming;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;

/** Live viewport helper for Streaming Mirror floating/window scaling. */
public final class MirrorSplitHelper {
    public static final float MAX_AUTO_SCALE = 1.5f;
    private static final float AUTO_BASE_SW_DP = 720.0f;
    private static final float LANDSCAPE_WIDE_THRESHOLD_DP = 960.0f;
    private static final float LANDSCAPE_MIN_EFFECTIVE_WIDTH_DP = 880.0f;

    private MirrorSplitHelper() {
    }

    public static int[] fpLiveWindowSize(Activity activity) {
        DisplayMetrics dm = activity.getResources().getDisplayMetrics();
        int w = dm.widthPixels;
        int h = dm.heightPixels;
        Window window = activity.getWindow();
        View decor = window != null ? window.getDecorView() : null;
        if (decor != null && decor.getWidth() > 0 && decor.getHeight() > 0) {
            w = decor.getWidth();
            h = decor.getHeight();
        }
        return new int[] { w, h };
    }

    public static float fpLiveMinDimensionDp(Activity activity, float rawDensity) {
        float safeDensity = Math.max(rawDensity, 0.75f);
        int[] sz = fpLiveWindowSize(activity);
        return ((float) Math.min(sz[0], sz[1])) / safeDensity;
    }

    /** Computes Auto mode scale with the 240dpi wide-landscape 880dp floor guard. */
    public static float fpAutoScale(Activity activity, float rawDensity) {
        float safeDensity = Math.max(rawDensity, 0.75f);
        int[] sz = fpLiveWindowSize(activity);
        if (sz[0] <= 0 || sz[1] <= 0) {
            return 1.0f;
        }
        float wDp = ((float) sz[0]) / safeDensity;
        float hDp = ((float) sz[1]) / safeDensity;
        float minDp = Math.min(wDp, hDp);
        if (minDp <= AUTO_BASE_SW_DP) {
            return 1.0f;
        }
        float scale = Math.min(Math.max(minDp / AUTO_BASE_SW_DP, 1.0f), MAX_AUTO_SCALE);
        if (wDp >= hDp && wDp >= LANDSCAPE_WIDE_THRESHOLD_DP) {
            scale = Math.min(scale, wDp / LANDSCAPE_MIN_EFFECTIVE_WIDTH_DP);
        }
        return Math.max(1.0f, scale);
    }
}
