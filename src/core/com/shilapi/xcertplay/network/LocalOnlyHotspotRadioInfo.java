package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LocalOnlyHotspotRadioInfo.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 &2\u00020\u0001:\u0003$%&B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0019\u001a\u00020\u0010J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\rJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\rJ$\u0010\u001e\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\u000fJ\b\u0010 \u001a\u00020\u0010H\u0002J\u0010\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0012H\u0002J\b\u0010#\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\"\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/network/LocalOnlyHotspotRadioInfo;", "Ljava/io/Closeable;", "wifi", "Landroid/net/wifi/WifiManager;", "<init>", "(Landroid/net/wifi/WifiManager;)V", "snapshot", "Lcom/shilapi/xcertplay/network/LocalOnlyHotspotRadioInfo$Snapshot;", "callback", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "unregister", "Ljava/lang/reflect/Method;", "watchedBssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "diagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lastFrequency", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/lang/Integer;", "lastClientCount", "value", "unavailableReason", "getUnavailableReason", "()Ljava/lang/String;", "start", "forBssid", "Lcom/shilapi/xcertplay/network/LocalOnlyHotspotRadioInfo$Radio;", "bssid", "settledForBssid", "watch", "onDiagnostic", "reportRadio", "reportClients", "count", "close", "Radio", "Snapshot", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocalOnlyHotspotRadioInfo implements java.io.Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Companion INSTANCE = new com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Companion(null);
    private java.lang.Object callback;
    private volatile kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> diagnostic;
    private java.lang.Integer lastClientCount;
    private java.lang.Integer lastFrequency;
    private volatile com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Snapshot snapshot;
    private java.lang.String unavailableReason;
    private java.lang.reflect.Method unregister;
    private volatile java.lang.String watchedBssid;
    private final android.net.wifi.WifiManager wifi;

    /* JADX INFO: compiled from: LocalOnlyHotspotRadioInfo.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/network/LocalOnlyHotspotRadioInfo$Radio;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frequencyMHz", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "getBssid", "()Ljava/lang/String;", "getFrequencyMHz", "()I", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Radio {
        private final java.lang.String bssid;
        private final int frequencyMHz;

        public static /* synthetic */ com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio copy$default(com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio radio, java.lang.String str, int i, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                str = radio.bssid;
            }
            if ((i2 & 2) != 0) {
                i = radio.frequencyMHz;
            }
            return radio.copy(str, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getBssid() {
            return this.bssid;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getFrequencyMHz() {
            return this.frequencyMHz;
        }

        public final com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio copy(java.lang.String bssid, int frequencyMHz) {
            return new com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio(bssid, frequencyMHz);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio)) {
                return false;
            }
            com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio radio = (com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.bssid, radio.bssid) && this.frequencyMHz == radio.frequencyMHz;
        }

        public int hashCode() {
            java.lang.String str = this.bssid;
            return ((str == null ? 0 : str.hashCode()) * 31) + java.lang.Integer.hashCode(this.frequencyMHz);
        }

        public java.lang.String toString() {
            return "Radio(bssid=" + this.bssid + ", frequencyMHz=" + this.frequencyMHz + ")";
        }

        public Radio(java.lang.String str, int i) {
            this.bssid = str;
            this.frequencyMHz = i;
        }

        public final int fpFetchFrequencyMHz() {
            return this.frequencyMHz;
        }

        public final java.lang.String getBssid() {
            return this.bssid;
        }
    }

    public LocalOnlyHotspotRadioInfo(android.net.wifi.WifiManager wifiManager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wifiManager, "wifi");
        this.wifi = wifiManager;
        this.snapshot = new com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Snapshot(kotlin.collections.CollectionsKt.emptyList(), java.lang.System.nanoTime());
    }

    /* JADX INFO: compiled from: LocalOnlyHotspotRadioInfo.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/network/LocalOnlyHotspotRadioInfo$Snapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "radios", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/network/LocalOnlyHotspotRadioInfo$Radio;", "changedNs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/util/List;J)V", "getRadios", "()Ljava/util/List;", "getChangedNs", "()J", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Snapshot {
        private final long changedNs;
        private final java.util.List<com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio> radios;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Snapshot copy$default(com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Snapshot snapshot, java.util.List list, long j, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                list = snapshot.radios;
            }
            if ((i & 2) != 0) {
                j = snapshot.changedNs;
            }
            return snapshot.copy(list, j);
        }

        public final java.util.List<com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio> component1() {
            return this.radios;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getChangedNs() {
            return this.changedNs;
        }

        public final com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Snapshot copy(java.util.List<com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio> radios, long changedNs) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(radios, "radios");
            return new com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Snapshot(radios, changedNs);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Snapshot)) {
                return false;
            }
            com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Snapshot snapshot = (com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Snapshot) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.radios, snapshot.radios) && this.changedNs == snapshot.changedNs;
        }

        public int hashCode() {
            return (this.radios.hashCode() * 31) + java.lang.Long.hashCode(this.changedNs);
        }

        public java.lang.String toString() {
            return "Snapshot(radios=" + this.radios + ", changedNs=" + this.changedNs + ")";
        }

        public Snapshot(java.util.List<com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio> list, long j) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "radios");
            this.radios = list;
            this.changedNs = j;
        }

        public final long fpFetchChangedNs() {
            return this.changedNs;
        }

        public final java.util.List<com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio> fpFetchRadios() {
            return this.radios;
        }
    }

    /* JADX INFO: renamed from: fpFetchUnavailableReason, reason: from getter */
    public final java.lang.String getUnavailableReason() {
        return this.unavailableReason;
    }

    public final void start() {
        java.lang.String simpleName;
        java.lang.Class<?> cls;
        if (android.os.Build.VERSION.SDK_INT < 33) {
            this.unavailableReason = "live hotspot channel requires Android 13 or later";
            return;
        }
        try {
            java.lang.Class<?> cls2 = java.lang.Class.forName("android.net.wifi.WifiManager$SoftApCallback");
            java.lang.reflect.Method method = android.net.wifi.WifiManager.class.getMethod("unregisterLocalOnlyHotspotSoftApCallback", cls2);
            java.lang.reflect.Method method2 = android.net.wifi.WifiManager.class.getMethod("registerLocalOnlyHotspotSoftApCallback", java.util.concurrent.Executor.class, cls2);
            java.lang.Object objNewProxyInstance = java.lang.reflect.Proxy.newProxyInstance(cls2.getClassLoader(), new java.lang.Class[]{cls2}, new java.lang.reflect.InvocationHandler() { // from class: com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo$$ExternalSyntheticLambda0
                @Override // java.lang.reflect.InvocationHandler
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.reflect.Method method3, java.lang.Object[] objArr) {
                    return com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.start$lambda$2(this.f$0, obj, method3, objArr);
                }
            });
            this.callback = objNewProxyInstance;
            this.unregister = method;
            final android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
            method2.invoke(this.wifi, new java.util.concurrent.Executor() { // from class: com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo$$ExternalSyntheticLambda1
                @Override // java.util.concurrent.Executor
                public final void execute(java.lang.Runnable runnable) {
                    handler.post(runnable);
                }
            }, objNewProxyInstance);
        } catch (java.lang.Exception e) {
            java.lang.Throwable cause = e.getCause();
            if (cause == null || (cls = cause.getClass()) == null || (simpleName = cls.getSimpleName()) == null) {
                simpleName = e.getClass().getSimpleName();
            }
            this.unavailableReason = "live hotspot channel unavailable (" + simpleName + ")";
            close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final java.lang.Object start$lambda$2(com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo localOnlyHotspotRadioInfo, java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objArr) {
        java.lang.Object obj2;
        com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio radio;
        java.lang.String name = method.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1776922004:
                    if (name.equals("toString")) {
                        return "DiPlay local hotspot radio observer";
                    }
                    break;
                case -1295482945:
                    if (name.equals("equals")) {
                        return java.lang.Boolean.valueOf(obj == (objArr != null ? kotlin.collections.ArraysKt.firstOrNull(objArr) : null));
                    }
                    break;
                case -753590585:
                    if (name.equals("onInfoChanged")) {
                        java.lang.Object objFirstOrNull = objArr != null ? kotlin.collections.ArraysKt.firstOrNull(objArr) : null;
                        java.util.List listListOfNotNull = objFirstOrNull instanceof java.util.List ? (java.util.List) objFirstOrNull : null;
                        if (listListOfNotNull == null) {
                            listListOfNotNull = kotlin.collections.CollectionsKt.listOfNotNull(objArr != null ? kotlin.collections.ArraysKt.firstOrNull(objArr) : null);
                        }
                        java.util.ArrayList arrayList = new java.util.ArrayList();
                        for (java.lang.Object obj3 : listListOfNotNull) {
                            try {
                                kotlin.Result.Companion companion = kotlin.Result.Companion;
                                if (obj3 == null) {
                                    radio = null;
                                } else {
                                    java.lang.Object objInvoke = obj3.getClass().getMethod("getFrequency", null).invoke(obj3, null);
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Number");
                                    int iIntValue = ((java.lang.Number) objInvoke).intValue();
                                    if (com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFrequencyMhzToCh(iIntValue) == null) {
                                        radio = null;
                                    } else {
                                        java.lang.Object objInvoke2 = obj3.getClass().getMethod("getBssid", null).invoke(obj3, null);
                                        radio = new com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio(objInvoke2 != null ? objInvoke2.toString() : null, iIntValue);
                                    }
                                }
                                obj2 = kotlin.Result.constructor-impl(radio);
                            } catch (java.lang.Throwable th) {
                                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                                obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                            }
                            if (kotlin.Result.isFailure-impl(obj2)) {
                                obj2 = null;
                            }
                            com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio radio2 = (com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio) obj2;
                            if (radio2 != null) {
                                arrayList.add(radio2);
                            }
                        }
                        java.util.ArrayList arrayList2 = arrayList;
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(localOnlyHotspotRadioInfo.snapshot.fpFetchRadios(), arrayList2)) {
                            localOnlyHotspotRadioInfo.snapshot = new com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Snapshot(arrayList2, java.lang.System.nanoTime());
                        }
                        localOnlyHotspotRadioInfo.fpDigestRadio();
                        return null;
                    }
                    break;
                case 147696667:
                    if (name.equals("hashCode")) {
                        return java.lang.Integer.valueOf(java.lang.System.identityHashCode(obj));
                    }
                    break;
                case 437974550:
                    if (name.equals("onConnectedClientsChanged")) {
                        java.lang.Object objLastOrNull = objArr != null ? kotlin.collections.ArraysKt.lastOrNull(objArr) : null;
                        java.util.List list = objLastOrNull instanceof java.util.List ? (java.util.List) objLastOrNull : null;
                        if (list != null) {
                            localOnlyHotspotRadioInfo.fpDigestClients(list.size());
                        }
                        return null;
                    }
                    break;
            }
        }
        return null;
    }

    public final com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio fpOpForBssid(java.lang.String str) {
        return INSTANCE.fpOpMatchingRadio(this.snapshot.fpFetchRadios(), str);
    }

    public final com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio fpOpSettledForBssid(java.lang.String str) {
        com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Snapshot snapshot = this.snapshot;
        return INSTANCE.fpOpSettledRadio(snapshot.fpFetchRadios(), str, (java.lang.System.nanoTime() - snapshot.fpFetchChangedNs()) / ((long) 1000000));
    }

    public final void watch(java.lang.String bssid, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDiagnostic) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onDiagnostic, "onDiagnostic");
        this.watchedBssid = bssid;
        this.diagnostic = onDiagnostic;
        fpDigestRadio();
    }

    private final synchronized void fpDigestRadio() {
        kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1 = this.diagnostic;
        if (function1 == null) {
            return;
        }
        com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio radioFpOpForBssid = fpOpForBssid(this.watchedBssid);
        if (radioFpOpForBssid == null) {
            return;
        }
        java.lang.Integer num = this.lastFrequency;
        int iFpFetchFrequencyMHz = radioFpOpForBssid.fpFetchFrequencyMHz();
        if (num != null && num.intValue() == iFpFetchFrequencyMHz) {
            return;
        }
        this.lastFrequency = java.lang.Integer.valueOf(radioFpOpForBssid.fpFetchFrequencyMHz());
        function1.invoke("LocalOnlyHotspot live radio frequency=" + radioFpOpForBssid.fpFetchFrequencyMHz() + "MHz channel=" + com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFrequencyMhzToCh(radioFpOpForBssid.fpFetchFrequencyMHz()));
    }

    private final synchronized void fpDigestClients(int i) {
        java.lang.Integer num = this.lastClientCount;
        if (num != null && num.intValue() == i) {
            return;
        }
        this.lastClientCount = java.lang.Integer.valueOf(i);
        kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1 = this.diagnostic;
        if (function1 != null) {
            function1.invoke("LocalOnlyHotspot associated clients=" + i);
        }
    }

    /* JADX INFO: compiled from: LocalOnlyHotspotRadioInfo.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ \u0010\f\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/network/LocalOnlyHotspotRadioInfo$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "settledRadio", "Lcom/shilapi/xcertplay/network/LocalOnlyHotspotRadioInfo$Radio;", "radios", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "unchangedMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "matchingRadio", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio fpOpSettledRadio(java.util.List<com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio> list, java.lang.String str, long j) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "radios");
            if (j >= 2000) {
                return fpOpMatchingRadio(list, str);
            }
            return null;
        }

        public final com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio fpOpMatchingRadio(java.util.List<com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio> list, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "radios");
            java.lang.Object obj = null;
            boolean z = false;
            java.lang.Object obj2 = null;
            for (java.lang.Object obj3 : list) {
                com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio radio = (com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio) obj3;
                if (str != null && kotlin.text.StringsKt.equals(radio.getBssid(), str, true) && com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFrequencyMhzToCh(radio.fpFetchFrequencyMHz()) != null) {
                    if (z) {
                        return (com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio) obj;
                    }
                    obj2 = obj3;
                    z = true;
                }
            }
            if (z) {
                obj = obj2;
            }
            return (com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio) obj;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.diagnostic = null;
        java.lang.Object obj = this.callback;
        this.callback = null;
        if (obj != null) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo localOnlyHotspotRadioInfo = this;
                java.lang.reflect.Method method = this.unregister;
                kotlin.Result.constructor-impl(method != null ? method.invoke(this.wifi, obj) : null);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
        this.unregister = null;
    }
}
