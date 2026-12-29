package com.zcplay.ext.megaphone;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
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

/* JADX INFO: compiled from: MegaphoneFloatingOverlayView.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 52\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0014J\u0010\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u0007H\u0016J\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'0&J\u0010\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u0007H\u0014J0\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u00020'H\u0014J\u0010\u00100\u001a\u00020\u001f2\u0006\u00101\u001a\u000202H\u0014J\u0010\u00103\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0002J\u0010\u00104\u001a\u00020'2\u0006\u0010\u0015\u001a\u00020\tH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001a¨\u00066"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneFloatingButtonView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "isZh", "", "density", "", "fillPaint", "Landroid/graphics/Paint;", "borderPaint", "iconFillPaint", "iconStrokePaint", "labelPaint", "hornPath", "Landroid/graphics/Path;", "handleRect", "Landroid/graphics/RectF;", "waveRect", "value", "active", "getActive", "()Z", "setActive", "(Z)V", "dragging", "getDragging", "setDragging", "refreshDescription", "", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onWindowFocusChanged", "hasWindowFocus", "preferredSizePx", "Lkotlin/Pair;", "", "dispatchSetPressed", "pressed", "onLayout", "changed", "left", "top", "right", "bottom", "onDraw", "canvas", "Landroid/graphics/Canvas;", "dp", "dpInt", "Companion", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphoneFloatingButtonView extends View {

    @Deprecated
    public static final int BORDER_COLOR_DRAGGING = -22746;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final float HIT_SIZE_DP = 74.0f;

    @Deprecated
    public static final int OFF_BORDER_NORMAL = 1224736767;

    @Deprecated
    public static final int OFF_BORDER_PRESSED = 2013265919;

    @Deprecated
    public static final int OFF_FILL_DRAGGING = -1291845632;

    @Deprecated
    public static final int OFF_FILL_NORMAL = 1493172224;

    @Deprecated
    public static final int OFF_FILL_PRESSED = -1979711488;

    @Deprecated
    public static final int OFF_TEXT_NORMAL = -587202561;

    @Deprecated
    public static final int OFF_TEXT_PRESSED = -1;

    @Deprecated
    public static final int ON_BORDER_NORMAL = -7489;

    @Deprecated
    public static final int ON_BORDER_PRESSED = -1;

    @Deprecated
    public static final int ON_FILL_NORMAL = -638531169;

    @Deprecated
    public static final int ON_FILL_PRESSED = -219762560;

    @Deprecated
    public static final int ON_TEXT_NORMAL = -12899037;

    @Deprecated
    public static final int ON_TEXT_PRESSED = -14739952;
    private boolean active;
    private final Paint borderPaint;
    private final float density;
    private boolean dragging;
    private final Paint fillPaint;
    private final RectF handleRect;
    private final Path hornPath;
    private final Paint iconFillPaint;
    private final Paint iconStrokePaint;
    private boolean isZh;
    private final Paint labelPaint;
    private final RectF waveRect;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MegaphoneFloatingButtonView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isZh = MegaphonePrefsKt.fpHornChinese(context);
        this.density = RangesKt.coerceAtLeast(context.getResources().getDisplayMetrics().density, 0.75f);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        this.borderPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        this.iconFillPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeCap(Paint.Cap.ROUND);
        paint4.setStrokeJoin(Paint.Join.ROUND);
        this.iconStrokePaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setTextAlign(Paint.Align.CENTER);
        paint5.setTypeface(Typeface.create("sans-serif-medium", 1));
        this.labelPaint = paint5;
        this.hornPath = new Path();
        this.handleRect = new RectF();
        this.waveRect = new RectF();
        setVisibility(8);
        setClickable(true);
        setFocusable(true);
        fpSyncDescription();
    }

    public final boolean getActive() {
        return this.active;
    }

    public final void setActive(boolean z) {
        if (this.active == z) {
            return;
        }
        this.active = z;
        fpSyncDescription();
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

    private final void fpSyncDescription() {
        String str;
        if (this.isZh) {
            str = this.active ? "车外喊话中，点击打开控制弹层" : "打开车外喊话弹层";
        } else {
            str = this.active ? "Exterior megaphone active, tap to open controls" : "Open exterior megaphone";
        }
        setContentDescription(str);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        this.isZh = MegaphonePrefsKt.fpHornChinese(getContext());
        fpSyncDescription();
        invalidate();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        super.onWindowFocusChanged(hasWindowFocus);
        if (hasWindowFocus) {
            this.isZh = MegaphonePrefsKt.fpHornChinese(getContext());
            fpSyncDescription();
            invalidate();
        }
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
        Canvas canvas2;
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
        boolean z = this.active;
        int i3 = -1;
        int i4 = BORDER_COLOR_DRAGGING;
        if (z) {
            this.fillPaint.setColor((isPressed() || this.dragging) ? ON_FILL_PRESSED : ON_FILL_NORMAL);
            Paint paint = this.borderPaint;
            if (this.dragging) {
                i3 = -22746;
            } else if (!isPressed()) {
                i3 = ON_BORDER_NORMAL;
            }
            paint.setColor(i3);
            i2 = (isPressed() || this.dragging) ? ON_TEXT_PRESSED : -12899037;
        } else {
            Paint paint2 = this.fillPaint;
            if (this.dragging) {
                i = OFF_FILL_DRAGGING;
            } else {
                i = isPressed() ? OFF_FILL_PRESSED : OFF_FILL_NORMAL;
            }
            paint2.setColor(i);
            Paint paint3 = this.borderPaint;
            if (!this.dragging) {
                i4 = isPressed() ? OFF_BORDER_PRESSED : OFF_BORDER_NORMAL;
            }
            paint3.setColor(i4);
            if (!isPressed() && !this.dragging) {
                i3 = OFF_TEXT_NORMAL;
            }
            i2 = i3;
        }
        Paint paint4 = this.borderPaint;
        if (this.dragging) {
            fCoerceIn = RangesKt.coerceIn(0.044f * fMin, dp(2.6f), dp(4.5f));
        } else {
            fCoerceIn = RangesKt.coerceIn(0.023f * fMin, dp(1.5f), dp(2.4f));
        }
        paint4.setStrokeWidth(fCoerceIn);
        canvas.drawCircle(f2, f3, f, this.fillPaint);
        canvas.drawCircle(f2, f3, RangesKt.coerceAtLeast(f - (this.borderPaint.getStrokeWidth() / 2.0f), 0.0f), this.borderPaint);
        float f4 = f3 - (0.24f * f);
        float f5 = f2 - (0.2f * fMin);
        float f6 = f2 - (0.07f * fMin);
        float f7 = (0.11f * fMin) + f2;
        float f8 = 0.068f * fMin;
        float f9 = 0.145f * fMin;
        this.iconFillPaint.setColor(i2);
        this.iconStrokePaint.setColor(i2);
        this.iconStrokePaint.setStrokeWidth(RangesKt.coerceIn(fMin * 0.036f, dp(1.5f), dp(2.6f)));
        this.hornPath.reset();
        float f10 = f4 - f8;
        this.hornPath.moveTo(f5, f10);
        this.hornPath.lineTo(f6, f10);
        this.hornPath.lineTo(f7, f4 - f9);
        this.hornPath.lineTo(f7, f4 + f9);
        float f11 = f4 + f8;
        this.hornPath.lineTo(f6, f11);
        this.hornPath.lineTo(f5, f11);
        this.hornPath.close();
        canvas.drawPath(this.hornPath, this.iconFillPaint);
        float f12 = 0.095f * fMin;
        this.handleRect.set((0.03f * fMin) + f5, (0.85f * f8) + f4, f5 + f12, (f8 * 2.15f) + f4);
        float f13 = 0.025f * fMin;
        canvas.drawRoundRect(this.handleRect, f13, f13, this.iconFillPaint);
        float f14 = f7 + (0.015f * fMin);
        this.waveRect.set(f14 - f12, f4 - f12, f14 + f12, f12 + f4);
        canvas.drawArc(this.waveRect, -42.0f, 84.0f, false, this.iconStrokePaint);
        if (this.active) {
            float f15 = 0.165f * fMin;
            this.waveRect.set(f14 - f15, f4 - f15, f14 + f15, f4 + f15);
            canvas2 = canvas;
            canvas2.drawArc(this.waveRect, -46.0f, 92.0f, false, this.iconStrokePaint);
        } else {
            canvas2 = canvas;
        }
        this.labelPaint.setColor(i2);
        String str = this.isZh ? "喊话" : "PA";
        this.labelPaint.setTextSize(RangesKt.coerceIn(0.185f * fMin, dp(9.5f), dp(17.0f)));
        float fMeasureText = this.labelPaint.measureText(str);
        float f16 = fMin * 0.68f;
        if (fMeasureText > f16 && fMeasureText > 0.0f) {
            Paint paint5 = this.labelPaint;
            paint5.setTextSize(paint5.getTextSize() * (f16 / fMeasureText));
        }
        Paint.FontMetrics fontMetrics = this.labelPaint.getFontMetrics();
        canvas2.drawText(str, f2, (f3 + (f * 0.48f)) - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), this.labelPaint);
    }

    private final float dp(float value) {
        return value * this.density;
    }

    private final int dpInt(float value) {
        return MathKt.roundToInt(value * this.density);
    }

    /* JADX INFO: compiled from: MegaphoneFloatingOverlayView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneFloatingButtonView$Companion;", "", "<init>", "()V", "HIT_SIZE_DP", "", "OFF_FILL_NORMAL", "", "OFF_FILL_PRESSED", "OFF_FILL_DRAGGING", "OFF_BORDER_NORMAL", "OFF_BORDER_PRESSED", "BORDER_COLOR_DRAGGING", "OFF_TEXT_NORMAL", "OFF_TEXT_PRESSED", "ON_FILL_NORMAL", "ON_FILL_PRESSED", "ON_BORDER_NORMAL", "ON_BORDER_PRESSED", "ON_TEXT_NORMAL", "ON_TEXT_PRESSED", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
