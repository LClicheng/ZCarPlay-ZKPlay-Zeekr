package com.shilapi.xcertplay;

/* JADX INFO: compiled from: MapEmbedService.kt */
@kotlin.Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\r"}, d2 = {"com/shilapi/xcertplay/MapEmbedService$Embed$video$1$1", "Landroid/view/TextureView$SurfaceTextureListener;", "onSurfaceTextureAvailable", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "texture", "Landroid/graphics/SurfaceTexture;", "w", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "h", "onSurfaceTextureSizeChanged", "onSurfaceTextureUpdated", "onSurfaceTextureDestroyed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MapEmbedService$Embed$video$1$1 implements android.view.TextureView.SurfaceTextureListener {
    final /* synthetic */ android.view.TextureView $this_apply;
    final /* synthetic */ com.shilapi.xcertplay.MapEmbedService.Embed this$0;
    final /* synthetic */ com.shilapi.xcertplay.MapEmbedService this$1;

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(android.graphics.SurfaceTexture texture) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
    }

    MapEmbedService$Embed$video$1$1(com.shilapi.xcertplay.MapEmbedService.Embed embed, android.view.TextureView textureView, com.shilapi.xcertplay.MapEmbedService mapEmbedService) {
        this.this$0 = embed;
        this.$this_apply = textureView;
        this.this$1 = mapEmbedService;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(android.graphics.SurfaceTexture texture, int w, int h) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
        if (this.this$0.released) {
            return;
        }
        com.shilapi.xcertplay.MapEmbedService.INSTANCE.cropToFill$common(this.$this_apply, w, h);
        com.shilapi.xcertplay.MapEmbedService.Embed embed = this.this$0;
        android.view.Surface surface = new android.view.Surface(texture);
        com.shilapi.xcertplay.MapMirrors.INSTANCE.set(this.this$0.key, surface);
        embed.surface = surface;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture texture, int w, int h) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
        com.shilapi.xcertplay.MapEmbedService.INSTANCE.cropToFill$common(this.$this_apply, w, h);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(final android.graphics.SurfaceTexture texture) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
        com.shilapi.xcertplay.MapMirrors.INSTANCE.set(this.this$0.key, (android.view.Surface) null);
        final android.view.Surface surface = this.this$0.surface;
        this.this$0.surface = null;
        this.this$1.main.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.MapEmbedService$Embed$video$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.MapEmbedService$Embed$video$1$1.onSurfaceTextureDestroyed$lambda$1(surface, texture);
            }
        }, 1000L);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSurfaceTextureDestroyed$lambda$1(android.view.Surface surface, android.graphics.SurfaceTexture surfaceTexture) {
        if (surface != null) {
            surface.release();
        }
        surfaceTexture.release();
    }
}
