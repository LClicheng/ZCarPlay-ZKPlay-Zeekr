package com.zcplay.ext.cardsp;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;

/** Live viewport helper for Acoustic EQ console split-screen relayout. */
public final class CarDspViewportHelper {
    private CarDspViewportHelper() {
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
}
