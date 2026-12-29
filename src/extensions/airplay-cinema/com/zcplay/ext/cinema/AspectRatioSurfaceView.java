package com.zcplay.ext.cinema;

import android.content.Context;
import android.view.SurfaceView;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaUiViews.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007J\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/zcplay/ext/cinema/AspectRatioSurfaceView;", "Landroid/view/SurfaceView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "videoW", "", "videoH", "setVideoAspect", "", "width", "height", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AspectRatioSurfaceView extends SurfaceView {
    private int videoH;
    private int videoW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AspectRatioSurfaceView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.videoW = 16;
        this.videoH = 9;
    }

    public final void fpAssignVisualAspect(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        if (this.videoW == i && this.videoH == i2) {
            return;
        }
        this.videoW = i;
        this.videoH = i2;
        requestLayout();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(View.MeasureSpec.getSize(widthMeasureSpec), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(View.MeasureSpec.getSize(heightMeasureSpec), 1);
        float f = this.videoW / this.videoH;
        float f2 = iCoerceAtLeast;
        float f3 = iCoerceAtLeast2;
        if (f > f2 / f3) {
            iCoerceAtLeast2 = RangesKt.coerceAtLeast(MathKt.roundToInt(f2 / f), 1);
        } else {
            iCoerceAtLeast = RangesKt.coerceAtLeast(MathKt.roundToInt(f3 * f), 1);
        }
        setMeasuredDimension(iCoerceAtLeast, iCoerceAtLeast2);
    }
}
