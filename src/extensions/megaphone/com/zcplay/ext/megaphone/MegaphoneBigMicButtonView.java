package com.zcplay.ext.megaphone;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MegaphoneFloatingOverlayView.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0007J\u0016\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u000eJ\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u0007H\u0014J\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020'H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneBigMicButtonView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "ui", "Lcom/zcplay/ext/megaphone/MegaphoneUiScaler;", "initialNight", "", "<init>", "(Landroid/content/Context;Lcom/zcplay/ext/megaphone/MegaphoneUiScaler;Z)V", "night", "micState", "Lcom/zcplay/ext/megaphone/MegaphoneState;", "levelPercent", "", "activeGradient", "Landroid/graphics/Shader;", "lastGradientRadius", "", "haloPaint", "Landroid/graphics/Paint;", "ringPaint", "circleFillPaint", "circleBorderPaint", "micFillPaint", "micStrokePaint", "capsuleRect", "Landroid/graphics/RectF;", "cradleRect", "updateAppearance", "", "isNight", "updateRuntime", "state", "level", "dispatchSetPressed", "pressed", "onDraw", "canvas", "Landroid/graphics/Canvas;", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphoneBigMicButtonView extends View {
    private Shader activeGradient;
    private final RectF capsuleRect;
    private final Paint circleBorderPaint;
    private final Paint circleFillPaint;
    private final RectF cradleRect;
    private final Paint haloPaint;
    private float lastGradientRadius;
    private int levelPercent;
    private final Paint micFillPaint;
    private MegaphoneState micState;
    private final Paint micStrokePaint;
    private boolean night;
    private final Paint ringPaint;
    private final MegaphoneUiScaler ui;

    /* JADX INFO: compiled from: MegaphoneFloatingOverlayView.kt */
    @Metadata(k = MegaphonePrefs.BOOST_MAX, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MegaphoneState.values().length];
            try {
                iArr[MegaphoneState.SPEAKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MegaphoneState.STARTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MegaphoneState.IDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MegaphoneBigMicButtonView(Context context, MegaphoneUiScaler megaphoneUiScaler, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(megaphoneUiScaler, "ui");
        this.ui = megaphoneUiScaler;
        this.night = z;
        this.micState = MegaphoneState.IDLE;
        this.lastGradientRadius = -1.0f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.haloPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        this.ringPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        this.circleFillPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(Paint.Style.STROKE);
        this.circleBorderPaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setStyle(Paint.Style.FILL);
        this.micFillPaint = paint5;
        Paint paint6 = new Paint(1);
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setStrokeCap(Paint.Cap.ROUND);
        paint6.setStrokeJoin(Paint.Join.ROUND);
        this.micStrokePaint = paint6;
        this.capsuleRect = new RectF();
        this.cradleRect = new RectF();
        setClickable(true);
        setFocusable(true);
    }

    public final void updateAppearance(boolean isNight) {
        if (this.night == isNight) {
            return;
        }
        this.night = isNight;
        invalidate();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void fpPatchRuntime(MegaphoneState megaphoneState, int i) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(megaphoneState, "state");
        int iCoerceIn = RangesKt.coerceIn(i, 0, 100);
        if (this.micState == megaphoneState && this.levelPercent == iCoerceIn) {
            return;
        }
        this.micState = megaphoneState;
        this.levelPercent = iCoerceIn;
        boolean zFpHornChinese = MegaphonePrefsKt.fpHornChinese(getContext());
        int i2 = WhenMappings.$EnumSwitchMapping$0[megaphoneState.ordinal()];
        if (i2 == 1) {
            str = zFpHornChinese ? "正在喊话，点击关闭麦克风" : "Speaking, tap to stop";
        } else if (i2 == 2) {
            str = zFpHornChinese ? "正在开启车外喊话" : "Starting exterior megaphone";
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = zFpHornChinese ? "点击麦克风开始车外喊话" : "Tap microphone to speak outside";
        }
        setContentDescription(str);
        invalidate();
    }

    @Override // android.view.View
    protected void dispatchSetPressed(boolean pressed) {
        super.dispatchSetPressed(pressed);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f = width / 2.0f;
        float f2 = height / 2.0f;
        float fMin = Math.min(width, height) / 2.0f;
        float f3 = 0.78f * fMin;
        boolean z = this.micState == MegaphoneState.SPEAKING;
        boolean z2 = this.micState == MegaphoneState.STARTING;
        if (z || z2) {
            float fCoerceIn = ((fMin - f3) * (((z ? RangesKt.coerceIn(this.levelPercent / 100.0f, 0.0f, 1.0f) : 0.25f) * 0.65f) + 0.35f)) + f3;
            this.haloPaint.setColor(this.night ? 921088128 : 987471982);
            canvas.drawCircle(f, f2, fCoerceIn, this.haloPaint);
            this.ringPaint.setStrokeWidth(RangesKt.coerceAtLeast(this.ui.dpF(1.6f), 1.5f));
            this.ringPaint.setColor(this.night ? 2061938816 : -2000254379);
            canvas.drawCircle(f, f2, fCoerceIn - (this.ringPaint.getStrokeWidth() * 0.5f), this.ringPaint);
        }
        if (isPressed()) {
            f3 *= 0.96f;
        }
        float f4 = f3;
        if (z || z2) {
            if (this.activeGradient == null || this.lastGradientRadius != f4) {
                this.lastGradientRadius = f4;
                this.activeGradient = new LinearGradient(f - f4, f2 - f4, f + f4, f2 + f4, new int[]{-798810, -1658752, -2383762}, (float[]) null, Shader.TileMode.CLAMP);
            }
            this.circleFillPaint.setShader(this.activeGradient);
            this.circleFillPaint.setColor(-1658752);
            this.circleBorderPaint.setColor(-1459621668);
            this.circleBorderPaint.setStrokeWidth(RangesKt.coerceAtLeast(this.ui.dpF(1.8f), 1.5f));
        } else {
            this.circleFillPaint.setShader(null);
            Paint paint = this.circleFillPaint;
            if (isPressed() && this.night) {
                i2 = -13419189;
            } else if (isPressed()) {
                i2 = -2300690;
            } else {
                i2 = this.night ? -349687491 : -335544321;
            }
            paint.setColor(i2);
            this.circleBorderPaint.setColor(this.night ? 1523887495 : 1888900136);
            this.circleBorderPaint.setStrokeWidth(RangesKt.coerceAtLeast(this.ui.dpF(1.5f), 1.3f));
        }
        canvas.drawCircle(f, f2, f4, this.circleFillPaint);
        canvas.drawCircle(f, f2, f4 - (this.circleBorderPaint.getStrokeWidth() * 0.5f), this.circleBorderPaint);
        if (z || z2) {
            i = -12899037;
        } else {
            i = this.night ? -854277 : -14734792;
        }
        this.micFillPaint.setColor(i);
        this.micStrokePaint.setColor(i);
        this.micStrokePaint.setStrokeWidth(RangesKt.coerceIn(0.088f * f4, this.ui.dpF(2.4f), this.ui.dpF(4.2f)));
        float f5 = 0.34f * f4;
        float f6 = f2 - (0.44f * f4);
        float f7 = f5 / 2.0f;
        float f8 = (0.58f * f4) + f6;
        this.capsuleRect.set(f - f7, f6, f + f7, f8);
        canvas.drawRoundRect(this.capsuleRect, f7, f7, this.micFillPaint);
        float f9 = f5 * 1.82f;
        float f10 = f8 + (0.13f * f4);
        float f11 = f10 - f9;
        float f12 = f9 / 2.0f;
        this.cradleRect.set(f - f12, f11, f12 + f, f10);
        canvas.drawArc(this.cradleRect, 14.0f, 152.0f, false, this.micStrokePaint);
        float f13 = f10 + (0.19f * f4);
        canvas.drawLine(f, f10, f, f13, this.micStrokePaint);
        float f14 = f4 * 0.24f;
        canvas.drawLine(f - f14, f13, f + f14, f13, this.micStrokePaint);
    }
}
