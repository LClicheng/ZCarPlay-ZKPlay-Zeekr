package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: ConnectionFailureCause.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/ConnectionFailureException;", "Ljava/io/IOException;", "reason", "Lcom/shilapi/xcertplay/orchestration/ConnectionFailureCause;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cause", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/orchestration/ConnectionFailureCause;Ljava/lang/String;Ljava/lang/Throwable;)V", "getReason", "()Lcom/shilapi/xcertplay/orchestration/ConnectionFailureCause;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ConnectionFailureException extends java.io.IOException {
    private final com.shilapi.xcertplay.orchestration.ConnectionFailureCause reason;

    public /* synthetic */ ConnectionFailureException(com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCause, java.lang.String str, java.lang.Throwable th, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(connectionFailureCause, str, (i & 4) != 0 ? null : th);
    }

    public final com.shilapi.xcertplay.orchestration.ConnectionFailureCause getReason() {
        return this.reason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectionFailureException(com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCause, java.lang.String str, java.lang.Throwable th) {
        super(str, th);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connectionFailureCause, "reason");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
        this.reason = connectionFailureCause;
    }
}
