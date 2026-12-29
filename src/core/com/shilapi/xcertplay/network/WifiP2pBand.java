package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WifiP2pChannels.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiP2pBand;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "label", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frequenciesMHz", "Lkotlin/ranges/IntRange;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/ranges/IntRange;)V", "getLabel", "()Ljava/lang/String;", "getFrequenciesMHz", "()Lkotlin/ranges/IntRange;", "TWO_GHZ", "FIVE_GHZ", "contains", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frequencyMHz", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/lang/Integer;)Z", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum WifiP2pBand {
    TWO_GHZ("2.4 GHz", new kotlin.ranges.IntRange(2412, 2484)),
    FIVE_GHZ("5 GHz", new kotlin.ranges.IntRange(5150, 5895));

    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());
    private final kotlin.ranges.IntRange frequenciesMHz;
    private final java.lang.String label;

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.network.WifiP2pBand> getEntries() {
        return $ENTRIES;
    }

    WifiP2pBand(java.lang.String str, kotlin.ranges.IntRange intRange) {
        this.label = str;
        this.frequenciesMHz = intRange;
    }

    public final kotlin.ranges.IntRange getFrequenciesMHz() {
        return this.frequenciesMHz;
    }

    public final java.lang.String getLabel() {
        return this.label;
    }

    public final boolean contains(java.lang.Integer frequencyMHz) {
        return frequencyMHz != null && this.frequenciesMHz.contains(frequencyMHz.intValue());
    }
}
