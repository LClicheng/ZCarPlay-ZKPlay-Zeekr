package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: ManualHotspotReadiness.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\u001a&\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¨\u0006\b"}, d2 = {"selectHotspotInterface", "Lcom/shilapi/xcertplay/network/HotspotSelection;", "snapshot", "Lcom/shilapi/xcertplay/network/HotspotNetworkSnapshot;", "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ManualHotspotReadinessKt {
    /* JADX WARN: Code duplicated, block: B:101:0x01b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:117:0x01da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x01ae  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final com.shilapi.xcertplay.network.HotspotSelection fpSelectApInterface(com.shilapi.xcertplay.network.HotspotNetworkSnapshot hotspotNetworkSnapshot, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        java.lang.String str;
        java.util.Iterator it;
        boolean z;
        int i;
        kotlin.Pair pair;
        com.shilapi.xcertplay.network.HotspotNetworkSnapshot hotspotNetworkSnapshot2 = hotspotNetworkSnapshot;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hotspotNetworkSnapshot2, "snapshot");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "log");
        int i2 = 1;
        if (hotspotNetworkSnapshot2.fpFetchConsistent()) {
            int i3 = 0;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(hotspotNetworkSnapshot2.fpFetchApEnabled(), false)) {
                java.util.List<com.shilapi.xcertplay.network.HotspotInterfaceSnapshot> interfaces = hotspotNetworkSnapshot2.getInterfaces();
                java.util.ArrayList arrayList = new java.util.ArrayList();
                java.util.Iterator it2 = interfaces.iterator();
                while (it2.hasNext()) {
                    com.shilapi.xcertplay.network.HotspotInterfaceSnapshot hotspotInterfaceSnapshot = (com.shilapi.xcertplay.network.HotspotInterfaceSnapshot) it2.next();
                    java.util.Set<java.lang.String> setFpFetchApInterfaces = hotspotNetworkSnapshot2.fpFetchApInterfaces();
                    int i4 = (setFpFetchApInterfaces == null || setFpFetchApInterfaces.contains(hotspotInterfaceSnapshot.getName()) != i2) ? i3 : i2;
                    java.util.Set<java.lang.String> setFpFetchWlanUpstreams = hotspotNetworkSnapshot2.fpFetchWlanUpstreams();
                    int i5 = (setFpFetchWlanUpstreams == null || setFpFetchWlanUpstreams.contains(hotspotInterfaceSnapshot.getName()) != i2) ? i3 : i2;
                    java.util.List<java.net.InetAddress> addresses = hotspotInterfaceSnapshot.getAddresses();
                    java.util.ArrayList arrayList2 = new java.util.ArrayList();
                    for (java.lang.Object obj : addresses) {
                        java.net.InetAddress inetAddress = (java.net.InetAddress) obj;
                        if (((inetAddress instanceof java.net.Inet6Address) && ((java.net.Inet6Address) inetAddress).isLinkLocalAddress()) || com.shilapi.xcertplay.network.ManualHotspotInterfacesKt.fpPublishesApAddr(inetAddress)) {
                            arrayList2.add(obj);
                        }
                    }
                    java.net.InetAddress inetAddressFpRadioPeerAddr = com.shilapi.xcertplay.network.WirelessHostAddressKt.fpRadioPeerAddr(arrayList2, hotspotInterfaceSnapshot.getIndex());
                    if (i4 == 0 && (inetAddressFpRadioPeerAddr == null || ((inetAddressFpRadioPeerAddr instanceof java.net.Inet4Address) && !((java.net.Inet4Address) inetAddressFpRadioPeerAddr).isSiteLocalAddress()))) {
                        inetAddressFpRadioPeerAddr = null;
                    }
                    if (!hotspotInterfaceSnapshot.fpFetchUp() || hotspotInterfaceSnapshot.getIndex() <= 0) {
                        str = "interface_down";
                    } else if (inetAddressFpRadioPeerAddr == null) {
                        str = "address_unavailable";
                    } else if (i4 != 0) {
                        str = "platform_ap";
                    } else if (hotspotNetworkSnapshot2.fpFetchApInterfaces() != null) {
                        str = "not_platform_ap";
                    } else if (i5 != 0) {
                        str = "wifi_upstream";
                    } else if (kotlin.jvm.internal.Intrinsics.areEqual(hotspotNetworkSnapshot2.fpFetchBaseInterface(), hotspotInterfaceSnapshot.getName())) {
                        str = "default_network_without_ap_evidence";
                    } else if (hotspotNetworkSnapshot2.fpFetchWlanUpstreams() == null) {
                        str = "upstream_unobservable";
                    } else {
                        str = !hotspotInterfaceSnapshot.fpFetchRadio() ? "no_ap_evidence" : "wireless_non_upstream";
                    }
                    java.lang.String name = hotspotInterfaceSnapshot.getName();
                    int index = hotspotInterfaceSnapshot.getIndex();
                    boolean z2 = inetAddressFpRadioPeerAddr instanceof java.net.Inet6Address;
                    int i6 = i2;
                    java.lang.String str2 = z2 ? com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6 : inetAddressFpRadioPeerAddr != null ? com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV4 : "none";
                    java.net.Inet6Address inet6Address = z2 ? (java.net.Inet6Address) inetAddressFpRadioPeerAddr : null;
                    int scopeId = inet6Address != null ? inet6Address.getScopeId() : i3;
                    java.lang.String str3 = hotspotNetworkSnapshot2.fpFetchApInterfaces() != null ? i4 != 0 ? "yes" : "no" : "unobservable";
                    if (i4 != 0) {
                        if (i5 == 0) {
                            it = it2;
                            if (kotlin.jvm.internal.Intrinsics.areEqual(hotspotNetworkSnapshot2.fpFetchBaseInterface(), hotspotInterfaceSnapshot.getName())) {
                            }
                            function1.invoke("hotspot candidate iface=" + name + " index=" + index + " family=" + str2 + " scope=" + scopeId + " evidence=" + str + " ap=" + str3 + " defaultConflict=" + z);
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(str, "platform_ap") || kotlin.jvm.internal.Intrinsics.areEqual(str, "wireless_non_upstream")) {
                                if (i4 != 0) {
                                    i = 100;
                                } else {
                                    i = 0;
                                }
                                java.lang.Integer numValueOf = java.lang.Integer.valueOf(i);
                                java.lang.String name2 = hotspotInterfaceSnapshot.getName();
                                int index2 = hotspotInterfaceSnapshot.getIndex();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(inetAddressFpRadioPeerAddr);
                                pair = kotlin.TuplesKt.to(numValueOf, new com.shilapi.xcertplay.network.HotspotSelection(name2, index2, inetAddressFpRadioPeerAddr));
                            } else {
                                pair = null;
                            }
                            if (pair != null) {
                                arrayList.add(pair);
                            }
                            hotspotNetworkSnapshot2 = hotspotNetworkSnapshot;
                            it2 = it;
                            i2 = i6;
                            i3 = 0;
                        } else {
                            it = it2;
                        }
                        z = i6;
                        function1.invoke("hotspot candidate iface=" + name + " index=" + index + " family=" + str2 + " scope=" + scopeId + " evidence=" + str + " ap=" + str3 + " defaultConflict=" + z);
                        if (kotlin.jvm.internal.Intrinsics.areEqual(str, "platform_ap")) {
                            if (i4 != 0) {
                                i = 100;
                            } else {
                                i = 0;
                            }
                            java.lang.Integer numValueOf2 = java.lang.Integer.valueOf(i);
                            java.lang.String name3 = hotspotInterfaceSnapshot.getName();
                            int index3 = hotspotInterfaceSnapshot.getIndex();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(inetAddressFpRadioPeerAddr);
                            pair = kotlin.TuplesKt.to(numValueOf2, new com.shilapi.xcertplay.network.HotspotSelection(name3, index3, inetAddressFpRadioPeerAddr));
                        } else {
                            if (i4 != 0) {
                                i = 100;
                            } else {
                                i = 0;
                            }
                            java.lang.Integer numValueOf3 = java.lang.Integer.valueOf(i);
                            java.lang.String name4 = hotspotInterfaceSnapshot.getName();
                            int index4 = hotspotInterfaceSnapshot.getIndex();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(inetAddressFpRadioPeerAddr);
                            pair = kotlin.TuplesKt.to(numValueOf3, new com.shilapi.xcertplay.network.HotspotSelection(name4, index4, inetAddressFpRadioPeerAddr));
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                        hotspotNetworkSnapshot2 = hotspotNetworkSnapshot;
                        it2 = it;
                        i2 = i6;
                        i3 = 0;
                    } else {
                        it = it2;
                    }
                    z = 0;
                    function1.invoke("hotspot candidate iface=" + name + " index=" + index + " family=" + str2 + " scope=" + scopeId + " evidence=" + str + " ap=" + str3 + " defaultConflict=" + z);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(str, "platform_ap")) {
                        if (i4 != 0) {
                            i = 100;
                        } else {
                            i = 0;
                        }
                        java.lang.Integer numValueOf4 = java.lang.Integer.valueOf(i);
                        java.lang.String name5 = hotspotInterfaceSnapshot.getName();
                        int index5 = hotspotInterfaceSnapshot.getIndex();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(inetAddressFpRadioPeerAddr);
                        pair = kotlin.TuplesKt.to(numValueOf4, new com.shilapi.xcertplay.network.HotspotSelection(name5, index5, inetAddressFpRadioPeerAddr));
                    } else {
                        if (i4 != 0) {
                            i = 100;
                        } else {
                            i = 0;
                        }
                        java.lang.Integer numValueOf5 = java.lang.Integer.valueOf(i);
                        java.lang.String name6 = hotspotInterfaceSnapshot.getName();
                        int index6 = hotspotInterfaceSnapshot.getIndex();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(inetAddressFpRadioPeerAddr);
                        pair = kotlin.TuplesKt.to(numValueOf5, new com.shilapi.xcertplay.network.HotspotSelection(name6, index6, inetAddressFpRadioPeerAddr));
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                    hotspotNetworkSnapshot2 = hotspotNetworkSnapshot;
                    it2 = it;
                    i2 = i6;
                    i3 = 0;
                }
                final java.util.Comparator comparator = new java.util.Comparator() { // from class: com.shilapi.xcertplay.network.ManualHotspotReadinessKt$selectHotspotInterface$$inlined$compareByDescending$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return kotlin.comparisons.ComparisonsKt.compareValues((java.lang.Comparable) ((kotlin.Pair) t2).getFirst(), (java.lang.Comparable) ((kotlin.Pair) t).getFirst());
                    }
                };
                kotlin.Pair pair2 = (kotlin.Pair) kotlin.collections.CollectionsKt.firstOrNull(kotlin.collections.CollectionsKt.sortedWith(arrayList, new java.util.Comparator() { // from class: com.shilapi.xcertplay.network.ManualHotspotReadinessKt$selectHotspotInterface$$inlined$thenBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        int iCompare = comparator.compare(t, t2);
                        return iCompare != 0 ? iCompare : kotlin.comparisons.ComparisonsKt.compareValues(((com.shilapi.xcertplay.network.HotspotSelection) ((kotlin.Pair) t).getSecond()).getName(), ((com.shilapi.xcertplay.network.HotspotSelection) ((kotlin.Pair) t2).getSecond()).getName());
                    }
                }));
                if (pair2 != null) {
                    return (com.shilapi.xcertplay.network.HotspotSelection) pair2.getSecond();
                }
                return null;
            }
        }
        function1.invoke("hotspot sample rejected: network_changed=" + (!hotspotNetworkSnapshot.fpFetchConsistent()) + " apEnabled=" + hotspotNetworkSnapshot.fpFetchApEnabled());
        return null;
    }
}
