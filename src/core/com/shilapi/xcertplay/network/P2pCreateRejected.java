package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: P2pStartupRecovery.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/network/P2pCreateRejected;", "Ljava/io/IOException;", "reason", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "replyMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ILjava/lang/String;Ljava/lang/Long;)V", "getReason", "()I", "getReplyMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class P2pCreateRejected extends java.io.IOException {
    private final int reason;
    private final java.lang.Long replyMillis;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P2pCreateRejected(int i, java.lang.String str, java.lang.Long l) {
        super(str);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
        this.reason = i;
        this.replyMillis = l;
    }

    public /* synthetic */ P2pCreateRejected(int i, java.lang.String str, java.lang.Long l, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? null : l);
    }

    /* JADX INFO: renamed from: fpFetchReplyMs, reason: from getter */
    public final java.lang.Long getReplyMillis() {
        return this.replyMillis;
    }

    public final int getReason() {
        return this.reason;
    }
}
