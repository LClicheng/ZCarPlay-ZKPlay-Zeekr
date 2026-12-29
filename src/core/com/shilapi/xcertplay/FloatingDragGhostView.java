package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayFloatingFolderCoordinator.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0014R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/FloatingDragGhostView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "sourceButton", "fallbackSizePx", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/content/Context;Landroid/view/View;I)V", "rect", "Landroid/graphics/RectF;", "onDraw", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "canvas", "Landroid/graphics/Canvas;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class FloatingDragGhostView extends android.view.View {
    private final int fallbackSizePx;
    private final android.graphics.RectF rect;
    private final android.view.View sourceButton;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingDragGhostView(android.content.Context context, android.view.View view, int i) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "sourceButton");
        this.sourceButton = view;
        this.fallbackSizePx = i;
        this.rect = new android.graphics.RectF();
        setElevation(context.getResources().getDisplayMetrics().density * 22.0f);
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        this.rect.set(0.0f, 0.0f, getWidth(), getHeight());
        com.shilapi.xcertplay.CarPlayFloatingFolderCoordinatorKt.fpSketchLiveOriginCtrl(canvas, this.sourceButton, this.rect, this.fallbackSizePx);
    }
}
