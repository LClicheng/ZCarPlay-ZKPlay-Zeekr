package com.zcplay.ext.megaphone;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MegaphoneFloatingOverlayView.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneMiniSpeakerIconView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "ui", "Lcom/zcplay/ext/megaphone/MegaphoneUiScaler;", "initialNight", "", "<init>", "(Landroid/content/Context;Lcom/zcplay/ext/megaphone/MegaphoneUiScaler;Z)V", "night", "fillPaint", "Landroid/graphics/Paint;", "strokePaint", "bodyPath", "Landroid/graphics/Path;", "arcRect", "Landroid/graphics/RectF;", "updateAppearance", "", "isNight", "onDraw", "canvas", "Landroid/graphics/Canvas;", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphoneMiniSpeakerIconView extends View {
    private final RectF arcRect;
    private final Path bodyPath;
    private final Paint fillPaint;
    private boolean night;
    private final Paint strokePaint;
    private final MegaphoneUiScaler ui;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MegaphoneMiniSpeakerIconView(Context context, MegaphoneUiScaler megaphoneUiScaler, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(megaphoneUiScaler, "ui");
        this.ui = megaphoneUiScaler;
        this.night = z;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.strokePaint = paint2;
        this.bodyPath = new Path();
        this.arcRect = new RectF();
    }

    public final void updateAppearance(boolean isNight) {
        if (this.night == isNight) {
            return;
        }
        this.night = isNight;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        int iFpOpCopperAccent = MegaphoneTheme.INSTANCE.fpOpCopperAccent(this.night);
        this.fillPaint.setColor(iFpOpCopperAccent);
        this.strokePaint.setColor(iFpOpCopperAccent);
        this.strokePaint.setStrokeWidth(RangesKt.coerceAtLeast(this.ui.dpF(1.5f), 1.3f));
        float f = height / 2.0f;
        this.bodyPath.reset();
        float f2 = 0.1f * width;
        float f3 = 0.16f * height;
        float f4 = f - f3;
        this.bodyPath.moveTo(f2, f4);
        float f5 = 0.3f * width;
        this.bodyPath.lineTo(f5, f4);
        float f6 = 0.54f * width;
        float f7 = 0.36f * height;
        this.bodyPath.lineTo(f6, f - f7);
        this.bodyPath.lineTo(f6, f7 + f);
        float f8 = f3 + f;
        this.bodyPath.lineTo(f5, f8);
        this.bodyPath.lineTo(f2, f8);
        this.bodyPath.close();
        canvas.drawPath(this.bodyPath, this.fillPaint);
        float f9 = 0.22f * height;
        float f10 = width * 0.58f;
        this.arcRect.set(f10 - f9, f - f9, f10 + f9, f9 + f);
        canvas.drawArc(this.arcRect, -45.0f, 90.0f, false, this.strokePaint);
        float f11 = height * 0.38f;
        this.arcRect.set(f10 - f11, f - f11, f10 + f11, f + f11);
        canvas.drawArc(this.arcRect, -48.0f, 96.0f, false, this.strokePaint);
    }
}
