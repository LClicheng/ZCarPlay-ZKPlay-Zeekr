package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: Bytes.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0003\"\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0004\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0006H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0006*\u00020\u0001H\u0000¨\u0006\b"}, d2 = {"concatBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "arrays", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([[B)[B", "asciiBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toHexString", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BytesKt {
    public static final byte[] fpOpConcatBytes(byte[]... bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "arrays");
        byte[][] bArr2 = bArr;
        int length = 0;
        for (byte[] bArr3 : bArr2) {
            length += bArr3.length;
        }
        byte[] bArr4 = new byte[length];
        int length2 = bArr2.length;
        int length3 = 0;
        for (int i = 0; i < length2; i++) {
            byte[] bArr5 = bArr[i];
            kotlin.collections.ArraysKt.copyInto$default(bArr5, bArr4, length3, 0, 0, 12, (java.lang.Object) null);
            length3 += bArr5.length;
        }
        return bArr4;
    }

    public static final byte[] fpOpAsciiBytes(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(kotlin.text.Charsets.US_ASCII);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public static final java.lang.String toHexString(byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "<this>");
        char[] cArr = new char[bArr.length * 2];
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            cArr[i2] = "0123456789abcdef".charAt((b & 255) >>> 4);
            cArr[i2 + 1] = "0123456789abcdef".charAt(b & 15);
        }
        return new java.lang.String(cArr);
    }
}
