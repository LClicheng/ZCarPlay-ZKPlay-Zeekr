package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WifiP2pGroupManager.kt */
@kotlin.Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 |2\u00020\u0001:\u0005xyz{|B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u00100\u001a\u00020\u0006H\u0016J\u0010\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020\u0007H\u0016J\b\u00106\u001a\u00020\u0007H\u0016J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020-H\u0002J\u0018\u0010:\u001a\u00020;2\u0006\u00109\u001a\u00020-2\u0006\u0010<\u001a\u00020=H\u0002J\u0018\u0010>\u001a\u00020\u00072\u0006\u00109\u001a\u00020-2\u0006\u0010?\u001a\u00020@H\u0002J \u0010A\u001a\u00020\u00072\u0006\u00109\u001a\u00020-2\u0006\u0010&\u001a\u00020'2\u0006\u0010B\u001a\u00020CH\u0002J\u0010\u0010D\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010E\u001a\u00020\u00152\u0006\u0010&\u001a\u00020'H\u0002J(\u0010F\u001a\u00020\u00072\u0006\u00109\u001a\u00020-2\u0006\u0010<\u001a\u00020=2\u0006\u0010G\u001a\u0002042\u0006\u00103\u001a\u000204H\u0002J2\u0010H\u001a\u0002022\u0006\u00109\u001a\u00020-2\u0006\u0010&\u001a\u00020'2\b\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010G\u001a\u0002042\u0006\u00103\u001a\u000204H\u0003J0\u0010K\u001a\u0002022\u0006\u00109\u001a\u00020-2\u0006\u0010&\u001a\u00020'2\u0006\u0010L\u001a\u00020C2\u0006\u0010G\u001a\u0002042\u0006\u00103\u001a\u000204H\u0002J\u0012\u0010M\u001a\u0004\u0018\u00010\u00062\u0006\u0010N\u001a\u00020OH\u0002J,\u0010P\u001a\u0004\u0018\u00010O2\u0006\u00109\u001a\u00020-2\u0006\u0010&\u001a\u00020'2\u0006\u0010Q\u001a\u0002042\b\b\u0002\u0010R\u001a\u00020\u0015H\u0002J\"\u0010S\u001a\u0004\u0018\u00010T2\u0006\u00109\u001a\u00020-2\u0006\u0010&\u001a\u00020'2\u0006\u0010Q\u001a\u000204H\u0002J\u0018\u0010U\u001a\u00020\u00152\u0006\u0010V\u001a\u00020W2\u0006\u0010Q\u001a\u000204H\u0002J\u0012\u0010X\u001a\u0004\u0018\u00010T2\u0006\u0010Y\u001a\u00020\u0006H\u0002J\"\u0010Z\u001a\u0004\u0018\u00010T2\u0006\u00109\u001a\u00020-2\u0006\u0010Y\u001a\u00020\u00062\u0006\u0010[\u001a\u000204H\u0002J\b\u0010\\\u001a\u00020]H\u0002J\u0010\u0010^\u001a\u00020\u00152\u0006\u0010_\u001a\u00020]H\u0002J\u0018\u0010`\u001a\u00020\u00072\u0006\u00109\u001a\u00020-2\u0006\u0010&\u001a\u00020'H\u0003J\u0012\u0010a\u001a\u0004\u0018\u00010\u00062\u0006\u0010Y\u001a\u00020\u0006H\u0002J\u0012\u0010b\u001a\u0004\u0018\u00010c2\u0006\u0010Y\u001a\u00020\u0006H\u0002J\u0010\u0010d\u001a\u00020e2\u0006\u0010N\u001a\u00020OH\u0002J\b\u0010f\u001a\u00020JH\u0002J\u0010\u0010g\u001a\u00020\u00062\u0006\u0010h\u001a\u00020\tH\u0002J\u0010\u0010i\u001a\u00020\u00072\u0006\u00109\u001a\u00020-H\u0002J\u0010\u0010j\u001a\u00020\u00072\u0006\u00109\u001a\u00020-H\u0002J\u0010\u0010k\u001a\u00020\u00072\u0006\u00109\u001a\u00020-H\u0002J\u001c\u0010l\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'2\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\u0006H\u0002J$\u0010n\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'2\u0006\u0010o\u001a\u00020\u00152\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010p\u001a\u00020\u00072\u0006\u0010q\u001a\u000204H\u0002J\u0010\u0010r\u001a\u0002042\u0006\u00103\u001a\u000204H\u0002J\u0010\u0010s\u001a\u0002042\u0006\u0010G\u001a\u000204H\u0002J\u0010\u0010t\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\tH\u0002J\u0010\u0010v\u001a\u00020\u00152\u0006\u0010w\u001a\u00020\tH\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \r*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n \r*\u0004\u0018\u00010 0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006}"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiP2pGroupManager;", "Lcom/shilapi/xcertplay/network/WirelessHotspotManager;", "context", "Landroid/content/Context;", "diagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "preferredChannel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;I)V", "appContext", "kotlin.jvm.PlatformType", "p2pManager", "Landroid/net/wifi/p2p/WifiP2pManager;", "stateLock", "Ljava/lang/Object;", "legacyChannelLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "legacyRestrictionOwned", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "random", "Ljava/security/SecureRandom;", "configurationMemory", "Lcom/shilapi/xcertplay/network/P2pConfigurationMemory;", "rememberedAttempt", "Lcom/shilapi/xcertplay/network/P2pConfigurationMemory$Record;", "pendingSuccess", "Lkotlin/Function0;", "carPlayConfirmed", "ownership", "Landroid/content/SharedPreferences;", "ssidPrefix", "getSsidPrefix", "()Ljava/lang/String;", "ssidPrefix$delegate", "Lkotlin/Lazy;", "channel", "Landroid/net/wifi/p2p/WifiP2pManager$Channel;", "callbackThread", "Landroid/os/HandlerThread;", "created", "closed", "startAttempt", "Lcom/shilapi/xcertplay/network/WifiP2pGroupManager$StartAttempt;", "observedCreatedName", "requestedName", "connectionDiagnosticSnapshot", "start", "Lcom/shilapi/xcertplay/network/WirelessHotspotInfo;", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onCarPlayConfirmed", "close", "createChannelListener", "Landroid/net/wifi/p2p/WifiP2pManager$ChannelListener;", "attempt", "createActionListener", "Landroid/net/wifi/p2p/WifiP2pManager$ActionListener;", "request", "Lcom/shilapi/xcertplay/network/WifiP2pGroupManager$CreateRequest;", "failAttempt", "failure", "Ljava/io/IOException;", "requestLegacyOperatingChannel", "selection", "Lcom/shilapi/xcertplay/network/P2pCreationRequest;", "releaseLegacyChannelRestriction", "clearLegacyChannelRestriction", "awaitGroupCreated", "deadlineNanos", "awaitUsableGroup", "credentials", "Lcom/shilapi/xcertplay/network/WifiP2pGroupManager$Credentials;", "awaitUsableGroupLegacy", "creation", "legacyGroupInterface", "group", "Landroid/net/wifi/p2p/WifiP2pGroup;", "requestGroupInfo", "timeoutNanos", "requireResponse", "requestConnectionAddress", "Ljava/net/InetAddress;", "await", "latch", "Ljava/util/concurrent/CountDownLatch;", "interfaceAddress", "interfaceName", "awaitInterfaceAddress", "startupDeadlineNanos", "readStation", "Lcom/shilapi/xcertplay/network/WifiP2pGroupManager$Station;", "checkPrerequisites", "station", "logP2pState", "interfaceHardwareAddress", "networkInterface", "Ljava/net/NetworkInterface;", "groupSecurity", "Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;", "randomCredentials", "randomToken", "length", "ensureStartActive", "ensureStartActiveLocked", "cleanupFailedStart", "removeGroupBlocking", "expectedName", "removeGroup", "waitForCallback", "waitNanos", "nanos", "deadlineAfter", "remainingNanos", "failureReason", "reason", "is5Ghz", "frequencyMHz", "Station", "StartAttempt", "CreateRequest", "Credentials", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WifiP2pGroupManager implements com.shilapi.xcertplay.network.WirelessHotspotManager {

    @java.lang.Deprecated
    public static final long NANOS_PER_MILLISECOND = 1000000;

    @java.lang.Deprecated
    public static final long REMOVE_GROUP_TIMEOUT_MILLIS = 2000;

    @java.lang.Deprecated
    public static final java.lang.String TAG = "xcertplay-usb";

    @java.lang.Deprecated
    public static final java.lang.String TOKEN_ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789";

    @java.lang.Deprecated
    public static final int UNKNOWN_CHANNEL = 0;
    private final android.content.Context appContext;
    private android.os.HandlerThread callbackThread;
    private boolean carPlayConfirmed;
    private android.net.wifi.p2p.WifiP2pManager.Channel channel;
    private boolean closed;
    private final com.shilapi.xcertplay.network.P2pConfigurationMemory configurationMemory;
    private boolean created;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> diagnostic;
    private final java.lang.Object legacyChannelLock;
    private boolean legacyRestrictionOwned;
    private volatile java.lang.String observedCreatedName;
    private final android.content.SharedPreferences ownership;
    private final android.net.wifi.p2p.WifiP2pManager p2pManager;
    private kotlin.jvm.functions.Function0<java.lang.Boolean> pendingSuccess;
    private final int preferredChannel;
    private final java.security.SecureRandom random;
    private com.shilapi.xcertplay.network.P2pConfigurationMemory.Record rememberedAttempt;
    private volatile java.lang.String requestedName;

    /* JADX INFO: renamed from: ssidPrefix$delegate, reason: from kotlin metadata */
    private final kotlin.Lazy ssidPrefix;
    private com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt;
    private final java.lang.Object stateLock;
    private static final com.shilapi.xcertplay.network.WifiP2pGroupManager.Companion Companion = new com.shilapi.xcertplay.network.WifiP2pGroupManager.Companion(null);
    private static final long REQUEST_POLL_NANOS = java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(500);

    /* JADX INFO: compiled from: WifiP2pGroupManager.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.network.P2pCreationMode.values().length];
            try {
                iArr[com.shilapi.xcertplay.network.P2pCreationMode.BAND_5_GHZ.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.P2pCreationMode.BAND_2_GHZ.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final boolean fpVerify5Ghz(int i) {
        return 5150 <= i && i < 5896;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WifiP2pGroupManager(android.content.Context context, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "diagnostic");
        this.diagnostic = function1;
        this.preferredChannel = i;
        if (!com.shilapi.xcertplay.network.WifiP2pChannels.INSTANCE.isValid(i)) {
            throw new java.lang.IllegalArgumentException(("Unsupported Wi-Fi Direct channel: " + i).toString());
        }
        android.content.Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        android.net.wifi.p2p.WifiP2pManager wifiP2pManager = (android.net.wifi.p2p.WifiP2pManager) applicationContext.getSystemService(android.net.wifi.p2p.WifiP2pManager.class);
        if (wifiP2pManager == null) {
            throw new java.lang.IllegalStateException("WifiP2pManager is unavailable");
        }
        this.p2pManager = wifiP2pManager;
        this.stateLock = new java.lang.Object();
        this.legacyChannelLock = new java.lang.Object();
        this.random = new java.security.SecureRandom();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext");
        this.configurationMemory = new com.shilapi.xcertplay.network.P2pConfigurationMemory(applicationContext);
        this.ownership = applicationContext.getSharedPreferences("carplay_wifi_p2p", 0);
        this.ssidPrefix = kotlin.LazyKt.lazy(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda2
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.WifiP2pGroupManager.ssidPrefix_delegate$lambda$5(this.f$0);
            }
        });
    }

    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public void validateReady() {
        super.validateReady();
    }

    public /* synthetic */ WifiP2pGroupManager(android.content.Context context, kotlin.jvm.functions.Function1 function1, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.WifiP2pGroupManager._init_$lambda$0((java.lang.String) obj);
            }
        } : function1, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    private final java.lang.String fpFetchSsidPrefix() {
        return (java.lang.String) this.ssidPrefix.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    public static final java.lang.String ssidPrefix_delegate$lambda$5(com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager) {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(android.provider.Settings.Secure.getString(wifiP2pGroupManager.appContext.getContentResolver(), "android_id"));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.String string = (java.lang.String) obj;
        if (string == null) {
            string = wifiP2pGroupManager.ownership.getString("fallback_id", null);
            if (string == null) {
                string = java.util.UUID.randomUUID().toString();
                if (wifiP2pGroupManager.ownership.edit().putString("fallback_id", string).commit()) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "also(...)");
                } else {
                    throw new java.lang.IllegalStateException("Check failed.");
                }
            }
        } else {
            if (kotlin.text.StringsKt.isBlank(string)) {
                string = null;
            }
            if (string == null) {
                string = wifiP2pGroupManager.ownership.getString("fallback_id", null);
                if (string == null) {
                    string = java.util.UUID.randomUUID().toString();
                    if (wifiP2pGroupManager.ownership.edit().putString("fallback_id", string).commit()) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "also(...)");
                    } else {
                        throw new java.lang.IllegalStateException("Check failed.");
                    }
                }
            }
        }
        com.shilapi.xcertplay.network.P2pOwnership p2pOwnership = com.shilapi.xcertplay.network.P2pOwnership.INSTANCE;
        java.lang.String packageName = wifiP2pGroupManager.appContext.getPackageName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return p2pOwnership.prefix(packageName, string);
    }

    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public java.lang.String connectionDiagnosticSnapshot() {
        android.net.wifi.p2p.WifiP2pManager.Channel channel;
        synchronized (this.stateLock) {
            channel = this.closed ? null : this.channel;
        }
        if (channel == null) {
            return "p2pGroup=unavailable association=unknown";
        }
        final java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
        final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
        try {
            this.p2pManager.requestGroupInfo(channel, new android.net.wifi.p2p.WifiP2pManager.GroupInfoListener() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda0
                @Override // android.net.wifi.p2p.WifiP2pManager.GroupInfoListener
                public final void onGroupInfoAvailable(android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup) {
                    com.shilapi.xcertplay.network.WifiP2pGroupManager.connectionDiagnosticSnapshot$lambda$7(atomicReference, countDownLatch, wifiP2pGroup);
                }
            });
            if (!countDownLatch.await(500L, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                return "p2pGroup=callback_timeout association=unknown";
            }
            android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup = (android.net.wifi.p2p.WifiP2pGroup) atomicReference.get();
            if (wifiP2pGroup == null) {
                return "p2pGroup=absent association=unknown";
            }
            return "p2pGroup=present owner=" + wifiP2pGroup.isGroupOwner() + " sameGroup=" + kotlin.jvm.internal.Intrinsics.areEqual(wifiP2pGroup.getNetworkName(), this.observedCreatedName) + " reportedP2pClients=" + wifiP2pGroup.getClientList().size() + " association=unknown legacyClients=not_exposed";
        } catch (java.lang.InterruptedException unused) {
            java.lang.Thread.currentThread().interrupt();
            return "p2pGroup=interrupted association=unknown";
        } catch (java.lang.RuntimeException e) {
            return "p2pGroup=unavailable failureClass=" + e.getClass().getSimpleName() + " association=unknown";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void connectionDiagnosticSnapshot$lambda$7(java.util.concurrent.atomic.AtomicReference atomicReference, java.util.concurrent.CountDownLatch countDownLatch, android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup) {
        atomicReference.set(wifiP2pGroup);
        countDownLatch.countDown();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x027c A[Catch: Exception -> 0x042c, TryCatch #5 {Exception -> 0x042c, blocks: (B:101:0x0274, B:103:0x027c, B:104:0x0289), top: B:196:0x0274 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0289 A[Catch: Exception -> 0x042c, TRY_LEAVE, TryCatch #5 {Exception -> 0x042c, blocks: (B:101:0x0274, B:103:0x027c, B:104:0x0289), top: B:196:0x0274 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0292  */
    /* JADX WARN: Code duplicated, block: B:107:0x0294  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b4 A[Catch: Exception -> 0x0437, TryCatch #7 {Exception -> 0x0437, blocks: (B:111:0x029e, B:113:0x02b4, B:115:0x02fe, B:118:0x0308, B:147:0x0402, B:148:0x0404, B:156:0x041f, B:159:0x0422, B:160:0x0423, B:119:0x0323, B:122:0x032d, B:124:0x0337, B:131:0x034f, B:133:0x0356, B:135:0x0384, B:138:0x038f, B:139:0x03c4, B:140:0x03c5, B:142:0x03c9, B:145:0x03d8, B:146:0x0401, B:127:0x0344, B:161:0x0424, B:162:0x042b, B:169:0x0435, B:170:0x0436, B:149:0x0405, B:151:0x0410, B:153:0x0414, B:155:0x041b, B:62:0x016c), top: B:194:0x016c, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x02fe A[Catch: Exception -> 0x0437, TryCatch #7 {Exception -> 0x0437, blocks: (B:111:0x029e, B:113:0x02b4, B:115:0x02fe, B:118:0x0308, B:147:0x0402, B:148:0x0404, B:156:0x041f, B:159:0x0422, B:160:0x0423, B:119:0x0323, B:122:0x032d, B:124:0x0337, B:131:0x034f, B:133:0x0356, B:135:0x0384, B:138:0x038f, B:139:0x03c4, B:140:0x03c5, B:142:0x03c9, B:145:0x03d8, B:146:0x0401, B:127:0x0344, B:161:0x0424, B:162:0x042b, B:169:0x0435, B:170:0x0436, B:149:0x0405, B:151:0x0410, B:153:0x0414, B:155:0x041b, B:62:0x016c), top: B:194:0x016c, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0306  */
    /* JADX WARN: Code duplicated, block: B:119:0x0323 A[Catch: Exception -> 0x0437, TryCatch #7 {Exception -> 0x0437, blocks: (B:111:0x029e, B:113:0x02b4, B:115:0x02fe, B:118:0x0308, B:147:0x0402, B:148:0x0404, B:156:0x041f, B:159:0x0422, B:160:0x0423, B:119:0x0323, B:122:0x032d, B:124:0x0337, B:131:0x034f, B:133:0x0356, B:135:0x0384, B:138:0x038f, B:139:0x03c4, B:140:0x03c5, B:142:0x03c9, B:145:0x03d8, B:146:0x0401, B:127:0x0344, B:161:0x0424, B:162:0x042b, B:169:0x0435, B:170:0x0436, B:149:0x0405, B:151:0x0410, B:153:0x0414, B:155:0x041b, B:62:0x016c), top: B:194:0x016c, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x032b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0337 A[Catch: Exception -> 0x0437, TryCatch #7 {Exception -> 0x0437, blocks: (B:111:0x029e, B:113:0x02b4, B:115:0x02fe, B:118:0x0308, B:147:0x0402, B:148:0x0404, B:156:0x041f, B:159:0x0422, B:160:0x0423, B:119:0x0323, B:122:0x032d, B:124:0x0337, B:131:0x034f, B:133:0x0356, B:135:0x0384, B:138:0x038f, B:139:0x03c4, B:140:0x03c5, B:142:0x03c9, B:145:0x03d8, B:146:0x0401, B:127:0x0344, B:161:0x0424, B:162:0x042b, B:169:0x0435, B:170:0x0436, B:149:0x0405, B:151:0x0410, B:153:0x0414, B:155:0x041b, B:62:0x016c), top: B:194:0x016c, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0354  */
    /* JADX WARN: Code duplicated, block: B:135:0x0384 A[Catch: Exception -> 0x0437, TryCatch #7 {Exception -> 0x0437, blocks: (B:111:0x029e, B:113:0x02b4, B:115:0x02fe, B:118:0x0308, B:147:0x0402, B:148:0x0404, B:156:0x041f, B:159:0x0422, B:160:0x0423, B:119:0x0323, B:122:0x032d, B:124:0x0337, B:131:0x034f, B:133:0x0356, B:135:0x0384, B:138:0x038f, B:139:0x03c4, B:140:0x03c5, B:142:0x03c9, B:145:0x03d8, B:146:0x0401, B:127:0x0344, B:161:0x0424, B:162:0x042b, B:169:0x0435, B:170:0x0436, B:149:0x0405, B:151:0x0410, B:153:0x0414, B:155:0x041b, B:62:0x016c), top: B:194:0x016c, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x038e  */
    /* JADX WARN: Code duplicated, block: B:138:0x038f A[Catch: Exception -> 0x0437, TryCatch #7 {Exception -> 0x0437, blocks: (B:111:0x029e, B:113:0x02b4, B:115:0x02fe, B:118:0x0308, B:147:0x0402, B:148:0x0404, B:156:0x041f, B:159:0x0422, B:160:0x0423, B:119:0x0323, B:122:0x032d, B:124:0x0337, B:131:0x034f, B:133:0x0356, B:135:0x0384, B:138:0x038f, B:139:0x03c4, B:140:0x03c5, B:142:0x03c9, B:145:0x03d8, B:146:0x0401, B:127:0x0344, B:161:0x0424, B:162:0x042b, B:169:0x0435, B:170:0x0436, B:149:0x0405, B:151:0x0410, B:153:0x0414, B:155:0x041b, B:62:0x016c), top: B:194:0x016c, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x03c5 A[Catch: Exception -> 0x0437, TryCatch #7 {Exception -> 0x0437, blocks: (B:111:0x029e, B:113:0x02b4, B:115:0x02fe, B:118:0x0308, B:147:0x0402, B:148:0x0404, B:156:0x041f, B:159:0x0422, B:160:0x0423, B:119:0x0323, B:122:0x032d, B:124:0x0337, B:131:0x034f, B:133:0x0356, B:135:0x0384, B:138:0x038f, B:139:0x03c4, B:140:0x03c5, B:142:0x03c9, B:145:0x03d8, B:146:0x0401, B:127:0x0344, B:161:0x0424, B:162:0x042b, B:169:0x0435, B:170:0x0436, B:149:0x0405, B:151:0x0410, B:153:0x0414, B:155:0x041b, B:62:0x016c), top: B:194:0x016c, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x041a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0424 A[Catch: Exception -> 0x0437, TryCatch #7 {Exception -> 0x0437, blocks: (B:111:0x029e, B:113:0x02b4, B:115:0x02fe, B:118:0x0308, B:147:0x0402, B:148:0x0404, B:156:0x041f, B:159:0x0422, B:160:0x0423, B:119:0x0323, B:122:0x032d, B:124:0x0337, B:131:0x034f, B:133:0x0356, B:135:0x0384, B:138:0x038f, B:139:0x03c4, B:140:0x03c5, B:142:0x03c9, B:145:0x03d8, B:146:0x0401, B:127:0x0344, B:161:0x0424, B:162:0x042b, B:169:0x0435, B:170:0x0436, B:149:0x0405, B:151:0x0410, B:153:0x0414, B:155:0x041b, B:62:0x016c), top: B:194:0x016c, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0405 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x01f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0178 A[Catch: Exception -> 0x0439, TryCatch #6 {Exception -> 0x0439, blocks: (B:23:0x006b, B:25:0x0079, B:27:0x007d, B:29:0x0089, B:31:0x0091, B:33:0x0095, B:37:0x00a2, B:40:0x00bc, B:60:0x0153, B:61:0x016b, B:63:0x0175, B:65:0x0178, B:66:0x017e, B:44:0x00e5, B:48:0x00ee, B:52:0x0117, B:55:0x012b), top: B:197:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:70:0x018d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0190  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a2 A[Catch: Exception -> 0x0430, TryCatch #0 {Exception -> 0x0430, blocks: (B:68:0x0182, B:72:0x0191, B:74:0x01a2, B:76:0x01bf, B:77:0x01de, B:79:0x01e9, B:81:0x01f1, B:82:0x01f3, B:84:0x0201, B:87:0x0204, B:88:0x0205, B:89:0x0206, B:90:0x020d, B:91:0x020e, B:95:0x0237, B:97:0x023b, B:99:0x0244, B:109:0x0299, B:92:0x022f, B:93:0x0234, B:83:0x01f4), top: B:188:0x0182, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01bf A[Catch: Exception -> 0x0430, TryCatch #0 {Exception -> 0x0430, blocks: (B:68:0x0182, B:72:0x0191, B:74:0x01a2, B:76:0x01bf, B:77:0x01de, B:79:0x01e9, B:81:0x01f1, B:82:0x01f3, B:84:0x0201, B:87:0x0204, B:88:0x0205, B:89:0x0206, B:90:0x020d, B:91:0x020e, B:95:0x0237, B:97:0x023b, B:99:0x0244, B:109:0x0299, B:92:0x022f, B:93:0x0234, B:83:0x01f4), top: B:188:0x0182, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01e9 A[Catch: Exception -> 0x0430, TryCatch #0 {Exception -> 0x0430, blocks: (B:68:0x0182, B:72:0x0191, B:74:0x01a2, B:76:0x01bf, B:77:0x01de, B:79:0x01e9, B:81:0x01f1, B:82:0x01f3, B:84:0x0201, B:87:0x0204, B:88:0x0205, B:89:0x0206, B:90:0x020d, B:91:0x020e, B:95:0x0237, B:97:0x023b, B:99:0x0244, B:109:0x0299, B:92:0x022f, B:93:0x0234, B:83:0x01f4), top: B:188:0x0182, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01f1 A[Catch: Exception -> 0x0430, TryCatch #0 {Exception -> 0x0430, blocks: (B:68:0x0182, B:72:0x0191, B:74:0x01a2, B:76:0x01bf, B:77:0x01de, B:79:0x01e9, B:81:0x01f1, B:82:0x01f3, B:84:0x0201, B:87:0x0204, B:88:0x0205, B:89:0x0206, B:90:0x020d, B:91:0x020e, B:95:0x0237, B:97:0x023b, B:99:0x0244, B:109:0x0299, B:92:0x022f, B:93:0x0234, B:83:0x01f4), top: B:188:0x0182, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x022f A[Catch: Exception -> 0x0430, TryCatch #0 {Exception -> 0x0430, blocks: (B:68:0x0182, B:72:0x0191, B:74:0x01a2, B:76:0x01bf, B:77:0x01de, B:79:0x01e9, B:81:0x01f1, B:82:0x01f3, B:84:0x0201, B:87:0x0204, B:88:0x0205, B:89:0x0206, B:90:0x020d, B:91:0x020e, B:95:0x0237, B:97:0x023b, B:99:0x0244, B:109:0x0299, B:92:0x022f, B:93:0x0234, B:83:0x01f4), top: B:188:0x0182, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0235  */
    /* JADX WARN: Code duplicated, block: B:97:0x023b A[Catch: Exception -> 0x0430, TryCatch #0 {Exception -> 0x0430, blocks: (B:68:0x0182, B:72:0x0191, B:74:0x01a2, B:76:0x01bf, B:77:0x01de, B:79:0x01e9, B:81:0x01f1, B:82:0x01f3, B:84:0x0201, B:87:0x0204, B:88:0x0205, B:89:0x0206, B:90:0x020d, B:91:0x020e, B:95:0x0237, B:97:0x023b, B:99:0x0244, B:109:0x0299, B:92:0x022f, B:93:0x0234, B:83:0x01f4), top: B:188:0x0182, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0242  */
    /* JADX WARN: Instruction removed from duplicated block: B:138:0x038f, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11651. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:61)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:298)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.shilapi.xcertplay.network.WifiP2pGroupManager$StartAttempt] */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.net.wifi.p2p.WifiP2pManager$Channel, java.lang.Object] */
    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public com.shilapi.xcertplay.network.WirelessHotspotInfo start(final long timeoutMillis) throws java.lang.Exception {
        final com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttemptInitialize;
        java.lang.Integer num;
        java.lang.String str;
        android.net.wifi.p2p.WifiP2pGroup wifiP2pGroupFpReqGroupMeta;
        boolean z;
        com.shilapi.xcertplay.network.P2pCreationRequest request;
        com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequestCreate;
        final com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest;
        com.shilapi.xcertplay.network.WifiP2pGroupManager.Credentials credentials;
        final com.shilapi.xcertplay.network.WirelessHotspotInfo wirelessHotspotInfoFpOpAwaitUsableGroup;
        java.lang.Object objFpFetchFrequencyMHz;
        java.lang.Integer numFpFetchFrequencyMHz;
        java.lang.Object objValueOf;
        com.shilapi.xcertplay.network.WifiP2pBand wifiP2pBandBand;
        kotlin.jvm.functions.Function0<java.lang.Boolean> function0;
        java.lang.Object objFpFetchFrequencyMHz2;
        long jMin;
        final com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager = this;
        boolean z2 = android.os.Build.VERSION.SDK_INT < 29;
        if (z2) {
            wifiP2pGroupManager.diagnostic.invoke("Wi-Fi P2P legacy channel API sdk=" + android.os.Build.VERSION.SDK_INT);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            throw new java.lang.IllegalStateException("WifiP2pGroupManager.start must not run on the main thread".toString());
        }
        if (timeoutMillis <= 0) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must be positive".toString());
        }
        com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt = new com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt();
        synchronized (wifiP2pGroupManager.stateLock) {
            if (wifiP2pGroupManager.closed) {
                throw new java.lang.IllegalStateException("WifiP2pGroupManager is closed".toString());
            }
            if (wifiP2pGroupManager.startAttempt != null || wifiP2pGroupManager.created) {
                throw new java.lang.IllegalStateException("A Wi-Fi P2P group is already starting or active".toString());
            }
            wifiP2pGroupManager.startAttempt = startAttempt;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        android.os.HandlerThread handlerThread = new android.os.HandlerThread("xcertplay-wifi-p2p");
        handlerThread.start();
        startAttempt.fpAssignWorker(handlerThread);
        final long jFpOpDeadlineAfter = fpOpDeadlineAfter(timeoutMillis);
        final boolean z3 = z2;
        final com.shilapi.xcertplay.network.WifiP2pGroupManager.Credentials credentialsFpOpRandomCredentials = wifiP2pGroupManager.fpOpRandomCredentials();
        try {
            com.shilapi.xcertplay.network.WifiP2pGroupManager.Station stationFpScanStation = wifiP2pGroupManager.fpScanStation();
            java.lang.Integer numFpFetchAlignmentFrequency = stationFpScanStation.fpFetchAlignmentFrequency();
            boolean zFpAuditPrerequisites = wifiP2pGroupManager.fpAuditPrerequisites(stationFpScanStation);
            if (!zFpAuditPrerequisites && wifiP2pGroupManager.preferredChannel == 0) {
                wifiP2pGroupManager.diagnostic.invoke("Wi-Fi P2P 5 GHz skipped: the Wi-Fi chip reports no 5 GHz band");
            }
            com.shilapi.xcertplay.network.P2pConfigurationMemory.Record record = wifiP2pGroupManager.configurationMemory.read();
            com.shilapi.xcertplay.network.P2pConfigurationMemory.Record record2 = (record != null && wifiP2pGroupManager.preferredChannel == 0 && kotlin.jvm.internal.Intrinsics.areEqual(record.fpFetchStationMHz(), numFpFetchAlignmentFrequency)) ? record : null;
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = wifiP2pGroupManager.diagnostic;
            java.lang.String strDescribe = com.shilapi.xcertplay.network.WifiP2pChannels.INSTANCE.describe(wifiP2pGroupManager.preferredChannel);
            java.lang.Object objFrequencyMhz = com.shilapi.xcertplay.network.WifiP2pChannels.INSTANCE.frequencyMhz(wifiP2pGroupManager.preferredChannel);
            if (objFrequencyMhz == null) {
                objFrequencyMhz = com.shilapi.xcertplay.ClusterNavigation.AUTO;
            }
            function1.invoke("Wi-Fi P2P channel preference=" + strDescribe + " frequencyMHz=" + objFrequencyMhz);
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function2 = wifiP2pGroupManager.diagnostic;
            if (com.shilapi.xcertplay.network.WifiP2pChannels.INSTANCE.band(wifiP2pGroupManager.preferredChannel) != null) {
                str = "Wi-Fi P2P remembered skipped=band_preference";
            } else {
                if (wifiP2pGroupManager.preferredChannel != 0) {
                    str = "Wi-Fi P2P remembered skipped=manual_channel";
                } else if (record2 != null) {
                    num = numFpFetchAlignmentFrequency;
                    java.lang.String str2 = kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.CollectionsKt.first(com.shilapi.xcertplay.network.P2pStartupRecovery.plan$default(com.shilapi.xcertplay.network.P2pStartupRecovery.INSTANCE, num, record2.getRequest(), 0, false, false, 28, null)), record2.getRequest()) ? "first" : "deferred";
                    com.shilapi.xcertplay.network.P2pCreationMode mode = record2.getRequest().getMode();
                    java.lang.Object objFpFetchFrequencyMHz3 = record2.getRequest().fpFetchFrequencyMHz();
                    if (objFpFetchFrequencyMHz3 == null) {
                        objFpFetchFrequencyMHz3 = com.shilapi.xcertplay.ClusterNavigation.AUTO;
                    }
                    str = "Wi-Fi P2P remembered " + str2 + " mode=" + mode + " frequencyMHz=" + objFpFetchFrequencyMHz3;
                } else {
                    num = numFpFetchAlignmentFrequency;
                    if (record != null) {
                        str = "Wi-Fi P2P remembered skipped=station_channel_changed";
                    } else {
                        str = "Wi-Fi P2P remembered unavailable";
                    }
                }
                function2.invoke(str);
                startAttemptInitialize = wifiP2pGroupManager.p2pManager.initialize(wifiP2pGroupManager.appContext, handlerThread.getLooper(), wifiP2pGroupManager.fpSpawnChSink(startAttempt));
                startAttempt.setChannel(startAttemptInitialize);
                synchronized (wifiP2pGroupManager.stateLock) {
                    try {
                        wifiP2pGroupManager.fpGuardLaunchLiveLocked(startAttempt);
                        wifiP2pGroupManager.channel = startAttemptInitialize;
                        wifiP2pGroupManager.callbackThread = handlerThread;
                        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                    } catch (java.lang.Exception e) {
                        e = e;
                    }
                }
                if (!z3) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull((java.lang.Object) startAttemptInitialize);
                    wifiP2pGroupManager.fpTraceP2PPhase(startAttempt, startAttemptInitialize);
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull((java.lang.Object) startAttemptInitialize);
                startAttemptInitialize = startAttempt;
                try {
                    wifiP2pGroupFpReqGroupMeta = wifiP2pGroupManager.fpReqGroupMeta(startAttemptInitialize, startAttemptInitialize, REQUEST_POLL_NANOS, true);
                    kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function3 = wifiP2pGroupManager.diagnostic;
                    if (wifiP2pGroupFpReqGroupMeta != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    function3.invoke("Wi-Fi P2P existingGroup=" + z);
                    if (wifiP2pGroupFpReqGroupMeta == null) {
                        if (com.shilapi.xcertplay.network.P2pOwnership.INSTANCE.fpOpCanReclaim(wifiP2pGroupFpReqGroupMeta.isGroupOwner(), wifiP2pGroupFpReqGroupMeta.getNetworkName(), wifiP2pGroupManager.ownership.getString("owned_ssid", null), wifiP2pGroupManager.fpFetchSsidPrefix())) {
                            throw new com.shilapi.xcertplay.network.P2pResetRequiredException();
                        }
                        wifiP2pGroupManager.diagnostic.invoke("Wi-Fi P2P reclaiming retained owned group");
                        long jNanoTime = java.lang.System.nanoTime();
                        wifiP2pGroupManager.fpDropGroupBlocking(startAttemptInitialize, wifiP2pGroupFpReqGroupMeta.getNetworkName());
                        jMin = java.lang.Math.min(jFpOpDeadlineAfter, wifiP2pGroupManager.fpOpDeadlineAfter(2000L));
                        while (wifiP2pGroupManager.fpReqGroupMeta(startAttemptInitialize, startAttemptInitialize, wifiP2pGroupManager.remainingNanos(jMin), true) != null) {
                            if (wifiP2pGroupManager.remainingNanos(jMin) != 0) {
                                throw new java.io.IOException("Wi-Fi Direct reset did not finish");
                            }
                            synchronized (wifiP2pGroupManager.stateLock) {
                                wifiP2pGroupManager.fpAwaitNanos(java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(100L));
                                kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                            }
                        }
                        wifiP2pGroupManager.diagnostic.invoke("Wi-Fi P2P retained group removed afterMs=" + ((java.lang.System.nanoTime() - jNanoTime) / 1000000));
                    }
                    com.shilapi.xcertplay.network.P2pStartupRecovery p2pStartupRecovery = com.shilapi.xcertplay.network.P2pStartupRecovery.INSTANCE;
                    if (record2 != null) {
                        request = record2.getRequest();
                    } else {
                        request = null;
                    }
                    final com.shilapi.xcertplay.network.P2pConfigurationMemory.Record record3 = record2;
                    try {
                        p2pCreationRequestCreate = p2pStartupRecovery.create(num, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda3
                            public final java.lang.Object invoke() {
                                return com.shilapi.xcertplay.network.WifiP2pGroupManager.start$lambda$18(this.f$0, startAttemptInitialize, startAttemptInitialize);
                            }
                        }, request, wifiP2pGroupManager.preferredChannel, !z3, zFpAuditPrerequisites, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda4
                            public final java.lang.Object invoke(java.lang.Object obj) {
                                return com.shilapi.xcertplay.network.WifiP2pGroupManager.start$lambda$20(this.f$0, (com.shilapi.xcertplay.network.P2pCreateRejected) obj);
                            }
                        }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda5
                            public final java.lang.Object invoke(java.lang.Object obj) {
                                return com.shilapi.xcertplay.network.WifiP2pGroupManager.start$lambda$24(this.f$0, startAttemptInitialize, jFpOpDeadlineAfter, z3, startAttemptInitialize, credentialsFpOpRandomCredentials, record3, timeoutMillis, (com.shilapi.xcertplay.network.P2pCreationRequest) obj);
                            }
                        });
                        final java.lang.Integer num2 = num;
                        if (z3) {
                            wirelessHotspotInfoFpOpAwaitUsableGroup = fpOpAwaitUsableGroupLegacy(startAttemptInitialize, startAttemptInitialize, p2pCreationRequestCreate, jFpOpDeadlineAfter, timeoutMillis);
                            p2pCreationRequest = p2pCreationRequestCreate;
                            wifiP2pGroupManager = this;
                        } else {
                            p2pCreationRequest = p2pCreationRequestCreate;
                            if (p2pCreationRequest.getMode() == com.shilapi.xcertplay.network.P2pCreationMode.SYSTEM_DEFAULT) {
                                credentials = null;
                            } else {
                                credentials = credentialsFpOpRandomCredentials;
                            }
                            com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager2 = this;
                            wirelessHotspotInfoFpOpAwaitUsableGroup = wifiP2pGroupManager2.fpOpAwaitUsableGroup(startAttemptInitialize, startAttemptInitialize, credentials, jFpOpDeadlineAfter, timeoutMillis);
                            wifiP2pGroupManager = wifiP2pGroupManager2;
                        }
                        if (wifiP2pGroupManager.ownership.edit().putString("owned_ssid", wirelessHotspotInfoFpOpAwaitUsableGroup.getSsid()).commit()) {
                            throw new java.io.IOException("Could not record Wi-Fi P2P group ownership");
                        }
                        kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function4 = wifiP2pGroupManager.diagnostic;
                        com.shilapi.xcertplay.network.P2pCreationMode mode2 = p2pCreationRequest.getMode();
                        java.lang.String bandLabel = wirelessHotspotInfoFpOpAwaitUsableGroup.getBandLabel();
                        int channel = wirelessHotspotInfoFpOpAwaitUsableGroup.getChannel();
                        java.lang.Integer frequencyMHz = wirelessHotspotInfoFpOpAwaitUsableGroup.getFrequencyMHz();
                        java.lang.StringBuilder sb = new java.lang.StringBuilder();
                        sb.append("Wi-Fi P2P ready mode=");
                        sb.append(mode2);
                        sb.append(" band=");
                        sb.append(bandLabel);
                        sb.append(" channel=");
                        sb.append(channel);
                        sb.append(" frequencyMHz=");
                        sb.append(frequencyMHz);
                        sb.append(" verified=");
                        sb.append(!z3);
                        function4.invoke(sb.toString());
                        if (z3) {
                            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function5 = wifiP2pGroupManager.diagnostic;
                            objFpFetchFrequencyMHz2 = p2pCreationRequest.fpFetchFrequencyMHz();
                            if (objFpFetchFrequencyMHz2 == null) {
                                objFpFetchFrequencyMHz2 = com.shilapi.xcertplay.ClusterNavigation.AUTO;
                            }
                            function5.invoke("Wi-Fi P2P channel requestedMHz=" + objFpFetchFrequencyMHz2 + " actualMHz=unavailable matched=unverified");
                        } else {
                            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function6 = wifiP2pGroupManager.diagnostic;
                            objFpFetchFrequencyMHz = p2pCreationRequest.fpFetchFrequencyMHz();
                            if (objFpFetchFrequencyMHz == null) {
                                objFpFetchFrequencyMHz = com.shilapi.xcertplay.ClusterNavigation.AUTO;
                            }
                            java.lang.Integer frequencyMHz2 = wirelessHotspotInfoFpOpAwaitUsableGroup.getFrequencyMHz();
                            numFpFetchFrequencyMHz = p2pCreationRequest.fpFetchFrequencyMHz();
                            if (numFpFetchFrequencyMHz != null) {
                                int iIntValue = numFpFetchFrequencyMHz.intValue();
                                java.lang.Integer frequencyMHz3 = wirelessHotspotInfoFpOpAwaitUsableGroup.getFrequencyMHz();
                                objValueOf = java.lang.Boolean.valueOf(frequencyMHz3 != null && iIntValue == frequencyMHz3.intValue());
                            } else {
                                objValueOf = "system_selected";
                            }
                            function6.invoke("Wi-Fi P2P channel requestedMHz=" + objFpFetchFrequencyMHz + " actualMHz=" + frequencyMHz2 + " matched=" + objValueOf);
                            wifiP2pBandBand = com.shilapi.xcertplay.network.WifiP2pChannels.INSTANCE.band(wifiP2pGroupManager.preferredChannel);
                            if (wifiP2pBandBand != null) {
                                if (wifiP2pBandBand.contains(wirelessHotspotInfoFpOpAwaitUsableGroup.getFrequencyMHz())) {
                                    throw new com.shilapi.xcertplay.network.P2pChannelUnavailableException(wifiP2pGroupManager.preferredChannel, "The car selected channel " + wirelessHotspotInfoFpOpAwaitUsableGroup.getChannel() + " (" + wirelessHotspotInfoFpOpAwaitUsableGroup.getBandLabel() + ") instead.", null, 4, null);
                                }
                            } else if (wifiP2pGroupManager.preferredChannel != 0 && !kotlin.jvm.internal.Intrinsics.areEqual(wirelessHotspotInfoFpOpAwaitUsableGroup.getFrequencyMHz(), p2pCreationRequest.fpFetchFrequencyMHz())) {
                                throw new com.shilapi.xcertplay.network.P2pChannelUnavailableException(wifiP2pGroupManager.preferredChannel, "The car selected channel " + wirelessHotspotInfoFpOpAwaitUsableGroup.getChannel() + " instead.", null, 4, null);
                            }
                        }
                        synchronized (wifiP2pGroupManager.stateLock) {
                            wifiP2pGroupManager.fpGuardLaunchLiveLocked(startAttemptInitialize);
                            wifiP2pGroupManager.created = true;
                            wifiP2pGroupManager.startAttempt = null;
                            if (z3 && wifiP2pGroupManager.preferredChannel == 0) {
                                function0 = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda6
                                    public final java.lang.Object invoke() {
                                        return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.WifiP2pGroupManager.start$lambda$27$lambda$26(this.f$0, p2pCreationRequest, wirelessHotspotInfoFpOpAwaitUsableGroup, num2));
                                    }
                                };
                            } else {
                                function0 = null;
                            }
                            wifiP2pGroupManager.pendingSuccess = function0;
                            kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                        }
                        return wirelessHotspotInfoFpOpAwaitUsableGroup;
                    } catch (java.lang.Exception e2) {
                        e = e2;
                        wifiP2pGroupManager = this;
                    }
                } catch (java.lang.Exception e3) {
                    e = e3;
                }
            }
            num = numFpFetchAlignmentFrequency;
            function2.invoke(str);
            startAttemptInitialize = wifiP2pGroupManager.p2pManager.initialize(wifiP2pGroupManager.appContext, handlerThread.getLooper(), wifiP2pGroupManager.fpSpawnChSink(startAttempt));
            startAttempt.setChannel(startAttemptInitialize);
            synchronized (wifiP2pGroupManager.stateLock) {
                wifiP2pGroupManager.fpGuardLaunchLiveLocked(startAttempt);
                wifiP2pGroupManager.channel = startAttemptInitialize;
                wifiP2pGroupManager.callbackThread = handlerThread;
                kotlin.Unit unit5 = kotlin.Unit.INSTANCE;
                if (!z3) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull((java.lang.Object) startAttemptInitialize);
                    wifiP2pGroupManager.fpTraceP2PPhase(startAttempt, startAttemptInitialize);
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull((java.lang.Object) startAttemptInitialize);
                startAttemptInitialize = startAttempt;
                wifiP2pGroupFpReqGroupMeta = wifiP2pGroupManager.fpReqGroupMeta(startAttemptInitialize, startAttemptInitialize, REQUEST_POLL_NANOS, true);
                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function7 = wifiP2pGroupManager.diagnostic;
                if (wifiP2pGroupFpReqGroupMeta != null) {
                    z = true;
                } else {
                    z = false;
                }
                function7.invoke("Wi-Fi P2P existingGroup=" + z);
                if (wifiP2pGroupFpReqGroupMeta == null) {
                    if (com.shilapi.xcertplay.network.P2pOwnership.INSTANCE.fpOpCanReclaim(wifiP2pGroupFpReqGroupMeta.isGroupOwner(), wifiP2pGroupFpReqGroupMeta.getNetworkName(), wifiP2pGroupManager.ownership.getString("owned_ssid", null), wifiP2pGroupManager.fpFetchSsidPrefix())) {
                        throw new com.shilapi.xcertplay.network.P2pResetRequiredException();
                    }
                    wifiP2pGroupManager.diagnostic.invoke("Wi-Fi P2P reclaiming retained owned group");
                    long jNanoTime2 = java.lang.System.nanoTime();
                    wifiP2pGroupManager.fpDropGroupBlocking(startAttemptInitialize, wifiP2pGroupFpReqGroupMeta.getNetworkName());
                    jMin = java.lang.Math.min(jFpOpDeadlineAfter, wifiP2pGroupManager.fpOpDeadlineAfter(2000L));
                    while (wifiP2pGroupManager.fpReqGroupMeta(startAttemptInitialize, startAttemptInitialize, wifiP2pGroupManager.remainingNanos(jMin), true) != null) {
                        if (wifiP2pGroupManager.remainingNanos(jMin) != 0) {
                            throw new java.io.IOException("Wi-Fi Direct reset did not finish");
                        }
                        synchronized (wifiP2pGroupManager.stateLock) {
                            wifiP2pGroupManager.fpAwaitNanos(java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(100L));
                            kotlin.Unit unit6 = kotlin.Unit.INSTANCE;
                        }
                    }
                    wifiP2pGroupManager.diagnostic.invoke("Wi-Fi P2P retained group removed afterMs=" + ((java.lang.System.nanoTime() - jNanoTime2) / 1000000));
                    startAttemptInitialize = startAttemptInitialize;
                    wifiP2pGroupManager.diagnostic.invoke("Wi-Fi P2P startup stopped type=" + e.getClass().getSimpleName());
                    wifiP2pGroupManager.fpReclaimFailedLaunch(startAttemptInitialize);
                    throw e;
                }
                com.shilapi.xcertplay.network.P2pStartupRecovery p2pStartupRecovery2 = com.shilapi.xcertplay.network.P2pStartupRecovery.INSTANCE;
                if (record2 != null) {
                    request = record2.getRequest();
                } else {
                    request = null;
                }
                final com.shilapi.xcertplay.network.P2pConfigurationMemory.Record record4 = record2;
                p2pCreationRequestCreate = p2pStartupRecovery2.create(num, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda3
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.network.WifiP2pGroupManager.start$lambda$18(this.f$0, startAttemptInitialize, startAttemptInitialize);
                    }
                }, request, wifiP2pGroupManager.preferredChannel, !z3, zFpAuditPrerequisites, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda4
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.network.WifiP2pGroupManager.start$lambda$20(this.f$0, (com.shilapi.xcertplay.network.P2pCreateRejected) obj);
                    }
                }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda5
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.network.WifiP2pGroupManager.start$lambda$24(this.f$0, startAttemptInitialize, jFpOpDeadlineAfter, z3, startAttemptInitialize, credentialsFpOpRandomCredentials, record4, timeoutMillis, (com.shilapi.xcertplay.network.P2pCreationRequest) obj);
                    }
                });
                final java.lang.Integer num3 = num;
                if (z3) {
                    wirelessHotspotInfoFpOpAwaitUsableGroup = fpOpAwaitUsableGroupLegacy(startAttemptInitialize, startAttemptInitialize, p2pCreationRequestCreate, jFpOpDeadlineAfter, timeoutMillis);
                    p2pCreationRequest = p2pCreationRequestCreate;
                    wifiP2pGroupManager = this;
                } else {
                    p2pCreationRequest = p2pCreationRequestCreate;
                    if (p2pCreationRequest.getMode() == com.shilapi.xcertplay.network.P2pCreationMode.SYSTEM_DEFAULT) {
                        credentials = null;
                    } else {
                        credentials = credentialsFpOpRandomCredentials;
                    }
                    com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager3 = this;
                    wirelessHotspotInfoFpOpAwaitUsableGroup = wifiP2pGroupManager3.fpOpAwaitUsableGroup(startAttemptInitialize, startAttemptInitialize, credentials, jFpOpDeadlineAfter, timeoutMillis);
                    wifiP2pGroupManager = wifiP2pGroupManager3;
                }
                if (wifiP2pGroupManager.ownership.edit().putString("owned_ssid", wirelessHotspotInfoFpOpAwaitUsableGroup.getSsid()).commit()) {
                    throw new java.io.IOException("Could not record Wi-Fi P2P group ownership");
                }
                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function8 = wifiP2pGroupManager.diagnostic;
                com.shilapi.xcertplay.network.P2pCreationMode mode3 = p2pCreationRequest.getMode();
                java.lang.String bandLabel2 = wirelessHotspotInfoFpOpAwaitUsableGroup.getBandLabel();
                int channel2 = wirelessHotspotInfoFpOpAwaitUsableGroup.getChannel();
                java.lang.Integer frequencyMHz4 = wirelessHotspotInfoFpOpAwaitUsableGroup.getFrequencyMHz();
                java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
                sb2.append("Wi-Fi P2P ready mode=");
                sb2.append(mode3);
                sb2.append(" band=");
                sb2.append(bandLabel2);
                sb2.append(" channel=");
                sb2.append(channel2);
                sb2.append(" frequencyMHz=");
                sb2.append(frequencyMHz4);
                sb2.append(" verified=");
                sb2.append(!z3);
                function8.invoke(sb2.toString());
                if (z3) {
                    kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function9 = wifiP2pGroupManager.diagnostic;
                    objFpFetchFrequencyMHz2 = p2pCreationRequest.fpFetchFrequencyMHz();
                    if (objFpFetchFrequencyMHz2 == null) {
                        objFpFetchFrequencyMHz2 = com.shilapi.xcertplay.ClusterNavigation.AUTO;
                    }
                    function9.invoke("Wi-Fi P2P channel requestedMHz=" + objFpFetchFrequencyMHz2 + " actualMHz=unavailable matched=unverified");
                } else {
                    kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function10 = wifiP2pGroupManager.diagnostic;
                    objFpFetchFrequencyMHz = p2pCreationRequest.fpFetchFrequencyMHz();
                    if (objFpFetchFrequencyMHz == null) {
                        objFpFetchFrequencyMHz = com.shilapi.xcertplay.ClusterNavigation.AUTO;
                    }
                    java.lang.Integer frequencyMHz5 = wirelessHotspotInfoFpOpAwaitUsableGroup.getFrequencyMHz();
                    numFpFetchFrequencyMHz = p2pCreationRequest.fpFetchFrequencyMHz();
                    if (numFpFetchFrequencyMHz != null) {
                        int iIntValue2 = numFpFetchFrequencyMHz.intValue();
                        java.lang.Integer frequencyMHz6 = wirelessHotspotInfoFpOpAwaitUsableGroup.getFrequencyMHz();
                        if (frequencyMHz6 != null) {
                            objValueOf = java.lang.Boolean.valueOf(frequencyMHz6 != null && iIntValue2 == frequencyMHz6.intValue());
                        }
                        objValueOf = java.lang.Boolean.valueOf(frequencyMHz6 != null && iIntValue2 == frequencyMHz6.intValue());
                    } else {
                        objValueOf = "system_selected";
                    }
                    function10.invoke("Wi-Fi P2P channel requestedMHz=" + objFpFetchFrequencyMHz + " actualMHz=" + frequencyMHz5 + " matched=" + objValueOf);
                    wifiP2pBandBand = com.shilapi.xcertplay.network.WifiP2pChannels.INSTANCE.band(wifiP2pGroupManager.preferredChannel);
                    if (wifiP2pBandBand != null) {
                        if (wifiP2pBandBand.contains(wirelessHotspotInfoFpOpAwaitUsableGroup.getFrequencyMHz())) {
                            throw new com.shilapi.xcertplay.network.P2pChannelUnavailableException(wifiP2pGroupManager.preferredChannel, "The car selected channel " + wirelessHotspotInfoFpOpAwaitUsableGroup.getChannel() + " (" + wirelessHotspotInfoFpOpAwaitUsableGroup.getBandLabel() + ") instead.", null, 4, null);
                        }
                    } else if (wifiP2pGroupManager.preferredChannel != 0) {
                        throw new com.shilapi.xcertplay.network.P2pChannelUnavailableException(wifiP2pGroupManager.preferredChannel, "The car selected channel " + wirelessHotspotInfoFpOpAwaitUsableGroup.getChannel() + " instead.", null, 4, null);
                    }
                }
                synchronized (wifiP2pGroupManager.stateLock) {
                    wifiP2pGroupManager.fpGuardLaunchLiveLocked(startAttemptInitialize);
                    wifiP2pGroupManager.created = true;
                    wifiP2pGroupManager.startAttempt = null;
                    if (z3) {
                        function0 = null;
                    } else {
                        function0 = null;
                    }
                    wifiP2pGroupManager.pendingSuccess = function0;
                    kotlin.Unit unit7 = kotlin.Unit.INSTANCE;
                    return wirelessHotspotInfoFpOpAwaitUsableGroup;
                }
            }
        } catch (java.lang.Exception e4) {
            e = e4;
            startAttemptInitialize = startAttempt;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit start$lambda$18(com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager, com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt, android.net.wifi.p2p.WifiP2pManager.Channel channel) throws java.io.IOException {
        wifiP2pGroupManager.fpGuardLaunchLive(startAttempt);
        synchronized (wifiP2pGroupManager.stateLock) {
            wifiP2pGroupManager.fpAwaitNanos(java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(500L));
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        wifiP2pGroupManager.fpGuardLaunchLive(startAttempt);
        wifiP2pGroupManager.fpAuditPrerequisites(wifiP2pGroupManager.fpScanStation());
        kotlin.jvm.internal.Intrinsics.checkNotNull(channel);
        if (wifiP2pGroupManager.fpReqGroupMeta(startAttempt, channel, REQUEST_POLL_NANOS, true) != null) {
            throw new com.shilapi.xcertplay.network.P2pResetRequiredException();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.io.IOException start$lambda$20(com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager, com.shilapi.xcertplay.network.P2pCreateRejected p2pCreateRejected) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2pCreateRejected, "rejection");
        com.shilapi.xcertplay.network.P2pHotspotConflict p2pHotspotConflict = com.shilapi.xcertplay.network.P2pHotspotConflict.INSTANCE;
        int i = android.os.Build.VERSION.SDK_INT;
        com.shilapi.xcertplay.network.CarHotspotStatus carHotspotStatus = com.shilapi.xcertplay.network.CarHotspotStatus.INSTANCE;
        android.content.Context context = wifiP2pGroupManager.appContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "appContext");
        com.shilapi.xcertplay.network.WirelessStartupException wirelessStartupExceptionFailure = p2pHotspotConflict.failure(i, carHotspotStatus.isEnabled(context), p2pCreateRejected);
        if (wirelessStartupExceptionFailure != null) {
            wifiP2pGroupManager.diagnostic.invoke("Wi-Fi P2P refused beside the car hotspot replyMs=" + p2pCreateRejected.getReplyMillis() + "; not asking again");
        } else {
            wirelessStartupExceptionFailure = null;
        }
        return wirelessStartupExceptionFailure;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit start$lambda$24(com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager, com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt, long j, boolean z, android.net.wifi.p2p.WifiP2pManager.Channel channel, com.shilapi.xcertplay.network.WifiP2pGroupManager.Credentials credentials, com.shilapi.xcertplay.network.P2pConfigurationMemory.Record record, long j2, final com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest) throws java.io.IOException {
        final com.shilapi.xcertplay.network.WifiP2pGroupManager.Credentials credentials2;
        android.net.wifi.p2p.WifiP2pConfig wifiP2pConfig;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2pCreationRequest, "selection");
        wifiP2pGroupManager.fpGuardLaunchLive(startAttempt);
        if (wifiP2pGroupManager.remainingNanos(j) == 0) {
            throw new java.io.IOException("Wi-Fi Direct startup timed out");
        }
        if (z) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(channel);
            wifiP2pGroupManager.fpReqLegacyOperatingCh(startAttempt, channel, p2pCreationRequest);
        }
        if (z || p2pCreationRequest.getMode() == com.shilapi.xcertplay.network.P2pCreationMode.SYSTEM_DEFAULT) {
            credentials2 = credentials;
            wifiP2pConfig = null;
        } else {
            credentials2 = credentials;
            wifiP2pConfig = (android.net.wifi.p2p.WifiP2pConfig) com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics.INSTANCE.build(android.os.Build.VERSION.SDK_INT, p2pCreationRequest, wifiP2pGroupManager.diagnostic, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda8
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.network.WifiP2pGroupManager.start$lambda$24$lambda$21(credentials2, p2pCreationRequest);
                }
            });
        }
        if (wifiP2pConfig != null && !wifiP2pGroupManager.ownership.edit().putString("owned_ssid", credentials2.getSsid()).commit()) {
            throw new java.io.IOException("Could not record Wi-Fi P2P group ownership");
        }
        com.shilapi.xcertplay.network.P2pCreationRequest request = null;
        com.shilapi.xcertplay.network.WifiP2pGroupManager.CreateRequest createRequest = new com.shilapi.xcertplay.network.WifiP2pGroupManager.CreateRequest();
        wifiP2pGroupManager.requestedName = wifiP2pConfig == null ? null : credentials2.getSsid();
        synchronized (wifiP2pGroupManager.stateLock) {
            wifiP2pGroupManager.fpGuardLaunchLiveLocked(startAttempt);
            startAttempt.fpAssignReq(createRequest);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = wifiP2pGroupManager.diagnostic;
        com.shilapi.xcertplay.network.P2pCreationMode mode = p2pCreationRequest.getMode();
        java.lang.Object objFpFetchFrequencyMHz = p2pCreationRequest.fpFetchFrequencyMHz();
        if (objFpFetchFrequencyMHz == null) {
            objFpFetchFrequencyMHz = com.shilapi.xcertplay.ClusterNavigation.AUTO;
        }
        function1.invoke("Wi-Fi P2P create mode=" + mode + " frequencyMHz=" + objFpFetchFrequencyMHz);
        if (record != null) {
            request = record.getRequest();
        }
        boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(request, p2pCreationRequest);
        if (zAreEqual) {
            synchronized (wifiP2pGroupManager.stateLock) {
                wifiP2pGroupManager.rememberedAttempt = record;
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            }
        }
        try {
            if (z) {
                wifiP2pGroupManager.p2pManager.createGroup(channel, wifiP2pGroupManager.fpSpawnOpSink(startAttempt, createRequest));
            } else {
                wifiP2pGroupManager.p2pManager.createGroup(channel, wifiP2pConfig, wifiP2pGroupManager.fpSpawnOpSink(startAttempt, createRequest));
            }
            wifiP2pGroupManager.fpOpAwaitGroupCreated(startAttempt, createRequest, j, j2);
            return kotlin.Unit.INSTANCE;
        } catch (com.shilapi.xcertplay.network.P2pCreateRejected e) {
            if (zAreEqual && e.getReason() == 0 && record != null && wifiP2pGroupManager.configurationMemory.fpEvict(record)) {
                wifiP2pGroupManager.diagnostic.invoke("Wi-Fi P2P remembered cleared=create_rejected");
            }
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.net.wifi.p2p.WifiP2pConfig start$lambda$24$lambda$21(com.shilapi.xcertplay.network.WifiP2pGroupManager.Credentials credentials, com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest) {
        android.net.wifi.p2p.WifiP2pConfig.Builder passphrase = new android.net.wifi.p2p.WifiP2pConfig.Builder().setNetworkName(credentials.getSsid()).setPassphrase(credentials.getPassphrase());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(passphrase, "setPassphrase(...)");
        int i = com.shilapi.xcertplay.network.WifiP2pGroupManager.WhenMappings.$EnumSwitchMapping$0[p2pCreationRequest.getMode().ordinal()];
        if (i == 1) {
            passphrase.setGroupOperatingBand(2);
        } else if (i == 2) {
            passphrase.setGroupOperatingBand(1);
        } else {
            java.lang.Integer numFpFetchFrequencyMHz = p2pCreationRequest.fpFetchFrequencyMHz();
            if (numFpFetchFrequencyMHz == null) {
                throw new java.lang.IllegalArgumentException("Required value was null.".toString());
            }
            passphrase.setGroupOperatingFrequency(numFpFetchFrequencyMHz.intValue());
        }
        return passphrase.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean start$lambda$27$lambda$26(com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager, com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest, com.shilapi.xcertplay.network.WirelessHotspotInfo wirelessHotspotInfo, java.lang.Integer num) {
        com.shilapi.xcertplay.network.P2pConfigurationMemory p2pConfigurationMemory = wifiP2pGroupManager.configurationMemory;
        java.lang.Integer frequencyMHz = wirelessHotspotInfo.getFrequencyMHz();
        if (frequencyMHz != null) {
            return p2pConfigurationMemory.fpMemo(p2pCreationRequest, frequencyMHz.intValue(), num);
        }
        throw new java.lang.IllegalArgumentException("Required value was null.".toString());
    }

    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public void onCarPlayConfirmed() {
        kotlin.jvm.functions.Function0<java.lang.Boolean> function0;
        java.lang.Object obj;
        synchronized (this.stateLock) {
            if (!this.closed && this.created && !this.carPlayConfirmed && (function0 = this.pendingSuccess) != null) {
                this.carPlayConfirmed = true;
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager = this;
                    java.lang.Boolean bool = (java.lang.Boolean) function0.invoke();
                    bool.booleanValue();
                    obj = kotlin.Result.constructor-impl(bool);
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = false;
                }
                boolean zBooleanValue = ((java.lang.Boolean) obj).booleanValue();
                this.diagnostic.invoke("Wi-Fi P2P remembered saved=" + zBooleanValue + " proof=authenticated_first_frame");
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.shilapi.xcertplay.network.P2pConfigurationMemory.Record record;
        synchronized (this.stateLock) {
            if (this.closed) {
                return;
            }
            boolean z = true;
            this.closed = true;
            if (!this.carPlayConfirmed && (record = this.rememberedAttempt) != null && this.configurationMemory.fpEvict(record)) {
                this.diagnostic.invoke("Wi-Fi P2P remembered cleared=session_unconfirmed");
            }
            this.pendingSuccess = null;
            com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt = this.startAttempt;
            if (startAttempt != null) {
                startAttempt.fpAssignStopped(true);
            }
            this.stateLock.notifyAll();
            android.net.wifi.p2p.WifiP2pManager.Channel channel = this.channel;
            if (channel == null) {
                channel = startAttempt != null ? startAttempt.getChannel() : null;
            }
            android.os.HandlerThread thread = this.callbackThread;
            if (thread == null) {
                thread = startAttempt != null ? startAttempt.getThread() : null;
            }
            if (!this.created && (startAttempt == null || !startAttempt.getCreateSucceeded())) {
                z = false;
            }
            this.channel = null;
            this.callbackThread = null;
            this.startAttempt = null;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            if (z && channel != null) {
                removeGroupBlocking$default(this, channel, null, 2, null);
            }
            synchronized (this.legacyChannelLock) {
                if (channel != null) {
                    try {
                        fpDropLegacyChRestriction(channel);
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
                if (channel != null) {
                    com.shilapi.xcertplay.compat.PlatformCompatKt.fpShutCompat(channel);
                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                }
            }
            if (thread != null) {
                thread.quitSafely();
            }
        }
    }

    private final android.net.wifi.p2p.WifiP2pManager.ChannelListener fpSpawnChSink(final com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt) {
        return new android.net.wifi.p2p.WifiP2pManager.ChannelListener() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$createChannelListener$1
            @Override // android.net.wifi.p2p.WifiP2pManager.ChannelListener
            public void onChannelDisconnected() {
                this.this$0.fpOpFailAttempt(startAttempt, new java.io.IOException("Wi-Fi P2P channel disconnected"));
            }
        };
    }

    private final android.net.wifi.p2p.WifiP2pManager.ActionListener fpSpawnOpSink(final com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt, final com.shilapi.xcertplay.network.WifiP2pGroupManager.CreateRequest createRequest) {
        return new android.net.wifi.p2p.WifiP2pManager.ActionListener() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$createActionListener$1
            @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
            public void onSuccess() {
                android.net.wifi.p2p.WifiP2pManager.Channel channel = startAttempt.getChannel();
                java.lang.Object obj = this.stateLock;
                com.shilapi.xcertplay.network.WifiP2pGroupManager.CreateRequest createRequest2 = createRequest;
                com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt2 = startAttempt;
                com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager = this;
                synchronized (obj) {
                    if (createRequest2.getCompleted()) {
                        return;
                    }
                    boolean z = true;
                    createRequest2.setCompleted(true);
                    startAttempt2.fpAssignSpawnSucceeded(true);
                    if (wifiP2pGroupManager.startAttempt == startAttempt2 && startAttempt2.getRequest() == createRequest2 && !startAttempt2.getStopped() && !wifiP2pGroupManager.closed) {
                        wifiP2pGroupManager.created = true;
                        wifiP2pGroupManager.stateLock.notifyAll();
                        z = false;
                    }
                    if (!z || channel == null) {
                        return;
                    }
                    com.shilapi.xcertplay.network.WifiP2pGroupManager.removeGroup$default(this, channel, false, null, 4, null);
                }
            }

            @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
            public void onFailure(int reason) {
                long jNanoTime = (java.lang.System.nanoTime() - createRequest.getCreatedNanos()) / 1000000;
                java.lang.Object obj = this.stateLock;
                com.shilapi.xcertplay.network.WifiP2pGroupManager.CreateRequest createRequest2 = createRequest;
                com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt2 = startAttempt;
                com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager = this;
                synchronized (obj) {
                    if (!createRequest2.getCompleted() && startAttempt2.getRequest() == createRequest2) {
                        createRequest2.setCompleted(true);
                        createRequest2.setFailure(new com.shilapi.xcertplay.network.P2pCreateRejected(reason, "Wi-Fi P2P createGroup failed: " + wifiP2pGroupManager.fpOpFailureReason(reason) + " (code=" + reason + ")", java.lang.Long.valueOf(jNanoTime)));
                        wifiP2pGroupManager.stateLock.notifyAll();
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                        this.diagnostic.invoke("Wi-Fi P2P create rejected code=" + reason + " reason=" + this.fpOpFailureReason(reason) + " replyMs=" + jNanoTime);
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpFailAttempt(com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt, java.io.IOException iOException) {
        synchronized (this.stateLock) {
            if (this.startAttempt == startAttempt && !startAttempt.getStopped() && !this.closed) {
                if (startAttempt.getFailure() == null) {
                    startAttempt.setFailure(iOException);
                }
                this.stateLock.notifyAll();
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final void fpReqLegacyOperatingCh(com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt, android.net.wifi.p2p.WifiP2pManager.Channel channel, com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest) {
        synchronized (this.legacyChannelLock) {
            fpGuardLaunchLive(startAttempt);
            java.lang.Integer numFpFetchFrequencyMHz = p2pCreationRequest.fpFetchFrequencyMHz();
            if (numFpFetchFrequencyMHz == null) {
                if (this.legacyRestrictionOwned && !fpPurgeLegacyChRestriction(channel)) {
                    throw new java.io.IOException("Wi-Fi Direct could not clear its previous channel restriction");
                }
                return;
            }
            java.lang.Integer numFpOperatingChFor = com.shilapi.xcertplay.network.WifiP2pLegacyChannels.INSTANCE.fpOperatingChFor(numFpFetchFrequencyMHz.intValue());
            if (numFpOperatingChFor == null) {
                throw new com.shilapi.xcertplay.network.P2pCreateRejected(0, "Wi-Fi Direct cannot request " + numFpFetchFrequencyMHz + "MHz on this Android release", null, 4, null);
            }
            int iIntValue = numFpOperatingChFor.intValue();
            try {
                if (!com.shilapi.xcertplay.network.WifiP2pLegacyChannels.INSTANCE.apply(this.p2pManager, channel, iIntValue, this.diagnostic)) {
                    throw new com.shilapi.xcertplay.network.P2pCreateRejected(0, "Wi-Fi Direct could not pin channel " + iIntValue + " on this Android release", null, 4, null);
                }
                this.legacyRestrictionOwned = true;
                fpGuardLaunchLive(startAttempt);
                this.diagnostic.invoke("Wi-Fi P2P legacy channel applied channel=" + iIntValue + " frequencyMHz=" + numFpFetchFrequencyMHz);
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            } catch (com.shilapi.xcertplay.network.LegacyChannelOutcomeUnknown e) {
                this.legacyRestrictionOwned = true;
                throw e;
            }
        }
    }

    private final void fpDropLegacyChRestriction(android.net.wifi.p2p.WifiP2pManager.Channel channel) {
        java.lang.String str;
        if (this.legacyRestrictionOwned) {
            boolean zInterrupted = java.lang.Thread.interrupted();
            final java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
            final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
            try {
                try {
                    this.p2pManager.requestGroupInfo(channel, new android.net.wifi.p2p.WifiP2pManager.GroupInfoListener() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda12
                        @Override // android.net.wifi.p2p.WifiP2pManager.GroupInfoListener
                        public final void onGroupInfoAvailable(android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup) {
                            com.shilapi.xcertplay.network.WifiP2pGroupManager.releaseLegacyChannelRestriction$lambda$35(atomicReference, countDownLatch, wifiP2pGroup);
                        }
                    });
                    if (!await(countDownLatch, REQUEST_POLL_NANOS)) {
                        this.diagnostic.invoke("Wi-Fi P2P legacy channel cleanup skipped=group_unknown");
                        if (!zInterrupted) {
                            return;
                        }
                    } else {
                        android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup = (android.net.wifi.p2p.WifiP2pGroup) atomicReference.get();
                        java.lang.String str2 = this.observedCreatedName;
                        if (str2 == null) {
                            str2 = this.requestedName;
                        }
                        if (wifiP2pGroup != null && (!wifiP2pGroup.isGroupOwner() || (str = str2) == null || kotlin.text.StringsKt.isBlank(str) || !kotlin.jvm.internal.Intrinsics.areEqual(wifiP2pGroup.getNetworkName(), str2))) {
                            this.diagnostic.invoke("Wi-Fi P2P legacy channel cleanup skipped=another_app_owns_group");
                            if (!zInterrupted) {
                                return;
                            }
                        } else {
                            fpPurgeLegacyChRestriction(channel);
                            if (!zInterrupted) {
                                return;
                            }
                        }
                    }
                    java.lang.Thread.currentThread().interrupt();
                } catch (java.lang.Exception e) {
                    this.diagnostic.invoke("Wi-Fi P2P legacy channel cleanup failed failureClass=" + e.getClass().getSimpleName());
                    if (zInterrupted) {
                        java.lang.Thread.currentThread().interrupt();
                    }
                }
            } catch (java.lang.Throwable th) {
                if (zInterrupted) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void releaseLegacyChannelRestriction$lambda$35(java.util.concurrent.atomic.AtomicReference atomicReference, java.util.concurrent.CountDownLatch countDownLatch, android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup) {
        atomicReference.set(wifiP2pGroup);
        countDownLatch.countDown();
    }

    private final boolean fpPurgeLegacyChRestriction(android.net.wifi.p2p.WifiP2pManager.Channel channel) throws com.shilapi.xcertplay.network.LegacyChannelOutcomeUnknown {
        boolean zApply = com.shilapi.xcertplay.network.WifiP2pLegacyChannels.INSTANCE.apply(this.p2pManager, channel, 0, this.diagnostic);
        if (zApply) {
            this.legacyRestrictionOwned = false;
        }
        this.diagnostic.invoke("Wi-Fi P2P legacy channel restriction cleared=" + zApply);
        return zApply;
    }

    private final void fpOpAwaitGroupCreated(com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt, com.shilapi.xcertplay.network.WifiP2pGroupManager.CreateRequest createRequest, long j, long j2) {
        synchronized (this.stateLock) {
            while (true) {
                fpGuardLaunchLiveLocked(startAttempt);
                java.io.IOException failure = startAttempt.getFailure();
                if (failure != null) {
                    throw failure;
                }
                com.shilapi.xcertplay.network.P2pCreateRejected failure2 = createRequest.getFailure();
                if (failure2 != null) {
                    throw failure2;
                }
                if (!startAttempt.getCreateSucceeded()) {
                    long jRemainingNanos = remainingNanos(j);
                    if (jRemainingNanos <= 0) {
                        throw new java.io.IOException("Timed out after " + j2 + "ms waiting for Wi-Fi P2P group creation");
                    }
                    fpAwaitNanos(jRemainingNanos);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    private final com.shilapi.xcertplay.network.WirelessHotspotInfo fpOpAwaitUsableGroup(com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt, android.net.wifi.p2p.WifiP2pManager.Channel channel, com.shilapi.xcertplay.network.WifiP2pGroupManager.Credentials credentials, long j, long j2) throws java.lang.InterruptedException, java.io.IOException {
        java.lang.String str;
        java.lang.String str2;
        android.net.wifi.p2p.WifiP2pDevice owner;
        java.lang.String str3 = "group information was not available";
        while (true) {
            fpGuardLaunchLive(startAttempt);
            long jRemainingNanos = remainingNanos(j);
            if (jRemainingNanos <= 0) {
                throw new java.io.IOException("Timed out after " + j2 + "ms waiting for a usable Wi-Fi P2P group: " + str3);
            }
            long j3 = REQUEST_POLL_NANOS;
            android.net.wifi.p2p.WifiP2pGroup wifiP2pGroupRequestGroupInfo$default = requestGroupInfo$default(this, startAttempt, channel, java.lang.Math.min(jRemainingNanos, j3), false, 8, null);
            if (wifiP2pGroupRequestGroupInfo$default != null) {
                if (!wifiP2pGroupRequestGroupInfo$default.isGroupOwner()) {
                    throw new java.io.IOException("Wi-Fi P2P device became a group client instead of owner");
                }
                java.lang.String networkName = wifiP2pGroupRequestGroupInfo$default.getNetworkName();
                java.lang.String str4 = (networkName == null || kotlin.text.StringsKt.isBlank(networkName)) ? null : networkName;
                if (credentials != null && str4 != null && !kotlin.jvm.internal.Intrinsics.areEqual(str4, credentials.getSsid())) {
                    throw new java.io.IOException("Wi-Fi Direct returned an unexpected group");
                }
                java.lang.String passphrase = wifiP2pGroupRequestGroupInfo$default.getPassphrase();
                if (passphrase != null) {
                    if (kotlin.text.StringsKt.isBlank(passphrase)) {
                        passphrase = null;
                    }
                    if (passphrase != null) {
                        str = passphrase;
                    } else if (credentials != null) {
                        passphrase = credentials.getPassphrase();
                        str = passphrase;
                    } else {
                        str = null;
                    }
                } else if (credentials != null) {
                    passphrase = credentials.getPassphrase();
                    str = passphrase;
                } else {
                    str = null;
                }
                java.lang.String str5 = wifiP2pGroupRequestGroupInfo$default.getInterface();
                if (str5 == null || kotlin.text.StringsKt.isBlank(str5)) {
                    str5 = null;
                }
                int frequency = wifiP2pGroupRequestGroupInfo$default.getFrequency();
                java.lang.Integer numFpWlanFrequencyMhzToCh = com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFrequencyMhzToCh(frequency);
                if (str4 == null || str == null || str5 == null || frequency <= 0 || numFpWlanFrequencyMhzToCh == null) {
                    str3 = "incomplete group details frequencyMHz=" + frequency;
                } else {
                    if (fpVerify5Ghz(frequency)) {
                        str2 = "5 GHz";
                    } else if (2412 <= frequency && frequency < 2485) {
                        str2 = "2.4 GHz";
                    } else {
                        throw new java.io.IOException("Wi-Fi P2P returned an unsupported band at " + frequency + "MHz");
                    }
                    java.lang.String str6 = str2;
                    java.net.InetAddress inetAddressFpAwaitInterfaceAddr = fpAwaitInterfaceAddr(startAttempt, str5, j);
                    if (inetAddressFpAwaitInterfaceAddr == null) {
                        inetAddressFpAwaitInterfaceAddr = fpReqConnAddr(startAttempt, channel, java.lang.Math.min(remainingNanos(j), j3));
                    }
                    java.net.InetAddress inetAddress = inetAddressFpAwaitInterfaceAddr;
                    if (inetAddress == null) {
                        str3 = "interface " + str5 + " has no usable IPv6 or IPv4 address";
                    } else {
                        com.shilapi.xcertplay.transport.Iap2WirelessSecurity iap2WirelessSecurityFpOpGroupSecurity = fpOpGroupSecurity(wifiP2pGroupRequestGroupInfo$default);
                        int iIntValue = numFpWlanFrequencyMhzToCh.intValue();
                        java.lang.Integer numValueOf = java.lang.Integer.valueOf(frequency);
                        java.lang.String strFpInterfaceHardwareAddr = fpInterfaceHardwareAddr(str5);
                        return new com.shilapi.xcertplay.network.WirelessHotspotInfo(str4, str, iap2WirelessSecurityFpOpGroupSecurity, iIntValue, numValueOf, (strFpInterfaceHardwareAddr == null && ((owner = wifiP2pGroupRequestGroupInfo$default.getOwner()) == null || (strFpInterfaceHardwareAddr = owner.deviceAddress) == null || kotlin.text.StringsKt.isBlank(strFpInterfaceHardwareAddr))) ? null : strFpInterfaceHardwareAddr, str5, inetAddress, str6, com.shilapi.xcertplay.network.WirelessHotspotBackend.WIFI_P2P, null, null, 3072, null);
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final com.shilapi.xcertplay.network.WirelessHotspotInfo fpOpAwaitUsableGroupLegacy(com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt, android.net.wifi.p2p.WifiP2pManager.Channel channel, com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest, long j, long j2) throws java.lang.InterruptedException, java.io.IOException {
        java.lang.String strFpFreqCaptionFor;
        android.net.wifi.p2p.WifiP2pDevice owner;
        java.lang.Integer numFpOperatingChFor;
        java.lang.String str = "group information was not available";
        while (true) {
            fpGuardLaunchLive(startAttempt);
            long jRemainingNanos = remainingNanos(j);
            if (jRemainingNanos <= 0) {
                throw new java.io.IOException("Timed out after " + j2 + "ms waiting for a usable Wi-Fi P2P group: " + str);
            }
            long j3 = REQUEST_POLL_NANOS;
            android.net.wifi.p2p.WifiP2pGroup wifiP2pGroupRequestGroupInfo$default = requestGroupInfo$default(this, startAttempt, channel, java.lang.Math.min(jRemainingNanos, j3), false, 8, null);
            if (wifiP2pGroupRequestGroupInfo$default != null) {
                if (!wifiP2pGroupRequestGroupInfo$default.isGroupOwner()) {
                    throw new java.io.IOException("Wi-Fi P2P device became a group client instead of owner");
                }
                java.lang.String networkName = wifiP2pGroupRequestGroupInfo$default.getNetworkName();
                java.lang.String str2 = (networkName == null || kotlin.text.StringsKt.isBlank(networkName)) ? null : networkName;
                java.lang.String passphrase = wifiP2pGroupRequestGroupInfo$default.getPassphrase();
                java.lang.String str3 = (passphrase == null || kotlin.text.StringsKt.isBlank(passphrase)) ? null : passphrase;
                java.lang.String strFpOpLegacyGroupInterface = fpOpLegacyGroupInterface(wifiP2pGroupRequestGroupInfo$default);
                iIntValue = 0;
                int iIntValue = 0;
                if (str2 == null || str3 == null || strFpOpLegacyGroupInterface == null) {
                    str = "incomplete group details ssid=" + (str2 != null) + " passphrase=" + (str3 != null) + " interface=" + (strFpOpLegacyGroupInterface != null);
                } else {
                    java.net.InetAddress inetAddressFpAwaitInterfaceAddr = fpAwaitInterfaceAddr(startAttempt, strFpOpLegacyGroupInterface, j);
                    if (inetAddressFpAwaitInterfaceAddr == null) {
                        inetAddressFpAwaitInterfaceAddr = fpReqConnAddr(startAttempt, channel, java.lang.Math.min(remainingNanos(j), j3));
                    }
                    java.net.InetAddress inetAddress = inetAddressFpAwaitInterfaceAddr;
                    if (inetAddress == null) {
                        str = "interface " + strFpOpLegacyGroupInterface + " has no usable IPv6 or IPv4 address";
                    } else {
                        java.lang.Integer numFpFetchFrequencyMHz = p2pCreationRequest.fpFetchFrequencyMHz();
                        if (numFpFetchFrequencyMHz != null && (numFpOperatingChFor = com.shilapi.xcertplay.network.WifiP2pLegacyChannels.INSTANCE.fpOperatingChFor(numFpFetchFrequencyMHz.intValue())) != null) {
                            iIntValue = numFpOperatingChFor.intValue();
                        }
                        com.shilapi.xcertplay.transport.Iap2WirelessSecurity iap2WirelessSecurityFpOpGroupSecurity = fpOpGroupSecurity(wifiP2pGroupRequestGroupInfo$default);
                        java.lang.Integer numFpFetchFrequencyMHz2 = p2pCreationRequest.fpFetchFrequencyMHz();
                        java.lang.String strFpInterfaceHardwareAddr = fpInterfaceHardwareAddr(strFpOpLegacyGroupInterface);
                        java.lang.String str4 = (strFpInterfaceHardwareAddr == null && ((owner = wifiP2pGroupRequestGroupInfo$default.getOwner()) == null || (strFpInterfaceHardwareAddr = owner.deviceAddress) == null || kotlin.text.StringsKt.isBlank(strFpInterfaceHardwareAddr))) ? null : strFpInterfaceHardwareAddr;
                        if (iIntValue == 0) {
                            strFpFreqCaptionFor = "Auto";
                        } else {
                            strFpFreqCaptionFor = com.shilapi.xcertplay.network.WifiP2pLegacyChannels.INSTANCE.fpFreqCaptionFor(iIntValue);
                        }
                        return new com.shilapi.xcertplay.network.WirelessHotspotInfo(str2, str3, iap2WirelessSecurityFpOpGroupSecurity, iIntValue, numFpFetchFrequencyMHz2, str4, strFpOpLegacyGroupInterface, inetAddress, strFpFreqCaptionFor, com.shilapi.xcertplay.network.WirelessHotspotBackend.WIFI_P2P, null, null, 3072, null);
                    }
                }
            }
        }
    }

    private final java.lang.String fpOpLegacyGroupInterface(android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup) {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager = this;
            java.lang.String str = wifiP2pGroup.getInterface();
            if (str == null || kotlin.text.StringsKt.isBlank(str)) {
                str = null;
            }
            obj = kotlin.Result.constructor-impl(str);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return (java.lang.String) (kotlin.Result.isFailure-impl(obj) ? null : obj);
    }

    static /* synthetic */ android.net.wifi.p2p.WifiP2pGroup requestGroupInfo$default(com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager, com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt, android.net.wifi.p2p.WifiP2pManager.Channel channel, long j, boolean z, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return wifiP2pGroupManager.fpReqGroupMeta(startAttempt, channel, j, z);
    }

    private final android.net.wifi.p2p.WifiP2pGroup fpReqGroupMeta(final com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt, android.net.wifi.p2p.WifiP2pManager.Channel channel, long j, boolean z) throws java.io.IOException {
        final java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
        final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
        this.p2pManager.requestGroupInfo(channel, new android.net.wifi.p2p.WifiP2pManager.GroupInfoListener() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda10
            @Override // android.net.wifi.p2p.WifiP2pManager.GroupInfoListener
            public final void onGroupInfoAvailable(android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup) {
                com.shilapi.xcertplay.network.WifiP2pGroupManager.requestGroupInfo$lambda$48(startAttempt, this, atomicReference, countDownLatch, wifiP2pGroup);
            }
        });
        if (await(countDownLatch, j)) {
            fpGuardLaunchLive(startAttempt);
            return (android.net.wifi.p2p.WifiP2pGroup) atomicReference.get();
        }
        if (z) {
            throw new java.io.IOException("Wi-Fi Direct did not respond");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestGroupInfo$lambda$48(com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt, com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager, java.util.concurrent.atomic.AtomicReference atomicReference, java.util.concurrent.CountDownLatch countDownLatch, android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup) {
        if (startAttempt.getCreateSucceeded() && wifiP2pGroupManager.observedCreatedName == null && wifiP2pGroup != null && wifiP2pGroup.isGroupOwner() && (wifiP2pGroupManager.requestedName == null || kotlin.jvm.internal.Intrinsics.areEqual(wifiP2pGroup.getNetworkName(), wifiP2pGroupManager.requestedName))) {
            wifiP2pGroupManager.observedCreatedName = wifiP2pGroup.getNetworkName();
        }
        atomicReference.set(wifiP2pGroup);
        countDownLatch.countDown();
    }

    private final java.net.InetAddress fpReqConnAddr(com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt, android.net.wifi.p2p.WifiP2pManager.Channel channel, long j) {
        java.net.InetAddress inetAddress;
        final java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
        final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
        this.p2pManager.requestConnectionInfo(channel, new android.net.wifi.p2p.WifiP2pManager.ConnectionInfoListener() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda9
            @Override // android.net.wifi.p2p.WifiP2pManager.ConnectionInfoListener
            public final void onConnectionInfoAvailable(android.net.wifi.p2p.WifiP2pInfo wifiP2pInfo) {
                com.shilapi.xcertplay.network.WifiP2pGroupManager.requestConnectionAddress$lambda$49(atomicReference, countDownLatch, wifiP2pInfo);
            }
        });
        if (!await(countDownLatch, j)) {
            return null;
        }
        fpGuardLaunchLive(startAttempt);
        android.net.wifi.p2p.WifiP2pInfo wifiP2pInfo = (android.net.wifi.p2p.WifiP2pInfo) atomicReference.get();
        if (wifiP2pInfo == null || !wifiP2pInfo.groupFormed || (inetAddress = wifiP2pInfo.groupOwnerAddress) == null || inetAddress.isAnyLocalAddress()) {
            return null;
        }
        return inetAddress;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestConnectionAddress$lambda$49(java.util.concurrent.atomic.AtomicReference atomicReference, java.util.concurrent.CountDownLatch countDownLatch, android.net.wifi.p2p.WifiP2pInfo wifiP2pInfo) {
        atomicReference.set(wifiP2pInfo);
        countDownLatch.countDown();
    }

    private final boolean await(java.util.concurrent.CountDownLatch latch, long timeoutNanos) throws java.io.IOException {
        try {
            return latch.await(kotlin.ranges.RangesKt.coerceAtLeast(timeoutNanos, 1L), java.util.concurrent.TimeUnit.NANOSECONDS);
        } catch (java.lang.InterruptedException e) {
            java.lang.Thread.currentThread().interrupt();
            throw new java.io.IOException("Interrupted while waiting for Wi-Fi P2P", e);
        }
    }

    private final java.net.InetAddress fpInterfaceAddr(java.lang.String str) {
        java.lang.Object obj;
        java.net.NetworkInterface networkInterfaceFpNetInterface = fpNetInterface(str);
        if (networkInterfaceFpNetInterface == null) {
            return null;
        }
        com.shilapi.xcertplay.network.HotspotAddressPolicy hotspotAddressPolicy = com.shilapi.xcertplay.network.HotspotAddressPolicy.INSTANCE;
        java.util.ArrayList list = java.util.Collections.list(networkInterfaceFpNetInterface.getInetAddresses());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        java.net.InetAddress inetAddressSelect = hotspotAddressPolicy.select(list);
        if (inetAddressSelect == null) {
            return null;
        }
        if (!(inetAddressSelect instanceof java.net.Inet6Address) || ((java.net.Inet6Address) inetAddressSelect).getScopeId() == networkInterfaceFpNetInterface.getIndex()) {
            return inetAddressSelect;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager = this;
            obj = kotlin.Result.constructor-impl(java.net.Inet6Address.getByAddress((java.lang.String) null, ((java.net.Inet6Address) inetAddressSelect).getAddress(), networkInterfaceFpNetInterface));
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

    private final java.net.InetAddress fpAwaitInterfaceAddr(com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt, java.lang.String str, long j) throws java.lang.InterruptedException {
        java.net.InetAddress inetAddressFpInterfaceAddr;
        long jMin = java.lang.Math.min(j, fpOpDeadlineAfter(2000L));
        while (true) {
            fpGuardLaunchLive(startAttempt);
            inetAddressFpInterfaceAddr = fpInterfaceAddr(str);
            if ((inetAddressFpInterfaceAddr instanceof java.net.Inet4Address) || remainingNanos(jMin) <= 0) {
                break;
            }
            java.lang.Thread.sleep(100L);
        }
        return inetAddressFpInterfaceAddr;
    }

    /* JADX INFO: compiled from: WifiP2pGroupManager.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiP2pGroupManager$Station;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "state", "Landroid/net/wifi/SupplicantState;", "reportedFrequency", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/net/wifi/SupplicantState;Ljava/lang/Integer;)V", "getState", "()Landroid/net/wifi/SupplicantState;", "getReportedFrequency", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "alignmentFrequency", "getAlignmentFrequency", "component1", "component2", "copy", "(Landroid/net/wifi/SupplicantState;Ljava/lang/Integer;)Lcom/shilapi/xcertplay/network/WifiP2pGroupManager$Station;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Station {
        private final java.lang.Integer reportedFrequency;
        private final android.net.wifi.SupplicantState state;

        public static /* synthetic */ com.shilapi.xcertplay.network.WifiP2pGroupManager.Station copy$default(com.shilapi.xcertplay.network.WifiP2pGroupManager.Station station, android.net.wifi.SupplicantState supplicantState, java.lang.Integer num, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                supplicantState = station.state;
            }
            if ((i & 2) != 0) {
                num = station.reportedFrequency;
            }
            return station.copy(supplicantState, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final android.net.wifi.SupplicantState getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.Integer getReportedFrequency() {
            return this.reportedFrequency;
        }

        public final com.shilapi.xcertplay.network.WifiP2pGroupManager.Station copy(android.net.wifi.SupplicantState state, java.lang.Integer reportedFrequency) {
            return new com.shilapi.xcertplay.network.WifiP2pGroupManager.Station(state, reportedFrequency);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.WifiP2pGroupManager.Station)) {
                return false;
            }
            com.shilapi.xcertplay.network.WifiP2pGroupManager.Station station = (com.shilapi.xcertplay.network.WifiP2pGroupManager.Station) other;
            return this.state == station.state && kotlin.jvm.internal.Intrinsics.areEqual(this.reportedFrequency, station.reportedFrequency);
        }

        public int hashCode() {
            android.net.wifi.SupplicantState supplicantState = this.state;
            int iHashCode = (supplicantState == null ? 0 : supplicantState.hashCode()) * 31;
            java.lang.Integer num = this.reportedFrequency;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public java.lang.String toString() {
            return "Station(state=" + this.state + ", reportedFrequency=" + this.reportedFrequency + ")";
        }

        public Station(android.net.wifi.SupplicantState supplicantState, java.lang.Integer num) {
            this.state = supplicantState;
            this.reportedFrequency = num;
        }

        public final java.lang.Integer fpFetchReportedFrequency() {
            return this.reportedFrequency;
        }

        public final android.net.wifi.SupplicantState getState() {
            return this.state;
        }

        public final java.lang.Integer fpFetchAlignmentFrequency() {
            java.lang.Integer num = this.reportedFrequency;
            if (num != null) {
                int iIntValue = num.intValue();
                if (this.state == android.net.wifi.SupplicantState.COMPLETED && iIntValue > 0) {
                    return num;
                }
            }
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    private final com.shilapi.xcertplay.network.WifiP2pGroupManager.Station fpScanStation() {
        java.lang.Object obj;
        java.lang.Integer numValueOf;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager = this;
            android.net.wifi.WifiManager wifiManager = (android.net.wifi.WifiManager) this.appContext.getSystemService(android.net.wifi.WifiManager.class);
            android.net.wifi.WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
            android.net.wifi.SupplicantState supplicantState = connectionInfo != null ? connectionInfo.getSupplicantState() : null;
            if (connectionInfo != null) {
                numValueOf = java.lang.Integer.valueOf(connectionInfo.getFrequency());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            obj = kotlin.Result.constructor-impl(new com.shilapi.xcertplay.network.WifiP2pGroupManager.Station(supplicantState, numValueOf));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        com.shilapi.xcertplay.network.WifiP2pGroupManager.Station station = new com.shilapi.xcertplay.network.WifiP2pGroupManager.Station(null, null);
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = station;
        }
        return (com.shilapi.xcertplay.network.WifiP2pGroupManager.Station) obj;
    }

    private final boolean fpAuditPrerequisites(com.shilapi.xcertplay.network.WifiP2pGroupManager.Station station) throws java.io.IOException {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Object obj3;
        java.lang.String str;
        java.lang.Object obj4;
        android.net.wifi.WifiManager wifiManager = (android.net.wifi.WifiManager) this.appContext.getSystemService(android.net.wifi.WifiManager.class);
        java.lang.Object obj5 = null;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager = this;
            obj = kotlin.Result.constructor-impl(wifiManager != null ? java.lang.Boolean.valueOf(wifiManager.is5GHzBandSupported()) : null);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.Boolean bool = (java.lang.Boolean) obj;
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager2 = this;
            obj2 = kotlin.Result.constructor-impl(wifiManager != null ? java.lang.Boolean.valueOf(wifiManager.isWifiEnabled()) : null);
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        java.lang.Boolean bool2 = (java.lang.Boolean) obj2;
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager3 = this;
            android.location.LocationManager locationManager = (android.location.LocationManager) this.appContext.getSystemService(android.location.LocationManager.class);
            obj3 = kotlin.Result.constructor-impl(locationManager != null ? java.lang.Boolean.valueOf(com.shilapi.xcertplay.compat.PlatformCompatKt.fpVerifyGeoEnabledCompat(locationManager)) : null);
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            obj3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        if (kotlin.Result.isFailure-impl(obj3)) {
            obj3 = null;
        }
        java.lang.Boolean bool3 = (java.lang.Boolean) obj3;
        boolean z = this.appContext.checkSelfPermission(android.os.Build.VERSION.SDK_INT >= 33 ? "android.permission.NEARBY_WIFI_DEVICES" : "android.permission.ACCESS_FINE_LOCATION") == 0;
        int i = android.os.Build.VERSION.SDK_INT;
        if (29 <= i && i < 33) {
            try {
                kotlin.Result.Companion companion7 = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager4 = this;
                android.app.AppOpsManager appOpsManager = (android.app.AppOpsManager) this.appContext.getSystemService(android.app.AppOpsManager.class);
                obj4 = kotlin.Result.constructor-impl(appOpsManager != null ? java.lang.Integer.valueOf(appOpsManager.unsafeCheckOpNoThrow("android:fine_location", android.os.Process.myUid(), this.appContext.getPackageName())) : null);
            } catch (java.lang.Throwable th4) {
                kotlin.Result.Companion companion8 = kotlin.Result.Companion;
                obj4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
            }
            obj5 = (java.lang.Integer) (kotlin.Result.isFailure-impl(obj4) ? null : obj4);
        }
        kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = this.diagnostic;
        if (obj5 == null) {
            obj5 = "unknown";
        }
        java.lang.Object objFpFetchAlignmentFrequency = station.fpFetchAlignmentFrequency();
        if (objFpFetchAlignmentFrequency == null) {
            objFpFetchAlignmentFrequency = "unknown";
        }
        java.lang.Object state = station.getState();
        if (state == null) {
            state = "unknown";
        }
        java.lang.Object objFpFetchReportedFrequency = station.fpFetchReportedFrequency();
        if (objFpFetchReportedFrequency == null) {
            objFpFetchReportedFrequency = "unknown";
        }
        function1.invoke("Wi-Fi P2P preflight wifiEnabled=" + bool2 + " locationEnabled=" + bool3 + " permissionGranted=" + z + " locationAccessMode=" + obj5 + " stationMHz=" + objFpFetchAlignmentFrequency + " stationState=" + state + " reportedStationMHz=" + objFpFetchReportedFrequency + " fiveGhzSupported=" + (bool != null ? bool : "unknown"));
        if (!z) {
            if (android.os.Build.VERSION.SDK_INT >= 33) {
                str = "Allow Nearby devices for ZCarPlay in the head unit's app permissions";
            } else {
                str = "Allow precise Location for ZCarPlay in the head unit's app permissions";
            }
            throw new java.io.IOException(str);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(bool2, false)) {
            throw new java.io.IOException("Turn on Wi-Fi in the head unit's settings, then reconnect");
        }
        return (kotlin.jvm.internal.Intrinsics.areEqual(bool2, true) && kotlin.jvm.internal.Intrinsics.areEqual(bool, false)) ? false : true;
    }

    private final void fpTraceP2PPhase(com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt, android.net.wifi.p2p.WifiP2pManager.Channel channel) throws java.io.IOException {
        final java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
        final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
        this.p2pManager.requestP2pState(channel, new android.net.wifi.p2p.WifiP2pManager.P2pStateListener() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda7
            @Override // android.net.wifi.p2p.WifiP2pManager.P2pStateListener
            public final void onP2pStateAvailable(int i) {
                com.shilapi.xcertplay.network.WifiP2pGroupManager.logP2pState$lambda$58(atomicReference, countDownLatch, i);
            }
        });
        await(countDownLatch, REQUEST_POLL_NANOS);
        fpGuardLaunchLive(startAttempt);
        kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = this.diagnostic;
        java.lang.Object obj = (java.lang.Integer) atomicReference.get();
        if (obj == null) {
            obj = "unknown";
        }
        function1.invoke("Wi-Fi P2P frameworkState=" + obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void logP2pState$lambda$58(java.util.concurrent.atomic.AtomicReference atomicReference, java.util.concurrent.CountDownLatch countDownLatch, int i) {
        atomicReference.set(java.lang.Integer.valueOf(i));
        countDownLatch.countDown();
    }

    private final java.lang.String fpInterfaceHardwareAddr(java.lang.String str) {
        byte[] hardwareAddress;
        java.net.NetworkInterface networkInterfaceFpNetInterface = fpNetInterface(str);
        if (networkInterfaceFpNetInterface != null && (hardwareAddress = networkInterfaceFpNetInterface.getHardwareAddress()) != null) {
            byte[] bArr = !(hardwareAddress.length == 0) ? hardwareAddress : null;
            if (bArr != null) {
                return kotlin.collections.ArraysKt.joinToString$default(bArr, ":", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda13
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.network.WifiP2pGroupManager.interfaceHardwareAddress$lambda$60(((java.lang.Byte) obj).byteValue());
                    }
                }, 30, (java.lang.Object) null);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence interfaceHardwareAddress$lambda$60(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final java.net.NetworkInterface fpNetInterface(java.lang.String str) {
        try {
            return java.net.NetworkInterface.getByName(str);
        } catch (java.net.SocketException unused) {
            return null;
        }
    }

    private final com.shilapi.xcertplay.transport.Iap2WirelessSecurity fpOpGroupSecurity(android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup) throws java.io.IOException {
        if (android.os.Build.VERSION.SDK_INT < 36) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA_WPA2;
        }
        int securityType = wifiP2pGroup.getSecurityType();
        if (securityType == -1) {
            this.diagnostic.invoke("Wi-Fi P2P security type not reported by the framework; assuming WPA2-PSK");
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA_WPA2;
        }
        if (securityType == 0) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA_WPA2;
        }
        if (securityType == 1) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA3_TRANSITION;
        }
        if (securityType == 2) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA3_ONLY;
        }
        throw new java.io.IOException("Unsupported Wi-Fi P2P security type: " + wifiP2pGroup.getSecurityType());
    }

    private final com.shilapi.xcertplay.network.WifiP2pGroupManager.Credentials fpOpRandomCredentials() {
        return new com.shilapi.xcertplay.network.WifiP2pGroupManager.Credentials(fpFetchSsidPrefix() + fpOpRandomToken(4), fpOpRandomToken(16));
    }

    private final java.lang.String fpOpRandomToken(int i) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(TOKEN_ALPHABET.charAt(this.random.nextInt(57)));
        }
        return sb.toString();
    }

    private final void fpGuardLaunchLive(com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt) {
        synchronized (this.stateLock) {
            fpGuardLaunchLiveLocked(startAttempt);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final void fpGuardLaunchLiveLocked(com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt) throws java.io.IOException {
        if (this.closed) {
            throw new java.io.IOException("WifiP2pGroupManager closed while starting");
        }
        if (this.startAttempt != startAttempt) {
            throw new java.io.IOException("Wi-Fi P2P startup was cancelled");
        }
        if (startAttempt.getStopped()) {
            throw new java.io.IOException("Wi-Fi P2P group stopped before startup completed");
        }
        java.io.IOException failure = startAttempt.getFailure();
        if (failure != null) {
            throw failure;
        }
    }

    private final void fpReclaimFailedLaunch(com.shilapi.xcertplay.network.WifiP2pGroupManager.StartAttempt startAttempt) {
        android.net.wifi.p2p.WifiP2pManager.Channel channel;
        android.os.HandlerThread thread;
        boolean createSucceeded;
        synchronized (this.stateLock) {
            if (this.startAttempt == startAttempt) {
                this.startAttempt = null;
            }
            startAttempt.fpAssignStopped(true);
            this.stateLock.notifyAll();
            channel = startAttempt.getChannel();
            thread = startAttempt.getThread();
            createSucceeded = startAttempt.getCreateSucceeded();
            this.created = false;
            if (this.channel == channel) {
                this.channel = null;
            }
            if (this.callbackThread == thread) {
                this.callbackThread = null;
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        if (createSucceeded && channel != null) {
            removeGroupBlocking$default(this, channel, null, 2, null);
        }
        synchronized (this.legacyChannelLock) {
            if (channel != null) {
                try {
                    fpDropLegacyChRestriction(channel);
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            if (channel != null) {
                com.shilapi.xcertplay.compat.PlatformCompatKt.fpShutCompat(channel);
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            }
        }
        if (thread != null) {
            thread.quitSafely();
        }
    }

    static /* synthetic */ void removeGroupBlocking$default(com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager, android.net.wifi.p2p.WifiP2pManager.Channel channel, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 2) != 0 && (str = wifiP2pGroupManager.observedCreatedName) == null) {
            str = wifiP2pGroupManager.requestedName;
        }
        wifiP2pGroupManager.fpDropGroupBlocking(channel, str);
    }

    private final void fpDropGroupBlocking(android.net.wifi.p2p.WifiP2pManager.Channel channel, java.lang.String str) {
        fpDropGroup(channel, true, str);
    }

    static /* synthetic */ void removeGroup$default(com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager, android.net.wifi.p2p.WifiP2pManager.Channel channel, boolean z, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 4) != 0 && (str = wifiP2pGroupManager.observedCreatedName) == null) {
            str = wifiP2pGroupManager.requestedName;
        }
        wifiP2pGroupManager.fpDropGroup(channel, z, str);
    }

    private final void fpDropGroup(final android.net.wifi.p2p.WifiP2pManager.Channel channel, boolean z, final java.lang.String str) {
        final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
        try {
            this.p2pManager.requestGroupInfo(channel, new android.net.wifi.p2p.WifiP2pManager.GroupInfoListener() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$$ExternalSyntheticLambda11
                @Override // android.net.wifi.p2p.WifiP2pManager.GroupInfoListener
                public final void onGroupInfoAvailable(android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup) {
                    com.shilapi.xcertplay.network.WifiP2pGroupManager.removeGroup$lambda$67(countDownLatch, str, this, channel, wifiP2pGroup);
                }
            });
        } catch (java.lang.RuntimeException e) {
            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Wi-Fi P2P removeGroup could not be issued", e);
            countDownLatch.countDown();
        }
        if (z) {
            try {
                countDownLatch.await(2000L, java.util.concurrent.TimeUnit.MILLISECONDS);
            } catch (java.lang.InterruptedException unused) {
                java.lang.Thread.currentThread().interrupt();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void removeGroup$lambda$67(final java.util.concurrent.CountDownLatch countDownLatch, java.lang.String str, final com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager, android.net.wifi.p2p.WifiP2pManager.Channel channel, android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup) {
        java.lang.String str2;
        if (wifiP2pGroup == null) {
            countDownLatch.countDown();
            return;
        }
        if (!wifiP2pGroup.isGroupOwner() || (str2 = str) == null || kotlin.text.StringsKt.isBlank(str2) || !kotlin.jvm.internal.Intrinsics.areEqual(wifiP2pGroup.getNetworkName(), str)) {
            wifiP2pGroupManager.diagnostic.invoke("Wi-Fi P2P cleanup skipped=another_app_owns_group");
            countDownLatch.countDown();
        } else {
            wifiP2pGroupManager.p2pManager.removeGroup(channel, new android.net.wifi.p2p.WifiP2pManager.ActionListener() { // from class: com.shilapi.xcertplay.network.WifiP2pGroupManager$removeGroup$1$1
                @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
                public void onSuccess() {
                    countDownLatch.countDown();
                }

                @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
                public void onFailure(int reason) {
                    wifiP2pGroupManager.diagnostic.invoke("Wi-Fi P2P remove rejected code=" + reason + " reason=" + wifiP2pGroupManager.fpOpFailureReason(reason));
                    countDownLatch.countDown();
                }
            });
        }
    }

    private final void fpAwaitNanos(long j) throws java.io.IOException {
        try {
            this.stateLock.wait(j / 1000000, (int) (j % 1000000));
        } catch (java.lang.InterruptedException e) {
            java.lang.Thread.currentThread().interrupt();
            throw new java.io.IOException("Interrupted while waiting for Wi-Fi P2P", e);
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

    private final long remainingNanos(long deadlineNanos) {
        return kotlin.ranges.RangesKt.coerceAtLeast(deadlineNanos - java.lang.System.nanoTime(), 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String fpOpFailureReason(int i) {
        if (i == 0) {
            return "generic error";
        }
        if (i == 1) {
            return "Wi-Fi P2P is unsupported";
        }
        if (i == 2) {
            return "Wi-Fi P2P is busy";
        }
        if (i == 4) {
            return "permission denied";
        }
        return "reason " + i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WifiP2pGroupManager.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010\u0015¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiP2pGroupManager$StartAttempt;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "channel", "Landroid/net/wifi/p2p/WifiP2pManager$Channel;", "getChannel", "()Landroid/net/wifi/p2p/WifiP2pManager$Channel;", "setChannel", "(Landroid/net/wifi/p2p/WifiP2pManager$Channel;)V", "thread", "Landroid/os/HandlerThread;", "getThread", "()Landroid/os/HandlerThread;", "setThread", "(Landroid/os/HandlerThread;)V", "createSucceeded", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getCreateSucceeded", "()Z", "setCreateSucceeded", "(Z)V", "request", "Lcom/shilapi/xcertplay/network/WifiP2pGroupManager$CreateRequest;", "getRequest", "()Lcom/shilapi/xcertplay/network/WifiP2pGroupManager$CreateRequest;", "setRequest", "(Lcom/shilapi/xcertplay/network/WifiP2pGroupManager$CreateRequest;)V", "failure", "Ljava/io/IOException;", "getFailure", "()Ljava/io/IOException;", "setFailure", "(Ljava/io/IOException;)V", "stopped", "getStopped", "setStopped", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class StartAttempt {
        private android.net.wifi.p2p.WifiP2pManager.Channel channel;
        private boolean createSucceeded;
        private java.io.IOException failure;
        private com.shilapi.xcertplay.network.WifiP2pGroupManager.CreateRequest request;
        private boolean stopped;
        private android.os.HandlerThread thread;

        public final android.net.wifi.p2p.WifiP2pManager.Channel getChannel() {
            return this.channel;
        }

        public final void setChannel(android.net.wifi.p2p.WifiP2pManager.Channel channel) {
            this.channel = channel;
        }

        public final void fpAssignWorker(android.os.HandlerThread handlerThread) {
            this.thread = handlerThread;
        }

        public final android.os.HandlerThread getThread() {
            return this.thread;
        }

        public final void fpAssignSpawnSucceeded(boolean z) {
            this.createSucceeded = z;
        }

        /* JADX INFO: renamed from: fpFetchSpawnSucceeded, reason: from getter */
        public final boolean getCreateSucceeded() {
            return this.createSucceeded;
        }

        public final void fpAssignReq(com.shilapi.xcertplay.network.WifiP2pGroupManager.CreateRequest createRequest) {
            this.request = createRequest;
        }

        public final com.shilapi.xcertplay.network.WifiP2pGroupManager.CreateRequest getRequest() {
            return this.request;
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WifiP2pGroupManager.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiP2pGroupManager$CreateRequest;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "createdNanos", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getCreatedNanos", "()J", "completed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getCompleted", "()Z", "setCompleted", "(Z)V", "failure", "Lcom/shilapi/xcertplay/network/P2pCreateRejected;", "getFailure", "()Lcom/shilapi/xcertplay/network/P2pCreateRejected;", "setFailure", "(Lcom/shilapi/xcertplay/network/P2pCreateRejected;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class CreateRequest {
        private boolean completed;
        private final long createdNanos = java.lang.System.nanoTime();
        private com.shilapi.xcertplay.network.P2pCreateRejected failure;

        /* JADX INFO: renamed from: fpFetchCreatedNanos, reason: from getter */
        public final long getCreatedNanos() {
            return this.createdNanos;
        }

        public final boolean getCompleted() {
            return this.completed;
        }

        public final void setCompleted(boolean z) {
            this.completed = z;
        }

        /* JADX INFO: renamed from: fpFetchFailure, reason: from getter */
        public final com.shilapi.xcertplay.network.P2pCreateRejected getFailure() {
            return this.failure;
        }

        public final void setFailure(com.shilapi.xcertplay.network.P2pCreateRejected p2pCreateRejected) {
            this.failure = p2pCreateRejected;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WifiP2pGroupManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiP2pGroupManager$Credentials;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "passphrase", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSsid", "()Ljava/lang/String;", "getPassphrase", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class Credentials {
        private final java.lang.String passphrase;
        private final java.lang.String ssid;

        public Credentials(java.lang.String str, java.lang.String str2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "passphrase");
            this.ssid = str;
            this.passphrase = str2;
        }

        public final java.lang.String getSsid() {
            return this.ssid;
        }

        public final java.lang.String getPassphrase() {
            return this.passphrase;
        }
    }

    /* JADX INFO: compiled from: WifiP2pGroupManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiP2pGroupManager$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "NANOS_PER_MILLISECOND", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "REMOVE_GROUP_TIMEOUT_MILLIS", "UNKNOWN_CHANNEL", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "REQUEST_POLL_NANOS", "getREQUEST_POLL_NANOS", "()J", "TOKEN_ALPHABET", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long fpFetchNanos() {
            return com.shilapi.xcertplay.network.WifiP2pGroupManager.REQUEST_POLL_NANOS;
        }
    }
}
