package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayViewAreas.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ4\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fJ:\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\b2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fJD\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017J&\u0010\u001c\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0010JF\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0017J\u0018\u0010%\u001a\n '*\u0004\u0018\u00010&0&2\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/shilapi/xcertplay/SplitScreenSettings;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PREFS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "KEY_ENABLED", com.shilapi.xcertplay.SplitScreenSettings.KEY_ENABLED, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "setEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "candidates", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/Pair;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "portrait", "halfWindow", "window", "expected", "expectedWindow", "screenLong", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "screenShort", "statusBar", "navigationBar", "divider", "saveWindow", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "ofWindow", "screenFraction", "screenWidth", "screenHeight", "windowWidth", "windowHeight", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SplitScreenSettings {
    public static final com.shilapi.xcertplay.SplitScreenSettings INSTANCE = new com.shilapi.xcertplay.SplitScreenSettings();
    private static final java.lang.String KEY_ENABLED = "enabled";
    private static final java.lang.String PREFS = "diplay_split_screen";

    private SplitScreenSettings() {
    }

    public final boolean enabled(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_ENABLED, true);
    }

    public final void setEnabled(android.content.Context context, boolean enabled) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_ENABLED, enabled).apply();
    }

    public final java.util.List<kotlin.Pair<java.lang.Float, java.lang.Float>> candidates(boolean portrait, kotlin.Pair<java.lang.Float, java.lang.Float> halfWindow) {
        kotlin.Pair pair;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(halfWindow, "halfWindow");
        java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(halfWindow);
        java.util.List listListOf2 = kotlin.collections.CollectionsKt.listOf(new java.lang.Float[]{java.lang.Float.valueOf(0.6666667f), java.lang.Float.valueOf(1.3333334f)});
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listListOf2, 10));
        java.util.Iterator it = listListOf2.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((java.lang.Number) it.next()).floatValue();
            if (portrait) {
                pair = kotlin.TuplesKt.to(halfWindow.getFirst(), java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceAtMost(((java.lang.Number) halfWindow.getSecond()).floatValue() * fFloatValue, 1.0f)));
            } else {
                pair = kotlin.TuplesKt.to(java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceAtMost(((java.lang.Number) halfWindow.getFirst()).floatValue() * fFloatValue, 1.0f)), halfWindow.getSecond());
            }
            arrayList.add(pair);
        }
        return kotlin.collections.CollectionsKt.plus(listListOf, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ kotlin.Pair window$default(com.shilapi.xcertplay.SplitScreenSettings splitScreenSettings, android.content.Context context, boolean z, kotlin.Pair pair, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            pair = null;
        }
        return splitScreenSettings.window(context, z, pair);
    }

    public final kotlin.Pair<java.lang.Float, java.lang.Float> window(android.content.Context context, boolean portrait, kotlin.Pair<java.lang.Float, java.lang.Float> expected) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String str = portrait ? "portrait" : "landscape";
        float f = prefs(context).getFloat(str.concat("_screen_width"), 0.0f);
        float f2 = prefs(context).getFloat(str.concat("_screen_height"), 0.0f);
        if (0.1f <= f && f <= 1.0f && 0.1f <= f2 && f2 <= 1.0f) {
            return kotlin.TuplesKt.to(java.lang.Float.valueOf(f), java.lang.Float.valueOf(f2));
        }
        if (expected == null) {
            return portrait ? kotlin.TuplesKt.to(java.lang.Float.valueOf(1.0f), java.lang.Float.valueOf(0.5f)) : kotlin.TuplesKt.to(java.lang.Float.valueOf(0.5f), java.lang.Float.valueOf(1.0f));
        }
        return expected;
    }

    public final kotlin.Pair<java.lang.Float, java.lang.Float> fpExpectedViewport(boolean z, int i, int i2, int i3, int i4, int i5) {
        kotlin.Pair<java.lang.Float, java.lang.Float> pair;
        if (i > 0 && i2 > 0) {
            int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(i3, 0) + kotlin.ranges.RangesKt.coerceAtLeast(i4, 0);
            int iCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast(i5, 0);
            if (z) {
                pair = kotlin.TuplesKt.to(java.lang.Float.valueOf(1.0f), java.lang.Float.valueOf((((i - iCoerceAtLeast) - iCoerceAtLeast2) / 2) / i));
            } else {
                pair = kotlin.TuplesKt.to(java.lang.Float.valueOf(((i - iCoerceAtLeast2) / 2) / i), java.lang.Float.valueOf((i2 - iCoerceAtLeast) / i2));
            }
            float fFloatValue = ((java.lang.Number) pair.getFirst()).floatValue();
            if (0.1f <= fFloatValue && fFloatValue <= 1.0f) {
                float fFloatValue2 = ((java.lang.Number) pair.getSecond()).floatValue();
                if (0.1f <= fFloatValue2 && fFloatValue2 <= 1.0f) {
                    return pair;
                }
            }
        }
        return null;
    }

    public final void fpStoreViewport(android.content.Context context, boolean z, float f, float f2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (0.1f > f || f > 1.0f || 0.1f > f2 || f2 > 1.0f) {
            return;
        }
        java.lang.String str = z ? "portrait" : "landscape";
        prefs(context).edit().putFloat(str.concat("_screen_width"), f).putFloat(str.concat("_screen_height"), f2).apply();
    }

    public final kotlin.Pair<java.lang.Float, java.lang.Float> fpOfViewport(kotlin.Pair<java.lang.Float, java.lang.Float> pair, int i, int i2, int i3, int i4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pair, "screenFraction");
        return (i <= 0 || i2 <= 0 || i3 <= 0 || i4 <= 0) ? pair : kotlin.TuplesKt.to(java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceAtMost((((java.lang.Number) pair.getFirst()).floatValue() * i) / i3, 1.0f)), java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceAtMost((((java.lang.Number) pair.getSecond()).floatValue() * i2) / i4, 1.0f)));
    }

    private final android.content.SharedPreferences prefs(android.content.Context context) {
        return context.getSharedPreferences(PREFS, 0);
    }
}
