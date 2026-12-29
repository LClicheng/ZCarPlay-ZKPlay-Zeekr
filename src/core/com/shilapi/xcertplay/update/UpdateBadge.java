package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateViews.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0004H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0004H\u0016J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\tH\u0016J\u0012\u0010\u001c\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\tH\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/shilapi/xcertplay/update/UpdateBadge;", "Landroid/graphics/drawable/Drawable;", "Landroid/view/View$OnAttachStateChangeListener;", "anchor", "Landroid/view/View;", "amberDot", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "count", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "density", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ink", "Landroid/graphics/Paint;", "update", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "layout", "Landroid/view/View$OnLayoutChangeListener;", "onViewAttachedToWindow", "v", "onViewDetachedFromWindow", "draw", "canvas", "Landroid/graphics/Canvas;", "setAlpha", "alpha", "setColorFilter", "filter", "Landroid/graphics/ColorFilter;", "getOpacity", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateBadge extends android.graphics.drawable.Drawable implements android.view.View.OnAttachStateChangeListener {
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> amberDot;
    private final android.view.View anchor;
    private final kotlin.jvm.functions.Function0<java.lang.Integer> count;
    private final float density;
    private final android.graphics.Paint ink;
    private final android.view.View.OnLayoutChangeListener layout;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> update;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    @kotlin.Deprecated(message = "Deprecated in Android")
    public int getOpacity() {
        return -3;
    }

    public /* synthetic */ UpdateBadge(android.view.View view, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function0 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(view, (i & 2) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.update.UpdateBadge$$ExternalSyntheticLambda2
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.update.UpdateBadge._init_$lambda$0());
            }
        } : function0, function1);
    }

    public UpdateBadge(android.view.View view, kotlin.jvm.functions.Function0<java.lang.Boolean> function0, kotlin.jvm.functions.Function0<java.lang.Integer> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "anchor");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "amberDot");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "count");
        this.anchor = view;
        this.amberDot = function0;
        this.count = function1;
        float f = view.getResources().getDisplayMetrics().density;
        this.density = f;
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        paint.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint.setTextSize(f * 11.0f);
        this.ink = paint;
        this.update = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.update.UpdateBadge$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.update.UpdateBadge.update$lambda$2(this.f$0);
            }
        };
        this.layout = new android.view.View.OnLayoutChangeListener() { // from class: com.shilapi.xcertplay.update.UpdateBadge$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(android.view.View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                com.shilapi.xcertplay.update.UpdateBadge.layout$lambda$3(this.f$0, view2, i, i2, i3, i4, i5, i6, i7, i8);
            }
        };
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            onViewAttachedToWindow(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit update$lambda$2(com.shilapi.xcertplay.update.UpdateBadge updateBadge) {
        updateBadge.invalidateSelf();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void layout$lambda$3(com.shilapi.xcertplay.update.UpdateBadge updateBadge, android.view.View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        updateBadge.setBounds(0, 0, view.getWidth(), view.getHeight());
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(android.view.View v) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v, "v");
        setBounds(0, 0, v.getWidth(), v.getHeight());
        v.addOnLayoutChangeListener(this.layout);
        v.getOverlay().add(this);
        com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.listen(this.update);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(android.view.View v) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v, "v");
        com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.remove(this.update);
        v.removeOnLayoutChangeListener(this.layout);
        v.getOverlay().remove(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iIntValue = ((java.lang.Number) this.count.invoke()).intValue();
        boolean z = iIntValue == 0 && ((java.lang.Boolean) this.amberDot.invoke()).booleanValue();
        if (iIntValue != 0 || z) {
            float f = iIntValue <= 0 ? 4.5f : 8.0f;
            float f2 = this.density;
            float f3 = f * f2;
            float f4 = iIntValue > 9 ? f2 * 21.0f : 2 * f3;
            float width = this.anchor.getLayoutDirection() == 1 ? 0.0f : this.anchor.getWidth() - f4;
            float height = this.anchor.getHeight();
            float f5 = this.density;
            float f6 = height > ((float) 48) * f5 ? 6 * f5 : 0.0f;
            this.ink.setColor(z ? -1730008 : -3261377);
            float f7 = 2;
            float f8 = width;
            canvas.drawRoundRect(f8, f6, width + f4, f6 + (f7 * f3), f3, f3, this.ink);
            if (iIntValue > 0) {
                this.ink.setColor(-1);
                canvas.drawText(iIntValue > 9 ? "9+" : java.lang.String.valueOf(iIntValue), f8 + (f4 / f7), (f6 + f3) - ((this.ink.ascent() + this.ink.descent()) / f7), this.ink);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.ink.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(android.graphics.ColorFilter filter) {
        this.ink.setColorFilter(filter);
    }
}
