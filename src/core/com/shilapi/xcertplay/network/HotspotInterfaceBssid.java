package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: HotspotInterfaceBssid.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0007\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u001c\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0016\u0010\f\u001a\u0004\u0018\u00010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u000b¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotInterfaceBssid;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "read", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "interfaceName", "describe", "describeLinkLocal", "linkLocal", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fromAddresses", "addresses", "decode", "address", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotInterfaceBssid {
    public static final com.shilapi.xcertplay.network.HotspotInterfaceBssid INSTANCE = new com.shilapi.xcertplay.network.HotspotInterfaceBssid();

    private HotspotInterfaceBssid() {
    }

    public final java.lang.String read(java.lang.String interfaceName) {
        java.lang.String str = interfaceName;
        if (str != null && !kotlin.text.StringsKt.isBlank(str)) {
            try {
                java.net.NetworkInterface byName = java.net.NetworkInterface.getByName(interfaceName);
                if (byName != null && byName.isUp() && !byName.isLoopback()) {
                    java.util.Enumeration<java.net.InetAddress> inetAddresses = byName.getInetAddresses();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
                    java.util.ArrayList list = java.util.Collections.list(inetAddresses);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                    java.util.ArrayList arrayList = new java.util.ArrayList();
                    for (java.lang.Object obj : list) {
                        if (obj instanceof java.net.Inet6Address) {
                            arrayList.add(obj);
                        }
                    }
                    java.util.ArrayList arrayList2 = arrayList;
                    java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                    java.util.Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(((java.net.Inet6Address) it.next()).getAddress());
                    }
                    return fpOpFromAddresses(arrayList3);
                }
            } catch (java.lang.Exception unused) {
            }
        }
        return null;
    }

    public final java.lang.String describe(java.lang.String interfaceName) {
        java.lang.String str = interfaceName;
        if (str == null || kotlin.text.StringsKt.isBlank(str)) {
            return "the group interface could not be named";
        }
        try {
            java.net.NetworkInterface byName = java.net.NetworkInterface.getByName(interfaceName);
            if (byName == null) {
                return "interface " + interfaceName + " is gone";
            }
            java.util.Enumeration<java.net.InetAddress> inetAddresses = byName.getInetAddresses();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
            java.util.ArrayList list = java.util.Collections.list(inetAddresses);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj : list) {
                if (obj instanceof java.net.Inet6Address) {
                    arrayList.add(obj);
                }
            }
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            for (java.lang.Object obj2 : arrayList) {
                if (((java.net.Inet6Address) obj2).isLinkLocalAddress()) {
                    arrayList2.add(obj2);
                }
            }
            java.util.ArrayList arrayList3 = arrayList2;
            java.util.ArrayList arrayList4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            java.util.Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(((java.net.Inet6Address) it.next()).getAddress());
            }
            return fpDescribeLinkNative(interfaceName, arrayList4);
        } catch (java.lang.Exception e) {
            return "interface " + interfaceName + " could not be read (" + e.getMessage() + ")";
        }
    }

    public final java.lang.String fpDescribeLinkNative(java.lang.String str, java.util.List<byte[]> list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "interfaceName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "linkLocal");
        if (list.isEmpty()) {
            return str + " has no IPv6 link-local address";
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            java.lang.String strDecode = decode((byte[]) it.next());
            if (strDecode != null) {
                arrayList.add(strDecode);
            }
        }
        if (kotlin.collections.CollectionsKt.distinct(arrayList).size() > 1) {
            return str + " has conflicting MAC-derived IPv6 link-local addresses";
        }
        return str + " has only opaque IPv6 link-local identifiers (no EUI-64 ff:fe), so its MAC cannot be derived";
    }

    public final java.lang.String fpOpFromAddresses(java.util.List<byte[]> list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "addresses");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            java.lang.String strDecode = decode((byte[]) it.next());
            if (strDecode != null) {
                arrayList.add(strDecode);
            }
        }
        return (java.lang.String) kotlin.collections.CollectionsKt.singleOrNull(kotlin.collections.CollectionsKt.distinct(arrayList));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:36:0x0100  */
    /* JADX WARN: Code duplicated, block: B:39:0x010a  */
    /* JADX WARN: Code duplicated, block: B:44:0x013d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x013e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:1: B:37:0x0104->B:51:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final java.lang.String decode(byte[] address) {
        java.util.List listListOf;
        java.util.List list;
        java.util.Iterator it;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(address, "address");
        if (address.length != 16) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(address.length);
        for (byte b : address) {
            arrayList.add(java.lang.Integer.valueOf(255 & b));
        }
        java.util.ArrayList arrayList2 = arrayList;
        if (((java.lang.Number) arrayList2.get(0)).intValue() == 254 && ((java.lang.Number) arrayList2.get(1)).intValue() == 128) {
            java.lang.Iterable intRange = new kotlin.ranges.IntRange(2, 7);
            if ((intRange instanceof java.util.Collection) && ((java.util.Collection) intRange).isEmpty()) {
                if (((java.lang.Number) arrayList2.get(11)).intValue() == 255) {
                    listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{java.lang.Integer.valueOf(((java.lang.Number) arrayList2.get(8)).intValue() ^ 2), arrayList2.get(9), arrayList2.get(10), arrayList2.get(13), arrayList2.get(14), arrayList2.get(15)});
                    if ((1 & ((java.lang.Number) listListOf.get(0)).intValue()) == 0) {
                        list = listListOf;
                        if (list instanceof java.util.Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (((java.lang.Number) it.next()).intValue() != 0) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(listListOf, kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{2, 0, 0, 0, 0, 0}))) {
                                        return null;
                                    }
                                    return kotlin.collections.CollectionsKt.joinToString$default(list, ":", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.HotspotInterfaceBssid$$ExternalSyntheticLambda0
                                        public final java.lang.Object invoke(java.lang.Object obj) {
                                            return com.shilapi.xcertplay.network.HotspotInterfaceBssid.decode$lambda$7(((java.lang.Integer) obj).intValue());
                                        }
                                    }, 30, (java.lang.Object) null);
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (((java.lang.Number) it.next()).intValue() != 0) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(listListOf, kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{2, 0, 0, 0, 0, 0}))) {
                                        return null;
                                    }
                                    return kotlin.collections.CollectionsKt.joinToString$default(list, ":", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.HotspotInterfaceBssid$$ExternalSyntheticLambda0
                                        public final java.lang.Object invoke(java.lang.Object obj) {
                                            return com.shilapi.xcertplay.network.HotspotInterfaceBssid.decode$lambda$7(((java.lang.Integer) obj).intValue());
                                        }
                                    }, 30, (java.lang.Object) null);
                                }
                            }
                        }
                    }
                }
            } else {
                kotlin.collections.IntIterator it2 = intRange.iterator();
                while (it2.hasNext()) {
                    if (((java.lang.Number) arrayList2.get(it2.nextInt())).intValue() != 0) {
                    }
                }
                if (((java.lang.Number) arrayList2.get(11)).intValue() == 255 && ((java.lang.Number) arrayList2.get(12)).intValue() == 254) {
                    listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{java.lang.Integer.valueOf(((java.lang.Number) arrayList2.get(8)).intValue() ^ 2), arrayList2.get(9), arrayList2.get(10), arrayList2.get(13), arrayList2.get(14), arrayList2.get(15)});
                    if ((1 & ((java.lang.Number) listListOf.get(0)).intValue()) == 0) {
                        list = listListOf;
                        if ((list instanceof java.util.Collection) || !list.isEmpty()) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (((java.lang.Number) it.next()).intValue() != 0) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(listListOf, kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{2, 0, 0, 0, 0, 0}))) {
                                        return null;
                                    }
                                    return kotlin.collections.CollectionsKt.joinToString$default(list, ":", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.HotspotInterfaceBssid$$ExternalSyntheticLambda0
                                        public final java.lang.Object invoke(java.lang.Object obj) {
                                            return com.shilapi.xcertplay.network.HotspotInterfaceBssid.decode$lambda$7(((java.lang.Integer) obj).intValue());
                                        }
                                    }, 30, (java.lang.Object) null);
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence decode$lambda$7(int i) {
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.lang.String str = java.lang.String.format(java.util.Locale.ROOT, "%02X", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(i)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
