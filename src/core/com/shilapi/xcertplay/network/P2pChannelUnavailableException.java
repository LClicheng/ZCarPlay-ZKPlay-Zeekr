package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WifiP2pChannels.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/network/P2pChannelUnavailableException;", "Lcom/shilapi/xcertplay/orchestration/ConnectionFailureException;", "channel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "details", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cause", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class P2pChannelUnavailableException extends com.shilapi.xcertplay.orchestration.ConnectionFailureException {
    public /* synthetic */ P2pChannelUnavailableException(int i, java.lang.String str, java.lang.Throwable th, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? null : th);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x002b  */
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Instruction removed from duplicated block: B:6:0x002b, please report this as an issue */
    public P2pChannelUnavailableException(int i, java.lang.String str, java.lang.Throwable th) {
        java.lang.String str2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "details");
        com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCause = com.shilapi.xcertplay.orchestration.ConnectionFailureCause.WIFI_DIRECT_CHANNEL_UNAVAILABLE;
        com.shilapi.xcertplay.network.WifiP2pBand wifiP2pBandBand = com.shilapi.xcertplay.network.WifiP2pChannels.INSTANCE.band(i);
        if (wifiP2pBandBand != null) {
            str2 = "Wi-Fi Direct could not use the " + wifiP2pBandBand.getLabel() + " band. Choose Auto or another channel. " + str;
            if (str2 == null) {
                str2 = "Wi-Fi Direct could not use channel " + i + ". Choose Auto or another channel. " + str;
            }
        } else {
            str2 = "Wi-Fi Direct could not use channel " + i + ". Choose Auto or another channel. " + str;
        }
        super(connectionFailureCause, str2, th);
    }
}
