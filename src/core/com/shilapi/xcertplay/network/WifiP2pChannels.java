package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WifiP2pChannels.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0010\u001a\u00020\u0005J\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiP2pChannels;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "AUTO", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "AUTO_5_GHZ", "AUTO_2_4_GHZ", "bandChoices", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getBandChoices", "()Ljava/util/List;", "channels", "getChannels", "isValid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "channel", "band", "Lcom/shilapi/xcertplay/network/WifiP2pBand;", "frequencyMhz", "(I)Ljava/lang/Integer;", "describe", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WifiP2pChannels {
    public static final int AUTO = 0;
    public static final int AUTO_2_4_GHZ = -2;
    public static final int AUTO_5_GHZ = -5;
    public static final com.shilapi.xcertplay.network.WifiP2pChannels INSTANCE = new com.shilapi.xcertplay.network.WifiP2pChannels();
    private static final java.util.List<java.lang.Integer> bandChoices = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{-5, -2});
    private static final java.util.List<java.lang.Integer> channels = kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{36, 40, 44, 48, 149, 153, 157, 161, 165}), new kotlin.ranges.IntRange(1, 11));

    private WifiP2pChannels() {
    }

    public final java.util.List<java.lang.Integer> fpFetchFreqChoices() {
        return bandChoices;
    }

    public final java.util.List<java.lang.Integer> getChannels() {
        return channels;
    }

    public final boolean isValid(int channel) {
        return channel == 0 || bandChoices.contains(java.lang.Integer.valueOf(channel)) || channels.contains(java.lang.Integer.valueOf(channel));
    }

    public final com.shilapi.xcertplay.network.WifiP2pBand band(int channel) {
        if (channel == -5) {
            return com.shilapi.xcertplay.network.WifiP2pBand.FIVE_GHZ;
        }
        if (channel != -2) {
            return null;
        }
        return com.shilapi.xcertplay.network.WifiP2pBand.TWO_GHZ;
    }

    public final java.lang.Integer frequencyMhz(int channel) {
        if (!isValid(channel)) {
            throw new java.lang.IllegalArgumentException(("Unsupported Wi-Fi Direct channel: " + channel).toString());
        }
        if (channel == 0 || bandChoices.contains(java.lang.Integer.valueOf(channel))) {
            return null;
        }
        if (channel <= 11) {
            return java.lang.Integer.valueOf((channel * 5) + 2407);
        }
        return java.lang.Integer.valueOf((channel * 5) + com.shilapi.xcertplay.adb.LocalAdb.READ_TIMEOUT_MS);
    }

    public final java.lang.String describe(int channel) {
        if (channel == 0) {
            return com.shilapi.xcertplay.ClusterNavigation.AUTO;
        }
        if (band(channel) == null) {
            return java.lang.String.valueOf(channel);
        }
        com.shilapi.xcertplay.network.WifiP2pBand wifiP2pBandBand = band(channel);
        if (wifiP2pBandBand == null) {
            throw new java.lang.IllegalArgumentException("Required value was null.".toString());
        }
        return "auto-" + kotlin.text.StringsKt.replace$default(wifiP2pBandBand.getLabel(), " ", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, false, 4, (java.lang.Object) null);
    }
}
