package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: P2pOwnership.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/shilapi/xcertplay/network/P2pResetRequiredException;", "Ljava/io/IOException;", "<init>", "()V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class P2pResetRequiredException extends java.io.IOException {
    public P2pResetRequiredException() {
        super("An existing Wi-Fi Direct connection needs a reset");
    }
}
