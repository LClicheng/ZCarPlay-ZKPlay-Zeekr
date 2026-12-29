package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LinuxI2cTransport.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/transport/LinuxI2cNativeException;", "Ljava/io/IOException;", "errnoCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ILjava/lang/String;)V", "getErrnoCode", "()I", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LinuxI2cNativeException extends java.io.IOException {
    private final int errnoCode;

    /* JADX INFO: renamed from: fpFetchErrnoCode, reason: from getter */
    public final int getErrnoCode() {
        return this.errnoCode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinuxI2cNativeException(int i, java.lang.String str) {
        super(str);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
        this.errnoCode = i;
    }
}
