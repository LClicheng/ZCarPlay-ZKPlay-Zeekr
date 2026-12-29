package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: Iap2MfiAuthenticationClient.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/mfi/Iap2MfiAuthenticationException;", "Lcom/shilapi/xcertplay/mfi/MfiException;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cause", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2MfiAuthenticationException extends com.shilapi.xcertplay.mfi.MfiException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Iap2MfiAuthenticationException(java.lang.String str, java.lang.Throwable th) {
        super(str, th, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
    }

    public /* synthetic */ Iap2MfiAuthenticationException(java.lang.String str, java.lang.Throwable th, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th);
    }
}
