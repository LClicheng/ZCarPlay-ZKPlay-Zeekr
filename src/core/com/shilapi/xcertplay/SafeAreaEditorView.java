package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SafeAreaEditorView.kt */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001BB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010(\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020\u0005J\u001e\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u0014J\b\u0010-\u001a\u0004\u0018\u00010\u0011J(\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u00142\u0006\u00102\u001a\u00020\u0014H\u0014J\u0010\u00103\u001a\u00020#2\u0006\u00104\u001a\u000205H\u0014J\u0010\u00106\u001a\u00020\u00192\u0006\u00107\u001a\u000208H\u0016J\b\u00109\u001a\u00020\u0019H\u0016J\"\u0010:\u001a\u0004\u0018\u00010\u00172\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u0011H\u0002J(\u0010>\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\u00172\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\tH\u0002J(\u0010@\u001a\u00020#2\u0006\u00104\u001a\u0002052\u0006\u0010*\u001a\u00020A2\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\tH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR(\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020#\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006C"}, d2 = {"Lcom/shilapi/xcertplay/SafeAreaEditorView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "palette", "Lcom/shilapi/xcertplay/DiPlayPalette;", "<init>", "(Landroid/content/Context;Lcom/shilapi/xcertplay/DiPlayPalette;)V", "density", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "touchRadius", "dimPaint", "Landroid/graphics/Paint;", "linePaint", "borderPaint", "textPaint", "rect", "Lcom/shilapi/xcertplay/airplay/SafeAreaRect;", "sourceRect", "sourceWidth", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sourceHeight", "activeEdge", "Lcom/shilapi/xcertplay/SafeAreaEditorView$Edge;", "interactive", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getInteractive", "()Z", "setInteractive", "(Z)V", "dimOutside", "getDimOutside", "setDimOutside", "onRectChanged", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getOnRectChanged", "()Lkotlin/jvm/functions/Function1;", "setOnRectChanged", "(Lkotlin/jvm/functions/Function1;)V", "applyPalette", "setRect", "value", "sourceWidthPixels", "sourceHeightPixels", "currentRectForSource", "onSizeChanged", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "oldWidth", "oldHeight", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "performClick", "nearestEdge", "x", "y", "safe", "moveEdge", "edge", "drawLabel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Edge", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SafeAreaEditorView extends android.view.View {
    private com.shilapi.xcertplay.SafeAreaEditorView.Edge activeEdge;
    private final android.graphics.Paint borderPaint;
    private final float density;
    private boolean dimOutside;
    private final android.graphics.Paint dimPaint;
    private boolean interactive;
    private final android.graphics.Paint linePaint;
    private kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.airplay.SafeAreaRect, kotlin.Unit> onRectChanged;
    private com.shilapi.xcertplay.airplay.SafeAreaRect rect;
    private int sourceHeight;
    private com.shilapi.xcertplay.airplay.SafeAreaRect sourceRect;
    private int sourceWidth;
    private final android.graphics.Paint textPaint;
    private final float touchRadius;

    /* JADX INFO: compiled from: SafeAreaEditorView.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/SafeAreaEditorView$Edge;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "LEFT", "TOP", "RIGHT", "BOTTOM", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum Edge {
        LEFT,
        TOP,
        RIGHT,
        BOTTOM;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.SafeAreaEditorView.Edge> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SafeAreaEditorView.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.SafeAreaEditorView.Edge.values().length];
            try {
                iArr[com.shilapi.xcertplay.SafeAreaEditorView.Edge.LEFT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.SafeAreaEditorView.Edge.TOP.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.SafeAreaEditorView.Edge.RIGHT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.shilapi.xcertplay.SafeAreaEditorView.Edge.BOTTOM.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ SafeAreaEditorView(android.content.Context context, com.shilapi.xcertplay.DiPlayPalette diPlayPalette, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? com.shilapi.xcertplay.DiPlayPalette.INSTANCE.fpFetchDark() : diPlayPalette);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeAreaEditorView(android.content.Context context, com.shilapi.xcertplay.DiPlayPalette diPlayPalette) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(diPlayPalette, "palette");
        float f = getResources().getDisplayMetrics().density;
        this.density = f;
        this.touchRadius = 40.0f * f;
        android.graphics.Paint paint = new android.graphics.Paint();
        paint.setColor(android.graphics.Color.argb(118, 0, 0, 0));
        this.dimPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setColor(diPlayPalette.fpFetchLayerAccent());
        paint2.setStrokeWidth(3.0f * f);
        paint2.setStyle(android.graphics.Paint.Style.STROKE);
        this.linePaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setColor(diPlayPalette.fpFetchLayerMainCopy());
        paint3.setAlpha(com.shilapi.xcertplay.airplay.NtpClock.PT_REQUEST);
        paint3.setStrokeWidth(1.0f * f);
        paint3.setStyle(android.graphics.Paint.Style.STROKE);
        this.borderPaint = paint3;
        android.graphics.Paint paint4 = new android.graphics.Paint(1);
        paint4.setColor(diPlayPalette.fpFetchLayerMainCopy());
        paint4.setTextSize(f * 15.0f * getResources().getConfiguration().fontScale);
        paint4.setTypeface(android.graphics.Typeface.MONOSPACE);
        this.textPaint = paint4;
        this.interactive = true;
        this.dimOutside = true;
        setClickable(true);
    }

    /* JADX INFO: renamed from: fpFetchInteractive, reason: from getter */
    public final boolean getInteractive() {
        return this.interactive;
    }

    public final void setInteractive(boolean z) {
        this.interactive = z;
    }

    public final void fpAssignDimOutside(boolean z) {
        this.dimOutside = z;
    }

    /* JADX INFO: renamed from: fpFetchDimOutside, reason: from getter */
    public final boolean getDimOutside() {
        return this.dimOutside;
    }

    public final void fpAssignOnRectChanged(kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.airplay.SafeAreaRect, kotlin.Unit> function1) {
        this.onRectChanged = function1;
    }

    public final kotlin.jvm.functions.Function1<com.shilapi.xcertplay.airplay.SafeAreaRect, kotlin.Unit> fpFetchOnRectChanged() {
        return this.onRectChanged;
    }

    public final void fpCommitPalette(com.shilapi.xcertplay.DiPlayPalette diPlayPalette) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(diPlayPalette, "palette");
        this.linePaint.setColor(diPlayPalette.fpFetchLayerAccent());
        this.borderPaint.setColor(diPlayPalette.fpFetchLayerMainCopy());
        this.borderPaint.setAlpha(com.shilapi.xcertplay.airplay.NtpClock.PT_REQUEST);
        this.textPaint.setColor(diPlayPalette.fpFetchLayerMainCopy());
        invalidate();
    }

    public final void setRect(com.shilapi.xcertplay.airplay.SafeAreaRect value, int sourceWidthPixels, int sourceHeightPixels) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        if (sourceWidthPixels <= 0 || sourceHeightPixels <= 0) {
            throw new java.lang.IllegalArgumentException("Source dimensions must be positive".toString());
        }
        this.sourceWidth = sourceWidthPixels;
        this.sourceHeight = sourceHeightPixels;
        this.sourceRect = value;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        this.rect = com.shilapi.xcertplay.airplay.AirPlaySafeArea.INSTANCE.fpOpScaleRect(value, this.sourceWidth, this.sourceHeight, getWidth(), getHeight());
        invalidate();
    }

    public final com.shilapi.xcertplay.airplay.SafeAreaRect fpActiveRectForOrigin() {
        com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect = this.sourceRect;
        if (safeAreaRect != null) {
            return safeAreaRect;
        }
        com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect2 = this.rect;
        if (safeAreaRect2 != null && this.sourceWidth > 0 && this.sourceHeight > 0 && getWidth() > 0 && getHeight() > 0) {
            return com.shilapi.xcertplay.airplay.AirPlaySafeArea.INSTANCE.fpOpScaleRect(safeAreaRect2, getWidth(), getHeight(), this.sourceWidth, this.sourceHeight);
        }
        return null;
    }

    @Override // android.view.View
    protected void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRectFpBoundTo;
        super.onSizeChanged(width, height, oldWidth, oldHeight);
        if (width <= 0 || height <= 0) {
            return;
        }
        com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRectM470default = this.sourceRect;
        if (safeAreaRectM470default == null) {
            safeAreaRectM470default = com.shilapi.xcertplay.airplay.AirPlaySafeArea.INSTANCE.m470default(width, height);
        }
        com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect = safeAreaRectM470default;
        if (this.sourceWidth > 0 && this.sourceHeight > 0) {
            safeAreaRectFpBoundTo = com.shilapi.xcertplay.airplay.AirPlaySafeArea.INSTANCE.fpOpScaleRect(safeAreaRect, this.sourceWidth, this.sourceHeight, width, height);
        } else {
            safeAreaRectFpBoundTo = safeAreaRect.fpBoundTo(width, height);
        }
        this.rect = safeAreaRectFpBoundTo;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect = this.rect;
        if (safeAreaRect == null) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float left = safeAreaRect.getLeft();
        float top = safeAreaRect.getTop();
        float right = safeAreaRect.getRight();
        float bottom = safeAreaRect.getBottom();
        if (this.dimOutside) {
            canvas.drawRect(0.0f, 0.0f, width, top, this.dimPaint);
            canvas.drawRect(0.0f, bottom, width, height, this.dimPaint);
            f4 = width;
            f3 = height;
            f2 = bottom;
            top = top;
            canvas.drawRect(0.0f, top, left, f2, this.dimPaint);
            f = right;
            canvas.drawRect(f, top, f4, f2, this.dimPaint);
        } else {
            f = right;
            f2 = bottom;
            f3 = height;
            f4 = width;
        }
        float f5 = f;
        canvas.drawRect(left, top, f5, f2, this.borderPaint);
        float f6 = top;
        float f7 = f2;
        float fMin = java.lang.Math.min(this.linePaint.getStrokeWidth() / 2.0f, java.lang.Math.min(f4 / 2.0f, f3 / 2.0f));
        float f8 = f4 - fMin;
        float f9 = f3;
        canvas.drawLine(kotlin.ranges.RangesKt.coerceIn(left, fMin, f8), 0.0f, kotlin.ranges.RangesKt.coerceIn(left, fMin, f8), f9, this.linePaint);
        canvas.drawLine(kotlin.ranges.RangesKt.coerceIn(f5, fMin, f8), 0.0f, kotlin.ranges.RangesKt.coerceIn(f5, fMin, f8), f9, this.linePaint);
        float f10 = f9 - fMin;
        float f11 = f4;
        canvas.drawLine(0.0f, kotlin.ranges.RangesKt.coerceIn(f6, fMin, f10), f11, kotlin.ranges.RangesKt.coerceIn(f6, fMin, f10), this.linePaint);
        canvas.drawLine(0.0f, kotlin.ranges.RangesKt.coerceIn(f7, fMin, f10), f11, kotlin.ranges.RangesKt.coerceIn(f7, fMin, f10), this.linePaint);
        com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRectFpActiveRectForOrigin = fpActiveRectForOrigin();
        if (safeAreaRectFpActiveRectForOrigin != null) {
            safeAreaRect = safeAreaRectFpActiveRectForOrigin;
        }
        java.lang.String str = "x=" + safeAreaRect.getLeft();
        float f12 = this.density;
        fpSketchCaption(canvas, str, (f12 * 8.0f) + left, (f12 * 20.0f) + f6);
        java.lang.String str2 = "x=" + safeAreaRect.getRight();
        float f13 = this.density;
        fpSketchCaption(canvas, str2, (f13 * 8.0f) + f5, f7 - (f13 * 8.0f));
        java.lang.String str3 = "y=" + safeAreaRect.getTop();
        float f14 = this.density;
        fpSketchCaption(canvas, str3, left + (f14 * 8.0f), f6 - (f14 * 8.0f));
        java.lang.String str4 = "y=" + safeAreaRect.getBottom();
        float f15 = this.density;
        fpSketchCaption(canvas, str4, f5 - (88.0f * f15), f7 + (f15 * 20.0f));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent event) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.airplay.SafeAreaRect, kotlin.Unit> function1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        if (!this.interactive) {
            return false;
        }
        com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect = this.rect;
        if (safeAreaRect == null) {
            return true;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.activeEdge = fpOpNearestEdge(event.getX(), event.getY(), safeAreaRect);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                com.shilapi.xcertplay.SafeAreaEditorView.Edge edge = this.activeEdge;
                if (edge == null) {
                    return true;
                }
                com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRectFpOpMoveEdge = fpOpMoveEdge(safeAreaRect, edge, event.getX(), event.getY());
                this.rect = safeAreaRectFpOpMoveEdge;
                if (this.sourceWidth > 0 && this.sourceHeight > 0 && getWidth() > 0 && getHeight() > 0) {
                    this.sourceRect = com.shilapi.xcertplay.airplay.AirPlaySafeArea.INSTANCE.fpOpScaleRect(safeAreaRectFpOpMoveEdge, getWidth(), getHeight(), this.sourceWidth, this.sourceHeight);
                }
                com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRectFpActiveRectForOrigin = fpActiveRectForOrigin();
                if (safeAreaRectFpActiveRectForOrigin != null && (function1 = this.onRectChanged) != null) {
                    function1.invoke(safeAreaRectFpActiveRectForOrigin);
                }
                invalidate();
                return true;
            }
            if (actionMasked != 3) {
                return super.onTouchEvent(event);
            }
        }
        this.activeEdge = null;
        performClick();
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return true;
    }

    private final com.shilapi.xcertplay.SafeAreaEditorView.Edge fpOpNearestEdge(float f, float f2, com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect) {
        java.lang.Object next;
        java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[]{kotlin.TuplesKt.to(com.shilapi.xcertplay.SafeAreaEditorView.Edge.LEFT, java.lang.Float.valueOf(java.lang.Math.abs(f - safeAreaRect.getLeft()))), kotlin.TuplesKt.to(com.shilapi.xcertplay.SafeAreaEditorView.Edge.RIGHT, java.lang.Float.valueOf(java.lang.Math.abs(f - safeAreaRect.getRight()))), kotlin.TuplesKt.to(com.shilapi.xcertplay.SafeAreaEditorView.Edge.TOP, java.lang.Float.valueOf(java.lang.Math.abs(f2 - safeAreaRect.getTop()))), kotlin.TuplesKt.to(com.shilapi.xcertplay.SafeAreaEditorView.Edge.BOTTOM, java.lang.Float.valueOf(java.lang.Math.abs(f2 - safeAreaRect.getBottom())))});
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : listListOf) {
            if (((java.lang.Number) ((kotlin.Pair) obj).getSecond()).floatValue() <= this.touchRadius) {
                arrayList.add(obj);
            }
        }
        java.util.Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float fFloatValue = ((java.lang.Number) ((kotlin.Pair) next).getSecond()).floatValue();
                do {
                    java.lang.Object next2 = it.next();
                    float fFloatValue2 = ((java.lang.Number) ((kotlin.Pair) next2).getSecond()).floatValue();
                    if (java.lang.Float.compare(fFloatValue, fFloatValue2) > 0) {
                        next = next2;
                        fFloatValue = fFloatValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        kotlin.Pair pair = (kotlin.Pair) next;
        if (pair != null) {
            return (com.shilapi.xcertplay.SafeAreaEditorView.Edge) pair.getFirst();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final com.shilapi.xcertplay.airplay.SafeAreaRect fpOpMoveEdge(com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect, com.shilapi.xcertplay.SafeAreaEditorView.Edge edge, float f, float f2) throws kotlin.NoWhenBranchMatchedException {
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn((int) f, 0, getWidth());
        int iCoerceIn2 = kotlin.ranges.RangesKt.coerceIn((int) f2, 0, getHeight());
        int i = com.shilapi.xcertplay.SafeAreaEditorView.WhenMappings.$EnumSwitchMapping$0[edge.ordinal()];
        if (i == 1) {
            return com.shilapi.xcertplay.airplay.SafeAreaRect.copy$default(safeAreaRect, kotlin.ranges.RangesKt.coerceIn(iCoerceIn, 0, safeAreaRect.getRight() - 1), 0, 0, 0, 14, null);
        }
        if (i == 2) {
            return com.shilapi.xcertplay.airplay.SafeAreaRect.copy$default(safeAreaRect, 0, kotlin.ranges.RangesKt.coerceIn(iCoerceIn2, 0, safeAreaRect.getBottom() - 1), 0, 0, 13, null);
        }
        if (i == 3) {
            return com.shilapi.xcertplay.airplay.SafeAreaRect.copy$default(safeAreaRect, 0, 0, kotlin.ranges.RangesKt.coerceIn(iCoerceIn, safeAreaRect.getLeft() + 1, getWidth()), 0, 11, null);
        }
        if (i != 4) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return com.shilapi.xcertplay.airplay.SafeAreaRect.copy$default(safeAreaRect, 0, 0, 0, kotlin.ranges.RangesKt.coerceIn(iCoerceIn2, safeAreaRect.getTop() + 1, getHeight()), 7, null);
    }

    private final void fpSketchCaption(android.graphics.Canvas canvas, java.lang.String str, float f, float f2) {
        float f3 = this.density * 4.0f;
        float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast((getWidth() - this.textPaint.measureText(str)) - (this.density * 4.0f), f3);
        float textSize = this.textPaint.getTextSize() + (this.density * 4.0f);
        canvas.drawText(str, kotlin.ranges.RangesKt.coerceIn(f, f3, fCoerceAtLeast), kotlin.ranges.RangesKt.coerceIn(f2, textSize, kotlin.ranges.RangesKt.coerceAtLeast(getHeight() - (this.density * 4.0f), textSize)), this.textPaint);
    }
}
