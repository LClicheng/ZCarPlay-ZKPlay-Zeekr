package com.zcplay.ext.cinema;

import android.content.Context;
import android.graphics.Matrix;
import android.view.TextureView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaUiViews.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007J\u001e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007J&\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000bJ(\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0014J\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/zcplay/ext/cinema/AspectRatioTextureView;", "Landroid/view/TextureView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "videoW", "", "videoH", "rotationDegrees", "scaleMode", "Lcom/zcplay/ext/cinema/CinemaVideoScaleMode;", "transformMatrix", "Landroid/graphics/Matrix;", "setVideoAspect", "", "width", "height", "setVideoAspectAndRotation", "rotationDeg", "setVideoPresentation", "mode", "onSizeChanged", "w", "h", "oldw", "oldh", "applyTransform", "viewW", "viewH", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AspectRatioTextureView extends TextureView {
    private int rotationDegrees;
    private CinemaVideoScaleMode scaleMode;
    private final Matrix transformMatrix;
    private int videoH;
    private int videoW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AspectRatioTextureView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.videoW = 16;
        this.videoH = 9;
        this.scaleMode = CinemaVideoScaleMode.FIT;
        this.transformMatrix = new Matrix();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void fpAssignVisualAspect(int i, int i2) throws NoWhenBranchMatchedException {
        fpAssignVisualPresentation(i, i2, this.rotationDegrees, this.scaleMode);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void fpAssignVisualAspectAndRotation(int i, int i2, int i3) throws NoWhenBranchMatchedException {
        fpAssignVisualPresentation(i, i2, i3, this.scaleMode);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void fpAssignVisualPresentation(int i, int i2, int i3, CinemaVideoScaleMode cinemaVideoScaleMode) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cinemaVideoScaleMode, "mode");
        if (i <= 0) {
            i = this.videoW;
        }
        if (i2 <= 0) {
            i2 = this.videoH;
        }
        int iFpCanonTheaterRotationDegrees = CinemaUiViewsKt.fpCanonTheaterRotationDegrees(i3);
        if (this.videoW == i && this.videoH == i2 && this.rotationDegrees == iFpCanonTheaterRotationDegrees && this.scaleMode == cinemaVideoScaleMode) {
            return;
        }
        this.videoW = i;
        this.videoH = i2;
        this.rotationDegrees = iFpCanonTheaterRotationDegrees;
        this.scaleMode = cinemaVideoScaleMode;
        applyTransform(getWidth(), getHeight());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.view.TextureView, android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) throws NoWhenBranchMatchedException {
        super.onSizeChanged(w, h, oldw, oldh);
        applyTransform(w, h);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void applyTransform(int viewW, int viewH) throws NoWhenBranchMatchedException {
        if (viewW <= 0 || viewH <= 0) {
            return;
        }
        TextureTransformSpec textureTransformSpecFpDeriveTextureTransformSpec = CinemaUiViewsKt.fpDeriveTextureTransformSpec(viewW, viewH, this.videoW, this.videoH, this.rotationDegrees, this.scaleMode);
        float f = viewW / 2.0f;
        float f2 = viewH / 2.0f;
        this.transformMatrix.reset();
        if (textureTransformSpecFpDeriveTextureTransformSpec.getRotationDegrees() != 0) {
            this.transformMatrix.setRotate(textureTransformSpecFpDeriveTextureTransformSpec.getRotationDegrees(), f, f2);
        }
        if (Math.abs(textureTransformSpecFpDeriveTextureTransformSpec.getPostScaleX() - 1.0f) > 1.0E-4f || Math.abs(textureTransformSpecFpDeriveTextureTransformSpec.getPostScaleY() - 1.0f) > 1.0E-4f) {
            this.transformMatrix.postScale(textureTransformSpecFpDeriveTextureTransformSpec.getPostScaleX(), textureTransformSpecFpDeriveTextureTransformSpec.getPostScaleY(), f, f2);
        }
        setTransform(this.transformMatrix);
        invalidate();
    }
}
