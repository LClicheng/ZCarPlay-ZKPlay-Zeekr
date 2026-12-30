package com.shilapi.xcertplay;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;

/**
 * Android view/window helpers for split-screen adaptation in zcplay-core.
 */
public final class SplitScreenHelper {
    private SplitScreenHelper() {
    }

    /** Returns live window smaller dimension in dp using decorView when laid out. */
    public static float fpLiveMinDimensionDp(Activity activity, float rawDensity) {
        float safeDensity = Math.max(rawDensity, 0.75f);
        int[] sz = fpLiveWindowSize(activity);
        return ((float) Math.min(sz[0], sz[1])) / safeDensity;
    }

    /** Returns live window size {widthPx, heightPx}, preferring laid-out decorView bounds. */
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

    /** Computes Auto mode scale using live window bounds and the 240dpi 2/3 split guard. */
    public static float fpAutoScale(Activity activity, float rawDensity) {
        int[] sz = fpLiveWindowSize(activity);
        return SplitScreenPolicy.fpComputeWindowAutoScale(0, sz[0], sz[1], rawDensity);
    }

    /** Configures HeroActionsRow to stack Connect/Disconnect vertically when narrow width cannot fit both. */
    public static void fpLayoutTwoHeroButtons(
            LinearLayout row,
            Button connect,
            Button disconnect,
            int availableWidth,
            int gapPx,
            boolean wideOrArt,
            int minBtnWidthPx,
            int minBtnHeightPx) {
        int unspec = View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED);
        connect.measure(unspec, unspec);
        disconnect.measure(unspec, unspec);
        int connectW = connect.getMeasuredWidth();
        int disconnectW = disconnect.getMeasuredWidth();
        int btnHeight = Math.max(connect.getMeasuredHeight(), Math.max(disconnect.getMeasuredHeight(), minBtnHeightPx));
        boolean stack = SplitScreenPolicy.fpShouldStackHeroActions(wideOrArt, availableWidth, connectW, disconnectW, gapPx);

        LinearLayout.LayoutParams cLp = (LinearLayout.LayoutParams) connect.getLayoutParams();
        LinearLayout.LayoutParams dLp = (LinearLayout.LayoutParams) disconnect.getLayoutParams();
        if (stack) {
            row.setOrientation(LinearLayout.VERTICAL);
            cLp.width = LinearLayout.LayoutParams.MATCH_PARENT;
            cLp.height = btnHeight;
            cLp.weight = 0.0f;
            cLp.setMarginStart(0);
            cLp.topMargin = 0;

            dLp.width = LinearLayout.LayoutParams.MATCH_PARENT;
            dLp.height = btnHeight;
            dLp.weight = 0.0f;
            dLp.setMarginStart(0);
            dLp.topMargin = gapPx;
            return;
        }

        row.setOrientation(LinearLayout.HORIZONTAL);
        int btnWidth = availableWidth == Integer.MAX_VALUE
                ? Integer.MAX_VALUE
                : Math.max((availableWidth - gapPx) / 2, 0);
        if (wideOrArt) {
            int desired = Math.max(connectW, Math.max(disconnectW, minBtnWidthPx));
            btnWidth = Math.min(desired, btnWidth);
        }
        cLp.width = btnWidth;
        cLp.height = btnHeight;
        cLp.weight = 0.0f;
        cLp.setMarginStart(0);
        cLp.topMargin = 0;

        dLp.width = btnWidth;
        dLp.height = btnHeight;
        dLp.weight = 0.0f;
        dLp.setMarginStart(gapPx);
        dLp.topMargin = 0;
    }

    /** Resets HeroActionsRow back to horizontal mode when only Connect button is visible. */
    public static void fpLayoutSingleHeroButton(LinearLayout row, Button connect, boolean wideOrArt, int heightPx) {
        row.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams cLp = (LinearLayout.LayoutParams) connect.getLayoutParams();
        cLp.width = wideOrArt ? LinearLayout.LayoutParams.WRAP_CONTENT : LinearLayout.LayoutParams.MATCH_PARENT;
        cLp.height = heightPx;
        cLp.weight = 0.0f;
        cLp.setMarginStart(0);
        cLp.topMargin = 0;
    }
}
