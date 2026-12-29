package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayBlackCornerOverlay.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tJ\u0010\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayBlackCornerOverlay;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "paint", "Landroid/graphics/Paint;", "content", "Landroid/graphics/RectF;", "ring", "Landroid/graphics/Path;", "bitmapPaint", "iphoneMask", "Lcom/shilapi/xcertplay/IphoneCornerMask;", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "radiusDp", "getRadiusDp", "()I", "setRadiusDp", "(I)V", "setContentBounds", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bounds", "setIphoneMask", "mask", "onDraw", "canvas", "Landroid/graphics/Canvas;", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayBlackCornerOverlay extends android.view.View {
    public static final int IPHONE_MASK = -1;
    public static final int MAX_RADIUS_DP = 48;
    private final android.graphics.Paint bitmapPaint;
    private final android.graphics.RectF content;
    private com.shilapi.xcertplay.IphoneCornerMask iphoneMask;
    private final android.graphics.Paint paint;
    private int radiusDp;
    private final android.graphics.Path ring;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.CarPlayBlackCornerOverlay.Companion INSTANCE = new com.shilapi.xcertplay.CarPlayBlackCornerOverlay.Companion(null);
    private static final java.util.List<java.lang.Integer> RADII_DP = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{0, 12, 24, 36, 48, -1});

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarPlayBlackCornerOverlay(android.content.Context context) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setColor(com.shilapi.xcertplay.MapTuning.NIGHT_MASK);
        paint.setStyle(android.graphics.Paint.Style.FILL);
        this.paint = paint;
        this.content = new android.graphics.RectF();
        this.ring = new android.graphics.Path();
        this.bitmapPaint = new android.graphics.Paint(3);
    }

    /* JADX INFO: renamed from: fpFetchRadiusDp, reason: from getter */
    public final int getRadiusDp() {
        return this.radiusDp;
    }

    public final void fpAssignRadiusDp(int i) {
        this.radiusDp = kotlin.ranges.RangesKt.coerceIn(i, 0, 48);
        invalidate();
    }

    public final void fpAssignContentBounds(android.graphics.RectF rectF) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rectF, "bounds");
        this.content.set(rectF);
        invalidate();
    }

    public final void fpAssignHandsetMask(com.shilapi.xcertplay.IphoneCornerMask iphoneCornerMask) {
        android.graphics.Bitmap blackPixels;
        com.shilapi.xcertplay.IphoneCornerMask iphoneCornerMask2 = this.iphoneMask;
        this.iphoneMask = iphoneCornerMask;
        invalidate();
        if (iphoneCornerMask2 == iphoneCornerMask || iphoneCornerMask2 == null || (blackPixels = iphoneCornerMask2.getBlackPixels()) == null) {
            return;
        }
        blackPixels.recycle();
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        com.shilapi.xcertplay.IphoneCornerMask iphoneCornerMask = this.iphoneMask;
        if (iphoneCornerMask != null && !this.content.isEmpty() && iphoneCornerMask.getDisplayWidth() > 0) {
            float fCoerceAtMost = kotlin.ranges.RangesKt.coerceAtMost((this.content.width() * iphoneCornerMask.getSize()) / iphoneCornerMask.getDisplayWidth(), java.lang.Math.min(this.content.width(), this.content.height()) / 2.0f);
            if (fCoerceAtMost > 0.0f) {
                java.util.Iterator it = kotlin.collections.CollectionsKt.listOf(new java.lang.Boolean[]{false, true}).iterator();
                while (it.hasNext()) {
                    boolean zBooleanValue = ((java.lang.Boolean) it.next()).booleanValue();
                    java.util.Iterator it2 = kotlin.collections.CollectionsKt.listOf(new java.lang.Boolean[]{false, true}).iterator();
                    while (it2.hasNext()) {
                        boolean zBooleanValue2 = ((java.lang.Boolean) it2.next()).booleanValue();
                        canvas.save();
                        android.graphics.RectF rectF = this.content;
                        float f = zBooleanValue ? rectF.right : rectF.left;
                        android.graphics.RectF rectF2 = this.content;
                        canvas.translate(f, zBooleanValue2 ? rectF2.bottom : rectF2.top);
                        float f2 = -1.0f;
                        float f3 = zBooleanValue ? -1.0f : 1.0f;
                        if (!zBooleanValue2) {
                            f2 = 1.0f;
                        }
                        canvas.scale(f3, f2);
                        canvas.drawBitmap(iphoneCornerMask.getBlackPixels(), (android.graphics.Rect) null, new android.graphics.RectF(0.0f, 0.0f, fCoerceAtMost, fCoerceAtMost), this.bitmapPaint);
                        canvas.restore();
                    }
                }
                return;
            }
            return;
        }
        if (this.radiusDp == 0 || this.content.isEmpty()) {
            return;
        }
        float fCoerceAtMost2 = kotlin.ranges.RangesKt.coerceAtMost(this.radiusDp * getResources().getDisplayMetrics().density, java.lang.Math.min(this.content.width(), this.content.height()) / 2.0f);
        if (fCoerceAtMost2 <= 0.0f) {
            return;
        }
        this.ring.reset();
        this.ring.setFillType(android.graphics.Path.FillType.EVEN_ODD);
        this.ring.addRect(this.content, android.graphics.Path.Direction.CW);
        this.ring.addRoundRect(this.content, fCoerceAtMost2, fCoerceAtMost2, android.graphics.Path.Direction.CW);
        canvas.drawPath(this.ring, this.paint);
    }

    /* JADX INFO: compiled from: CarPlayBlackCornerOverlay.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayBlackCornerOverlay$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_RADIUS_DP", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "IPHONE_MASK", "RADII_DP", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getRADII_DP", "()Ljava/util/List;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.util.List<java.lang.Integer> fpFetchDp() {
            return com.shilapi.xcertplay.CarPlayBlackCornerOverlay.RADII_DP;
        }
    }
}
