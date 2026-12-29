package com.shilapi.xcertplay.iap2.trace;

/* JADX INFO: compiled from: Iap2FrameFormatter.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/iap2/trace/Iap2TraceDirection;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "label", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "TX", "RX", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum Iap2TraceDirection {
    TX("TX"),
    RX("RX");

    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());
    private final java.lang.String label;

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.iap2.trace.Iap2TraceDirection> getEntries() {
        return $ENTRIES;
    }

    Iap2TraceDirection(java.lang.String str) {
        this.label = str;
    }

    public final java.lang.String getLabel() {
        return this.label;
    }
}
