package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WifiP2pLegacyChannels.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J2\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u0015J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiP2pLegacyChannels;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "LISTEN_CHANNEL", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "CALLBACK_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "operatingChannelFor", "frequencyMHz", "(I)Ljava/lang/Integer;", "bandLabelFor", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "channel", "apply", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "manager", "Landroid/net/wifi/p2p/WifiP2pManager;", "Landroid/net/wifi/p2p/WifiP2pManager$Channel;", "operatingChannel", "diagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "failureClass", "failure", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WifiP2pLegacyChannels {
    private static final long CALLBACK_TIMEOUT_MILLIS = 2000;
    public static final com.shilapi.xcertplay.network.WifiP2pLegacyChannels INSTANCE = new com.shilapi.xcertplay.network.WifiP2pLegacyChannels();
    public static final int LISTEN_CHANNEL = 6;

    private WifiP2pLegacyChannels() {
    }

    public final java.lang.Integer fpOperatingChFor(int i) {
        java.lang.Integer numFpWlanFrequencyMhzToCh;
        int iIntValue;
        if ((5180 <= i && i < 5241) || (5745 <= i && i < 5826)) {
            return com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFrequencyMhzToCh(i);
        }
        if (2412 > i || i >= 2473 || (numFpWlanFrequencyMhzToCh = com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFrequencyMhzToCh(i)) == null || 1 > (iIntValue = numFpWlanFrequencyMhzToCh.intValue()) || iIntValue >= 14) {
            return null;
        }
        return numFpWlanFrequencyMhzToCh;
    }

    public final java.lang.String fpFreqCaptionFor(int i) {
        return (1 > i || i >= 15) ? "5 GHz" : "2.4 GHz";
    }

    public final boolean apply(android.net.wifi.p2p.WifiP2pManager manager, android.net.wifi.p2p.WifiP2pManager.Channel channel, final int operatingChannel, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> diagnostic) throws com.shilapi.xcertplay.network.LegacyChannelOutcomeUnknown {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manager, "manager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channel, "channel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(diagnostic, "diagnostic");
        try {
            java.lang.reflect.Method method = android.net.wifi.p2p.WifiP2pManager.class.getMethod("setWifiP2pChannels", android.net.wifi.p2p.WifiP2pManager.Channel.class, java.lang.Integer.TYPE, java.lang.Integer.TYPE, android.net.wifi.p2p.WifiP2pManager.ActionListener.class);
            final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
            final java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
            try {
                method.invoke(manager, channel, 6, java.lang.Integer.valueOf(operatingChannel), new android.net.wifi.p2p.WifiP2pManager.ActionListener() { // from class: com.shilapi.xcertplay.network.WifiP2pLegacyChannels$apply$listener$1
                    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
                    public void onSuccess() {
                        atomicBoolean.set(true);
                        countDownLatch.countDown();
                    }

                    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
                    public void onFailure(int reason) {
                        diagnostic.invoke("Wi-Fi P2P legacy channel rejected code=" + reason + " requestedChannel=" + operatingChannel);
                        countDownLatch.countDown();
                    }
                });
                try {
                    boolean zAwait = countDownLatch.await(2000L, java.util.concurrent.TimeUnit.MILLISECONDS);
                    if (zAwait) {
                        return zAwait && atomicBoolean.get();
                    }
                    diagnostic.invoke("Wi-Fi P2P legacy channel callback timeout requestedChannel=" + operatingChannel);
                    throw new com.shilapi.xcertplay.network.LegacyChannelOutcomeUnknown("Wi-Fi Direct channel selection did not respond", null, 2, null);
                } catch (java.lang.InterruptedException e) {
                    java.lang.Thread.currentThread().interrupt();
                    throw new com.shilapi.xcertplay.network.LegacyChannelOutcomeUnknown("Interrupted while selecting the Wi-Fi Direct channel", e);
                }
            } catch (java.lang.Throwable th) {
                diagnostic.invoke("Wi-Fi P2P legacy channel call failed failureClass=" + failureClass(th));
                if (th instanceof java.lang.reflect.InvocationTargetException) {
                    throw new com.shilapi.xcertplay.network.LegacyChannelOutcomeUnknown("Wi-Fi Direct channel selection failed with an unknown outcome", th.getCause());
                }
                return false;
            }
        } catch (java.lang.Throwable th2) {
            diagnostic.invoke("Wi-Fi P2P legacy channel selection unavailable failureClass=" + failureClass(th2));
            return false;
        }
    }

    private final java.lang.String failureClass(java.lang.Throwable failure) {
        java.lang.Throwable cause = failure.getCause();
        if (cause != null) {
            failure = cause;
        }
        java.lang.String simpleName = failure.getClass().getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }
}
