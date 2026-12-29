package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ClusterMusicView.kt */
@kotlin.Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0000\u0018\u0000 22\u00020\u0001:\u00012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010%\u001a\u00020\nH\u0014J\b\u0010&\u001a\u00020\nH\u0014J\b\u0010'\u001a\u00020\nH\u0002J\u0010\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020*H\u0014J0\u0010+\u001a\u00020\n2\u0006\u0010)\u001a\u00020*2\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000200H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/shilapi/xcertplay/ClusterMusicView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "main", "Landroid/os/Handler;", "stopState", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stopSettings", "snapshot", "Lcom/shilapi/xcertplay/ClusterMusicState$Snapshot;", "previousArtwork", "Landroid/graphics/Bitmap;", "previousInfo", "Lcom/shilapi/xcertplay/media/CarPlayNowPlaying;", "frameColor", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "previousFrameColor", "artworkChangedAt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "textChangedAt", "visibleUntil", "lastTrackRevision", "Ljava/lang/Long;", "expire", "Ljava/lang/Runnable;", "captionVisible", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "colorEvaluator", "Landroid/animation/ArgbEvaluator;", "paint", "Landroid/graphics/Paint;", "textPaint", "Landroid/text/TextPaint;", "onAttachedToWindow", "onDetachedFromWindow", "updateVisibility", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawCaption", "info", "artRect", "Landroid/graphics/RectF;", "side", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "alpha", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterMusicView extends android.view.View {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.ClusterMusicView.Companion INSTANCE = new com.shilapi.xcertplay.ClusterMusicView.Companion(null);
    public static final long FADE_MILLIS = 400;
    public static final long TEMPORARY_MILLIS = 8000;
    private long artworkChangedAt;
    private boolean captionVisible;
    private final android.animation.ArgbEvaluator colorEvaluator;
    private final java.lang.Runnable expire;
    private int frameColor;
    private java.lang.Long lastTrackRevision;
    private final android.os.Handler main;
    private final android.graphics.Paint paint;
    private android.graphics.Bitmap previousArtwork;
    private int previousFrameColor;
    private com.shilapi.xcertplay.media.CarPlayNowPlaying previousInfo;
    private com.shilapi.xcertplay.ClusterMusicState.Snapshot snapshot;
    private kotlin.jvm.functions.Function0<kotlin.Unit> stopSettings;
    private kotlin.jvm.functions.Function0<kotlin.Unit> stopState;
    private long textChangedAt;
    private final android.text.TextPaint textPaint;
    private long visibleUntil;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClusterMusicView(android.content.Context context) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.main = new android.os.Handler(android.os.Looper.getMainLooper());
        this.snapshot = new com.shilapi.xcertplay.ClusterMusicState.Snapshot(null, null, 0L, 0L, 15, null);
        int iRgb = android.graphics.Color.rgb(28, 32, 40);
        this.frameColor = iRgb;
        this.previousFrameColor = iRgb;
        this.expire = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.ClusterMusicView$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fpPatchVisibility();
            }
        };
        this.colorEvaluator = new android.animation.ArgbEvaluator();
        this.paint = new android.graphics.Paint(3);
        android.text.TextPaint textPaint = new android.text.TextPaint(1);
        textPaint.setColor(-1);
        textPaint.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 0));
        this.textPaint = textPaint;
        setVisibility(8);
        setImportantForAccessibility(2);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.shilapi.xcertplay.ClusterMusicSettings clusterMusicSettings = com.shilapi.xcertplay.ClusterMusicSettings.INSTANCE;
        android.content.Context context = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.stopSettings = clusterMusicSettings.observe(context, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.ClusterMusicView$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.ClusterMusicView.onAttachedToWindow$lambda$2(this.f$0);
            }
        });
        this.stopState = com.shilapi.xcertplay.ClusterMusicState.INSTANCE.observe(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.ClusterMusicView$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.ClusterMusicView.onAttachedToWindow$lambda$3(this.f$0, (com.shilapi.xcertplay.ClusterMusicState.Snapshot) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onAttachedToWindow$lambda$2(com.shilapi.xcertplay.ClusterMusicView clusterMusicView) {
        clusterMusicView.visibleUntil = android.os.SystemClock.elapsedRealtime() + TEMPORARY_MILLIS;
        clusterMusicView.fpPatchVisibility();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onAttachedToWindow$lambda$3(com.shilapi.xcertplay.ClusterMusicView clusterMusicView, com.shilapi.xcertplay.ClusterMusicState.Snapshot snapshot) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(snapshot, com.shilapi.xcertplay.AppLocale.ITALIAN);
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        if (clusterMusicView.snapshot.getArtwork() != snapshot.getArtwork()) {
            clusterMusicView.previousArtwork = clusterMusicView.snapshot.getArtwork();
            clusterMusicView.previousFrameColor = clusterMusicView.frameColor;
            clusterMusicView.frameColor = INSTANCE.coverFrameColor$common(snapshot.getArtwork());
            clusterMusicView.artworkChangedAt = jElapsedRealtime;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(clusterMusicView.snapshot.getInfo().getTitle(), snapshot.getInfo().getTitle()) || !kotlin.jvm.internal.Intrinsics.areEqual(clusterMusicView.snapshot.getInfo().getArtist(), snapshot.getInfo().getArtist()) || !kotlin.jvm.internal.Intrinsics.areEqual(clusterMusicView.snapshot.getInfo().getAlbum(), snapshot.getInfo().getAlbum())) {
            clusterMusicView.previousInfo = clusterMusicView.snapshot.getInfo();
            clusterMusicView.textChangedAt = jElapsedRealtime;
        }
        clusterMusicView.snapshot = snapshot;
        java.lang.Long l = clusterMusicView.lastTrackRevision;
        long revision = snapshot.getRevision();
        if (l == null || l.longValue() != revision) {
            clusterMusicView.lastTrackRevision = java.lang.Long.valueOf(snapshot.getRevision());
            clusterMusicView.visibleUntil = snapshot.fpFetchChangedAt() + TEMPORARY_MILLIS;
        }
        clusterMusicView.fpPatchVisibility();
        return kotlin.Unit.INSTANCE;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.stopState;
        if (function0 != null) {
            function0.invoke();
        }
        this.stopState = null;
        kotlin.jvm.functions.Function0<kotlin.Unit> function1 = this.stopSettings;
        if (function1 != null) {
            function1.invoke();
        }
        this.stopSettings = null;
        this.main.removeCallbacksAndMessages(null);
        setVisibility(8);
        this.snapshot = new com.shilapi.xcertplay.ClusterMusicState.Snapshot(null, null, 0L, 0L, 15, null);
        this.previousArtwork = null;
        this.previousInfo = null;
        this.lastTrackRevision = null;
        this.captionVisible = false;
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpPatchVisibility() {
        java.lang.String artist;
        this.main.removeCallbacks(this.expire);
        java.lang.String title = this.snapshot.getInfo().getTitle();
        int i = 0;
        boolean z = ((title == null || kotlin.text.StringsKt.isBlank(title)) && ((artist = this.snapshot.getInfo().getArtist()) == null || kotlin.text.StringsKt.isBlank(artist))) ? false : true;
        com.shilapi.xcertplay.ClusterMusicSettings clusterMusicSettings = com.shilapi.xcertplay.ClusterMusicSettings.INSTANCE;
        android.content.Context context = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zFpOpPermanent = clusterMusicSettings.fpOpPermanent(context);
        long jElapsedRealtime = this.visibleUntil - android.os.SystemClock.elapsedRealtime();
        com.shilapi.xcertplay.ClusterMusicSettings clusterMusicSettings2 = com.shilapi.xcertplay.ClusterMusicSettings.INSTANCE;
        android.content.Context context2 = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.captionVisible = clusterMusicSettings2.enabled(context2) && z && jElapsedRealtime > 0;
        com.shilapi.xcertplay.ClusterMusicSettings clusterMusicSettings3 = com.shilapi.xcertplay.ClusterMusicSettings.INSTANCE;
        android.content.Context context3 = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        if (!clusterMusicSettings3.enabled(context3) || !z || (!zFpOpPermanent && !this.captionVisible)) {
            i = 8;
        }
        setVisibility(i);
        if (getVisibility() == 0 && jElapsedRealtime > 0) {
            android.os.Handler handler = this.main;
            java.lang.Runnable runnable = this.expire;
            if (jElapsedRealtime > 400) {
                jElapsedRealtime -= 400;
            }
            handler.postDelayed(runnable, jElapsedRealtime);
        }
        if (getVisibility() != 0) {
            this.previousArtwork = null;
            this.previousInfo = null;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x01d4  */
    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        int i;
        android.graphics.Rect rect;
        float f;
        android.graphics.Canvas canvas2 = canvas;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas2, "canvas");
        super.onDraw(canvas);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        long j = this.visibleUntil - jElapsedRealtime;
        float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(j / 400, 0.0f, 1.0f);
        com.shilapi.xcertplay.ClusterMusicView.Companion companion = INSTANCE;
        float fProgress$common = companion.progress$common(jElapsedRealtime, this.artworkChangedAt);
        float fProgress$common2 = companion.progress$common(jElapsedRealtime, this.textChangedAt);
        int width = getWidth();
        int height = getHeight();
        com.shilapi.xcertplay.ClusterMusicSettings clusterMusicSettings = com.shilapi.xcertplay.ClusterMusicSettings.INSTANCE;
        android.content.Context context = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fFpOpTileSide = companion.fpOpTileSide(width, height, clusterMusicSettings.size(context));
        int width2 = getWidth();
        com.shilapi.xcertplay.ClusterMusicSettings clusterMusicSettings2 = com.shilapi.xcertplay.ClusterMusicSettings.INSTANCE;
        android.content.Context context2 = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        float fX = (width2 * clusterMusicSettings2.x(context2)) / 100.0f;
        float f2 = fFpOpTileSide / 2;
        float fCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(fX - f2, 0.0f, getWidth() - fFpOpTileSide);
        int height2 = getHeight();
        com.shilapi.xcertplay.ClusterMusicSettings clusterMusicSettings3 = com.shilapi.xcertplay.ClusterMusicSettings.INSTANCE;
        android.content.Context context3 = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        float fCoerceIn3 = kotlin.ranges.RangesKt.coerceIn(((height2 * clusterMusicSettings3.y(context3)) / 100.0f) - f2, 0.0f, getHeight() - fFpOpTileSide);
        android.graphics.RectF rectF = new android.graphics.RectF(fCoerceIn2, fCoerceIn3, fCoerceIn2 + fFpOpTileSide, fCoerceIn3 + fFpOpTileSide);
        com.shilapi.xcertplay.ClusterMusicSettings clusterMusicSettings4 = com.shilapi.xcertplay.ClusterMusicSettings.INSTANCE;
        android.content.Context context4 = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        int iSaveLayerAlpha = !clusterMusicSettings4.fpOpPermanent(context4) ? canvas2.saveLayerAlpha(rectF, (int) (255 * fCoerceIn)) : canvas2.save();
        float f3 = 0.22f * fFpOpTileSide;
        this.paint.setShader(null);
        this.paint.setStyle(android.graphics.Paint.Style.FILL);
        android.graphics.Paint paint = this.paint;
        java.lang.Object objEvaluate = this.colorEvaluator.evaluate(fProgress$common, java.lang.Integer.valueOf(this.previousFrameColor), java.lang.Integer.valueOf(this.frameColor));
        kotlin.jvm.internal.Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        paint.setColor(((java.lang.Integer) objEvaluate).intValue());
        canvas2.drawRoundRect(rectF, f3, f3, this.paint);
        float f4 = 0.015f * fFpOpTileSide;
        android.graphics.RectF rectF2 = new android.graphics.RectF(fCoerceIn2 + f4, fCoerceIn3 + f4, rectF.right - f4, rectF.bottom - f4);
        int iSave = canvas2.save();
        android.graphics.Path path = new android.graphics.Path();
        float f5 = f3 - f4;
        path.addRoundRect(rectF2, f5, f5, android.graphics.Path.Direction.CW);
        canvas2.clipPath(path);
        android.graphics.Bitmap artwork = this.snapshot.getArtwork();
        if (artwork == null || artwork.isRecycled()) {
            artwork = null;
        }
        android.graphics.Bitmap bitmap = this.previousArtwork;
        if (bitmap == null || bitmap.isRecycled()) {
            bitmap = null;
        }
        this.paint.setColor(android.graphics.Color.rgb(28, 32, 40));
        canvas2.drawRect(rectF2, this.paint);
        if (bitmap == null || fProgress$common >= 1.0f) {
            i = 255;
            rect = null;
        } else {
            i = 255;
            this.paint.setAlpha(255);
            rect = null;
            canvas2.drawBitmap(bitmap, (android.graphics.Rect) null, rectF2, this.paint);
        }
        if (artwork != null) {
            this.paint.setAlpha((int) (i * fProgress$common));
            canvas2.drawBitmap(artwork, rect, rectF2, this.paint);
            this.paint.setAlpha(i);
        } else {
            this.textPaint.setTextSize(0.4f * fFpOpTileSide);
            this.textPaint.setColor(-1);
            this.textPaint.setTextAlign(android.graphics.Paint.Align.CENTER);
            canvas2.drawText("♪", rectF.centerX(), (0.67f * fFpOpTileSide) + fCoerceIn3, this.textPaint);
        }
        if (this.captionVisible) {
            com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying = this.previousInfo;
            if (carPlayNowPlaying == null) {
                f = fFpOpTileSide;
            } else {
                com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying2 = fProgress$common2 < 1.0f ? carPlayNowPlaying : null;
                if (carPlayNowPlaying2 != null) {
                    f = fFpOpTileSide;
                    fpSketchCaption(canvas2, carPlayNowPlaying2, rectF2, f, fCoerceIn * (1.0f - fProgress$common2));
                } else {
                    f = fFpOpTileSide;
                }
            }
            canvas2 = canvas;
            fpSketchCaption(canvas2, this.snapshot.getInfo(), rectF2, f, fCoerceIn * fProgress$common2);
        }
        canvas2.restoreToCount(iSave);
        canvas2.restoreToCount(iSaveLayerAlpha);
        if (fProgress$common >= 1.0f) {
            this.previousArtwork = null;
        }
        if (fProgress$common2 >= 1.0f) {
            this.previousInfo = null;
        }
        if (fProgress$common >= 1.0f && fProgress$common2 >= 1.0f) {
            if (!this.captionVisible) {
                return;
            }
            if (fCoerceIn >= 1.0f && j > 400) {
                return;
            }
        }
        postInvalidateOnAnimation();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0117  */
    /* JADX WARN: Code duplicated, block: B:29:0x0129  */
    /* JADX WARN: Code duplicated, block: B:30:0x0139  */
    private final void fpSketchCaption(android.graphics.Canvas canvas, com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying, android.graphics.RectF rectF, float f, float f2) {
        java.lang.String artist;
        java.lang.String album;
        if (f2 > 0.0f) {
            java.lang.String title = carPlayNowPlaying.getTitle();
            if ((title == null || kotlin.text.StringsKt.isBlank(title)) && ((artist = carPlayNowPlaying.getArtist()) == null || kotlin.text.StringsKt.isBlank(artist))) {
                return;
            }
            int iSaveLayerAlpha = canvas.saveLayerAlpha(rectF, (int) (255 * f2));
            float f3 = f * 0.075f;
            float f4 = rectF.left + f3;
            float f5 = f3 * 2;
            int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast((int) (rectF.width() - f5), 1);
            this.textPaint.setTextAlign(android.graphics.Paint.Align.LEFT);
            this.textPaint.setColor(-1);
            this.textPaint.setTextSize(0.125f * f);
            java.lang.String title2 = carPlayNowPlaying.getTitle();
            if (title2 == null) {
                title2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            android.text.StaticLayout staticLayoutBuild = android.text.StaticLayout.Builder.obtain(title2, 0, title2.length(), this.textPaint, iCoerceAtLeast).setMaxLines(2).setEllipsize(android.text.TextUtils.TruncateAt.END).setIncludePad(false).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
            float height = rectF.top + staticLayoutBuild.getHeight() + (0.13f * f) + (3 * f3);
            this.paint.setShader(new android.graphics.LinearGradient(0.0f, rectF.top, 0.0f, height, android.graphics.Color.argb(240, 12, 14, 18), android.graphics.Color.argb(com.shilapi.xcertplay.airplay.CarPlayDisplayScale.MAX_PERCENT, 12, 14, 18), android.graphics.Shader.TileMode.CLAMP));
            canvas.drawRect(rectF.left, rectF.top, rectF.right, height, this.paint);
            java.lang.String str = null;
            this.paint.setShader(null);
            int iSave = canvas.save();
            canvas.translate(f4, rectF.top + f3);
            staticLayoutBuild.draw(canvas);
            canvas.restoreToCount(iSave);
            float f6 = 0.095f * f;
            this.textPaint.setTextSize(f6);
            this.textPaint.setColor(android.graphics.Color.rgb(220, com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, 232));
            java.lang.String artist2 = carPlayNowPlaying.getArtist();
            if (artist2 == null) {
                album = carPlayNowPlaying.getAlbum();
                if (album != null && !kotlin.text.StringsKt.isBlank(album)) {
                    str = album;
                }
                if (str == null) {
                    artist2 = getContext().getString(com.shilapi.xcertplay.host.R.string.settings_cluster_music_unknown);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(artist2, "getString(...)");
                } else {
                    artist2 = str;
                }
            } else {
                if (kotlin.text.StringsKt.isBlank(artist2)) {
                    artist2 = null;
                }
                if (artist2 == null) {
                    album = carPlayNowPlaying.getAlbum();
                    if (album != null) {
                        str = album;
                    }
                    if (str == null) {
                        artist2 = getContext().getString(com.shilapi.xcertplay.host.R.string.settings_cluster_music_unknown);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(artist2, "getString(...)");
                    } else {
                        artist2 = str;
                    }
                }
            }
            canvas.drawText(android.text.TextUtils.ellipsize(artist2, this.textPaint, iCoerceAtLeast, android.text.TextUtils.TruncateAt.END).toString(), f4, rectF.top + f5 + staticLayoutBuild.getHeight() + f6, this.textPaint);
            canvas.restoreToCount(iSaveLayerAlpha);
        }
    }

    /* JADX INFO: compiled from: ClusterMusicView.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\bJ\u001d\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000fJ\u001e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/ClusterMusicView$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "coverFrameColor", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "artwork", "Landroid/graphics/Bitmap;", "coverFrameColor$common", "FADE_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "progress", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "now", "started", "progress$common", "TEMPORARY_MILLIS", "tileSide", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "sizePercent", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int coverFrameColor$common(android.graphics.Bitmap artwork) {
            if (artwork == null || artwork.isRecycled()) {
                return android.graphics.Color.rgb(28, 32, 40);
            }
            android.graphics.Bitmap bitmapCreateScaledBitmap = android.graphics.Bitmap.createScaledBitmap(artwork, 24, 24, true);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            int[] iArr = new int[576];
            try {
                bitmapCreateScaledBitmap.getPixels(iArr, 0, 24, 0, 0, 24, 24);
                if (bitmapCreateScaledBitmap != artwork) {
                    bitmapCreateScaledBitmap.recycle();
                }
                java.lang.Integer numFpOpDominantRgb = com.shilapi.xcertplay.media.ArtworkPalette.INSTANCE.fpOpDominantRgb(iArr);
                if (numFpOpDominantRgb != null) {
                    return numFpOpDominantRgb.intValue();
                }
                int i = 0;
                int iRed = 0;
                int iGreen = 0;
                int iBlue = 0;
                for (int i2 = 0; i2 < 576; i2++) {
                    int i3 = iArr[i2];
                    if (android.graphics.Color.alpha(i3) >= 128) {
                        iRed += android.graphics.Color.red(i3);
                        iGreen += android.graphics.Color.green(i3);
                        iBlue += android.graphics.Color.blue(i3);
                        i++;
                    }
                }
                return i == 0 ? android.graphics.Color.rgb(28, 32, 40) : android.graphics.Color.rgb(iRed / i, iGreen / i, iBlue / i);
            } catch (java.lang.Throwable th) {
                if (bitmapCreateScaledBitmap != artwork) {
                    bitmapCreateScaledBitmap.recycle();
                }
                throw th;
            }
        }

        public final float progress$common(long now, long started) {
            return kotlin.ranges.RangesKt.coerceIn((now - started) / 400, 0.0f, 1.0f);
        }

        public final float fpOpTileSide(int i, int i2, int i3) {
            float f = i2;
            float f2 = i;
            return kotlin.ranges.RangesKt.coerceAtMost(kotlin.ranges.RangesKt.coerceAtLeast(((0.3f * f) * kotlin.ranges.RangesKt.coerceIn(i3, 50, 300)) / 100.0f, java.lang.Math.min(80.0f, java.lang.Math.min(f2, f))), java.lang.Math.min(f2, f));
        }
    }
}
