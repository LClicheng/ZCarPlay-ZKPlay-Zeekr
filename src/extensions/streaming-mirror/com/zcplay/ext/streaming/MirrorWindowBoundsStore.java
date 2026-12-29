package com.zcplay.ext.streaming;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: StreamingMirrorFloatingWindowView.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/zcplay/ext/streaming/MirrorWindowBoundsStore;", "", "sp", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "load", "Lcom/zcplay/ext/streaming/RememberedMirrorWindowBounds;", "save", "", "rect", "Lcom/zcplay/ext/streaming/ResolvedMirrorWindowRect;", "viewportW", "", "viewportH", "Companion", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MirrorWindowBoundsStore {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String KEY_H = "mirror_win_h";

    @Deprecated
    public static final String KEY_LEFT = "mirror_win_left";

    @Deprecated
    public static final String KEY_SET = "mirror_win_bounds_set";

    @Deprecated
    public static final String KEY_TOP = "mirror_win_top";

    @Deprecated
    public static final String KEY_VH = "mirror_win_vh";

    @Deprecated
    public static final String KEY_VW = "mirror_win_vw";

    @Deprecated
    public static final String KEY_W = "mirror_win_w";
    private final SharedPreferences sp;

    public MirrorWindowBoundsStore(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sp");
        this.sp = sharedPreferences;
    }

    public final RememberedMirrorWindowBounds load() {
        if (this.sp.getBoolean(KEY_SET, false)) {
            return new RememberedMirrorWindowBounds(this.sp.getInt(KEY_LEFT, 0), this.sp.getInt(KEY_TOP, 0), this.sp.getInt(KEY_W, 0), this.sp.getInt(KEY_H, 0), this.sp.getInt(KEY_VW, 0), this.sp.getInt(KEY_VH, 0));
        }
        return null;
    }

    public final void save(ResolvedMirrorWindowRect rect, int viewportW, int viewportH) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.sp.edit().putBoolean(KEY_SET, true).putInt(KEY_LEFT, rect.getLeft()).putInt(KEY_TOP, rect.getTop()).putInt(KEY_W, rect.getWidth()).putInt(KEY_H, rect.getHeight()).putInt(KEY_VW, RangesKt.coerceAtLeast(viewportW, 0)).putInt(KEY_VH, RangesKt.coerceAtLeast(viewportH, 0)).apply();
    }

    /* JADX INFO: compiled from: StreamingMirrorFloatingWindowView.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/zcplay/ext/streaming/MirrorWindowBoundsStore$Companion;", "", "<init>", "()V", "KEY_SET", "", "KEY_LEFT", "KEY_TOP", "KEY_W", "KEY_H", "KEY_VW", "KEY_VH", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
