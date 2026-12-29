package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: HotspotAddressPolicy.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eJ \u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u001e\u0010\u0010\u001a\u0004\u0018\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0011\u001a\u00020\fJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotAddressPolicy;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "FAMILY_IPV4", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "FAMILY_IPV6", "parseFamily", "raw", "flipFamily", "family", "select", "Ljava/net/InetAddress;", "addresses", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "preferredFamily", "alternateFamilyCandidate", "published", "usable", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "address", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotAddressPolicy {
    public static final java.lang.String FAMILY_IPV4 = "IPv4";
    public static final java.lang.String FAMILY_IPV6 = "IPv6";
    public static final com.shilapi.xcertplay.network.HotspotAddressPolicy INSTANCE = new com.shilapi.xcertplay.network.HotspotAddressPolicy();

    private HotspotAddressPolicy() {
    }

    public final java.lang.String fpDecodeFamily(java.lang.String str) {
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, FAMILY_IPV4)) {
            return FAMILY_IPV4;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, FAMILY_IPV6)) {
            return FAMILY_IPV6;
        }
        return null;
    }

    public final java.lang.String fpOpFlipFamily(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "family");
        return kotlin.jvm.internal.Intrinsics.areEqual(str, FAMILY_IPV6) ? FAMILY_IPV4 : FAMILY_IPV6;
    }

    public final java.net.InetAddress select(java.util.List<? extends java.net.InetAddress> addresses) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(addresses, "addresses");
        java.net.InetAddress inetAddress = null;
        for (java.net.InetAddress inetAddress2 : addresses) {
            if ((inetAddress2 instanceof java.net.Inet4Address) && usable(inetAddress2)) {
                return inetAddress2;
            }
            if ((inetAddress2 instanceof java.net.Inet6Address) && ((java.net.Inet6Address) inetAddress2).isLinkLocalAddress() && inetAddress == null) {
                inetAddress = inetAddress2;
            }
        }
        return inetAddress;
    }

    public final java.net.InetAddress select(java.util.List<? extends java.net.InetAddress> addresses, java.lang.String preferredFamily) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(addresses, "addresses");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(preferredFamily, FAMILY_IPV6)) {
            return select(addresses);
        }
        for (java.net.InetAddress inetAddress : addresses) {
            if ((inetAddress instanceof java.net.Inet6Address) && ((java.net.Inet6Address) inetAddress).isLinkLocalAddress()) {
                return inetAddress;
            }
        }
        return select(addresses);
    }

    public final java.net.InetAddress fpOpAlternateFamilyCandidate(java.util.List<? extends java.net.InetAddress> list, java.net.InetAddress inetAddress) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "addresses");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "published");
        boolean z = inetAddress instanceof java.net.Inet6Address;
        java.net.InetAddress inetAddress2 = null;
        for (java.net.InetAddress inetAddress3 : list) {
            if ((inetAddress3 instanceof java.net.Inet4Address) && usable(inetAddress3) && z) {
                return inetAddress3;
            }
            if ((inetAddress3 instanceof java.net.Inet6Address) && ((java.net.Inet6Address) inetAddress3).isLinkLocalAddress() && !z && inetAddress2 == null) {
                inetAddress2 = inetAddress3;
            }
        }
        if (z) {
            return null;
        }
        return inetAddress2;
    }

    private final boolean usable(java.net.InetAddress address) {
        return (address.isLoopbackAddress() || address.isAnyLocalAddress() || address.isLinkLocalAddress() || address.isMulticastAddress()) ? false : true;
    }
}
