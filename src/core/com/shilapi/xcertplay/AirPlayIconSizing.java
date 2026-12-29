package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AirPlayIconSizing.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/AirPlayIconSizing;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_PIXELS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fit", "Lkotlin/Pair;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "encoded", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayIconSizing {
    public static final com.shilapi.xcertplay.AirPlayIconSizing INSTANCE = new com.shilapi.xcertplay.AirPlayIconSizing();
    public static final int MAX_PIXELS = 192;

    private AirPlayIconSizing() {
    }

    public final kotlin.Pair<java.lang.Integer, byte[]> fit(byte[] encoded) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(encoded, "encoded");
        android.graphics.BitmapFactory.Options options = new android.graphics.BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        android.graphics.BitmapFactory.decodeByteArray(encoded, 0, encoded.length, options);
        int i = options.outWidth;
        if (i <= 0 || i != options.outHeight) {
            return null;
        }
        if (i <= 192) {
            return kotlin.TuplesKt.to(java.lang.Integer.valueOf(i), encoded);
        }
        int i2 = 1;
        while (true) {
            int i3 = i2 * 2;
            if (i / i3 < 192) {
                break;
            }
            i2 = i3;
        }
        int length = encoded.length;
        android.graphics.BitmapFactory.Options options2 = new android.graphics.BitmapFactory.Options();
        options2.inSampleSize = i2;
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        android.graphics.Bitmap bitmapDecodeByteArray = android.graphics.BitmapFactory.decodeByteArray(encoded, 0, length, options2);
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        android.graphics.Bitmap bitmapCreateScaledBitmap = android.graphics.Bitmap.createScaledBitmap(bitmapDecodeByteArray, 192, 192, true);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
            bitmapDecodeByteArray.recycle();
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            java.io.ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
            byte[] byteArray = !bitmapCreateScaledBitmap.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2) ? null : byteArrayOutputStream2.toByteArray();
            kotlin.io.CloseableKt.closeFinally(byteArrayOutputStream, (java.lang.Throwable) null);
            bitmapCreateScaledBitmap.recycle();
            if (byteArray != null) {
                return kotlin.TuplesKt.to(192, byteArray);
            }
            return null;
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }
}
