package com.shilapi.xcertplay;

/* JADX INFO: compiled from: MapTuning.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0010J \u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J \u0010\u0019\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0006\u0010\u001d\u001a\u00020\bR\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/CroppedMap;", "Landroid/view/TextureView;", "Landroid/view/TextureView$SurfaceTextureListener;", "context", "Landroid/content/Context;", "connect", "Lkotlin/Function1;", "Landroid/view/Surface;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "release", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "main", "Landroid/os/Handler;", "target", "tuning", "Lcom/shilapi/xcertplay/MapTuning;", "update", "value", "onSurfaceTextureAvailable", "texture", "Landroid/graphics/SurfaceTexture;", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "onSurfaceTextureSizeChanged", "onSurfaceTextureUpdated", "onSurfaceTextureDestroyed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "closeOutput", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CroppedMap extends android.view.TextureView implements android.view.TextureView.SurfaceTextureListener {
    private final kotlin.jvm.functions.Function1<android.view.Surface, kotlin.Unit> connect;
    private final android.os.Handler main;
    private final kotlin.jvm.functions.Function1<android.view.Surface, kotlin.Unit> release;
    private android.view.Surface target;
    private com.shilapi.xcertplay.MapTuning tuning;

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(android.graphics.SurfaceTexture texture) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CroppedMap(android.content.Context context, kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> function2) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "connect");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "release");
        this.connect = function1;
        this.release = function2;
        this.main = new android.os.Handler(android.os.Looper.getMainLooper());
        this.tuning = new com.shilapi.xcertplay.MapTuning(0, 0, 0, 0, 0, 31, null);
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public final void update(com.shilapi.xcertplay.MapTuning value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        this.tuning = value;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        setTransform(value.transform(getWidth(), getHeight()));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(android.graphics.SurfaceTexture texture, int width, int height) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
        closeOutput();
        android.view.Surface surface = new android.view.Surface(texture);
        this.target = surface;
        update(this.tuning);
        this.connect.invoke(surface);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture texture, int width, int height) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
        update(this.tuning);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(final android.graphics.SurfaceTexture texture) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texture, "texture");
        closeOutput();
        this.main.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CroppedMap$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                texture.release();
            }
        }, 1000L);
        return false;
    }

    public final void closeOutput() {
        final android.view.Surface surface = this.target;
        if (surface == null) {
            return;
        }
        this.target = null;
        this.release.invoke(surface);
        this.main.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CroppedMap$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                surface.release();
            }
        }, 1000L);
    }
}
