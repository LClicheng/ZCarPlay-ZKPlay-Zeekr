package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ClusterTurnCardView.kt */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u000bJ\u000e\u0010\"\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\tJ\b\u0010#\u001a\u00020\u001fH\u0002J\u0010\u0010$\u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010\u0007J\u0018\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000bH\u0014J\u0010\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+H\u0014J8\u0010,\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000bH\u0002J\u0010\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0002J\u0010\u00105\u001a\u0002022\u0006\u00106\u001a\u000202H\u0002J\u0016\u00107\u001a\b\u0012\u0004\u0012\u000204082\u0006\u0010%\u001a\u00020\u0007H\u0002J?\u00109\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010-\u001a\u0002022\u0006\u0010:\u001a\u0002022\u0006\u0010;\u001a\u0002022\b\u0010<\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010=J\u0010\u0010>\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u000bH\u0002J\u0010\u0010@\u001a\u0002042\u0006\u0010A\u001a\u00020\u000bH\u0002J\u0010\u0010B\u001a\u0002042\u0006\u0010%\u001a\u00020\u0007H\u0002J \u0010C\u001a\u0002042\u0006\u00103\u001a\u0002042\u0006\u0010D\u001a\u0002022\u0006\u0010E\u001a\u00020\u0011H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/shilapi/xcertplay/ClusterTurnCardView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "guidance", "Lcom/shilapi/xcertplay/hud/ClusterTurnGuidance;", "night", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "xPercent", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "yPercent", "sizePercent", "accent", "opacityPercent", "glassPaint", "Landroid/graphics/Paint;", "chipPaint", "strokePaint", "badgePaint", "badgeTextPaint", "distancePaint", "roadPaint", "infoPaint", "rect", "Landroid/graphics/RectF;", "glyph", "Landroid/graphics/drawable/Drawable;", "glyphTag", "setLayout", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "setOpacity", "percent", "setNightMode", "applyPalette", "setGuidance", "next", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawInfoStrip", "left", "belowTop", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, "cardHeight", "paintMeasure", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "text", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "dp", "value", "infoParts", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "drawGlyph", "top", "side", "exit", "(Landroid/graphics/Canvas;Lcom/shilapi/xcertplay/hud/ClusterTurnGuidance;FFFLjava/lang/Integer;)V", "glyphRes", "icon", "distanceLabel", "meters", "roadLabel", "ellipsize", "maxWidth", "paint", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterTurnCardView extends android.view.View {
    private final int accent;
    private final android.graphics.Paint badgePaint;
    private final android.graphics.Paint badgeTextPaint;
    private final android.graphics.Paint chipPaint;
    private final android.graphics.Paint distancePaint;
    private final android.graphics.Paint glassPaint;
    private android.graphics.drawable.Drawable glyph;
    private int glyphTag;
    private com.shilapi.xcertplay.hud.ClusterTurnGuidance guidance;
    private final android.graphics.Paint infoPaint;
    private boolean night;
    private int opacityPercent;
    private final android.graphics.RectF rect;
    private final android.graphics.Paint roadPaint;
    private int sizePercent;
    private final android.graphics.Paint strokePaint;
    private int xPercent;
    private int yPercent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClusterTurnCardView(android.content.Context context) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.xPercent = 76;
        this.yPercent = 30;
        this.sizePercent = 55;
        this.accent = android.graphics.Color.rgb(10, 132, 255);
        this.opacityPercent = 85;
        this.glassPaint = new android.graphics.Paint(1);
        this.chipPaint = new android.graphics.Paint(1);
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.STROKE);
        paint.setStrokeWidth(2.0f);
        this.strokePaint = paint;
        this.badgePaint = new android.graphics.Paint(1);
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setColor(-1);
        paint2.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint2.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 0));
        this.badgeTextPaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setColor(-1);
        paint3.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 0));
        this.distancePaint = paint3;
        android.graphics.Paint paint4 = new android.graphics.Paint(1);
        paint4.setColor(android.graphics.Color.argb(179, com.shilapi.xcertplay.MapEmbedService.MSG_ERROR, com.shilapi.xcertplay.MapEmbedService.MSG_ERROR, 204));
        paint4.setTypeface(android.graphics.Typeface.create("sans-serif", 0));
        this.roadPaint = paint4;
        android.graphics.Paint paint5 = new android.graphics.Paint(1);
        paint5.setColor(android.graphics.Color.argb(com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, 235, 235, 240));
        paint5.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 0));
        this.infoPaint = paint5;
        this.rect = new android.graphics.RectF();
        this.glyphTag = -1;
        fpCommitPalette();
    }

    public final void setLayout(int xPercent, int yPercent, int sizePercent) {
        this.xPercent = xPercent;
        this.yPercent = yPercent;
        this.sizePercent = sizePercent;
        invalidate();
    }

    public final void setOpacity(int percent) {
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn(percent, 20, 100);
        if (iCoerceIn == this.opacityPercent) {
            return;
        }
        this.opacityPercent = iCoerceIn;
        fpCommitPalette();
        invalidate();
    }

    public final void setNightMode(boolean night) {
        if (night == this.night) {
            return;
        }
        this.night = night;
        fpCommitPalette();
        invalidate();
    }

    private final void fpCommitPalette() {
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn((this.opacityPercent * 255) / 100, 51, 255);
        if (this.night) {
            this.glassPaint.setColor(android.graphics.Color.argb(iCoerceIn, 12, 14, 18));
            float f = iCoerceIn;
            this.chipPaint.setColor(android.graphics.Color.argb(kotlin.ranges.RangesKt.coerceAtLeast((int) (0.18f * f), 12), 255, 255, 255));
            this.strokePaint.setColor(android.graphics.Color.argb(kotlin.ranges.RangesKt.coerceAtLeast((int) (f * 0.16f), 10), 255, 255, 255));
            this.distancePaint.setColor(android.graphics.Color.argb(255, 240, 242, 246));
            this.roadPaint.setColor(android.graphics.Color.argb(179, 176, 182, 192));
            this.infoPaint.setColor(android.graphics.Color.argb(com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, 226, 228, 236));
            this.badgePaint.setColor(this.accent);
            return;
        }
        this.glassPaint.setColor(android.graphics.Color.argb(iCoerceIn, 28, 28, 30));
        float f2 = iCoerceIn;
        this.chipPaint.setColor(android.graphics.Color.argb(kotlin.ranges.RangesKt.coerceAtLeast((int) (0.18f * f2), 12), 255, 255, 255));
        this.strokePaint.setColor(android.graphics.Color.argb(kotlin.ranges.RangesKt.coerceAtLeast((int) (f2 * 0.15f), 10), 255, 255, 255));
        this.distancePaint.setColor(-1);
        this.roadPaint.setColor(android.graphics.Color.argb(179, com.shilapi.xcertplay.MapEmbedService.MSG_ERROR, com.shilapi.xcertplay.MapEmbedService.MSG_ERROR, 204));
        this.infoPaint.setColor(android.graphics.Color.argb(com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, 235, 235, 240));
        this.badgePaint.setColor(this.accent);
    }

    public final void setGuidance(com.shilapi.xcertplay.hud.ClusterTurnGuidance next) {
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.guidance, next)) {
            setVisibility(next != null ? 0 : 8);
            return;
        }
        this.guidance = next;
        setVisibility(next != null ? 0 : 8);
        bringToFront();
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(kotlin.ranges.RangesKt.coerceAtLeast(android.view.View.MeasureSpec.getSize(widthMeasureSpec), 1), kotlin.ranges.RangesKt.coerceAtLeast(android.view.View.MeasureSpec.getSize(heightMeasureSpec), 1));
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        com.shilapi.xcertplay.hud.ClusterTurnGuidance clusterTurnGuidance = this.guidance;
        if (clusterTurnGuidance == null) {
            return;
        }
        com.shilapi.xcertplay.airplay.ClusterTurnCardOverlay.CardRect cardRectCard = com.shilapi.xcertplay.airplay.ClusterTurnCardOverlay.INSTANCE.card(getWidth(), getHeight(), this.xPercent, this.yPercent, this.sizePercent);
        float height = cardRectCard.getHeight();
        float width = cardRectCard.getWidth();
        float f = height * 0.3f;
        this.rect.set(cardRectCard.getLeft(), cardRectCard.getTop(), cardRectCard.getLeft() + width, cardRectCard.getTop() + height);
        canvas.drawRoundRect(this.rect, f, f, this.glassPaint);
        canvas.drawRoundRect(this.rect, f, f, this.strokePaint);
        float f2 = height * 0.76f;
        float left = cardRectCard.getLeft() + (0.12f * height);
        float top = cardRectCard.getTop() + ((height - f2) / 2.0f);
        float f3 = left + f2;
        this.rect.set(left, top, f3, top + f2);
        float f4 = 0.26f * f2;
        canvas.drawRoundRect(this.rect, f4, f4, this.chipPaint);
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(clusterTurnGuidance.getRoundaboutExit());
        int iIntValue = numValueOf.intValue();
        if (1 > iIntValue || iIntValue >= 10) {
            numValueOf = null;
        }
        fpSketchGlyph(canvas, clusterTurnGuidance, left, top, f2, numValueOf);
        float f5 = f3 + (0.14f * height);
        float left2 = ((cardRectCard.getLeft() + width) - (0.1f * height)) - f5;
        if (left2 <= 0.0f) {
            return;
        }
        this.distancePaint.setTextSize(f);
        this.roadPaint.setTextSize(0.17f * height);
        canvas.drawText(fpOpEllipsize(fpDistanceCaption(clusterTurnGuidance.getDistanceMeters()), left2, this.distancePaint), f5, cardRectCard.getTop() + (0.44f * height), this.distancePaint);
        java.lang.String strFpRoadCaption = fpRoadCaption(clusterTurnGuidance);
        if (strFpRoadCaption.length() > 0) {
            canvas.drawText(fpOpEllipsize(strFpRoadCaption, left2, this.roadPaint), f5, cardRectCard.getTop() + (0.72f * height), this.roadPaint);
        }
        fpSketchMetaStrip(canvas, clusterTurnGuidance, cardRectCard.getLeft(), (int) (cardRectCard.getTop() + height), (int) width, (int) height);
    }

    private final void fpSketchMetaStrip(android.graphics.Canvas canvas, com.shilapi.xcertplay.hud.ClusterTurnGuidance clusterTurnGuidance, int i, int i2, int i3, int i4) {
        java.util.List<java.lang.String> listFpMetaParts = fpMetaParts(clusterTurnGuidance);
        if (listFpMetaParts.isEmpty()) {
            return;
        }
        float f = i4;
        float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(0.4f * f, 34.0f);
        float fCoerceAtMost = kotlin.ranges.RangesKt.coerceAtMost(i2 + (f * 0.05f), getHeight() - fCoerceAtLeast);
        this.infoPaint.setTextSize(0.42f * fCoerceAtLeast);
        java.lang.String strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(listFpMetaParts, "   ·   ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
        float fFpPaintGauge = fpPaintGauge(strJoinToString$default);
        int iCoerceAtMost = kotlin.ranges.RangesKt.coerceAtMost(java.lang.Math.max(i3, (int) ((0.9f * fCoerceAtLeast) + fFpPaintGauge)), getWidth() - ((int) (dp(8.0f) * 2)));
        float f2 = iCoerceAtMost;
        float f3 = f2 / 2.0f;
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn((int) ((i + (i3 / 2.0f)) - f3), 4, kotlin.ranges.RangesKt.coerceAtLeast((getWidth() - iCoerceAtMost) - 4, 4));
        float f4 = iCoerceIn;
        this.rect.set(f4, fCoerceAtMost, iCoerceIn + iCoerceAtMost, fCoerceAtMost + fCoerceAtLeast);
        float f5 = fCoerceAtLeast / 2.0f;
        canvas.drawRoundRect(this.rect, f5, f5, this.glassPaint);
        canvas.drawRoundRect(this.rect, f5, f5, this.strokePaint);
        float f6 = f2 - (0.6f * fCoerceAtLeast);
        if (fFpPaintGauge > f6) {
            strJoinToString$default = fpOpEllipsize(strJoinToString$default, f6, this.infoPaint);
        }
        canvas.drawText(strJoinToString$default, (f4 + f3) - (fpPaintGauge(strJoinToString$default) / 2.0f), fCoerceAtMost + (fCoerceAtLeast * 0.69f), this.infoPaint);
    }

    private final float fpPaintGauge(java.lang.String str) {
        return this.infoPaint.measureText(str);
    }

    private final float dp(float value) {
        return value * getResources().getDisplayMetrics().density;
    }

    private final java.util.List<java.lang.String> fpMetaParts(com.shilapi.xcertplay.hud.ClusterTurnGuidance clusterTurnGuidance) {
        java.lang.String string;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.Long lFpFetchArrivalEpochSeconds = clusterTurnGuidance.fpFetchArrivalEpochSeconds();
        if (lFpFetchArrivalEpochSeconds != null) {
            if (lFpFetchArrivalEpochSeconds.longValue() <= 0) {
                lFpFetchArrivalEpochSeconds = null;
            }
            if (lFpFetchArrivalEpochSeconds != null) {
                arrayList.add(getContext().getString(com.shilapi.xcertplay.host.R.string.turn_card_info_arrival, new java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(new java.util.Date(lFpFetchArrivalEpochSeconds.longValue() * 1000))));
            }
        }
        java.lang.Long remainingSeconds = clusterTurnGuidance.getRemainingSeconds();
        if (remainingSeconds != null) {
            if (remainingSeconds.longValue() <= 0) {
                remainingSeconds = null;
            }
            if (remainingSeconds != null) {
                long jLongValue = remainingSeconds.longValue();
                long j = 3600;
                long j2 = jLongValue / j;
                long j3 = (jLongValue % j) / ((long) 60);
                java.util.ArrayList arrayList2 = arrayList;
                if (j2 > 0) {
                    string = getContext().getString(com.shilapi.xcertplay.host.R.string.turn_card_info_duration_hm, java.lang.Integer.valueOf((int) j2), java.lang.Integer.valueOf((int) j3));
                } else {
                    string = getContext().getString(com.shilapi.xcertplay.host.R.string.turn_card_info_duration_m, java.lang.Integer.valueOf((int) j3));
                }
                arrayList2.add(string);
            }
        }
        java.lang.Long remainingMeters = clusterTurnGuidance.getRemainingMeters();
        if (remainingMeters != null) {
            java.lang.Long l = remainingMeters.longValue() > 0 ? remainingMeters : null;
            if (l != null) {
                arrayList.add(getContext().getString(com.shilapi.xcertplay.host.R.string.turn_card_info_km, java.lang.Double.valueOf(l.longValue() / 1000.0d)));
            }
        }
        return arrayList;
    }

    private final void fpSketchGlyph(android.graphics.Canvas canvas, com.shilapi.xcertplay.hud.ClusterTurnGuidance clusterTurnGuidance, float f, float f2, float f3, java.lang.Integer num) {
        android.graphics.drawable.Drawable drawableMutate;
        if (clusterTurnGuidance.getIcon() == 0) {
            return;
        }
        int iFpOpGlyphRes = fpOpGlyphRes(clusterTurnGuidance.getIcon());
        if (iFpOpGlyphRes != this.glyphTag) {
            android.graphics.drawable.Drawable drawable = androidx.core.content.ContextCompat.getDrawable(getContext(), iFpOpGlyphRes);
            if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
                drawableMutate = null;
            } else {
                drawableMutate.setTint(this.accent);
            }
            this.glyph = drawableMutate;
            this.glyphTag = iFpOpGlyphRes;
        }
        float f4 = 0.1f * f3;
        android.graphics.drawable.Drawable drawable2 = this.glyph;
        if (drawable2 != null) {
            drawable2.setBounds((int) (f + f4), (int) (f2 + f4), (int) ((f + f3) - f4), (int) ((f2 + f3) - f4));
        }
        android.graphics.drawable.Drawable drawable3 = this.glyph;
        if (drawable3 != null) {
            drawable3.draw(canvas);
        }
        if (num != null) {
            float f5 = 0.42f * f3;
            float f6 = f5 / 2.0f;
            float f7 = (f + f3) - f6;
            float f8 = (f2 + f3) - f6;
            canvas.drawCircle(f7, f8, f6, this.badgePaint);
            this.badgeTextPaint.setTextSize(f5 * 0.62f);
            canvas.drawText(num.toString(), f7, f8 - ((this.badgeTextPaint.descent() + this.badgeTextPaint.ascent()) / 2.0f), this.badgeTextPaint);
        }
    }

    private final int fpOpGlyphRes(int i) {
        switch (i) {
            case 2:
                return com.shilapi.xcertplay.host.R.drawable.ic_turn_card_turn_left;
            case 3:
                return com.shilapi.xcertplay.host.R.drawable.ic_turn_card_turn_right;
            case 4:
                return com.shilapi.xcertplay.host.R.drawable.ic_turn_card_turn_slight_left;
            case 5:
                return com.shilapi.xcertplay.host.R.drawable.ic_turn_card_turn_slight_right;
            case 6:
                return com.shilapi.xcertplay.host.R.drawable.ic_turn_card_turn_sharp_left;
            case 7:
                return com.shilapi.xcertplay.host.R.drawable.ic_turn_card_turn_sharp_right;
            case 8:
                return com.shilapi.xcertplay.host.R.drawable.ic_turn_card_u_turn_left;
            case com.shilapi.xcertplay.transport.NcmTrafficCounter.IPV4_PROTOCOL_OFFSET /* 9 */:
            case 10:
            case 13:
            case 14:
            case 16:
            default:
                return com.shilapi.xcertplay.host.R.drawable.ic_turn_card_straight;
            case 11:
            case 12:
            case 17:
            case 18:
                return com.shilapi.xcertplay.host.R.drawable.ic_turn_card_roundabout_right;
            case 15:
                return com.shilapi.xcertplay.host.R.drawable.ic_turn_card_sports_score;
            case 19:
                return com.shilapi.xcertplay.host.R.drawable.ic_turn_card_u_turn_right;
        }
    }

    private final java.lang.String fpDistanceCaption(int i) {
        if (i <= 20) {
            java.lang.String string = getContext().getString(com.shilapi.xcertplay.host.R.string.turn_card_now);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i < 1000) {
            java.lang.String string2 = getContext().getString(com.shilapi.xcertplay.host.R.string.turn_card_distance_m, java.lang.Integer.valueOf(i));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        java.lang.String string3 = getContext().getString(com.shilapi.xcertplay.host.R.string.turn_card_distance_km, java.lang.Float.valueOf((i / 100) / 10.0f));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    private final java.lang.String fpRoadCaption(com.shilapi.xcertplay.hud.ClusterTurnGuidance clusterTurnGuidance) {
        int roundaboutExit = clusterTurnGuidance.getRoundaboutExit();
        if (1 <= roundaboutExit && roundaboutExit < 10) {
            java.lang.String string = getContext().getString(com.shilapi.xcertplay.host.R.string.turn_card_exit, java.lang.Integer.valueOf(clusterTurnGuidance.getRoundaboutExit()));
            kotlin.jvm.internal.Intrinsics.checkNotNull(string);
            return string;
        }
        return clusterTurnGuidance.getRoad();
    }

    private final java.lang.String fpOpEllipsize(java.lang.String str, float f, android.graphics.Paint paint) {
        if (paint.measureText(str) <= f) {
            return str;
        }
        int length = str.length();
        while (length > 0) {
            if (paint.measureText(kotlin.text.StringsKt.take(str, length) + "…") <= f) {
                break;
            }
            length--;
        }
        if (length == 0) {
            return "…";
        }
        return kotlin.text.StringsKt.take(str, length) + "…";
    }
}
