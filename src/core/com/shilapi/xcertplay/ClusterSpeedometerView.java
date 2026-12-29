package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ClusterSpeedometerView.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012(\b\u0002\u0010\u0004\u001a\"\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\b\u0010 \u001a\u00020\u0007H\u0002J\b\u0010!\u001a\u00020\u0007H\u0014J\b\u0010\"\u001a\u00020\u0007H\u0014J\b\u0010#\u001a\u00020\u0007H\u0002J\u001e\u0010/\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006J\u000e\u00100\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u0006J\u0015\u00102\u001a\u00020\u00072\b\u00103\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u00104J\b\u00105\u001a\u00020\u0007H\u0002J\u0010\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u0018H\u0002J\b\u00108\u001a\u00020\u0007H\u0002J\b\u00109\u001a\u00020\u0007H\u0002J\u0018\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0006H\u0014J\u0010\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020?H\u0014R.\u0010\u0004\u001a\"\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/shilapi/xcertplay/ClusterSpeedometerView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "observeSpeed", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/Function0;", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "speedKmh", "Ljava/lang/Integer;", "stopObservingSettings", "stopObservingSpeed", "stopObservingArtwork", "albumArtwork", "Landroid/graphics/Bitmap;", "albumColor", "useAlbumColor", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "previousBackgroundColor", "targetBackgroundColor", "backgroundChangedAt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "colorEvaluator", "Landroid/animation/ArgbEvaluator;", "readingGeneration", "main", "Landroid/os/Handler;", "expireSpeed", "Ljava/lang/Runnable;", "stopSpeed", "onAttachedToWindow", "onDetachedFromWindow", "applySettings", "xPercent", "yPercent", "sizePercent", "opacityPercent", "backgroundPaint", "Landroid/graphics/Paint;", "strokePaint", "speedPaint", "unitPaint", "rect", "Landroid/graphics/RectF;", "setLayout", "setOpacity", "percent", "setSpeedKmh", "speed", "(Ljava/lang/Integer;)V", "stopArtwork", "backgroundColor", "now", "updateBackgroundTarget", "applyPalette", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onDraw", "canvas", "Landroid/graphics/Canvas;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterSpeedometerView extends android.view.View {
    private android.graphics.Bitmap albumArtwork;
    private java.lang.Integer albumColor;
    private long backgroundChangedAt;
    private final android.graphics.Paint backgroundPaint;
    private final android.animation.ArgbEvaluator colorEvaluator;
    private final java.lang.Runnable expireSpeed;
    private final android.os.Handler main;
    private final kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>> observeSpeed;
    private int opacityPercent;
    private int previousBackgroundColor;
    private int readingGeneration;
    private final android.graphics.RectF rect;
    private int sizePercent;
    private java.lang.Integer speedKmh;
    private final android.graphics.Paint speedPaint;
    private kotlin.jvm.functions.Function0<kotlin.Unit> stopObservingArtwork;
    private kotlin.jvm.functions.Function0<kotlin.Unit> stopObservingSettings;
    private kotlin.jvm.functions.Function0<kotlin.Unit> stopObservingSpeed;
    private final android.graphics.Paint strokePaint;
    private int targetBackgroundColor;
    private final android.graphics.Paint unitPaint;
    private boolean useAlbumColor;
    private int xPercent;
    private int yPercent;

    public /* synthetic */ ClusterSpeedometerView(android.content.Context context, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.ClusterSpeedometerView$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.ClusterSpeedometerView._init_$lambda$0((kotlin.jvm.functions.Function1) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.jvm.functions.Function0 _init_$lambda$0(kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "changed");
        return com.shilapi.xcertplay.VehicleTelemetry.INSTANCE.observeSpeed(function1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClusterSpeedometerView(android.content.Context context, kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit>, ? extends kotlin.jvm.functions.Function0<kotlin.Unit>> function1) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "observeSpeed");
        this.observeSpeed = function1;
        int iRgb = android.graphics.Color.rgb(12, 14, 18);
        this.previousBackgroundColor = iRgb;
        this.targetBackgroundColor = iRgb;
        this.colorEvaluator = new android.animation.ArgbEvaluator();
        this.main = new android.os.Handler(android.os.Looper.getMainLooper());
        this.expireSpeed = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.ClusterSpeedometerView$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fpAssignVelKmh(null);
            }
        };
        this.xPercent = 82;
        this.yPercent = 30;
        this.sizePercent = 50;
        this.opacityPercent = 85;
        this.backgroundPaint = new android.graphics.Paint(1);
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.STROKE);
        paint.setStrokeWidth(2.0f);
        this.strokePaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setColor(-1);
        paint2.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint2.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 0));
        this.speedPaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setColor(android.graphics.Color.argb(com.shilapi.xcertplay.airplay.NtpClock.PT_REQUEST, 220, 220, 225));
        paint3.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint3.setTypeface(android.graphics.Typeface.create("sans-serif", 0));
        this.unitPaint = paint3;
        this.rect = new android.graphics.RectF();
        fpCommitPalette();
        setVisibility(8);
    }

    private final void fpHaltVel() {
        this.readingGeneration++;
        kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.stopObservingSpeed;
        if (function0 != null) {
            function0.invoke();
        }
        this.stopObservingSpeed = null;
        this.main.removeCallbacksAndMessages(null);
        fpAssignVelKmh(null);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
        android.content.Context context = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.stopObservingSettings = airPlayPersistence.observeClusterSpeedometer$common(context, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.ClusterSpeedometerView$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.ClusterSpeedometerView.onAttachedToWindow$lambda$2(this.f$0);
            }
        });
        fpCommitPrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onAttachedToWindow$lambda$2(com.shilapi.xcertplay.ClusterSpeedometerView clusterSpeedometerView) {
        clusterSpeedometerView.fpCommitPrefs();
        return kotlin.Unit.INSTANCE;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.stopObservingSettings;
        if (function0 != null) {
            function0.invoke();
        }
        this.stopObservingSettings = null;
        fpHaltVel();
        fpHaltArtwork();
        super.onDetachedFromWindow();
    }

    private final void fpCommitPrefs() {
        com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
        android.content.Context context = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iFpPullDashSpeedometerX = airPlayPersistence.fpPullDashSpeedometerX(context);
        com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence2 = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
        android.content.Context context2 = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iFpPullDashSpeedometerY = airPlayPersistence2.fpPullDashSpeedometerY(context2);
        com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence3 = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
        android.content.Context context3 = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        setLayout(iFpPullDashSpeedometerX, iFpPullDashSpeedometerY, airPlayPersistence3.fpPullDashSpeedometerDim(context3));
        com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence4 = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
        android.content.Context context4 = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        setOpacity(airPlayPersistence4.fpPullDashSpeedometerOpacity(context4));
        com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence5 = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
        android.content.Context context5 = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        this.useAlbumColor = airPlayPersistence5.fpPullDashSpeedometerAlbumTint(context5);
        com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence6 = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
        android.content.Context context6 = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        boolean zFpPullDashSpeedometerEnabled = airPlayPersistence6.fpPullDashSpeedometerEnabled(context6);
        if (zFpPullDashSpeedometerEnabled && this.useAlbumColor) {
            if (this.stopObservingArtwork == null) {
                this.stopObservingArtwork = com.shilapi.xcertplay.ClusterMusicState.INSTANCE.observe(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.ClusterSpeedometerView$$ExternalSyntheticLambda2
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.ClusterSpeedometerView.applySettings$lambda$5(this.f$0, (com.shilapi.xcertplay.ClusterMusicState.Snapshot) obj);
                    }
                });
            }
        } else {
            fpHaltArtwork();
        }
        fpPatchBgDest();
        if (!zFpPullDashSpeedometerEnabled) {
            fpHaltVel();
        } else if (this.stopObservingSpeed == null) {
            final int i = this.readingGeneration + 1;
            this.readingGeneration = i;
            this.stopObservingSpeed = (kotlin.jvm.functions.Function0) this.observeSpeed.invoke(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.ClusterSpeedometerView$$ExternalSyntheticLambda3
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.ClusterSpeedometerView.applySettings$lambda$7(this.f$0, i, (java.lang.Integer) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit applySettings$lambda$5(com.shilapi.xcertplay.ClusterSpeedometerView clusterSpeedometerView, com.shilapi.xcertplay.ClusterMusicState.Snapshot snapshot) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        if (clusterSpeedometerView.albumArtwork != snapshot.getArtwork()) {
            clusterSpeedometerView.albumArtwork = snapshot.getArtwork();
            android.graphics.Bitmap artwork = snapshot.getArtwork();
            java.lang.Integer numValueOf = null;
            if (artwork != null) {
                if (artwork.isRecycled()) {
                    artwork = null;
                }
                if (artwork != null) {
                    numValueOf = java.lang.Integer.valueOf(com.shilapi.xcertplay.ClusterMusicView.INSTANCE.coverFrameColor$common(artwork));
                }
            }
            clusterSpeedometerView.albumColor = numValueOf;
            clusterSpeedometerView.fpPatchBgDest();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit applySettings$lambda$7(final com.shilapi.xcertplay.ClusterSpeedometerView clusterSpeedometerView, final int i, final java.lang.Integer num) {
        final long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        clusterSpeedometerView.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.ClusterSpeedometerView$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.ClusterSpeedometerView.applySettings$lambda$7$lambda$6(i, clusterSpeedometerView, jElapsedRealtime, num);
            }
        });
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applySettings$lambda$7$lambda$6(int i, com.shilapi.xcertplay.ClusterSpeedometerView clusterSpeedometerView, long j, java.lang.Integer num) {
        if (i == clusterSpeedometerView.readingGeneration && clusterSpeedometerView.isAttachedToWindow()) {
            clusterSpeedometerView.main.removeCallbacks(clusterSpeedometerView.expireSpeed);
            if (android.os.SystemClock.elapsedRealtime() - j >= 2000) {
                num = null;
            }
            clusterSpeedometerView.fpAssignVelKmh(num);
            clusterSpeedometerView.main.postDelayed(clusterSpeedometerView.expireSpeed, 2000L);
        }
    }

    public final void setLayout(int xPercent, int yPercent, int sizePercent) {
        this.xPercent = xPercent;
        this.yPercent = yPercent;
        this.sizePercent = sizePercent;
        invalidate();
    }

    public final void setOpacity(int percent) {
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn(percent, 20, 100);
        if (iCoerceIn == this.opacityPercent) {
            return;
        }
        this.opacityPercent = iCoerceIn;
        fpCommitPalette();
        invalidate();
    }

    public final void fpAssignVelKmh(java.lang.Integer num) {
        java.lang.Integer numValueOf = num != null ? java.lang.Integer.valueOf(kotlin.ranges.RangesKt.coerceIn(num.intValue(), 0, 300)) : null;
        if (kotlin.jvm.internal.Intrinsics.areEqual(numValueOf, this.speedKmh)) {
            return;
        }
        this.speedKmh = numValueOf;
        setVisibility(numValueOf == null ? 8 : 0);
        if (numValueOf != null) {
            bringToFront();
        }
        invalidate();
    }

    private final void fpHaltArtwork() {
        kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.stopObservingArtwork;
        if (function0 != null) {
            function0.invoke();
        }
        this.stopObservingArtwork = null;
        this.albumArtwork = null;
        this.albumColor = null;
    }

    private final int backgroundColor(long now) {
        java.lang.Object objEvaluate = this.colorEvaluator.evaluate(com.shilapi.xcertplay.ClusterMusicView.INSTANCE.progress$common(now, this.backgroundChangedAt), java.lang.Integer.valueOf(this.previousBackgroundColor), java.lang.Integer.valueOf(this.targetBackgroundColor));
        kotlin.jvm.internal.Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        return ((java.lang.Integer) objEvaluate).intValue();
    }

    private final void fpPatchBgDest() {
        java.lang.Integer num;
        int iRgb = (!this.useAlbumColor || (num = this.albumColor) == null) ? android.graphics.Color.rgb(12, 14, 18) : num.intValue();
        if (iRgb == this.targetBackgroundColor) {
            return;
        }
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        this.previousBackgroundColor = backgroundColor(jElapsedRealtime);
        this.targetBackgroundColor = iRgb;
        this.backgroundChangedAt = jElapsedRealtime;
        invalidate();
    }

    private final void fpCommitPalette() {
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn((this.opacityPercent * 255) / 100, 51, 255);
        this.backgroundPaint.setColor(android.graphics.Color.argb(iCoerceIn, 12, 14, 18));
        this.strokePaint.setColor(android.graphics.Color.argb(kotlin.ranges.RangesKt.coerceAtLeast((int) (iCoerceIn * 0.16f), 10), 255, 255, 255));
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(kotlin.ranges.RangesKt.coerceAtLeast(android.view.View.MeasureSpec.getSize(widthMeasureSpec), 1), kotlin.ranges.RangesKt.coerceAtLeast(android.view.View.MeasureSpec.getSize(heightMeasureSpec), 1));
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        java.lang.Integer num = this.speedKmh;
        if (num != null) {
            int iIntValue = num.intValue();
            com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay.Rect rect = com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay.INSTANCE.rect(getWidth(), getHeight(), this.xPercent, this.yPercent, this.sizePercent);
            float width = rect.getWidth();
            float height = rect.getHeight();
            float left = rect.getLeft() + (width / 2.0f);
            this.rect.set(rect.getLeft(), rect.getTop(), rect.getLeft() + width, rect.getTop() + height);
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
            int iBackgroundColor = backgroundColor(jElapsedRealtime);
            this.backgroundPaint.setColor(android.graphics.Color.argb(kotlin.ranges.RangesKt.coerceIn((this.opacityPercent * 255) / 100, 51, 255), android.graphics.Color.red(iBackgroundColor), android.graphics.Color.green(iBackgroundColor), android.graphics.Color.blue(iBackgroundColor)));
            if (com.shilapi.xcertplay.ClusterMusicView.INSTANCE.progress$common(jElapsedRealtime, this.backgroundChangedAt) < 1.0f) {
                postInvalidateOnAnimation();
            }
            float f = 0.22f * height;
            canvas.drawRoundRect(this.rect, f, f, this.backgroundPaint);
            canvas.drawRoundRect(this.rect, f, f, this.strokePaint);
            if (this.useAlbumColor) {
                double dCalculateLuminance = androidx.core.graphics.ColorUtils.calculateLuminance(iBackgroundColor) + 0.05d;
                int i = dCalculateLuminance / 0.05d >= 1.05d / dCalculateLuminance ? com.shilapi.xcertplay.MapTuning.NIGHT_MASK : -1;
                this.speedPaint.setColor(i);
                this.unitPaint.setColor(i);
            } else {
                this.speedPaint.setColor(-1);
                this.unitPaint.setColor(android.graphics.Color.argb(com.shilapi.xcertplay.airplay.NtpClock.PT_REQUEST, 220, 220, 225));
            }
            this.speedPaint.setTextSize(0.48f * height);
            this.unitPaint.setTextSize(0.16f * height);
            android.graphics.Rect rect2 = new android.graphics.Rect();
            android.graphics.Rect rect3 = new android.graphics.Rect();
            java.lang.String strValueOf = java.lang.String.valueOf(iIntValue);
            this.speedPaint.getTextBounds(strValueOf, 0, strValueOf.length(), rect2);
            this.unitPaint.getTextBounds("km/h", 0, 4, rect3);
            float f2 = 0.06f * height;
            float top = rect.getTop() + ((height - ((rect2.height() + f2) + rect3.height())) / 2.0f);
            float f3 = top - rect2.top;
            float fHeight = ((top + rect2.height()) + f2) - rect3.top;
            canvas.drawText(strValueOf, left, f3, this.speedPaint);
            canvas.drawText("km/h", left, fHeight, this.unitPaint);
        }
    }
}
