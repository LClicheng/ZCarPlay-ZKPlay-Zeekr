package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: MfiRuntime.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/MfiSession;", "Ljava/io/Closeable;", "client", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "closeable", "<init>", "(Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;Ljava/io/Closeable;)V", "getClient", "()Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "close", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MfiSession implements java.io.Closeable {
    private final com.shilapi.xcertplay.mfi.MfiAuthenticator client;
    private final java.io.Closeable closeable;

    public MfiSession(com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator, java.io.Closeable closeable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mfiAuthenticator, "client");
        this.client = mfiAuthenticator;
        this.closeable = closeable;
    }

    public final com.shilapi.xcertplay.mfi.MfiAuthenticator getClient() {
        return this.client;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        java.io.Closeable closeable = this.closeable;
        if (closeable != null) {
            closeable.close();
        }
    }
}
