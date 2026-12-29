package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WirelessStartupPolicy.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/network/WirelessStartupPolicy;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "HOTSPOT_READY_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "INTERFACE_POLL_MILLIS", "STABLE_SAMPLES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "FIRST_TCP_MILLIS", "MAX_STARTUP_RETRIES", "STABLE_SESSION_MILLIS", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WirelessStartupPolicy {
    public static final long FIRST_TCP_MILLIS = 30000;
    public static final long HOTSPOT_READY_MILLIS = 15000;
    public static final com.shilapi.xcertplay.network.WirelessStartupPolicy INSTANCE = new com.shilapi.xcertplay.network.WirelessStartupPolicy();
    public static final long INTERFACE_POLL_MILLIS = 250;
    public static final int MAX_STARTUP_RETRIES = 5;
    public static final int STABLE_SAMPLES = 3;
    public static final long STABLE_SESSION_MILLIS = 60000;

    private WirelessStartupPolicy() {
    }
}
