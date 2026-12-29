package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayFloatingFolderCoordinator.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayPluginFolderContainer;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "coordinator", "Lcom/shilapi/xcertplay/CarPlayFloatingFolderCoordinator;", "getCoordinator$common", "()Lcom/shilapi/xcertplay/CarPlayFloatingFolderCoordinator;", "setCoordinator$common", "(Lcom/shilapi/xcertplay/CarPlayFloatingFolderCoordinator;)V", "dispatchTouchEvent", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ev", "Landroid/view/MotionEvent;", "dispatchDraw", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "canvas", "Landroid/graphics/Canvas;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayPluginFolderContainer extends android.widget.FrameLayout {
    private com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator coordinator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarPlayPluginFolderContainer(android.content.Context context) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(false);
        setFocusable(false);
    }

    /* JADX INFO: renamed from: getCoordinator$common, reason: from getter */
    public final com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator getCoordinator() {
        return this.coordinator;
    }

    public final void setCoordinator$common(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator) {
        this.coordinator = carPlayFloatingFolderCoordinator;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(android.view.MotionEvent ev) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ev, "ev");
        com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator = this.coordinator;
        if (carPlayFloatingFolderCoordinator == null) {
            return super.dispatchTouchEvent(ev);
        }
        return carPlayFloatingFolderCoordinator.handleContainerDispatchTouch$common(ev, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayPluginFolderContainer$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.CarPlayPluginFolderContainer.dispatchTouchEvent$lambda$0(this.f$0, (android.view.MotionEvent) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dispatchTouchEvent$lambda$0(com.shilapi.xcertplay.CarPlayPluginFolderContainer carPlayPluginFolderContainer, android.view.MotionEvent motionEvent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(motionEvent, "forwarded");
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator = this.coordinator;
        if (carPlayFloatingFolderCoordinator != null) {
            carPlayFloatingFolderCoordinator.drawOverlayDecorations$common(canvas);
        }
    }
}
