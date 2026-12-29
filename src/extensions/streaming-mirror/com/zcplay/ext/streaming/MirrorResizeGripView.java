package com.zcplay.ext.streaming;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: StreamingMirrorFloatingWindowView.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/zcplay/ext/streaming/MirrorResizeGripView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "ui", "Lcom/zcplay/ext/streaming/MirrorUiScaler;", "corner", "Lcom/zcplay/ext/streaming/MirrorResizeCorner;", "<init>", "(Landroid/content/Context;Lcom/zcplay/ext/streaming/MirrorUiScaler;Lcom/zcplay/ext/streaming/MirrorResizeCorner;)V", "getCorner", "()Lcom/zcplay/ext/streaming/MirrorResizeCorner;", "bgPaint", "Landroid/graphics/Paint;", "linePaint", "cornerRect", "Landroid/graphics/RectF;", "value", "", "resizing", "getResizing", "()Z", "setResizing", "(Z)V", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "Companion", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MirrorResizeGripView extends View {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final float IDLE_ALPHA = 0.78f;
    private final Paint bgPaint;
    private final MirrorResizeCorner corner;
    private final RectF cornerRect;
    private final Paint linePaint;
    private boolean resizing;
    private final MirrorUiScaler ui;

    public final MirrorResizeCorner getCorner() {
        return this.corner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MirrorResizeGripView(Context context, MirrorUiScaler mirrorUiScaler, MirrorResizeCorner mirrorResizeCorner) {
        String str;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mirrorUiScaler, "ui");
        Intrinsics.checkNotNullParameter(mirrorResizeCorner, "corner");
        this.ui = mirrorUiScaler;
        this.corner = mirrorResizeCorner;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.bgPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.linePaint = paint2;
        this.cornerRect = new RectF();
        setAlpha(0.78f);
        if (mirrorResizeCorner == MirrorResizeCorner.BOTTOM_LEFT) {
            str = MirrorLanguageKt.fpFlipChinese(context) ? "左下角拖动调整流媒体窗口大小" : "Drag the bottom left corner to resize the mirror";
        } else {
            str = MirrorLanguageKt.fpFlipChinese(context) ? "右下角拖动调整流媒体窗口大小" : "Drag the bottom right corner to resize the mirror";
        }
        setContentDescription(str);
    }

    /* JADX INFO: renamed from: fpFetchResizing, reason: from getter */
    public final boolean getResizing() {
        return this.resizing;
    }

    public final void setResizing(boolean z) {
        if (this.resizing == z) {
            return;
        }
        this.resizing = z;
        setAlpha(z ? 1.0f : 0.78f);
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
        float fDpF = this.ui.dpF(4.0f);
        float fDpF2 = this.ui.dpF(2.5f);
        if (this.corner == MirrorResizeCorner.BOTTOM_RIGHT) {
            this.cornerRect.set(fDpF, fDpF, width - fDpF2, height - fDpF2);
        } else {
            this.cornerRect.set(fDpF2, fDpF, width - fDpF, height - fDpF2);
        }
        this.bgPaint.setColor(this.resizing ? 1726394496 : 940841506);
        canvas.drawRoundRect(this.cornerRect, this.ui.dpF(8.0f), this.ui.dpF(8.0f), this.bgPaint);
        this.linePaint.setStrokeWidth(RangesKt.coerceAtLeast(this.ui.dpF(1.9f), 1.8f));
        this.linePaint.setColor(this.resizing ? -996961 : -858069260);
        float fDpF3 = this.ui.dpF(7.5f);
        float fDpF4 = this.ui.dpF(4.8f);
        float f = height - fDpF3;
        if (this.corner == MirrorResizeCorner.BOTTOM_RIGHT) {
            float f2 = width - fDpF3;
            float f3 = 2.0f * fDpF4;
            canvas.drawLine(f2 - f3, f, f2, f - f3, this.linePaint);
            float f4 = fDpF4 * 0.95f;
            canvas.drawLine(f2 - f4, f, f2, f - f4, this.linePaint);
            return;
        }
        float f5 = 2.0f * fDpF4;
        canvas.drawLine(fDpF3, f - f5, fDpF3 + f5, f, this.linePaint);
        float f6 = fDpF4 * 0.95f;
        canvas.drawLine(fDpF3, f - f6, fDpF3 + f6, f, this.linePaint);
    }

    /* JADX INFO: compiled from: StreamingMirrorFloatingWindowView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/zcplay/ext/streaming/MirrorResizeGripView$Companion;", "", "<init>", "()V", "IDLE_ALPHA", "", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
