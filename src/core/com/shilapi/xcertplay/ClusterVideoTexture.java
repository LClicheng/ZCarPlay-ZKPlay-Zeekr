package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ClusterVideoTexture.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0010\u001a\u00020\u0007H\u0002J\b\u0010\u0011\u001a\u00020\u0007H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/ClusterVideoTexture;", "Landroid/view/TextureView;", "Ljava/io/Closeable;", "context", "Landroid/content/Context;", "onPresented", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onSurface", "Lkotlin/Function1;", "Landroid/view/Surface;", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "output", "pictureBinding", "Lcom/shilapi/xcertplay/CarPlayPicture$Binding;", "releaseOutput", "close", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterVideoTexture extends android.view.TextureView implements java.io.Closeable {
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onPresented;
    private final kotlin.jvm.functions.Function1<android.view.Surface, kotlin.Unit> onSurface;
    private android.view.Surface output;
    private final com.shilapi.xcertplay.CarPlayPicture.Binding pictureBinding;

    public /* synthetic */ ClusterVideoTexture(android.content.Context context, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.ClusterVideoTexture$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return kotlin.Unit.INSTANCE;
            }
        } : function0, function1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ClusterVideoTexture(android.content.Context context, kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> function1) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "onPresented");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onSurface");
        this.onPresented = function0;
        this.onSurface = function1;
        this.pictureBinding = new com.shilapi.xcertplay.CarPlayPicture.Binding(this);
        setOpaque(false);
        setSurfaceTextureListener(new android.view.TextureView.SurfaceTextureListener() { // from class: com.shilapi.xcertplay.ClusterVideoTexture.2
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture texture, int width, int height) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(android.graphics.SurfaceTexture texture, int width, int height) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
                com.shilapi.xcertplay.ClusterVideoTexture.this.releaseOutput();
                texture.setDefaultBufferSize(com.shilapi.xcertplay.GeelyClusterDisplay.STREAM_WIDTH, 720);
                com.shilapi.xcertplay.ClusterVideoTexture clusterVideoTexture = com.shilapi.xcertplay.ClusterVideoTexture.this;
                android.view.Surface surface = new android.view.Surface(texture);
                com.shilapi.xcertplay.ClusterVideoTexture.this.onSurface.invoke(surface);
                clusterVideoTexture.output = surface;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(android.graphics.SurfaceTexture texture) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
                com.shilapi.xcertplay.ClusterVideoTexture.this.onPresented.invoke();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(android.graphics.SurfaceTexture texture) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
                com.shilapi.xcertplay.ClusterVideoTexture.this.releaseOutput();
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releaseOutput() {
        if (this.output == null) {
            return;
        }
        this.onSurface.invoke((java.lang.Object) null);
        android.view.Surface surface = this.output;
        if (surface != null) {
            surface.release();
        }
        this.output = null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.pictureBinding.close();
        setSurfaceTextureListener(null);
        releaseOutput();
    }
}
