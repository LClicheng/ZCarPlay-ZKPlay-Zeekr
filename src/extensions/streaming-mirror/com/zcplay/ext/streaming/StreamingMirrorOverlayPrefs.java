package com.zcplay.ext.streaming;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: StreamingMirrorFloatingView.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J6\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/zcplay/ext/streaming/StreamingMirrorOverlayPrefs;", "", "sp", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "value", "", "pausedByQuickButton", "getPausedByQuickButton", "()Z", "setPausedByQuickButton", "(Z)V", "hasCustomPosition", "getHasCustomPosition", "loadCustomPosition", "Lcom/zcplay/ext/streaming/RememberedMirrorButtonPosition;", "saveCustomPosition", "", "leftPx", "", "topPx", "viewWidthPx", "viewHeightPx", "buttonWidthPx", "buttonHeightPx", "Companion", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StreamingMirrorOverlayPrefs {
    private static final String KEY_CUSTOM_POS_BOTTOM_DIST = "floating_custom_pos_bottom_dist";
    private static final String KEY_CUSTOM_POS_LEFT = "floating_custom_pos_left";
    private static final String KEY_CUSTOM_POS_NORM_X = "floating_custom_pos_norm_x";
    private static final String KEY_CUSTOM_POS_NORM_Y = "floating_custom_pos_norm_y";
    private static final String KEY_CUSTOM_POS_RIGHT_DIST = "floating_custom_pos_right_dist";
    private static final String KEY_CUSTOM_POS_SET = "floating_custom_pos_set";
    private static final String KEY_CUSTOM_POS_TOP = "floating_custom_pos_top";
    private static final String KEY_CUSTOM_POS_VIEW_H = "floating_custom_pos_view_h";
    private static final String KEY_CUSTOM_POS_VIEW_W = "floating_custom_pos_view_w";
    private static final String KEY_PAUSED_BY_QUICK_BUTTON = "streaming_mirror_paused_by_s";
    private final SharedPreferences sp;

    public StreamingMirrorOverlayPrefs(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sp");
        this.sp = sharedPreferences;
    }

    public final boolean fpFetchPausedByQuickCtrl() {
        return this.sp.getBoolean(KEY_PAUSED_BY_QUICK_BUTTON, false);
    }

    public final void fpAssignPausedByQuickCtrl(boolean z) {
        this.sp.edit().putBoolean(KEY_PAUSED_BY_QUICK_BUTTON, z).apply();
    }

    public final boolean getHasCustomPosition() {
        return this.sp.getBoolean(KEY_CUSTOM_POS_SET, false);
    }

    public final RememberedMirrorButtonPosition loadCustomPosition() {
        if (getHasCustomPosition()) {
            return new RememberedMirrorButtonPosition(this.sp.getInt(KEY_CUSTOM_POS_LEFT, 0), this.sp.getInt(KEY_CUSTOM_POS_TOP, 0), this.sp.getInt(KEY_CUSTOM_POS_VIEW_W, 0), this.sp.getInt(KEY_CUSTOM_POS_VIEW_H, 0), this.sp.getInt(KEY_CUSTOM_POS_RIGHT_DIST, 0), this.sp.getInt(KEY_CUSTOM_POS_BOTTOM_DIST, 0), this.sp.getFloat(KEY_CUSTOM_POS_NORM_X, 0.0f), this.sp.getFloat(KEY_CUSTOM_POS_NORM_Y, 0.0f));
        }
        return null;
    }

    public final void saveCustomPosition(int leftPx, int topPx, int viewWidthPx, int viewHeightPx, int buttonWidthPx, int buttonHeightPx) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(leftPx, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(topPx, 0);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(viewWidthPx - buttonWidthPx, 0);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(viewHeightPx - buttonHeightPx, 0);
        int iCoerceAtLeast5 = viewWidthPx > 0 ? RangesKt.coerceAtLeast(iCoerceAtLeast3 - iCoerceAtLeast, 0) : 0;
        this.sp.edit().putBoolean(KEY_CUSTOM_POS_SET, true).putInt(KEY_CUSTOM_POS_LEFT, iCoerceAtLeast).putInt(KEY_CUSTOM_POS_TOP, iCoerceAtLeast2).putInt(KEY_CUSTOM_POS_VIEW_W, RangesKt.coerceAtLeast(viewWidthPx, 0)).putInt(KEY_CUSTOM_POS_VIEW_H, RangesKt.coerceAtLeast(viewHeightPx, 0)).putInt(KEY_CUSTOM_POS_RIGHT_DIST, iCoerceAtLeast5).putInt(KEY_CUSTOM_POS_BOTTOM_DIST, viewHeightPx > 0 ? RangesKt.coerceAtLeast(iCoerceAtLeast4 - iCoerceAtLeast2, 0) : 0).putFloat(KEY_CUSTOM_POS_NORM_X, iCoerceAtLeast3 > 0 ? RangesKt.coerceIn(iCoerceAtLeast / iCoerceAtLeast3, 0.0f, 1.0f) : 0.0f).putFloat(KEY_CUSTOM_POS_NORM_Y, iCoerceAtLeast4 > 0 ? RangesKt.coerceIn(iCoerceAtLeast2 / iCoerceAtLeast4, 0.0f, 1.0f) : 0.0f).apply();
    }
}
