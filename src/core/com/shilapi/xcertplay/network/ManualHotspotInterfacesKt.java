package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: ManualHotspotInterfaces.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a,\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0000\u001a\u0010\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0006H\u0000\u001a\u0010\u0010\f\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0006H\u0000¨\u0006\r"}, d2 = {"publishesHotspotAddress", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "address", "Ljava/net/InetAddress;", "legacyHotspotInterfaces", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "tethered", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wifiRegexes", "mobileDataInterfaceName", "name", "wirelessInterfaceName", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ManualHotspotInterfacesKt {
    public static final boolean fpPublishesApAddr(java.net.InetAddress inetAddress) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "address");
        if (inetAddress instanceof java.net.Inet4Address) {
            java.net.Inet4Address inet4Address = (java.net.Inet4Address) inetAddress;
            return (inet4Address.isLoopbackAddress() || inet4Address.isAnyLocalAddress() || inet4Address.isLinkLocalAddress() || inet4Address.isMulticastAddress()) ? false : true;
        }
        if (inetAddress instanceof java.net.Inet6Address) {
            return ((java.net.Inet6Address) inetAddress).isLinkLocalAddress();
        }
        return false;
    }

    public static final java.util.Set<java.lang.String> fpLegacyApInterfaces(java.util.List<java.lang.String> list, java.util.List<java.lang.String> list2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "tethered");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list2, "wifiRegexes");
        if (list2.isEmpty()) {
            return null;
        }
        java.util.List<java.lang.String> list3 = list2;
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list3, 10));
        java.util.Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(new kotlin.text.Regex((java.lang.String) it.next()));
        }
        java.util.ArrayList arrayList2 = arrayList;
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        for (java.lang.Object obj : list) {
            java.lang.String str = (java.lang.String) obj;
            java.util.ArrayList arrayList4 = arrayList2;
            if (!(arrayList4 instanceof java.util.Collection) || !arrayList4.isEmpty()) {
                java.util.Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    if (((kotlin.text.Regex) it2.next()).matches(str)) {
                        arrayList3.add(obj);
                        break;
                    }
                }
            }
        }
        java.util.Set<java.lang.String> set = kotlin.collections.CollectionsKt.toSet(arrayList3);
        if (list.isEmpty() || !set.isEmpty()) {
            return set;
        }
        return null;
    }

    public static final boolean fpMobilePayloadInterfaceTag(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
        return kotlin.text.StringsKt.startsWith$default(str, "rmnet", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(str, "r_rmnet", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(str, "ccmni", false, 2, (java.lang.Object) null);
    }

    public static final boolean fpRadioInterfaceTag(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
        return kotlin.text.StringsKt.startsWith$default(str, "wlan", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(str, "swlan", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(str, "ap", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains(str, "softap", true) || kotlin.text.StringsKt.startsWith$default(str, "wifi", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(str, "p2p", false, 2, (java.lang.Object) null);
    }
}
