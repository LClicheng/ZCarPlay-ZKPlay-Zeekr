package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SettingsContact.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0012\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/ContactIcon;", "Landroid/graphics/drawable/Drawable;", "shape", "Landroid/graphics/Path;", "tint", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "size", "<init>", "(Landroid/graphics/Path;II)V", "pen", "Landroid/graphics/Paint;", "draw", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "canvas", "Landroid/graphics/Canvas;", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class ContactIcon extends android.graphics.drawable.Drawable {
    private final android.graphics.Paint pen;
    private final android.graphics.Path shape;

    @Override // android.graphics.drawable.Drawable
    @kotlin.Deprecated(message = "Deprecated in Android")
    public int getOpacity() {
        return -3;
    }

    public ContactIcon(android.graphics.Path path, int i, int i2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(path, "shape");
        this.shape = path;
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setColor(i);
        paint.setStyle(android.graphics.Paint.Style.STROKE);
        paint.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint.setStrokeJoin(android.graphics.Paint.Join.ROUND);
        paint.setStrokeWidth(1.8f);
        this.pen = paint;
        setBounds(0, 0, i2, i2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iSave = canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        canvas.scale(getBounds().width() / 24.0f, getBounds().height() / 24.0f);
        canvas.drawPath(this.shape, this.pen);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.pen.setAlpha(alpha);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        this.pen.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
