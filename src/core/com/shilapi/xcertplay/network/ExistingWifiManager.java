package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: ExistingWifiManager.kt */
@kotlin.Metadata(d1 = {"\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000*\u0001$\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020.H\u0002J\u0014\u0010/\u001a\u0004\u0018\u00010\u00052\b\u00100\u001a\u0004\u0018\u000101H\u0002J\u0014\u00102\u001a\u0004\u0018\u0001032\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\u0005H\u0002J\b\u00107\u001a\u00020\u0005H\u0016J\b\u00108\u001a\u00020\tH\u0016J\b\u00109\u001a\u00020:H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%¨\u0006;"}, d2 = {"Lcom/shilapi/xcertplay/network/ExistingWifiManager;", "Lcom/shilapi/xcertplay/network/WirelessHotspotManager;", "context", "Landroid/content/Context;", "ssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "passphrase", "onDiagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onNetworkChanged", "Lkotlin/Function0;", "preferredInterface", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "connectivity", "Landroid/net/ConnectivityManager;", "wifi", "Landroid/net/wifi/WifiManager;", "lock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "invalidated", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "selected", "Landroid/net/Network;", "host", "Ljava/net/InetAddress;", "hosts", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "interfaceIndex", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "interfaceName", "callbackRegistered", "callback", "com/shilapi/xcertplay/network/ExistingWifiManager$callback$1", "Lcom/shilapi/xcertplay/network/ExistingWifiManager$callback$1;", "start", "Lcom/shilapi/xcertplay/network/WirelessHotspotInfo;", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sameLink", "properties", "Landroid/net/LinkProperties;", "security", "Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;", "readableSsid", "info", "Landroid/net/wifi/WifiInfo;", "accessPointAddress", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "text", "invalidate", "reason", "connectionDiagnosticSnapshot", "close", "requestWithoutDefaultCapabilities", "Landroid/net/NetworkRequest$Builder;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExistingWifiManager implements com.shilapi.xcertplay.network.WirelessHotspotManager {
    private final com.shilapi.xcertplay.network.ExistingWifiManager$callback$1 callback;
    private boolean callbackRegistered;
    private volatile boolean closed;
    private final android.net.ConnectivityManager connectivity;
    private volatile java.net.InetAddress host;
    private volatile java.util.List<? extends java.net.InetAddress> hosts;
    private int interfaceIndex;
    private volatile java.lang.String interfaceName;
    private final java.util.concurrent.atomic.AtomicBoolean invalidated;
    private final java.lang.Object lock;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onDiagnostic;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onNetworkChanged;
    private final java.lang.String passphrase;
    private final java.lang.String preferredInterface;
    private volatile android.net.Network selected;
    private final java.lang.String ssid;
    private final android.net.wifi.WifiManager wifi;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.shilapi.xcertplay.network.ExistingWifiManager$callback$1] */
    public ExistingWifiManager(android.content.Context context, java.lang.String str, java.lang.String str2, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function0<kotlin.Unit> function0, java.lang.String str3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "passphrase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onDiagnostic");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "onNetworkChanged");
        this.ssid = str;
        this.passphrase = str2;
        this.onDiagnostic = function1;
        this.onNetworkChanged = function0;
        this.preferredInterface = str3;
        android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) context.getApplicationContext().getSystemService(android.net.ConnectivityManager.class);
        if (connectivityManager == null) {
            throw new java.lang.IllegalStateException("ConnectivityManager is unavailable");
        }
        this.connectivity = connectivityManager;
        android.net.wifi.WifiManager wifiManager = (android.net.wifi.WifiManager) context.getApplicationContext().getSystemService(android.net.wifi.WifiManager.class);
        if (wifiManager == null) {
            throw new java.lang.IllegalStateException("WifiManager is unavailable");
        }
        this.wifi = wifiManager;
        this.lock = new java.lang.Object();
        this.invalidated = new java.util.concurrent.atomic.AtomicBoolean();
        this.hosts = kotlin.collections.CollectionsKt.emptyList();
        this.callback = new android.net.ConnectivityManager.NetworkCallback() { // from class: com.shilapi.xcertplay.network.ExistingWifiManager$callback$1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(android.net.Network network) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(network, "network");
                if (kotlin.jvm.internal.Intrinsics.areEqual(network, this.this$0.selected)) {
                    this.this$0.invalidate("network lost");
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLinkPropertiesChanged(android.net.Network network, android.net.LinkProperties properties) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(network, "network");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(properties, "properties");
                if ((kotlin.jvm.internal.Intrinsics.areEqual(network, this.this$0.selected) || (this.this$0.selected == null && kotlin.jvm.internal.Intrinsics.areEqual(properties.getInterfaceName(), this.this$0.interfaceName))) && !this.this$0.fpOpSameLink(properties)) {
                    this.this$0.invalidate("interface or address changed");
                }
            }
        };
        if (com.shilapi.xcertplay.orchestration.ManualHotspotValidation.INSTANCE.error(str, str2) != null) {
            throw new java.lang.IllegalArgumentException("Invalid existing Wi-Fi credentials".toString());
        }
    }

    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public void onCarPlayConfirmed() {
        super.onCarPlayConfirmed();
    }

    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public void validateReady() {
        super.validateReady();
    }

    public /* synthetic */ ExistingWifiManager(android.content.Context context, java.lang.String str, java.lang.String str2, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function0 function0, java.lang.String str3, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2, (i & 8) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ExistingWifiManager$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.ExistingWifiManager._init_$lambda$0((java.lang.String) obj);
            }
        } : function1, (i & 16) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.ExistingWifiManager$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return kotlin.Unit.INSTANCE;
            }
        } : function0, (i & 32) != 0 ? null : str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:89:0x017b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public com.shilapi.xcertplay.network.WirelessHotspotInfo start(long timeoutMillis) throws java.lang.InterruptedException, java.io.IOException {
        android.net.Network network;
        java.lang.Object obj;
        java.net.NetworkInterface networkInterface;
        java.util.ArrayList arrayListEmptyList;
        java.lang.Object obj2;
        int i;
        java.lang.Integer numValueOf;
        byte[] bArr;
        java.lang.String str;
        android.net.wifi.WifiInfo wifiInfo;
        android.net.wifi.WifiInfo connectionInfo;
        java.lang.Object next;
        java.lang.Integer numFpWlanFrequencyMhzToCh;
        java.lang.String interfaceName;
        android.net.Network network2;
        java.lang.String string;
        if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            throw new java.lang.IllegalStateException("ExistingWifiManager.start must not run on the main thread".toString());
        }
        if (timeoutMillis <= 0) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must be positive".toString());
        }
        if (this.selected != null) {
            throw new java.lang.IllegalStateException("ExistingWifiManager has already started".toString());
        }
        long jNanoTime = java.lang.System.nanoTime();
        java.lang.String str2 = this.preferredInterface;
        java.lang.String str3 = (str2 == null || (string = kotlin.text.StringsKt.trim(str2).toString()) == null || string.length() <= 0) ? null : string;
        while (!this.closed) {
            java.lang.Object[] objArr = 0;
            iIntValue = 0;
            int iIntValue = 0;
            boolean z = false;
            objArr = 0;
            if (str3 != null) {
                android.net.Network[] allNetworks = this.connectivity.getAllNetworks();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(allNetworks, "getAllNetworks(...)");
                android.net.Network[] networkArr = allNetworks;
                int length = networkArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        network2 = null;
                        break;
                    }
                    network2 = networkArr[i2];
                    android.net.LinkProperties linkProperties = this.connectivity.getLinkProperties(network2);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(linkProperties != null ? linkProperties.getInterfaceName() : null, str3)) {
                        break;
                    }
                    i2++;
                }
                network = network2;
            } else {
                android.net.Network[] allNetworks2 = this.connectivity.getAllNetworks();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(allNetworks2, "getAllNetworks(...)");
                java.util.ArrayList arrayList = new java.util.ArrayList();
                for (android.net.Network network3 : allNetworks2) {
                    android.net.NetworkCapabilities networkCapabilities = this.connectivity.getNetworkCapabilities(network3);
                    if (networkCapabilities != null && networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(4)) {
                        arrayList.add(network3);
                    }
                }
                java.util.ArrayList arrayList2 = arrayList;
                if (arrayList2.size() > 1) {
                    throw new java.io.IOException("Multiple Wi-Fi networks are active; keep one existing Wi-Fi connection");
                }
                network = (android.net.Network) kotlin.collections.CollectionsKt.singleOrNull(arrayList2);
            }
            android.net.LinkProperties linkProperties2 = network != null ? this.connectivity.getLinkProperties(network) : null;
            java.lang.String str4 = (linkProperties2 == null || (interfaceName = linkProperties2.getInterfaceName()) == null) ? str3 : interfaceName;
            if (str4 != null) {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.network.ExistingWifiManager existingWifiManager = this;
                    obj = kotlin.Result.constructor-impl(java.net.NetworkInterface.getByName(str4));
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = null;
                }
                networkInterface = (java.net.NetworkInterface) obj;
            } else {
                networkInterface = null;
            }
            if (linkProperties2 != null) {
                java.util.List<android.net.LinkAddress> linkAddresses = linkProperties2.getLinkAddresses();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(linkAddresses, "getLinkAddresses(...)");
                java.util.List<android.net.LinkAddress> list = linkAddresses;
                java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list, 10));
                java.util.Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((android.net.LinkAddress) it.next()).getAddress());
                }
                arrayListEmptyList = arrayList3;
            } else if (networkInterface != null) {
                java.util.ArrayList list2 = java.util.Collections.list(networkInterface.getInetAddresses());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
                arrayListEmptyList = list2;
            } else {
                arrayListEmptyList = kotlin.collections.CollectionsKt.emptyList();
            }
            java.net.InetAddress inetAddressFpRadioPeerAddr = networkInterface == null ? null : com.shilapi.xcertplay.network.WirelessHostAddressKt.fpRadioPeerAddr(arrayListEmptyList, networkInterface.getIndex());
            if (networkInterface != null && str4 != null && inetAddressFpRadioPeerAddr != null) {
                java.util.List<java.net.InetAddress> listFpExistingWlanPeerAddresses = com.shilapi.xcertplay.network.WirelessHostAddressKt.fpExistingWlanPeerAddresses(arrayListEmptyList, networkInterface.getIndex());
                if (str3 == null) {
                    android.net.NetworkCapabilities networkCapabilities2 = this.connectivity.getNetworkCapabilities(network);
                    if (android.os.Build.VERSION.SDK_INT < 31) {
                        wifiInfo = null;
                    } else {
                        android.net.TransportInfo transportInfo = networkCapabilities2 != null ? networkCapabilities2.getTransportInfo() : null;
                        if (transportInfo instanceof android.net.wifi.WifiInfo) {
                            wifiInfo = (android.net.wifi.WifiInfo) transportInfo;
                        } else {
                            wifiInfo = null;
                        }
                    }
                    try {
                        connectionInfo = this.wifi.getConnectionInfo();
                    } catch (java.lang.SecurityException unused) {
                        connectionInfo = null;
                    }
                    java.util.Iterator it2 = kotlin.collections.CollectionsKt.listOfNotNull(new android.net.wifi.WifiInfo[]{wifiInfo, connectionInfo}).iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (fpOpReadableSsid((android.net.wifi.WifiInfo) next) == null);
                    android.net.wifi.WifiInfo wifiInfo2 = (android.net.wifi.WifiInfo) next;
                    if (wifiInfo2 != null) {
                        wifiInfo = wifiInfo2;
                    } else if (wifiInfo == null) {
                        wifiInfo = connectionInfo;
                    }
                    java.lang.String strFpOpReadableSsid = fpOpReadableSsid(wifiInfo);
                    boolean z2 = strFpOpReadableSsid != null;
                    if (strFpOpReadableSsid != null && !kotlin.jvm.internal.Intrinsics.areEqual(strFpOpReadableSsid, this.ssid)) {
                        throw new java.io.IOException("Configured Wi-Fi does not match the connected network; check Wi-Fi settings and saved details");
                    }
                    if (wifiInfo != null) {
                        numValueOf = java.lang.Integer.valueOf(wifiInfo.getFrequency());
                        if (numValueOf.intValue() <= 0) {
                            numValueOf = null;
                        }
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null && (numFpWlanFrequencyMhzToCh = com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFrequencyMhzToCh(numValueOf.intValue())) != null) {
                        iIntValue = numFpWlanFrequencyMhzToCh.intValue();
                    }
                    byte[] bArrFpAccessPointAddr = fpAccessPointAddr(wifiInfo != null ? wifiInfo.getBSSID() : null);
                    int currentSecurityType = (android.os.Build.VERSION.SDK_INT < 31 || wifiInfo == null) ? -1 : wifiInfo.getCurrentSecurityType();
                    if (android.os.Build.VERSION.SDK_INT >= 31 && currentSecurityType != -1) {
                        if (currentSecurityType != 0) {
                            if (currentSecurityType == 2 || currentSecurityType == 4) {
                                if (this.passphrase.length() == 0) {
                                    throw new java.io.IOException("Connected Wi-Fi is secured; enter its WPA2 password");
                                }
                            } else {
                                throw new java.io.IOException("Existing Wi-Fi requires an open or WPA2-Personal network");
                            }
                        } else if (this.passphrase.length() > 0) {
                            throw new java.io.IOException("Connected Wi-Fi is open; clear the saved Wi-Fi password");
                        }
                    }
                    i = iIntValue;
                    z = z2;
                    bArr = bArrFpAccessPointAddr;
                } else {
                    i = 0;
                    numValueOf = null;
                    bArr = null;
                }
                synchronized (this.lock) {
                    if (this.closed) {
                        throw new java.lang.IllegalStateException("ExistingWifiManager is closed".toString());
                    }
                    this.selected = network;
                    this.host = inetAddressFpRadioPeerAddr;
                    this.hosts = listFpExistingWlanPeerAddresses;
                    this.interfaceIndex = networkInterface.getIndex();
                    this.interfaceName = str4;
                    android.net.NetworkRequest.Builder builderFpReqWithoutBaseCapabilities = fpReqWithoutBaseCapabilities();
                    if (str3 == null) {
                        builderFpReqWithoutBaseCapabilities.addTransportType(1);
                    }
                    this.connectivity.registerNetworkCallback(builderFpReqWithoutBaseCapabilities.addCapability(15).build(), this.callback);
                    this.callbackRegistered = true;
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                }
                android.net.LinkProperties linkProperties3 = network == null ? null : this.connectivity.getLinkProperties(network);
                if ((linkProperties3 != null && !fpOpSameLink(linkProperties3)) || this.invalidated.get()) {
                    throw new java.io.IOException("Existing Wi-Fi changed during startup; connect again");
                }
                this.onDiagnostic.invoke("Existing Wi-Fi attached iface=" + str4 + " host=" + inetAddressFpRadioPeerAddr.getHostAddress() + " networkNameReadable=" + z + " channel=" + i + " security=" + security() + " receiverIdentity=saved" + (str3 != null ? " configuredInterface=" + str3 : com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO));
                java.lang.String str5 = this.ssid;
                java.lang.String str6 = this.passphrase;
                com.shilapi.xcertplay.transport.Iap2WirelessSecurity iap2WirelessSecuritySecurity = security();
                if (numValueOf == null) {
                    str = "Auto";
                } else if (numValueOf.intValue() < 2500) {
                    str = "2.4 GHz";
                } else {
                    str = numValueOf.intValue() < 5955 ? "5 GHz" : "6 GHz";
                }
                return new com.shilapi.xcertplay.network.WirelessHotspotInfo(str5, str6, iap2WirelessSecuritySecurity, i, numValueOf, null, str4, inetAddressFpRadioPeerAddr, str, com.shilapi.xcertplay.network.WirelessHotspotBackend.EXISTING_WIFI, listFpExistingWlanPeerAddresses, bArr);
            }
            if ((java.lang.System.nanoTime() - jNanoTime) / ((long) 1000000) >= timeoutMillis) {
                if (str3 != null) {
                    try {
                        kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                        com.shilapi.xcertplay.network.ExistingWifiManager existingWifiManager2 = this;
                        obj2 = kotlin.Result.constructor-impl(java.net.NetworkInterface.getByName(str3));
                    } catch (java.lang.Throwable th2) {
                        kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                        obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                    }
                    if ((kotlin.Result.isFailure-impl(obj2) ? null : obj2) == null) {
                        objArr = 1;
                    }
                }
                throw new java.io.IOException(objArr != 0 ? "Existing Wi-Fi interface " + str3 + " was not found; check the interface setting" : "Existing Wi-Fi is not connected or has no usable address. Connect both devices to the same Wi-Fi in system settings");
            }
            java.lang.Thread.sleep(200L);
        }
        throw new java.io.IOException("Existing Wi-Fi attachment was cancelled");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean fpOpSameLink(android.net.LinkProperties linkProperties) {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(linkProperties.getInterfaceName(), this.interfaceName)) {
            return false;
        }
        java.util.List<android.net.LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(linkAddresses, "getLinkAddresses(...)");
        java.util.List<android.net.LinkAddress> list = linkAddresses;
        if ((list instanceof java.util.Collection) && list.isEmpty()) {
            return false;
        }
        java.util.Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(((android.net.LinkAddress) it.next()).getAddress(), this.host)) {
                java.util.List<android.net.LinkAddress> linkAddresses2 = linkProperties.getLinkAddresses();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(linkAddresses2, "getLinkAddresses(...)");
                java.util.List<android.net.LinkAddress> list2 = linkAddresses2;
                java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list2, 10));
                java.util.Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((android.net.LinkAddress) it2.next()).getAddress());
                }
                return kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.CollectionsKt.toSet(com.shilapi.xcertplay.network.WirelessHostAddressKt.fpExistingWlanPeerAddresses(arrayList, this.interfaceIndex)), kotlin.collections.CollectionsKt.toSet(this.hosts));
            }
        }
        return false;
    }

    private final com.shilapi.xcertplay.transport.Iap2WirelessSecurity security() {
        return this.passphrase.length() == 0 ? com.shilapi.xcertplay.transport.Iap2WirelessSecurity.NONE : com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA_WPA2;
    }

    private final java.lang.String fpOpReadableSsid(android.net.wifi.WifiInfo wifiInfo) {
        java.lang.String ssid;
        java.lang.String strRemoveSurrounding;
        if (wifiInfo == null || (ssid = wifiInfo.getSSID()) == null || (strRemoveSurrounding = kotlin.text.StringsKt.removeSurrounding(ssid, "\"")) == null || kotlin.jvm.internal.Intrinsics.areEqual(strRemoveSurrounding, "<unknown ssid>") || strRemoveSurrounding.length() == 0) {
            return null;
        }
        return strRemoveSurrounding;
    }

    private final byte[] fpAccessPointAddr(java.lang.String str) {
        if (str != null) {
            java.lang.String str2 = str;
            if (new kotlin.text.Regex("(?i)[0-9a-f]{2}(:[0-9a-f]{2}){5}").matches(str2)) {
                java.util.List listSplit$default = kotlin.text.StringsKt.split$default(str2, new char[]{':'}, false, 0, 6, (java.lang.Object) null);
                java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                java.util.Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(java.lang.Byte.valueOf((byte) java.lang.Integer.parseInt((java.lang.String) it.next(), kotlin.text.CharsKt.checkRadix(16))));
                }
                byte[] byteArray = kotlin.collections.CollectionsKt.toByteArray(arrayList);
                for (byte b : byteArray) {
                    if (b != 0) {
                        if ((byteArray[0] & 1) != 0 || kotlin.text.StringsKt.equals(str, "02:00:00:00:00:00", true)) {
                            break;
                        }
                        return byteArray;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidate(java.lang.String reason) {
        if (this.closed || !this.invalidated.compareAndSet(false, true)) {
            return;
        }
        this.onDiagnostic.invoke("Existing Wi-Fi " + reason + "; restarting wireless session");
        this.onNetworkChanged.invoke();
    }

    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public java.lang.String connectionDiagnosticSnapshot() {
        return "existingWifiLink=".concat((this.closed || this.invalidated.get()) ? "lost" : "attached");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            this.closed = true;
            if (this.callbackRegistered) {
                try {
                    this.connectivity.unregisterNetworkCallback(this.callback);
                } catch (IllegalArgumentException ignored) {
                }
                this.callbackRegistered = false;
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final android.net.NetworkRequest.Builder fpReqWithoutBaseCapabilities() {
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            android.net.NetworkRequest.Builder builderClearCapabilities = new android.net.NetworkRequest.Builder().clearCapabilities();
            kotlin.jvm.internal.Intrinsics.checkNotNull(builderClearCapabilities);
            return builderClearCapabilities;
        }
        android.net.NetworkRequest.Builder builderRemoveCapability = new android.net.NetworkRequest.Builder().removeCapability(12).removeCapability(13).removeCapability(14);
        kotlin.jvm.internal.Intrinsics.checkNotNull(builderRemoveCapability);
        return builderRemoveCapability;
    }
}
