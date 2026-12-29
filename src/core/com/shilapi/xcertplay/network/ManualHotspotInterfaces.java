package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: ManualHotspotInterfaces.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0002\"#B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0013JW\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00152\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010\u001eJ4\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0015H\u0003J\b\u0010!\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/shilapi/xcertplay/network/ManualHotspotInterfaces;", "Ljava/io/Closeable;", "context", "Landroid/content/Context;", "onDiagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "configuredInterface", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "connectivity", "Landroid/net/ConnectivityManager;", "kotlin.jvm.PlatformType", "publicTethering", "Lcom/shilapi/xcertplay/network/ManualHotspotInterfaces$PublicTethering;", "lastLegacyDiagnostic", "lastOwnershipDiagnostic", "sample", "Lcom/shilapi/xcertplay/network/HotspotNetworkSnapshot;", "apInterfaces", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "observed", "interfaces", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/network/HotspotInterfaceSnapshot;", "apEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "upstreams", "defaultInterface", "(Ljava/util/Set;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/Set;Ljava/lang/String;)Ljava/util/Set;", "hotspotCarrierCandidates", "legacyApInterfaces", "close", "Companion", "PublicTethering", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ManualHotspotInterfaces implements java.io.Closeable {
    public static final java.lang.String DEFAULT_CAR_HOTSPOT_INTERFACE = "eth0.3";
    private final java.lang.String configuredInterface;
    private final android.net.ConnectivityManager connectivity;
    private final android.content.Context context;
    private java.lang.String lastLegacyDiagnostic;
    private java.lang.String lastOwnershipDiagnostic;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onDiagnostic;
    private final com.shilapi.xcertplay.network.ManualHotspotInterfaces.PublicTethering publicTethering;
    private static final java.util.Set<java.lang.String> EXCLUDED_INTERFACES = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"dummy0", "sit0", "bond0", "ip6tnl0", "tunl0", "rmnet0"});

    /* JADX WARN: Multi-variable type inference failed */
    public ManualHotspotInterfaces(android.content.Context context, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onDiagnostic");
        this.context = context;
        this.onDiagnostic = function1;
        this.configuredInterface = str;
        this.connectivity = (android.net.ConnectivityManager) context.getSystemService(android.net.ConnectivityManager.class);
        this.publicTethering = android.os.Build.VERSION.SDK_INT >= 36 ? new com.shilapi.xcertplay.network.ManualHotspotInterfaces.PublicTethering(context) : null;
    }

    public /* synthetic */ ManualHotspotInterfaces(android.content.Context context, kotlin.jvm.functions.Function1 function1, java.lang.String str, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ManualHotspotInterfaces$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.ManualHotspotInterfaces._init_$lambda$0((java.lang.String) obj);
            }
        } : function1, (i & 4) != 0 ? null : str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0227  */
    public final com.shilapi.xcertplay.network.HotspotNetworkSnapshot sample() {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Object obj3;
        java.lang.Object obj4;
        java.util.Set<java.lang.String> setFpOpLegacyApInterfaces;
        java.lang.Object obj5;
        boolean z;
        java.lang.Object obj6;
        com.shilapi.xcertplay.network.HotspotInterfaceSnapshot hotspotInterfaceSnapshot;
        boolean z2;
        android.net.ConnectivityManager connectivityManager;
        android.net.LinkProperties linkProperties;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.ManualHotspotInterfaces manualHotspotInterfaces = this;
            android.net.ConnectivityManager connectivityManager2 = this.connectivity;
            obj = kotlin.Result.constructor-impl(connectivityManager2 != null ? connectivityManager2.getActiveNetwork() : null);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Object obj7 = obj;
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.ManualHotspotInterfaces manualHotspotInterfaces2 = this;
            android.net.ConnectivityManager connectivityManager3 = this.connectivity;
            if (connectivityManager3 == null) {
                throw new java.lang.IllegalStateException("Required value was null.".toString());
            }
            android.net.Network[] allNetworks = connectivityManager3.getAllNetworks();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(allNetworks, "getAllNetworks(...)");
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (android.net.Network network : allNetworks) {
                android.net.NetworkCapabilities networkCapabilities = this.connectivity.getNetworkCapabilities(network);
                if (networkCapabilities == null) {
                    throw new java.lang.IllegalStateException("Required value was null.".toString());
                }
                android.net.LinkProperties linkProperties2 = this.connectivity.getLinkProperties(network);
                if (linkProperties2 == null) {
                    throw new java.lang.IllegalStateException("Required value was null.".toString());
                }
                java.lang.String interfaceName = linkProperties2.getInterfaceName();
                if (interfaceName == null || !networkCapabilities.hasTransport(1)) {
                    interfaceName = null;
                }
                if (interfaceName != null) {
                    arrayList.add(interfaceName);
                }
            }
            obj2 = kotlin.Result.constructor-impl(kotlin.collections.CollectionsKt.toSet(arrayList));
            if (kotlin.Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            java.util.Set<java.lang.String> set = (java.util.Set) obj2;
            try {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.ManualHotspotInterfaces manualHotspotInterfaces3 = this;
                android.net.Network network2 = (android.net.Network) (kotlin.Result.isFailure-impl(obj7) ? null : obj7);
                obj3 = kotlin.Result.constructor-impl((network2 == null || (connectivityManager = this.connectivity) == null || (linkProperties = connectivityManager.getLinkProperties(network2)) == null) ? null : linkProperties.getInterfaceName());
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                obj3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            if (kotlin.Result.isFailure-impl(obj3)) {
                obj3 = null;
            }
            java.lang.String str = (java.lang.String) obj3;
            try {
                kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.ManualHotspotInterfaces manualHotspotInterfaces4 = this;
                java.util.ArrayList<java.net.NetworkInterface> list = java.util.Collections.list(java.net.NetworkInterface.getNetworkInterfaces());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                java.util.ArrayList arrayList2 = new java.util.ArrayList();
                for (java.net.NetworkInterface networkInterface : list) {
                    try {
                        kotlin.Result.Companion companion7 = kotlin.Result.Companion;
                        if (networkInterface.isLoopback()) {
                            hotspotInterfaceSnapshot = null;
                        } else {
                            java.lang.String name = networkInterface.getName();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            int index = networkInterface.getIndex();
                            boolean zIsUp = networkInterface.isUp();
                            java.util.ArrayList list2 = java.util.Collections.list(networkInterface.getInetAddresses());
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
                            java.util.ArrayList arrayList3 = list2;
                            java.lang.String name2 = networkInterface.getName();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            if (!com.shilapi.xcertplay.network.ManualHotspotInterfacesKt.fpRadioInterfaceTag(name2)) {
                                // Android 10+ 普通应用（UID >= 10000）被 SELinux 禁止访问 /sys/class/net，跳过探测避免 avc denied 刷屏
                                if (android.os.Process.myUid() < 10000) {
                                    java.lang.String name3 = networkInterface.getName();
                                    java.lang.StringBuilder sb = new java.lang.StringBuilder();
                                    sb.append("/sys/class/net/");
                                    sb.append(name3);
                                    sb.append("/wireless");
                                    z2 = new java.io.File(sb.toString()).isDirectory();
                                } else {
                                    z2 = false;
                                }
                            }
                            hotspotInterfaceSnapshot = new com.shilapi.xcertplay.network.HotspotInterfaceSnapshot(name, index, zIsUp, arrayList3, z2);
                        }
                        obj6 = kotlin.Result.constructor-impl(hotspotInterfaceSnapshot);
                    } catch (java.lang.Throwable th3) {
                        kotlin.Result.Companion companion8 = kotlin.Result.Companion;
                        obj6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
                    }
                    if (kotlin.Result.isFailure-impl(obj6)) {
                        obj6 = null;
                    }
                    com.shilapi.xcertplay.network.HotspotInterfaceSnapshot hotspotInterfaceSnapshot2 = (com.shilapi.xcertplay.network.HotspotInterfaceSnapshot) obj6;
                    if (hotspotInterfaceSnapshot2 != null) {
                        arrayList2.add(hotspotInterfaceSnapshot2);
                    }
                }
                obj4 = kotlin.Result.constructor-impl(arrayList2);
            } catch (java.lang.Throwable th4) {
                kotlin.Result.Companion companion9 = kotlin.Result.Companion;
                obj4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
            }
            java.util.List listEmptyList = kotlin.collections.CollectionsKt.emptyList();
            if (kotlin.Result.isFailure-impl(obj4)) {
                obj4 = listEmptyList;
            }
            java.util.List<com.shilapi.xcertplay.network.HotspotInterfaceSnapshot> list3 = (java.util.List) obj4;
            java.lang.Boolean boolIsEnabled = com.shilapi.xcertplay.network.CarHotspotStatus.INSTANCE.isEnabled(this.context);
            com.shilapi.xcertplay.network.ManualHotspotInterfaces.PublicTethering publicTethering = this.publicTethering;
            if (publicTethering == null || (setFpOpLegacyApInterfaces = publicTethering.getInterfaces()) == null) {
                setFpOpLegacyApInterfaces = fpOpLegacyApInterfaces();
            }
            java.util.Set<java.lang.String> setFpOpApInterfaces = fpOpApInterfaces(setFpOpLegacyApInterfaces, list3, boolIsEnabled, set, str);
            try {
                kotlin.Result.Companion companion10 = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.ManualHotspotInterfaces manualHotspotInterfaces5 = this;
                android.net.ConnectivityManager connectivityManager4 = this.connectivity;
                obj5 = kotlin.Result.constructor-impl(connectivityManager4 != null ? connectivityManager4.getActiveNetwork() : null);
            } catch (java.lang.Throwable th5) {
                kotlin.Result.Companion companion11 = kotlin.Result.Companion;
                obj5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th5));
            }
            if (kotlin.Result.isSuccess-impl(obj7) && kotlin.Result.isSuccess-impl(obj5)) {
                if (kotlin.Result.isFailure-impl(obj7)) {
                    obj7 = null;
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(obj7, kotlin.Result.isFailure-impl(obj5) ? null : obj5)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            return new com.shilapi.xcertplay.network.HotspotNetworkSnapshot(list3, setFpOpApInterfaces, set, str, z, boolIsEnabled);
        } catch (java.lang.Throwable th6) {
            kotlin.Result.Companion companion12 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th6));
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.StringBuilder] */
    private final java.util.Set<java.lang.String> fpOpApInterfaces(java.util.Set<java.lang.String> set, java.util.List<com.shilapi.xcertplay.network.HotspotInterfaceSnapshot> list, java.lang.Boolean bool, java.util.Set<java.lang.String> set2, java.lang.String str) {
        ?? Plus;
        java.lang.String string;
        java.lang.String str2 = this.configuredInterface;
        java.lang.String str3 = null;
        if (str2 != null && (string = kotlin.text.StringsKt.trim(str2).toString()) != null && string.length() > 0) {
            str3 = string;
        }
        if (str3 != null) {
            Plus = kotlin.collections.SetsKt.plus((java.util.Set) (set == 0 ? kotlin.collections.SetsKt.emptySet() : set), str3);
        } else if (kotlin.jvm.internal.Intrinsics.areEqual(bool, true) && set != 0 && set.isEmpty()) {
            if (set2 == null) {
                set2 = kotlin.collections.SetsKt.emptySet();
            }
            java.util.Set<java.lang.String> setFpApCarrierCandidates = fpApCarrierCandidates(list, set2, str);
            boolean zIsEmpty = setFpApCarrierCandidates.isEmpty();
            Plus = setFpApCarrierCandidates;
            if (zIsEmpty) {
                Plus = set;
            }
        } else {
            Plus = set;
        }
        if (str3 == null) {
            str3 = "none";
        }
        if (set == 0) {
            set = "unobservable";
        }
        java.lang.String str4 = "manual hotspot interface override=" + str3 + " observedAp=" + set + " selectedAp=" + Plus;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(str4, this.lastOwnershipDiagnostic)) {
            this.lastOwnershipDiagnostic = str4;
            this.onDiagnostic.invoke(str4);
        }
        return Plus;
    }

    private final java.util.Set<java.lang.String> fpApCarrierCandidates(java.util.List<com.shilapi.xcertplay.network.HotspotInterfaceSnapshot> list, java.util.Set<java.lang.String> set, java.lang.String str) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : list) {
            com.shilapi.xcertplay.network.HotspotInterfaceSnapshot hotspotInterfaceSnapshot = (com.shilapi.xcertplay.network.HotspotInterfaceSnapshot) obj;
            if (hotspotInterfaceSnapshot.fpFetchUp() && hotspotInterfaceSnapshot.getIndex() > 0 && !hotspotInterfaceSnapshot.fpFetchRadio() && !set.contains(hotspotInterfaceSnapshot.getName()) && !kotlin.jvm.internal.Intrinsics.areEqual(hotspotInterfaceSnapshot.getName(), str) && !EXCLUDED_INTERFACES.contains(hotspotInterfaceSnapshot.getName()) && !com.shilapi.xcertplay.network.ManualHotspotInterfacesKt.fpMobilePayloadInterfaceTag(hotspotInterfaceSnapshot.getName())) {
                java.util.List<java.net.InetAddress> addresses = hotspotInterfaceSnapshot.getAddresses();
                if (!(addresses instanceof java.util.Collection) || !addresses.isEmpty()) {
                    java.util.Iterator<T> it = addresses.iterator();
                    while (it.hasNext()) {
                        if (com.shilapi.xcertplay.network.ManualHotspotInterfacesKt.fpPublishesApAddr((java.net.InetAddress) it.next())) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        java.util.Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((com.shilapi.xcertplay.network.HotspotInterfaceSnapshot) it2.next()).getName());
        }
        java.util.ArrayList arrayList4 = arrayList3;
        if (arrayList4.isEmpty()) {
            return kotlin.collections.SetsKt.emptySet();
        }
        if (arrayList4.contains(DEFAULT_CAR_HOTSPOT_INTERFACE)) {
            return kotlin.collections.SetsKt.setOf(DEFAULT_CAR_HOTSPOT_INTERFACE);
        }
        return kotlin.collections.CollectionsKt.toSet(arrayList4);
    }

    private final java.util.Set<java.lang.String> fpOpLegacyApInterfaces() {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.ManualHotspotInterfaces manualHotspotInterfaces = this;
            android.net.ConnectivityManager connectivityManager = this.connectivity;
            if (connectivityManager == null) {
                throw new java.lang.IllegalStateException("Required value was null.".toString());
            }
            java.lang.Object objInvoke = android.net.ConnectivityManager.class.getMethod("getTetheredIfaces", null).invoke(connectivityManager, null);
            kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
            java.lang.Object objInvoke2 = android.net.ConnectivityManager.class.getMethod("getTetherableWifiRegexs", null).invoke(connectivityManager, null);
            kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.Array<*>");
            java.lang.Object[] objArr = (java.lang.Object[]) objInvoke2;
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj2 : (java.lang.Object[]) objInvoke) {
                if (obj2 instanceof java.lang.String) {
                    arrayList.add(obj2);
                }
            }
            java.util.ArrayList arrayList2 = arrayList;
            java.util.ArrayList arrayList3 = new java.util.ArrayList();
            for (java.lang.Object obj3 : objArr) {
                if (obj3 instanceof java.lang.String) {
                    arrayList3.add(obj3);
                }
            }
            java.util.ArrayList arrayList4 = arrayList3;
            java.util.Set<java.lang.String> setFpLegacyApInterfaces = com.shilapi.xcertplay.network.ManualHotspotInterfacesKt.fpLegacyApInterfaces(arrayList2, arrayList4);
            java.lang.String str = "legacy hotspot ownership=" + (setFpLegacyApInterfaces == null ? "unobservable" : "observed") + " tethered=" + arrayList2 + " wifiRegexes=" + arrayList4 + " matched=" + setFpLegacyApInterfaces;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(str, this.lastLegacyDiagnostic)) {
                this.lastLegacyDiagnostic = str;
                this.onDiagnostic.invoke(str);
            }
            obj = kotlin.Result.constructor-impl(setFpLegacyApInterfaces);
            return (java.util.Set) (kotlin.Result.isFailure-impl(obj) ? null : obj);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.shilapi.xcertplay.network.ManualHotspotInterfaces.PublicTethering publicTethering = this.publicTethering;
        if (publicTethering != null) {
            publicTethering.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ManualHotspotInterfaces.kt */
    @kotlin.Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0010\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0014\u001a\u00020\u0015H\u0016R.\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/network/ManualHotspotInterfaces$PublicTethering;", "Ljava/io/Closeable;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "interfaces", "getInterfaces", "()Ljava/util/Set;", "manager", "Landroid/net/TetheringManager;", "kotlin.jvm.PlatformType", "callback", "com/shilapi/xcertplay/network/ManualHotspotInterfaces$PublicTethering$callback$1", "Lcom/shilapi/xcertplay/network/ManualHotspotInterfaces$PublicTethering$callback$1;", "registered", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "close", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class PublicTethering implements java.io.Closeable {
        private final com.shilapi.xcertplay.network.ManualHotspotInterfaces$PublicTethering$callback$1 callback;
        private volatile java.util.Set<java.lang.String> interfaces;
        private final android.net.TetheringManager manager;
        private final boolean registered;

        /* JADX WARN: Type inference failed for: r0v4, types: [com.shilapi.xcertplay.network.ManualHotspotInterfaces$PublicTethering$callback$1] */
        public PublicTethering(android.content.Context context) {
            java.lang.Object obj;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            this.manager = (android.net.TetheringManager) context.getSystemService(android.net.TetheringManager.class);
            this.callback = new android.net.TetheringManager.TetheringEventCallback() { // from class: com.shilapi.xcertplay.network.ManualHotspotInterfaces$PublicTethering$callback$1
                public void onTetheredInterfacesChanged(java.util.Set<android.net.TetheringInterface> interfaces) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(interfaces, "interfaces");
                    com.shilapi.xcertplay.network.ManualHotspotInterfaces.PublicTethering publicTethering = this.this$0;
                    java.util.ArrayList arrayList = new java.util.ArrayList();
                    for (java.lang.Object obj2 : interfaces) {
                        if (((android.net.TetheringInterface) obj2).getType() == 0) {
                            arrayList.add(obj2);
                        }
                    }
                    java.util.ArrayList arrayList2 = arrayList;
                    java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                    java.util.Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(((android.net.TetheringInterface) it.next()).getInterface());
                    }
                    publicTethering.interfaces = kotlin.collections.CollectionsKt.toSet(arrayList3);
                }
            };
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.ManualHotspotInterfaces.PublicTethering publicTethering = this;
                android.net.TetheringManager tetheringManager = this.manager;
                if (tetheringManager != null) {
                    tetheringManager.registerTetheringEventCallback(context.getMainExecutor(), this.callback);
                    obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    this.registered = kotlin.Result.isSuccess-impl(obj);
                    return;
                }
                throw new java.lang.IllegalStateException("Required value was null.".toString());
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }

        public final java.util.Set<java.lang.String> getInterfaces() {
            return this.interfaces;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            kotlin.Unit unit;
            if (this.registered) {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.network.ManualHotspotInterfaces.PublicTethering publicTethering = this;
                    android.net.TetheringManager tetheringManager = this.manager;
                    if (tetheringManager != null) {
                        tetheringManager.unregisterTetheringEventCallback(this.callback);
                        unit = kotlin.Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    kotlin.Result.constructor-impl(unit);
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
            }
        }
    }
}
