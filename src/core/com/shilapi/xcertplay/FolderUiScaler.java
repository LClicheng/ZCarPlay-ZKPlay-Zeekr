package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayFloatingFolderCoordinator.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/FolderUiScaler;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "activity", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "scale", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getScale", "()F", "baseDensity", "getBaseDensity", "dp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "dpF", "spPx", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FolderUiScaler {
    private static final float AUTO_SMALLEST_WIDTH_DP = 720.0f;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.FolderUiScaler.Companion INSTANCE = new com.shilapi.xcertplay.FolderUiScaler.Companion(null);
    private final android.app.Activity activity;
    private final float scale;

    public FolderUiScaler(android.app.Activity activity) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.scale = INSTANCE.resolveScale(activity);
    }

    public final float getScale() {
        return this.scale;
    }

    private final float getBaseDensity() {
        return kotlin.ranges.RangesKt.coerceAtLeast(this.activity.getResources().getDisplayMetrics().density, 0.75f);
    }

    public final int dp(int value) {
        return kotlin.math.MathKt.roundToInt(value * getBaseDensity() * this.scale);
    }

    public final float dpF(float value) {
        return value * getBaseDensity() * this.scale;
    }

    public final float spPx(float value) {
        return android.util.TypedValue.applyDimension(2, value, this.activity.getResources().getDisplayMetrics()) * this.scale;
    }

    /* JADX INFO: compiled from: CarPlayFloatingFolderCoordinator.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/FolderUiScaler$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "AUTO_SMALLEST_WIDTH_DP", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "resolveScale", "activity", "Landroid/app/Activity;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final float resolveScale(android.app.Activity activity) {
            java.lang.Object obj;
            android.content.res.Resources resources;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            android.util.DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
            android.content.Context applicationContext = activity.getApplicationContext();
            android.util.DisplayMetrics displayMetrics2 = (applicationContext == null || (resources = applicationContext.getResources()) == null) ? null : resources.getDisplayMetrics();
            if (displayMetrics2 != null && displayMetrics.densityDpi != displayMetrics2.densityDpi) {
                return 1.0f;
            }
            float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(displayMetrics.density, 0.75f);
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.FolderUiScaler.Companion companion2 = this;
                obj = kotlin.Result.constructor-impl(java.lang.Integer.valueOf(activity.getSharedPreferences("diplay", 0).getInt("interface_size", 0)));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = 0;
            }
            int iIntValue = ((java.lang.Number) obj).intValue();
            float fMin = java.lang.Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) / fCoerceAtLeast;
            if (kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{100, java.lang.Integer.valueOf(com.shilapi.xcertplay.MapTuning.DEFAULT_ZOOM), 150, 200}).contains(java.lang.Integer.valueOf(iIntValue))) {
                return kotlin.ranges.RangesKt.coerceIn(iIntValue / 100.0f, 1.0f, 1.85f);
            }
            if (fMin <= com.shilapi.xcertplay.FolderUiScaler.AUTO_SMALLEST_WIDTH_DP) {
                return 1.0f;
            }
            return kotlin.ranges.RangesKt.coerceIn(fMin / com.shilapi.xcertplay.FolderUiScaler.AUTO_SMALLEST_WIDTH_DP, 1.0f, 1.85f);
        }
    }
}
