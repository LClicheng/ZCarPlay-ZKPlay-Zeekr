package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LocalOnlyHotspotManager.kt */
@kotlin.Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 n2\u00020\u0001:\u0004klmnB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0007H\u0002J\u0017\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$H\u0002¢\u0006\u0002\u0010%J2\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u001fH\u0002J\b\u0010/\u001a\u00020\u0007H\u0016J\u0010\u00100\u001a\u00020$2\u0006\u0010-\u001a\u00020\u0012H\u0002J$\u00101\u001a\u00060\u0014R\u00020\u000e2\u0006\u0010-\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0014\u00102\u001a\u00060\u0016R\u00020\u000e2\u0006\u0010-\u001a\u00020\u0012H\u0002J\u0014\u00103\u001a\u00020,2\n\u0010\u0013\u001a\u00060\u0014R\u00020\u000eH\u0002J\u0010\u00104\u001a\u00020,2\u0006\u0010+\u001a\u000205H\u0003J\u0010\u00106\u001a\u00020,2\u0006\u0010+\u001a\u000207H\u0002J\u001c\u00108\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0006092\u0006\u0010+\u001a\u000205H\u0003J\u001c\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0006092\u0006\u0010+\u001a\u000205H\u0003J\u0010\u0010;\u001a\u00020\"2\u0006\u0010+\u001a\u000207H\u0002J\u0018\u0010<\u001a\u00020\u00062\u0006\u0010+\u001a\u0002072\u0006\u0010=\u001a\u00020\"H\u0002J\u0018\u0010>\u001a\u00020\u00062\u0006\u0010+\u001a\u0002052\u0006\u0010=\u001a\u00020\"H\u0003J>\u0010?\u001a\u00020*2\b\u0010@\u001a\u0004\u0018\u00010A2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00060C2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060C2\u0006\u0010-\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u001fH\u0002J0\u0010E\u001a\u0004\u0018\u00010F2\b\u0010@\u001a\u0004\u0018\u00010A2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00060C2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060CH\u0002J\u000e\u0010G\u001a\b\u0012\u0004\u0012\u00020F0HH\u0002J\u000e\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00060CH\u0002J\u0012\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060C*\u00020FH\u0002J\u000e\u0010K\u001a\u0004\u0018\u00010\u0006*\u00020FH\u0002J\u000e\u0010L\u001a\u0004\u0018\u00010M*\u00020FH\u0002J\u0010\u0010N\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0012H\u0002J\u0010\u0010O\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0012H\u0002J\u001e\u0010P\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0018\u00010\u0016R\u00020\u000eH\u0002J\u0010\u0010Q\u001a\u00020\u00072\u0006\u0010R\u001a\u00020\u001fH\u0002J\u0010\u0010S\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u0010T\u001a\u00020\u00062\b\u0010U\u001a\u0004\u0018\u00010\u0006H\u0002J\u001a\u0010V\u001a\u00020\u00062\u0006\u0010W\u001a\u00020X2\b\u0010U\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020\"H\u0003J\u0010\u0010[\u001a\u00020X2\u0006\u0010+\u001a\u000207H\u0002J\u0018\u0010\\\u001a\u00020\"2\u0006\u0010=\u001a\u00020\"2\u0006\u0010]\u001a\u00020\u0006H\u0002J \u0010\\\u001a\u00020\"2\u0006\u0010=\u001a\u00020\"2\u0006\u0010]\u001a\u00020\u00062\u0006\u0010^\u001a\u00020\u001aH\u0002J\f\u0010_\u001a\u00020\u0006*\u00020AH\u0002J\u0012\u0010`\u001a\u0004\u0018\u00010A2\u0006\u0010U\u001a\u00020\u0006H\u0002J\u000e\u0010a\u001a\u0004\u0018\u00010\u0006*\u00020bH\u0002J\u0010\u0010c\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\"H\u0002J\u0010\u0010e\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\"H\u0002J\u0014\u0010f\u001a\u0004\u0018\u00010\u00062\b\u0010U\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010g\u001a\u00020\u00062\u0006\u0010h\u001a\u00020\"H\u0002J\u0016\u0010i\u001a\u00020\u00072\f\u0010j\u001a\b\u0018\u00010\u0016R\u00020\u000eH\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0018\u00010\u0014R\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0018\u00010\u0016R\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006o"}, d2 = {"Lcom/shilapi/xcertplay/network/LocalOnlyHotspotManager;", "Lcom/shilapi/xcertplay/network/WirelessHotspotManager;", "context", "Landroid/content/Context;", "onDiagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "connectivityManager", "Landroid/net/ConnectivityManager;", "kotlin.jvm.PlatformType", "wifiManager", "Landroid/net/wifi/WifiManager;", "stateLock", "Ljava/lang/Object;", "startAttempt", "Lcom/shilapi/xcertplay/network/LocalOnlyHotspotManager$StartAttempt;", "reservation", "Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;", "multicastLock", "Landroid/net/wifi/WifiManager$MulticastLock;", "radioObserver", "Lcom/shilapi/xcertplay/network/LocalOnlyHotspotRadioInfo;", "stopped", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "closed", "start", "Lcom/shilapi/xcertplay/network/WirelessHotspotInfo;", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "disconnectTwoPointFourStation", "requestHotspot", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "callback", "Landroid/net/wifi/WifiManager$LocalOnlyHotspotCallback;", "(Landroid/net/wifi/WifiManager$LocalOnlyHotspotCallback;)Ljava/lang/Integer;", "awaitRadioInfo", "Lcom/shilapi/xcertplay/network/LocalOnlyHotspotRadioInfo$Radio;", "observer", "ap", "Lcom/shilapi/xcertplay/network/LocalOnlyHotspotManager$ApInterface;", "configuration", "Lcom/shilapi/xcertplay/network/LocalOnlyHotspotManager$HotspotConfiguration;", "attempt", "deadlineNanos", "close", "createCallback", "awaitStart", "acquireMulticastLock", "readConfiguration", "readSoftApConfiguration", "Landroid/net/wifi/SoftApConfiguration;", "readWifiConfiguration", "Landroid/net/wifi/WifiConfiguration;", "readConfiguredChannel", "Lkotlin/Pair;", "readLegacySoftApChannel", "readWifiConfigurationChannel", "readWifiConfigurationBandLabel", "channel", "readLegacySoftApBandLabel", "awaitApInterface", "bssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "previousAddresses", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "previousUpstreams", "findInterface", "Ljava/net/NetworkInterface;", "activeInterfaces", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "upstreamInterfaceNames", "siteLocalIpv4Addresses", "interfaceBssid", "hotspotAddress", "Ljava/net/InetAddress;", "ensureStartActive", "ensureStartActiveLocked", "cleanupFailedStart", "waitNanos", "nanos", "deadlineAfter", "validateSsid", "value", "validatePassphrase", "security", "Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;", "mapSoftApSecurity", "securityType", "mapWifiConfigurationSecurity", "requireChannel", "source", "allowAuto", "toMacAddressString", "parseMacAddress", "toEui64MacAddress", "Ljava/net/Inet6Address;", "softApBandLabel", "band", "legacyBandLabel", "unquote", "failureReason", "reason", "releaseMulticastLock", "lock", "StartAttempt", "HotspotConfiguration", "ApInterface", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocalOnlyHotspotManager implements com.shilapi.xcertplay.network.WirelessHotspotManager {
    private static final com.shilapi.xcertplay.network.LocalOnlyHotspotManager.Companion Companion = new com.shilapi.xcertplay.network.LocalOnlyHotspotManager.Companion(null);
    private static final long INTERFACE_POLL_NANOS = java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(100);

    @java.lang.Deprecated
    public static final java.lang.String MULTICAST_LOCK_TAG = "xcertplay-local-only-hotspot-mdns";

    @java.lang.Deprecated
    public static final long NANOS_PER_MILLISECOND = 1000000;
    private boolean closed;
    private final android.net.ConnectivityManager connectivityManager;
    private android.net.wifi.WifiManager.MulticastLock multicastLock;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onDiagnostic;
    private com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo radioObserver;
    private android.net.wifi.WifiManager.LocalOnlyHotspotReservation reservation;
    private com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt startAttempt;
    private final java.lang.Object stateLock;
    private boolean stopped;
    private final android.net.wifi.WifiManager wifiManager;

    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public java.lang.String connectionDiagnosticSnapshot() {
        return super.connectionDiagnosticSnapshot();
    }

    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public void onCarPlayConfirmed() {
        super.onCarPlayConfirmed();
    }

    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public void validateReady() {
        super.validateReady();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LocalOnlyHotspotManager(android.content.Context context, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onDiagnostic");
        this.onDiagnostic = function1;
        this.connectivityManager = (android.net.ConnectivityManager) context.getApplicationContext().getSystemService(android.net.ConnectivityManager.class);
        android.net.wifi.WifiManager wifiManager = (android.net.wifi.WifiManager) context.getApplicationContext().getSystemService(android.net.wifi.WifiManager.class);
        if (wifiManager == null) {
            throw new java.lang.IllegalStateException("WifiManager is unavailable");
        }
        this.wifiManager = wifiManager;
        this.stateLock = new java.lang.Object();
    }

    public /* synthetic */ LocalOnlyHotspotManager(android.content.Context context, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.LocalOnlyHotspotManager$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.LocalOnlyHotspotManager._init_$lambda$0((java.lang.String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x02ab  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.shilapi.xcertplay.network.LocalOnlyHotspotManager] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.shilapi.xcertplay.network.LocalOnlyHotspotManager] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.shilapi.xcertplay.network.LocalOnlyHotspotManager] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo] */
    /* JADX WARN: Type inference failed for: r2v20, types: [com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public com.shilapi.xcertplay.network.WirelessHotspotInfo start(long timeoutMillis) throws java.lang.Throwable {
        android.net.wifi.WifiManager.MulticastLock multicastLock;
        boolean z;
        boolean z2;
        boolean z3;
        java.lang.String bandLabel;
        ?? r1 = this;
        if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            throw new java.lang.IllegalStateException("LocalOnlyHotspotManager.start must not run on the main thread".toString());
        }
        if (timeoutMillis <= 0) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must be positive".toString());
        }
        com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt startAttempt = new com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt();
        synchronized (r1.stateLock) {
            if (r1.closed) {
                throw new java.lang.IllegalStateException("LocalOnlyHotspotManager is closed".toString());
            }
            if (r1.startAttempt != null || r1.reservation != null) {
                throw new java.lang.IllegalStateException("A LocalOnlyHotspot is already starting or active".toString());
            }
            r1.startAttempt = startAttempt;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo localOnlyHotspotRadioInfo = new com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo(r1.wifiManager);
        long jFpOpDeadlineAfter = fpOpDeadlineAfter(timeoutMillis);
        java.util.List<java.net.NetworkInterface> listFpLiveInterfaces = r1.fpLiveInterfaces();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator it = listFpLiveInterfaces.iterator();
        while (it.hasNext()) {
            kotlin.collections.CollectionsKt.addAll(arrayList, r1.fpSiteNativeIpv4Addresses((java.net.NetworkInterface) it.next()));
        }
        java.util.ArrayList arrayList2 = arrayList;
        java.util.Set set = kotlin.collections.CollectionsKt.toSet(arrayList2);
        java.util.Set<java.lang.String> setFpOpUpstreamInterfaceNames = r1.fpOpUpstreamInterfaceNames();
        try {
            try {
                try {
                    r1.fpGuardLaunchLive(startAttempt);
                    r1.onDiagnostic.invoke("LocalOnlyHotspot starting with Wi-Fi client enabled=" + r1.wifiManager.isWifiEnabled());
                    r1.fpDetachTwoPointFourStation();
                    java.lang.Integer numFpReqAp = r1.fpReqAp(r1.fpSpawnCb(startAttempt));
                    try {
                        android.net.wifi.WifiManager.LocalOnlyHotspotReservation localOnlyHotspotReservationFpAwaitLaunch = r1.fpAwaitLaunch(startAttempt, jFpOpDeadlineAfter, timeoutMillis);
                        startAttempt = startAttempt;
                        localOnlyHotspotRadioInfo.start();
                        android.net.wifi.WifiManager.MulticastLock multicastLockFpAcquireMulticastSeal = r1.fpAcquireMulticastSeal(startAttempt);
                        try {
                            com.shilapi.xcertplay.network.LocalOnlyHotspotManager.HotspotConfiguration hotspotConfigurationFpScanSpec = r1.fpScanSpec(localOnlyHotspotReservationFpAwaitLaunch);
                            r1.onDiagnostic.invoke("LocalOnlyHotspot reservation band=" + hotspotConfigurationFpScanSpec.getBandLabel() + " channel=" + hotspotConfigurationFpScanSpec.getChannel());
                            com.shilapi.xcertplay.network.LocalOnlyHotspotManager.ApInterface apInterfaceFpOpAwaitApInterface = r1.fpOpAwaitApInterface(hotspotConfigurationFpScanSpec.getBssidBytes(), set, setFpOpUpstreamInterfaceNames, startAttempt, jFpOpDeadlineAfter);
                            r1 = this;
                            arrayList2 = localOnlyHotspotRadioInfo;
                            try {
                                com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio radioFpAwaitRadioMeta = r1.fpAwaitRadioMeta(arrayList2, apInterfaceFpOpAwaitApInterface, hotspotConfigurationFpScanSpec, startAttempt, jFpOpDeadlineAfter);
                                if (radioFpAwaitRadioMeta != null) {
                                    try {
                                        int iFpFetchFrequencyMHz = radioFpAwaitRadioMeta.fpFetchFrequencyMHz();
                                        z3 = !(5160 <= iFpFetchFrequencyMHz && iFpFetchFrequencyMHz < 5896);
                                    } catch (java.lang.Exception e) {
                                        e = e;
                                        multicastLock = multicastLockFpAcquireMulticastSeal;
                                    } catch (java.lang.Throwable th) {
                                        th = th;
                                        z2 = false;
                                        if (!z2) {
                                            arrayList2.close();
                                        }
                                        throw th;
                                    }
                                } else {
                                    z3 = !kotlin.jvm.internal.Intrinsics.areEqual(hotspotConfigurationFpScanSpec.getBandLabel(), "5 GHz");
                                }
                                if (z3) {
                                    z = false;
                                    try {
                                        throw new java.io.IOException("This firmware did not provide the requested 5 GHz local hotspot; choose Wi-Fi Direct or Car hotspot");
                                    } catch (java.lang.Exception e2) {
                                        e = e2;
                                    } catch (java.lang.Throwable th2) {
                                        th = th2;
                                        z2 = z;
                                        if (!z2) {
                                            arrayList2.close();
                                        }
                                        throw th;
                                    }
                                } else {
                                    synchronized (r1.stateLock) {
                                        try {
                                            r1.fpGuardLaunchLiveLocked(startAttempt);
                                            r1.reservation = localOnlyHotspotReservationFpAwaitLaunch;
                                            r1.multicastLock = multicastLockFpAcquireMulticastSeal;
                                            r1.radioObserver = arrayList2;
                                            try {
                                                r1.startAttempt = null;
                                                r1.stopped = false;
                                                try {
                                                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                                                    try {
                                                        java.lang.String bssid = apInterfaceFpOpAwaitApInterface.getBssid();
                                                        if (bssid == null) {
                                                            try {
                                                                bssid = hotspotConfigurationFpScanSpec.getBssid();
                                                            } catch (java.lang.Exception e3) {
                                                                e = e3;
                                                                multicastLock = null;
                                                            } catch (java.lang.Throwable th3) {
                                                                th = th3;
                                                                z2 = true;
                                                                if (!z2) {
                                                                    arrayList2.close();
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                        arrayList2.watch(bssid, r1.onDiagnostic);
                                                        int iIntValue = 36;
                                                        if (radioFpAwaitRadioMeta != null) {
                                                            java.lang.Integer numFpWlanFrequencyMhzToCh = com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFrequencyMhzToCh(radioFpAwaitRadioMeta.fpFetchFrequencyMHz());
                                                            if (numFpWlanFrequencyMhzToCh != null) {
                                                                iIntValue = numFpWlanFrequencyMhzToCh.intValue();
                                                            } else {
                                                                numFpWlanFrequencyMhzToCh = java.lang.Integer.valueOf(hotspotConfigurationFpScanSpec.getChannel());
                                                                if (!(numFpWlanFrequencyMhzToCh.intValue() > 0)) {
                                                                    numFpWlanFrequencyMhzToCh = null;
                                                                }
                                                                if (numFpWlanFrequencyMhzToCh != null) {
                                                                    iIntValue = numFpWlanFrequencyMhzToCh.intValue();
                                                                } else if (numFpReqAp != null) {
                                                                    iIntValue = numFpReqAp.intValue();
                                                                }
                                                            }
                                                        } else if (hotspotConfigurationFpScanSpec.getChannel() > 0) {
                                                            iIntValue = hotspotConfigurationFpScanSpec.getChannel();
                                                        } else if (numFpReqAp != null) {
                                                            iIntValue = numFpReqAp.intValue();
                                                        }
                                                        int i = iIntValue;
                                                        if (radioFpAwaitRadioMeta == null && hotspotConfigurationFpScanSpec.getChannel() == 0) {
                                                            r1.onDiagnostic.invoke("LocalOnlyHotspot: advertising channel " + i + " (band " + hotspotConfigurationFpScanSpec.getBandLabel() + ") without live verification");
                                                        }
                                                        boolean z4 = false;
                                                        java.lang.String ssid = hotspotConfigurationFpScanSpec.getSsid();
                                                        java.lang.String passphrase = hotspotConfigurationFpScanSpec.getPassphrase();
                                                        com.shilapi.xcertplay.transport.Iap2WirelessSecurity security = hotspotConfigurationFpScanSpec.getSecurity();
                                                        java.lang.Integer numValueOf = radioFpAwaitRadioMeta != null ? java.lang.Integer.valueOf(radioFpAwaitRadioMeta.fpFetchFrequencyMHz()) : null;
                                                        java.lang.String bssid2 = apInterfaceFpOpAwaitApInterface.getBssid();
                                                        if (bssid2 == null) {
                                                            bssid2 = hotspotConfigurationFpScanSpec.getBssid();
                                                        }
                                                        java.lang.String name = apInterfaceFpOpAwaitApInterface.getName();
                                                        java.net.InetAddress hostAddress = apInterfaceFpOpAwaitApInterface.getHostAddress();
                                                        java.lang.Integer numValueOf2 = radioFpAwaitRadioMeta != null ? java.lang.Integer.valueOf(radioFpAwaitRadioMeta.fpFetchFrequencyMHz()) : null;
                                                        if (numValueOf2 != null && new kotlin.ranges.IntRange(2412, 2484).contains(numValueOf2.intValue())) {
                                                            bandLabel = "2.4 GHz";
                                                        } else {
                                                            if (numValueOf2 != null && new kotlin.ranges.IntRange(5160, 5895).contains(numValueOf2.intValue())) {
                                                                bandLabel = "5 GHz";
                                                            } else {
                                                                kotlin.ranges.IntRange intRange = new kotlin.ranges.IntRange(5955, 7115);
                                                                if (numValueOf2 != null && intRange.contains(numValueOf2.intValue())) {
                                                                    z4 = true;
                                                                }
                                                                bandLabel = z4 ? "6 GHz" : hotspotConfigurationFpScanSpec.getBandLabel();
                                                            }
                                                        }
                                                        return new com.shilapi.xcertplay.network.WirelessHotspotInfo(ssid, passphrase, security, i, numValueOf, bssid2, name, hostAddress, bandLabel, com.shilapi.xcertplay.network.WirelessHotspotBackend.LOCAL_ONLY_HOTSPOT, null, null, 3072, null);
                                                    } catch (java.lang.Exception e4) {
                                                        e = e4;
                                                        multicastLock = null;
                                                    } catch (java.lang.Throwable th4) {
                                                        th = th4;
                                                        z2 = true;
                                                    }
                                                } catch (java.lang.Throwable th5) {
                                                    th = th5;
                                                    multicastLock = null;
                                                    try {
                                                        throw th;
                                                    } catch (java.lang.Exception e5) {
                                                        e = e5;
                                                    }
                                                }
                                            } catch (java.lang.Throwable th6) {
                                                th = th6;
                                                multicastLock = multicastLockFpAcquireMulticastSeal;
                                            }
                                        } catch (java.lang.Throwable th7) {
                                            th = th7;
                                            multicastLock = multicastLockFpAcquireMulticastSeal;
                                        }
                                    }
                                }
                            } catch (java.lang.Exception e6) {
                                e = e6;
                                z = false;
                            } catch (java.lang.Throwable th8) {
                                th = th8;
                                z = false;
                                z2 = z;
                                if (!z2) {
                                    arrayList2.close();
                                }
                                throw th;
                            }
                        } catch (java.lang.Exception e7) {
                            e = e7;
                        }
                        multicastLock = multicastLockFpAcquireMulticastSeal;
                    } catch (java.lang.Exception e8) {
                        e = e8;
                        startAttempt = startAttempt;
                        multicastLock = null;
                    }
                } catch (java.lang.Throwable th9) {
                    th = th9;
                }
            } catch (java.lang.Throwable th10) {
                th = th10;
                arrayList2 = localOnlyHotspotRadioInfo;
            }
        } catch (java.lang.Exception e9) {
            e = e9;
        }
        r1.fpReclaimFailedLaunch(startAttempt, multicastLock);
        throw e;
    }

    private final void fpDetachTwoPointFourStation() {
        java.lang.Object obj;
        int frequency;
        java.lang.Object obj2;
        int i = android.os.Build.VERSION.SDK_INT;
        if (30 > i || i >= 33) {
            return;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.LocalOnlyHotspotManager localOnlyHotspotManager = this;
            obj = kotlin.Result.constructor-impl(this.wifiManager.getConnectionInfo());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        android.net.wifi.WifiInfo wifiInfo = (android.net.wifi.WifiInfo) obj;
        if (wifiInfo != null && wifiInfo.getSupplicantState() == android.net.wifi.SupplicantState.COMPLETED && 2412 <= (frequency = wifiInfo.getFrequency()) && frequency < 2485) {
            this.onDiagnostic.invoke("LocalOnlyHotspot: car Wi-Fi client is associated on " + wifiInfo.getFrequency() + " MHz (2.4 GHz); disconnecting it so the hotspot can use 5 GHz");
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.LocalOnlyHotspotManager localOnlyHotspotManager2 = this;
                obj2 = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(this.wifiManager.disconnect()));
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            java.lang.Throwable th3 = kotlin.Result.exceptionOrNull-impl(obj2);
            if (th3 != null) {
                this.onDiagnostic.invoke("LocalOnlyHotspot: could not disconnect the Wi-Fi client (" + th3.getClass().getSimpleName() + "); if the hotspot lands on 2.4 GHz, turn the car's Wi-Fi switch off");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00e3  */
    private final java.lang.Integer fpReqAp(android.net.wifi.WifiManager.LocalOnlyHotspotCallback localOnlyHotspotCallback) throws java.io.IOException {
        java.lang.Object obj;
        int iIntValue;
        java.lang.Integer numFpWlanFrequencyMhzToCh;
        final android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
        java.util.concurrent.Executor executor = new java.util.concurrent.Executor() { // from class: com.shilapi.xcertplay.network.LocalOnlyHotspotManager$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Executor
            public final void execute(java.lang.Runnable runnable) {
                handler.post(runnable);
            }
        };
        if (android.os.Build.VERSION.SDK_INT == 33 || android.os.Build.VERSION.SDK_INT >= 36) {
            try {
                android.net.wifi.SoftApConfiguration.Builder builder = new android.net.wifi.SoftApConfiguration.Builder();
                java.lang.reflect.Method method = android.net.wifi.SoftApConfiguration.Builder.class.getMethod("setSsid", java.lang.String.class);
                java.lang.String string = java.util.UUID.randomUUID().toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                method.invoke(builder, "ZCarPlay-" + kotlin.text.StringsKt.take(string, 6));
                java.lang.reflect.Method method2 = android.net.wifi.SoftApConfiguration.Builder.class.getMethod("setPassphrase", java.lang.String.class, java.lang.Integer.TYPE);
                java.lang.String string2 = java.util.UUID.randomUUID().toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                method2.invoke(builder, kotlin.text.StringsKt.take(kotlin.text.StringsKt.replace$default(string2, "-", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, false, 4, (java.lang.Object) null), 20), 1);
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.network.LocalOnlyHotspotManager localOnlyHotspotManager = this;
                    android.net.wifi.WifiInfo connectionInfo = this.wifiManager.getConnectionInfo();
                    obj = kotlin.Result.constructor-impl(connectionInfo != null ? java.lang.Integer.valueOf(connectionInfo.getFrequency()) : null);
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = null;
                }
                java.lang.Integer num = (java.lang.Integer) obj;
                if (num == null) {
                    iIntValue = 36;
                } else {
                    int iIntValue2 = num.intValue();
                    if (5160 > iIntValue2 || iIntValue2 >= 5896) {
                        num = null;
                    }
                    if (num == null || (numFpWlanFrequencyMhzToCh = com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFrequencyMhzToCh(num.intValue())) == null) {
                        iIntValue = 36;
                    } else {
                        iIntValue = numFpWlanFrequencyMhzToCh.intValue();
                    }
                }
                try {
                    android.net.wifi.SoftApConfiguration.Builder.class.getMethod("setChannel", java.lang.Integer.TYPE, java.lang.Integer.TYPE).invoke(builder, java.lang.Integer.valueOf(iIntValue), 2);
                } catch (java.lang.NoSuchMethodException unused) {
                    android.net.wifi.SoftApConfiguration.Builder.class.getMethod("setBand", java.lang.Integer.TYPE).invoke(builder, 2);
                }
                android.net.wifi.WifiManager.class.getMethod(android.os.Build.VERSION.SDK_INT >= 36 ? "startLocalOnlyHotspotWithConfiguration" : "startLocalOnlyHotspot", android.net.wifi.SoftApConfiguration.class, java.util.concurrent.Executor.class, android.net.wifi.WifiManager.LocalOnlyHotspotCallback.class).invoke(this.wifiManager, builder.build(), executor, localOnlyHotspotCallback);
                return java.lang.Integer.valueOf(iIntValue);
            } catch (java.lang.ReflectiveOperationException e) {
                if (e.getCause() != null && !(e.getCause() instanceof java.lang.SecurityException) && !(e.getCause() instanceof java.lang.UnsupportedOperationException)) {
                    throw new java.io.IOException("LocalOnlyHotspot custom startup failed", e.getCause());
                }
            } catch (java.lang.SecurityException unused2) {
            }
        }
        this.wifiManager.startLocalOnlyHotspot(localOnlyHotspotCallback, handler);
        return null;
    }

    private final com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio fpAwaitRadioMeta(com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo localOnlyHotspotRadioInfo, com.shilapi.xcertplay.network.LocalOnlyHotspotManager.ApInterface apInterface, com.shilapi.xcertplay.network.LocalOnlyHotspotManager.HotspotConfiguration hotspotConfiguration, com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt startAttempt, long j) throws java.io.IOException {
        com.shilapi.xcertplay.network.LegacyHotspotRadio.Settled settled = new com.shilapi.xcertplay.network.LegacyHotspotRadio.Settled();
        long jNanoTime = java.lang.System.nanoTime();
        while (true) {
            fpGuardLaunchLive(startAttempt);
            java.lang.String bssid = apInterface.getBssid();
            if (bssid == null) {
                bssid = hotspotConfiguration.getBssid();
            }
            com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio radioFpOpSettledForBssid = localOnlyHotspotRadioInfo.fpOpSettledForBssid(bssid);
            if (radioFpOpSettledForBssid != null) {
                return radioFpOpSettledForBssid;
            }
            java.lang.String unavailableReason = localOnlyHotspotRadioInfo.getUnavailableReason();
            if (unavailableReason != null) {
                if (hotspotConfiguration.getChannel() > 0) {
                    return null;
                }
                if (android.os.Build.VERSION.SDK_INT < 33) {
                    com.shilapi.xcertplay.network.LegacyHotspotRadio.Reading reading = com.shilapi.xcertplay.network.LegacyHotspotRadio.INSTANCE.read(apInterface.getName(), hotspotConfiguration.getBandLabel());
                    java.lang.Integer numObserve = settled.observe(reading.fpFetchFrequencyMHz(), java.lang.System.nanoTime() / ((long) 1000000));
                    if (numObserve != null) {
                        this.onDiagnostic.invoke("LocalOnlyHotspot legacy AP radio iface=" + apInterface.getName() + " frequency=" + numObserve + "MHz channel=" + com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFrequencyMhzToCh(numObserve.intValue()));
                        java.lang.String bssid2 = apInterface.getBssid();
                        if (bssid2 == null) {
                            bssid2 = hotspotConfiguration.getBssid();
                        }
                        return new com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo.Radio(bssid2, numObserve.intValue());
                    }
                    if (java.lang.System.nanoTime() - jNanoTime >= java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(kotlin.jvm.internal.Intrinsics.areEqual(hotspotConfiguration.getBandLabel(), "5 GHz") ? 1500L : com.shilapi.xcertplay.LrcParser.MIN_SPAN_MILLIS)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(hotspotConfiguration.getBandLabel(), "5 GHz")) {
                            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = this.onDiagnostic;
                            java.lang.String error = reading.getError();
                            function1.invoke("LocalOnlyHotspot: 5 GHz band confirmed by configuration; live channel unreadable (" + (error != null ? error : "radio did not settle") + "); advertising the requested channel without live verification");
                            return null;
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(hotspotConfiguration.getBandLabel(), "2.4 GHz")) {
                            if (android.os.Build.VERSION.SDK_INT < 30) {
                                throw new java.io.IOException("LocalOnlyHotspot: this Android 10 firmware always places the local hotspot on 2.4 GHz; use the Car hotspot or Wi-Fi Direct");
                            }
                            throw new java.io.IOException("LocalOnlyHotspot: this firmware placed the hotspot on 2.4 GHz while the car's Wi-Fi client was using a 2.4 GHz network; turn the car's Wi-Fi client off and try again, or choose the Car hotspot");
                        }
                        int i = android.os.Build.VERSION.SDK_INT;
                        java.lang.String error2 = reading.getError();
                        throw new java.io.IOException("LocalOnlyHotspot: Android " + i + " cannot read the AP channel (" + (error2 != null ? error2 : "radio did not settle") + "); choose a 5 GHz Car hotspot or Wi-Fi Direct");
                    }
                } else {
                    throw new java.io.IOException("LocalOnlyHotspot: " + unavailableReason + "; cannot advertise automatic channel 0 to CarPlay");
                }
            }
            long jNanoTime2 = j - java.lang.System.nanoTime();
            if (jNanoTime2 <= 0) {
                throw new java.io.IOException("LocalOnlyHotspot did not report its live channel; cannot advertise automatic channel 0 to CarPlay");
            }
            try {
                java.util.concurrent.TimeUnit.NANOSECONDS.sleep(java.lang.Math.min(jNanoTime2, INTERFACE_POLL_NANOS));
            } catch (java.lang.InterruptedException e) {
                java.lang.Thread.currentThread().interrupt();
                throw new java.io.IOException("Interrupted while waiting for the LocalOnlyHotspot channel", e);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.stateLock) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt startAttempt = this.startAttempt;
            if (startAttempt != null) {
                startAttempt.fpAssignStopped(true);
            }
            this.stateLock.notifyAll();
            android.net.wifi.WifiManager.LocalOnlyHotspotReservation localOnlyHotspotReservation = this.reservation;
            android.net.wifi.WifiManager.MulticastLock multicastLock = this.multicastLock;
            com.shilapi.xcertplay.network.LocalOnlyHotspotRadioInfo localOnlyHotspotRadioInfo = this.radioObserver;
            this.radioObserver = null;
            this.reservation = null;
            this.multicastLock = null;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            fpDropMulticastSeal(multicastLock);
            if (localOnlyHotspotRadioInfo != null) {
                localOnlyHotspotRadioInfo.close();
            }
            if (localOnlyHotspotReservation != null) {
                localOnlyHotspotReservation.close();
            }
        }
    }

    private final android.net.wifi.WifiManager.LocalOnlyHotspotCallback fpSpawnCb(final com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt startAttempt) {
        return new android.net.wifi.WifiManager.LocalOnlyHotspotCallback() { // from class: com.shilapi.xcertplay.network.LocalOnlyHotspotManager$createCallback$1
            @Override // android.net.wifi.WifiManager.LocalOnlyHotspotCallback
            public void onStarted(android.net.wifi.WifiManager.LocalOnlyHotspotReservation reservation) {
                boolean z;
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reservation, "reservation");
                java.lang.Object obj = this.this$0.stateLock;
                com.shilapi.xcertplay.network.LocalOnlyHotspotManager localOnlyHotspotManager = this.this$0;
                com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt startAttempt2 = startAttempt;
                synchronized (obj) {
                    if (localOnlyHotspotManager.closed || localOnlyHotspotManager.startAttempt != startAttempt2 || startAttempt2.getStopped() || startAttempt2.getReservation() != null) {
                        z = true;
                    } else {
                        startAttempt2.fpAssignReservation(reservation);
                        localOnlyHotspotManager.stateLock.notifyAll();
                        z = false;
                    }
                }
                if (z) {
                    reservation.close();
                }
            }

            @Override // android.net.wifi.WifiManager.LocalOnlyHotspotCallback
            public void onFailed(int reason) {
                java.lang.Object obj = this.this$0.stateLock;
                com.shilapi.xcertplay.network.LocalOnlyHotspotManager localOnlyHotspotManager = this.this$0;
                com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt startAttempt2 = startAttempt;
                synchronized (obj) {
                    if (localOnlyHotspotManager.startAttempt == startAttempt2 && startAttempt2.getFailure() == null) {
                        startAttempt2.setFailure(new java.io.IOException("LocalOnlyHotspot failed: " + localOnlyHotspotManager.fpOpFailureReason(reason)));
                        localOnlyHotspotManager.stateLock.notifyAll();
                    }
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                }
            }

            @Override // android.net.wifi.WifiManager.LocalOnlyHotspotCallback
            public void onStopped() {
                android.net.wifi.WifiManager.MulticastLock multicastLock;
                java.lang.Object obj = this.this$0.stateLock;
                com.shilapi.xcertplay.network.LocalOnlyHotspotManager localOnlyHotspotManager = this.this$0;
                com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt startAttempt2 = startAttempt;
                synchronized (obj) {
                    if (localOnlyHotspotManager.startAttempt == startAttempt2) {
                        startAttempt2.fpAssignStopped(true);
                    }
                    multicastLock = null;
                    if (localOnlyHotspotManager.reservation == startAttempt2.getReservation()) {
                        localOnlyHotspotManager.stopped = true;
                        android.net.wifi.WifiManager.MulticastLock multicastLock2 = localOnlyHotspotManager.multicastLock;
                        localOnlyHotspotManager.multicastLock = null;
                        multicastLock = multicastLock2;
                    }
                    localOnlyHotspotManager.stateLock.notifyAll();
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                }
                this.this$0.fpDropMulticastSeal(multicastLock);
            }
        };
    }

    private final android.net.wifi.WifiManager.LocalOnlyHotspotReservation fpAwaitLaunch(com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt startAttempt, long j, long j2) {
        android.net.wifi.WifiManager.LocalOnlyHotspotReservation reservation;
        synchronized (this.stateLock) {
            while (!this.closed) {
                java.io.IOException failure = startAttempt.getFailure();
                if (failure != null) {
                    throw failure;
                }
                if (startAttempt.getStopped()) {
                    throw new java.io.IOException("LocalOnlyHotspot stopped before startup completed");
                }
                reservation = startAttempt.getReservation();
                if (reservation == null) {
                    long jNanoTime = j - java.lang.System.nanoTime();
                    if (jNanoTime <= 0) {
                        throw new java.io.IOException("Timed out after " + j2 + "ms waiting for LocalOnlyHotspot");
                    }
                    fpAwaitNanos(jNanoTime);
                }
            }
            throw new java.io.IOException("LocalOnlyHotspot manager closed while starting");
        }
        return reservation;
    }

    private final android.net.wifi.WifiManager.MulticastLock fpAcquireMulticastSeal(com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt startAttempt) throws java.lang.Exception {
        fpGuardLaunchLive(startAttempt);
        android.net.wifi.WifiManager.MulticastLock multicastLockCreateMulticastLock = this.wifiManager.createMulticastLock(MULTICAST_LOCK_TAG);
        multicastLockCreateMulticastLock.setReferenceCounted(false);
        try {
            multicastLockCreateMulticastLock.acquire();
            synchronized (this.stateLock) {
                fpGuardLaunchLiveLocked(startAttempt);
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(multicastLockCreateMulticastLock);
            return multicastLockCreateMulticastLock;
        } catch (java.lang.Exception e) {
            fpDropMulticastSeal(multicastLockCreateMulticastLock);
            throw e;
        }
    }

    private final com.shilapi.xcertplay.network.LocalOnlyHotspotManager.HotspotConfiguration fpScanSpec(android.net.wifi.WifiManager.LocalOnlyHotspotReservation localOnlyHotspotReservation) throws java.io.IOException {
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            android.net.wifi.SoftApConfiguration softApConfiguration = localOnlyHotspotReservation.getSoftApConfiguration();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(softApConfiguration, "getSoftApConfiguration(...)");
            return fpScanSoftApSpec(softApConfiguration);
        }
        android.net.wifi.WifiConfiguration wifiConfiguration = localOnlyHotspotReservation.getWifiConfiguration();
        if (wifiConfiguration == null) {
            throw new java.io.IOException("LocalOnlyHotspot did not provide a Wi-Fi configuration");
        }
        return fpScanWlanSpec(wifiConfiguration);
    }

    private final com.shilapi.xcertplay.network.LocalOnlyHotspotManager.HotspotConfiguration fpScanSoftApSpec(android.net.wifi.SoftApConfiguration softApConfiguration) throws java.io.IOException {
        kotlin.Pair<java.lang.Integer, java.lang.String> pairFpScanLegacySoftApCh;
        java.lang.String strFpInspectSsid = fpInspectSsid(softApConfiguration.getSsid());
        com.shilapi.xcertplay.transport.Iap2WirelessSecurity iap2WirelessSecurityFpAtlasSoftApSecurity = fpAtlasSoftApSecurity(softApConfiguration.getSecurityType());
        java.lang.String strFpInspectPassphrase = fpInspectPassphrase(iap2WirelessSecurityFpAtlasSoftApSecurity, softApConfiguration.getPassphrase());
        if (android.os.Build.VERSION.SDK_INT >= 36) {
            pairFpScanLegacySoftApCh = fpScanConfiguredCh(softApConfiguration);
        } else {
            pairFpScanLegacySoftApCh = fpScanLegacySoftApCh(softApConfiguration);
        }
        android.net.MacAddress bssid = softApConfiguration.getBssid();
        return new com.shilapi.xcertplay.network.LocalOnlyHotspotManager.HotspotConfiguration(strFpInspectSsid, strFpInspectPassphrase, iap2WirelessSecurityFpAtlasSoftApSecurity, ((java.lang.Number) pairFpScanLegacySoftApCh.getFirst()).intValue(), bssid != null ? bssid.toString() : null, bssid != null ? bssid.toByteArray() : null, (java.lang.String) pairFpScanLegacySoftApCh.getSecond());
    }

    private final com.shilapi.xcertplay.network.LocalOnlyHotspotManager.HotspotConfiguration fpScanWlanSpec(android.net.wifi.WifiConfiguration wifiConfiguration) throws java.io.IOException {
        byte[] bArr;
        java.lang.String strFpInspectSsid = fpInspectSsid(wifiConfiguration.SSID);
        com.shilapi.xcertplay.transport.Iap2WirelessSecurity iap2WirelessSecurityFpAtlasWlanSpecSecurity = fpAtlasWlanSpecSecurity(wifiConfiguration);
        java.lang.String strFpInspectPassphrase = fpInspectPassphrase(iap2WirelessSecurityFpAtlasWlanSpecSecurity, fpOpUnquote(wifiConfiguration.preSharedKey));
        java.lang.String str = wifiConfiguration.BSSID;
        if (str != null) {
            byte[] bArrFpDecodeMacAddr = fpDecodeMacAddr(str);
            if (bArrFpDecodeMacAddr == null) {
                throw new java.io.IOException("LocalOnlyHotspot reported an invalid BSSID: " + str);
            }
            bArr = bArrFpDecodeMacAddr;
        } else {
            bArr = null;
        }
        int iFpScanWlanSpecCh = fpScanWlanSpecCh(wifiConfiguration);
        java.lang.String strFpToMacAddrString = null;
        if (bArr != null) {
            strFpToMacAddrString = fpToMacAddrString(bArr);
        }
        return new com.shilapi.xcertplay.network.LocalOnlyHotspotManager.HotspotConfiguration(strFpInspectSsid, strFpInspectPassphrase, iap2WirelessSecurityFpAtlasWlanSpecSecurity, iFpScanWlanSpecCh, strFpToMacAddrString, bArr, fpScanWlanSpecFreqCaption(wifiConfiguration, iFpScanWlanSpecCh));
    }

    private final kotlin.Pair<java.lang.Integer, java.lang.String> fpScanConfiguredCh(android.net.wifi.SoftApConfiguration softApConfiguration) throws java.io.IOException {
        android.util.SparseIntArray channels = softApConfiguration.getChannels();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(channels, "getChannels(...)");
        if (channels.size() != 1) {
            throw new java.io.IOException("Expected one LocalOnlyHotspot channel, got " + channels.size());
        }
        return kotlin.TuplesKt.to(java.lang.Integer.valueOf(fpRequireChCore(channels.valueAt(0), "SoftApConfiguration.channels", true)), fpSoftApFreqCaption(channels.keyAt(0)));
    }

    private final kotlin.Pair<java.lang.Integer, java.lang.String> fpScanLegacySoftApCh(android.net.wifi.SoftApConfiguration softApConfiguration) throws java.io.IOException {
        try {
            java.lang.Object objInvoke = android.net.wifi.SoftApConfiguration.class.getMethod("getChannel", null).invoke(softApConfiguration, null);
            java.lang.Number number = objInvoke instanceof java.lang.Number ? (java.lang.Number) objInvoke : null;
            if (number == null) {
                throw new java.io.IOException("SoftApConfiguration.getChannel returned no channel");
            }
            int iFpRequireChCore = fpRequireChCore(number.intValue(), "SoftApConfiguration.getChannel", true);
            return kotlin.TuplesKt.to(java.lang.Integer.valueOf(iFpRequireChCore), fpScanLegacySoftApFreqCaption(softApConfiguration, iFpRequireChCore));
        } catch (java.lang.ReflectiveOperationException e) {
            throw new java.io.IOException("Android " + android.os.Build.VERSION.RELEASE + " does not expose SoftApConfiguration.getChannel", e);
        }
    }

    private final int fpScanWlanSpecCh(android.net.wifi.WifiConfiguration wifiConfiguration) throws java.io.IOException {
        try {
            return fpRequireChCore(android.net.wifi.WifiConfiguration.class.getField("apChannel").getInt(wifiConfiguration), "WifiConfiguration.apChannel", true);
        } catch (java.lang.ReflectiveOperationException e) {
            throw new java.io.IOException("Android " + android.os.Build.VERSION.RELEASE + " does not expose WifiConfiguration.apChannel", e);
        }
    }

    private final java.lang.String fpScanWlanSpecFreqCaption(android.net.wifi.WifiConfiguration wifiConfiguration, int i) {
        java.lang.Integer numValueOf = null;
        try {
            java.lang.Object obj = android.net.wifi.WifiConfiguration.class.getField("apBand").get(wifiConfiguration);
            java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
            if (number != null) {
                numValueOf = java.lang.Integer.valueOf(number.intValue());
            }
        } catch (java.lang.ReflectiveOperationException unused) {
        }
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return "2.4 GHz";
        }
        return (numValueOf != null && numValueOf.intValue() == 1) ? "5 GHz" : fpLegacyFreqCaption(i);
    }

    private final java.lang.String fpScanLegacySoftApFreqCaption(android.net.wifi.SoftApConfiguration softApConfiguration, int i) {
        java.lang.String strFpSoftApFreqCaption;
        java.lang.Integer numValueOf = null;
        try {
            java.lang.Object objInvoke = android.net.wifi.SoftApConfiguration.class.getMethod("getBand", null).invoke(softApConfiguration, null);
            java.lang.Number number = objInvoke instanceof java.lang.Number ? (java.lang.Number) objInvoke : null;
            if (number != null) {
                numValueOf = java.lang.Integer.valueOf(number.intValue());
            }
        } catch (java.lang.ReflectiveOperationException unused) {
        }
        return (numValueOf == null || (strFpSoftApFreqCaption = fpSoftApFreqCaption(numValueOf.intValue())) == null) ? fpLegacyFreqCaption(i) : strFpSoftApFreqCaption;
    }

    private final com.shilapi.xcertplay.network.LocalOnlyHotspotManager.ApInterface fpOpAwaitApInterface(byte[] bArr, java.util.Set<java.lang.String> set, java.util.Set<java.lang.String> set2, com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt startAttempt, long j) throws java.io.IOException {
        java.net.NetworkInterface networkInterfaceFpLookupInterface;
        java.net.InetAddress inetAddressFpApAddr;
        java.lang.String strFpOpInterfaceBssid;
        while (true) {
            fpGuardLaunchLive(startAttempt);
            networkInterfaceFpLookupInterface = fpLookupInterface(bArr, set, set2);
            if (networkInterfaceFpLookupInterface != null && (inetAddressFpApAddr = fpApAddr(networkInterfaceFpLookupInterface)) != null) {
                strFpOpInterfaceBssid = fpOpInterfaceBssid(networkInterfaceFpLookupInterface);
                if (bArr != null || strFpOpInterfaceBssid != null) {
                    break;
                }
            }
            long jNanoTime = j - java.lang.System.nanoTime();
            if (jNanoTime <= 0) {
                throw new java.io.IOException("LocalOnlyHotspot started but its AP interface/address could not be identified");
            }
            try {
                java.util.concurrent.TimeUnit.NANOSECONDS.sleep(java.lang.Math.min(jNanoTime, INTERFACE_POLL_NANOS));
            } catch (java.lang.InterruptedException e) {
                java.lang.Thread.currentThread().interrupt();
                throw new java.io.IOException("Interrupted while waiting for the LocalOnlyHotspot interface", e);
            }
        }
        java.lang.String name = networkInterfaceFpLookupInterface.getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return new com.shilapi.xcertplay.network.LocalOnlyHotspotManager.ApInterface(name, inetAddressFpApAddr, strFpOpInterfaceBssid);
    }

    private final java.net.NetworkInterface fpLookupInterface(byte[] bArr, java.util.Set<java.lang.String> set, java.util.Set<java.lang.String> set2) throws java.net.SocketException {
        java.util.List<java.net.NetworkInterface> listFpLiveInterfaces = fpLiveInterfaces();
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listFpLiveInterfaces, 10));
        for (java.net.NetworkInterface networkInterface : listFpLiveInterfaces) {
            java.lang.String name = networkInterface.getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            arrayList.add(new com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate(name, fpSiteNativeIpv4Addresses(networkInterface), fpOpInterfaceBssid(networkInterface)));
        }
        java.lang.Object obj = null;
        com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate candidateSelect = com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.INSTANCE.select(arrayList, set, kotlin.collections.SetsKt.plus(set2, fpOpUpstreamInterfaceNames()), bArr != null ? fpToMacAddrString(bArr) : null);
        if (candidateSelect == null) {
            return null;
        }
        boolean z = false;
        java.lang.Object obj2 = null;
        for (java.lang.Object obj3 : listFpLiveInterfaces) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(((java.net.NetworkInterface) obj3).getName(), candidateSelect.getName())) {
                if (z) {
                    return (java.net.NetworkInterface) obj;
                }
                z = true;
                obj2 = obj3;
            }
        }
        if (z) {
            obj = obj2;
        }
        return (java.net.NetworkInterface) obj;
    }

    private final java.util.List<java.net.NetworkInterface> fpLiveInterfaces() throws java.net.SocketException {
        java.util.Enumeration<java.net.NetworkInterface> networkInterfaces = java.net.NetworkInterface.getNetworkInterfaces();
        java.util.ArrayList list = networkInterfaces != null ? java.util.Collections.list(networkInterfaces) : null;
        if (list == null) {
            list = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : list) {
            java.net.NetworkInterface networkInterface = (java.net.NetworkInterface) obj;
            try {
                if (networkInterface.isUp() && !networkInterface.isLoopback()) {
                    arrayList.add(obj);
                }
            } catch (java.net.SocketException unused) {
            }
        }
        return arrayList;
    }

    private final java.util.Set<java.lang.String> fpOpUpstreamInterfaceNames() {
        android.net.LinkProperties linkProperties;
        android.net.ConnectivityManager connectivityManager = this.connectivityManager;
        android.net.Network[] allNetworks = connectivityManager != null ? connectivityManager.getAllNetworks() : null;
        if (allNetworks == null) {
            allNetworks = new android.net.Network[0];
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (android.net.Network network : allNetworks) {
            android.net.ConnectivityManager connectivityManager2 = this.connectivityManager;
            java.lang.String interfaceName = (connectivityManager2 == null || (linkProperties = connectivityManager2.getLinkProperties(network)) == null) ? null : linkProperties.getInterfaceName();
            if (interfaceName != null) {
                arrayList.add(interfaceName);
            }
        }
        return kotlin.collections.CollectionsKt.toSet(arrayList);
    }

    private final java.util.Set<java.lang.String> fpSiteNativeIpv4Addresses(java.net.NetworkInterface networkInterface) {
        java.util.ArrayList list = java.util.Collections.list(networkInterface.getInetAddresses());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : list) {
            if (obj instanceof java.net.Inet4Address) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (java.lang.Object obj2 : arrayList) {
            if (((java.net.Inet4Address) obj2).isSiteLocalAddress()) {
                arrayList2.add(obj2);
            }
        }
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        java.util.Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            java.lang.String hostAddress = ((java.net.Inet4Address) it.next()).getHostAddress();
            if (hostAddress != null) {
                arrayList3.add(hostAddress);
            }
        }
        return kotlin.collections.CollectionsKt.toSet(arrayList3);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:1: B:30:0x0072->B:45:?, LOOP_END, SYNTHETIC] */
    private final java.lang.String fpOpInterfaceBssid(java.net.NetworkInterface networkInterface) {
        java.lang.Object obj;
        java.util.ArrayList arrayList;
        java.util.Iterator it;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            byte[] hardwareAddress = networkInterface.getHardwareAddress();
            obj = kotlin.Result.constructor-impl(hardwareAddress != null ? fpToMacAddrString(hardwareAddress) : null);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.String strFpToEui64MacAddr = (java.lang.String) obj;
        if (strFpToEui64MacAddr != null) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(strFpToEui64MacAddr, "02:00:00:00:00:00") || kotlin.jvm.internal.Intrinsics.areEqual(strFpToEui64MacAddr, "00:00:00:00:00:00")) {
                strFpToEui64MacAddr = null;
            }
            if (strFpToEui64MacAddr == null) {
                java.util.ArrayList list = java.util.Collections.list(networkInterface.getInetAddresses());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                arrayList = new java.util.ArrayList();
                for (java.lang.Object obj2 : list) {
                    if (obj2 instanceof java.net.Inet6Address) {
                        arrayList.add(obj2);
                    }
                }
                it = arrayList.iterator();
                while (it.hasNext()) {
                    strFpToEui64MacAddr = fpToEui64MacAddr((java.net.Inet6Address) it.next());
                    if (strFpToEui64MacAddr != null) {
                    }
                }
                return null;
            }
        } else {
            java.util.ArrayList list2 = java.util.Collections.list(networkInterface.getInetAddresses());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
            arrayList = new java.util.ArrayList();
            while (r5.hasNext()) {
                if (obj2 instanceof java.net.Inet6Address) {
                    arrayList.add(obj2);
                }
            }
            it = arrayList.iterator();
            while (it.hasNext()) {
                strFpToEui64MacAddr = fpToEui64MacAddr((java.net.Inet6Address) it.next());
                if (strFpToEui64MacAddr != null) {
                }
            }
            return null;
        }
        return strFpToEui64MacAddr;
    }

    private final java.net.InetAddress fpApAddr(java.net.NetworkInterface networkInterface) {
        java.lang.Object obj;
        com.shilapi.xcertplay.network.HotspotAddressPolicy hotspotAddressPolicy = com.shilapi.xcertplay.network.HotspotAddressPolicy.INSTANCE;
        java.util.ArrayList list = java.util.Collections.list(networkInterface.getInetAddresses());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        java.net.InetAddress inetAddressSelect = hotspotAddressPolicy.select(list);
        if (inetAddressSelect == null) {
            return null;
        }
        if (!(inetAddressSelect instanceof java.net.Inet6Address) || ((java.net.Inet6Address) inetAddressSelect).getScopeId() == networkInterface.getIndex()) {
            return inetAddressSelect;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(java.net.Inet6Address.getByAddress((java.lang.String) null, ((java.net.Inet6Address) inetAddressSelect).getAddress(), networkInterface));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Object obj2 = inetAddressSelect;
        if (!kotlin.Result.isFailure-impl(obj)) {
            obj2 = obj;
        }
        return (java.net.InetAddress) obj2;
    }

    private final void fpGuardLaunchLive(com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt startAttempt) {
        synchronized (this.stateLock) {
            fpGuardLaunchLiveLocked(startAttempt);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final void fpGuardLaunchLiveLocked(com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt startAttempt) throws java.io.IOException {
        if (this.closed) {
            throw new java.io.IOException("LocalOnlyHotspot manager closed while starting");
        }
        if (this.startAttempt != startAttempt) {
            throw new java.io.IOException("LocalOnlyHotspot startup was cancelled");
        }
        if (startAttempt.getStopped()) {
            throw new java.io.IOException("LocalOnlyHotspot stopped while starting");
        }
    }

    private final void fpReclaimFailedLaunch(com.shilapi.xcertplay.network.LocalOnlyHotspotManager.StartAttempt startAttempt, android.net.wifi.WifiManager.MulticastLock multicastLock) {
        android.net.wifi.WifiManager.LocalOnlyHotspotReservation reservation;
        synchronized (this.stateLock) {
            if (this.startAttempt == startAttempt) {
                this.startAttempt = null;
            }
            startAttempt.fpAssignStopped(true);
            this.stateLock.notifyAll();
            reservation = startAttempt.getReservation();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        fpDropMulticastSeal(multicastLock);
        if (reservation != null) {
            reservation.close();
        }
    }

    private final void fpAwaitNanos(long j) throws java.io.IOException {
        try {
            this.stateLock.wait(j / 1000000, (int) (j % 1000000));
        } catch (java.lang.InterruptedException e) {
            java.lang.Thread.currentThread().interrupt();
            throw new java.io.IOException("Interrupted while waiting for LocalOnlyHotspot", e);
        }
    }

    private final long fpOpDeadlineAfter(long j) {
        long jNanoTime = java.lang.System.nanoTime();
        long j2 = j * 1000000;
        if (Long.MAX_VALUE - jNanoTime < j2) {
            return Long.MAX_VALUE;
        }
        return jNanoTime + j2;
    }

    private final java.lang.String fpInspectSsid(java.lang.String str) throws java.io.IOException {
        java.lang.String strFpOpUnquote = fpOpUnquote(str);
        java.lang.String str2 = strFpOpUnquote;
        if (str2 == null || str2.length() == 0 || kotlin.jvm.internal.Intrinsics.areEqual(strFpOpUnquote, "<unknown ssid>")) {
            throw new java.io.IOException("LocalOnlyHotspot did not report a usable SSID");
        }
        if (kotlin.text.StringsKt.contains$default(str2, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.io.IOException("LocalOnlyHotspot SSID contains U+0000");
        }
        return strFpOpUnquote;
    }

    private final java.lang.String fpInspectPassphrase(com.shilapi.xcertplay.transport.Iap2WirelessSecurity iap2WirelessSecurity, java.lang.String str) throws java.io.IOException {
        if (str == null) {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        if (iap2WirelessSecurity != com.shilapi.xcertplay.transport.Iap2WirelessSecurity.NONE && str.length() == 0) {
            throw new java.io.IOException("LocalOnlyHotspot did not report a passphrase for secured Wi-Fi");
        }
        if (kotlin.text.StringsKt.contains$default(str, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.io.IOException("LocalOnlyHotspot passphrase contains U+0000");
        }
        return str;
    }

    private final com.shilapi.xcertplay.transport.Iap2WirelessSecurity fpAtlasSoftApSecurity(int i) throws java.io.IOException {
        if (i == 0) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.NONE;
        }
        if (i == 1) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA_WPA2;
        }
        if (i == 2) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA3_TRANSITION;
        }
        if (i == 3) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA3_ONLY;
        }
        if (i == 4 || i == 5) {
            throw new java.io.IOException("Unsupported LocalOnlyHotspot security type: OWE");
        }
        throw new java.io.IOException("Unsupported LocalOnlyHotspot security type: " + i);
    }

    private final com.shilapi.xcertplay.transport.Iap2WirelessSecurity fpAtlasWlanSpecSecurity(android.net.wifi.WifiConfiguration wifiConfiguration) throws java.io.IOException {
        java.util.BitSet bitSet = wifiConfiguration.allowedKeyManagement;
        if (bitSet == null) {
            throw new java.io.IOException("LocalOnlyHotspot did not report its key management");
        }
        boolean z = bitSet.get(0);
        boolean z2 = bitSet.get(4);
        boolean z3 = bitSet.get(8);
        if (bitSet.get(9)) {
            throw new java.io.IOException("Unsupported LocalOnlyHotspot security type: OWE");
        }
        if (z && !z2 && !z3) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.NONE;
        }
        if (z2 && z3) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA3_TRANSITION;
        }
        if (z2) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA_WPA2;
        }
        if (z3) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA3_ONLY;
        }
        throw new java.io.IOException("Unsupported LocalOnlyHotspot key management: " + bitSet);
    }

    private final int fpRequireCh(int i, java.lang.String str) {
        return fpRequireChCore(i, str, false);
    }

    private final int fpRequireChCore(int i, java.lang.String str, boolean z) throws java.io.IOException {
        if (i >= 0 && i < 256 && (z || i != 0)) {
            return i;
        }
        throw new java.io.IOException(str + " returned invalid channel: " + i);
    }

    private final java.lang.String fpToMacAddrString(byte[] bArr) {
        return kotlin.collections.ArraysKt.joinToString$default(bArr, ":", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.LocalOnlyHotspotManager$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.LocalOnlyHotspotManager.toMacAddressString$lambda$39(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence toMacAddressString$lambda$39(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final byte[] fpDecodeMacAddr(java.lang.String str) {
        java.lang.String str2 = str;
        java.util.List listSplit$default = kotlin.text.StringsKt.split$default(str2, new char[]{':'}, false, 0, 6, (java.lang.Object) null);
        if (listSplit$default.size() == 6) {
            java.util.List<java.lang.String> list = listSplit$default;
            if (!(list instanceof java.util.Collection) || !list.isEmpty()) {
                for (java.lang.String str3 : list) {
                    if (str3.length() != 0 && str3.length() <= 2) {
                    }
                }
            }
            byte[] bArr = new byte[6];
            for (int i = 0; i < 6; i++) {
                java.lang.Integer intOrNull = kotlin.text.StringsKt.toIntOrNull((java.lang.String) listSplit$default.get(i), 16);
                if (intOrNull == null) {
                    return null;
                }
                bArr[i] = (byte) intOrNull.intValue();
            }
            return bArr;
        }
        return null;
    }

    private final java.lang.String fpToEui64MacAddr(java.net.Inet6Address inet6Address) {
        byte[] address = inet6Address.getAddress();
        if (inet6Address.isLinkLocalAddress() && address.length == 16 && address[11] == -1 && address[12] == -2) {
            return fpToMacAddrString(new byte[]{(byte) (address[8] ^ 2), address[9], address[10], address[13], address[14], address[15]});
        }
        return null;
    }

    private final java.lang.String fpSoftApFreqCaption(int i) {
        if (i == 1) {
            return "2.4 GHz";
        }
        if (i == 2) {
            return "5 GHz";
        }
        if (i == 4) {
            return "6 GHz";
        }
        if (i == 8) {
            return "60 GHz";
        }
        return "Unknown band (" + i + ")";
    }

    private final java.lang.String fpLegacyFreqCaption(int i) {
        if (1 <= i && i < 15) {
            return "2.4 GHz";
        }
        if (32 <= i && i < 178) {
            return "5 GHz";
        }
        return "Unknown band";
    }

    private final java.lang.String fpOpUnquote(java.lang.String str) {
        if (str == null) {
            return null;
        }
        if (str.length() < 2) {
            return str;
        }
        java.lang.String str2 = str;
        if (kotlin.text.StringsKt.first(str2) != '\"' || kotlin.text.StringsKt.last(str2) != '\"') {
            return str;
        }
        java.lang.String strSubstring = str.substring(1, str.length() - 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String fpOpFailureReason(int i) {
        if (i == 1) {
            return "no channel available";
        }
        if (i == 2) {
            return "generic error";
        }
        if (i == 3) {
            return "incompatible Wi-Fi mode";
        }
        if (i == 4) {
            return "tethering disallowed";
        }
        return "reason " + i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpDropMulticastSeal(android.net.wifi.WifiManager.MulticastLock multicastLock) {
        if (multicastLock == null) {
            return;
        }
        try {
            if (multicastLock.isHeld()) {
                multicastLock.release();
            }
        } catch (java.lang.RuntimeException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LocalOnlyHotspotManager.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0018\u00010\u0005R\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/network/LocalOnlyHotspotManager$StartAttempt;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "reservation", "Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;", "Landroid/net/wifi/WifiManager;", "getReservation", "()Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;", "setReservation", "(Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;)V", "failure", "Ljava/io/IOException;", "getFailure", "()Ljava/io/IOException;", "setFailure", "(Ljava/io/IOException;)V", "stopped", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getStopped", "()Z", "setStopped", "(Z)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class StartAttempt {
        private java.io.IOException failure;
        private android.net.wifi.WifiManager.LocalOnlyHotspotReservation reservation;
        private boolean stopped;

        public final void fpAssignReservation(android.net.wifi.WifiManager.LocalOnlyHotspotReservation localOnlyHotspotReservation) {
            this.reservation = localOnlyHotspotReservation;
        }

        /* JADX INFO: renamed from: fpFetchReservation, reason: from getter */
        public final android.net.wifi.WifiManager.LocalOnlyHotspotReservation getReservation() {
            return this.reservation;
        }

        /* JADX INFO: renamed from: fpFetchFailure, reason: from getter */
        public final java.io.IOException getFailure() {
            return this.failure;
        }

        public final void setFailure(java.io.IOException iOException) {
            this.failure = iOException;
        }

        public final void fpAssignStopped(boolean z) {
            this.stopped = z;
        }

        /* JADX INFO: renamed from: fpFetchStopped, reason: from getter */
        public final boolean getStopped() {
            return this.stopped;
        }
    }

    /* JADX INFO: compiled from: LocalOnlyHotspotManager.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/network/LocalOnlyHotspotManager$HotspotConfiguration;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "passphrase", "security", "Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;", "channel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bssid", "bssidBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bandLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;ILjava/lang/String;[BLjava/lang/String;)V", "getSsid", "()Ljava/lang/String;", "getPassphrase", "getSecurity", "()Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;", "getChannel", "()I", "getBssid", "getBssidBytes", "()[B", "getBandLabel", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class HotspotConfiguration {
        private final java.lang.String bandLabel;
        private final java.lang.String bssid;
        private final byte[] bssidBytes;
        private final int channel;
        private final java.lang.String passphrase;
        private final com.shilapi.xcertplay.transport.Iap2WirelessSecurity security;
        private final java.lang.String ssid;

        public HotspotConfiguration(java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.transport.Iap2WirelessSecurity iap2WirelessSecurity, int i, java.lang.String str3, byte[] bArr, java.lang.String str4) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "passphrase");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2WirelessSecurity, "security");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "bandLabel");
            this.ssid = str;
            this.passphrase = str2;
            this.security = iap2WirelessSecurity;
            this.channel = i;
            this.bssid = str3;
            this.bssidBytes = bArr;
            this.bandLabel = str4;
        }

        public final java.lang.String getSsid() {
            return this.ssid;
        }

        public final java.lang.String getPassphrase() {
            return this.passphrase;
        }

        /* JADX INFO: renamed from: fpFetchSecurity, reason: from getter */
        public final com.shilapi.xcertplay.transport.Iap2WirelessSecurity getSecurity() {
            return this.security;
        }

        public final int getChannel() {
            return this.channel;
        }

        public final java.lang.String getBssid() {
            return this.bssid;
        }

        /* JADX INFO: renamed from: fpFetchBssidBytes, reason: from getter */
        public final byte[] getBssidBytes() {
            return this.bssidBytes;
        }

        /* JADX INFO: renamed from: fpFetchFreqCaption, reason: from getter */
        public final java.lang.String getBandLabel() {
            return this.bandLabel;
        }
    }

    /* JADX INFO: compiled from: LocalOnlyHotspotManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/network/LocalOnlyHotspotManager$ApInterface;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hostAddress", "Ljava/net/InetAddress;", "bssid", "<init>", "(Ljava/lang/String;Ljava/net/InetAddress;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getHostAddress", "()Ljava/net/InetAddress;", "getBssid", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ApInterface {
        private final java.lang.String bssid;
        private final java.net.InetAddress hostAddress;
        private final java.lang.String name;

        public ApInterface(java.lang.String str, java.net.InetAddress inetAddress, java.lang.String str2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
            this.name = str;
            this.hostAddress = inetAddress;
            this.bssid = str2;
        }

        public final java.lang.String getName() {
            return this.name;
        }

        public final java.net.InetAddress getHostAddress() {
            return this.hostAddress;
        }

        public final java.lang.String getBssid() {
            return this.bssid;
        }
    }

    /* JADX INFO: compiled from: LocalOnlyHotspotManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/network/LocalOnlyHotspotManager$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MULTICAST_LOCK_TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "NANOS_PER_MILLISECOND", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "INTERFACE_POLL_NANOS", "getINTERFACE_POLL_NANOS", "()J", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long fpFetchNanos() {
            return com.shilapi.xcertplay.network.LocalOnlyHotspotManager.INTERFACE_POLL_NANOS;
        }
    }
}
