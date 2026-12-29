package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: ManualHotspotReadiness.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001Bi\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tJ\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0004H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/network/ManualHotspotReadiness;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sample", "Lkotlin/Function0;", "Lcom/shilapi/xcertplay/network/HotspotNetworkSnapshot;", com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.network.WifiScanPauseMain.PAUSE, "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nowMillis", "log", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "configuredInterface", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "await", "Lcom/shilapi/xcertplay/network/HotspotSelection;", "timeoutMillis", "lacksConfiguredInterface", "snapshot", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ManualHotspotReadiness {
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> cancelled;
    private final java.lang.String configuredInterface;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> log;
    private final kotlin.jvm.functions.Function0<java.lang.Long> nowMillis;
    private final kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> pause;
    private final kotlin.jvm.functions.Function0<com.shilapi.xcertplay.network.HotspotNetworkSnapshot> sample;

    /* JADX WARN: Multi-variable type inference failed */
    public ManualHotspotReadiness(kotlin.jvm.functions.Function0<com.shilapi.xcertplay.network.HotspotNetworkSnapshot> function0, kotlin.jvm.functions.Function0<java.lang.Boolean> function1, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> function2, kotlin.jvm.functions.Function0<java.lang.Long> function3, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function4, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "sample");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, com.shilapi.xcertplay.network.WifiScanPauseMain.PAUSE);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "nowMillis");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function4, "log");
        this.sample = function0;
        this.cancelled = function1;
        this.pause = function2;
        this.nowMillis = function3;
        this.log = function4;
        this.configuredInterface = str;
    }

    public /* synthetic */ ManualHotspotReadiness(kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function0 function1, kotlin.jvm.functions.Function1 function2, kotlin.jvm.functions.Function0 function3, kotlin.jvm.functions.Function1 function4, java.lang.String str, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function1, function2, (i & 8) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.ManualHotspotReadiness$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return java.lang.Long.valueOf(com.shilapi.xcertplay.network.ManualHotspotReadiness._init_$lambda$0());
            }
        } : function3, (i & 16) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ManualHotspotReadiness$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.ManualHotspotReadiness._init_$lambda$1((java.lang.String) obj);
            }
        } : function4, (i & 32) != 0 ? null : str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long _init_$lambda$0() {
        return java.lang.System.nanoTime() / ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$1(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final com.shilapi.xcertplay.network.HotspotSelection await(long timeoutMillis) throws java.io.InterruptedIOException, com.shilapi.xcertplay.network.WirelessStartupException {
        long jLongValue = ((java.lang.Number) this.nowMillis.invoke()).longValue() + timeoutMillis;
        com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCause = null;
        int i = 0;
        com.shilapi.xcertplay.network.HotspotNetworkSnapshot hotspotNetworkSnapshot = null;
        com.shilapi.xcertplay.network.HotspotSelection hotspotSelection = null;
        while (!((java.lang.Boolean) this.cancelled.invoke()).booleanValue()) {
            if (((java.lang.Number) this.nowMillis.invoke()).longValue() >= jLongValue) {
                com.shilapi.xcertplay.network.WirelessStartupFailure wirelessStartupFailure = com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_NOT_READY;
                if (hotspotNetworkSnapshot != null && fpOpLacksConfiguredInterface(hotspotNetworkSnapshot)) {
                    connectionFailureCause = com.shilapi.xcertplay.orchestration.ConnectionFailureCause.HOTSPOT_INTERFACE_NOT_FOUND;
                }
                throw new com.shilapi.xcertplay.network.WirelessStartupException(wirelessStartupFailure, "Hotspot network is not ready", connectionFailureCause);
            }
            hotspotNetworkSnapshot = (com.shilapi.xcertplay.network.HotspotNetworkSnapshot) this.sample.invoke();
            com.shilapi.xcertplay.network.HotspotSelection hotspotSelectionFpSelectApInterface = com.shilapi.xcertplay.network.ManualHotspotReadinessKt.fpSelectApInterface(hotspotNetworkSnapshot, this.log);
            if (((java.lang.Boolean) this.cancelled.invoke()).booleanValue()) {
                throw new java.io.InterruptedIOException("Hotspot readiness cancelled");
            }
            i = (hotspotSelectionFpSelectApInterface == null || hotspotSelection == null || !hotspotSelection.fpSameAddr(hotspotSelectionFpSelectApInterface)) ? 1 : i + 1;
            if (hotspotSelectionFpSelectApInterface != null && i >= 3 && ((java.lang.Number) this.nowMillis.invoke()).longValue() < jLongValue) {
                this.log.invoke("hotspot interface confirmed iface=" + hotspotSelectionFpSelectApInterface.getName() + " index=" + hotspotSelectionFpSelectApInterface.getIndex() + " atMs=" + this.nowMillis.invoke());
                return hotspotSelectionFpSelectApInterface;
            }
            this.pause.invoke(java.lang.Long.valueOf(java.lang.Math.min(250L, kotlin.ranges.RangesKt.coerceAtLeast(jLongValue - ((java.lang.Number) this.nowMillis.invoke()).longValue(), 1L))));
            hotspotSelection = hotspotSelectionFpSelectApInterface;
        }
        throw new java.io.InterruptedIOException("Hotspot readiness cancelled");
    }

    private final boolean fpOpLacksConfiguredInterface(com.shilapi.xcertplay.network.HotspotNetworkSnapshot hotspotNetworkSnapshot) {
        java.lang.String string;
        java.lang.String str = this.configuredInterface;
        if (str != null && (string = kotlin.text.StringsKt.trim(str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null && kotlin.jvm.internal.Intrinsics.areEqual(hotspotNetworkSnapshot.fpFetchApEnabled(), true) && !hotspotNetworkSnapshot.getInterfaces().isEmpty()) {
                java.util.List<com.shilapi.xcertplay.network.HotspotInterfaceSnapshot> interfaces = hotspotNetworkSnapshot.getInterfaces();
                if (!(interfaces instanceof java.util.Collection) || !interfaces.isEmpty()) {
                    java.util.Iterator<T> it = interfaces.iterator();
                    while (it.hasNext()) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.network.HotspotInterfaceSnapshot) it.next()).getName(), string)) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }
}
