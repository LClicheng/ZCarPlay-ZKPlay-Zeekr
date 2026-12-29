package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LockdownPairRecord.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/transport/CertificateMaterial;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deviceCertificatePem", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hostPrivateKeyPem", "hostCertificatePem", "rootPrivateKeyPem", "rootCertificatePem", "<init>", "([B[B[B[B[B)V", "storedDeviceCertificatePem", "storedHostPrivateKeyPem", "storedHostCertificatePem", "storedRootPrivateKeyPem", "storedRootCertificatePem", "getDeviceCertificatePem", "()[B", "getHostPrivateKeyPem", "getHostCertificatePem", "getRootPrivateKeyPem", "getRootCertificatePem", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CertificateMaterial {
    private final byte[] storedDeviceCertificatePem;
    private final byte[] storedHostCertificatePem;
    private final byte[] storedHostPrivateKeyPem;
    private final byte[] storedRootCertificatePem;
    private final byte[] storedRootPrivateKeyPem;

    public CertificateMaterial(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "deviceCertificatePem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "hostPrivateKeyPem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr3, "hostCertificatePem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr4, "rootPrivateKeyPem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr5, "rootCertificatePem");
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        this.storedDeviceCertificatePem = bArrCopyOf;
        byte[] bArrCopyOf2 = java.util.Arrays.copyOf(bArr2, bArr2.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(...)");
        this.storedHostPrivateKeyPem = bArrCopyOf2;
        byte[] bArrCopyOf3 = java.util.Arrays.copyOf(bArr3, bArr3.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf3, "copyOf(...)");
        this.storedHostCertificatePem = bArrCopyOf3;
        byte[] bArrCopyOf4 = java.util.Arrays.copyOf(bArr4, bArr4.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf4, "copyOf(...)");
        this.storedRootPrivateKeyPem = bArrCopyOf4;
        byte[] bArrCopyOf5 = java.util.Arrays.copyOf(bArr5, bArr5.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf5, "copyOf(...)");
        this.storedRootCertificatePem = bArrCopyOf5;
    }

    public final byte[] fpFetchNodeCertificatePem() {
        byte[] bArr = this.storedDeviceCertificatePem;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final byte[] fpFetchPeerPrivateTokPem() {
        byte[] bArr = this.storedHostPrivateKeyPem;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final byte[] fpFetchPeerCertificatePem() {
        byte[] bArr = this.storedHostCertificatePem;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final byte[] fpFetchRootPrivateTokPem() {
        byte[] bArr = this.storedRootPrivateKeyPem;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final byte[] fpFetchRootCertificatePem() {
        byte[] bArr = this.storedRootCertificatePem;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }
}
