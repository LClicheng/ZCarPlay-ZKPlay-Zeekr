package com.zcplay.ext.blindspot;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BlindSpotHudEditorView.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\bJ\u001c\u0010.\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u00010#2\n\b\u0002\u00100\u001a\u0004\u0018\u00010%J(\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00152\u0006\u00103\u001a\u00020\u00152\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u0015H\u0014J\b\u00106\u001a\u00020\tH\u0002J\u0010\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\u0015H\u0002J\u0010\u00109\u001a\u00020\r2\u0006\u0010:\u001a\u00020\u0015H\u0002J\u001a\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\u00152\b\b\u0002\u0010=\u001a\u00020\rH\u0002J@\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020%2\u0006\u00108\u001a\u00020\r2\u0006\u0010:\u001a\u00020\r2\u0006\u0010B\u001a\u00020\r2\u0006\u0010<\u001a\u00020\u00152\u0006\u0010C\u001a\u00020\rH\u0002J\u0010\u0010D\u001a\u00020\t2\u0006\u0010E\u001a\u00020@H\u0002J\u0010\u0010F\u001a\u00020\t2\u0006\u0010?\u001a\u00020@H\u0014J\b\u0010G\u001a\u00020\tH\u0002J\b\u0010H\u001a\u00020\u000fH\u0016J\u0010\u0010I\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020KH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006L"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotHudEditorView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "plane", "Lcom/zcplay/ext/blindspot/BlindSpotHudPlane;", "changed", "Lkotlin/Function1;", "Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;", "", "<init>", "(Landroid/content/Context;Lcom/zcplay/ext/blindspot/BlindSpotHudPlane;Lkotlin/jvm/functions/Function1;)V", "dp", "", "zh", "", "ink", "Landroid/graphics/Paint;", "frame", "Landroid/graphics/RectF;", "accent", "", "viewport", "rect", "leftSide", "scale", "offsetX", "offsetY", "anchor", "grip", "Lcom/zcplay/ext/blindspot/HudGrip;", "pointer", "downX", "downY", "image", "Landroid/graphics/Bitmap;", "status", "", "value", "guides", "getGuides", "()Z", "setGuides", "(Z)V", "showFrame", "left", "preview", "bitmap", "message", "onSizeChanged", "w", "h", "oldw", "oldh", "updateGeometry", "sx", "x", "sy", "y", "pen", "color", "weight", "caption", "canvas", "Landroid/graphics/Canvas;", "text", "size", "max", "drawGuides", "c", "onDraw", "finishTouch", "performClick", "onTouchEvent", "event", "Landroid/view/MotionEvent;", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotHudEditorView extends View {
    private final int accent;
    private BlindSpotViewportRect anchor;
    private final Function1<BlindSpotViewportRect, Unit> changed;
    private float downX;
    private float downY;
    private final float dp;
    private final RectF frame;
    private HudGrip grip;
    private boolean guides;
    private Bitmap image;
    private final Paint ink;
    private boolean leftSide;
    private float offsetX;
    private float offsetY;
    private final BlindSpotHudPlane plane;
    private int pointer;
    private BlindSpotViewportRect rect;
    private float scale;
    private String status;
    private BlindSpotViewportRect viewport;
    private final boolean zh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BlindSpotHudEditorView(Context context, BlindSpotHudPlane blindSpotHudPlane, Function1<? super BlindSpotViewportRect, Unit> function1) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(blindSpotHudPlane, "plane");
        Intrinsics.checkNotNullParameter(function1, "changed");
        this.plane = blindSpotHudPlane;
        this.changed = function1;
        this.dp = getResources().getDisplayMetrics().density;
        boolean zFpSideZoneChinese = BlindSpotLanguageKt.fpSideZoneChinese(context);
        this.zh = zFpSideZoneChinese;
        this.ink = new Paint(3);
        this.frame = new RectF();
        this.accent = -15990;
        this.viewport = blindSpotHudPlane.viewport(false);
        BlindSpotViewportRect blindSpotViewportRectFpBaseSlice = blindSpotHudPlane.fpBaseSlice(false);
        this.rect = blindSpotViewportRectFpBaseSlice;
        this.scale = 1.0f;
        this.anchor = blindSpotViewportRectFpBaseSlice;
        this.pointer = -1;
        this.guides = true;
        setBackgroundColor(-15919326);
        setClickable(true);
        setContentDescription(zFpSideZoneChinese ? "拖动中间移动，拖动边角调整大小" : "Drag to move, drag edges and corners to resize");
    }

    /* JADX INFO: renamed from: fpFetchGuides, reason: from getter */
    public final boolean getGuides() {
        return this.guides;
    }

    public final void fpAssignGuides(boolean z) {
        this.guides = z;
        invalidate();
    }

    public final void fpPresentSlice(boolean z, BlindSpotViewportRect blindSpotViewportRect) {
        Intrinsics.checkNotNullParameter(blindSpotViewportRect, "value");
        if (z != this.leftSide) {
            fpFinishTap();
            this.leftSide = z;
            this.viewport = this.plane.viewport(z);
        }
        this.rect = blindSpotViewportRect;
        fpPatchGeometry();
        invalidate();
    }

    public static /* synthetic */ void preview$default(BlindSpotHudEditorView blindSpotHudEditorView, Bitmap bitmap, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        blindSpotHudEditorView.preview(bitmap, str);
    }

    public final void preview(Bitmap bitmap, String message) {
        this.image = bitmap;
        this.status = message;
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        fpFinishTap();
        fpPatchGeometry();
    }

    private final void fpPatchGeometry() {
        float f = 2;
        float fMin = Math.min(this.dp * 16.0f, getHeight() * 0.07f) * f;
        this.scale = RangesKt.coerceAtLeast(Math.min((getWidth() - fMin) / this.viewport.getWidth(), (getHeight() - fMin) / this.viewport.getHeight()), 0.001f);
        this.offsetX = ((getWidth() - (this.viewport.getWidth() * this.scale)) / f) - (this.viewport.getLeft() * this.scale);
        this.offsetY = ((getHeight() - (this.viewport.getHeight() * this.scale)) / f) - (this.viewport.getTop() * this.scale);
        this.frame.set(fpOpSx(this.rect.getLeft()), fpOpSy(this.rect.getTop()), fpOpSx(this.rect.getRight()), fpOpSy(this.rect.getBottom()));
    }

    private final float fpOpSx(int i) {
        return this.offsetX + (this.scale * i);
    }

    private final float fpOpSy(int i) {
        return this.offsetY + (this.scale * i);
    }

    static /* synthetic */ void pen$default(BlindSpotHudEditorView blindSpotHudEditorView, int i, float f, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 0.0f;
        }
        blindSpotHudEditorView.fpOpPen(i, f);
    }

    private final void fpOpPen(int i, float f) {
        this.ink.setStyle(f == 0.0f ? Paint.Style.FILL : Paint.Style.STROKE);
        this.ink.setStrokeWidth(f);
        this.ink.setColor(i);
        this.ink.setStrokeCap(Paint.Cap.ROUND);
    }

    private final void caption(Canvas canvas, String text, float x, float y, float size, int color, float max) {
        pen$default(this, color, 0.0f, 2, null);
        this.ink.setTextAlign(Paint.Align.CENTER);
        this.ink.setTextSize(size);
        float fMeasureText = this.ink.measureText(text);
        if (fMeasureText > max) {
            this.ink.setTextSize((size * max) / fMeasureText);
        }
        canvas.drawText(text, x, y - ((this.ink.ascent() + this.ink.descent()) / 2.0f), this.ink);
    }

    private final void fpSketchGuides(Canvas canvas) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast((this.viewport.getWidth() * this.scale) / 19.0f, this.dp * 16.0f);
        fpOpPen(289043359, this.dp);
        for (float width = (getWidth() / 2.0f) % fCoerceAtLeast; width < getWidth(); width += fCoerceAtLeast) {
            canvas.drawLine(width, 0.0f, width, getHeight(), this.ink);
        }
        for (float height = (getHeight() / 2.0f) % fCoerceAtLeast; height < getHeight(); height += fCoerceAtLeast) {
            canvas.drawLine(0.0f, height, getWidth(), height, this.ink);
        }
        float fFpOpSy = fpOpSy(MathKt.roundToInt(this.plane.getHeight() * 0.48f));
        fpOpPen(1146648468, this.dp);
        canvas.drawLine(0.0f, fFpOpSy, getWidth(), fFpOpSy, this.ink);
        float fFpOpSx = fpOpSx(this.plane.getWidth() / 2);
        float width2 = this.viewport.getWidth() * this.scale * 0.065f;
        pen$default(this, -15259593, 0.0f, 2, null);
        float f = fFpOpSx - width2;
        float f2 = 1.18f * width2;
        float f3 = fFpOpSy - f2;
        float f4 = fFpOpSx + width2;
        float f5 = fFpOpSy + f2;
        float f6 = width2 * 0.43f;
        canvas.drawRoundRect(f, f3, f4, f5, f6, f6, this.ink);
        fpOpPen(1144873083, this.dp);
        canvas.drawRoundRect(f, f3, f4, f5, f6, f6, this.ink);
        caption(canvas, "P", fFpOpSx, fFpOpSy, width2 * 1.45f, -2428417, width2 * 1.6f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        BlindSpotHudEditorView blindSpotHudEditorView;
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.guides) {
            fpSketchGuides(canvas);
        }
        float fFpSideZoneHudRadius = BlindSpotHudProjectionLayoutKt.fpSideZoneHudRadius(this.rect.getWidth(), this.rect.getHeight()) * this.scale;
        float fCenterX = this.frame.centerX();
        float fCenterY = this.frame.centerY();
        pen$default(this, -15128778, 0.0f, 2, null);
        canvas.drawRoundRect(this.frame, fFpSideZoneHudRadius, fFpSideZoneHudRadius, this.ink);
        Bitmap bitmap = this.image;
        if (bitmap != null) {
            pen$default(this, -1, 0.0f, 2, null);
            canvas.drawBitmap(bitmap, (Rect) null, this.frame, this.ink);
        }
        float fMin = Math.min(this.dp * 15.0f, getHeight() * 0.067f);
        String str = this.status;
        if (str != null) {
            caption(canvas, str, fCenterX, fCenterY, fMin, -1, 0.91f * this.frame.width());
            blindSpotHudEditorView = this;
            f = fCenterX;
            f2 = fCenterY;
            canvas2 = canvas;
        } else {
            blindSpotHudEditorView = this;
            canvas2 = canvas;
            f = fCenterX;
            f2 = fCenterY;
            float fMin2 = Math.min(blindSpotHudEditorView.dp * 22.0f, Math.min(blindSpotHudEditorView.frame.height() * 0.22f, blindSpotHudEditorView.frame.width() * 0.22f));
            pen$default(blindSpotHudEditorView, -1727458529, 0.0f, 2, null);
            canvas2.drawCircle(f, f2, fMin2, blindSpotHudEditorView.ink);
            blindSpotHudEditorView.fpOpPen(-1, 0.075f * fMin2);
            canvas2.save();
            canvas2.translate(f, f2);
            int i = 0;
            while (i < 4) {
                float f4 = -fMin2;
                float f5 = f4 * 0.52f;
                float f6 = fMin2;
                canvas2.drawLine(0.0f, 0.0f, 0.0f, f5, blindSpotHudEditorView.ink);
                float f7 = f4 * 0.34f;
                canvas2 = canvas;
                canvas2.drawLine(0.0f, f5, f6 * 0.16f, f7, blindSpotHudEditorView.ink);
                canvas2.drawLine(0.0f, f5, f4 * 0.16f, f7, blindSpotHudEditorView.ink);
                canvas2.rotate(90.0f);
                i++;
                fMin2 = f6;
            }
            canvas2.restore();
        }
        blindSpotHudEditorView.fpOpPen(blindSpotHudEditorView.accent, blindSpotHudEditorView.dp * 1.2f);
        canvas2.drawRoundRect(blindSpotHudEditorView.frame, fFpSideZoneHudRadius, fFpSideZoneHudRadius, blindSpotHudEditorView.ink);
        float fMin3 = Math.min(blindSpotHudEditorView.dp * 12.0f, Math.min(blindSpotHudEditorView.frame.width() * 0.1f, blindSpotHudEditorView.frame.height() * 0.1f));
        int i2 = 1;
        int[] iArr = {-1, 1};
        int i3 = 0;
        while (i3 < 2) {
            int i4 = iArr[i3];
            RectF rectF = blindSpotHudEditorView.frame;
            float f8 = i4 < 0 ? rectF.left : rectF.right;
            RectF rectF2 = blindSpotHudEditorView.frame;
            float f9 = i4 < 0 ? rectF2.top : rectF2.bottom;
            blindSpotHudEditorView.fpOpPen(-1, blindSpotHudEditorView.dp * 4.0f);
            int i5 = i3;
            float f10 = f8;
            canvas2.drawLine(f10, f2 - fMin3, f8, f2 + fMin3, blindSpotHudEditorView.ink);
            canvas.drawLine(f - fMin3, f9, f + fMin3, f9, blindSpotHudEditorView.ink);
            blindSpotHudEditorView.fpOpPen(blindSpotHudEditorView.accent, blindSpotHudEditorView.dp * 4.0f);
            int[] iArr2 = {-1, i2};
            int i6 = 0;
            while (i6 < 2) {
                int i7 = iArr2[i6];
                RectF rectF3 = blindSpotHudEditorView.frame;
                float f11 = i7 < 0 ? rectF3.top : rectF3.bottom;
                float f12 = i4;
                float f13 = f10 - (f12 * fFpSideZoneHudRadius);
                float f14 = i7;
                float f15 = f11 - (f14 * fFpSideZoneHudRadius);
                float f16 = f13 - fFpSideZoneHudRadius;
                float f17 = f15 - fFpSideZoneHudRadius;
                float f18 = f13 + fFpSideZoneHudRadius;
                float f19 = f15 + fFpSideZoneHudRadius;
                if (i4 > 0) {
                    if (i7 > 0) {
                        f3 = 0.0f;
                    } else {
                        f3 = 270.0f;
                    }
                } else if (i7 > 0) {
                    f3 = 90.0f;
                } else {
                    f3 = 180.0f;
                }
                canvas.drawArc(f16, f17, f18, f19, f3, 90.0f, false, blindSpotHudEditorView.ink);
                canvas.drawLine(f10, f15, f10, f15 - (f14 * fMin3), blindSpotHudEditorView.ink);
                canvas.drawLine(f13, f11, f13 - (f12 * fMin3), f11, blindSpotHudEditorView.ink);
                i6++;
                f = f;
                f2 = f2;
                i2 = i2;
            }
            i3 = i5 + 1;
            canvas2 = canvas;
        }
        float f20 = f;
        float f21 = blindSpotHudEditorView.frame.top > r5 * 2.0f ? blindSpotHudEditorView.frame.top - (fMin * 1.25f) : blindSpotHudEditorView.frame.bottom + (r5 * 1.25f);
        if (f21 + r5 < blindSpotHudEditorView.getHeight()) {
            blindSpotHudEditorView.caption(canvas, blindSpotHudEditorView.rect.getWidth() + " × " + blindSpotHudEditorView.rect.getHeight() + " px", f20, f21, r5, blindSpotHudEditorView.accent, blindSpotHudEditorView.frame.width());
        }
    }

    private final void fpFinishTap() {
        this.pointer = -1;
        this.grip = null;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            HudGrip.Companion companion = HudGrip.INSTANCE;
            BlindSpotViewportRect blindSpotViewportRect = this.rect;
            float x = (event.getX() - this.offsetX) / this.scale;
            float y = event.getY() - this.offsetY;
            float f = this.scale;
            HudGrip hudGripFpOpHit = companion.fpOpHit(blindSpotViewportRect, x, y / f, (this.dp * 22.0f) / f);
            if (hudGripFpOpHit == null) {
                return false;
            }
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            this.anchor = this.rect;
            this.downX = event.getX();
            this.downY = event.getY();
            this.pointer = event.getPointerId(0);
            this.grip = hudGripFpOpHit;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int iFindPointerIndex = event.findPointerIndex(this.pointer);
            HudGrip hudGrip = this.grip;
            if (iFindPointerIndex >= 0 && hudGrip != null) {
                int iRoundToInt = MathKt.roundToInt((event.getX(iFindPointerIndex) - this.downX) / this.scale);
                int iRoundToInt2 = MathKt.roundToInt((event.getY(iFindPointerIndex) - this.downY) / this.scale);
                BlindSpotViewportRect blindSpotViewportRectAdjust = this.plane.adjust(this.anchor, this.leftSide, hudGrip, iRoundToInt, iRoundToInt2);
                if (!Intrinsics.areEqual(blindSpotViewportRectAdjust, this.rect)) {
                    this.changed.invoke(blindSpotViewportRectAdjust);
                }
                if (event.getActionMasked() == 1 && iRoundToInt == 0 && iRoundToInt2 == 0) {
                    performClick();
                }
            }
            if (event.getActionMasked() == 1) {
                fpFinishTap();
            }
        } else if (actionMasked != 3) {
            if (actionMasked == 6 && event.getPointerId(event.getActionIndex()) == this.pointer) {
                fpFinishTap();
            }
        } else {
            fpFinishTap();
        }
        return true;
    }
}
