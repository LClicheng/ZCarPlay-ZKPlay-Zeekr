package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: ArtworkPalette.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/media/ArtworkPalette;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "dominantRgb", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pixels", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([I)Ljava/lang/Integer;", "hue", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "r", "g", "b", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ArtworkPalette {
    public static final com.shilapi.xcertplay.media.ArtworkPalette INSTANCE = new com.shilapi.xcertplay.media.ArtworkPalette();

    private ArtworkPalette() {
    }

    public final java.lang.Integer fpOpDominantRgb(int[] iArr) {
        java.lang.Object next;
        int[] iArr2 = iArr;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iArr2, "pixels");
        double[] dArr = new double[24];
        double[] dArr2 = new double[24];
        double[] dArr3 = new double[24];
        double[] dArr4 = new double[24];
        int length = iArr2.length;
        int i = 0;
        while (true) {
            double d = 0.0d;
            if (i >= length) {
                break;
            }
            int i2 = iArr2[i];
            if ((i2 >>> 24) >= 128) {
                int i3 = (i2 >>> 16) & 255;
                int i4 = (i2 >>> 8) & 255;
                int i5 = i2 & 255;
                int iMax = java.lang.Math.max(i3, java.lang.Math.max(i4, i5));
                int iMin = java.lang.Math.min(i3, java.lang.Math.min(i4, i5));
                if (iMax != 0) {
                    d = ((double) (iMax - iMin)) / ((double) iMax);
                }
                if (iMax >= 32 && d >= 0.2d && iMin <= 230) {
                    dArr4 = dArr4;
                    int iCoerceIn = kotlin.ranges.RangesKt.coerceIn((int) (fpOpHue(i3, i4, i5) / ((double) 15)), 0, 23);
                    double d2 = (d * ((double) iMax)) / 255.0d;
                    dArr[iCoerceIn] = dArr[iCoerceIn] + d2;
                    dArr2[iCoerceIn] = dArr2[iCoerceIn] + (((double) i3) * d2);
                    dArr3[iCoerceIn] = dArr3[iCoerceIn] + (((double) i4) * d2);
                    dArr4[iCoerceIn] = dArr4[iCoerceIn] + (((double) i5) * d2);
                }
                i++;
                iArr2 = iArr;
                dArr4 = dArr4;
            } else {
                i = i;
            }
            i++;
            iArr2 = iArr;
            dArr4 = dArr4;
        }
        double[] dArr5 = dArr4;
        java.util.Iterator it = kotlin.collections.ArraysKt.getIndices(dArr).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                double d3 = dArr[((java.lang.Number) next).intValue()];
                do {
                    java.lang.Object next2 = it.next();
                    double d4 = dArr[((java.lang.Number) next2).intValue()];
                    if (java.lang.Double.compare(d3, d4) < 0) {
                        next = next2;
                        d3 = d4;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        java.lang.Integer num = (java.lang.Integer) next;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        double d5 = dArr[iIntValue];
        if (d5 == 0.0d) {
            return null;
        }
        return java.lang.Integer.valueOf(((int) (dArr5[iIntValue] / d5)) | (((int) (dArr2[iIntValue] / d5)) << 16) | com.shilapi.xcertplay.MapTuning.NIGHT_MASK | (((int) (dArr3[iIntValue] / d5)) << 8));
    }

    private final double fpOpHue(int i, int i2, int i3) {
        double d;
        int i4;
        double d2;
        int iMax = java.lang.Math.max(i, java.lang.Math.max(i2, i3));
        int iMin = iMax - java.lang.Math.min(i, java.lang.Math.min(i2, i3));
        if (iMin == 0) {
            return 0.0d;
        }
        if (iMax == i) {
            d2 = ((double) (i2 - i3)) / ((double) iMin);
        } else {
            if (iMax == i2) {
                d = ((double) (i3 - i)) / ((double) iMin);
                i4 = 2;
            } else {
                d = ((double) (i - i2)) / ((double) iMin);
                i4 = 4;
            }
            d2 = d + ((double) i4);
        }
        double d3 = 360;
        return (((d2 * ((double) 60)) % d3) + d3) % d3;
    }
}
