package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ImageCropActivity.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J\u0012\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u000eH\u0014J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/ImageCropActivity;", "Landroid/app/Activity;", "<init>", "()V", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "cropView", "Lcom/shilapi/xcertplay/ImageCropActivity$SquareCropView;", "statusView", "Landroid/widget/TextView;", "interfaceOverride", "Landroid/content/res/Configuration;", "attachBaseContext", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "newBase", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "saveCrop", "decodeBitmap", "Landroid/graphics/Bitmap;", "uri", "Landroid/net/Uri;", "dp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "SquareCropView", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImageCropActivity extends android.app.Activity {
    public static final java.lang.String EXTRA_CROP_COMPLETE = "crop_complete";
    private static final int MAX_DECODE_EDGE = 2048;
    private static final int OUTPUT_ICON_PIXELS = 1024;
    private com.shilapi.xcertplay.ImageCropActivity.SquareCropView cropView;
    private final java.util.concurrent.ExecutorService executor = java.util.concurrent.Executors.newSingleThreadExecutor();
    private android.content.res.Configuration interfaceOverride;
    private android.widget.TextView statusView;

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(android.content.Context newBase) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(newBase, "newBase");
        android.content.Context contextWrap = com.shilapi.xcertplay.AppLocale.INSTANCE.wrap(newBase);
        super.attachBaseContext(contextWrap);
        this.interfaceOverride = com.shilapi.xcertplay.InterfaceSize.INSTANCE.attach$common(this, contextWrap);
    }

    @Override // android.app.Activity
    protected void onCreate(android.os.Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.shilapi.xcertplay.ImageCropActivity imageCropActivity = this;
        com.shilapi.xcertplay.AppLocale.INSTANCE.fpOpEnforce(imageCropActivity);
        android.content.res.Configuration configuration = this.interfaceOverride;
        if (configuration != null) {
            com.shilapi.xcertplay.InterfaceSize interfaceSize = com.shilapi.xcertplay.InterfaceSize.INSTANCE;
            android.content.res.Resources resources = getResources();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            interfaceSize.enforce$common(resources, configuration);
        }
        final android.net.Uri data = getIntent().getData();
        if (data == null) {
            finish();
            return;
        }
        this.cropView = new com.shilapi.xcertplay.ImageCropActivity.SquareCropView(imageCropActivity);
        android.widget.TextView textView = new android.widget.TextView(imageCropActivity);
        textView.setTextColor(-1);
        textView.setTextSize(16.0f);
        textView.setGravity(17);
        textView.setPadding(dp(12), dp(8), dp(12), dp(8));
        textView.setText(getString(com.shilapi.xcertplay.host.R.string.loading_image));
        this.statusView = textView;
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(imageCropActivity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(dp(16), dp(10), dp(16), dp(16));
        android.widget.Button button = new android.widget.Button(imageCropActivity);
        button.setText(getString(com.shilapi.xcertplay.host.R.string.cancel));
        button.setAllCaps(false);
        button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.ImageCropActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.shilapi.xcertplay.ImageCropActivity.onCreate$lambda$4$lambda$3(this.f$0, view);
            }
        });
        linearLayout.addView(button, new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
        android.widget.Button button2 = new android.widget.Button(imageCropActivity);
        button2.setText(getString(com.shilapi.xcertplay.host.R.string.save_1_1));
        button2.setAllCaps(false);
        button2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.ImageCropActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                this.f$0.fpStoreClip();
            }
        });
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(dp(12));
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayout.addView(button2, layoutParams);
        android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(imageCropActivity);
        frameLayout.setBackgroundColor(com.shilapi.xcertplay.MapTuning.NIGHT_MASK);
        com.shilapi.xcertplay.ImageCropActivity.SquareCropView squareCropView = this.cropView;
        android.widget.TextView textView2 = null;
        if (squareCropView == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cropView");
            squareCropView = null;
        }
        frameLayout.addView(squareCropView, new android.widget.FrameLayout.LayoutParams(-1, -1));
        android.widget.TextView textView3 = this.statusView;
        if (textView3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            textView2 = textView3;
        }
        android.widget.FrameLayout.LayoutParams layoutParams2 = new android.widget.FrameLayout.LayoutParams(-2, -2, 49);
        layoutParams2.topMargin = dp(12);
        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
        frameLayout.addView(textView2, layoutParams2);
        frameLayout.addView(linearLayout, new android.widget.FrameLayout.LayoutParams(-1, -2, 80));
        setContentView(frameLayout);
        this.executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.ImageCropActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.ImageCropActivity.onCreate$lambda$11(this.f$0, data);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4$lambda$3(com.shilapi.xcertplay.ImageCropActivity imageCropActivity, android.view.View view) {
        imageCropActivity.setResult(0);
        imageCropActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$11(final com.shilapi.xcertplay.ImageCropActivity imageCropActivity, android.net.Uri uri) {
        final android.graphics.Bitmap bitmapDecodeBitmap;
        try {
            bitmapDecodeBitmap = imageCropActivity.decodeBitmap(uri);
        } catch (java.lang.Exception unused) {
            bitmapDecodeBitmap = null;
        }
        imageCropActivity.runOnUiThread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.ImageCropActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.ImageCropActivity.onCreate$lambda$11$lambda$10(this.f$0, bitmapDecodeBitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$11$lambda$10(com.shilapi.xcertplay.ImageCropActivity imageCropActivity, android.graphics.Bitmap bitmap) {
        if (imageCropActivity.isFinishing() || imageCropActivity.isDestroyed()) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        android.widget.TextView textView = null;
        if (bitmap == null) {
            android.widget.TextView textView2 = imageCropActivity.statusView;
            if (textView2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                textView = textView2;
            }
            textView.setText(imageCropActivity.getString(com.shilapi.xcertplay.host.R.string.could_not_decode_image));
            return;
        }
        com.shilapi.xcertplay.ImageCropActivity.SquareCropView squareCropView = imageCropActivity.cropView;
        if (squareCropView == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cropView");
            squareCropView = null;
        }
        squareCropView.setBitmap(bitmap);
        android.widget.TextView textView3 = imageCropActivity.statusView;
        if (textView3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            textView = textView3;
        }
        textView.setText(imageCropActivity.getString(com.shilapi.xcertplay.host.R.string.drag_to_move_pinch_to_zoom));
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.executor.shutdownNow();
        com.shilapi.xcertplay.ImageCropActivity.SquareCropView squareCropView = this.cropView;
        if (squareCropView == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cropView");
            squareCropView = null;
        }
        android.graphics.Bitmap bitmap = squareCropView.getBitmap();
        if (bitmap != null) {
            bitmap.recycle();
        }
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpStoreClip() {
        com.shilapi.xcertplay.ImageCropActivity.SquareCropView squareCropView = this.cropView;
        android.widget.TextView textView = null;
        if (squareCropView == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cropView");
            squareCropView = null;
        }
        android.graphics.Bitmap bitmapFpClipToSquare = squareCropView.fpClipToSquare();
        if (bitmapFpClipToSquare == null) {
            android.widget.TextView textView2 = this.statusView;
            if (textView2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                textView = textView2;
            }
            textView.setText(getString(com.shilapi.xcertplay.host.R.string.image_is_not_ready));
            return;
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            java.io.ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
            if (!bitmapFpClipToSquare.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2)) {
                bitmapFpClipToSquare.recycle();
                android.widget.TextView textView3 = this.statusView;
                if (textView3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    textView3 = null;
                }
                textView3.setText(getString(com.shilapi.xcertplay.host.R.string.could_not_encode_image));
                kotlin.io.CloseableKt.closeFinally(byteArrayOutputStream, (java.lang.Throwable) null);
                return;
            }
            bitmapFpClipToSquare.recycle();
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            kotlin.io.CloseableKt.closeFinally(byteArrayOutputStream, (java.lang.Throwable) null);
            try {
                com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
                android.content.Context applicationContext = getApplicationContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                kotlin.jvm.internal.Intrinsics.checkNotNull(byteArray);
                airPlayPersistence.fpStoreCustomAirStreamGlyph(applicationContext, byteArray);
                setResult(-1, new android.content.Intent().putExtra(EXTRA_CROP_COMPLETE, true));
                finish();
            } catch (java.lang.Exception unused) {
                android.widget.TextView textView4 = this.statusView;
                if (textView4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("statusView");
                } else {
                    textView = textView4;
                }
                textView.setText(getString(com.shilapi.xcertplay.host.R.string.could_not_save_image));
            }
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    private final android.graphics.Bitmap decodeBitmap(android.net.Uri uri) throws java.io.FileNotFoundException {
        android.graphics.BitmapFactory.Options options = new android.graphics.BitmapFactory.Options();
        int i = 1;
        options.inJustDecodeBounds = true;
        java.io.InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            java.io.InputStream inputStream = inputStreamOpenInputStream;
            try {
                android.graphics.BitmapFactory.decodeStream(inputStream, null, options);
                kotlin.io.CloseableKt.closeFinally(inputStream, (java.lang.Throwable) null);
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        }
        if (options.outWidth > 0 && options.outHeight > 0) {
            while (java.lang.Math.max(options.outWidth, options.outHeight) / i > 2048) {
                i *= 2;
            }
            android.graphics.BitmapFactory.Options options2 = new android.graphics.BitmapFactory.Options();
            options2.inSampleSize = i;
            options2.inPreferredConfig = android.graphics.Bitmap.Config.ARGB_8888;
            java.io.InputStream inputStreamOpenInputStream2 = getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream2 != null) {
                java.io.InputStream inputStream2 = inputStreamOpenInputStream2;
                try {
                    android.graphics.Bitmap bitmapDecodeStream = android.graphics.BitmapFactory.decodeStream(inputStream2, null, options2);
                    kotlin.io.CloseableKt.closeFinally(inputStream2, (java.lang.Throwable) null);
                    return bitmapDecodeStream;
                } catch (java.lang.Throwable th3) {
                    try {
                        throw th3;
                    } catch (java.lang.Throwable th4) {
                        kotlin.io.CloseableKt.closeFinally(inputStream2, th3);
                        throw th4;
                    }
                }
            }
        }
        return null;
    }

    private final int dp(int value) {
        return kotlin.math.MathKt.roundToInt(value * getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: compiled from: ImageCropActivity.kt */
    @kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 /2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0017J(\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001fH\u0014J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020%H\u0014J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020'H\u0016J\b\u0010+\u001a\u0004\u0018\u00010\u0017J\b\u0010,\u001a\u00020\u001cH\u0002J\b\u0010-\u001a\u00020\u001cH\u0002J\u0010\u0010.\u001a\u00020\u00112\u0006\u0010(\u001a\u00020)H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u00060"}, d2 = {"Lcom/shilapi/xcertplay/ImageCropActivity$SquareCropView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "imagePaint", "Landroid/graphics/Paint;", "dimPaint", "borderPaint", "gridPaint", "matrix", "Landroid/graphics/Matrix;", "viewport", "Landroid/graphics/RectF;", "mappedBitmap", "minimumScale", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maximumScale", "lastX", "lastY", "lastDistance", "value", "Landroid/graphics/Bitmap;", "bitmap", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onSizeChanged", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "oldWidth", "oldHeight", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onTouchEvent", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "event", "Landroid/view/MotionEvent;", "performClick", "cropToSquare", "configure", "constrainMatrix", "pointerDistance", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class SquareCropView extends android.view.View {

        @java.lang.Deprecated
        public static final float CROP_PADDING_DP = 24.0f;
        private static final com.shilapi.xcertplay.ImageCropActivity.SquareCropView.Companion Companion = new com.shilapi.xcertplay.ImageCropActivity.SquareCropView.Companion(null);

        @java.lang.Deprecated
        public static final float MAX_ZOOM = 8.0f;
        private android.graphics.Bitmap bitmap;
        private final android.graphics.Paint borderPaint;
        private final android.graphics.Paint dimPaint;
        private final android.graphics.Paint gridPaint;
        private final android.graphics.Paint imagePaint;
        private float lastDistance;
        private float lastX;
        private float lastY;
        private final android.graphics.RectF mappedBitmap;
        private final android.graphics.Matrix matrix;
        private float maximumScale;
        private float minimumScale;
        private final android.graphics.RectF viewport;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SquareCropView(android.content.Context context) {
            super(context);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            this.imagePaint = new android.graphics.Paint(3);
            android.graphics.Paint paint = new android.graphics.Paint();
            paint.setColor(android.graphics.Color.argb(145, 0, 0, 0));
            this.dimPaint = paint;
            android.graphics.Paint paint2 = new android.graphics.Paint(1);
            paint2.setColor(-1);
            paint2.setStyle(android.graphics.Paint.Style.STROKE);
            paint2.setStrokeWidth(getResources().getDisplayMetrics().density * 2.0f);
            this.borderPaint = paint2;
            android.graphics.Paint paint3 = new android.graphics.Paint(1);
            paint3.setColor(android.graphics.Color.argb(150, 255, 255, 255));
            paint3.setStyle(android.graphics.Paint.Style.STROKE);
            paint3.setStrokeWidth(getResources().getDisplayMetrics().density * 1.0f);
            this.gridPaint = paint3;
            this.matrix = new android.graphics.Matrix();
            this.viewport = new android.graphics.RectF();
            this.mappedBitmap = new android.graphics.RectF();
            this.minimumScale = 1.0f;
            this.maximumScale = 1.0f;
        }

        public final android.graphics.Bitmap getBitmap() {
            return this.bitmap;
        }

        public final void setBitmap(android.graphics.Bitmap value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            android.graphics.Bitmap bitmap = this.bitmap;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.bitmap = value;
            if (getWidth() > 0 && getHeight() > 0) {
                configure();
            }
            invalidate();
        }

        @Override // android.view.View
        protected void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
            super.onSizeChanged(width, height, oldWidth, oldHeight);
            configure();
        }

        @Override // android.view.View
        protected void onDraw(android.graphics.Canvas canvas) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
            super.onDraw(canvas);
            android.graphics.Bitmap bitmap = this.bitmap;
            if (bitmap == null) {
                return;
            }
            canvas.drawColor(com.shilapi.xcertplay.MapTuning.NIGHT_MASK);
            canvas.drawRect(0.0f, 0.0f, getWidth(), this.viewport.top, this.dimPaint);
            canvas.drawRect(0.0f, this.viewport.bottom, getWidth(), getHeight(), this.dimPaint);
            canvas.drawRect(0.0f, this.viewport.top, this.viewport.left, this.viewport.bottom, this.dimPaint);
            canvas.drawRect(this.viewport.right, this.viewport.top, getWidth(), this.viewport.bottom, this.dimPaint);
            int iSave = canvas.save();
            canvas.clipRect(this.viewport);
            canvas.drawBitmap(bitmap, this.matrix, this.imagePaint);
            canvas.restoreToCount(iSave);
            canvas.drawRect(this.viewport, this.borderPaint);
            float fWidth = this.viewport.width() / 3.0f;
            float fHeight = this.viewport.height() / 3.0f;
            canvas.drawLine(this.viewport.left + fWidth, this.viewport.top, this.viewport.left + fWidth, this.viewport.bottom, this.gridPaint);
            canvas.drawLine(this.viewport.right - fWidth, this.viewport.top, this.viewport.right - fWidth, this.viewport.bottom, this.gridPaint);
            canvas.drawLine(this.viewport.left, this.viewport.top + fHeight, this.viewport.right, this.viewport.top + fHeight, this.gridPaint);
            canvas.drawLine(this.viewport.left, this.viewport.bottom - fHeight, this.viewport.right, this.viewport.bottom - fHeight, this.gridPaint);
        }

        @Override // android.view.View
        public boolean onTouchEvent(android.view.MotionEvent event) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
            if (this.bitmap == null) {
                return true;
            }
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0) {
                this.lastX = event.getX();
                this.lastY = event.getY();
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (event.getPointerCount() >= 2) {
                        float fFpOpPointerDistance = fpOpPointerDistance(event);
                        float f = this.lastDistance;
                        if (f > 0.0f) {
                            float f2 = fFpOpPointerDistance / f;
                            this.matrix.postScale(f2, f2, (event.getX(0) + event.getX(1)) / 2.0f, (event.getY(0) + event.getY(1)) / 2.0f);
                        }
                        this.lastDistance = fFpOpPointerDistance;
                    } else {
                        this.matrix.postTranslate(event.getX() - this.lastX, event.getY() - this.lastY);
                    }
                    this.lastX = event.getX();
                    this.lastY = event.getY();
                    fpOpConstrainMatrix();
                    invalidate();
                    return true;
                }
                if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        this.lastDistance = fpOpPointerDistance(event);
                        return true;
                    }
                    if (actionMasked == 6) {
                        this.lastDistance = 0.0f;
                        return true;
                    }
                    return super.onTouchEvent(event);
                }
            }
            this.lastDistance = 0.0f;
            performClick();
            return true;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return true;
        }

        public final android.graphics.Bitmap fpClipToSquare() {
            android.graphics.Bitmap bitmap = this.bitmap;
            if (bitmap == null || this.viewport.width() <= 0.0f || this.viewport.height() <= 0.0f) {
                return null;
            }
            android.graphics.Matrix matrix = new android.graphics.Matrix();
            if (!this.matrix.invert(matrix)) {
                return null;
            }
            android.graphics.RectF rectF = new android.graphics.RectF();
            matrix.mapRect(rectF, this.viewport);
            int iCoerceIn = kotlin.ranges.RangesKt.coerceIn((int) java.lang.Math.floor(rectF.left), 0, bitmap.getWidth() - 1);
            int iCoerceIn2 = kotlin.ranges.RangesKt.coerceIn((int) java.lang.Math.floor(rectF.top), 0, bitmap.getHeight() - 1);
            int iCoerceIn3 = kotlin.ranges.RangesKt.coerceIn((int) java.lang.Math.ceil(rectF.right), iCoerceIn + 1, bitmap.getWidth());
            int iCoerceIn4 = kotlin.ranges.RangesKt.coerceIn((int) java.lang.Math.ceil(rectF.bottom), iCoerceIn2 + 1, bitmap.getHeight());
            int iMin = java.lang.Math.min(iCoerceIn3 - iCoerceIn, iCoerceIn4 - iCoerceIn2);
            int i = (iCoerceIn2 + iCoerceIn4) / 2;
            int i2 = iMin / 2;
            android.graphics.Bitmap bitmapCreateBitmap = android.graphics.Bitmap.createBitmap(bitmap, kotlin.ranges.RangesKt.coerceIn(((iCoerceIn + iCoerceIn3) / 2) - i2, 0, bitmap.getWidth() - iMin), kotlin.ranges.RangesKt.coerceIn(i - i2, 0, bitmap.getHeight() - iMin), iMin, iMin);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            android.graphics.Bitmap bitmapCreateBitmap2 = android.graphics.Bitmap.createBitmap(1024, 1024, android.graphics.Bitmap.Config.ARGB_8888);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
            new android.graphics.Canvas(bitmapCreateBitmap2).drawBitmap(bitmapCreateBitmap, (android.graphics.Rect) null, new android.graphics.RectF(0.0f, 0.0f, 1024.0f, 1024.0f), this.imagePaint);
            if (bitmapCreateBitmap != bitmap) {
                bitmapCreateBitmap.recycle();
            }
            return bitmapCreateBitmap2;
        }

        private final void configure() {
            android.graphics.Bitmap bitmap = this.bitmap;
            if (bitmap != null && getWidth() > 0 && getHeight() > 0) {
                float fMin = java.lang.Math.min(getWidth(), getHeight()) - (getResources().getDisplayMetrics().density * 48.0f);
                if (fMin <= 0.0f) {
                    return;
                }
                this.viewport.set((getWidth() - fMin) / 2.0f, (getHeight() - fMin) / 2.0f, (getWidth() + fMin) / 2.0f, (getHeight() + fMin) / 2.0f);
                float fMax = java.lang.Math.max(fMin / bitmap.getWidth(), fMin / bitmap.getHeight());
                this.minimumScale = fMax;
                this.maximumScale = fMax * 8.0f;
                this.matrix.reset();
                android.graphics.Matrix matrix = this.matrix;
                float f = this.minimumScale;
                matrix.postScale(f, f);
                this.matrix.postTranslate(this.viewport.centerX() - ((bitmap.getWidth() * this.minimumScale) / 2.0f), this.viewport.centerY() - ((bitmap.getHeight() * this.minimumScale) / 2.0f));
                fpOpConstrainMatrix();
                invalidate();
            }
        }

        private final void fpOpConstrainMatrix() {
            android.graphics.Bitmap bitmap = this.bitmap;
            if (bitmap == null) {
                return;
            }
            float[] fArr = new float[9];
            this.matrix.getValues(fArr);
            float f = fArr[0];
            float f2 = this.minimumScale;
            if (f < f2) {
                this.matrix.postScale(f2 / f, f2 / f, this.viewport.centerX(), this.viewport.centerY());
            } else {
                float f3 = this.maximumScale;
                if (f > f3) {
                    this.matrix.postScale(f3 / f, f3 / f, this.viewport.centerX(), this.viewport.centerY());
                }
            }
            this.mappedBitmap.set(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
            this.matrix.mapRect(this.mappedBitmap);
            float f4 = this.mappedBitmap.left > this.viewport.left ? this.viewport.left - this.mappedBitmap.left : 0.0f;
            if (this.mappedBitmap.right < this.viewport.right) {
                f4 = this.viewport.right - this.mappedBitmap.right;
            }
            float f5 = this.mappedBitmap.top > this.viewport.top ? this.viewport.top - this.mappedBitmap.top : 0.0f;
            if (this.mappedBitmap.bottom < this.viewport.bottom) {
                f5 = this.viewport.bottom - this.mappedBitmap.bottom;
            }
            if (f4 == 0.0f && f5 == 0.0f) {
                return;
            }
            this.matrix.postTranslate(f4, f5);
        }

        private final float fpOpPointerDistance(android.view.MotionEvent motionEvent) {
            if (motionEvent.getPointerCount() < 2) {
                return 0.0f;
            }
            float x = motionEvent.getX(0) - motionEvent.getX(1);
            float y = motionEvent.getY(0) - motionEvent.getY(1);
            return (float) java.lang.Math.sqrt((x * x) + (y * y));
        }

        /* JADX INFO: compiled from: ImageCropActivity.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/ImageCropActivity$SquareCropView$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "CROP_PADDING_DP", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_ZOOM", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }
}
