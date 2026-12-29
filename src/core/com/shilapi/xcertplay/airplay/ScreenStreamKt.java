package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: ScreenStream.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0002H\u0002\u001a\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0004H\u0002\u001a\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0004H\u0002¨\u0006\u000b"}, d2 = {"hexPrefix", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "length", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "startsWithStartCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readU32Be", "source", "offset", "readU32Le", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ScreenStreamKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String fpOpHexPrefix(byte[] bArr, int i) {
        return kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.ArraysKt.take(bArr, i), com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.ScreenStreamKt$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.airplay.ScreenStreamKt.hexPrefix$lambda$0(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence hexPrefix$lambda$0(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fpStartsWithLaunchCode(byte[] bArr) {
        return bArr.length >= 4 && bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int fpScanU32Be(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int fpScanU32Le(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }
}
