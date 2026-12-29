package com.shilapi.xcertplay;

/* JADX INFO: compiled from: HomeCardTransport.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/HomeCardTransport;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "wired", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sessionRunning", "wirelessSelected", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HomeCardTransport {
    public static final com.shilapi.xcertplay.HomeCardTransport INSTANCE = new com.shilapi.xcertplay.HomeCardTransport();

    public final boolean wired(boolean sessionRunning, boolean wirelessSelected) {
        return sessionRunning && !wirelessSelected;
    }

    private HomeCardTransport() {
    }
}
