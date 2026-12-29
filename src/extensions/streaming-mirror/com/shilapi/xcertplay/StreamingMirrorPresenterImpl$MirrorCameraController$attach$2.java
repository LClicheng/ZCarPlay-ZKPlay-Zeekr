package com.shilapi.xcertplay;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.view.TextureView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: StreamingMirrorPresenterImpl.kt */
@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\r"}, d2 = {"com/shilapi/xcertplay/StreamingMirrorPresenterImpl$MirrorCameraController$attach$2", "Landroid/view/TextureView$SurfaceTextureListener;", "onSurfaceTextureAvailable", "", "surface", "Landroid/graphics/SurfaceTexture;", "width", "", "height", "onSurfaceTextureSizeChanged", "onSurfaceTextureDestroyed", "", "onSurfaceTextureUpdated", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StreamingMirrorPresenterImpl$MirrorCameraController$attach$2 implements TextureView.SurfaceTextureListener {
    final /* synthetic */ StreamingMirrorPresenterImpl.MirrorCameraController this$0;

    StreamingMirrorPresenterImpl$MirrorCameraController$attach$2(StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController) {
        this.this$0 = mirrorCameraController;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.this$0.activeSurfaceTexture = surface;
        this.this$0.activeViewW = RangesKt.coerceAtLeast(width, 1);
        this.this$0.activeViewH = RangesKt.coerceAtLeast(height, 1);
        this.this$0.lastFrameAtMs = SystemClock.elapsedRealtime();
        if (this.this$0.closed || this.this$0.suspendedForHandoff) {
            return;
        }
        this.this$0.cameraSequence.incrementAndGet();
        this.this$0.scheduleReopenOnCamThread(0L);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.this$0.activeSurfaceTexture = surface;
        this.this$0.activeViewW = RangesKt.coerceAtLeast(width, 1);
        this.this$0.activeViewH = RangesKt.coerceAtLeast(height, 1);
        this.this$0.applyTransform(width, height);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (this.this$0.activeSurfaceTexture == surface) {
            this.this$0.activeSurfaceTexture = null;
        }
        this.this$0.cameraSequence.incrementAndGet();
        this.this$0.getCamHandler().removeCallbacks(this.this$0.reopenRunnable);
        Handler camHandler = this.this$0.getCamHandler();
        final StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = this.this$0;
        camHandler.post(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$attach$2$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                StreamingMirrorPresenterImpl.MirrorCameraController.access$closeCameraLocked(mirrorCameraController);
            }
        });
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Integer num = this.this$0.streamingGeneration;
        if (num != null) {
            final int iIntValue = num.intValue();
            if (this.this$0.closed || this.this$0.suspendedForHandoff || iIntValue != this.this$0.getCameraGeneration() || surface != this.this$0.activeSurfaceTexture) {
                return;
            }
            this.this$0.lastFrameAtMs = SystemClock.elapsedRealtime();
            final Runnable runnable = this.this$0.pendingFirstFrameCallback;
            if (runnable == null) {
                return;
            }
            this.this$0.pendingFirstFrameCallback = null;
            Handler handler = this.this$0.uiHandler;
            final StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = this.this$0;
            handler.post(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$attach$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    StreamingMirrorPresenterImpl$MirrorCameraController$attach$2.onSurfaceTextureUpdated$lambda$1(mirrorCameraController, iIntValue, runnable);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSurfaceTextureUpdated$lambda$1(StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController, int i, Runnable runnable) {
        Integer num;
        if (mirrorCameraController.closed || mirrorCameraController.suspendedForHandoff || (num = mirrorCameraController.streamingGeneration) == null || num.intValue() != i || mirrorCameraController.getCameraGeneration() != i) {
            return;
        }
        runnable.run();
    }
}
