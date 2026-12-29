package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: MfiAuthenticationClient.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiAuthenticationFailedException;", "Lcom/shilapi/xcertplay/mfi/MfiException;", "errorCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cause", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/Integer;Ljava/lang/Throwable;)V", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MfiAuthenticationFailedException extends com.shilapi.xcertplay.mfi.MfiException {
    private final java.lang.Integer errorCode;

    public /* synthetic */ MfiAuthenticationFailedException(java.lang.Integer num, java.lang.Throwable th, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(num, (i & 2) != 0 ? null : th);
    }

    public final java.lang.Integer getErrorCode() {
        return this.errorCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MfiAuthenticationFailedException(java.lang.Integer num, java.lang.Throwable th) {
        java.lang.String str;
        if (num == null) {
            str = "MFi authentication failed (error code unavailable)";
        } else {
            java.lang.String string = java.lang.Integer.toString(num.intValue(), kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str = "MFi authentication failed with error 0x" + string;
        }
        super(str, th, null);
        this.errorCode = num;
    }
}
