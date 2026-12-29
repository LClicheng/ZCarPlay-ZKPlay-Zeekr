package com.shilapi.xcertplay.hotspot;

/* JADX INFO: compiled from: HotspotQrImageDecoder.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\rJ \u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\"\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J%\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/hotspot/HotspotQrImageDecoder;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_IMAGE_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_DECODE_DIMENSION", "HINTS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/google/zxing/DecodeHintType;", "decodeCredentials", "Lcom/shilapi/xcertplay/network/CarHotspotSavedCredentials;", "imageBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "decodeQrText", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "decodePixels", "pixels", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "decodeSingleOrientation", "trySource", "source", "Lcom/google/zxing/LuminanceSource;", "rotate90Clockwise", "rotate90Clockwise$common", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotQrImageDecoder {
    private static final int MAX_DECODE_DIMENSION = 1600;
    public static final int MAX_IMAGE_BYTES = 10485760;
    public static final com.shilapi.xcertplay.hotspot.HotspotQrImageDecoder INSTANCE = new com.shilapi.xcertplay.hotspot.HotspotQrImageDecoder();
    private static final java.util.Map<com.google.zxing.DecodeHintType, java.lang.Object> HINTS = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to(com.google.zxing.DecodeHintType.TRY_HARDER, true), kotlin.TuplesKt.to(com.google.zxing.DecodeHintType.POSSIBLE_FORMATS, kotlin.collections.CollectionsKt.listOf(com.google.zxing.BarcodeFormat.QR_CODE)), kotlin.TuplesKt.to(com.google.zxing.DecodeHintType.CHARACTER_SET, "UTF-8")});

    private HotspotQrImageDecoder() {
    }

    public final com.shilapi.xcertplay.network.CarHotspotSavedCredentials decodeCredentials(byte[] imageBytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(imageBytes, "imageBytes");
        java.lang.String strFpUnpackQrCopy = fpUnpackQrCopy(imageBytes);
        if (strFpUnpackQrCopy == null) {
            return null;
        }
        return com.shilapi.xcertplay.hotspot.WifiQrParser.INSTANCE.parse(strFpUnpackQrCopy);
    }

    public final java.lang.String fpUnpackQrCopy(byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "imageBytes");
        if (bArr.length == 0 || bArr.length > 10485760) {
            return null;
        }
        android.graphics.BitmapFactory.Options options = new android.graphics.BitmapFactory.Options();
        int i = 1;
        options.inJustDecodeBounds = true;
        android.graphics.BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        if (i2 <= 0 || i3 <= 0) {
            return null;
        }
        while (java.lang.Math.max(i2 / i, i3 / i) > 1600) {
            i *= 2;
        }
        android.graphics.BitmapFactory.Options options2 = new android.graphics.BitmapFactory.Options();
        options2.inSampleSize = i;
        options2.inPreferredConfig = android.graphics.Bitmap.Config.ARGB_8888;
        android.graphics.Bitmap bitmapDecodeByteArray = android.graphics.BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options2);
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        try {
            int width = bitmapDecodeByteArray.getWidth();
            int height = bitmapDecodeByteArray.getHeight();
            if (width > 0 && height > 0) {
                int[] iArr = new int[width * height];
                bitmapDecodeByteArray.getPixels(iArr, 0, width, 0, 0, width, height);
                return fpUnpackPixels(iArr, width, height);
            }
            return null;
        } finally {
            bitmapDecodeByteArray.recycle();
        }
    }

    public final java.lang.String fpUnpackPixels(int[] iArr, int i, int i2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iArr, "pixels");
        if (i > 8 && i2 > 8 && iArr.length >= i * i2) {
            for (int i3 = 0; i3 < 4; i3++) {
                java.lang.String strFpUnpackSingleOrientation = fpUnpackSingleOrientation(iArr, i, i2);
                if (strFpUnpackSingleOrientation != null) {
                    return strFpUnpackSingleOrientation;
                }
                if (i3 < 3) {
                    iArr = rotate90Clockwise$common(iArr, i, i2);
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                }
            }
        }
        return null;
    }

    private final java.lang.String fpUnpackSingleOrientation(int[] iArr, int i, int i2) {
        com.google.zxing.RGBLuminanceSource rGBLuminanceSource = new com.google.zxing.RGBLuminanceSource(i, i2, iArr);
        java.lang.String strFpAttemptOrigin = fpAttemptOrigin((com.google.zxing.LuminanceSource) rGBLuminanceSource);
        if (strFpAttemptOrigin != null) {
            return strFpAttemptOrigin;
        }
        float[] fArr = {0.65f, 0.42f};
        for (int i3 = 0; i3 < 2; i3++) {
            float f = fArr[i3];
            int i4 = (int) (i * f);
            int i5 = (int) (i2 * f);
            if (i4 >= 48 && i5 >= 48 && rGBLuminanceSource.isCropSupported()) {
                com.google.zxing.LuminanceSource luminanceSourceCrop = rGBLuminanceSource.crop((i - i4) / 2, (i2 - i5) / 2, i4, i5);
                kotlin.jvm.internal.Intrinsics.checkNotNull(luminanceSourceCrop);
                java.lang.String strFpAttemptOrigin2 = fpAttemptOrigin(luminanceSourceCrop);
                if (strFpAttemptOrigin2 != null) {
                    return strFpAttemptOrigin2;
                }
            }
        }
        return null;
    }

    private final java.lang.String fpAttemptOrigin(com.google.zxing.LuminanceSource luminanceSource) {
        com.google.zxing.qrcode.QRCodeReader qRCodeReader = new com.google.zxing.qrcode.QRCodeReader();
        java.util.Iterator it = kotlin.collections.CollectionsKt.listOf(new com.google.zxing.BinaryBitmap[]{new com.google.zxing.BinaryBitmap(new com.google.zxing.common.HybridBinarizer(luminanceSource)), new com.google.zxing.BinaryBitmap(new com.google.zxing.common.GlobalHistogramBinarizer(luminanceSource)), new com.google.zxing.BinaryBitmap(new com.google.zxing.common.HybridBinarizer(luminanceSource.invert())), new com.google.zxing.BinaryBitmap(new com.google.zxing.common.GlobalHistogramBinarizer(luminanceSource.invert()))}).iterator();
        while (true) {
            if (!it.hasNext()) {
                return null;
            }
            try {
                com.google.zxing.Result resultDecode = qRCodeReader.decode((com.google.zxing.BinaryBitmap) it.next(), HINTS);
                java.lang.String text = resultDecode != null ? resultDecode.getText() : null;
                java.lang.String str = text;
                if (str != null && !kotlin.text.StringsKt.isBlank(str)) {
                    qRCodeReader.reset();
                    return text;
                }
                qRCodeReader.reset();
            } catch (java.lang.Throwable unused) {
            }
        }
    }

    public final int[] rotate90Clockwise$common(int[] pixels, int width, int height) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pixels, "pixels");
        int[] iArr = new int[width * height];
        for (int i = 0; i < height; i++) {
            int i2 = i * width;
            int i3 = (height - 1) - i;
            for (int i4 = 0; i4 < width; i4++) {
                iArr[(i4 * height) + i3] = pixels[i2 + i4];
            }
        }
        return iArr;
    }
}
