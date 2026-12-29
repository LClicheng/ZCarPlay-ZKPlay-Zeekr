package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WifiScanPauseSession.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiScanSwitchResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "reason", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "changedNothing", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getReason", "()Ljava/lang/String;", "getChangedNothing", "()Z", "DONE", "ALREADY_OFF", "ADB_OFF", "ADB_NOT_APPROVED", "ADB_PAIRING_ONLY", "UNSUPPORTED", "DENIED", "UNKNOWN", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum WifiScanSwitchResult {
    DONE("done", false),
    ALREADY_OFF("already-off", true),
    ADB_OFF("adb-off", true),
    ADB_NOT_APPROVED("adb-not-approved", true),
    ADB_PAIRING_ONLY("adb-pairing-only", true),
    UNSUPPORTED("unsupported-firmware", true),
    DENIED("denied", true),
    UNKNOWN("no-reply", false);

    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());
    private final boolean changedNothing;
    private final java.lang.String reason;

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.network.WifiScanSwitchResult> getEntries() {
        return $ENTRIES;
    }

    WifiScanSwitchResult(java.lang.String str, boolean z) {
        this.reason = str;
        this.changedNothing = z;
    }

    public final boolean getChangedNothing() {
        return this.changedNothing;
    }

    public final java.lang.String getReason() {
        return this.reason;
    }
}
