package com.zcplay.ext.cardsp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CarDspCabinStageView.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u00126\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\n0\f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J\u000e\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u000209J\u0010\u0010@\u001a\u00020\n2\u0006\u0010A\u001a\u00020BH\u0014J\u0010\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020EH\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspCabinStageView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "night", "", "isZh", "onSeatSelected", "Lkotlin/Function1;", "Lcom/zcplay/ext/cardsp/ListeningSeatMode;", "", "onBalanceFaderChanged", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "balance", "fader", "onDragCommit", "Lkotlin/Function0;", "<init>", "(Landroid/content/Context;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "density", "", "dp", "v", "cardBg", "borderCol", "shellCol", "shellStroke", "seatFill", "accentGold", "accentCyan", "textMuted", "bgPaint", "Landroid/graphics/Paint;", "borderPaint", "shellFillPaint", "shellStrokePaint", "seatPaint", "wavePaint", "focusGlowPaint", "focusDotPaint", "focusRingPaint", "labelPaint", "cardRect", "Landroid/graphics/RectF;", "cabinRect", "seatRect", "arcRect", "spkCoords", "", "cachedGlowShader", "Landroid/graphics/RadialGradient;", "cachedGlowX", "cachedGlowY", "config", "Lcom/zcplay/ext/cardsp/CarDspConfig;", "dragging", "downX", "downY", "moved", "updateConfig", "next", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onTouchEvent", "event", "Landroid/view/MotionEvent;", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarDspCabinStageView extends View {
    private final int accentCyan;
    private final int accentGold;
    private final RectF arcRect;
    private final Paint bgPaint;
    private final int borderCol;
    private final Paint borderPaint;
    private final RectF cabinRect;
    private RadialGradient cachedGlowShader;
    private float cachedGlowX;
    private float cachedGlowY;
    private final int cardBg;
    private final RectF cardRect;
    private CarDspConfig config;
    private final float density;
    private float downX;
    private float downY;
    private boolean dragging;
    private final Paint focusDotPaint;
    private final Paint focusGlowPaint;
    private final Paint focusRingPaint;
    private final boolean isZh;
    private final Paint labelPaint;
    private boolean moved;
    private final boolean night;
    private final Function2<Integer, Integer, Unit> onBalanceFaderChanged;
    private final Function0<Unit> onDragCommit;
    private final Function1<ListeningSeatMode, Unit> onSeatSelected;
    private final int seatFill;
    private final Paint seatPaint;
    private final RectF seatRect;
    private final int shellCol;
    private final Paint shellFillPaint;
    private final int shellStroke;
    private final Paint shellStrokePaint;
    private final float[] spkCoords;
    private final int textMuted;
    private final Paint wavePaint;

    /* JADX INFO: compiled from: CarDspCabinStageView.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ListeningSeatMode.values().length];
            try {
                iArr[ListeningSeatMode.DRIVER_SWEET_SPOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ListeningSeatMode.PASSENGER_FOCUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ListeningSeatMode.REAR_VIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ListeningSeatMode.ALL_CABIN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CarDspCabinStageView(Context context, boolean z, boolean z2, Function1<? super ListeningSeatMode, Unit> function1, Function2<? super Integer, ? super Integer, Unit> function2, Function0<Unit> function0) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "onSeatSelected");
        Intrinsics.checkNotNullParameter(function2, "onBalanceFaderChanged");
        Intrinsics.checkNotNullParameter(function0, "onDragCommit");
        this.night = z;
        this.isZh = z2;
        this.onSeatSelected = function1;
        this.onBalanceFaderChanged = function2;
        this.onDragCommit = function0;
        this.density = RangesKt.coerceAtLeast(context.getResources().getDisplayMetrics().density, 1.0f);
        int i = z ? -15722976 : -788742;
        this.cardBg = i;
        int i2 = z ? 584377332 : 677935760;
        this.borderCol = i2;
        int i3 = z ? -15064528 : -1840398;
        this.shellCol = i3;
        int i4 = z ? 1255465972 : 1432910480;
        this.shellStroke = i4;
        int i5 = z ? -14471616 : -2958104;
        this.seatFill = i5;
        int i6 = z ? -1658752 : -4751787;
        this.accentGold = i6;
        this.accentCyan = z ? -13058568 : -16612153;
        int i7 = z ? -6575684 : -10851973;
        this.textMuted = i7;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i);
        this.bgPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(dp(1.2f));
        paint2.setColor(i2);
        this.borderPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(i3);
        this.shellFillPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeWidth(dp(1.6f));
        paint4.setColor(i4);
        this.shellStrokePaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setStyle(Paint.Style.FILL);
        paint5.setColor(i5);
        this.seatPaint = paint5;
        Paint paint6 = new Paint(1);
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setStrokeWidth(dp(1.4f));
        paint6.setColor(z ? 1429782008 : 1141015751);
        this.wavePaint = paint6;
        Paint paint7 = new Paint(1);
        paint7.setStyle(Paint.Style.FILL);
        this.focusGlowPaint = paint7;
        Paint paint8 = new Paint(1);
        paint8.setStyle(Paint.Style.FILL);
        paint8.setColor(i6);
        this.focusDotPaint = paint8;
        Paint paint9 = new Paint(1);
        paint9.setStyle(Paint.Style.STROKE);
        paint9.setStrokeWidth(dp(2.0f));
        paint9.setColor(-1);
        this.focusRingPaint = paint9;
        Paint paint10 = new Paint(1);
        paint10.setColor(i7);
        paint10.setTextSize(dp(12.5f));
        paint10.setTextAlign(Paint.Align.CENTER);
        paint10.setTypeface(Typeface.create("sans-serif-medium", 0));
        this.labelPaint = paint10;
        this.cardRect = new RectF();
        this.cabinRect = new RectF();
        this.seatRect = new RectF();
        this.arcRect = new RectF();
        this.spkCoords = new float[8];
        this.cachedGlowX = Float.NaN;
        this.cachedGlowY = Float.NaN;
        this.config = CarDspLiveState.INSTANCE.getConfig();
    }

    private final float dp(float v) {
        return v * this.density;
    }

    public final void updateConfig(CarDspConfig next) {
        Intrinsics.checkNotNullParameter(next, "next");
        this.config = next;
        invalidate();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.view.View
    protected void onDraw(Canvas canvas) throws NoWhenBranchMatchedException {
        String string;
        int iFpFetchFader;
        StringBuilder sb;
        String str;
        StringBuilder sb2;
        String str2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        this.cardRect.set(dp(1.0f), dp(1.0f), width - dp(1.0f), height - dp(1.0f));
        canvas.drawRoundRect(this.cardRect, dp(18.0f), dp(18.0f), this.bgPaint);
        canvas.drawRoundRect(this.cardRect, dp(18.0f), dp(18.0f), this.borderPaint);
        float fDp = height - dp(34.0f);
        float fMin = Math.min(width - dp(44.0f), fDp * 0.68f);
        float fMin2 = Math.min(fDp, fMin / 0.64f);
        float f = width * 0.5f;
        float fDp2 = (height * 0.5f) - dp(4.0f);
        float f2 = fMin * 0.5f;
        float f3 = fMin2 * 0.5f;
        this.cabinRect.set(f - f2, fDp2 - f3, f2 + f, f3 + fDp2);
        float f4 = 0.3f * fMin;
        canvas.drawRoundRect(this.cabinRect, f4, f4, this.shellFillPaint);
        canvas.drawRoundRect(this.cabinRect, f4, f4, this.shellStrokePaint);
        float f5 = this.cabinRect.top + (0.14f * fMin2);
        float f6 = 0.18f * fMin;
        canvas.drawLine(this.cabinRect.left + f6, f5, this.cabinRect.right - f6, f5, this.shellStrokePaint);
        float f7 = 0.28f * fMin;
        float f8 = 0.2f * fMin2;
        float f9 = this.cabinRect.top + (0.34f * fMin2);
        float f10 = (0.68f * fMin2) + this.cabinRect.top;
        float f11 = 0.23f * fMin;
        float f12 = f - f11;
        float f13 = f + f11;
        int i = 1;
        onDraw$drawSeat(this, f7, f8, canvas, f12, f9, this.config.fpFetchSeatProfile() == ListeningSeatMode.DRIVER_SWEET_SPOT);
        onDraw$drawSeat(this, f7, f8, canvas, f13, f9, this.config.fpFetchSeatProfile() == ListeningSeatMode.PASSENGER_FOCUS);
        onDraw$drawSeat(this, f7, f8, canvas, f12, f10, this.config.fpFetchSeatProfile() == ListeningSeatMode.REAR_VIP);
        Canvas canvas2 = canvas;
        onDraw$drawSeat(this, f7, f8, canvas2, f13, f10, this.config.fpFetchSeatProfile() == ListeningSeatMode.REAR_VIP);
        canvas2.drawCircle(f12, f9 - (f8 * 0.72f), dp(6.5f), this.shellStrokePaint);
        this.spkCoords[0] = this.cabinRect.left + dp(4.0f);
        float[] fArr = this.spkCoords;
        fArr[1] = f9;
        fArr[2] = this.cabinRect.right - dp(4.0f);
        float[] fArr2 = this.spkCoords;
        int i2 = 3;
        fArr2[3] = f9;
        fArr2[4] = this.cabinRect.left + dp(4.0f);
        float[] fArr3 = this.spkCoords;
        fArr3[5] = f10;
        fArr3[6] = this.cabinRect.right - dp(4.0f);
        this.spkCoords[7] = f10;
        int i3 = 0;
        for (int i4 = 4; i3 < i4; i4 = 4) {
            float[] fArr4 = this.spkCoords;
            int i5 = i3 * 2;
            float f14 = fArr4[i5];
            float f15 = fArr4[i5 + i];
            float f16 = i3 % 2 == 0 ? -42.0f : 138.0f;
            int i6 = i;
            while (i6 < i2) {
                float fDp3 = dp(i6 * 10.0f);
                this.arcRect.set(f14 - fDp3, f15 - fDp3, f14 + fDp3, f15 + fDp3);
                canvas.drawArc(this.arcRect, f16, 84.0f, false, this.wavePaint);
                canvas2 = canvas;
                i6++;
                i2 = 3;
            }
            i3++;
            i = 1;
        }
        int i7 = i2;
        float defaultFocusX = this.config.fpFetchSeatProfile().getDefaultFocusX();
        float defaultFocusY = this.config.fpFetchSeatProfile().getDefaultFocusY();
        float fCoerceIn = (RangesKt.coerceIn(defaultFocusX + (this.config.fpFetchBalance() * 0.055f), -0.78f, 0.78f) * fMin * 0.42f) + f;
        float fCoerceIn2 = fDp2 + (RangesKt.coerceIn(defaultFocusY - (this.config.fpFetchFader() * 0.055f), -0.75f, 0.75f) * fMin2 * 0.4f);
        float fDp4 = dp(30.0f);
        if (this.cachedGlowShader == null || Math.abs(fCoerceIn - this.cachedGlowX) > 0.5f || Math.abs(fCoerceIn2 - this.cachedGlowY) > 0.5f) {
            this.cachedGlowX = fCoerceIn;
            this.cachedGlowY = fCoerceIn2;
            this.cachedGlowShader = new RadialGradient(fCoerceIn, fCoerceIn2, fDp4, this.night ? 1726394496 : 1438088789, 0, Shader.TileMode.CLAMP);
        }
        this.focusGlowPaint.setShader(this.cachedGlowShader);
        canvas2.drawCircle(fCoerceIn, fCoerceIn2, fDp4, this.focusGlowPaint);
        canvas2.drawCircle(fCoerceIn, fCoerceIn2, dp(8.5f), this.focusDotPaint);
        canvas2.drawCircle(fCoerceIn, fCoerceIn2, dp(8.5f), this.focusRingPaint);
        boolean z = CarDspLiveState.INSTANCE.fpFetchTelemetry().getActiveChannels() == 2;
        int i8 = WhenMappings.$EnumSwitchMapping$0[this.config.fpFetchSeatProfile().ordinal()];
        if (i8 != 1) {
            if (i8 != 2) {
                if (i8 != i7) {
                    if (i8 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (z && this.config.fpFetchFader() != 0) {
                        if (this.isZh) {
                            int iFpFetchBalance = this.config.fpFetchBalance();
                            sb2 = new StringBuilder("全车均衡 · 平衡 ");
                            sb2.append(iFpFetchBalance);
                            str2 = "（2.0 仅左右生效）";
                        } else {
                            int iFpFetchBalance2 = this.config.fpFetchBalance();
                            sb2 = new StringBuilder("All Cabin · Bal ");
                            sb2.append(iFpFetchBalance2);
                            str2 = " (2.0 L/R only)";
                        }
                        sb2.append(str2);
                        string = sb2.toString();
                    } else {
                        if (this.isZh) {
                            int iFpFetchBalance3 = this.config.fpFetchBalance();
                            iFpFetchFader = this.config.fpFetchFader();
                            sb = new StringBuilder("全车均衡 · 平衡 ");
                            sb.append(iFpFetchBalance3);
                            str = " / 前后 ";
                        } else {
                            int iFpFetchBalance4 = this.config.fpFetchBalance();
                            iFpFetchFader = this.config.fpFetchFader();
                            sb = new StringBuilder("All Cabin · Bal ");
                            sb.append(iFpFetchBalance4);
                            str = " / Fad ";
                        }
                        sb.append(str);
                        sb.append(iFpFetchFader);
                        string = sb.toString();
                    }
                } else if (z) {
                    string = this.isZh ? "后排尊享 · 2.0 声场展宽（开上混可调前后排）" : "Rear Focus · 2.0 Width (Enable Upmix for Fader)";
                } else {
                    string = this.isZh ? "后排尊享 · 后排声场时间对齐" : "Rear Focus · Rear Time Aligned";
                }
            } else if (this.isZh) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                string = String.format(Locale.US, "副驾优先 · 右声道延时 %.2f ms", Arrays.copyOf(new Object[]{Float.valueOf(this.config.fpFetchDriverWaitMs())}, 1));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            } else {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                string = String.format(Locale.US, "Passenger · FR Delay %.2f ms", Arrays.copyOf(new Object[]{Float.valueOf(this.config.fpFetchDriverWaitMs())}, 1));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            }
        } else if (this.isZh) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            string = String.format(Locale.US, "主驾优先 · 左声道延时 %.2f ms", Arrays.copyOf(new Object[]{Float.valueOf(this.config.fpFetchDriverWaitMs())}, 1));
            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
            string = String.format(Locale.US, "Driver · FL Delay %.2f ms", Arrays.copyOf(new Object[]{Float.valueOf(this.config.fpFetchDriverWaitMs())}, 1));
            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
        }
        canvas2.drawText(string, f, height - dp(9.0f), this.labelPaint);
    }

    private static final void onDraw$drawSeat(CarDspCabinStageView carDspCabinStageView, float f, float f2, Canvas canvas, float f3, float f4, boolean z) {
        int i;
        float f5 = f * 0.5f;
        float f6 = f2 * 0.5f;
        carDspCabinStageView.seatRect.set(f3 - f5, f4 - f6, f3 + f5, f4 + f6);
        Paint paint = carDspCabinStageView.seatPaint;
        if (z) {
            i = carDspCabinStageView.night ? 1441181824 : 1152876117;
        } else {
            i = carDspCabinStageView.seatFill;
        }
        paint.setColor(i);
        canvas.drawRoundRect(carDspCabinStageView.seatRect, carDspCabinStageView.dp(7.0f), carDspCabinStageView.dp(7.0f), carDspCabinStageView.seatPaint);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:24:0x00af  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00be  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:37:0x0100  */
    /* JADX WARN: Code duplicated, block: B:39:0x0107  */
    /* JADX WARN: Code duplicated, block: B:42:0x010e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0116  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        ViewParent parent;
        float x;
        float y;
        ListeningSeatMode listeningSeatMode;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.cabinRect.width() <= 10.0f) {
            return false;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                if (this.dragging) {
                    this.dragging = false;
                    parent = getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                    if (!this.moved) {
                        x = (event.getX() - this.cabinRect.centerX()) / (this.cabinRect.width() * 0.5f);
                        y = (event.getY() - this.cabinRect.centerY()) / (this.cabinRect.height() * 0.5f);
                        if (y > 0.25f) {
                            listeningSeatMode = ListeningSeatMode.REAR_VIP;
                        } else if (x >= -0.22f && y < 0.2f) {
                            listeningSeatMode = ListeningSeatMode.DRIVER_SWEET_SPOT;
                        } else if (x <= 0.22f && y < 0.2f) {
                            listeningSeatMode = ListeningSeatMode.PASSENGER_FOCUS;
                        } else {
                            listeningSeatMode = ListeningSeatMode.ALL_CABIN;
                        }
                        this.onSeatSelected.invoke(listeningSeatMode);
                    } else {
                        this.onDragCommit.invoke();
                    }
                    invalidate();
                    return true;
                }
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    if (this.dragging) {
                        this.dragging = false;
                        parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                        if (!this.moved) {
                            x = (event.getX() - this.cabinRect.centerX()) / (this.cabinRect.width() * 0.5f);
                            y = (event.getY() - this.cabinRect.centerY()) / (this.cabinRect.height() * 0.5f);
                            if (y > 0.25f) {
                                listeningSeatMode = ListeningSeatMode.REAR_VIP;
                            } else if (x >= -0.22f) {
                                if (x <= 0.22f) {
                                    listeningSeatMode = ListeningSeatMode.ALL_CABIN;
                                } else {
                                    listeningSeatMode = ListeningSeatMode.ALL_CABIN;
                                }
                            } else if (x <= 0.22f) {
                                listeningSeatMode = ListeningSeatMode.ALL_CABIN;
                            } else {
                                listeningSeatMode = ListeningSeatMode.ALL_CABIN;
                            }
                            this.onSeatSelected.invoke(listeningSeatMode);
                        } else {
                            this.onDragCommit.invoke();
                        }
                        invalidate();
                        return true;
                    }
                }
            } else if (this.dragging) {
                if (Math.hypot(event.getX() - this.downX, event.getY() - this.downY) > dp(10.0f)) {
                    this.moved = true;
                }
                if (this.moved) {
                    this.onBalanceFaderChanged.invoke(Integer.valueOf(RangesKt.coerceIn(MathKt.roundToInt(RangesKt.coerceIn((event.getX() - this.cabinRect.centerX()) / (this.cabinRect.width() * 0.42f), -1.0f, 1.0f) * 10.0f), -10, 10)), Integer.valueOf(RangesKt.coerceIn(MathKt.roundToInt((-RangesKt.coerceIn((event.getY() - this.cabinRect.centerY()) / (this.cabinRect.height() * 0.4f), -1.0f, 1.0f)) * 10.0f), -10, 10)));
                    invalidate();
                }
                return true;
            }
        } else if (this.cabinRect.contains(event.getX(), event.getY())) {
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(true);
            }
            this.dragging = true;
            this.moved = false;
            this.downX = event.getX();
            this.downY = event.getY();
            return true;
        }
        return super.onTouchEvent(event);
    }
}
