package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: P2pStartupRecovery.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/network/P2pConfigBuildCompatibilityFailure;", "Ljava/io/IOException;", "cause", "Ljava/lang/NoSuchMethodError;", "<init>", "(Ljava/lang/NoSuchMethodError;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class P2pConfigBuildCompatibilityFailure extends java.io.IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P2pConfigBuildCompatibilityFailure(java.lang.NoSuchMethodError noSuchMethodError) {
        super("Wi-Fi P2P custom configuration unavailable on this Android 10 framework", noSuchMethodError);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(noSuchMethodError, "cause");
    }
}
