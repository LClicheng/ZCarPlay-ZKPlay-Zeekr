package com.zcplay.ext.cast;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CastFloatingButtonView.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0014J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rH\u0014J0\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0015H\u0014J\u0010\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020!H\u0014J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0002J\u0010\u0010#\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lcom/zcplay/ext/cast/CastFloatingButtonView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "density", "", "fillPaint", "Landroid/graphics/Paint;", "borderPaint", "textPaint", "value", "", "dragging", "getDragging", "()Z", "setDragging", "(Z)V", "preferredSizePx", "Lkotlin/Pair;", "", "dispatchSetPressed", "", "pressed", "onLayout", "changed", "left", "top", "right", "bottom", "onDraw", "canvas", "Landroid/graphics/Canvas;", "dp", "dpInt", "Companion", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CastFloatingButtonView extends View {

    @Deprecated
    public static final int BORDER_COLOR_DRAGGING = -22746;

    @Deprecated
    public static final int BORDER_COLOR_NORMAL = 1157627903;

    @Deprecated
    public static final int BORDER_COLOR_PRESSED = 2013265919;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int FILL_COLOR_DRAGGING = -1291845632;

    @Deprecated
    public static final int FILL_COLOR_NORMAL = 1493172224;

    @Deprecated
    public static final int FILL_COLOR_PRESSED = -1979711488;

    @Deprecated
    public static final float HIT_SIZE_DP = 74.0f;

    @Deprecated
    public static final int TEXT_COLOR_NORMAL = -855638017;

    @Deprecated
    public static final int TEXT_COLOR_PRESSED = -1;
    private final Paint borderPaint;
    private final float density;
    private boolean dragging;
    private final Paint fillPaint;
    private final Paint textPaint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastFloatingButtonView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.density = context.getResources().getDisplayMetrics().density;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(dp(2.0f));
        this.borderPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTypeface(Typeface.create("sans-serif-medium", 1));
        paint3.setTextSize(dp(44.0f));
        this.textPaint = paint3;
        setVisibility(8);
        setClickable(true);
        setFocusable(true);
        setContentDescription("副屏投屏");
    }

    public final boolean getDragging() {
        return this.dragging;
    }

    public final void setDragging(boolean z) {
        if (this.dragging == z) {
            return;
        }
        this.dragging = z;
        invalidate();
    }

    public final Pair<Integer, Integer> preferredSizePx() {
        int iDpInt = dpInt(74.0f);
        return TuplesKt.to(Integer.valueOf(iDpInt), Integer.valueOf(iDpInt));
    }

    @Override // android.view.View
    protected void dispatchSetPressed(boolean pressed) {
        super.dispatchSetPressed(pressed);
        invalidate();
    }

    @Override // android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (Build.VERSION.SDK_INT >= 29) {
            int iCoerceAtLeast = RangesKt.coerceAtLeast(right - left, 0);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(bottom - top, 0);
            setSystemGestureExclusionRects((iCoerceAtLeast <= 0 || iCoerceAtLeast2 <= 0) ? CollectionsKt.emptyList() : CollectionsKt.listOf(new Rect(0, 0, iCoerceAtLeast, iCoerceAtLeast2)));
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        int i2;
        float fCoerceIn;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fMin = Math.min(width, height) * 0.84f;
        float f = fMin / 2.0f;
        float f2 = width / 2.0f;
        float f3 = height / 2.0f;
        Paint paint = this.fillPaint;
        if (this.dragging) {
            i = FILL_COLOR_DRAGGING;
        } else {
            i = isPressed() ? FILL_COLOR_PRESSED : FILL_COLOR_NORMAL;
        }
        paint.setColor(i);
        Paint paint2 = this.borderPaint;
        if (this.dragging) {
            i2 = BORDER_COLOR_DRAGGING;
        } else {
            i2 = isPressed() ? BORDER_COLOR_PRESSED : BORDER_COLOR_NORMAL;
        }
        paint2.setColor(i2);
        Paint paint3 = this.borderPaint;
        if (this.dragging) {
            fCoerceIn = RangesKt.coerceIn(0.044f * fMin, dp(2.6f), dp(4.5f));
        } else {
            fCoerceIn = RangesKt.coerceIn(0.023f * fMin, dp(1.5f), dp(2.4f));
        }
        paint3.setStrokeWidth(fCoerceIn);
        this.textPaint.setColor((isPressed() || this.dragging) ? -1 : TEXT_COLOR_NORMAL);
        this.textPaint.setTextSize(fMin * 0.5f);
        canvas.drawCircle(f2, f3, f, this.fillPaint);
        canvas.drawCircle(f2, f3, RangesKt.coerceAtLeast(f - (this.borderPaint.getStrokeWidth() / 2.0f), 0.0f), this.borderPaint);
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        canvas.drawText("A", f2, f3 - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), this.textPaint);
    }

    private final float dp(float value) {
        return value * this.density;
    }

    private final int dpInt(float value) {
        return MathKt.roundToInt(value * this.density);
    }

    /* JADX INFO: compiled from: CastFloatingButtonView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zcplay/ext/cast/CastFloatingButtonView$Companion;", "", "<init>", "()V", "HIT_SIZE_DP", "", "FILL_COLOR_NORMAL", "", "FILL_COLOR_PRESSED", "FILL_COLOR_DRAGGING", "BORDER_COLOR_NORMAL", "BORDER_COLOR_PRESSED", "BORDER_COLOR_DRAGGING", "TEXT_COLOR_NORMAL", "TEXT_COLOR_PRESSED", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
