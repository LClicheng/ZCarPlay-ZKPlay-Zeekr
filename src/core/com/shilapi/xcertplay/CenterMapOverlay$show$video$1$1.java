package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CenterMapOverlay.kt */
@kotlin.Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\r"}, d2 = {"com/shilapi/xcertplay/CenterMapOverlay$show$video$1$1", "Landroid/view/TextureView$SurfaceTextureListener;", "onSurfaceTextureAvailable", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "texture", "Landroid/graphics/SurfaceTexture;", "w", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "h", "onSurfaceTextureSizeChanged", "onSurfaceTextureUpdated", "onSurfaceTextureDestroyed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CenterMapOverlay$show$video$1$1 implements android.view.TextureView.SurfaceTextureListener {
    final /* synthetic */ kotlin.jvm.functions.Function1<android.view.Surface, kotlin.Unit> $onSurface;
    final /* synthetic */ kotlin.jvm.internal.Ref.ObjectRef<android.view.Surface> $surface;

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture texture, int w, int h) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(android.graphics.SurfaceTexture texture) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
    }

    /* JADX WARN: Multi-variable type inference failed */
    CenterMapOverlay$show$video$1$1(kotlin.jvm.internal.Ref.ObjectRef<android.view.Surface> objectRef, kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> function1) {
        this.$surface = objectRef;
        this.$onSurface = function1;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(android.graphics.SurfaceTexture texture, int w, int h) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
        kotlin.jvm.internal.Ref.ObjectRef<android.view.Surface> objectRef = this.$surface;
        android.view.Surface surface = new android.view.Surface(texture);
        this.$onSurface.invoke(surface);
        objectRef.element = surface;
        com.shilapi.xcertplay.DiagnosticLog.i(com.shilapi.xcertplay.CenterMapOverlay.TAG, "card surface " + w + "x" + h);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(final android.graphics.SurfaceTexture texture) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
        this.$onSurface.invoke((java.lang.Object) null);
        final android.view.Surface surface = (android.view.Surface) this.$surface.element;
        this.$surface.element = null;
        com.shilapi.xcertplay.CenterMapOverlay.main.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CenterMapOverlay$show$video$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.CenterMapOverlay$show$video$1$1.onSurfaceTextureDestroyed$lambda$0(surface, texture);
            }
        }, 1000L);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSurfaceTextureDestroyed$lambda$0(android.view.Surface surface, android.graphics.SurfaceTexture surfaceTexture) {
        if (surface != null) {
            surface.release();
        }
        surfaceTexture.release();
    }
}
