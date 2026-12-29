package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SidePanelRestoreArrowView.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001+B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u001bJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0014J0\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u0014H\u0014J\u0010\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020(H\u0014J\u0010\u0010)\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J\u0010\u0010*\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006,"}, d2 = {"Lcom/shilapi/xcertplay/SidePanelRestoreArrowView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "density", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pillPath", "Landroid/graphics/Path;", "borderPath", "chevronPath", "pillRect", "Landroid/graphics/RectF;", "borderRect", "fillPaint", "Landroid/graphics/Paint;", "borderPaint", "chevronPaint", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "edge", "getEdge", "()I", "setEdge", "(I)V", "preferredSize", "Lkotlin/Pair;", "dispatchSetPressed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pressed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onLayout", "changed", "left", "top", "right", "bottom", "onDraw", "canvas", "Landroid/graphics/Canvas;", "dp", "dpInt", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SidePanelRestoreArrowView extends android.view.View {

    @java.lang.Deprecated
    public static final int BORDER_COLOR_NORMAL = 1157627903;

    @java.lang.Deprecated
    public static final int BORDER_COLOR_PRESSED = 2013265919;

    @java.lang.Deprecated
    public static final int CHEVRON_COLOR_NORMAL = -855638017;

    @java.lang.Deprecated
    public static final int CHEVRON_COLOR_PRESSED = -1;

    @java.lang.Deprecated
    public static final float CHEVRON_HALF_DEPTH_DP = 5.5f;

    @java.lang.Deprecated
    public static final float CHEVRON_HALF_SPAN_DP = 9.5f;
    private static final com.shilapi.xcertplay.SidePanelRestoreArrowView.Companion Companion = new com.shilapi.xcertplay.SidePanelRestoreArrowView.Companion(null);

    @java.lang.Deprecated
    public static final int FILL_COLOR_NORMAL = 1493172224;

    @java.lang.Deprecated
    public static final int FILL_COLOR_PRESSED = -1979711488;

    @java.lang.Deprecated
    public static final float HIT_SIZE_DP = 56.0f;

    @java.lang.Deprecated
    public static final float PILL_HEIGHT_DP = 46.0f;

    @java.lang.Deprecated
    public static final float PILL_RADIUS_DP = 12.0f;

    @java.lang.Deprecated
    public static final float PILL_WIDTH_DP = 46.0f;
    private final android.graphics.Paint borderPaint;
    private final android.graphics.Path borderPath;
    private final android.graphics.RectF borderRect;
    private final android.graphics.Paint chevronPaint;
    private final android.graphics.Path chevronPath;
    private final float density;
    private int edge;
    private final android.graphics.Paint fillPaint;
    private final android.graphics.Path pillPath;
    private final android.graphics.RectF pillRect;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SidePanelRestoreArrowView(android.content.Context context) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.density = context.getResources().getDisplayMetrics().density;
        this.pillPath = new android.graphics.Path();
        this.borderPath = new android.graphics.Path();
        this.chevronPath = new android.graphics.Path();
        this.pillRect = new android.graphics.RectF();
        this.borderRect = new android.graphics.RectF();
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.FILL);
        this.fillPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setStyle(android.graphics.Paint.Style.STROKE);
        paint2.setStrokeWidth(dp(1.2f));
        this.borderPaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setStyle(android.graphics.Paint.Style.STROKE);
        paint3.setStrokeWidth(dp(3.0f));
        paint3.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint3.setStrokeJoin(android.graphics.Paint.Join.ROUND);
        this.chevronPaint = paint3;
        this.edge = 5;
        setVisibility(8);
        setClickable(true);
        setFocusable(true);
        setContentDescription(context.getString(com.shilapi.xcertplay.host.R.string.side_panel_show));
    }

    /* JADX INFO: renamed from: fpFetchEdge, reason: from getter */
    public final int getEdge() {
        return this.edge;
    }

    public final void fpAssignEdge(int i) {
        if (this.edge == i) {
            return;
        }
        this.edge = i;
        invalidate();
    }

    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> fpPreferredDim() {
        int iDpInt = dpInt(56.0f);
        return kotlin.TuplesKt.to(java.lang.Integer.valueOf(iDpInt), java.lang.Integer.valueOf(iDpInt));
    }

    @Override // android.view.View
    protected void dispatchSetPressed(boolean pressed) {
        super.dispatchSetPressed(pressed);
        invalidate();
    }

    @Override // android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(right - left, 0);
            int iCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast(bottom - top, 0);
            setSystemGestureExclusionRects((iCoerceAtLeast <= 0 || iCoerceAtLeast2 <= 0) ? kotlin.collections.CollectionsKt.emptyList() : kotlin.collections.CollectionsKt.listOf(new android.graphics.Rect(0, 0, iCoerceAtLeast, iCoerceAtLeast2)));
        }
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fCoerceAtMost = kotlin.ranges.RangesKt.coerceAtMost(dp(46.0f), width);
        float fCoerceAtMost2 = kotlin.ranges.RangesKt.coerceAtMost(dp(46.0f), height);
        float f = (width - fCoerceAtMost) / 2.0f;
        float f2 = (height - fCoerceAtMost2) / 2.0f;
        float fCoerceAtMost3 = kotlin.ranges.RangesKt.coerceAtMost(dp(12.0f), java.lang.Math.min(fCoerceAtMost, fCoerceAtMost2) / 2.0f);
        this.pillRect.set(f, f2, fCoerceAtMost + f, fCoerceAtMost2 + f2);
        this.fillPaint.setColor(isPressed() ? FILL_COLOR_PRESSED : FILL_COLOR_NORMAL);
        this.borderPaint.setColor(isPressed() ? BORDER_COLOR_PRESSED : BORDER_COLOR_NORMAL);
        this.chevronPaint.setColor(isPressed() ? -1 : CHEVRON_COLOR_NORMAL);
        this.pillPath.reset();
        this.pillPath.addRoundRect(this.pillRect, fCoerceAtMost3, fCoerceAtMost3, android.graphics.Path.Direction.CW);
        canvas.drawPath(this.pillPath, this.fillPaint);
        float strokeWidth = this.borderPaint.getStrokeWidth() / 2.0f;
        this.borderRect.set(this.pillRect.left + strokeWidth, this.pillRect.top + strokeWidth, this.pillRect.right - strokeWidth, this.pillRect.bottom - strokeWidth);
        this.borderPath.reset();
        float f3 = fCoerceAtMost3 - strokeWidth;
        this.borderPath.addRoundRect(this.borderRect, kotlin.ranges.RangesKt.coerceAtLeast(f3, 0.0f), kotlin.ranges.RangesKt.coerceAtLeast(f3, 0.0f), android.graphics.Path.Direction.CW);
        canvas.drawPath(this.borderPath, this.borderPaint);
        float fCenterX = this.pillRect.centerX();
        float fCenterY = this.pillRect.centerY();
        float fDp = dp(5.5f);
        float fDp2 = dp(9.5f);
        this.chevronPath.reset();
        int i = this.edge;
        if (i == 3) {
            float f4 = fCenterX - fDp;
            this.chevronPath.moveTo(f4, fCenterY - fDp2);
            this.chevronPath.lineTo(fCenterX + fDp, fCenterY);
            this.chevronPath.lineTo(f4, fCenterY + fDp2);
        } else if (i == 80) {
            float f5 = fCenterY + fDp;
            this.chevronPath.moveTo(fCenterX - fDp2, f5);
            this.chevronPath.lineTo(fCenterX, fCenterY - fDp);
            this.chevronPath.lineTo(fCenterX + fDp2, f5);
        } else {
            float f6 = fCenterX + fDp;
            this.chevronPath.moveTo(f6, fCenterY - fDp2);
            this.chevronPath.lineTo(fCenterX - fDp, fCenterY);
            this.chevronPath.lineTo(f6, fCenterY + fDp2);
        }
        canvas.drawPath(this.chevronPath, this.chevronPaint);
    }

    private final float dp(float value) {
        return value * this.density;
    }

    private final int dpInt(float value) {
        return java.lang.Math.round(value * this.density);
    }

    /* JADX INFO: compiled from: SidePanelRestoreArrowView.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/SidePanelRestoreArrowView$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "HIT_SIZE_DP", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PILL_WIDTH_DP", "PILL_HEIGHT_DP", "PILL_RADIUS_DP", "CHEVRON_HALF_DEPTH_DP", "CHEVRON_HALF_SPAN_DP", "FILL_COLOR_NORMAL", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "FILL_COLOR_PRESSED", "BORDER_COLOR_NORMAL", "BORDER_COLOR_PRESSED", "CHEVRON_COLOR_NORMAL", "CHEVRON_COLOR_PRESSED", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
