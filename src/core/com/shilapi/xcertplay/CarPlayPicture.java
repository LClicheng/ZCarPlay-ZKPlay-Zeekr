package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayPicture.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0016J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u0005J\u0016\u0010 \u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0005J\u000e\u0010!\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u0016J\u0016\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayPicture;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "BRIGHTNESS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "CONTRAST", "SATURATION", "WARMTH", "keys", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getKeys", "()Ljava/util/List;", "previewListeners", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "originalPreview", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "showOriginal", "show", "preferences", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "reset", "prefs", "defaultValue", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "key", "range", "Lkotlin/ranges/IntRange;", "value", "matrix", "Landroid/graphics/ColorMatrix;", "apply", "view", "Landroid/view/TextureView;", "Binding", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayPicture {
    private static boolean originalPreview;
    public static final com.shilapi.xcertplay.CarPlayPicture INSTANCE = new com.shilapi.xcertplay.CarPlayPicture();
    public static final java.lang.String BRIGHTNESS = "brightness";
    public static final java.lang.String CONTRAST = "contrast";
    public static final java.lang.String SATURATION = "saturation";
    public static final java.lang.String WARMTH = "warmth";
    private static final java.util.List<java.lang.String> keys = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{BRIGHTNESS, CONTRAST, SATURATION, WARMTH});
    private static final java.util.Set<kotlin.jvm.functions.Function0<kotlin.Unit>> previewListeners = new java.util.LinkedHashSet();

    private CarPlayPicture() {
    }

    public final java.util.List<java.lang.String> getKeys() {
        return keys;
    }

    public final void fpPresentOriginal(boolean z) {
        originalPreview = z;
        java.util.Iterator it = kotlin.collections.CollectionsKt.toList(previewListeners).iterator();
        while (it.hasNext()) {
            ((kotlin.jvm.functions.Function0) it.next()).invoke();
        }
    }

    /* JADX INFO: compiled from: CarPlayPicture.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0011\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayPicture$Binding;", "Ljava/io/Closeable;", "view", "Landroid/view/TextureView;", "<init>", "(Landroid/view/TextureView;)V", "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "prefs", "Landroid/content/SharedPreferences;", "update", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "handler", "Landroid/os/Handler;", "listener", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "close", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Binding implements java.io.Closeable {
        private boolean closed;
        private final android.os.Handler handler;
        private final android.content.SharedPreferences.OnSharedPreferenceChangeListener listener;
        private final android.content.SharedPreferences prefs;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> update;
        private final android.view.TextureView view;

        public Binding(android.view.TextureView textureView) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(textureView, "view");
            this.view = textureView;
            com.shilapi.xcertplay.CarPlayPicture carPlayPicture = com.shilapi.xcertplay.CarPlayPicture.INSTANCE;
            android.content.Context context = textureView.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            android.content.SharedPreferences sharedPreferencesFpOpts = carPlayPicture.fpOpts(context);
            this.prefs = sharedPreferencesFpOpts;
            kotlin.jvm.functions.Function0<kotlin.Unit> function0 = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayPicture$Binding$$ExternalSyntheticLambda0
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.CarPlayPicture.Binding.update$lambda$0(this.f$0);
                }
            };
            this.update = function0;
            this.handler = new android.os.Handler(android.os.Looper.getMainLooper());
            android.content.SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new android.content.SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.shilapi.xcertplay.CarPlayPicture$Binding$$ExternalSyntheticLambda1
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(android.content.SharedPreferences sharedPreferences, java.lang.String str) {
                    com.shilapi.xcertplay.CarPlayPicture.Binding.listener$lambda$2(this.f$0, sharedPreferences, str);
                }
            };
            this.listener = onSharedPreferenceChangeListener;
            sharedPreferencesFpOpts.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            com.shilapi.xcertplay.CarPlayPicture.previewListeners.add(function0);
            function0.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit update$lambda$0(com.shilapi.xcertplay.CarPlayPicture.Binding binding) {
            if (!binding.closed) {
                com.shilapi.xcertplay.CarPlayPicture.INSTANCE.apply(binding.view, binding.prefs);
            }
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void listener$lambda$2(final com.shilapi.xcertplay.CarPlayPicture.Binding binding, android.content.SharedPreferences sharedPreferences, java.lang.String str) {
            binding.handler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayPicture$Binding$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.CarPlayPicture.Binding.listener$lambda$2$lambda$1(this.f$0);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void listener$lambda$2$lambda$1(com.shilapi.xcertplay.CarPlayPicture.Binding binding) {
            binding.update.invoke();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.closed = true;
            this.prefs.unregisterOnSharedPreferenceChangeListener(this.listener);
            com.shilapi.xcertplay.CarPlayPicture.previewListeners.remove(this.update);
        }
    }

    public final android.content.SharedPreferences fpOpts(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences("carplay_picture", 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final void reset(android.content.SharedPreferences prefs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefs, "prefs");
        android.content.SharedPreferences.Editor editorEdit = prefs.edit();
        for (java.lang.String str : keys) {
            editorEdit.putInt(str, INSTANCE.defaultValue(str));
        }
        editorEdit.apply();
    }

    public final int defaultValue(java.lang.String key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        return (kotlin.jvm.internal.Intrinsics.areEqual(key, CONTRAST) || kotlin.jvm.internal.Intrinsics.areEqual(key, SATURATION)) ? 100 : 0;
    }

    public final kotlin.ranges.IntRange range(java.lang.String key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        if (kotlin.jvm.internal.Intrinsics.areEqual(key, BRIGHTNESS)) {
            return new kotlin.ranges.IntRange(-50, 50);
        }
        return kotlin.jvm.internal.Intrinsics.areEqual(key, WARMTH) ? new kotlin.ranges.IntRange(-100, 100) : new kotlin.ranges.IntRange(0, 200);
    }

    public final int value(android.content.SharedPreferences prefs, java.lang.String key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefs, "prefs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        return kotlin.ranges.RangesKt.coerceIn(prefs.getInt(key, defaultValue(key)), range(key));
    }

    public final android.graphics.ColorMatrix matrix(android.content.SharedPreferences prefs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefs, "prefs");
        float fValue = value(prefs, CONTRAST) / 100.0f;
        float fValue2 = ((1.0f - fValue) * 127.5f) + ((value(prefs, BRIGHTNESS) * 255.0f) / 100.0f);
        float fValue3 = (value(prefs, WARMTH) / 100.0f) * 0.2f;
        android.graphics.ColorMatrix colorMatrix = new android.graphics.ColorMatrix();
        colorMatrix.setSaturation(INSTANCE.value(prefs, SATURATION) / 100.0f);
        colorMatrix.postConcat(new android.graphics.ColorMatrix(new float[]{fValue, 0.0f, 0.0f, 0.0f, fValue2, 0.0f, fValue, 0.0f, 0.0f, fValue2, 0.0f, 0.0f, fValue, 0.0f, fValue2, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        android.graphics.ColorMatrix colorMatrix2 = new android.graphics.ColorMatrix();
        colorMatrix2.setScale(fValue3 + 1.0f, 1.0f, 1.0f - fValue3, 1.0f);
        colorMatrix.postConcat(colorMatrix2);
        return colorMatrix;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    public final void apply(android.view.TextureView view, android.content.SharedPreferences prefs) {
        android.graphics.Paint paint;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefs, "prefs");
        if (originalPreview) {
            paint = null;
        } else {
            java.util.List<java.lang.String> list = keys;
            if ((list instanceof java.util.Collection) && list.isEmpty()) {
                paint = null;
            } else {
                for (java.lang.String str : list) {
                    com.shilapi.xcertplay.CarPlayPicture carPlayPicture = INSTANCE;
                    if (carPlayPicture.value(prefs, str) != carPlayPicture.defaultValue(str)) {
                        paint = new android.graphics.Paint();
                        paint.setColorFilter(new android.graphics.ColorMatrixColorFilter(carPlayPicture.matrix(prefs)));
                    }
                }
                paint = null;
            }
        }
        view.setLayerPaint(paint);
    }
}
