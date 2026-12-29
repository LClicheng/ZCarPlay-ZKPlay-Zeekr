package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: RemoteMfiAuthenticationClient.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/mfi/RemoteMfiHttpException;", "Lcom/shilapi/xcertplay/mfi/MfiException;", "statusCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "detail", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ILjava/lang/String;)V", "getStatusCode", "()I", "getDetail", "()Ljava/lang/String;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RemoteMfiHttpException extends com.shilapi.xcertplay.mfi.MfiException {
    private final java.lang.String detail;
    private final int statusCode;

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final java.lang.String getDetail() {
        return this.detail;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteMfiHttpException(int i, java.lang.String str) {
        super("Remote MFI request failed with HTTP " + i + ": " + str, null, 2, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "detail");
        this.statusCode = i;
        this.detail = str;
    }
}
