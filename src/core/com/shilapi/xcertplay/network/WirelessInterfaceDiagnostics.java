package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WirelessStartupDiagnostics.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0014\u0010\u0007\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/network/WirelessInterfaceDiagnostics;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "snapshot", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "interfaceName", "addressSummary", "addresses", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/net/InetAddress;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WirelessInterfaceDiagnostics {
    public static final com.shilapi.xcertplay.network.WirelessInterfaceDiagnostics INSTANCE = new com.shilapi.xcertplay.network.WirelessInterfaceDiagnostics();

    private WirelessInterfaceDiagnostics() {
    }

    public final java.lang.String snapshot(java.lang.String interfaceName) {
        if (interfaceName == null) {
            return "interfaceState=unknown";
        }
        try {
            java.net.NetworkInterface byName = java.net.NetworkInterface.getByName(interfaceName);
            if (byName == null) {
                return "interfaceState=missing";
            }
            java.lang.String str = byName.isUp() ? "up" : "down";
            boolean zSupportsMulticast = byName.supportsMulticast();
            java.util.ArrayList list = java.util.Collections.list(byName.getInetAddresses());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
            return "interfaceState=" + str + " multicast=" + zSupportsMulticast + " " + fpAddrBrief(list);
        } catch (java.lang.Exception e) {
            return "interfaceState=unavailable failureClass=" + e.getClass().getSimpleName();
        }
    }

    public final java.lang.String fpAddrBrief(java.util.List<? extends java.net.InetAddress> list) {
        int i;
        int i2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "addresses");
        java.util.List<? extends java.net.InetAddress> list2 = list;
        boolean z = list2 instanceof java.util.Collection;
        int i3 = 0;
        if (z && list2.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (java.net.InetAddress inetAddress : list2) {
                if (inetAddress instanceof java.net.Inet4Address) {
                    java.net.Inet4Address inet4Address = (java.net.Inet4Address) inetAddress;
                    if (!inet4Address.isLoopbackAddress() && !inet4Address.isAnyLocalAddress() && !inet4Address.isLinkLocalAddress() && !inet4Address.isMulticastAddress() && (i = i + 1) < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        if (z && list2.isEmpty()) {
            i2 = 0;
        } else {
            i2 = 0;
            for (java.net.InetAddress inetAddress2 : list2) {
                if ((inetAddress2 instanceof java.net.Inet6Address) && ((java.net.Inet6Address) inetAddress2).isLinkLocalAddress() && (i2 = i2 + 1) < 0) {
                    kotlin.collections.CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (!z || !list2.isEmpty()) {
            for (java.net.InetAddress inetAddress3 : list2) {
                if (inetAddress3 instanceof java.net.Inet6Address) {
                    java.net.Inet6Address inet6Address = (java.net.Inet6Address) inetAddress3;
                    if (inet6Address.isLinkLocalAddress() && inet6Address.getScopeId() > 0 && (i3 = i3 + 1) < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return "ipv4Usable=" + i + " ipv6LinkLocal=" + i2 + " ipv6Scoped=" + i3;
    }
}
