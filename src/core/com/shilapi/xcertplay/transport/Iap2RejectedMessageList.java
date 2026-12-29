package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2IdentificationClient.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0013HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006 "}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2RejectedMessageList;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "messageIds", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "payloadCount", "emptyPayloadCount", "malformedPayloadCount", "omittedMessageCount", "<init>", "(Ljava/util/List;IIII)V", "getMessageIds", "()Ljava/util/List;", "getPayloadCount", "()I", "getEmptyPayloadCount", "getMalformedPayloadCount", "getOmittedMessageCount", "diagnostic", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "diagnostic$shared", "component1", "component2", "component3", "component4", "component5", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Iap2RejectedMessageList {
    private final int emptyPayloadCount;
    private final int malformedPayloadCount;
    private final java.util.List<java.lang.Integer> messageIds;
    private final int omittedMessageCount;
    private final int payloadCount;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2RejectedMessageList copy$default(com.shilapi.xcertplay.transport.Iap2RejectedMessageList iap2RejectedMessageList, java.util.List list, int i, int i2, int i3, int i4, int i5, java.lang.Object obj) {
        if ((i5 & 1) != 0) {
            list = iap2RejectedMessageList.messageIds;
        }
        if ((i5 & 2) != 0) {
            i = iap2RejectedMessageList.payloadCount;
        }
        if ((i5 & 4) != 0) {
            i2 = iap2RejectedMessageList.emptyPayloadCount;
        }
        if ((i5 & 8) != 0) {
            i3 = iap2RejectedMessageList.malformedPayloadCount;
        }
        if ((i5 & 16) != 0) {
            i4 = iap2RejectedMessageList.omittedMessageCount;
        }
        int i6 = i4;
        int i7 = i2;
        return iap2RejectedMessageList.copy(list, i, i7, i3, i6);
    }

    public final java.util.List<java.lang.Integer> component1() {
        return this.messageIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPayloadCount() {
        return this.payloadCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getEmptyPayloadCount() {
        return this.emptyPayloadCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMalformedPayloadCount() {
        return this.malformedPayloadCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getOmittedMessageCount() {
        return this.omittedMessageCount;
    }

    public final com.shilapi.xcertplay.transport.Iap2RejectedMessageList copy(java.util.List<java.lang.Integer> messageIds, int payloadCount, int emptyPayloadCount, int malformedPayloadCount, int omittedMessageCount) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(messageIds, "messageIds");
        return new com.shilapi.xcertplay.transport.Iap2RejectedMessageList(messageIds, payloadCount, emptyPayloadCount, malformedPayloadCount, omittedMessageCount);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.transport.Iap2RejectedMessageList)) {
            return false;
        }
        com.shilapi.xcertplay.transport.Iap2RejectedMessageList iap2RejectedMessageList = (com.shilapi.xcertplay.transport.Iap2RejectedMessageList) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.messageIds, iap2RejectedMessageList.messageIds) && this.payloadCount == iap2RejectedMessageList.payloadCount && this.emptyPayloadCount == iap2RejectedMessageList.emptyPayloadCount && this.malformedPayloadCount == iap2RejectedMessageList.malformedPayloadCount && this.omittedMessageCount == iap2RejectedMessageList.omittedMessageCount;
    }

    public int hashCode() {
        return (((((((this.messageIds.hashCode() * 31) + java.lang.Integer.hashCode(this.payloadCount)) * 31) + java.lang.Integer.hashCode(this.emptyPayloadCount)) * 31) + java.lang.Integer.hashCode(this.malformedPayloadCount)) * 31) + java.lang.Integer.hashCode(this.omittedMessageCount);
    }

    public java.lang.String toString() {
        return "Iap2RejectedMessageList(messageIds=" + this.messageIds + ", payloadCount=" + this.payloadCount + ", emptyPayloadCount=" + this.emptyPayloadCount + ", malformedPayloadCount=" + this.malformedPayloadCount + ", omittedMessageCount=" + this.omittedMessageCount + ")";
    }

    public Iap2RejectedMessageList(java.util.List<java.lang.Integer> list, int i, int i2, int i3, int i4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "messageIds");
        this.messageIds = list;
        this.payloadCount = i;
        this.emptyPayloadCount = i2;
        this.malformedPayloadCount = i3;
        this.omittedMessageCount = i4;
    }

    public final java.util.List<java.lang.Integer> fpFetchPacketIds() {
        return this.messageIds;
    }

    public final int fpFetchPayloadTally() {
        return this.payloadCount;
    }

    public final int fpFetchEmptyPayloadTally() {
        return this.emptyPayloadCount;
    }

    public final int fpFetchMalformedPayloadTally() {
        return this.malformedPayloadCount;
    }

    public final int fpFetchOmittedPacketTally() {
        return this.omittedMessageCount;
    }

    public final java.lang.String diagnostic$shared() {
        java.lang.String strFpOpHexadecimalIds = com.shilapi.xcertplay.transport.Iap2IdentificationClientKt.fpOpHexadecimalIds(this.messageIds);
        int i = this.payloadCount;
        return strFpOpHexadecimalIds + " payloads=" + i + " empty=" + this.emptyPayloadCount + " malformed=" + this.malformedPayloadCount + " duplicateParameters=" + (i > 1) + " duplicateRetainedIds=" + (this.messageIds.size() != kotlin.collections.CollectionsKt.toSet(this.messageIds).size()) + " omitted=" + this.omittedMessageCount;
    }
}
