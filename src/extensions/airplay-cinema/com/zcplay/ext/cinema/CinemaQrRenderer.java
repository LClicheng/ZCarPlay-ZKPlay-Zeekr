package com.zcplay.ext.cinema;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaUiViews.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\u0010\u0018\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004JB\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142$\u0010\u0016\u001a \u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100\u0017H\u0086\bø\u0001\u0000R \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0018"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaQrRenderer;", "", "encode", "Lkotlin/Function1;", "", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "rendered", "value", "modules", "getModules", "()[[Z", "[[Z", "update", "", "url", "draw", "width", "", "height", "rect", "Lkotlin/Function4;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaQrRenderer {
    private final Function1<String, boolean[][]> encode;
    private boolean[][] modules;
    private String rendered;

    /* JADX WARN: Illegal instructions before constructor call */
    public CinemaQrRenderer() {
        Function1 function1 = null;
        this(function1, 1, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CinemaQrRenderer(Function1<? super String, boolean[][]> function1) {
        Intrinsics.checkNotNullParameter(function1, "encode");
        this.encode = function1;
        this.rendered = "";
    }

    public /* synthetic */ CinemaQrRenderer(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function1() { // from class: com.zcplay.ext.cinema.CinemaQrRenderer$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return CinemaQrRenderer._init_$lambda$0((String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean[][] _init_$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "content");
        BitMatrix bitMatrixEncode = new QRCodeWriter().encode(str, BarcodeFormat.QR_CODE, 1, 1, MapsKt.mapOf(TuplesKt.to(EncodeHintType.MARGIN, 0)));
        int width = bitMatrixEncode.getWidth();
        boolean[][] zArr = new boolean[width][];
        for (int i = 0; i < width; i++) {
            int height = bitMatrixEncode.getHeight();
            boolean[] zArr2 = new boolean[height];
            for (int i2 = 0; i2 < height; i2++) {
                zArr2[i2] = bitMatrixEncode.get((bitMatrixEncode.getWidth() - 1) - i, i2);
            }
            zArr[i] = zArr2;
        }
        return zArr;
    }

    /* JADX INFO: renamed from: fpFetchModules, reason: from getter */
    public final boolean[][] getModules() {
        return this.modules;
    }

    public final void update(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!Intrinsics.areEqual(url, this.rendered) || this.modules == null) {
            this.rendered = "";
            this.modules = null;
            if (StringsKt.isBlank(url)) {
                return;
            }
            boolean[][] zArr = (boolean[][]) this.encode.invoke(url);
            boolean[][] zArr2 = zArr;
            if (!(zArr2.length == 0)) {
                for (boolean[] zArr3 : zArr2) {
                    if (zArr3.length == zArr2.length) {
                    }
                }
                for (boolean[] zArr4 : zArr2) {
                    for (boolean z : zArr4) {
                        if (z) {
                            this.modules = zArr;
                            this.rendered = url;
                            return;
                        }
                    }
                }
            }
            throw new IllegalStateException("Check failed.");
        }
    }

    public final void draw(int width, int height, Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> rect) {
        int iMin;
        boolean[][] zArr;
        int length;
        Intrinsics.checkNotNullParameter(rect, "rect");
        boolean[][] modules = getModules();
        if (modules != null && (iMin = Math.min(width, height)) >= (length = (zArr = modules).length)) {
            int i = (width - iMin) / 2;
            int i2 = (height - iMin) / 2;
            int i3 = length / 2;
            int length2 = zArr.length;
            int i4 = 0;
            while (i4 < length2) {
                boolean[] zArr2 = modules[i4];
                int i5 = (((i4 * iMin) + i3) / length) + i2;
                i4++;
                int i6 = (((i4 * iMin) + i3) / length) + i2;
                int i7 = 0;
                while (i7 < zArr2.length) {
                    if (zArr2[i7]) {
                        int i8 = i7;
                        while (i8 < zArr2.length && zArr2[i8]) {
                            i8++;
                        }
                        rect.invoke(Integer.valueOf((((i7 * iMin) + i3) / length) + i), Integer.valueOf(i5), Integer.valueOf(i + (((i8 * iMin) + i3) / length)), Integer.valueOf(i6));
                        i7 = i8;
                        modules = modules;
                    } else {
                        i7++;
                    }
                }
            }
        }
    }
}
