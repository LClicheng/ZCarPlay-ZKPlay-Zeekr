package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayFloatingFolderCoordinator.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002\u001a \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002¨\u0006\u0011"}, d2 = {"drawLiveSourceButton", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "canvas", "Landroid/graphics/Canvas;", "source", "Landroid/view/View;", "targetRect", "Landroid/graphics/RectF;", "fallbackSizePx", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "folderGlassCardDrawable", "Landroid/graphics/drawable/Drawable;", "radius", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "strokeWidth", "night", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CarPlayFloatingFolderCoordinatorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void fpSketchLiveOriginCtrl(android.graphics.Canvas canvas, android.view.View view, android.graphics.RectF rectF, int i) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(i, 48);
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                view.measure(android.view.View.MeasureSpec.makeMeasureSpec(iCoerceAtLeast, 1073741824), android.view.View.MeasureSpec.makeMeasureSpec(iCoerceAtLeast, 1073741824));
                view.layout(0, 0, iCoerceAtLeast, iCoerceAtLeast);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.lang.Integer numValueOf = java.lang.Integer.valueOf(view.getWidth());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            width = numValueOf != null ? numValueOf.intValue() : iCoerceAtLeast;
            java.lang.Integer numValueOf2 = java.lang.Integer.valueOf(view.getHeight());
            java.lang.Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
            if (num != null) {
                iCoerceAtLeast = num.intValue();
            }
            height = iCoerceAtLeast;
        }
        if (width <= 0 || height <= 0 || rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
            return;
        }
        float fWidth = rectF.width() / width;
        float fHeight = rectF.height() / height;
        int iSave = canvas.save();
        canvas.translate(rectF.left, rectF.top);
        canvas.scale(fWidth, fHeight);
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            view.draw(canvas);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.graphics.drawable.Drawable fpFolderGlassTileDrawable(final float f, final float f2, final boolean z) {
        return new android.graphics.drawable.Drawable() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinatorKt$folderGlassCardDrawable$1
            private android.graphics.Shader fill;
            private final android.graphics.Paint paint = new android.graphics.Paint(5);
            private final android.graphics.RectF area = new android.graphics.RectF();
            private final android.graphics.RectF inner = new android.graphics.RectF();
            private int drawAlpha = 255;

            @Override // android.graphics.drawable.Drawable
            @kotlin.Deprecated(message = "Deprecated in Android")
            public int getOpacity() {
                return -3;
            }

            @Override // android.graphics.drawable.Drawable
            protected void onBoundsChange(android.graphics.Rect bounds) {
                android.graphics.LinearGradient linearGradient;
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bounds, "bounds");
                this.area.set(bounds);
                this.inner.set(this.area);
                android.graphics.RectF rectF = this.inner;
                float f3 = f2;
                rectF.inset(f3 * 0.5f, f3 * 0.5f);
                if (bounds.isEmpty()) {
                    linearGradient = null;
                } else {
                    linearGradient = new android.graphics.LinearGradient(this.area.left, this.area.top, this.area.right, this.area.bottom, z ? new int[]{-299751119, -501801434} : new int[]{-587202561, -991104522}, (float[]) null, android.graphics.Shader.TileMode.CLAMP);
                }
                this.fill = linearGradient;
            }

            @Override // android.graphics.drawable.Drawable
            public void draw(android.graphics.Canvas canvas) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
                this.paint.setStyle(android.graphics.Paint.Style.FILL);
                this.paint.setShader(this.fill);
                this.paint.setAlpha(this.drawAlpha);
                android.graphics.RectF rectF = this.area;
                float f3 = f;
                canvas.drawRoundRect(rectF, f3, f3, this.paint);
                if (f > 0.0f) {
                    this.paint.setShader(null);
                    this.paint.setStyle(android.graphics.Paint.Style.STROKE);
                    this.paint.setStrokeWidth(f2);
                    this.paint.setColor(z ? 617799920 : -654311425);
                    android.graphics.RectF rectF2 = this.inner;
                    float f4 = f;
                    canvas.drawRoundRect(rectF2, f4, f4, this.paint);
                }
            }

            @Override // android.graphics.drawable.Drawable
            public void getOutline(android.graphics.Outline outline) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(getBounds(), f);
            }

            @Override // android.graphics.drawable.Drawable
            public void setAlpha(int alpha) {
                this.drawAlpha = alpha;
                invalidateSelf();
            }

            @Override // android.graphics.drawable.Drawable
            public void setColorFilter(android.graphics.ColorFilter filter) {
                this.paint.setColorFilter(filter);
                invalidateSelf();
            }
        };
    }
}
