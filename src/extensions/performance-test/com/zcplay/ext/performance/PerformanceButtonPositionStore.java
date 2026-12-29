package com.zcplay.ext.performance;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PerformanceDock.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ6\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/zcplay/ext/performance/PerformanceButtonPositionStore;", "", "sp", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "hasCustomPosition", "", "getHasCustomPosition", "()Z", "loadCustomPosition", "Lcom/zcplay/ext/performance/RememberedPerformanceButtonPosition;", "saveCustomPosition", "", "leftPx", "", "topPx", "viewWidthPx", "viewHeightPx", "buttonWidthPx", "buttonHeightPx", "Companion", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class PerformanceButtonPositionStore {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String KEY_POS_BOTTOM_DIST = "perf_float_pos_bottom_dist";

    @Deprecated
    public static final String KEY_POS_LEFT = "perf_float_pos_left";

    @Deprecated
    public static final String KEY_POS_NORM_X = "perf_float_pos_norm_x";

    @Deprecated
    public static final String KEY_POS_NORM_Y = "perf_float_pos_norm_y";

    @Deprecated
    public static final String KEY_POS_RIGHT_DIST = "perf_float_pos_right_dist";

    @Deprecated
    public static final String KEY_POS_SET = "perf_float_pos_set";

    @Deprecated
    public static final String KEY_POS_TOP = "perf_float_pos_top";

    @Deprecated
    public static final String KEY_POS_VIEW_H = "perf_float_pos_view_h";

    @Deprecated
    public static final String KEY_POS_VIEW_W = "perf_float_pos_view_w";
    private final SharedPreferences sp;

    public PerformanceButtonPositionStore(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sp");
        this.sp = sharedPreferences;
    }

    public final boolean getHasCustomPosition() {
        return this.sp.getBoolean(KEY_POS_SET, false);
    }

    public final RememberedPerformanceButtonPosition loadCustomPosition() {
        if (getHasCustomPosition()) {
            return new RememberedPerformanceButtonPosition(this.sp.getInt(KEY_POS_LEFT, 0), this.sp.getInt(KEY_POS_TOP, 0), this.sp.getInt(KEY_POS_VIEW_W, 0), this.sp.getInt(KEY_POS_VIEW_H, 0), this.sp.getInt(KEY_POS_RIGHT_DIST, 0), this.sp.getInt(KEY_POS_BOTTOM_DIST, 0), this.sp.getFloat(KEY_POS_NORM_X, 0.0f), this.sp.getFloat(KEY_POS_NORM_Y, 0.0f));
        }
        return null;
    }

    public final void saveCustomPosition(int leftPx, int topPx, int viewWidthPx, int viewHeightPx, int buttonWidthPx, int buttonHeightPx) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(leftPx, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(topPx, 0);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(viewWidthPx - buttonWidthPx, 0);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(viewHeightPx - buttonHeightPx, 0);
        int iCoerceAtLeast5 = viewWidthPx > 0 ? RangesKt.coerceAtLeast(iCoerceAtLeast3 - iCoerceAtLeast, 0) : 0;
        this.sp.edit().putBoolean(KEY_POS_SET, true).putInt(KEY_POS_LEFT, iCoerceAtLeast).putInt(KEY_POS_TOP, iCoerceAtLeast2).putInt(KEY_POS_VIEW_W, RangesKt.coerceAtLeast(viewWidthPx, 0)).putInt(KEY_POS_VIEW_H, RangesKt.coerceAtLeast(viewHeightPx, 0)).putInt(KEY_POS_RIGHT_DIST, iCoerceAtLeast5).putInt(KEY_POS_BOTTOM_DIST, viewHeightPx > 0 ? RangesKt.coerceAtLeast(iCoerceAtLeast4 - iCoerceAtLeast2, 0) : 0).putFloat(KEY_POS_NORM_X, iCoerceAtLeast3 > 0 ? RangesKt.coerceIn(iCoerceAtLeast / iCoerceAtLeast3, 0.0f, 1.0f) : 0.0f).putFloat(KEY_POS_NORM_Y, iCoerceAtLeast4 > 0 ? RangesKt.coerceIn(iCoerceAtLeast2 / iCoerceAtLeast4, 0.0f, 1.0f) : 0.0f).apply();
    }

    /* JADX INFO: compiled from: PerformanceDock.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/zcplay/ext/performance/PerformanceButtonPositionStore$Companion;", "", "<init>", "()V", "KEY_POS_SET", "", "KEY_POS_LEFT", "KEY_POS_TOP", "KEY_POS_VIEW_W", "KEY_POS_VIEW_H", "KEY_POS_RIGHT_DIST", "KEY_POS_BOTTOM_DIST", "KEY_POS_NORM_X", "KEY_POS_NORM_Y", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
