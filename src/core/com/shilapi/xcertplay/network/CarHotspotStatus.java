package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarHotspotStatus.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u001a\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u001a\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u001b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u0015\u001a\u0004\u0018\u00010\t2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00162\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00162\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0016H\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotStatus;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "ACTION_WIFI_AP_STATE_CHANGED", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "EXTRA_WIFI_AP_STATE", "EXTRA_WIFI_AP_MODE", "isEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "(Landroid/content/Context;)Ljava/lang/Boolean;", "hasUsableIp", "configuredInterface", "hasExistingWifiIp", "stateEnabled", "state", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stateEnabled$shared", "(Ljava/lang/Integer;)Ljava/lang/Boolean;", "read", "Lkotlin/Function0;", "enabled", "sticky", "Landroid/content/Intent;", "read$shared", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Boolean;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarHotspotStatus {
    private static final java.lang.String ACTION_WIFI_AP_STATE_CHANGED = "android.net.wifi.WIFI_AP_STATE_CHANGED";
    private static final java.lang.String EXTRA_WIFI_AP_MODE = "wifi_ap_mode";
    private static final java.lang.String EXTRA_WIFI_AP_STATE = "wifi_state";
    public static final com.shilapi.xcertplay.network.CarHotspotStatus INSTANCE = new com.shilapi.xcertplay.network.CarHotspotStatus();

    private CarHotspotStatus() {
    }

    public final java.lang.Boolean isEnabled(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        final android.content.Context applicationContext = context.getApplicationContext();
        final android.net.wifi.WifiManager wifiManager = (android.net.wifi.WifiManager) applicationContext.getSystemService(android.net.wifi.WifiManager.class);
        return read$shared(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotStatus$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.CarHotspotStatus.isEnabled$lambda$1(wifiManager);
            }
        }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotStatus$$ExternalSyntheticLambda2
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.CarHotspotStatus.isEnabled$lambda$3(wifiManager);
            }
        }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotStatus$$ExternalSyntheticLambda3
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.CarHotspotStatus.isEnabled$lambda$4(applicationContext);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Integer isEnabled$lambda$1(android.net.wifi.WifiManager wifiManager) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        if (wifiManager != null) {
            java.lang.Object objInvoke = android.net.wifi.WifiManager.class.getMethod("getWifiApState", null).invoke(wifiManager, null);
            if (objInvoke instanceof java.lang.Integer) {
                return (java.lang.Integer) objInvoke;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Boolean isEnabled$lambda$3(android.net.wifi.WifiManager wifiManager) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        if (wifiManager != null) {
            java.lang.Object objInvoke = android.net.wifi.WifiManager.class.getMethod("isWifiApEnabled", null).invoke(wifiManager, null);
            if (objInvoke instanceof java.lang.Boolean) {
                return (java.lang.Boolean) objInvoke;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.content.Intent isEnabled$lambda$4(android.content.Context context) {
        return context.registerReceiver(null, new android.content.IntentFilter(ACTION_WIFI_AP_STATE_CHANGED));
    }

    public static /* synthetic */ boolean hasUsableIp$default(com.shilapi.xcertplay.network.CarHotspotStatus carHotspotStatus, android.content.Context context, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return carHotspotStatus.fpHoldsUsableIp(context, str);
    }

    public final boolean fpHoldsUsableIp(android.content.Context context, java.lang.String str) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.CarHotspotStatus carHotspotStatus = this;
            android.content.Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            com.shilapi.xcertplay.network.ManualHotspotInterfaces manualHotspotInterfaces = new com.shilapi.xcertplay.network.ManualHotspotInterfaces(applicationContext, null, str, 2, null);
            try {
                boolean z = com.shilapi.xcertplay.network.ManualHotspotReadinessKt.fpSelectApInterface(manualHotspotInterfaces.sample(), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.CarHotspotStatus$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.network.CarHotspotStatus.hasUsableIp$lambda$7$lambda$6$lambda$5((java.lang.String) obj2);
                    }
                }) != null;
                kotlin.io.CloseableKt.closeFinally(manualHotspotInterfaces, (java.lang.Throwable) null);
                obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(z));
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(manualHotspotInterfaces, th);
                    throw th2;
                }
            }
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit hasUsableIp$lambda$7$lambda$6$lambda$5(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public static /* synthetic */ boolean hasExistingWifiIp$default(com.shilapi.xcertplay.network.CarHotspotStatus carHotspotStatus, android.content.Context context, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return carHotspotStatus.fpHoldsExistingWlanIp(context, str);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    public final boolean fpHoldsExistingWlanIp(android.content.Context context, java.lang.String str) {
        java.lang.Object obj;
        java.lang.String string;
        android.net.LinkProperties linkProperties;
        java.lang.String interfaceName;
        java.net.NetworkInterface byName;
        android.net.NetworkCapabilities networkCapabilities;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.CarHotspotStatus carHotspotStatus = this;
            android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) context.getApplicationContext().getSystemService(android.net.ConnectivityManager.class);
            if (str == null || (string = kotlin.text.StringsKt.trim(str).toString()) == null || string.length() <= 0) {
                string = null;
            }
            boolean z = true;
            if (string != null) {
                java.net.NetworkInterface byName2 = java.net.NetworkInterface.getByName(string);
                if (byName2 == null || !byName2.isUp()) {
                    z = false;
                    break;
                }
                java.util.ArrayList list = java.util.Collections.list(byName2.getInetAddresses());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                if (com.shilapi.xcertplay.network.WirelessHostAddressKt.fpRadioPeerAddr(list, byName2.getIndex()) == null) {
                    z = false;
                    break;
                }
            } else {
                android.net.Network[] allNetworks = connectivityManager != null ? connectivityManager.getAllNetworks() : null;
                if (allNetworks == null) {
                    allNetworks = new android.net.Network[0];
                }
                java.util.ArrayList arrayList = new java.util.ArrayList();
                for (android.net.Network network : allNetworks) {
                    if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) != null && networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(4)) {
                        arrayList.add(network);
                    }
                }
                java.util.ArrayList arrayList2 = arrayList;
                if (!(arrayList2 instanceof java.util.Collection) || !arrayList2.isEmpty()) {
                    java.util.Iterator it = arrayList2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            android.net.Network network2 = (android.net.Network) it.next();
                            if (connectivityManager != null && (linkProperties = connectivityManager.getLinkProperties(network2)) != null && (interfaceName = linkProperties.getInterfaceName()) != null && (byName = java.net.NetworkInterface.getByName(interfaceName)) != null && byName.isUp()) {
                                java.util.List<android.net.LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(linkAddresses, "getLinkAddresses(...)");
                                java.util.List<android.net.LinkAddress> list2 = linkAddresses;
                                java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list2, 10));
                                java.util.Iterator<T> it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    arrayList3.add(((android.net.LinkAddress) it2.next()).getAddress());
                                }
                                if (com.shilapi.xcertplay.network.WirelessHostAddressKt.fpRadioPeerAddr(arrayList3, byName.getIndex()) != null) {
                                    break;
                                }
                            }
                        }
                    }
                }
                z = false;
                break;
            }
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(z));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }

    public final java.lang.Boolean stateEnabled$shared(java.lang.Integer state) {
        if (state != null) {
            int iIntValue = state.intValue();
            if (10 > iIntValue || iIntValue >= 15) {
                state = null;
            }
            if (state != null) {
                return java.lang.Boolean.valueOf(state.intValue() == 13);
            }
        }
        return null;
    }

    public final java.lang.Boolean read$shared(kotlin.jvm.functions.Function0<java.lang.Integer> state, kotlin.jvm.functions.Function0<java.lang.Boolean> enabled, kotlin.jvm.functions.Function0<? extends android.content.Intent> sticky) {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Object obj3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(enabled, "enabled");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sticky, "sticky");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(state.invoke());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.Boolean boolStateEnabled$shared = stateEnabled$shared((java.lang.Integer) obj);
        if (boolStateEnabled$shared != null) {
            boolStateEnabled$shared.booleanValue();
            return boolStateEnabled$shared;
        }
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(enabled.invoke());
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        java.lang.Boolean bool = (java.lang.Boolean) obj2;
        if (bool != null) {
            bool.booleanValue();
            return bool;
        }
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            obj3 = kotlin.Result.constructor-impl(sticky.invoke());
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            obj3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        if (kotlin.Result.isFailure-impl(obj3)) {
            obj3 = null;
        }
        android.content.Intent intent = (android.content.Intent) obj3;
        if (intent == null) {
            return null;
        }
        if (!intent.hasExtra(EXTRA_WIFI_AP_MODE) || intent.getIntExtra(EXTRA_WIFI_AP_MODE, -1) == 1) {
            return stateEnabled$shared(java.lang.Integer.valueOf(intent.getIntExtra(EXTRA_WIFI_AP_STATE, -1)));
        }
        return null;
    }
}
