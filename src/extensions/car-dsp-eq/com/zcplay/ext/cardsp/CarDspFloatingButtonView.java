package com.zcplay.ext.cardsp;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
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

/* JADX INFO: compiled from: CarDspFloatingView.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 42\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0014J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016J\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0%J\u0010\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u0007H\u0014J0\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020&H\u0014J\u0010\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u000201H\u0014J\u0010\u00102\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0010H\u0002J\u0010\u00103\u001a\u00020&2\u0006\u0010\u0018\u001a\u00020\u0010H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00065"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspFloatingButtonView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "isZh", "", "refreshLanguage", "", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onWindowFocusChanged", "hasWindowFocus", "density", "", "fillPaint", "Landroid/graphics/Paint;", "borderPaint", "barPaint", "labelPaint", "barRect", "Landroid/graphics/RectF;", "value", "Lcom/zcplay/ext/cardsp/CarDspPreset;", "preset", "getPreset", "()Lcom/zcplay/ext/cardsp/CarDspPreset;", "setPreset", "(Lcom/zcplay/ext/cardsp/CarDspPreset;)V", "dragging", "getDragging", "()Z", "setDragging", "(Z)V", "preferredSizePx", "Lkotlin/Pair;", "", "dispatchSetPressed", "pressed", "onLayout", "changed", "left", "top", "right", "bottom", "onDraw", "canvas", "Landroid/graphics/Canvas;", "dp", "dpInt", "Companion", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarDspFloatingButtonView extends View {

    @Deprecated
    public static final int BORDER_COLOR_DRAGGING = -22746;

    @Deprecated
    public static final int BORDER_COLOR_NEUTRAL = 872415231;

    @Deprecated
    public static final int BORDER_COLOR_NORMAL = 1224736767;

    @Deprecated
    public static final int BORDER_COLOR_PRESSED = 2013265919;

    @Deprecated
    public static final int CONTENT_COLOR_ACTIVE = -587202561;

    @Deprecated
    public static final int CONTENT_COLOR_NEUTRAL = -1711276033;

    @Deprecated
    public static final int CONTENT_COLOR_PRESSED = -1;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int FILL_COLOR_DRAGGING = -1291845632;

    @Deprecated
    public static final int FILL_COLOR_NORMAL = 1493172224;

    @Deprecated
    public static final int FILL_COLOR_PRESSED = -1979711488;

    @Deprecated
    public static final float HIT_SIZE_DP = 74.0f;
    private final Paint barPaint;
    private final RectF barRect;
    private final Paint borderPaint;
    private final float density;
    private boolean dragging;
    private final Paint fillPaint;
    private boolean isZh;
    private final Paint labelPaint;
    private CarDspPreset preset;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarDspFloatingButtonView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isZh = CarDspFloatingViewKt.fpFloatCtrlChinese(context);
        this.density = RangesKt.coerceAtLeast(context.getResources().getDisplayMetrics().density, 0.75f);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(dp(2.0f));
        this.borderPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        this.barPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setTextAlign(Paint.Align.CENTER);
        paint4.setTypeface(Typeface.create("sans-serif-medium", 1));
        this.labelPaint = paint4;
        this.barRect = new RectF();
        this.preset = CarDspPreset.ZEEKR_HARMAN;
        setVisibility(8);
        setClickable(true);
        setFocusable(true);
        setContentDescription(this.isZh ? "声学调音浮标" : "Acoustic EQ button");
    }

    private final void refreshLanguage() {
        String titleEn;
        StringBuilder sb;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zFpFloatCtrlChinese = CarDspFloatingViewKt.fpFloatCtrlChinese(context);
        this.isZh = zFpFloatCtrlChinese;
        if (zFpFloatCtrlChinese) {
            titleEn = this.preset.getTitleZh();
            sb = new StringBuilder("声学调音：");
        } else {
            titleEn = this.preset.getTitleEn();
            sb = new StringBuilder("Acoustic EQ: ");
        }
        sb.append(titleEn);
        setContentDescription(sb.toString());
        invalidate();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        refreshLanguage();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        super.onWindowFocusChanged(hasWindowFocus);
        if (hasWindowFocus) {
            refreshLanguage();
        }
    }

    public final CarDspPreset getPreset() {
        return this.preset;
    }

    public final void setPreset(CarDspPreset carDspPreset) {
        String titleEn;
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(carDspPreset, "value");
        if (this.preset == carDspPreset) {
            return;
        }
        this.preset = carDspPreset;
        if (this.isZh) {
            titleEn = carDspPreset.getTitleZh();
            sb = new StringBuilder("声学调音：");
        } else {
            titleEn = carDspPreset.getTitleEn();
            sb = new StringBuilder("Acoustic EQ: ");
        }
        sb.append(titleEn);
        setContentDescription(sb.toString());
        invalidate();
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
        int i3;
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
        boolean z = this.preset == CarDspPreset.FLAT;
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
        } else if (isPressed()) {
            i2 = BORDER_COLOR_PRESSED;
        } else {
            i2 = z ? BORDER_COLOR_NEUTRAL : BORDER_COLOR_NORMAL;
        }
        paint2.setColor(i2);
        Paint paint3 = this.borderPaint;
        if (this.dragging) {
            fCoerceIn = RangesKt.coerceIn(0.044f * fMin, dp(2.6f), dp(4.5f));
        } else {
            fCoerceIn = RangesKt.coerceIn(0.023f * fMin, dp(1.5f), dp(2.4f));
        }
        paint3.setStrokeWidth(fCoerceIn);
        canvas.drawCircle(f2, f3, f, this.fillPaint);
        canvas.drawCircle(f2, f3, RangesKt.coerceAtLeast(f - (this.borderPaint.getStrokeWidth() / 2.0f), 0.0f), this.borderPaint);
        if (isPressed() || this.dragging) {
            i3 = -1;
        } else {
            i3 = z ? CONTENT_COLOR_NEUTRAL : CONTENT_COLOR_ACTIVE;
        }
        this.barPaint.setColor(i3);
        float[] waveBars = this.preset.getWaveBars();
        int length = waveBars.length;
        float f4 = length;
        float f5 = 1.0f;
        float fCoerceAtLeast = RangesKt.coerceAtLeast((0.44f * fMin) / ((f4 * 2.0f) - 1.0f), dp(2.0f));
        float f6 = f2 - (((f4 * fCoerceAtLeast) + ((length - 1) * fCoerceAtLeast)) / 2.0f);
        float f7 = 0.25f;
        float f8 = f3 - (f * 0.25f);
        float f9 = 0.28f * fMin;
        float f10 = 0.26f * f9;
        float f11 = fCoerceAtLeast * 0.5f;
        int i4 = 0;
        while (i4 < length) {
            float fCoerceAtLeast2 = RangesKt.coerceAtLeast(f10 + ((f9 - f10) * RangesKt.coerceIn(waveBars[i4], f7, f5)), fCoerceAtLeast);
            float f12 = (i4 * (fCoerceAtLeast + fCoerceAtLeast)) + f6;
            float f13 = f8 - (fCoerceAtLeast2 / 2.0f);
            this.barRect.set(f12, f13, f12 + fCoerceAtLeast, fCoerceAtLeast2 + f13);
            canvas.drawRoundRect(this.barRect, f11, f11, this.barPaint);
            i4++;
            f3 = f3;
            fMin = fMin;
            f5 = 1.0f;
            f7 = 0.25f;
        }
        float f14 = f3;
        float f15 = fMin;
        String strCircleLabel = this.preset.circleLabel(this.isZh, f15 < dp(62.0f));
        float f16 = f15 * 0.68f;
        float f17 = 0.168f * f15;
        this.labelPaint.setColor(i3);
        this.labelPaint.setTextSize(f17);
        float fMeasureText = this.labelPaint.measureText(strCircleLabel);
        if (fMeasureText > f16 && fMeasureText > 0.0f) {
            this.labelPaint.setTextSize(f17 * (f16 / fMeasureText));
        }
        Paint.FontMetrics fontMetrics = this.labelPaint.getFontMetrics();
        canvas.drawText(strCircleLabel, f2, (f14 + (f * 0.47f)) - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), this.labelPaint);
    }

    private final float dp(float value) {
        return value * this.density;
    }

    private final int dpInt(float value) {
        return MathKt.roundToInt(value * this.density);
    }

    /* JADX INFO: compiled from: CarDspFloatingView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspFloatingButtonView$Companion;", "", "<init>", "()V", "HIT_SIZE_DP", "", "FILL_COLOR_NORMAL", "", "FILL_COLOR_PRESSED", "FILL_COLOR_DRAGGING", "BORDER_COLOR_NORMAL", "BORDER_COLOR_NEUTRAL", "BORDER_COLOR_PRESSED", "BORDER_COLOR_DRAGGING", "CONTENT_COLOR_ACTIVE", "CONTENT_COLOR_NEUTRAL", "CONTENT_COLOR_PRESSED", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
