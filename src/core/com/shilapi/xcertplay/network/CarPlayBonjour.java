package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarPlayBonjour.kt */
@kotlin.Metadata(d1 = {"\u0000×\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0003*\u0003CFI\u0018\u0000 i2\u00020\u0001:\u0001iB[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u00103\u001a\u00020\tJ\u0006\u0010K\u001a\u00020\u000fJ\b\u0010L\u001a\u00020\u000fH\u0016J\b\u0010M\u001a\u00020\u000fH\u0002J\n\u0010N\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010O\u001a\u00020\u000fH\u0002J\u0010\u0010P\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u001dH\u0002J\u0012\u0010R\u001a\u0004\u0018\u00010\u001d2\u0006\u0010Q\u001a\u00020\u001dH\u0002J\u0012\u0010S\u001a\u0004\u0018\u00010\u00122\u0006\u0010T\u001a\u00020\u001dH\u0002J\u0010\u0010U\u001a\u00020\u00122\u0006\u0010V\u001a\u00020\u0012H\u0002J\u001a\u0010W\u001a\u0004\u0018\u00010X2\u0006\u0010Y\u001a\u00020 2\u0006\u0010V\u001a\u00020\u0012H\u0002J \u0010Z\u001a\u00020\t2\u0006\u0010V\u001a\u00020\u00122\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\\H\u0002J\u0012\u0010^\u001a\u0004\u0018\u00010\t2\u0006\u0010_\u001a\u00020`H\u0002J\u0012\u0010a\u001a\u0004\u0018\u00010\u00122\u0006\u0010b\u001a\u00020\u0012H\u0002J\u0010\u0010c\u001a\u00020\u000f2\u0006\u0010d\u001a\u00020\u000eH\u0002J\u0010\u0010e\u001a\u00020\t2\u0006\u0010f\u001a\u00020gH\u0002J\u0010\u0010h\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020<H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00120\u001f0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010#\u001aB\u0012\f\u0012\n %*\u0004\u0018\u00010\t0\t\u0012\f\u0012\n %*\u0004\u0018\u00010\u000b0\u000b %* \u0012\f\u0012\n %*\u0004\u0018\u00010\t0\t\u0012\f\u0012\n %*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010$0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u00101\u001a\u0010\u0012\f\u0012\n %*\u0004\u0018\u00010\t0\t02X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00104\u001a\u0012 %*\b\u0018\u000105R\u00020605R\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020A0@X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u00020CX\u0082\u0004¢\u0006\u0004\n\u0002\u0010DR\u0010\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0004\n\u0002\u0010GR\u0010\u0010H\u001a\u00020IX\u0082\u0004¢\u0006\u0004\n\u0002\u0010J¨\u0006j"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayBonjour;", "Ljava/io/Closeable;", "context", "Landroid/content/Context;", "config", "Lcom/shilapi/xcertplay/airplay/AirPlayConfig;", "identity", "Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", "advertisedHost", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "useInterfaceMdns", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onEvent", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "additionalAddresses", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/net/InetAddress;", "<init>", "(Landroid/content/Context;Lcom/shilapi/xcertplay/airplay/AirPlayConfig;Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Ljava/util/List;)V", "nsdManager", "Landroid/net/nsd/NsdManager;", "getNsdManager", "()Landroid/net/nsd/NsdManager;", "nsdManager$delegate", "Lkotlin/Lazy;", "services", "Ljava/util/concurrent/LinkedBlockingQueue;", "Landroid/net/nsd/NsdServiceInfo;", "interfaceServices", "Lkotlin/Pair;", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEndpoint;", "discoveryEvents", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$Discovery;", "seenServices", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "lifecycleLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "localAdvertisedAddress", "advertisedAddresses", "publishedFamilies", "addedCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "resolvedCount", "addressMismatchCount", "probeCount", "successfulProbeCount", "lastProbe", "Ljava/util/concurrent/atomic/AtomicReference;", "diagnosticSnapshot", "multicastLock", "Landroid/net/wifi/WifiManager$MulticastLock;", "Landroid/net/wifi/WifiManager;", "started", "closed", "registrationRequested", "discoveryRequested", "worker", "Ljava/lang/Thread;", "activeSocket", "Ljava/net/Socket;", "interfaceMdns", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljavax/jmdns/JmDNS;", "interfaceListener", "com/shilapi/xcertplay/network/CarPlayBonjour$interfaceListener$1", "Lcom/shilapi/xcertplay/network/CarPlayBonjour$interfaceListener$1;", "registrationListener", "com/shilapi/xcertplay/network/CarPlayBonjour$registrationListener$1", "Lcom/shilapi/xcertplay/network/CarPlayBonjour$registrationListener$1;", "discoveryListener", "com/shilapi/xcertplay/network/CarPlayBonjour$discoveryListener$1", "Lcom/shilapi/xcertplay/network/CarPlayBonjour$discoveryListener$1;", "start", "close", "registerAirPlay", "advertisedHostAddress", "runWorker", "handleService", "service", "resolveWithRetry", "preferredAddress", "serviceInfo", "applyLocalScope", "address", "probe", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$Probed;", "endpoint", "probeOnce", "port", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "attempt", "readStatusLine", "input", "Ljava/io/InputStream;", "sourceAddressFor", "target", "emit", "event", "decodeTxtValue", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "joinWorker", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayBonjour implements java.io.Closeable {

    @java.lang.Deprecated
    public static final java.lang.String AIRPLAY_SERVICE_TYPE = "_airplay._tcp";

    @java.lang.Deprecated
    public static final java.lang.String CARPLAY_CONTROL_SERVICE_TYPE = "_carplay-ctrl._tcp";

    @java.lang.Deprecated
    public static final int CONNECT_TIMEOUT_MILLIS = 3000;
    private static final com.shilapi.xcertplay.network.CarPlayBonjour.Companion Companion = new com.shilapi.xcertplay.network.CarPlayBonjour.Companion(null);

    @java.lang.Deprecated
    public static final int FAILURE_NONE = -1;

    @java.lang.Deprecated
    public static final long JOIN_TIMEOUT_MILLIS = 2000;

    @java.lang.Deprecated
    public static final int MAX_PROBE_ATTEMPTS = 7;

    @java.lang.Deprecated
    public static final int MAX_STATUS_LINE_BYTES = 8192;

    @java.lang.Deprecated
    public static final long MDNS_CLOSE_JOIN_BUDGET_MILLIS = 350;

    @java.lang.Deprecated
    public static final long PROBE_RETRY_DELAY_MILLIS = 1500;

    @java.lang.Deprecated
    public static final int READ_TIMEOUT_MILLIS = 3000;

    @java.lang.Deprecated
    public static final int RESOLVE_ATTEMPTS = 3;

    @java.lang.Deprecated
    public static final long RESOLVE_RETRY_DELAY_MILLIS = 250;

    @java.lang.Deprecated
    public static final long RESOLVE_TIMEOUT_MILLIS = 10000;

    @java.lang.Deprecated
    public static final java.lang.String TAG = "xcertplay-bonjour";

    @java.lang.Deprecated
    public static final java.lang.String WORKER_NAME = "carplay-bonjour";

    @java.lang.Deprecated
    public static final long WORKER_POLL_MILLIS = 500;
    private volatile java.net.Socket activeSocket;
    private final java.util.concurrent.atomic.AtomicInteger addedCount;
    private final java.util.concurrent.atomic.AtomicInteger addressMismatchCount;
    private final java.util.List<java.net.InetAddress> advertisedAddresses;
    private final java.lang.String advertisedHost;
    private volatile boolean closed;
    private final com.shilapi.xcertplay.airplay.AirPlayConfig config;
    private final java.util.concurrent.LinkedBlockingQueue<com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery> discoveryEvents;
    private final com.shilapi.xcertplay.network.CarPlayBonjour$discoveryListener$1 discoveryListener;
    private boolean discoveryRequested;
    private final com.shilapi.xcertplay.airplay.AirPlayIdentity identity;
    private final com.shilapi.xcertplay.network.CarPlayBonjour$interfaceListener$1 interfaceListener;
    private final java.util.List<javax.jmdns.JmDNS> interfaceMdns;
    private final java.util.concurrent.LinkedBlockingQueue<kotlin.Pair<com.shilapi.xcertplay.network.CarPlayBonjourEndpoint, java.net.InetAddress>> interfaceServices;
    private final java.util.concurrent.atomic.AtomicReference<java.lang.String> lastProbe;
    private final java.lang.Object lifecycleLock;
    private final java.net.InetAddress localAdvertisedAddress;
    private final android.net.wifi.WifiManager.MulticastLock multicastLock;

    /* JADX INFO: renamed from: nsdManager$delegate, reason: from kotlin metadata */
    private final kotlin.Lazy nsdManager;
    private final kotlin.jvm.functions.Function1<com.shilapi.xcertplay.network.CarPlayBonjourEvent, kotlin.Unit> onEvent;
    private final java.util.concurrent.atomic.AtomicInteger probeCount;
    private volatile java.lang.String publishedFamilies;
    private final com.shilapi.xcertplay.network.CarPlayBonjour$registrationListener$1 registrationListener;
    private boolean registrationRequested;
    private final java.util.concurrent.atomic.AtomicInteger resolvedCount;
    private final java.util.concurrent.ConcurrentHashMap.KeySetView<java.lang.String, java.lang.Boolean> seenServices;
    private final java.util.concurrent.LinkedBlockingQueue<android.net.nsd.NsdServiceInfo> services;
    private boolean started;
    private final java.util.concurrent.atomic.AtomicInteger successfulProbeCount;
    private final boolean useInterfaceMdns;
    private volatile java.lang.Thread worker;

    /* JADX INFO: compiled from: CarPlayBonjour.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage.values().length];
            try {
                iArr[com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage.ADDED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage.NO_MATCHING_ADDRESS.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.shilapi.xcertplay.network.CarPlayBonjour$interfaceListener$1] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.shilapi.xcertplay.network.CarPlayBonjour$registrationListener$1] */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.shilapi.xcertplay.network.CarPlayBonjour$discoveryListener$1] */
    public CarPlayBonjour(final android.content.Context context, com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, java.lang.String str, boolean z, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.network.CarPlayBonjourEvent, kotlin.Unit> function1, java.util.List<? extends java.net.InetAddress> list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayConfig, "config");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayIdentity, "identity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onEvent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "additionalAddresses");
        this.config = airPlayConfig;
        this.identity = airPlayIdentity;
        this.advertisedHost = str;
        this.useInterfaceMdns = z;
        this.onEvent = function1;
        this.nsdManager = kotlin.LazyKt.lazy(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.CarPlayBonjour.nsdManager_delegate$lambda$1(context);
            }
        });
        this.services = new java.util.concurrent.LinkedBlockingQueue<>();
        this.interfaceServices = new java.util.concurrent.LinkedBlockingQueue<>();
        this.discoveryEvents = new java.util.concurrent.LinkedBlockingQueue<>(32);
        this.seenServices = java.util.concurrent.ConcurrentHashMap.newKeySet();
        this.lifecycleLock = new java.lang.Object();
        java.net.InetAddress inetAddressFpAdvertisedPeerAddr = fpAdvertisedPeerAddr();
        this.localAdvertisedAddress = inetAddressFpAdvertisedPeerAddr;
        this.advertisedAddresses = kotlin.collections.CollectionsKt.distinct(kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.listOfNotNull(inetAddressFpAdvertisedPeerAddr), list));
        this.publishedFamilies = "none";
        this.addedCount = new java.util.concurrent.atomic.AtomicInteger();
        this.resolvedCount = new java.util.concurrent.atomic.AtomicInteger();
        this.addressMismatchCount = new java.util.concurrent.atomic.AtomicInteger();
        this.probeCount = new java.util.concurrent.atomic.AtomicInteger();
        this.successfulProbeCount = new java.util.concurrent.atomic.AtomicInteger();
        this.lastProbe = new java.util.concurrent.atomic.AtomicReference<>("not_started");
        android.content.Context applicationContext = context.getApplicationContext();
        android.net.wifi.WifiManager.MulticastLock multicastLockCreateMulticastLock = ((android.net.wifi.WifiManager) (applicationContext != null ? applicationContext : context).getSystemService(android.net.wifi.WifiManager.class)).createMulticastLock(WORKER_NAME);
        multicastLockCreateMulticastLock.setReferenceCounted(false);
        this.multicastLock = multicastLockCreateMulticastLock;
        this.interfaceMdns = new java.util.ArrayList();
        this.interfaceListener = new javax.jmdns.ServiceListener() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$interfaceListener$1
            public void serviceAdded(javax.jmdns.ServiceEvent event) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
                if (this.this$0.closed) {
                    return;
                }
                this.this$0.discoveryEvents.offer(new com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery(com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage.ADDED, 0, 0, 6, null));
                event.getDNS().requestServiceInfo(event.getType(), event.getName(), true);
            }

            public void serviceRemoved(javax.jmdns.ServiceEvent event) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
                this.this$0.seenServices.remove(event.getName() + "|" + (event.getDNS().getInetAddress() instanceof java.net.Inet4Address));
            }

            public void serviceResolved(javax.jmdns.ServiceEvent event) {
                java.net.InetAddress inetAddress;
                com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage stage;
                int port;
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
                if (this.this$0.closed) {
                    return;
                }
                javax.jmdns.ServiceInfo info = event.getInfo();
                java.net.InetAddress[] inetAddresses = info.getInetAddresses();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
                java.net.InetAddress[] inetAddressArr = inetAddresses;
                int length = inetAddressArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        inetAddress = null;
                        break;
                    }
                    inetAddress = inetAddressArr[i];
                    if ((inetAddress instanceof java.net.Inet4Address) == (event.getDNS().getInetAddress() instanceof java.net.Inet4Address)) {
                        break;
                    } else {
                        i++;
                    }
                }
                java.net.InetAddress inetAddress2 = inetAddress;
                java.net.InetAddress inetAddressFpCommitNativeScope = inetAddress2 != null ? this.this$0.fpCommitNativeScope(inetAddress2) : null;
                if (inetAddressFpCommitNativeScope == null || 1 > (port = info.getPort()) || port >= 65536) {
                    java.util.concurrent.LinkedBlockingQueue linkedBlockingQueue = this.this$0.discoveryEvents;
                    if (inetAddressFpCommitNativeScope == null) {
                        stage = com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage.NO_MATCHING_ADDRESS;
                    } else {
                        stage = com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage.INVALID_PORT;
                    }
                    java.net.InetAddress[] inetAddresses2 = info.getInetAddresses();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inetAddresses2, "getInetAddresses(...)");
                    int i2 = 0;
                    for (java.net.InetAddress inetAddress3 : inetAddresses2) {
                        if (inetAddress3 instanceof java.net.Inet4Address) {
                            i2++;
                        }
                    }
                    java.net.InetAddress[] inetAddresses3 = info.getInetAddresses();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inetAddresses3, "getInetAddresses(...)");
                    int i3 = 0;
                    for (java.net.InetAddress inetAddress4 : inetAddresses3) {
                        if (inetAddress4 instanceof java.net.Inet6Address) {
                            i3++;
                        }
                    }
                    linkedBlockingQueue.offer(new com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery(stage, i2, i3));
                    return;
                }
                if (this.this$0.seenServices.add(event.getName() + "|" + (inetAddressFpCommitNativeScope instanceof java.net.Inet4Address))) {
                    java.lang.String name = event.getName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    java.lang.String hostAddress = inetAddressFpCommitNativeScope.getHostAddress();
                    if (hostAddress == null) {
                        return;
                    }
                    this.this$0.interfaceServices.offer(kotlin.TuplesKt.to(new com.shilapi.xcertplay.network.CarPlayBonjourEndpoint(name, hostAddress, info.getPort(), info.getPropertyString("id")), inetAddressFpCommitNativeScope));
                }
            }
        };
        this.registrationListener = new android.net.nsd.NsdManager.RegistrationListener() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$registrationListener$1
            @Override // android.net.nsd.NsdManager.RegistrationListener
            public void onServiceRegistered(android.net.nsd.NsdServiceInfo serviceInfo) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
            }

            @Override // android.net.nsd.NsdManager.RegistrationListener
            public void onServiceUnregistered(android.net.nsd.NsdServiceInfo serviceInfo) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
            }

            @Override // android.net.nsd.NsdManager.RegistrationListener
            public void onRegistrationFailed(android.net.nsd.NsdServiceInfo serviceInfo, int errorCode) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
                com.shilapi.xcertplay.DiagnosticLog.w(com.shilapi.xcertplay.network.CarPlayBonjour.TAG, "AirPlay NSD registration failed code=" + errorCode);
            }

            @Override // android.net.nsd.NsdManager.RegistrationListener
            public void onUnregistrationFailed(android.net.nsd.NsdServiceInfo serviceInfo, int errorCode) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
                com.shilapi.xcertplay.DiagnosticLog.w(com.shilapi.xcertplay.network.CarPlayBonjour.TAG, "AirPlay NSD unregistration failed code=" + errorCode);
            }
        };
        this.discoveryListener = new android.net.nsd.NsdManager.DiscoveryListener() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$discoveryListener$1
            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onDiscoveryStarted(java.lang.String serviceType) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceType, "serviceType");
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onDiscoveryStopped(java.lang.String serviceType) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceType, "serviceType");
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onStartDiscoveryFailed(java.lang.String serviceType, int errorCode) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceType, "serviceType");
                com.shilapi.xcertplay.DiagnosticLog.w(com.shilapi.xcertplay.network.CarPlayBonjour.TAG, "CarPlay control discovery failed code=" + errorCode);
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onStopDiscoveryFailed(java.lang.String serviceType, int errorCode) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceType, "serviceType");
                com.shilapi.xcertplay.DiagnosticLog.w(com.shilapi.xcertplay.network.CarPlayBonjour.TAG, "CarPlay control discovery stop failed code=" + errorCode);
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onServiceFound(android.net.nsd.NsdServiceInfo serviceInfo) {
                java.lang.String serviceName;
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
                if (this.this$0.closed || (serviceName = serviceInfo.getServiceName()) == null) {
                    return;
                }
                java.lang.String serviceType = serviceInfo.getServiceType();
                if (serviceType == null) {
                    serviceType = com.shilapi.xcertplay.network.CarPlayBonjour.CARPLAY_CONTROL_SERVICE_TYPE;
                }
                if (this.this$0.seenServices.add(serviceType + "|" + serviceName)) {
                    this.this$0.services.offer(serviceInfo);
                }
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onServiceLost(android.net.nsd.NsdServiceInfo serviceInfo) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
                java.lang.String serviceName = serviceInfo.getServiceName();
                if (serviceName == null) {
                    return;
                }
                java.lang.String serviceType = serviceInfo.getServiceType();
                if (serviceType == null) {
                    serviceType = com.shilapi.xcertplay.network.CarPlayBonjour.CARPLAY_CONTROL_SERVICE_TYPE;
                }
                this.this$0.seenServices.remove(serviceType + "|" + serviceName);
            }
        };
    }

    public /* synthetic */ CarPlayBonjour(android.content.Context context, com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, java.lang.String str, boolean z, kotlin.jvm.functions.Function1 function1, java.util.List list, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, airPlayConfig, airPlayIdentity, (i & 8) != 0 ? null : str, (i & 16) != 0 ? false : z, (i & 32) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.CarPlayBonjour._init_$lambda$0((com.shilapi.xcertplay.network.CarPlayBonjourEvent) obj);
            }
        } : function1, (i & 64) != 0 ? kotlin.collections.CollectionsKt.emptyList() : list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(com.shilapi.xcertplay.network.CarPlayBonjourEvent carPlayBonjourEvent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayBonjourEvent, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    private final android.net.nsd.NsdManager fpFetchNsdMgr() {
        return (android.net.nsd.NsdManager) this.nsdManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.net.nsd.NsdManager nsdManager_delegate$lambda$1(android.content.Context context) throws java.io.IOException {
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        java.lang.Object systemService = context.getSystemService("servicediscovery");
        android.net.nsd.NsdManager nsdManager = systemService instanceof android.net.nsd.NsdManager ? (android.net.nsd.NsdManager) systemService : null;
        if (nsdManager != null) {
            return nsdManager;
        }
        throw new java.io.IOException("Android NSD service is unavailable");
    }

    public final java.lang.String fpDiagSnapshot() {
        int i = this.addedCount.get();
        int i2 = this.resolvedCount.get();
        int i3 = this.addressMismatchCount.get();
        int i4 = this.probeCount.get();
        int i5 = this.successfulProbeCount.get();
        java.lang.String str = this.lastProbe.get();
        return "bonjourAdded=" + i + " bonjourResolved=" + i2 + " bonjourAddressMismatch=" + i3 + " connectProbes=" + i4 + " connectProbe2xx=" + i5 + " lastProbe=" + ((java.lang.Object) str) + " mdnsFamilies=" + this.publishedFamilies;
    }

    /* JADX WARN: Code duplicated, block: B:109:? A[Catch: all -> 0x021f, SYNTHETIC, TryCatch #4 {, blocks: (B:4:0x0007, B:6:0x000b, B:11:0x0012, B:13:0x0015, B:15:0x001e, B:17:0x0022, B:18:0x004f, B:20:0x0055, B:22:0x005f, B:24:0x007b, B:23:0x0073, B:25:0x008a, B:27:0x0092, B:28:0x009a, B:30:0x00a0, B:44:0x0127, B:49:0x0166, B:50:0x017a, B:31:0x00aa, B:32:0x00c9, B:34:0x00cf, B:36:0x00d7, B:37:0x00da, B:38:0x0103, B:39:0x010b, B:41:0x0111, B:42:0x011b, B:45:0x0145, B:46:0x0146, B:47:0x0151, B:48:0x0152, B:55:0x0180, B:57:0x0186, B:61:0x019c, B:62:0x01a5, B:64:0x01a9, B:68:0x01bf, B:69:0x01c8, B:71:0x01cc, B:72:0x01cf, B:73:0x01da, B:75:0x01e0, B:79:0x01f2, B:80:0x01fc, B:82:0x020d, B:83:0x0212, B:84:0x0213, B:85:0x021e, B:76:0x01e6, B:58:0x0188, B:65:0x01ab), top: B:96:0x0007, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01a9 A[Catch: all -> 0x021f, TRY_LEAVE, TryCatch #4 {, blocks: (B:4:0x0007, B:6:0x000b, B:11:0x0012, B:13:0x0015, B:15:0x001e, B:17:0x0022, B:18:0x004f, B:20:0x0055, B:22:0x005f, B:24:0x007b, B:23:0x0073, B:25:0x008a, B:27:0x0092, B:28:0x009a, B:30:0x00a0, B:44:0x0127, B:49:0x0166, B:50:0x017a, B:31:0x00aa, B:32:0x00c9, B:34:0x00cf, B:36:0x00d7, B:37:0x00da, B:38:0x0103, B:39:0x010b, B:41:0x0111, B:42:0x011b, B:45:0x0145, B:46:0x0146, B:47:0x0151, B:48:0x0152, B:55:0x0180, B:57:0x0186, B:61:0x019c, B:62:0x01a5, B:64:0x01a9, B:68:0x01bf, B:69:0x01c8, B:71:0x01cc, B:72:0x01cf, B:73:0x01da, B:75:0x01e0, B:79:0x01f2, B:80:0x01fc, B:82:0x020d, B:83:0x0212, B:84:0x0213, B:85:0x021e, B:76:0x01e6, B:58:0x0188, B:65:0x01ab), top: B:96:0x0007, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01c8 A[Catch: all -> 0x021f, TryCatch #4 {, blocks: (B:4:0x0007, B:6:0x000b, B:11:0x0012, B:13:0x0015, B:15:0x001e, B:17:0x0022, B:18:0x004f, B:20:0x0055, B:22:0x005f, B:24:0x007b, B:23:0x0073, B:25:0x008a, B:27:0x0092, B:28:0x009a, B:30:0x00a0, B:44:0x0127, B:49:0x0166, B:50:0x017a, B:31:0x00aa, B:32:0x00c9, B:34:0x00cf, B:36:0x00d7, B:37:0x00da, B:38:0x0103, B:39:0x010b, B:41:0x0111, B:42:0x011b, B:45:0x0145, B:46:0x0146, B:47:0x0151, B:48:0x0152, B:55:0x0180, B:57:0x0186, B:61:0x019c, B:62:0x01a5, B:64:0x01a9, B:68:0x01bf, B:69:0x01c8, B:71:0x01cc, B:72:0x01cf, B:73:0x01da, B:75:0x01e0, B:79:0x01f2, B:80:0x01fc, B:82:0x020d, B:83:0x0212, B:84:0x0213, B:85:0x021e, B:76:0x01e6, B:58:0x0188, B:65:0x01ab), top: B:96:0x0007, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01cc A[Catch: all -> 0x021f, TryCatch #4 {, blocks: (B:4:0x0007, B:6:0x000b, B:11:0x0012, B:13:0x0015, B:15:0x001e, B:17:0x0022, B:18:0x004f, B:20:0x0055, B:22:0x005f, B:24:0x007b, B:23:0x0073, B:25:0x008a, B:27:0x0092, B:28:0x009a, B:30:0x00a0, B:44:0x0127, B:49:0x0166, B:50:0x017a, B:31:0x00aa, B:32:0x00c9, B:34:0x00cf, B:36:0x00d7, B:37:0x00da, B:38:0x0103, B:39:0x010b, B:41:0x0111, B:42:0x011b, B:45:0x0145, B:46:0x0146, B:47:0x0151, B:48:0x0152, B:55:0x0180, B:57:0x0186, B:61:0x019c, B:62:0x01a5, B:64:0x01a9, B:68:0x01bf, B:69:0x01c8, B:71:0x01cc, B:72:0x01cf, B:73:0x01da, B:75:0x01e0, B:79:0x01f2, B:80:0x01fc, B:82:0x020d, B:83:0x0212, B:84:0x0213, B:85:0x021e, B:76:0x01e6, B:58:0x0188, B:65:0x01ab), top: B:96:0x0007, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01e0 A[Catch: all -> 0x021f, TRY_LEAVE, TryCatch #4 {, blocks: (B:4:0x0007, B:6:0x000b, B:11:0x0012, B:13:0x0015, B:15:0x001e, B:17:0x0022, B:18:0x004f, B:20:0x0055, B:22:0x005f, B:24:0x007b, B:23:0x0073, B:25:0x008a, B:27:0x0092, B:28:0x009a, B:30:0x00a0, B:44:0x0127, B:49:0x0166, B:50:0x017a, B:31:0x00aa, B:32:0x00c9, B:34:0x00cf, B:36:0x00d7, B:37:0x00da, B:38:0x0103, B:39:0x010b, B:41:0x0111, B:42:0x011b, B:45:0x0145, B:46:0x0146, B:47:0x0151, B:48:0x0152, B:55:0x0180, B:57:0x0186, B:61:0x019c, B:62:0x01a5, B:64:0x01a9, B:68:0x01bf, B:69:0x01c8, B:71:0x01cc, B:72:0x01cf, B:73:0x01da, B:75:0x01e0, B:79:0x01f2, B:80:0x01fc, B:82:0x020d, B:83:0x0212, B:84:0x0213, B:85:0x021e, B:76:0x01e6, B:58:0x0188, B:65:0x01ab), top: B:96:0x0007, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x020d A[Catch: all -> 0x021f, TryCatch #4 {, blocks: (B:4:0x0007, B:6:0x000b, B:11:0x0012, B:13:0x0015, B:15:0x001e, B:17:0x0022, B:18:0x004f, B:20:0x0055, B:22:0x005f, B:24:0x007b, B:23:0x0073, B:25:0x008a, B:27:0x0092, B:28:0x009a, B:30:0x00a0, B:44:0x0127, B:49:0x0166, B:50:0x017a, B:31:0x00aa, B:32:0x00c9, B:34:0x00cf, B:36:0x00d7, B:37:0x00da, B:38:0x0103, B:39:0x010b, B:41:0x0111, B:42:0x011b, B:45:0x0145, B:46:0x0146, B:47:0x0151, B:48:0x0152, B:55:0x0180, B:57:0x0186, B:61:0x019c, B:62:0x01a5, B:64:0x01a9, B:68:0x01bf, B:69:0x01c8, B:71:0x01cc, B:72:0x01cf, B:73:0x01da, B:75:0x01e0, B:79:0x01f2, B:80:0x01fc, B:82:0x020d, B:83:0x0212, B:84:0x0213, B:85:0x021e, B:76:0x01e6, B:58:0x0188, B:65:0x01ab), top: B:96:0x0007, inners: #0, #1, #2, #3 }] */
    public final void start() {
        java.lang.Thread thread;
        java.net.Inet6Address byAddress;
        synchronized (this.lifecycleLock) {
            if (this.closed) {
                throw new java.lang.IllegalStateException("CarPlayBonjour is closed".toString());
            }
            if (this.started) {
                return;
            }
            this.started = true;
            try {
                this.multicastLock.acquire();
                if (this.useInterfaceMdns) {
                    if (this.localAdvertisedAddress == null) {
                        throw new java.lang.IllegalArgumentException("Interface mDNS requires a local advertised address".toString());
                    }
                    java.lang.String str = "carplay-" + kotlin.text.StringsKt.replace$default(this.config.getDeviceId(), ":", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, false, 4, (java.lang.Object) null);
                    final java.util.Map<java.lang.String, java.lang.String> mapFpAirStreamTxtRecords = com.shilapi.xcertplay.network.CarPlayBonjourProtocol.INSTANCE.fpAirStreamTxtRecords(this.config, this.identity);
                    for (java.net.InetAddress inetAddress : this.advertisedAddresses) {
                        if (inetAddress instanceof java.net.Inet6Address) {
                            byAddress = java.net.Inet6Address.getByAddress(str, ((java.net.Inet6Address) inetAddress).getAddress(), ((java.net.Inet6Address) inetAddress).getScopeId());
                        } else {
                            byAddress = java.net.InetAddress.getByAddress(str, inetAddress.getAddress());
                        }
                        java.util.List<javax.jmdns.JmDNS> list = this.interfaceMdns;
                        javax.jmdns.JmDNS jmDNSCreate = javax.jmdns.JmDNS.create(byAddress, str);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jmDNSCreate, "create(...)");
                        list.add(jmDNSCreate);
                    }
                    if (this.interfaceMdns.size() > 1) {
                        final java.lang.Exception[] excArr = new java.lang.Exception[this.interfaceMdns.size()];
                        java.util.List<javax.jmdns.JmDNS> list2 = this.interfaceMdns;
                        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list2, 10));
                        final int i = 0;
                        for (java.lang.Object obj : list2) {
                            int i2 = i + 1;
                            if (i < 0) {
                                kotlin.collections.CollectionsKt.throwIndexOverflow();
                            }
                            final javax.jmdns.JmDNS jmDNS = (javax.jmdns.JmDNS) obj;
                            java.lang.Thread thread2 = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$$ExternalSyntheticLambda3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.shilapi.xcertplay.network.CarPlayBonjour.start$lambda$16$lambda$7$lambda$5(jmDNS, excArr, i, this, mapFpAirStreamTxtRecords);
                                }
                            }, "carplay-mdns-reg-" + i);
                            thread2.setDaemon(true);
                            thread2.start();
                            arrayList.add(thread2);
                            i = i2;
                        }
                        fpJoinRegThreads(arrayList, excArr);
                        java.lang.Exception exc = (java.lang.Exception) kotlin.collections.CollectionsKt.firstOrNull(kotlin.collections.ArraysKt.filterNotNull(excArr));
                        if (exc != null) {
                            throw exc;
                        }
                    } else {
                        java.util.Iterator<T> it2 = this.interfaceMdns.iterator();
                        while (it2.hasNext()) {
                            start$lambda$16$registerOne(this, mapFpAirStreamTxtRecords, (javax.jmdns.JmDNS) it2.next());
                        }
                    }
                    this.publishedFamilies = kotlin.collections.CollectionsKt.joinToString$default(this.advertisedAddresses, ",", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$$ExternalSyntheticLambda4
                        public final java.lang.Object invoke(java.lang.Object obj2) {
                            return com.shilapi.xcertplay.network.CarPlayBonjour.start$lambda$16$lambda$10((java.net.InetAddress) obj2);
                        }
                    }, 30, (java.lang.Object) null);
                } else {
                    fpEnrollAirStream();
                    this.registrationRequested = true;
                    fpFetchNsdMgr().discoverServices(CARPLAY_CONTROL_SERVICE_TYPE, 1, this.discoveryListener);
                    this.discoveryRequested = true;
                }
                java.lang.Thread thread3 = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$$ExternalSyntheticLambda5
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    @Override // java.lang.Runnable
                    public final void run() throws kotlin.NoWhenBranchMatchedException {
                        this.f$0.runWorker();
                    }
                }, WORKER_NAME);
                thread3.setDaemon(true);
                thread3.start();
                this.worker = thread3;
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            } catch (java.lang.Exception e) {
                this.closed = true;
                if (this.registrationRequested) {
                    this.registrationRequested = false;
                    try {
                        kotlin.Result.Companion companion = kotlin.Result.Companion;
                        fpFetchNsdMgr().unregisterService(this.registrationListener);
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } catch (java.lang.Throwable th) {
                        kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    }
                    if (this.discoveryRequested) {
                        this.discoveryRequested = false;
                        try {
                            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                            fpFetchNsdMgr().stopServiceDiscovery(this.discoveryListener);
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (java.lang.Throwable th2) {
                            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                        }
                        thread = this.worker;
                        if (thread != null) {
                            thread.interrupt();
                        }
                        this.worker = null;
                        for (javax.jmdns.JmDNS jmDNS2 : this.interfaceMdns) {
                            try {
                                kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                                jmDNS2.close();
                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            } catch (java.lang.Throwable th3) {
                                kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
                            }
                        }
                        this.interfaceMdns.clear();
                        this.publishedFamilies = "none";
                        if (this.multicastLock.isHeld()) {
                            this.multicastLock.release();
                            throw e;
                        }
                        throw e;
                    }
                    thread = this.worker;
                    if (thread != null) {
                        thread.interrupt();
                    }
                    this.worker = null;
                    while (r2.hasNext()) {
                        kotlin.Result.Companion companion7 = kotlin.Result.Companion;
                        jmDNS2.close();
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    }
                    this.interfaceMdns.clear();
                    this.publishedFamilies = "none";
                    if (this.multicastLock.isHeld()) {
                        this.multicastLock.release();
                        throw e;
                    }
                    throw e;
                }
                if (this.discoveryRequested) {
                    this.discoveryRequested = false;
                    kotlin.Result.Companion companion8 = kotlin.Result.Companion;
                    fpFetchNsdMgr().stopServiceDiscovery(this.discoveryListener);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    thread = this.worker;
                    if (thread != null) {
                        thread.interrupt();
                    }
                    this.worker = null;
                    while (r2.hasNext()) {
                        kotlin.Result.Companion companion9 = kotlin.Result.Companion;
                        jmDNS2.close();
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    }
                    this.interfaceMdns.clear();
                    this.publishedFamilies = "none";
                    if (this.multicastLock.isHeld()) {
                        this.multicastLock.release();
                        throw e;
                    }
                    throw e;
                }
                thread = this.worker;
                if (thread != null) {
                    thread.interrupt();
                }
                this.worker = null;
                while (r2.hasNext()) {
                    kotlin.Result.Companion companion10 = kotlin.Result.Companion;
                    jmDNS2.close();
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                }
                this.interfaceMdns.clear();
                this.publishedFamilies = "none";
                if (this.multicastLock.isHeld()) {
                    this.multicastLock.release();
                    throw e;
                }
                throw e;
                throw th;
            }
        }
    }

    private static final void start$lambda$16$registerOne(com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour, java.util.Map<java.lang.String, java.lang.String> map, javax.jmdns.JmDNS jmDNS) {
        jmDNS.addServiceListener("_carplay-ctrl._tcp.local.", carPlayBonjour.interfaceListener);
        jmDNS.registerService(javax.jmdns.ServiceInfo.create("_airplay._tcp.local.", carPlayBonjour.config.getDeviceName(), carPlayBonjour.config.getPort(), 0, 0, map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$16$lambda$7$lambda$5(javax.jmdns.JmDNS jmDNS, java.lang.Exception[] excArr, int i, com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour, java.util.Map map) {
        try {
            start$lambda$16$registerOne(carPlayBonjour, map, jmDNS);
        } catch (java.lang.Exception e) {
            excArr[i] = e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence start$lambda$16$lambda$10(java.net.InetAddress inetAddress) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return inetAddress instanceof java.net.Inet4Address ? com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV4 : com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0037 A[Catch: all -> 0x0158, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:9:0x000a, B:11:0x0011, B:15:0x002a, B:16:0x0033, B:18:0x0037, B:22:0x0050, B:23:0x0059, B:29:0x0077, B:30:0x007a, B:32:0x00a3, B:33:0x00a6, B:35:0x00ae, B:36:0x00b3, B:28:0x006d, B:12:0x0013, B:25:0x005d, B:19:0x0039), top: B:64:0x0003, inners: #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: all -> 0x0158, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:9:0x000a, B:11:0x0011, B:15:0x002a, B:16:0x0033, B:18:0x0037, B:22:0x0050, B:23:0x0059, B:29:0x0077, B:30:0x007a, B:32:0x00a3, B:33:0x00a6, B:35:0x00ae, B:36:0x00b3, B:28:0x006d, B:12:0x0013, B:25:0x005d, B:19:0x0039), top: B:64:0x0003, inners: #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x007a A[Catch: all -> 0x0158, TryCatch #1 {, blocks: (B:4:0x0003, B:9:0x000a, B:11:0x0011, B:15:0x002a, B:16:0x0033, B:18:0x0037, B:22:0x0050, B:23:0x0059, B:29:0x0077, B:30:0x007a, B:32:0x00a3, B:33:0x00a6, B:35:0x00ae, B:36:0x00b3, B:28:0x006d, B:12:0x0013, B:25:0x005d, B:19:0x0039), top: B:64:0x0003, inners: #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a3 A[Catch: all -> 0x0158, TryCatch #1 {, blocks: (B:4:0x0003, B:9:0x000a, B:11:0x0011, B:15:0x002a, B:16:0x0033, B:18:0x0037, B:22:0x0050, B:23:0x0059, B:29:0x0077, B:30:0x007a, B:32:0x00a3, B:33:0x00a6, B:35:0x00ae, B:36:0x00b3, B:28:0x006d, B:12:0x0013, B:25:0x005d, B:19:0x0039), top: B:64:0x0003, inners: #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae A[Catch: all -> 0x0158, TryCatch #1 {, blocks: (B:4:0x0003, B:9:0x000a, B:11:0x0011, B:15:0x002a, B:16:0x0033, B:18:0x0037, B:22:0x0050, B:23:0x0059, B:29:0x0077, B:30:0x007a, B:32:0x00a3, B:33:0x00a6, B:35:0x00ae, B:36:0x00b3, B:28:0x006d, B:12:0x0013, B:25:0x005d, B:19:0x0039), top: B:64:0x0003, inners: #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:50:0x0121  */
    /* JADX WARN: Code duplicated, block: B:57:0x0154  */
    /* JADX WARN: Code duplicated, block: B:62:0x0139 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0152 A[EDGE_INSN: B:76:0x0152->B:56:0x0152 BREAK  A[LOOP:1: B:48:0x011b->B:77:0x011b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        java.net.Socket socket;
        java.lang.Object obj;
        java.util.List list;
        java.lang.Thread thread;
        java.util.ArrayList<java.lang.Thread> arrayList;
        long jNanoTime;
        long millis;
        synchronized (this.lifecycleLock) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            int i = 0;
            if (this.registrationRequested) {
                this.registrationRequested = false;
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour = this;
                    fpFetchNsdMgr().unregisterService(this.registrationListener);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (this.discoveryRequested) {
                    this.discoveryRequested = false;
                    try {
                        kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                        com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour2 = this;
                        fpFetchNsdMgr().stopServiceDiscovery(this.discoveryListener);
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } catch (java.lang.Throwable th2) {
                        kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                    }
                    socket = this.activeSocket;
                    if (socket != null) {
                        try {
                            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                            com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour3 = this;
                            socket.close();
                            obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (java.lang.Throwable th3) {
                            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
                        }
                        kotlin.Result.box-impl(obj);
                        this.activeSocket = null;
                        this.services.clear();
                        this.interfaceServices.clear();
                        this.discoveryEvents.clear();
                        list = kotlin.collections.CollectionsKt.toList(this.interfaceMdns);
                        this.interfaceMdns.clear();
                        this.publishedFamilies = "none";
                        thread = this.worker;
                        this.worker = null;
                        if (thread != null) {
                            thread.interrupt();
                        }
                        if (this.multicastLock.isHeld()) {
                            this.multicastLock.release();
                        }
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                        if (!list.isEmpty()) {
                            java.util.List list2 = list;
                            arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list2, 10));
                            for (java.lang.Object obj2 : list2) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                                }
                                final javax.jmdns.JmDNS jmDNS = (javax.jmdns.JmDNS) obj2;
                                java.lang.Thread thread2 = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$$ExternalSyntheticLambda2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        com.shilapi.xcertplay.network.CarPlayBonjour.close$lambda$25$lambda$23(this.f$0, jmDNS);
                                    }
                                }, "carplay-mdns-close-" + i);
                                thread2.setDaemon(true);
                                thread2.start();
                                arrayList.add(thread2);
                                i = i2;
                            }
                            jNanoTime = java.lang.System.nanoTime() + java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(350L);
                            for (java.lang.Thread thread3 : arrayList) {
                                millis = java.util.concurrent.TimeUnit.NANOSECONDS.toMillis(jNanoTime - java.lang.System.nanoTime());
                                if (millis > 0) {
                                    break;
                                }
                                try {
                                    kotlin.Result.Companion companion7 = kotlin.Result.Companion;
                                    com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour4 = this;
                                    thread3.join(millis);
                                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                } catch (java.lang.Throwable th4) {
                                    kotlin.Result.Companion companion8 = kotlin.Result.Companion;
                                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
                                }
                            }
                        }
                        if (thread != null) {
                            fpOpJoinWorker(thread);
                            return;
                        }
                        return;
                    }
                    this.activeSocket = null;
                    this.services.clear();
                    this.interfaceServices.clear();
                    this.discoveryEvents.clear();
                    list = kotlin.collections.CollectionsKt.toList(this.interfaceMdns);
                    this.interfaceMdns.clear();
                    this.publishedFamilies = "none";
                    thread = this.worker;
                    this.worker = null;
                    if (thread != null) {
                        thread.interrupt();
                    }
                    if (this.multicastLock.isHeld()) {
                        this.multicastLock.release();
                    }
                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                    if (!list.isEmpty()) {
                        java.util.List list3 = list;
                        arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list3, 10));
                        while (r2.hasNext()) {
                            int i3 = i + 1;
                            if (i < 0) {
                                kotlin.collections.CollectionsKt.throwIndexOverflow();
                            }
                            final javax.jmdns.JmDNS jmDNS2 = (javax.jmdns.JmDNS) obj2;
                            java.lang.Thread thread4 = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$$ExternalSyntheticLambda2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.shilapi.xcertplay.network.CarPlayBonjour.close$lambda$25$lambda$23(this.f$0, jmDNS2);
                                }
                            }, "carplay-mdns-close-" + i);
                            thread4.setDaemon(true);
                            thread4.start();
                            arrayList.add(thread4);
                            i = i3;
                        }
                        jNanoTime = java.lang.System.nanoTime() + java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(350L);
                        while (r0.hasNext()) {
                            millis = java.util.concurrent.TimeUnit.NANOSECONDS.toMillis(jNanoTime - java.lang.System.nanoTime());
                            if (millis > 0) {
                                break;
                                break;
                            }
                            kotlin.Result.Companion companion9 = kotlin.Result.Companion;
                            com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour5 = this;
                            thread3.join(millis);
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        }
                    }
                    if (thread != null) {
                        fpOpJoinWorker(thread);
                        return;
                    }
                    return;
                }
                socket = this.activeSocket;
                if (socket != null) {
                    kotlin.Result.Companion companion10 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour6 = this;
                    socket.close();
                    obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    kotlin.Result.box-impl(obj);
                    this.activeSocket = null;
                    this.services.clear();
                    this.interfaceServices.clear();
                    this.discoveryEvents.clear();
                    list = kotlin.collections.CollectionsKt.toList(this.interfaceMdns);
                    this.interfaceMdns.clear();
                    this.publishedFamilies = "none";
                    thread = this.worker;
                    this.worker = null;
                    if (thread != null) {
                        thread.interrupt();
                    }
                    if (this.multicastLock.isHeld()) {
                        this.multicastLock.release();
                    }
                    kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                    if (!list.isEmpty()) {
                        java.util.List list4 = list;
                        arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list4, 10));
                        while (r2.hasNext()) {
                            int i4 = i + 1;
                            if (i < 0) {
                                kotlin.collections.CollectionsKt.throwIndexOverflow();
                            }
                            final javax.jmdns.JmDNS jmDNS3 = (javax.jmdns.JmDNS) obj2;
                            java.lang.Thread thread5 = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$$ExternalSyntheticLambda2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.shilapi.xcertplay.network.CarPlayBonjour.close$lambda$25$lambda$23(this.f$0, jmDNS3);
                                }
                            }, "carplay-mdns-close-" + i);
                            thread5.setDaemon(true);
                            thread5.start();
                            arrayList.add(thread5);
                            i = i4;
                        }
                        jNanoTime = java.lang.System.nanoTime() + java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(350L);
                        while (r0.hasNext()) {
                            millis = java.util.concurrent.TimeUnit.NANOSECONDS.toMillis(jNanoTime - java.lang.System.nanoTime());
                            if (millis > 0) {
                                break;
                                break;
                            }
                            kotlin.Result.Companion companion11 = kotlin.Result.Companion;
                            com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour7 = this;
                            thread3.join(millis);
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        }
                    }
                    if (thread != null) {
                        fpOpJoinWorker(thread);
                        return;
                    }
                    return;
                }
                this.activeSocket = null;
                this.services.clear();
                this.interfaceServices.clear();
                this.discoveryEvents.clear();
                list = kotlin.collections.CollectionsKt.toList(this.interfaceMdns);
                this.interfaceMdns.clear();
                this.publishedFamilies = "none";
                thread = this.worker;
                this.worker = null;
                if (thread != null) {
                    thread.interrupt();
                }
                if (this.multicastLock.isHeld()) {
                    this.multicastLock.release();
                }
                kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                if (!list.isEmpty()) {
                    java.util.List list5 = list;
                    arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list5, 10));
                    while (r2.hasNext()) {
                        int i5 = i + 1;
                        if (i < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        final javax.jmdns.JmDNS jmDNS4 = (javax.jmdns.JmDNS) obj2;
                        java.lang.Thread thread6 = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.shilapi.xcertplay.network.CarPlayBonjour.close$lambda$25$lambda$23(this.f$0, jmDNS4);
                            }
                        }, "carplay-mdns-close-" + i);
                        thread6.setDaemon(true);
                        thread6.start();
                        arrayList.add(thread6);
                        i = i5;
                    }
                    jNanoTime = java.lang.System.nanoTime() + java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(350L);
                    while (r0.hasNext()) {
                        millis = java.util.concurrent.TimeUnit.NANOSECONDS.toMillis(jNanoTime - java.lang.System.nanoTime());
                        if (millis > 0) {
                            break;
                            break;
                        }
                        kotlin.Result.Companion companion12 = kotlin.Result.Companion;
                        com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour8 = this;
                        thread3.join(millis);
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    }
                }
                if (thread != null) {
                    fpOpJoinWorker(thread);
                    return;
                }
                return;
            }
            if (this.discoveryRequested) {
                this.discoveryRequested = false;
                kotlin.Result.Companion companion13 = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour9 = this;
                fpFetchNsdMgr().stopServiceDiscovery(this.discoveryListener);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                socket = this.activeSocket;
                if (socket != null) {
                    kotlin.Result.Companion companion14 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour10 = this;
                    socket.close();
                    obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    kotlin.Result.box-impl(obj);
                    this.activeSocket = null;
                    this.services.clear();
                    this.interfaceServices.clear();
                    this.discoveryEvents.clear();
                    list = kotlin.collections.CollectionsKt.toList(this.interfaceMdns);
                    this.interfaceMdns.clear();
                    this.publishedFamilies = "none";
                    thread = this.worker;
                    this.worker = null;
                    if (thread != null) {
                        thread.interrupt();
                    }
                    if (this.multicastLock.isHeld()) {
                        this.multicastLock.release();
                    }
                    kotlin.Unit unit5 = kotlin.Unit.INSTANCE;
                    if (!list.isEmpty()) {
                        java.util.List list6 = list;
                        arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list6, 10));
                        while (r2.hasNext()) {
                            int i6 = i + 1;
                            if (i < 0) {
                                kotlin.collections.CollectionsKt.throwIndexOverflow();
                            }
                            final javax.jmdns.JmDNS jmDNS5 = (javax.jmdns.JmDNS) obj2;
                            java.lang.Thread thread7 = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$$ExternalSyntheticLambda2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.shilapi.xcertplay.network.CarPlayBonjour.close$lambda$25$lambda$23(this.f$0, jmDNS5);
                                }
                            }, "carplay-mdns-close-" + i);
                            thread7.setDaemon(true);
                            thread7.start();
                            arrayList.add(thread7);
                            i = i6;
                        }
                        jNanoTime = java.lang.System.nanoTime() + java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(350L);
                        while (r0.hasNext()) {
                            millis = java.util.concurrent.TimeUnit.NANOSECONDS.toMillis(jNanoTime - java.lang.System.nanoTime());
                            if (millis > 0) {
                                break;
                                break;
                            }
                            kotlin.Result.Companion companion15 = kotlin.Result.Companion;
                            com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour11 = this;
                            thread3.join(millis);
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        }
                    }
                    if (thread != null) {
                        fpOpJoinWorker(thread);
                        return;
                    }
                    return;
                }
                this.activeSocket = null;
                this.services.clear();
                this.interfaceServices.clear();
                this.discoveryEvents.clear();
                list = kotlin.collections.CollectionsKt.toList(this.interfaceMdns);
                this.interfaceMdns.clear();
                this.publishedFamilies = "none";
                thread = this.worker;
                this.worker = null;
                if (thread != null) {
                    thread.interrupt();
                }
                if (this.multicastLock.isHeld()) {
                    this.multicastLock.release();
                }
                kotlin.Unit unit6 = kotlin.Unit.INSTANCE;
                if (!list.isEmpty()) {
                    java.util.List list7 = list;
                    arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list7, 10));
                    while (r2.hasNext()) {
                        int i7 = i + 1;
                        if (i < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        final javax.jmdns.JmDNS jmDNS6 = (javax.jmdns.JmDNS) obj2;
                        java.lang.Thread thread8 = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.shilapi.xcertplay.network.CarPlayBonjour.close$lambda$25$lambda$23(this.f$0, jmDNS6);
                            }
                        }, "carplay-mdns-close-" + i);
                        thread8.setDaemon(true);
                        thread8.start();
                        arrayList.add(thread8);
                        i = i7;
                    }
                    jNanoTime = java.lang.System.nanoTime() + java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(350L);
                    while (r0.hasNext()) {
                        millis = java.util.concurrent.TimeUnit.NANOSECONDS.toMillis(jNanoTime - java.lang.System.nanoTime());
                        if (millis > 0) {
                            break;
                            break;
                        }
                        kotlin.Result.Companion companion16 = kotlin.Result.Companion;
                        com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour12 = this;
                        thread3.join(millis);
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    }
                }
                if (thread != null) {
                    fpOpJoinWorker(thread);
                    return;
                }
                return;
            }
            socket = this.activeSocket;
            if (socket != null) {
                kotlin.Result.Companion companion17 = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour13 = this;
                socket.close();
                obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                kotlin.Result.box-impl(obj);
                this.activeSocket = null;
                this.services.clear();
                this.interfaceServices.clear();
                this.discoveryEvents.clear();
                list = kotlin.collections.CollectionsKt.toList(this.interfaceMdns);
                this.interfaceMdns.clear();
                this.publishedFamilies = "none";
                thread = this.worker;
                this.worker = null;
                if (thread != null) {
                    thread.interrupt();
                }
                if (this.multicastLock.isHeld()) {
                    this.multicastLock.release();
                }
                kotlin.Unit unit7 = kotlin.Unit.INSTANCE;
                if (!list.isEmpty()) {
                    java.util.List list8 = list;
                    arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list8, 10));
                    while (r2.hasNext()) {
                        int i8 = i + 1;
                        if (i < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        final javax.jmdns.JmDNS jmDNS7 = (javax.jmdns.JmDNS) obj2;
                        java.lang.Thread thread9 = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.shilapi.xcertplay.network.CarPlayBonjour.close$lambda$25$lambda$23(this.f$0, jmDNS7);
                            }
                        }, "carplay-mdns-close-" + i);
                        thread9.setDaemon(true);
                        thread9.start();
                        arrayList.add(thread9);
                        i = i8;
                    }
                    jNanoTime = java.lang.System.nanoTime() + java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(350L);
                    while (r0.hasNext()) {
                        millis = java.util.concurrent.TimeUnit.NANOSECONDS.toMillis(jNanoTime - java.lang.System.nanoTime());
                        if (millis > 0) {
                            break;
                            break;
                        }
                        kotlin.Result.Companion companion18 = kotlin.Result.Companion;
                        com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour14 = this;
                        thread3.join(millis);
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    }
                }
                if (thread != null) {
                    fpOpJoinWorker(thread);
                    return;
                }
                return;
            }
            this.activeSocket = null;
            this.services.clear();
            this.interfaceServices.clear();
            this.discoveryEvents.clear();
            list = kotlin.collections.CollectionsKt.toList(this.interfaceMdns);
            this.interfaceMdns.clear();
            this.publishedFamilies = "none";
            thread = this.worker;
            this.worker = null;
            if (thread != null) {
                thread.interrupt();
            }
            if (this.multicastLock.isHeld()) {
                this.multicastLock.release();
            }
            kotlin.Unit unit8 = kotlin.Unit.INSTANCE;
            if (!list.isEmpty()) {
                java.util.List list9 = list;
                arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list9, 10));
                while (r2.hasNext()) {
                    int i9 = i + 1;
                    if (i < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    final javax.jmdns.JmDNS jmDNS8 = (javax.jmdns.JmDNS) obj2;
                    java.lang.Thread thread10 = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.shilapi.xcertplay.network.CarPlayBonjour.close$lambda$25$lambda$23(this.f$0, jmDNS8);
                        }
                    }, "carplay-mdns-close-" + i);
                    thread10.setDaemon(true);
                    thread10.start();
                    arrayList.add(thread10);
                    i = i9;
                }
                jNanoTime = java.lang.System.nanoTime() + java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(350L);
                while (r0.hasNext()) {
                    millis = java.util.concurrent.TimeUnit.NANOSECONDS.toMillis(jNanoTime - java.lang.System.nanoTime());
                    if (millis > 0) {
                        break;
                        break;
                    }
                    kotlin.Result.Companion companion19 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour15 = this;
                    thread3.join(millis);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                }
            }
            if (thread != null) {
                fpOpJoinWorker(thread);
                return;
            }
            return;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$25$lambda$23(com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour, javax.jmdns.JmDNS jmDNS) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            jmDNS.close();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    private final void fpEnrollAirStream() {
        android.net.nsd.NsdServiceInfo nsdServiceInfo = new android.net.nsd.NsdServiceInfo();
        nsdServiceInfo.setServiceName(this.config.getDeviceName());
        nsdServiceInfo.setServiceType(AIRPLAY_SERVICE_TYPE);
        nsdServiceInfo.setPort(this.config.getPort());
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : com.shilapi.xcertplay.network.CarPlayBonjourProtocol.INSTANCE.fpAirStreamTxtRecords(this.config, this.identity).entrySet()) {
            nsdServiceInfo.setAttribute(entry.getKey(), entry.getValue());
        }
        java.net.InetAddress inetAddress = this.localAdvertisedAddress;
        if (inetAddress != null) {
            nsdServiceInfo.setHost(inetAddress);
        }
        fpFetchNsdMgr().registerService(nsdServiceInfo, 1, this.registrationListener);
    }

    private final java.net.InetAddress fpAdvertisedPeerAddr() {
        java.lang.String string;
        java.lang.String str = this.advertisedHost;
        if (str != null && (string = kotlin.text.StringsKt.trim(str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                try {
                    java.net.InetAddress byName = java.net.InetAddress.getByName(kotlin.text.StringsKt.removeSurrounding(string, "[", "]"));
                    if (byName.isLoopbackAddress()) {
                        throw new java.lang.IllegalArgumentException("advertisedHost must not be a loopback address".toString());
                    }
                    if (!(byName instanceof java.net.Inet6Address) || ((java.net.Inet6Address) byName).isLinkLocalAddress()) {
                        return byName;
                    }
                    throw new java.lang.IllegalArgumentException("advertisedHost must be link-local IPv6 or IPv4".toString());
                } catch (java.lang.Exception e) {
                    throw new java.lang.IllegalArgumentException("Invalid advertised host: " + string, e);
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void runWorker() throws kotlin.NoWhenBranchMatchedException {
        while (!this.closed) {
            if (this.useInterfaceMdns) {
                while (true) {
                    try {
                        try {
                            com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery discoveryPoll = this.discoveryEvents.poll();
                            if (discoveryPoll == null) {
                                break;
                            } else {
                                emit(discoveryPoll);
                            }
                        } catch (java.lang.Exception e) {
                            if (!this.closed) {
                                com.shilapi.xcertplay.DiagnosticLog.w(TAG, "Interface CarPlay service handling failed", e);
                            }
                        }
                    } catch (java.lang.InterruptedException unused) {
                        return;
                    }
                }
                kotlin.Pair<com.shilapi.xcertplay.network.CarPlayBonjourEndpoint, java.net.InetAddress> pairPoll = this.interfaceServices.poll(500L, java.util.concurrent.TimeUnit.MILLISECONDS);
                if (pairPoll != null) {
                    com.shilapi.xcertplay.network.CarPlayBonjourEndpoint carPlayBonjourEndpoint = (com.shilapi.xcertplay.network.CarPlayBonjourEndpoint) pairPoll.component1();
                    java.net.InetAddress inetAddress = (java.net.InetAddress) pairPoll.component2();
                    emit(new com.shilapi.xcertplay.network.CarPlayBonjourEvent.Resolved(carPlayBonjourEndpoint));
                    com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed probedProbe = probe(carPlayBonjourEndpoint, inetAddress);
                    if (probedProbe != null) {
                        emit(probedProbe);
                    }
                }
            } else {
                android.net.nsd.NsdServiceInfo nsdServiceInfoPoll = this.services.poll(500L, java.util.concurrent.TimeUnit.MILLISECONDS);
                if (nsdServiceInfoPoll == null) {
                    continue;
                } else {
                    if (this.closed) {
                        return;
                    }
                    try {
                        fpProcessSvc(nsdServiceInfoPoll);
                    } catch (java.lang.Exception e2) {
                        if (!this.closed) {
                            com.shilapi.xcertplay.DiagnosticLog.w(TAG, "CarPlay control service handling failed", e2);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpProcessSvc(android.net.nsd.NsdServiceInfo nsdServiceInfo) throws kotlin.NoWhenBranchMatchedException, java.lang.InterruptedException {
        java.net.InetAddress inetAddressFpPreferredAddr;
        int port;
        java.lang.String hostAddress;
        byte[] bArr;
        java.lang.String strFpUnpackTxtVal;
        android.net.nsd.NsdServiceInfo nsdServiceInfoFpLocateWithReattempt = fpLocateWithReattempt(nsdServiceInfo);
        if (nsdServiceInfoFpLocateWithReattempt != null && (inetAddressFpPreferredAddr = fpPreferredAddr(nsdServiceInfoFpLocateWithReattempt)) != null && 1 <= (port = nsdServiceInfoFpLocateWithReattempt.getPort()) && port < 65536) {
            java.lang.String serviceName = nsdServiceInfoFpLocateWithReattempt.getServiceName();
            if ((serviceName == null && (serviceName = nsdServiceInfo.getServiceName()) == null) || (hostAddress = inetAddressFpPreferredAddr.getHostAddress()) == null) {
                return;
            }
            java.util.Map<java.lang.String, byte[]> attributes = nsdServiceInfoFpLocateWithReattempt.getAttributes();
            java.lang.String str = null;
            if (attributes != null && (bArr = attributes.get("id")) != null && (strFpUnpackTxtVal = fpUnpackTxtVal(bArr)) != null && !kotlin.text.StringsKt.isBlank(strFpUnpackTxtVal)) {
                str = strFpUnpackTxtVal;
            }
            com.shilapi.xcertplay.network.CarPlayBonjourEndpoint carPlayBonjourEndpoint = new com.shilapi.xcertplay.network.CarPlayBonjourEndpoint(serviceName, hostAddress, port, str);
            emit(new com.shilapi.xcertplay.network.CarPlayBonjourEvent.Resolved(carPlayBonjourEndpoint));
            com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed probedProbe = probe(carPlayBonjourEndpoint, inetAddressFpPreferredAddr);
            if (probedProbe != null) {
                emit(probedProbe);
            }
        }
    }

    private final android.net.nsd.NsdServiceInfo fpLocateWithReattempt(android.net.nsd.NsdServiceInfo nsdServiceInfo) throws java.lang.InterruptedException {
        for (int i = 0; i < 3 && !this.closed; i++) {
            boolean z = true;
            final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
            final java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
            final java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(-1);
            android.net.nsd.NsdManager.ResolveListener resolveListener = new android.net.nsd.NsdManager.ResolveListener() { // from class: com.shilapi.xcertplay.network.CarPlayBonjour$resolveWithRetry$1$listener$1
                @Override // android.net.nsd.NsdManager.ResolveListener
                public void onServiceResolved(android.net.nsd.NsdServiceInfo serviceInfo) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
                    atomicReference.set(serviceInfo);
                    countDownLatch.countDown();
                }

                @Override // android.net.nsd.NsdManager.ResolveListener
                public void onResolveFailed(android.net.nsd.NsdServiceInfo serviceInfo, int errorCode) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
                    atomicInteger.set(errorCode);
                    countDownLatch.countDown();
                }
            };
            try {
                synchronized (this.lifecycleLock) {
                    try {
                        if (this.closed) {
                            z = false;
                        } else {
                            fpFetchNsdMgr().resolveService(nsdServiceInfo, resolveListener);
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
            } catch (java.lang.RuntimeException e) {
                com.shilapi.xcertplay.DiagnosticLog.w(TAG, "CarPlay control service resolution failed", e);
                z = false;
            }
            if (!z) {
                return null;
            }
            if (!countDownLatch.await(10000L, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                com.shilapi.xcertplay.DiagnosticLog.w(TAG, "CarPlay control service resolution timed out");
                return null;
            }
            android.net.nsd.NsdServiceInfo nsdServiceInfo2 = (android.net.nsd.NsdServiceInfo) atomicReference.get();
            if (nsdServiceInfo2 != null) {
                return nsdServiceInfo2;
            }
            if (atomicInteger.get() != 3) {
                com.shilapi.xcertplay.DiagnosticLog.w(TAG, "CarPlay control service resolution failed code=" + atomicInteger.get());
                return null;
            }
            if (!this.closed && i + 1 < 3) {
                java.lang.Thread.sleep(250L);
            }
        }
        return null;
    }

    private final java.net.InetAddress fpPreferredAddr(android.net.nsd.NsdServiceInfo nsdServiceInfo) {
        java.util.List<java.net.InetAddress> listListOfNotNull;
        java.lang.Object obj;
        java.lang.Object next;
        java.lang.Object next2;
        java.net.InetAddress inetAddressFpCommitNativeScope;
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            listListOfNotNull = nsdServiceInfo.getHostAddresses();
            if (listListOfNotNull == null) {
                listListOfNotNull = kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            listListOfNotNull = kotlin.collections.CollectionsKt.listOfNotNull(nsdServiceInfo.getHost());
        }
        java.util.List<java.net.InetAddress> list = listListOfNotNull;
        java.util.Iterator<T> it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            java.net.InetAddress inetAddress = (java.net.InetAddress) next;
            if ((inetAddress instanceof java.net.Inet6Address) && ((java.net.Inet6Address) inetAddress).isLinkLocalAddress()) {
                break;
            }
        }
        java.net.InetAddress inetAddress2 = (java.net.InetAddress) next;
        if (inetAddress2 != null && (inetAddressFpCommitNativeScope = fpCommitNativeScope(inetAddress2)) != null) {
            return inetAddressFpCommitNativeScope;
        }
        java.util.Iterator<T> it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!(((java.net.InetAddress) next2) instanceof java.net.Inet4Address));
        java.net.InetAddress inetAddress3 = (java.net.InetAddress) next2;
        if (inetAddress3 != null) {
            return inetAddress3;
        }
        for (java.lang.Object obj2 : list) {
            if (((java.net.InetAddress) obj2) instanceof java.net.Inet6Address) {
                obj = obj2;
                break;
            }
        }
        java.net.InetAddress inetAddress4 = (java.net.InetAddress) obj;
        return inetAddress4 == null ? (java.net.InetAddress) kotlin.collections.CollectionsKt.firstOrNull(listListOfNotNull) : inetAddress4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.net.InetAddress fpCommitNativeScope(java.net.InetAddress inetAddress) {
        java.lang.Object next;
        java.util.List<java.net.InetAddress> list = this.advertisedAddresses;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : list) {
            if (obj instanceof java.net.Inet6Address) {
                arrayList.add(obj);
            }
        }
        java.util.Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((java.net.Inet6Address) next).getScopeId() == 0);
        java.net.Inet6Address inet6Address = (java.net.Inet6Address) next;
        if (inet6Address != null) {
            int scopeId = inet6Address.getScopeId();
            if ((inetAddress instanceof java.net.Inet6Address) && ((java.net.Inet6Address) inetAddress).getScopeId() == 0) {
                try {
                    java.net.Inet6Address byAddress = java.net.Inet6Address.getByAddress((java.lang.String) null, ((java.net.Inet6Address) inetAddress).getAddress(), scopeId);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(byAddress);
                    return byAddress;
                } catch (java.lang.Exception unused) {
                }
            }
        }
        return inetAddress;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    /* JADX WARN: Code duplicated, block: B:26:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0003 A[SYNTHETIC] */
    private final com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed probe(com.shilapi.xcertplay.network.CarPlayBonjourEndpoint endpoint, java.net.InetAddress address) throws java.lang.InterruptedException {
        int i = 0;
        java.io.IOException e = null;
        while (i < 7) {
            if (this.closed) {
                return null;
            }
            try {
                int i2 = i + 1;
                return new com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed(endpoint, i2, fpOpProbeOnce(address, endpoint.getPort(), i2), null);
            } catch (java.io.IOException e2) {
                e = e2;
                if (this.closed) {
                    return null;
                }
                i++;
                if (i < 7) {
                    java.lang.Thread.sleep(1500L);
                }
            } catch (java.lang.RuntimeException e3) {
                e = new java.io.IOException("AirPlay control probe failed", e3);
                if (this.closed) {
                    return null;
                }
                i++;
                if (i < 7) {
                    java.lang.Thread.sleep(1500L);
                }
            }
        }
        return new com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed(endpoint, 7, null, e);
    }

    private final java.lang.String fpOpProbeOnce(java.net.InetAddress inetAddress, int i, int i2) {
        java.net.Socket socket = new java.net.Socket();
        com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage stage = com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage.CONNECTING;
        synchronized (this.lifecycleLock) {
            if (this.closed) {
                throw new java.lang.IllegalStateException("CarPlayBonjour is closed".toString());
            }
            this.activeSocket = socket;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        try {
            try {
                emit(new com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress(com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage.CONNECTING, i2, inetAddress instanceof java.net.Inet6Address));
                java.net.InetAddress inetAddressFpOriginAddrFor = fpOriginAddrFor(inetAddress);
                if (inetAddressFpOriginAddrFor != null) {
                    socket.bind(new java.net.InetSocketAddress(inetAddressFpOriginAddrFor, 0));
                }
                socket.connect(new java.net.InetSocketAddress(inetAddress, i), 3000);
                com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage stage2 = com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage.TCP_CONNECTED;
                emit(new com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress(com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage.TCP_CONNECTED, i2, inetAddress instanceof java.net.Inet6Address));
                socket.setSoTimeout(3000);
                java.lang.String hostAddress = inetAddress.getHostAddress();
                if (hostAddress == null) {
                    throw new java.io.IOException("AirPlay control service has no host address");
                }
                java.lang.String strFpAttachProbeReq = com.shilapi.xcertplay.network.CarPlayBonjourProtocol.INSTANCE.fpAttachProbeReq(hostAddress, i, this.config.fpFetchOriginRev(), this.config.getDeviceId());
                java.io.OutputStream outputStream = socket.getOutputStream();
                java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.US_ASCII;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(charset, "US_ASCII");
                byte[] bytes = strFpAttachProbeReq.getBytes(charset);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                outputStream.write(bytes);
                outputStream.flush();
                com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage stage3 = com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage.REQUEST_SENT;
                emit(new com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress(com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage.REQUEST_SENT, i2, inetAddress instanceof java.net.Inet6Address));
                java.io.InputStream inputStream = socket.getInputStream();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                java.lang.String strFpScanStateLine = fpScanStateLine(inputStream);
                if (strFpScanStateLine == null) {
                    throw new java.io.IOException("AirPlay control probe returned no status line");
                }
                synchronized (this.lifecycleLock) {
                    if (this.activeSocket == socket) {
                        this.activeSocket = null;
                    }
                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                }
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour = this;
                    socket.close();
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    return strFpScanStateLine;
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    return strFpScanStateLine;
                }
            } catch (java.io.IOException e) {
                if (!this.closed) {
                    emit(new com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeFailed(stage, i2, e));
                }
                throw e;
            }
        } catch (java.lang.Throwable th2) {
            synchronized (this.lifecycleLock) {
                if (this.activeSocket == socket) {
                    this.activeSocket = null;
                }
                kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                try {
                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                    socket.close();
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th3) {
                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
                }
                throw th2;
            }
        }
    }

    private final java.lang.String fpScanStateLine(java.io.InputStream inputStream) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(inputStream);
        while (true) {
            int i = bufferedInputStream.read();
            if (i < 0) {
                if (byteArrayOutputStream.size() == 0) {
                    return null;
                }
                return byteArrayOutputStream.toString(java.nio.charset.StandardCharsets.US_ASCII.name());
            }
            if (i != 10) {
                if (byteArrayOutputStream.size() >= 8192) {
                    throw new java.io.IOException("AirPlay control probe status line over 8192 bytes");
                }
                byteArrayOutputStream.write(i);
            } else {
                java.lang.String string = byteArrayOutputStream.toString(java.nio.charset.StandardCharsets.US_ASCII.name());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return kotlin.text.StringsKt.removeSuffix(string, "\r");
            }
        }
    }

    private final java.net.InetAddress fpOriginAddrFor(java.net.InetAddress inetAddress) {
        java.lang.Object next;
        java.util.Iterator<T> it = this.advertisedAddresses.iterator();
        while (it.hasNext()) {
            next = it.next();
            if ((((java.net.InetAddress) next) instanceof java.net.Inet4Address) == (inetAddress instanceof java.net.Inet4Address)) {
                return (java.net.InetAddress) next;
            }
        }
        next = null;
        return (java.net.InetAddress) next;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void emit(com.shilapi.xcertplay.network.CarPlayBonjourEvent event) throws kotlin.NoWhenBranchMatchedException {
        java.lang.Object obj;
        kotlin.text.MatchResult matchResultFind$default;
        java.util.List groupValues;
        java.lang.String str;
        if (this.closed) {
            return;
        }
        if (event instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery) {
            int i = com.shilapi.xcertplay.network.CarPlayBonjour.WhenMappings.$EnumSwitchMapping$0[((com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery) event).getStage().ordinal()];
            if (i == 1) {
                this.addedCount.incrementAndGet();
            } else if (i == 2) {
                this.addressMismatchCount.incrementAndGet();
            }
        } else if (event instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.Resolved) {
            this.resolvedCount.incrementAndGet();
        } else if (event instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress) {
            com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress probeProgress = (com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress) event;
            if (probeProgress.getStage() == com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage.CONNECTING) {
                this.probeCount.incrementAndGet();
            }
            this.lastProbe.set(probeProgress.getStage().name());
        } else if (event instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeFailed) {
            com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeFailed probeFailed = (com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeFailed) event;
            this.lastProbe.set("failed_after_" + probeFailed.getStage() + "_" + probeFailed.getError().getClass().getSimpleName());
        } else {
            if (!(event instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed)) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed probed = (com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed) event;
            java.lang.String strFpFetchStateLine = probed.fpFetchStateLine();
            java.lang.Integer intOrNull = null;
            intOrNull = null;
            intOrNull = null;
            intOrNull = null;
            if (strFpFetchStateLine != null && (matchResultFind$default = kotlin.text.Regex.find$default(new kotlin.text.Regex("^HTTP/\\d(?:\\.\\d)? (\\d{3})(?: |$)"), strFpFetchStateLine, 0, 2, (java.lang.Object) null)) != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (str = (java.lang.String) groupValues.get(1)) != null) {
                intOrNull = kotlin.text.StringsKt.toIntOrNull(str);
            }
            if (intOrNull != null && new kotlin.ranges.IntRange(200, 299).contains(intOrNull.intValue())) {
                this.successfulProbeCount.incrementAndGet();
            }
            if (probed.getError() == null) {
                java.util.concurrent.atomic.AtomicReference<java.lang.String> atomicReference = this.lastProbe;
                if (intOrNull == null) {
                    obj = intOrNull;
                    obj = "unknown";
                }
                obj = intOrNull;
                atomicReference.set("status_" + obj);
            }
        }
        try {
            this.onEvent.invoke(event);
        } catch (java.lang.RuntimeException e) {
            com.shilapi.xcertplay.DiagnosticLog.w(TAG, "CarPlay Bonjour event callback failed", e);
        }
    }

    private final java.lang.String fpUnpackTxtVal(byte[] bArr) {
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        return kotlin.text.StringsKt.trimEnd(new java.lang.String(bArr, charset), new char[]{0});
    }

    private final void fpOpJoinWorker(java.lang.Thread thread) {
        if (thread == java.lang.Thread.currentThread()) {
            return;
        }
        try {
            thread.join(2000L);
        } catch (java.lang.InterruptedException unused) {
            java.lang.Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: compiled from: CarPlayBonjour.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayBonjour$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "WORKER_NAME", "AIRPLAY_SERVICE_TYPE", "CARPLAY_CONTROL_SERVICE_TYPE", "WORKER_POLL_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RESOLVE_ATTEMPTS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RESOLVE_TIMEOUT_MILLIS", "RESOLVE_RETRY_DELAY_MILLIS", "MAX_PROBE_ATTEMPTS", "PROBE_RETRY_DELAY_MILLIS", "CONNECT_TIMEOUT_MILLIS", "READ_TIMEOUT_MILLIS", "MAX_STATUS_LINE_BYTES", "JOIN_TIMEOUT_MILLIS", "MDNS_CLOSE_JOIN_BUDGET_MILLIS", "FAILURE_NONE", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private static void fpJoinRegThreads(java.util.List<java.lang.Thread> threads, java.lang.Exception[] errors) throws java.lang.InterruptedException {
        long deadline = java.lang.System.nanoTime() + 5_000_000_000L;
        for (java.lang.Thread t : threads) {
            long remMs = Math.max(1L, (deadline - java.lang.System.nanoTime()) / 1_000_000L);
            t.join(remMs);
            if (t.isAlive()) {
                t.interrupt();
                for (int i = 0; i < errors.length; i++) {
                    if (errors[i] == null) {
                        errors[i] = new java.net.SocketTimeoutException("mDNS registration timed out");
                        break;
                    }
                }
            }
        }
    }
}
