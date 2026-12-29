package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: MfiAuthenticationClient.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/mfi/BaaCertificatePair;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "leaf", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "intermediate", "<init>", "([B[B)V", "getLeaf", "()[B", "getIntermediate", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BaaCertificatePair {
    private final byte[] intermediate;
    private final byte[] leaf;

    public BaaCertificatePair(byte[] bArr, byte[] bArr2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "leaf");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "intermediate");
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        this.leaf = bArrCopyOf;
        byte[] bArrCopyOf2 = java.util.Arrays.copyOf(bArr2, bArr2.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(...)");
        this.intermediate = bArrCopyOf2;
        if (bArrCopyOf.length == 0) {
            throw new java.lang.IllegalArgumentException("BAA leaf certificate must not be empty".toString());
        }
        if (bArrCopyOf2.length == 0) {
            throw new java.lang.IllegalArgumentException("BAA intermediate certificate must not be empty".toString());
        }
    }

    public final byte[] getLeaf() {
        return this.leaf;
    }

    /* JADX INFO: renamed from: fpFetchIntermediate, reason: from getter */
    public final byte[] getIntermediate() {
        return this.intermediate;
    }
}
