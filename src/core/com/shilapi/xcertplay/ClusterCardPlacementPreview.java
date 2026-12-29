package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ClusterCardPlacementPreview.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0012B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/ClusterCardPlacementPreview;", "Landroid/view/View;", "context", "Landroid/content/Context;", "mode", "Lcom/shilapi/xcertplay/ClusterCardPlacementPreview$Mode;", "<init>", "(Landroid/content/Context;Lcom/shilapi/xcertplay/ClusterCardPlacementPreview$Mode;)V", "stroke", "Landroid/graphics/Paint;", "full", "small", "smallWindow", "label", "onDraw", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "canvas", "Landroid/graphics/Canvas;", "Mode", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterCardPlacementPreview extends android.view.View {
    private final android.graphics.Paint full;
    private final android.graphics.Paint label;
    private final com.shilapi.xcertplay.ClusterCardPlacementPreview.Mode mode;
    private final android.graphics.Paint small;
    private final android.graphics.Paint smallWindow;
    private final android.graphics.Paint stroke;

    /* JADX INFO: compiled from: ClusterCardPlacementPreview.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/ClusterCardPlacementPreview$Mode;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "FULL", "SMALL", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Mode {
        FULL,
        SMALL;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.ClusterCardPlacementPreview.Mode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClusterCardPlacementPreview(android.content.Context context, com.shilapi.xcertplay.ClusterCardPlacementPreview.Mode mode) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mode, "mode");
        this.mode = mode;
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setColor(android.graphics.Color.rgb(com.shilapi.xcertplay.airplay.CarPlayDisplayScale.MAX_PERCENT, com.shilapi.xcertplay.transport.Ch341I2cTransport.UIO_STREAM, 193));
        paint.setStyle(android.graphics.Paint.Style.STROKE);
        paint.setStrokeWidth(getResources().getDisplayMetrics().density);
        this.stroke = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setColor(android.graphics.Color.rgb(51, 139, 255));
        this.full = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setColor(android.graphics.Color.rgb(255, 179, 71));
        this.small = paint3;
        android.graphics.Paint paint4 = new android.graphics.Paint();
        paint4.setColor(android.graphics.Color.argb(38, 255, 179, 71));
        this.smallWindow = paint4;
        android.graphics.Paint paint5 = new android.graphics.Paint(1);
        paint5.setColor(-1);
        paint5.setTextSize(getResources().getDisplayMetrics().scaledDensity * 13.0f);
        this.label = paint5;
    }

    public /* synthetic */ ClusterCardPlacementPreview(android.content.Context context, com.shilapi.xcertplay.ClusterCardPlacementPreview.Mode mode, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? com.shilapi.xcertplay.ClusterCardPlacementPreview.Mode.FULL : mode);
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = getResources().getDisplayMetrics().density;
        float f2 = f * 14.0f;
        float f3 = 28.0f * f;
        float f4 = 2;
        float f5 = f2 * f4;
        float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(java.lang.Math.min((getWidth() - f5) / 1920.0f, ((getHeight() - f5) - f3) / 720.0f), 0.0f);
        if (fCoerceAtLeast <= 0.0f) {
            return;
        }
        float f6 = 1920.0f * fCoerceAtLeast;
        float f7 = 720.0f * fCoerceAtLeast;
        float width = (getWidth() - f6) / 2.0f;
        float f8 = f3 + f2;
        float f9 = width + f6;
        float f10 = f8 + f7;
        float f11 = 7.0f * f;
        canvas.drawRoundRect(new android.graphics.RectF(width, f8, f9, f10), f11, f11, this.stroke);
        if (this.mode == com.shilapi.xcertplay.ClusterCardPlacementPreview.Mode.FULL) {
            com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
            android.content.Context context = getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iFpPullDashTurnTileLayerXPercent = airPlayPersistence.fpPullDashTurnTileLayerXPercent(context);
            com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence2 = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
            android.content.Context context2 = getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iFpPullDashTurnTileLayerYPercent = airPlayPersistence2.fpPullDashTurnTileLayerYPercent(context2);
            com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence3 = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
            android.content.Context context3 = getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            onDraw$card(canvas, width, fCoerceAtLeast, f8, f, iFpPullDashTurnTileLayerXPercent, iFpPullDashTurnTileLayerYPercent, airPlayPersistence3.fpPullDashTurnTileLayerDimPercent(context3), this.full);
            canvas.drawCircle(width + (f * 6.0f), (f * 10.0f) + f2, f * 4.0f, this.full);
            canvas.drawText(getContext().getString(com.shilapi.xcertplay.host.R.string.card_preview_full), width + (f * 16.0f), f2 + f2, this.label);
            return;
        }
        float f12 = (0.55f * f6) + width;
        float f13 = f6 * 0.45f;
        canvas.drawRect(new android.graphics.RectF(f12, f8, f9, f10), this.smallWindow);
        com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence4 = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
        android.content.Context context4 = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        float fFpPullDashSmallViewportTileXPercent = (airPlayPersistence4.fpPullDashSmallViewportTileXPercent(context4) / 100.0f) * f13;
        com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence5 = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
        android.content.Context context5 = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        float fFpPullDashSmallViewportTileYPercent = (airPlayPersistence5.fpPullDashSmallViewportTileYPercent(context5) / 100.0f) * f7;
        com.shilapi.xcertplay.airplay.ClusterTurnCardOverlay clusterTurnCardOverlay = com.shilapi.xcertplay.airplay.ClusterTurnCardOverlay.INSTANCE;
        com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence6 = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
        android.content.Context context6 = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        float height = clusterTurnCardOverlay.card(1000, 1000, 50, 50, airPlayPersistence6.fpPullDashSmallViewportTileDimPercent(context6)).getHeight() * (f13 / 1000.0f);
        float f14 = f12 + fFpPullDashSmallViewportTileXPercent;
        float f15 = (2.64f * height) / f4;
        float f16 = f8 + fFpPullDashSmallViewportTileYPercent;
        float f17 = height / f4;
        android.graphics.RectF rectF = new android.graphics.RectF(f14 - f15, f16 - f17, f14 + f15, f16 + f17);
        float f18 = 5.0f * f;
        canvas.drawRoundRect(rectF, f18, f18, this.small);
        canvas.drawCircle(width + (f * 6.0f), (f * 10.0f) + f2, f * 4.0f, this.small);
        canvas.drawText(getContext().getString(com.shilapi.xcertplay.host.R.string.card_preview_small), width + (f * 16.0f), f2 + f2, this.label);
    }

    private static final void onDraw$card(android.graphics.Canvas canvas, float f, float f2, float f3, float f4, int i, int i2, int i3, android.graphics.Paint paint) {
        com.shilapi.xcertplay.airplay.ClusterTurnCardOverlay.CardRect cardRectCard = com.shilapi.xcertplay.airplay.ClusterTurnCardOverlay.INSTANCE.card(com.shilapi.xcertplay.GeelyClusterDisplay.STREAM_WIDTH, 720, i, i2, i3);
        float f5 = f4 * 5.0f;
        canvas.drawRoundRect(new android.graphics.RectF((cardRectCard.getLeft() * f2) + f, (cardRectCard.getTop() * f2) + f3, f + ((cardRectCard.getLeft() + cardRectCard.getWidth()) * f2), f3 + ((cardRectCard.getTop() + cardRectCard.getHeight()) * f2)), f5, f5, paint);
    }
}
