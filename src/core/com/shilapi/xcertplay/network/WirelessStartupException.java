package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WirelessStartupPolicy.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/network/WirelessStartupException;", "Ljava/io/IOException;", "reason", "Lcom/shilapi/xcertplay/network/WirelessStartupFailure;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "knownCause", "Lcom/shilapi/xcertplay/orchestration/ConnectionFailureCause;", "<init>", "(Lcom/shilapi/xcertplay/network/WirelessStartupFailure;Ljava/lang/String;Lcom/shilapi/xcertplay/orchestration/ConnectionFailureCause;)V", "getReason", "()Lcom/shilapi/xcertplay/network/WirelessStartupFailure;", "getKnownCause", "()Lcom/shilapi/xcertplay/orchestration/ConnectionFailureCause;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WirelessStartupException extends java.io.IOException {
    private final com.shilapi.xcertplay.orchestration.ConnectionFailureCause knownCause;
    private final com.shilapi.xcertplay.network.WirelessStartupFailure reason;

    public /* synthetic */ WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure wirelessStartupFailure, java.lang.String str, com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCause, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(wirelessStartupFailure, str, (i & 4) != 0 ? null : connectionFailureCause);
    }

    public final com.shilapi.xcertplay.network.WirelessStartupFailure getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: fpFetchKnownCause, reason: from getter */
    public final com.shilapi.xcertplay.orchestration.ConnectionFailureCause getKnownCause() {
        return this.knownCause;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure wirelessStartupFailure, java.lang.String str, com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCause) {
        super(str);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wirelessStartupFailure, "reason");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
        this.reason = wirelessStartupFailure;
        this.knownCause = connectionFailureCause;
    }
}
