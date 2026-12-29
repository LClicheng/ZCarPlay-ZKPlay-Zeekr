package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: MfiAuthenticationClient.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cause", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Lcom/shilapi/xcertplay/mfi/Iap2MfiAuthenticationException;", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticationFailedException;", "Lcom/shilapi/xcertplay/mfi/MfiInvalidDataException;", "Lcom/shilapi/xcertplay/mfi/RemoteMfiException;", "Lcom/shilapi/xcertplay/mfi/RemoteMfiHttpException;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MfiException extends java.lang.Exception {
    public /* synthetic */ MfiException(java.lang.String str, java.lang.Throwable th, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    private MfiException(java.lang.String str, java.lang.Throwable th) {
        super(str, th);
    }

    public /* synthetic */ MfiException(java.lang.String str, java.lang.Throwable th, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th, null);
    }
}
