package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayFloatingFolderCoordinator.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u001d\u001a\u00020\u0012J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0014H\u0014J0\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u0012H\u0014J\u0010\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(H\u0014R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/shilapi/xcertplay/FloatingFolderButtonView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "dpF", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "fillPaint", "Landroid/graphics/Paint;", "borderPaint", "tileRect", "Landroid/graphics/RectF;", "members", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/FloatingPluginItemEntry;", "fallbackSourceSize", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "dragging", "getDragging", "()Z", "setDragging", "(Z)V", "updateMembers", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "items", "sourceSizePx", "dispatchSetPressed", "pressed", "onLayout", "changed", "left", "top", "right", "bottom", "onDraw", "canvas", "Landroid/graphics/Canvas;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FloatingFolderButtonView extends android.view.View {
    private final android.graphics.Paint borderPaint;
    private final kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> dpF;
    private boolean dragging;
    private int fallbackSourceSize;
    private final android.graphics.Paint fillPaint;
    private java.util.List<com.shilapi.xcertplay.FloatingPluginItemEntry> members;
    private final android.graphics.RectF tileRect;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FloatingFolderButtonView(android.content.Context context, kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Float> function1) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "dpF");
        this.dpF = function1;
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.FILL);
        this.fillPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setStyle(android.graphics.Paint.Style.STROKE);
        this.borderPaint = paint2;
        this.tileRect = new android.graphics.RectF();
        this.members = kotlin.collections.CollectionsKt.emptyList();
        this.fallbackSourceSize = 70;
        setClickable(true);
        setFocusable(true);
        setContentDescription(com.shilapi.xcertplay.CarPlayFloatingFolderStoreKt.fpOpFolderUiChinese(context) ? "快捷工具文件夹" : "Shortcuts Folder");
    }

    /* JADX INFO: renamed from: fpFetchDragging, reason: from getter */
    public final boolean getDragging() {
        return this.dragging;
    }

    public final void setDragging(boolean z) {
        if (this.dragging == z) {
            return;
        }
        this.dragging = z;
        invalidate();
    }

    public final void fpPatchMembers(java.util.List<com.shilapi.xcertplay.FloatingPluginItemEntry> list, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "items");
        this.members = list;
        this.fallbackSourceSize = kotlin.ranges.RangesKt.coerceAtLeast(i, 48);
        invalidate();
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
        int i;
        int i2;
        float fCoerceIn;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fMin = java.lang.Math.min(width, height) * 0.84f;
        float f = fMin / 2.0f;
        float f2 = width / 2.0f;
        float f3 = height / 2.0f;
        android.graphics.Paint paint = this.fillPaint;
        if (this.dragging) {
            i = -1122887648;
        } else {
            i = isPressed() ? -1726603994 : 1930434078;
        }
        paint.setColor(i);
        android.graphics.Paint paint2 = this.borderPaint;
        if (this.dragging) {
            i2 = -22746;
        } else {
            i2 = isPressed() ? -1712272993 : 1523901428;
        }
        paint2.setColor(i2);
        android.graphics.Paint paint3 = this.borderPaint;
        if (this.dragging) {
            fCoerceIn = kotlin.ranges.RangesKt.coerceIn(0.044f * fMin, ((java.lang.Number) this.dpF.invoke(java.lang.Float.valueOf(2.4f))).floatValue(), ((java.lang.Number) this.dpF.invoke(java.lang.Float.valueOf(4.2f))).floatValue());
        } else {
            fCoerceIn = kotlin.ranges.RangesKt.coerceIn(0.025f * fMin, ((java.lang.Number) this.dpF.invoke(java.lang.Float.valueOf(1.5f))).floatValue(), ((java.lang.Number) this.dpF.invoke(java.lang.Float.valueOf(2.4f))).floatValue());
        }
        paint3.setStrokeWidth(fCoerceIn);
        canvas.drawCircle(f2, f3, f, this.fillPaint);
        canvas.drawCircle(f2, f3, kotlin.ranges.RangesKt.coerceAtLeast(f - (this.borderPaint.getStrokeWidth() / 2.0f), 0.0f), this.borderPaint);
        int iMin = java.lang.Math.min(this.members.size(), 4);
        float f4 = 0.34f * fMin;
        float f5 = fMin * 0.165f;
        for (int i3 = 0; i3 < iMin; i3++) {
            int i4 = i3 / 2;
            float f6 = (i3 % 2 == 0 ? -f5 : f5) + f2;
            float f7 = (i4 == 0 ? -f5 : f5) + f3;
            float f8 = f4 / 2.0f;
            this.tileRect.set(f6 - f8, f7 - f8, f6 + f8, f7 + f8);
            com.shilapi.xcertplay.CarPlayFloatingFolderCoordinatorKt.fpSketchLiveOriginCtrl(canvas, this.members.get(i3).fpFetchCtrlWidget(), this.tileRect, this.fallbackSourceSize);
        }
    }
}
