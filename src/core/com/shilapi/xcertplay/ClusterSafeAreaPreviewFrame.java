package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ClusterSafeAreaPreviewFrame.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0014J0\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/ClusterSafeAreaPreviewFrame;", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "editor", "Lcom/shilapi/xcertplay/SafeAreaEditorView;", "<init>", "(Landroid/content/Context;Lcom/shilapi/xcertplay/SafeAreaEditorView;)V", "getEditor", "()Lcom/shilapi/xcertplay/SafeAreaEditorView;", "onMeasure", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "widthMeasureSpec", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "heightMeasureSpec", "onLayout", "changed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "left", "top", "right", "bottom", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterSafeAreaPreviewFrame extends android.view.ViewGroup {
    private final com.shilapi.xcertplay.SafeAreaEditorView editor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClusterSafeAreaPreviewFrame(android.content.Context context, com.shilapi.xcertplay.SafeAreaEditorView safeAreaEditorView) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(safeAreaEditorView, "editor");
        this.editor = safeAreaEditorView;
        addView(safeAreaEditorView);
    }

    public final com.shilapi.xcertplay.SafeAreaEditorView getEditor() {
        return this.editor;
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = android.view.View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = android.view.View.MeasureSpec.getSize(heightMeasureSpec);
        setMeasuredDimension(size, size2);
        float fMin = java.lang.Math.min(size / 1920.0f, size2 / 720.0f);
        this.editor.measure(android.view.View.MeasureSpec.makeMeasureSpec((int) (com.shilapi.xcertplay.GeelyClusterDisplay.STREAM_WIDTH * fMin), 1073741824), android.view.View.MeasureSpec.makeMeasureSpec((int) (720 * fMin), 1073741824));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int width = (getWidth() - this.editor.getMeasuredWidth()) / 2;
        int height = (getHeight() - this.editor.getMeasuredHeight()) / 2;
        com.shilapi.xcertplay.SafeAreaEditorView safeAreaEditorView = this.editor;
        safeAreaEditorView.layout(width, height, safeAreaEditorView.getMeasuredWidth() + width, this.editor.getMeasuredHeight() + height);
    }
}
