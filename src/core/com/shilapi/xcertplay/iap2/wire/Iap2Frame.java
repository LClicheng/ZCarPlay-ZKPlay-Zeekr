package com.shilapi.xcertplay.iap2.wire;

/* JADX INFO: compiled from: Iap2Wire.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\n\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u0005J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "messageId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "payload", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(I[B)V", "getMessageId", "()I", "body", "getPayload", "()[B", "Lcom/shilapi/xcertplay/iap2/wire/Iap2ParameterList;", "encodedFrame", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2Frame {
    private final byte[] body;
    private final int messageId;

    public Iap2Frame(int i, byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "payload");
        if (i < 0 || i >= 65536) {
            throw new java.lang.IllegalArgumentException("CSM message id must fit in u16".toString());
        }
        if (bArr.length > 65529) {
            throw new java.lang.IllegalArgumentException("CSM payload exceeds 65529 bytes".toString());
        }
        this.messageId = i;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        this.body = bArrCopyOf;
    }

    public final int getMessageId() {
        return this.messageId;
    }

    public final byte[] getPayload() {
        byte[] bArr = this.body;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2ParameterList body() {
        return com.shilapi.xcertplay.iap2.wire.Iap2ParameterList.INSTANCE.parse(this.body);
    }

    public final byte[] fpEncodedSlice() {
        return com.shilapi.xcertplay.iap2.wire.Iap2CsmFramer.INSTANCE.fpPackSlice(this.messageId, this.body);
    }

    public boolean equals(java.lang.Object other) {
        if (!(other instanceof com.shilapi.xcertplay.iap2.wire.Iap2Frame)) {
            return false;
        }
        com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame = (com.shilapi.xcertplay.iap2.wire.Iap2Frame) other;
        return this.messageId == iap2Frame.messageId && java.util.Arrays.equals(this.body, iap2Frame.body);
    }

    public int hashCode() {
        return (this.messageId * 31) + java.util.Arrays.hashCode(this.body);
    }

    public java.lang.String toString() {
        java.lang.String string = java.lang.Integer.toString(this.messageId, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return "Iap2Frame(messageId=0x" + kotlin.text.StringsKt.padStart(string, 4, '0') + ", payload=" + this.body.length + " bytes)";
    }
}
