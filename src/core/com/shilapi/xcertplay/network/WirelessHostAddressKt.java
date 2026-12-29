package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WirelessHostAddress.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0007"}, d2 = {"wirelessHostAddress", "Ljava/net/InetAddress;", "addresses", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "interfaceIndex", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "existingWifiHostAddresses", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class WirelessHostAddressKt {
    public static final java.net.InetAddress fpRadioPeerAddr(java.util.List<? extends java.net.InetAddress> list, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "addresses");
        java.net.InetAddress inetAddressSelect = com.shilapi.xcertplay.network.HotspotAddressPolicy.INSTANCE.select(list);
        if (inetAddressSelect == null) {
            return null;
        }
        return (!(inetAddressSelect instanceof java.net.Inet6Address) || i <= 0) ? inetAddressSelect : java.net.Inet6Address.getByAddress((java.lang.String) null, ((java.net.Inet6Address) inetAddressSelect).getAddress(), i);
    }

    public static final java.util.List<java.net.InetAddress> fpExistingWlanPeerAddresses(java.util.List<? extends java.net.InetAddress> list, int i) throws java.net.UnknownHostException {
        java.net.Inet6Address byAddress;
        java.lang.Object next;
        java.lang.Object next2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "addresses");
        java.util.List<? extends java.net.InetAddress> list2 = list;
        java.util.Iterator<T> it = list2.iterator();
        while (true) {
            byAddress = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            java.net.InetAddress inetAddress = (java.net.InetAddress) next;
            if (inetAddress instanceof java.net.Inet4Address) {
                java.net.Inet4Address inet4Address = (java.net.Inet4Address) inetAddress;
                if (!inet4Address.isLoopbackAddress() && !inet4Address.isLinkLocalAddress() && !inet4Address.isAnyLocalAddress() && !inet4Address.isMulticastAddress()) {
                    break;
                }
            }
        }
        java.net.InetAddress inetAddress2 = (java.net.InetAddress) next;
        if (i > 0) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj : list2) {
                if (obj instanceof java.net.Inet6Address) {
                    arrayList.add(obj);
                }
            }
            java.util.Iterator it2 = arrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!((java.net.Inet6Address) next2).isLinkLocalAddress());
            java.net.Inet6Address inet6Address = (java.net.Inet6Address) next2;
            if (inet6Address != null) {
                byAddress = java.net.Inet6Address.getByAddress((java.lang.String) null, inet6Address.getAddress(), i);
            }
        }
        return kotlin.collections.CollectionsKt.listOfNotNull(new java.net.InetAddress[]{inetAddress2, byAddress});
    }
}
