package com.shilapi.xcertplay;

/* JADX INFO: compiled from: IphoneCornerMask.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/IphoneCornerMask;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "blackPixels", "Landroid/graphics/Bitmap;", "size", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "displayWidth", "<init>", "(Landroid/graphics/Bitmap;II)V", "getBlackPixels", "()Landroid/graphics/Bitmap;", "getSize", "()I", "getDisplayWidth", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IphoneCornerMask {
    public static final int MAX_PNG_BYTES = 524288;
    public static final int MAX_SIDE = 512;
    private final android.graphics.Bitmap blackPixels;
    private final int displayWidth;
    private final int size;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.IphoneCornerMask.Companion INSTANCE = new com.shilapi.xcertplay.IphoneCornerMask.Companion(null);
    private static final byte[] PNG_MAGIC = {-119, 80, 78, 71, 13, 10, 26, 10};

    public /* synthetic */ IphoneCornerMask(android.graphics.Bitmap bitmap, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(bitmap, i, i2);
    }

    private IphoneCornerMask(android.graphics.Bitmap bitmap, int i, int i2) {
        this.blackPixels = bitmap;
        this.size = i;
        this.displayWidth = i2;
    }

    /* JADX INFO: renamed from: fpFetchBlackPixels, reason: from getter */
    public final android.graphics.Bitmap getBlackPixels() {
        return this.blackPixels;
    }

    public final int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: fpFetchPanelSpan, reason: from getter */
    public final int getDisplayWidth() {
        return this.displayWidth;
    }

    /* JADX INFO: compiled from: IphoneCornerMask.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/IphoneCornerMask$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PNG_MAGIC", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_PNG_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_SIDE", "decode", "Lcom/shilapi/xcertplay/IphoneCornerMask;", "png", "displayWidth", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.IphoneCornerMask decode(byte[] png, int displayWidth) {
            int length;
            android.graphics.Bitmap bitmapDecodeByteArray;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(png, "png");
            kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
            if (64 <= displayWidth && displayWidth < 8193 && 45 <= (length = png.length) && length < 524289) {
                java.lang.Iterable indices = kotlin.collections.ArraysKt.getIndices(com.shilapi.xcertplay.IphoneCornerMask.PNG_MAGIC);
                if (!(indices instanceof java.util.Collection) || !((java.util.Collection) indices).isEmpty()) {
                    kotlin.collections.IntIterator it = indices.iterator();
                    while (it.hasNext()) {
                        int iNextInt = it.nextInt();
                        if (png[iNextInt] != com.shilapi.xcertplay.IphoneCornerMask.PNG_MAGIC[iNextInt]) {
                            return null;
                        }
                    }
                }
                android.graphics.BitmapFactory.Options options = new android.graphics.BitmapFactory.Options();
                boolean z = true;
                options.inJustDecodeBounds = true;
                android.graphics.BitmapFactory.decodeByteArray(png, 0, png.length, options);
                int i = options.outWidth;
                if (2 > i || i >= 513 || options.outHeight != options.outWidth || (bitmapDecodeByteArray = android.graphics.BitmapFactory.decodeByteArray(png, 0, png.length)) == null) {
                    return null;
                }
                try {
                    int width = bitmapDecodeByteArray.getWidth();
                    if (bitmapDecodeByteArray.getHeight() == width && width >= 2 && width <= 512) {
                        int i2 = width * width;
                        int[] iArr = new int[i2];
                        bitmapDecodeByteArray.getPixels(iArr, 0, width, 0, 0, width, width);
                        for (int i3 = 0; i3 < i2; i3++) {
                            int i4 = iArr[i3];
                            if (android.graphics.Color.red(i4) != android.graphics.Color.green(i4) || android.graphics.Color.red(i4) != android.graphics.Color.blue(i4)) {
                                return null;
                            }
                        }
                        int iRed = android.graphics.Color.red(iArr[0]);
                        int i5 = width - 1;
                        int iRed2 = android.graphics.Color.red(iArr[i5]);
                        int iRed3 = android.graphics.Color.red(iArr[i5 * width]);
                        int iRed4 = android.graphics.Color.red(iArr[i2 - 1]);
                        boolean z2 = java.lang.Math.min(iRed2, iRed4) < java.lang.Math.min(iRed, iRed3);
                        if (java.lang.Math.min(iRed3, iRed4) >= java.lang.Math.min(iRed, iRed2)) {
                            z = false;
                        }
                        int[] iArr2 = new int[i2];
                        for (int i6 = 0; i6 < width; i6++) {
                            for (int i7 = 0; i7 < width; i7++) {
                                iArr2[(i6 * width) + i7] = android.graphics.Color.argb(255 - android.graphics.Color.red(iArr[((z ? i5 - i6 : i6) * width) + (z2 ? i5 - i7 : i7)]), 0, 0, 0);
                            }
                        }
                        android.graphics.Bitmap bitmapCreateBitmap = android.graphics.Bitmap.createBitmap(iArr2, width, width, android.graphics.Bitmap.Config.ARGB_8888);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                        return new com.shilapi.xcertplay.IphoneCornerMask(bitmapCreateBitmap, width, displayWidth, defaultConstructorMarker);
                    }
                    return null;
                } finally {
                    bitmapDecodeByteArray.recycle();
                }
            }
            return null;
        }
    }
}
