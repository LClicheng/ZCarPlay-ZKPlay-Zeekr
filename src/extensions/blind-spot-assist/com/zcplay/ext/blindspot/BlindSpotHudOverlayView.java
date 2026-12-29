package com.zcplay.ext.blindspot;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BlindSpotStageView.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000bJ\u0018\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u0007J\u0010\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!H\u0014J \u0010\"\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0007H\u0002JJ\u0010&\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!2\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\t2\b\b\u0002\u0010/\u001a\u00020\tH\u0002J\u0010\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\tH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotHudOverlayView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "zh", "", "density", "", "spec", "Lcom/zcplay/ext/blindspot/BlindSpotRenderSpec;", "suppressOldFrame", "calibrationInteractive", "resizingActive", "pillBgPaint", "Landroid/graphics/Paint;", "pillStrokePaint", "dotPaint", "textPaint", "gripBgPaint", "gripLinePaint", "tmpRect", "Landroid/graphics/RectF;", "hidePreviousFrame", "", "updateSpec", "newSpec", "setCalibrationInteractive", "enabled", "resizing", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawPipResizeGrip", "pipRect", "Lcom/zcplay/ext/blindspot/BlindSpotPipRect;", "gripOnRight", "drawPill", "anchorX", "anchorBottomY", "alignRight", "text", "", "accentColor", "", "textPx", "maxWidth", "dp", "v", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotHudOverlayView extends View {
    private boolean calibrationInteractive;
    private final float density;
    private final Paint dotPaint;
    private final Paint gripBgPaint;
    private final Paint gripLinePaint;
    private final Paint pillBgPaint;
    private final Paint pillStrokePaint;
    private boolean resizingActive;
    private BlindSpotRenderSpec spec;
    private boolean suppressOldFrame;
    private final Paint textPaint;
    private final RectF tmpRect;
    private final boolean zh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlindSpotHudOverlayView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.zh = BlindSpotLanguageKt.fpSideZoneChinese(context);
        this.density = RangesKt.coerceAtLeast(context.getResources().getDisplayMetrics().density, 0.75f);
        this.spec = new BlindSpotRenderSpec(null, false, false, false, false, 0.0f, false, null, false, false, null, 2047, null);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1207300588);
        this.pillBgPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(RangesKt.coerceAtLeast(dp(1.1f), 1.0f));
        this.pillStrokePaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        this.dotPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(-1117191);
        paint4.setTypeface(Typeface.create("sans-serif-medium", 1));
        this.textPaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setStyle(Paint.Style.FILL);
        this.gripBgPaint = paint5;
        Paint paint6 = new Paint(1);
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setStrokeCap(Paint.Cap.ROUND);
        this.gripLinePaint = paint6;
        this.tmpRect = new RectF();
        setClickable(false);
        setFocusable(false);
    }

    public final void fpConcealPriorSlice() {
        if (this.suppressOldFrame || getVisibility() != 0) {
            return;
        }
        this.suppressOldFrame = true;
        invalidate();
    }

    public final void fpPatchSpec(BlindSpotRenderSpec blindSpotRenderSpec) {
        Intrinsics.checkNotNullParameter(blindSpotRenderSpec, "newSpec");
        if (this.suppressOldFrame || !Intrinsics.areEqual(this.spec, blindSpotRenderSpec)) {
            this.suppressOldFrame = false;
            this.spec = blindSpotRenderSpec;
            setVisibility(blindSpotRenderSpec.fpVerifySideZoneLive() ? 0 : 8);
            invalidate();
        }
    }

    public static /* synthetic */ void setCalibrationInteractive$default(BlindSpotHudOverlayView blindSpotHudOverlayView, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        blindSpotHudOverlayView.fpAssignCalibrationInteractive(z, z2);
    }

    public final void fpAssignCalibrationInteractive(boolean z, boolean z2) {
        if (this.calibrationInteractive == z && this.resizingActive == z2) {
            return;
        }
        this.calibrationInteractive = z;
        this.resizingActive = z2;
        invalidate();
    }

    /* JADX WARN: Failed to calculate best type for var: r4v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v14 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v14 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v15 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v16 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v14 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas r26) {
        /*
            Method dump skipped, instruction units count: 877
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zcplay.ext.blindspot.BlindSpotHudOverlayView.onDraw(android.graphics.Canvas):void");
    }

    private final void fpSketchPipScaleGrip(Canvas canvas, BlindSpotPipRect blindSpotPipRect, boolean z) {
        float fCoerceIn = RangesKt.coerceIn(dp(24.0f), 18.0f, Math.min(blindSpotPipRect.width(), blindSpotPipRect.height()) * 0.34f);
        float fDp = dp(3.0f);
        float right = z ? (blindSpotPipRect.getRight() - fCoerceIn) - fDp : blindSpotPipRect.getLeft() + fDp;
        float bottom = (blindSpotPipRect.getBottom() - fCoerceIn) - fDp;
        float f = right + fCoerceIn;
        float f2 = bottom + fCoerceIn;
        this.tmpRect.set(right, bottom, f, f2);
        this.gripBgPaint.setColor(this.resizingActive ? -1461276544 : -1508632030);
        canvas.drawRoundRect(this.tmpRect, dp(6.0f), dp(6.0f), this.gripBgPaint);
        this.gripLinePaint.setStrokeWidth(RangesKt.coerceAtLeast(dp(1.8f), 1.8f));
        this.gripLinePaint.setColor(this.resizingActive ? BlindSpotUiTheme.PRIMARY_CTA_TEXT : BlindSpotUiTheme.COPPER_BRIGHT);
        float f3 = 0.24f * fCoerceIn;
        float f4 = fCoerceIn * 0.22f;
        float f5 = f2 - f3;
        if (z) {
            float f6 = f - f3;
            float f7 = 2.1f * f4;
            canvas.drawLine(f6 - f7, f5, f6, f5 - f7, this.gripLinePaint);
            float f8 = f4 * 1.0f;
            canvas.drawLine(f6 - f8, f5, f6, f5 - f8, this.gripLinePaint);
            return;
        }
        float f9 = right + f3;
        float f10 = 2.1f * f4;
        canvas.drawLine(f9, f5 - f10, f9 + f10, f5, this.gripLinePaint);
        float f11 = f4 * 1.0f;
        canvas.drawLine(f9, f5 - f11, f9 + f11, f5, this.gripLinePaint);
    }

    static /* synthetic */ void drawPill$default(BlindSpotHudOverlayView blindSpotHudOverlayView, Canvas canvas, float f, float f2, boolean z, String str, int i, float f3, float f4, int i2, Object obj) {
        blindSpotHudOverlayView.fpSketchPill(canvas, f, f2, z, str, i, f3, (i2 & 128) != 0 ? blindSpotHudOverlayView.getWidth() - 4.0f : f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpSketchPill(Canvas canvas, float f, float f2, boolean z, String str, int i, float f3, float f4) {
        this.textPaint.setTextSize(f3);
        float fMeasureText = this.textPaint.measureText(str);
        float fCoerceIn = this.spec.fpFetchHudProjection() ? RangesKt.coerceIn(f4 / ((2.46f * f3) + fMeasureText), 0.0f, 1.0f) : 1.0f;
        float f5 = f3 * fCoerceIn;
        if (fCoerceIn < 1.0f) {
            this.textPaint.setTextSize(f5);
        }
        float fCoerceAtLeast = 0.27f * f5;
        if (!this.spec.fpFetchHudProjection()) {
            fCoerceAtLeast = RangesKt.coerceAtLeast(fCoerceAtLeast, 2.5f);
        }
        float f6 = 0.72f * f5;
        float f7 = 0.48f * f5;
        float f8 = (fCoerceAtLeast * 2.0f) + f6 + f7 + (fMeasureText * fCoerceIn) + f6;
        float f9 = f5 + (0.44f * f5 * 2.0f);
        float fCoerceIn2 = z ? f - f8 : f;
        if (this.spec.fpFetchHudProjection()) {
            fCoerceIn2 = RangesKt.coerceIn(fCoerceIn2, 1.0f, RangesKt.coerceAtLeast((getWidth() - f8) - 1.0f, 1.0f));
        }
        float f10 = f2 - f9;
        this.tmpRect.set(fCoerceIn2, f10, f8 + fCoerceIn2, f2);
        float f11 = f9 * 0.5f;
        canvas.drawRoundRect(this.tmpRect, f11, f11, this.pillBgPaint);
        this.pillStrokePaint.setColor((16777215 & i) | (-1728053248));
        canvas.drawRoundRect(this.tmpRect, f11, f11, this.pillStrokePaint);
        this.dotPaint.setColor(i);
        float f12 = fCoerceIn2 + f6 + fCoerceAtLeast;
        float f13 = f10 + f11;
        canvas.drawCircle(f12, f13, fCoerceAtLeast, this.dotPaint);
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        canvas.drawText(str, f12 + fCoerceAtLeast + f7, f13 - ((fontMetrics.ascent + fontMetrics.descent) * 0.5f), this.textPaint);
    }

    private final float dp(float v) {
        return v * (this.spec.fpFetchHudProjection() ? Math.min(this.density, Math.min(getWidth() / 180.0f, getHeight() / 130.0f)) : this.density);
    }
}
