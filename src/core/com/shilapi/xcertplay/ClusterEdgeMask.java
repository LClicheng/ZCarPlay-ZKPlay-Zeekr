package com.shilapi.xcertplay;

/* JADX INFO: compiled from: MapTuning.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0014J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tH\u0002J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/ClusterEdgeMask;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "paint", "Landroid/graphics/Paint;", "band", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "Lcom/shilapi/xcertplay/MapTuning;", "tuning", "getTuning", "()Lcom/shilapi/xcertplay/MapTuning;", "setTuning", "(Lcom/shilapi/xcertplay/MapTuning;)V", "onSizeChanged", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "w", "h", "oldw", "oldh", "rebuild", "onDraw", "canvas", "Landroid/graphics/Canvas;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterEdgeMask extends android.view.View {
    private int band;
    private final android.graphics.Paint paint;
    private com.shilapi.xcertplay.MapTuning tuning;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClusterEdgeMask(android.content.Context context) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.graphics.Paint paint = new android.graphics.Paint();
        paint.setColor(com.shilapi.xcertplay.MapTuning.NIGHT_MASK);
        this.paint = paint;
        this.tuning = new com.shilapi.xcertplay.MapTuning(0, 0, 0, 0, 0, 31, null);
    }

    /* JADX INFO: renamed from: fpFetchTuning, reason: from getter */
    public final com.shilapi.xcertplay.MapTuning getTuning() {
        return this.tuning;
    }

    public final void fpAssignTuning(com.shilapi.xcertplay.MapTuning mapTuning) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mapTuning, "value");
        this.tuning = mapTuning.fpOpBounded();
        fpOpRebuild(getWidth());
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        fpOpRebuild(w);
    }

    private final void fpOpRebuild(int i) {
        android.graphics.LinearGradient linearGradient;
        int iMin = java.lang.Math.min(this.tuning.fpFetchFade(), i / 2);
        if (this.band == iMin) {
            return;
        }
        this.band = iMin;
        android.graphics.Paint paint = this.paint;
        if (iMin < 2) {
            linearGradient = null;
        } else {
            float f = iMin - 0.5f;
            int[] iArr = {255, 196, 139, 87, 43, 12, 0};
            java.util.ArrayList arrayList = new java.util.ArrayList(7);
            for (int i2 = 0; i2 < 7; i2++) {
                arrayList.add(java.lang.Integer.valueOf(iArr[i2] << 24));
            }
            linearGradient = new android.graphics.LinearGradient(0.5f, 0.0f, f, 0.0f, kotlin.collections.CollectionsKt.toIntArray(arrayList), (float[]) null, android.graphics.Shader.TileMode.CLAMP);
        }
        paint.setShader(linearGradient);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = this.band;
        if (i == 0) {
            return;
        }
        canvas.drawRect(0.0f, 0.0f, i, getHeight(), this.paint);
        int iSave = canvas.save();
        canvas.translate(getWidth(), 0.0f);
        canvas.scale(-1.0f, 1.0f);
        canvas.drawRect(0.0f, 0.0f, this.band, getHeight(), this.paint);
        canvas.restoreToCount(iSave);
    }
}
