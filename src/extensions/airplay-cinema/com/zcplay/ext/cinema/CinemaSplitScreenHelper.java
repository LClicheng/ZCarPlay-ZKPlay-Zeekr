package com.zcplay.ext.cinema;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Split-screen layout and live viewport helpers for AirPlay Cinema. */
public final class CinemaSplitScreenHelper {
    public static final float MAX_AUTO_SCALE = 1.5f;
    private static final float AUTO_BASE_SW_DP = 720.0f;
    private static final float LANDSCAPE_WIDE_THRESHOLD_DP = 960.0f;
    private static final float LANDSCAPE_MIN_EFFECTIVE_WIDTH_DP = 880.0f;

    private CinemaSplitScreenHelper() {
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

    public static int fpLiveWidthPx(Context context) {
        DisplayMetrics dm = context.getResources().getDisplayMetrics();
        if (context instanceof Activity) {
            Window window = ((Activity) context).getWindow();
            View decor = window != null ? window.getDecorView() : null;
            if (decor != null && decor.getWidth() > 0) {
                return decor.getWidth();
            }
        }
        return dm.widthPixels;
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

    /** Attaches a layout-change listener that posts refresh after decorView receives new bounds. */
    public static View.OnLayoutChangeListener fpAttachViewportListener(final View root, final Runnable onResize) {
        if (root == null || onResize == null) {
            return null;
        }
        final View.OnLayoutChangeListener listener = new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View v, int l, int t, int r, int b, int ol, int ot, int or, int ob) {
                int w = r - l;
                int h = b - t;
                if (w > 0 && h > 0 && (w != or - ol || h != ob - ot)) {
                    root.removeCallbacks(onResize);
                    root.post(onResize);
                }
            }
        };
        root.addOnLayoutChangeListener(listener);
        return listener;
    }

    /** Removes layout listener and pending refresh callback on destroy. */
    public static void fpDetachViewportListener(View root, View.OnLayoutChangeListener listener, Runnable onResize) {
        if (root != null) {
            if (onResize != null) {
                root.removeCallbacks(onResize);
            }
            if (listener != null) {
                root.removeOnLayoutChangeListener(listener);
            }
        }
    }

    /** Schedules a deferred viewport refresh so decorView reflects post-layout split dimensions. */
    public static void fpPostRefresh(View root, Runnable onResize) {
        if (root != null && onResize != null) {
            root.removeCallbacks(onResize);
            root.post(onResize);
        }
    }

    /** Adjusts Hero card CTA buttons to stack cleanly in compact 1/3 split screen. */
    public static void fpConfigureHeroActionsRow(
            LinearLayout row,
            TextView primaryBtn,
            TextView secondaryBtn,
            boolean wide,
            int gapPx) {
        if (wide) {
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            return;
        }
        row.setOrientation(LinearLayout.VERTICAL);
        row.setGravity(Gravity.NO_GRAVITY);
        primaryBtn.setMinWidth(0);
        secondaryBtn.setMinWidth(0);
        LinearLayout.LayoutParams pLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        pLp.bottomMargin = gapPx;
        primaryBtn.setLayoutParams(pLp);
        LinearLayout.LayoutParams sLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        secondaryBtn.setLayoutParams(sLp);
    }

    /** Wraps the top HUD strip inside a HorizontalScrollView so buttons never crush or clip on 1/3 split screen. */
    public static LinearLayout fpWrapTopHudBar(
            Activity activity,
            LinearLayout innerRow,
            Drawable background,
            int padH,
            int padV) {
        LinearLayout outer = new LinearLayout(activity);
        outer.setOrientation(LinearLayout.HORIZONTAL);
        outer.setGravity(Gravity.CENTER_VERTICAL);
        outer.setBackground(background);
        outer.setPadding(padH, padV, padH, padV);
        outer.setVisibility(View.GONE);

        HorizontalScrollView hsv = new HorizontalScrollView(activity);
        hsv.setFillViewport(true);
        hsv.setHorizontalScrollBarEnabled(false);
        hsv.setOverScrollMode(View.OVER_SCROLL_IF_CONTENT_SCROLLS);
        hsv.addView(innerRow, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        outer.addView(hsv, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return outer;
    }

    /** Replaces standbyLayer at its exact z-order index without touching active video Surface/TextureView. */
    public static void fpReplaceStandbyLayer(View oldStandby, View newStandby) {
        if (oldStandby == null || newStandby == null) {
            return;
        }
        if (!(oldStandby.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup parent = (ViewGroup) oldStandby.getParent();
        int idx = parent.indexOfChild(oldStandby);
        ViewGroup.LayoutParams lp = oldStandby.getLayoutParams();
        newStandby.setVisibility(oldStandby.getVisibility());
        parent.removeViewAt(idx);
        parent.addView(newStandby, idx, lp != null
                ? lp
                : new FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
    }
}
