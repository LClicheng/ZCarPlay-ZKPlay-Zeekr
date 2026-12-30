package com.zcplay.ext.blindspot;

import android.app.Activity;
import android.app.Dialog;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/** Live viewport and leak-free dialog resize helpers for Blind-Spot Assist. */
public final class BlindSpotSplitHelper {
    public static final float MAX_AUTO_SCALE = 1.5f;
    private static final float AUTO_BASE_SW_DP = 720.0f;
    private static final float LANDSCAPE_WIDE_THRESHOLD_DP = 960.0f;
    private static final float LANDSCAPE_MIN_EFFECTIVE_WIDTH_DP = 880.0f;

    private BlindSpotSplitHelper() {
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

    public static void fpAttachDialogResize(
            final Activity activity,
            final Dialog dialog,
            final float wideWidthRatio,
            final float narrowWidthRatio,
            final int maxWidthDp,
            final float heightRatio) {
        if (activity == null || dialog == null) {
            return;
        }
        Window hostWin = activity.getWindow();
        final View hostDecor = hostWin != null ? hostWin.getDecorView() : null;
        Window dlgWin = dialog.getWindow();
        final View dlgDecor = dlgWin != null ? dlgWin.getDecorView() : null;
        if (hostDecor == null || dlgWin == null) {
            return;
        }
        final float density = Math.max(activity.getResources().getDisplayMetrics().density, 0.75f);
        final View.OnLayoutChangeListener layoutListener = new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View v, int l, int t, int r, int b, int ol, int ot, int or, int ob) {
                if (!dialog.isShowing()) {
                    hostDecor.removeOnLayoutChangeListener(this);
                    return;
                }
                int w = r - l;
                int h = b - t;
                if (w <= 0 || h <= 0 || (w == or - ol && h == ob - ot)) {
                    return;
                }
                Window win = dialog.getWindow();
                if (win == null) {
                    return;
                }
                boolean wide = (((float) w) / density) >= 720.0f && w > h;
                int targetW = Math.round(w * (wide ? wideWidthRatio : narrowWidthRatio));
                if (maxWidthDp > 0) {
                    targetW = Math.min(targetW, Math.round(maxWidthDp * density));
                }
                targetW = Math.min(targetW, Math.round(w * 0.96f));
                int targetH = Math.min(h, Math.max(Math.round(200.0f * density), Math.round(h * heightRatio)));
                WindowManager.LayoutParams lp = win.getAttributes();
                lp.width = targetW;
                lp.height = targetH;
                win.setAttributes(lp);
            }
        };
        hostDecor.addOnLayoutChangeListener(layoutListener);
        if (dlgDecor != null) {
            dlgDecor.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
                @Override
                public void onViewAttachedToWindow(View v) {
                }

                @Override
                public void onViewDetachedFromWindow(View v) {
                    hostDecor.removeOnLayoutChangeListener(layoutListener);
                    v.removeOnAttachStateChangeListener(this);
                }
            });
        }
    }
}
