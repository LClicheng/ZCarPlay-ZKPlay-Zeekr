package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2IdentificationClient.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2IdentificationException;", "Ljava/io/IOException;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "Rejected", "UnexpectedMessage", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationException$Rejected;", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationException$UnexpectedMessage;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Iap2IdentificationException extends java.io.IOException {
    public /* synthetic */ Iap2IdentificationException(java.lang.String str, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: compiled from: Iap2IdentificationClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2IdentificationException$Rejected;", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationException;", "parameterIds", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "unsupportedMessagesSent", "Lcom/shilapi/xcertplay/transport/Iap2RejectedMessageList;", "unsupportedMessagesReceived", "<init>", "(Ljava/util/Set;Lcom/shilapi/xcertplay/transport/Iap2RejectedMessageList;Lcom/shilapi/xcertplay/transport/Iap2RejectedMessageList;)V", "getUnsupportedMessagesSent", "()Lcom/shilapi/xcertplay/transport/Iap2RejectedMessageList;", "getUnsupportedMessagesReceived", "getParameterIds", "()Ljava/util/Set;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Rejected extends com.shilapi.xcertplay.transport.Iap2IdentificationException {
        private final java.util.Set<java.lang.Integer> parameterIds;
        private final com.shilapi.xcertplay.transport.Iap2RejectedMessageList unsupportedMessagesReceived;
        private final com.shilapi.xcertplay.transport.Iap2RejectedMessageList unsupportedMessagesSent;

        public /* synthetic */ Rejected(java.util.Set set, com.shilapi.xcertplay.transport.Iap2RejectedMessageList iap2RejectedMessageList, com.shilapi.xcertplay.transport.Iap2RejectedMessageList iap2RejectedMessageList2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(set, (i & 2) != 0 ? null : iap2RejectedMessageList, (i & 4) != 0 ? null : iap2RejectedMessageList2);
        }

        /* JADX INFO: renamed from: fpFetchUnsupportedMessagesSent, reason: from getter */
        public final com.shilapi.xcertplay.transport.Iap2RejectedMessageList getUnsupportedMessagesSent() {
            return this.unsupportedMessagesSent;
        }

        /* JADX INFO: renamed from: fpFetchUnsupportedMessagesReceived, reason: from getter */
        public final com.shilapi.xcertplay.transport.Iap2RejectedMessageList getUnsupportedMessagesReceived() {
            return this.unsupportedMessagesReceived;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Rejected(java.util.Set<java.lang.Integer> set, com.shilapi.xcertplay.transport.Iap2RejectedMessageList iap2RejectedMessageList, com.shilapi.xcertplay.transport.Iap2RejectedMessageList iap2RejectedMessageList2) {
            java.lang.String strDiagnostic$shared;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(set, "parameterIds");
            java.util.Set<java.lang.Integer> set2 = set;
            java.lang.String strFpOpHexadecimalIds = com.shilapi.xcertplay.transport.Iap2IdentificationClientKt.fpOpHexadecimalIds(kotlin.collections.CollectionsKt.sorted(set2));
            java.lang.String str = "absent";
            java.lang.String strDiagnostic$shared2 = (iap2RejectedMessageList == null || (strDiagnostic$shared2 = iap2RejectedMessageList.diagnostic$shared()) == null) ? "absent" : strDiagnostic$shared2;
            if (iap2RejectedMessageList2 != null && (strDiagnostic$shared = iap2RejectedMessageList2.diagnostic$shared()) != null) {
                str = strDiagnostic$shared;
            }
            super("iAP2 identification rejected before MFi authentication; parameters " + strFpOpHexadecimalIds + "; unsupported messages sent=" + strDiagnostic$shared2 + " received=" + str, null);
            this.unsupportedMessagesSent = iap2RejectedMessageList;
            this.unsupportedMessagesReceived = iap2RejectedMessageList2;
            this.parameterIds = kotlin.collections.CollectionsKt.toSet(set2);
        }

        public final java.util.Set<java.lang.Integer> fpFetchParameterIds() {
            return this.parameterIds;
        }
    }

    private Iap2IdentificationException(java.lang.String str) {
        super(str);
    }

    /* JADX INFO: compiled from: Iap2IdentificationClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2IdentificationException$UnexpectedMessage;", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationException;", "messageId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(I)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UnexpectedMessage extends com.shilapi.xcertplay.transport.Iap2IdentificationException {
        /* JADX WARN: Illegal instructions before constructor call */
        public UnexpectedMessage(int i) {
            java.lang.String string = java.lang.Integer.toString(i, kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            super("Unexpected iAP2 identification message 0x" + kotlin.text.StringsKt.padStart(string, 4, '0'), null);
        }
    }
}
