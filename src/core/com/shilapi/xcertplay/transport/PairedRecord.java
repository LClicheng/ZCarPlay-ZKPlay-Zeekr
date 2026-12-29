package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LockdownPairingClient.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/transport/PairedRecord;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pairRecord", "Lcom/shilapi/xcertplay/transport/LockdownPairRecord;", "escrowBag", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/transport/LockdownPairRecord;[B)V", "getPairRecord", "()Lcom/shilapi/xcertplay/transport/LockdownPairRecord;", "storedEscrowBag", "getEscrowBag", "()[B", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PairedRecord {
    private final com.shilapi.xcertplay.transport.LockdownPairRecord pairRecord;
    private final byte[] storedEscrowBag;

    public PairedRecord(com.shilapi.xcertplay.transport.LockdownPairRecord lockdownPairRecord, byte[] bArr) {
        byte[] bArrCopyOf;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lockdownPairRecord, "pairRecord");
        this.pairRecord = lockdownPairRecord;
        if (bArr != null) {
            bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        } else {
            bArrCopyOf = null;
        }
        this.storedEscrowBag = bArrCopyOf;
    }

    /* JADX INFO: renamed from: fpFetchPairCapture, reason: from getter */
    public final com.shilapi.xcertplay.transport.LockdownPairRecord getPairRecord() {
        return this.pairRecord;
    }

    public final byte[] fpFetchEscrowBag() {
        byte[] bArr = this.storedEscrowBag;
        if (bArr == null) {
            return null;
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public java.lang.String toString() {
        return "PairedRecord(redacted)";
    }
}
