package com.shilapi.xcertplay.backup;

/* JADX INFO: compiled from: SettingsQrCode.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/backup/SettingsQrCode;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "encode", "Landroid/graphics/Bitmap;", "content", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sizePx", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SettingsQrCode {
    public static final com.shilapi.xcertplay.backup.SettingsQrCode INSTANCE = new com.shilapi.xcertplay.backup.SettingsQrCode();

    private SettingsQrCode() {
    }

    public final android.graphics.Bitmap encode(java.lang.String content, int sizePx) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
        com.google.zxing.common.BitMatrix bitMatrixEncode = new com.google.zxing.qrcode.QRCodeWriter().encode(content, com.google.zxing.BarcodeFormat.QR_CODE, sizePx, sizePx, kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to(com.google.zxing.EncodeHintType.MARGIN, 2)));
        float f = sizePx;
        float f2 = f / 10.0f;
        float f3 = f / 2.0f;
        float f4 = f3 - f2;
        int[] iArr = new int[sizePx * sizePx];
        for (int i = 0; i < sizePx; i++) {
            for (int i2 = 0; i2 < sizePx; i2++) {
                if (bitMatrixEncode.get(i2, i)) {
                    iArr[(i * sizePx) + i2] = -16777216;
                } else {
                    float fAbs = java.lang.Math.abs((i2 + 0.5f) - f3) - f4;
                    float fAbs2 = java.lang.Math.abs((i + 0.5f) - f3) - f4;
                    float fMax = java.lang.Math.max(fAbs, 0.0f);
                    float fMax2 = java.lang.Math.max(fAbs2, 0.0f);
                    iArr[(i * sizePx) + i2] = (((int) (kotlin.ranges.RangesKt.coerceIn(0.5f - ((((float) java.lang.Math.sqrt((fMax * fMax) + (fMax2 * fMax2))) + java.lang.Math.min(java.lang.Math.max(fAbs, fAbs2), 0.0f)) - f2), 0.0f, 1.0f) * 255.0f)) << 24) | 16777215;
                }
            }
        }
        android.graphics.Bitmap bitmapCreateBitmap = android.graphics.Bitmap.createBitmap(iArr, sizePx, sizePx, android.graphics.Bitmap.Config.ARGB_8888);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }
}
