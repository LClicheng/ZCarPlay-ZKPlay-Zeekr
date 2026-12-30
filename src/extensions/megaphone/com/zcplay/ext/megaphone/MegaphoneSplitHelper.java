package com.zcplay.ext.megaphone;

import android.app.Activity;
import android.app.Dialog;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/** Live viewport and leak-free dialog resize helpers for Megaphone. */
public final class MegaphoneSplitHelper {
    public static final float MAX_AUTO_SCALE = 1.5f;
    private static final float AUTO_BASE_SW_DP = 720.0f;
    private static final float LANDSCAPE_WIDE_THRESHOLD_DP = 960.0f;
    private static final float LANDSCAPE_MIN_EFFECTIVE_WIDTH_DP = 880.0f;

    private MegaphoneSplitHelper() {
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

    public static void fpAttachSpeakerDialogResize(
            final Activity activity,
            final Dialog dialog,
            final int minWidthPx) {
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
                int maxW = Math.max(Math.round(w * 0.90f), 200);
                int targetW = Math.min(maxW, Math.max(Math.min(minWidthPx, maxW), Math.round(w * 0.66f)));
                int maxH = Math.max(Math.round(h * 0.86f), 180);
                int targetH = Math.min(maxH, Math.round(h * 0.74f));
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
