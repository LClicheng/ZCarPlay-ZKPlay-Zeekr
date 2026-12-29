package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: ManualHotspotManager.kt */
@kotlin.Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 F2\u00020\u0001:\u0003DEFBi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u000fH\u0016J\b\u0010-\u001a\u00020\u000fH\u0016J\u0012\u0010.\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u000100H\u0002J\u000f\u00101\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0002\u00102J\u0017\u00103\u001a\u0004\u0018\u00010\n2\u0006\u00104\u001a\u000205H\u0002¢\u0006\u0002\u00106J\n\u00107\u001a\u0004\u0018\u000100H\u0003J\n\u00108\u001a\u0004\u0018\u000100H\u0003J\n\u00109\u001a\u0004\u0018\u000100H\u0003J\u0010\u0010:\u001a\u00020&2\u0006\u0010;\u001a\u00020\nH\u0002J\u0010\u0010<\u001a\u00020&2\u0006\u0010/\u001a\u00020=H\u0002J\u0010\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\nH\u0002J\u0014\u0010@\u001a\u0004\u0018\u00010\u00052\b\u0010A\u001a\u0004\u0018\u00010\u0005H\u0002J\f\u0010B\u001a\u00020\u0005*\u00020CH\u0002R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0017*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/shilapi/xcertplay/network/ManualHotspotManager;", "Lcom/shilapi/xcertplay/network/WirelessHotspotManager;", "context", "Landroid/content/Context;", "ssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "passphrase", "band", "Lcom/shilapi/xcertplay/orchestration/ManualHotspotBand;", "channel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "security", "Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;", "onDiagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isCancelled", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "preferredInterface", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/shilapi/xcertplay/orchestration/ManualHotspotBand;ILcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "appContext", "kotlin.jvm.PlatformType", "interfaces", "Lcom/shilapi/xcertplay/network/ManualHotspotInterfaces;", "waitLock", "Ljava/lang/Object;", "confirmed", "Lcom/shilapi/xcertplay/network/HotspotSelection;", "lastSampleLog", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wifiManager", "Landroid/net/wifi/WifiManager;", "expectedSsid", "expectedBand", "expectedChannel", "expectedSecurity", "Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;", "closed", "start", "Lcom/shilapi/xcertplay/network/WirelessHotspotInfo;", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "validateReady", "close", "validateApConfiguration", "configuration", "Lcom/shilapi/xcertplay/network/ManualHotspotManager$ManualApConfiguration;", "frequencyFromConnectionInfo", "()Ljava/lang/Integer;", "frequencyFromScanResult", "localInterface", "Lcom/shilapi/xcertplay/network/ManualHotspotManager$LocalHotspotInterface;", "(Lcom/shilapi/xcertplay/network/ManualHotspotManager$LocalHotspotInterface;)Ljava/lang/Integer;", "readApConfiguration", "readSoftApConfiguration", "readLegacyApConfiguration", "mapSoftApSecurity", "securityType", "mapWifiConfigurationSecurity", "Landroid/net/wifi/WifiConfiguration;", "bandLabel", "frequencyMHz", "unquote", "value", "toMacAddressString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ManualApConfiguration", "LocalHotspotInterface", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ManualHotspotManager implements com.shilapi.xcertplay.network.WirelessHotspotManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.network.ManualHotspotManager.Companion INSTANCE = new com.shilapi.xcertplay.network.ManualHotspotManager.Companion(null);
    private static final java.util.List<java.lang.String> FIVE_GHZ_SUFFIXES = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"_5G", "-5G"});
    private static final java.lang.String TAG = "xcertplay-usb";
    private final android.content.Context appContext;
    private volatile boolean closed;
    private com.shilapi.xcertplay.network.HotspotSelection confirmed;
    private final com.shilapi.xcertplay.orchestration.ManualHotspotBand expectedBand;
    private final int expectedChannel;
    private final com.shilapi.xcertplay.transport.Iap2WirelessSecurity expectedSecurity;
    private final java.lang.String expectedSsid;
    private final com.shilapi.xcertplay.network.ManualHotspotInterfaces interfaces;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> isCancelled;
    private java.util.List<java.lang.String> lastSampleLog;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onDiagnostic;
    private final java.lang.String passphrase;
    private final java.lang.String preferredInterface;
    private final java.lang.Object waitLock;
    private final android.net.wifi.WifiManager wifiManager;

    /* JADX INFO: compiled from: ManualHotspotManager.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.orchestration.ManualHotspotBand.values().length];
            try {
                iArr[com.shilapi.xcertplay.orchestration.ManualHotspotBand.GHZ_2_4.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ManualHotspotBand.GHZ_5.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ManualHotspotBand.AUTO.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1() {
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public ManualHotspotManager(android.content.Context context, java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.orchestration.ManualHotspotBand manualHotspotBand, int i, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function0<java.lang.Boolean> function0, java.lang.String str3) throws kotlin.NoWhenBranchMatchedException {
        int length;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "passphrase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manualHotspotBand, "band");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manualHotspotSecurity, "security");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onDiagnostic");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "isCancelled");
        this.onDiagnostic = function1;
        this.isCancelled = function0;
        this.preferredInterface = str3;
        android.content.Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext");
        this.interfaces = new com.shilapi.xcertplay.network.ManualHotspotInterfaces(applicationContext, function1, str3);
        this.waitLock = new java.lang.Object();
        this.lastSampleLog = kotlin.collections.CollectionsKt.emptyList();
        android.net.wifi.WifiManager wifiManager = (android.net.wifi.WifiManager) applicationContext.getSystemService(android.net.wifi.WifiManager.class);
        if (wifiManager == null) {
            throw new java.lang.IllegalStateException("WifiManager is unavailable");
        }
        this.wifiManager = wifiManager;
        this.expectedSsid = str;
        this.passphrase = str2;
        this.expectedBand = manualHotspotBand;
        this.expectedChannel = i;
        com.shilapi.xcertplay.transport.Iap2WirelessSecurity iap2WirelessSecurityFpOpToIap2Security = com.shilapi.xcertplay.network.ManualHotspotManagerKt.fpOpToIap2Security(manualHotspotSecurity);
        this.expectedSecurity = iap2WirelessSecurityFpOpToIap2Security;
        if (kotlin.text.StringsKt.isBlank(str)) {
            throw new java.lang.IllegalArgumentException("ssid must not be blank".toString());
        }
        if (kotlin.text.StringsKt.contains$default(str, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("ssid must not contain U+0000".toString());
        }
        java.lang.String str4 = str2;
        if (kotlin.text.StringsKt.contains$default(str4, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("passphrase must not contain U+0000".toString());
        }
        if (str4.length() != 0 && (8 > (length = str2.length()) || length >= 64)) {
            throw new java.lang.IllegalArgumentException("passphrase must be empty or between 8 and 63 characters".toString());
        }
        if (i < 0 || i >= 197) {
            throw new java.lang.IllegalArgumentException("channel must be 0 or in 1..196".toString());
        }
        if (iap2WirelessSecurityFpOpToIap2Security != com.shilapi.xcertplay.transport.Iap2WirelessSecurity.NONE && str4.length() <= 0) {
            throw new java.lang.IllegalArgumentException("passphrase is required for secured manual hotspots".toString());
        }
        if (iap2WirelessSecurityFpOpToIap2Security == com.shilapi.xcertplay.transport.Iap2WirelessSecurity.NONE && str4.length() != 0) {
            throw new java.lang.IllegalArgumentException("passphrase must be empty for open manual hotspots".toString());
        }
    }

    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public java.lang.String connectionDiagnosticSnapshot() {
        return super.connectionDiagnosticSnapshot();
    }

    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public void onCarPlayConfirmed() {
        super.onCarPlayConfirmed();
    }

    public /* synthetic */ ManualHotspotManager(android.content.Context context, java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.orchestration.ManualHotspotBand manualHotspotBand, int i, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function0 function0, java.lang.String str3, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2, manualHotspotBand, i, manualHotspotSecurity, (i2 & 64) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ManualHotspotManager$$ExternalSyntheticLambda5
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.ManualHotspotManager._init_$lambda$0((java.lang.String) obj);
            }
        } : function1, (i2 & 128) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.ManualHotspotManager$$ExternalSyntheticLambda6
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.ManualHotspotManager._init_$lambda$1());
            }
        } : function0, (i2 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? null : str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:101:0x0202  */
    /* JADX WARN: Code duplicated, block: B:102:0x0204  */
    /* JADX WARN: Code duplicated, block: B:105:0x020b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0218  */
    /* JADX WARN: Code duplicated, block: B:109:0x021b  */
    /* JADX WARN: Code duplicated, block: B:118:0x029e  */
    /* JADX WARN: Code duplicated, block: B:120:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:121:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:124:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:127:0x02df  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:139:0x0300  */
    /* JADX WARN: Code duplicated, block: B:140:0x0303  */
    /* JADX WARN: Code duplicated, block: B:142:0x0309  */
    /* JADX WARN: Code duplicated, block: B:143:0x030c  */
    /* JADX WARN: Code duplicated, block: B:56:0x014c  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ff  */
    /* JADX WARN: Instruction removed from duplicated block: B:118:0x029e, please report this as an issue */
    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public com.shilapi.xcertplay.network.WirelessHotspotInfo start(long timeoutMillis) throws java.net.SocketException, kotlin.NoWhenBranchMatchedException, java.io.InterruptedIOException, java.net.UnknownHostException, com.shilapi.xcertplay.network.WirelessStartupException {
        java.lang.Object obj;
        java.lang.Integer num;
        com.shilapi.xcertplay.transport.Iap2WirelessSecurity security;
        java.net.InetAddress inetAddressFpzcplayCustomApIp;
        java.util.List<java.net.InetAddress> listListOfNotNull;
        boolean z;
        boolean z2;
        java.lang.String str;
        java.lang.Integer band;
        java.lang.String strFpWlanFreqCaption;
        int i;
        java.lang.String str2;
        java.lang.String strBandLabel;
        byte[] hardwareAddress;
        if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            throw new java.lang.IllegalStateException("ManualHotspotManager.start must not run on the main thread".toString());
        }
        if (timeoutMillis <= 0) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must be positive".toString());
        }
        com.shilapi.xcertplay.network.ManualHotspotManager.ManualApConfiguration manualApConfigurationFpScanApSpec = fpScanApSpec();
        boolean z3 = manualApConfigurationFpScanApSpec != null && INSTANCE.fpVerifyFiveGhzCompanion(manualApConfigurationFpScanApSpec.getSsid(), this.expectedSsid);
        if (manualApConfigurationFpScanApSpec != null && !kotlin.jvm.internal.Intrinsics.areEqual(manualApConfigurationFpScanApSpec.getSsid(), this.expectedSsid) && !z3) {
            throw com.shilapi.xcertplay.network.ManualHotspotManagerKt.fpInfoDiffer("Manual hotspot SSID does not match the active local AP configuration: '" + manualApConfigurationFpScanApSpec.getSsid() + "'");
        }
        com.shilapi.xcertplay.network.ManualHotspotManager.ManualApConfiguration manualApConfiguration = z3 ? null : manualApConfigurationFpScanApSpec;
        if (z3) {
            this.onDiagnostic.invoke("Manual hotspot uses the car's 5 GHz companion network of the configured hotspot");
        }
        fpInspectApSpec(manualApConfiguration);
        final java.util.ArrayList arrayList = new java.util.ArrayList();
        com.shilapi.xcertplay.network.HotspotSelection hotspotSelectionAwait = new com.shilapi.xcertplay.network.ManualHotspotReadiness(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.ManualHotspotManager$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.ManualHotspotManager.start$lambda$11(arrayList, this);
            }
        }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.ManualHotspotManager$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.ManualHotspotManager.start$lambda$12(this.f$0));
            }
        }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ManualHotspotManager$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.network.ManualHotspotManager.start$lambda$14(this.f$0, ((java.lang.Long) obj2).longValue());
            }
        }, null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ManualHotspotManager$$ExternalSyntheticLambda3
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.network.ManualHotspotManager.start$lambda$15(arrayList, (java.lang.String) obj2);
            }
        }, this.preferredInterface, 8, null).await(timeoutMillis);
        if (!arrayList.isEmpty() && !kotlin.jvm.internal.Intrinsics.areEqual(arrayList, this.lastSampleLog)) {
            java.util.ArrayList arrayList2 = arrayList;
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = this.onDiagnostic;
            java.util.Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                function1.invoke(it.next());
            }
            this.lastSampleLog = kotlin.collections.CollectionsKt.toList(arrayList2);
        }
        this.confirmed = hotspotSelectionAwait;
        this.onDiagnostic.invoke("hotspot interface confirmed iface=" + hotspotSelectionAwait.getName() + " index=" + hotspotSelectionAwait.getIndex() + " atNs=" + java.lang.System.nanoTime());
        java.net.NetworkInterface byName = java.net.NetworkInterface.getByName(hotspotSelectionAwait.getName());
        java.lang.String name = hotspotSelectionAwait.getName();
        java.net.InetAddress address = hotspotSelectionAwait.getAddress();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.ManualHotspotManager manualHotspotManager = this;
            obj = kotlin.Result.constructor-impl((byName == null || (hardwareAddress = byName.getHardwareAddress()) == null) ? null : fpToMacAddrString(hardwareAddress));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.String str3 = (java.lang.String) obj;
        if (str3 != null) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(str3, "02:00:00:00:00:00") || kotlin.jvm.internal.Intrinsics.areEqual(str3, "00:00:00:00:00:00")) {
                str3 = null;
            }
            if (str3 == null) {
                str3 = com.shilapi.xcertplay.network.HotspotInterfaceBssid.INSTANCE.read(hotspotSelectionAwait.getName());
            }
        } else {
            str3 = com.shilapi.xcertplay.network.HotspotInterfaceBssid.INSTANCE.read(hotspotSelectionAwait.getName());
        }
        com.shilapi.xcertplay.network.ManualHotspotManager.LocalHotspotInterface localHotspotInterface = new com.shilapi.xcertplay.network.ManualHotspotManager.LocalHotspotInterface(name, address, str3);
        java.lang.Integer numFpFrequencyFromConnMeta = z3 ? null : fpFrequencyFromConnMeta();
        java.lang.Integer numFpFrequencyFromSweepRes = z3 ? null : fpFrequencyFromSweepRes(localHotspotInterface);
        int iFpObservedCustomApCh = com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpObservedCustomApCh(manualApConfiguration != null ? manualApConfiguration.getChannel() : 0, numFpFrequencyFromConnMeta, numFpFrequencyFromSweepRes, manualApConfiguration != null ? manualApConfiguration.getFrequencyMHz() : null);
        if ((manualApConfiguration != null ? manualApConfiguration.getFrequencyMHz() : null) == null) {
            if (numFpFrequencyFromConnMeta == null) {
                num = numFpFrequencyFromSweepRes == null ? null : numFpFrequencyFromSweepRes;
            }
            if (manualApConfigurationFpScanApSpec != null || (security = manualApConfigurationFpScanApSpec.getSecurity()) == null) {
                security = this.expectedSecurity;
            }
            inetAddressFpzcplayCustomApIp = com.shilapi.xcertplay.network.ManualHotspotManagerKt.fpzcplayCustomApIp(this.appContext);
            java.util.List<java.net.InetAddress> listFpzcplayEveryNativeIpv4 = com.shilapi.xcertplay.network.ManualHotspotManagerKt.fpzcplayEveryNativeIpv4();
            if (byName != null) {
                java.util.ArrayList list = java.util.Collections.list(byName.getInetAddresses());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                listListOfNotNull = com.shilapi.xcertplay.network.WirelessHostAddressKt.fpExistingWlanPeerAddresses(list, hotspotSelectionAwait.getIndex());
                if (listListOfNotNull == null) {
                    listListOfNotNull = kotlin.collections.CollectionsKt.listOfNotNull(localHotspotInterface.getHostAddress());
                } else {
                    if (listListOfNotNull.isEmpty()) {
                        listListOfNotNull = null;
                    }
                    if (listListOfNotNull == null) {
                        listListOfNotNull = kotlin.collections.CollectionsKt.listOfNotNull(localHotspotInterface.getHostAddress());
                    }
                }
            } else {
                listListOfNotNull = kotlin.collections.CollectionsKt.listOfNotNull(localHotspotInterface.getHostAddress());
            }
            java.util.List listDistinct = kotlin.collections.CollectionsKt.distinct(kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.listOfNotNull(inetAddressFpzcplayCustomApIp), listListOfNotNull), listFpzcplayEveryNativeIpv4));
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function2 = this.onDiagnostic;
            if (manualApConfigurationFpScanApSpec != null) {
                z = true;
            } else {
                z = false;
            }
            if (iFpObservedCustomApCh > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z4 = localHotspotInterface.getHardwareAddress() != null;
            java.lang.String name2 = localHotspotInterface.getName();
            if (localHotspotInterface.getHostAddress() instanceof java.net.Inet6Address) {
                str = com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6;
            } else {
                str = com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV4;
            }
            function2.invoke("Manual hotspot configReadable=" + z + " security=" + security + " channelKnown=" + z2 + " hardwareAddressKnown=" + z4 + " iface=" + name2 + " family=" + str + " mdnsFamilies=" + kotlin.collections.CollectionsKt.joinToString$default(listDistinct, "+", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ManualHotspotManager$$ExternalSyntheticLambda4
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.network.ManualHotspotManager.start$lambda$20((java.net.InetAddress) obj2);
                }
            }, 30, (java.lang.Object) null));
            if (security == com.shilapi.xcertplay.transport.Iap2WirelessSecurity.NONE && this.passphrase.length() == 0) {
                throw new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_CONFIGURATION, "Manual hotspot is secured but no passphrase was provided", null, 4, null);
            }
            if (iFpObservedCustomApCh == 0) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Could not read the active hotspot channel from Android public APIs; reporting iAP2 channel 0 (auto) instead of configured channel " + this.expectedChannel);
            }
            if (manualApConfiguration != null) {
                band = manualApConfiguration.getBand();
            } else {
                band = null;
            }
            strFpWlanFreqCaption = com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFreqCaption(band);
            java.lang.String str4 = this.expectedSsid;
            java.lang.String str5 = this.passphrase;
            java.lang.String hardwareAddress2 = localHotspotInterface.getHardwareAddress();
            java.lang.String name3 = localHotspotInterface.getName();
            if (inetAddressFpzcplayCustomApIp == null) {
                inetAddressFpzcplayCustomApIp = localHotspotInterface.getHostAddress();
            }
            java.net.InetAddress inetAddress = inetAddressFpzcplayCustomApIp;
            i = com.shilapi.xcertplay.network.ManualHotspotManager.WhenMappings.$EnumSwitchMapping$0[this.expectedBand.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    str2 = "5 GHz";
                } else {
                    if (i == 3) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    }
                    if (z3) {
                        str2 = "5 GHz";
                    } else if (num == null && (strBandLabel = bandLabel(num.intValue())) != null) {
                        str2 = strBandLabel;
                    } else if (strFpWlanFreqCaption == null) {
                        strFpWlanFreqCaption = "Auto";
                    }
                }
                return new com.shilapi.xcertplay.network.WirelessHotspotInfo(str4, str5, security, iFpObservedCustomApCh, num, hardwareAddress2, name3, inetAddress, str2, com.shilapi.xcertplay.network.WirelessHotspotBackend.MANUAL_HOTSPOT, listDistinct, null, 2048, null);
            }
            strFpWlanFreqCaption = "2.4 GHz";
            str2 = strFpWlanFreqCaption;
            return new com.shilapi.xcertplay.network.WirelessHotspotInfo(str4, str5, security, iFpObservedCustomApCh, num, hardwareAddress2, name3, inetAddress, str2, com.shilapi.xcertplay.network.WirelessHotspotBackend.MANUAL_HOTSPOT, listDistinct, null, 2048, null);
        }
        numFpFrequencyFromConnMeta = manualApConfiguration.getFrequencyMHz();
        num = numFpFrequencyFromConnMeta;
        if (manualApConfigurationFpScanApSpec != null) {
            security = this.expectedSecurity;
        } else {
            security = this.expectedSecurity;
        }
        inetAddressFpzcplayCustomApIp = com.shilapi.xcertplay.network.ManualHotspotManagerKt.fpzcplayCustomApIp(this.appContext);
        java.util.List<java.net.InetAddress> listFpzcplayEveryNativeIpv5 = com.shilapi.xcertplay.network.ManualHotspotManagerKt.fpzcplayEveryNativeIpv4();
        if (byName != null) {
            java.util.ArrayList list2 = java.util.Collections.list(byName.getInetAddresses());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
            listListOfNotNull = com.shilapi.xcertplay.network.WirelessHostAddressKt.fpExistingWlanPeerAddresses(list2, hotspotSelectionAwait.getIndex());
            if (listListOfNotNull == null) {
                listListOfNotNull = kotlin.collections.CollectionsKt.listOfNotNull(localHotspotInterface.getHostAddress());
            } else {
                if (listListOfNotNull.isEmpty()) {
                    listListOfNotNull = null;
                }
                if (listListOfNotNull == null) {
                    listListOfNotNull = kotlin.collections.CollectionsKt.listOfNotNull(localHotspotInterface.getHostAddress());
                }
            }
        } else {
            listListOfNotNull = kotlin.collections.CollectionsKt.listOfNotNull(localHotspotInterface.getHostAddress());
        }
        java.util.List listDistinct2 = kotlin.collections.CollectionsKt.distinct(kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.listOfNotNull(inetAddressFpzcplayCustomApIp), listListOfNotNull), listFpzcplayEveryNativeIpv5));
        kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function3 = this.onDiagnostic;
        if (manualApConfigurationFpScanApSpec != null) {
            z = true;
        } else {
            z = false;
        }
        if (iFpObservedCustomApCh > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (localHotspotInterface.getHardwareAddress() != null) {
        }
        java.lang.String name4 = localHotspotInterface.getName();
        if (localHotspotInterface.getHostAddress() instanceof java.net.Inet6Address) {
            str = com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6;
        } else {
            str = com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV4;
        }
        function3.invoke("Manual hotspot configReadable=" + z + " security=" + security + " channelKnown=" + z2 + " hardwareAddressKnown=" + z4 + " iface=" + name4 + " family=" + str + " mdnsFamilies=" + kotlin.collections.CollectionsKt.joinToString$default(listDistinct2, "+", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ManualHotspotManager$$ExternalSyntheticLambda4
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.network.ManualHotspotManager.start$lambda$20((java.net.InetAddress) obj2);
            }
        }, 30, (java.lang.Object) null));
        if (security == com.shilapi.xcertplay.transport.Iap2WirelessSecurity.NONE) {
        }
        if (iFpObservedCustomApCh == 0) {
            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Could not read the active hotspot channel from Android public APIs; reporting iAP2 channel 0 (auto) instead of configured channel " + this.expectedChannel);
        }
        if (manualApConfiguration != null) {
            band = manualApConfiguration.getBand();
        } else {
            band = null;
        }
        strFpWlanFreqCaption = com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFreqCaption(band);
        java.lang.String str6 = this.expectedSsid;
        java.lang.String str7 = this.passphrase;
        java.lang.String hardwareAddress3 = localHotspotInterface.getHardwareAddress();
        java.lang.String name5 = localHotspotInterface.getName();
        if (inetAddressFpzcplayCustomApIp == null) {
            inetAddressFpzcplayCustomApIp = localHotspotInterface.getHostAddress();
        }
        java.net.InetAddress inetAddress2 = inetAddressFpzcplayCustomApIp;
        i = com.shilapi.xcertplay.network.ManualHotspotManager.WhenMappings.$EnumSwitchMapping$0[this.expectedBand.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str2 = "5 GHz";
            } else {
                if (i == 3) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                if (z3) {
                    str2 = "5 GHz";
                } else {
                    if (num == null) {
                    }
                    if (strFpWlanFreqCaption == null) {
                        strFpWlanFreqCaption = "Auto";
                    }
                }
            }
            return new com.shilapi.xcertplay.network.WirelessHotspotInfo(str6, str7, security, iFpObservedCustomApCh, num, hardwareAddress3, name5, inetAddress2, str2, com.shilapi.xcertplay.network.WirelessHotspotBackend.MANUAL_HOTSPOT, listDistinct2, null, 2048, null);
        }
        strFpWlanFreqCaption = "2.4 GHz";
        str2 = strFpWlanFreqCaption;
        return new com.shilapi.xcertplay.network.WirelessHotspotInfo(str6, str7, security, iFpObservedCustomApCh, num, hardwareAddress3, name5, inetAddress2, str2, com.shilapi.xcertplay.network.WirelessHotspotBackend.MANUAL_HOTSPOT, listDistinct2, null, 2048, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.network.HotspotNetworkSnapshot start$lambda$11(java.util.List list, com.shilapi.xcertplay.network.ManualHotspotManager manualHotspotManager) {
        if (!list.isEmpty() && !kotlin.jvm.internal.Intrinsics.areEqual(list, manualHotspotManager.lastSampleLog)) {
            java.util.List list2 = list;
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = manualHotspotManager.onDiagnostic;
            java.util.Iterator it = list2.iterator();
            while (it.hasNext()) {
                function1.invoke(it.next());
            }
            manualHotspotManager.lastSampleLog = kotlin.collections.CollectionsKt.toList(list2);
        }
        list.clear();
        return manualHotspotManager.interfaces.sample();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean start$lambda$12(com.shilapi.xcertplay.network.ManualHotspotManager manualHotspotManager) {
        return manualHotspotManager.closed || ((java.lang.Boolean) manualHotspotManager.isCancelled.invoke()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit start$lambda$14(com.shilapi.xcertplay.network.ManualHotspotManager manualHotspotManager, long j) {
        synchronized (manualHotspotManager.waitLock) {
            if (!manualHotspotManager.closed && !((java.lang.Boolean) manualHotspotManager.isCancelled.invoke()).booleanValue()) {
                manualHotspotManager.waitLock.wait(j);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit start$lambda$15(java.util.List list, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        list.add(str);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence start$lambda$20(java.net.InetAddress inetAddress) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "address");
        return inetAddress instanceof java.net.Inet6Address ? com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6 : com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV4;
    }

    @Override // com.shilapi.xcertplay.network.WirelessHotspotManager
    public void validateReady() throws com.shilapi.xcertplay.network.WirelessStartupException {
        java.lang.Object obj;
        boolean z;
        com.shilapi.xcertplay.network.HotspotSelection hotspotSelection = this.confirmed;
        if (hotspotSelection == null) {
            throw new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_NOT_READY, "Hotspot network is not ready", null, 4, null);
        }
        if (this.closed || ((java.lang.Boolean) this.isCancelled.invoke()).booleanValue()) {
            throw new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_NOT_READY, "Hotspot interface or address changed before publication", null, 4, null);
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.ManualHotspotManager manualHotspotManager = this;
            java.net.NetworkInterface byName = java.net.NetworkInterface.getByName(hotspotSelection.getName());
            if (byName != null && byName.isUp()) {
                java.util.ArrayList list = java.util.Collections.list(byName.getInetAddresses());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                java.util.ArrayList arrayList = list;
                if (!(arrayList instanceof java.util.Collection) || !arrayList.isEmpty()) {
                    java.util.Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (java.util.Arrays.equals(((java.net.InetAddress) it.next()).getAddress(), hotspotSelection.getAddress().getAddress())) {
                                z = true;
                                break;
                            }
                        }
                    }
                }
                z = false;
                break;
            }
            z = false;
            break;
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(z));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        if (((java.lang.Boolean) obj).booleanValue()) {
            return;
        }
        com.shilapi.xcertplay.network.HotspotSelection hotspotSelectionFpSelectApInterface = com.shilapi.xcertplay.network.ManualHotspotReadinessKt.fpSelectApInterface(this.interfaces.sample(), this.onDiagnostic);
        if (this.closed || ((java.lang.Boolean) this.isCancelled.invoke()).booleanValue() || hotspotSelectionFpSelectApInterface == null || !hotspotSelection.fpSameAddr(hotspotSelectionFpSelectApInterface)) {
            throw new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_NOT_READY, "Hotspot interface or address changed before publication", null, 4, null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
        synchronized (this.waitLock) {
            this.waitLock.notifyAll();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        this.interfaces.close();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpInspectApSpec(com.shilapi.xcertplay.network.ManualHotspotManager.ManualApConfiguration manualApConfiguration) throws kotlin.NoWhenBranchMatchedException, com.shilapi.xcertplay.network.WirelessStartupException {
        com.shilapi.xcertplay.orchestration.ManualHotspotBand manualHotspotBand;
        if (manualApConfiguration == null) {
            return;
        }
        if (this.expectedChannel > 0 && manualApConfiguration.getChannel() > 0 && manualApConfiguration.getChannel() != this.expectedChannel) {
            throw com.shilapi.xcertplay.network.ManualHotspotManagerKt.fpInfoDiffer("Manual hotspot channel " + manualApConfiguration.getChannel() + " does not match configured channel " + this.expectedChannel);
        }
        java.lang.Integer band = manualApConfiguration.getBand();
        if (band != null && band.intValue() == 1) {
            manualHotspotBand = com.shilapi.xcertplay.orchestration.ManualHotspotBand.GHZ_2_4;
        } else {
            manualHotspotBand = (band != null && band.intValue() == 2) ? com.shilapi.xcertplay.orchestration.ManualHotspotBand.GHZ_5 : null;
        }
        if (manualHotspotBand != null && this.expectedBand != com.shilapi.xcertplay.orchestration.ManualHotspotBand.AUTO && manualHotspotBand != this.expectedBand) {
            throw com.shilapi.xcertplay.network.ManualHotspotManagerKt.fpInfoDiffer("Manual hotspot band " + com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFreqCaption(manualApConfiguration.getBand()) + " does not match configured band " + com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFreqCaption(java.lang.Integer.valueOf(this.expectedBand == com.shilapi.xcertplay.orchestration.ManualHotspotBand.GHZ_2_4 ? 1 : 2)));
        }
        if ((manualApConfiguration.getSecurity() == com.shilapi.xcertplay.transport.Iap2WirelessSecurity.NONE) != (this.expectedSecurity == com.shilapi.xcertplay.transport.Iap2WirelessSecurity.NONE)) {
            throw com.shilapi.xcertplay.network.ManualHotspotManagerKt.fpInfoDiffer("Manual hotspot security " + manualApConfiguration.getSecurity() + " does not match configured security " + this.expectedSecurity);
        }
        java.lang.Integer frequencyMHz = manualApConfiguration.getFrequencyMHz();
        if (frequencyMHz != null) {
            int iIntValue = frequencyMHz.intValue();
            int i = com.shilapi.xcertplay.network.ManualHotspotManager.WhenMappings.$EnumSwitchMapping$0[this.expectedBand.ordinal()];
            if (i == 1) {
                if (2400 > iIntValue || iIntValue >= 2501) {
                    throw new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_CONFIGURATION, "Manual hotspot is not running on 2.4 GHz", null, 4, null);
                }
            } else if (i != 2) {
                if (i != 3) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
            } else if (5150 > iIntValue || iIntValue >= 5896) {
                throw new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_CONFIGURATION, "Manual hotspot is not running on 5 GHz", null, 4, null);
            }
        }
    }

    private final java.lang.Integer fpFrequencyFromConnMeta() {
        android.net.wifi.WifiInfo connectionInfo;
        try {
            connectionInfo = this.wifiManager.getConnectionInfo();
        } catch (java.lang.SecurityException unused) {
            connectionInfo = null;
        }
        if (connectionInfo == null || !kotlin.jvm.internal.Intrinsics.areEqual(fpOpUnquote(connectionInfo.getSSID()), this.expectedSsid)) {
            return null;
        }
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(connectionInfo.getFrequency());
        if (numValueOf.intValue() > 0) {
            return numValueOf;
        }
        return null;
    }

    private final java.lang.Integer fpFrequencyFromSweepRes(com.shilapi.xcertplay.network.ManualHotspotManager.LocalHotspotInterface localHotspotInterface) {
        java.lang.Object next;
        java.lang.String hardwareAddress = localHotspotInterface.getHardwareAddress();
        if (hardwareAddress == null) {
            return null;
        }
        try {
            java.util.List<android.net.wifi.ScanResult> scanResults = this.wifiManager.getScanResults();
            kotlin.jvm.internal.Intrinsics.checkNotNull(scanResults);
            java.util.Iterator<T> it = scanResults.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                android.net.wifi.ScanResult scanResult = (android.net.wifi.ScanResult) next;
                if (kotlin.jvm.internal.Intrinsics.areEqual(scanResult.SSID, this.expectedSsid) && kotlin.text.StringsKt.equals(scanResult.BSSID, hardwareAddress, true) && scanResult.frequency > 0) {
                    break;
                }
            }
            android.net.wifi.ScanResult scanResult2 = (android.net.wifi.ScanResult) next;
            if (scanResult2 != null) {
                return java.lang.Integer.valueOf(scanResult2.frequency);
            }
        } catch (java.lang.SecurityException unused) {
        }
        return null;
    }

    private final com.shilapi.xcertplay.network.ManualHotspotManager.ManualApConfiguration fpScanApSpec() {
        com.shilapi.xcertplay.network.ManualHotspotManager.ManualApConfiguration manualApConfigurationFpScanSoftApSpec = fpScanSoftApSpec();
        return manualApConfigurationFpScanSoftApSpec == null ? fpScanLegacyApSpec() : manualApConfigurationFpScanSoftApSpec;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    private final com.shilapi.xcertplay.network.ManualHotspotManager.ManualApConfiguration fpScanSoftApSpec() {
        java.lang.String ssid;
        kotlin.Pair pair;
        if (android.os.Build.VERSION.SDK_INT < 30) {
            return null;
        }
        try {
            java.lang.Object objInvoke = android.net.wifi.WifiManager.class.getMethod("getSoftApConfiguration", null).invoke(this.wifiManager, null);
            android.net.wifi.SoftApConfiguration softApConfiguration = objInvoke instanceof android.net.wifi.SoftApConfiguration ? (android.net.wifi.SoftApConfiguration) objInvoke : null;
            if (softApConfiguration == null || (ssid = softApConfiguration.getSsid()) == null) {
                return null;
            }
            if (android.os.Build.VERSION.SDK_INT >= 36) {
                android.util.SparseIntArray channels = softApConfiguration.getChannels();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(channels, "getChannels(...)");
                if (channels.size() == 0) {
                    pair = null;
                } else {
                    pair = kotlin.TuplesKt.to(java.lang.Integer.valueOf(channels.keyAt(0)), java.lang.Integer.valueOf(channels.valueAt(0)));
                }
            } else {
                java.lang.Object objInvoke2 = android.net.wifi.SoftApConfiguration.class.getMethod("getBand", null).invoke(softApConfiguration, null);
                java.lang.Number number = objInvoke2 instanceof java.lang.Number ? (java.lang.Number) objInvoke2 : null;
                java.lang.Integer numValueOf = number != null ? java.lang.Integer.valueOf(number.intValue()) : null;
                java.lang.Object objInvoke3 = android.net.wifi.SoftApConfiguration.class.getMethod("getChannel", null).invoke(softApConfiguration, null);
                java.lang.Number number2 = objInvoke3 instanceof java.lang.Number ? (java.lang.Number) objInvoke3 : null;
                if (numValueOf == null || number2 == null) {
                    pair = null;
                } else {
                    pair = kotlin.TuplesKt.to(numValueOf, java.lang.Integer.valueOf(number2.intValue()));
                }
            }
            java.lang.Integer num = pair != null ? (java.lang.Integer) pair.getFirst() : null;
            int iIntValue = pair != null ? ((java.lang.Number) pair.getSecond()).intValue() : 0;
            java.lang.Integer num2 = num;
            return new com.shilapi.xcertplay.network.ManualHotspotManager.ManualApConfiguration(ssid, num2, iIntValue, com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanChToFrequencyMhz(iIntValue, num2), fpAtlasSoftApSecurity(softApConfiguration.getSecurityType()));
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    private final com.shilapi.xcertplay.network.ManualHotspotManager.ManualApConfiguration fpScanLegacyApSpec() {
        java.lang.String strFpOpUnquote;
        int i;
        java.lang.Integer numFpLegacyApFreqToSoftApFreq;
        try {
            java.lang.Object objInvoke = android.net.wifi.WifiManager.class.getMethod("getWifiApConfiguration", null).invoke(this.wifiManager, null);
            android.net.wifi.WifiConfiguration wifiConfiguration = objInvoke instanceof android.net.wifi.WifiConfiguration ? (android.net.wifi.WifiConfiguration) objInvoke : null;
            if (wifiConfiguration == null || (strFpOpUnquote = fpOpUnquote(wifiConfiguration.SSID)) == null) {
                return null;
            }
            try {
                i = android.net.wifi.WifiConfiguration.class.getField("apChannel").getInt(wifiConfiguration);
            } catch (java.lang.ReflectiveOperationException unused) {
                i = 0;
            }
            int i2 = i;
            try {
                numFpLegacyApFreqToSoftApFreq = com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpLegacyApFreqToSoftApFreq(java.lang.Integer.valueOf(android.net.wifi.WifiConfiguration.class.getField("apBand").getInt(wifiConfiguration)));
            } catch (java.lang.ReflectiveOperationException unused2) {
                numFpLegacyApFreqToSoftApFreq = null;
            }
            return new com.shilapi.xcertplay.network.ManualHotspotManager.ManualApConfiguration(strFpOpUnquote, numFpLegacyApFreqToSoftApFreq, i2, com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanChToFrequencyMhz(i2, numFpLegacyApFreqToSoftApFreq), fpAtlasWlanSpecSecurity(wifiConfiguration));
        } catch (java.lang.Throwable unused3) {
            return null;
        }
    }

    private final com.shilapi.xcertplay.transport.Iap2WirelessSecurity fpAtlasSoftApSecurity(int i) {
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
        return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA_WPA2;
    }

    private final com.shilapi.xcertplay.transport.Iap2WirelessSecurity fpAtlasWlanSpecSecurity(android.net.wifi.WifiConfiguration wifiConfiguration) {
        java.util.BitSet bitSet = wifiConfiguration.allowedKeyManagement;
        if (bitSet == null) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.NONE;
        }
        boolean z = bitSet.get(0);
        boolean z2 = bitSet.get(4);
        boolean z3 = bitSet.get(8);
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
        return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA_WPA2;
    }

    private final java.lang.String bandLabel(int frequencyMHz) {
        if (2400 <= frequencyMHz && frequencyMHz < 2501) {
            return "2.4 GHz";
        }
        if (5150 <= frequencyMHz && frequencyMHz < 5896) {
            return "5 GHz";
        }
        if (5925 <= frequencyMHz && frequencyMHz < 7126) {
            return "6 GHz";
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

    private final java.lang.String fpToMacAddrString(byte[] bArr) {
        return kotlin.collections.ArraysKt.joinToString$default(bArr, ":", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ManualHotspotManager$$ExternalSyntheticLambda7
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.ManualHotspotManager.toMacAddressString$lambda$26(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence toMacAddressString$lambda$26(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: compiled from: ManualHotspotManager.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/network/ManualHotspotManager$ManualApConfiguration;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "band", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "channel", "frequencyMHz", "security", "Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/Integer;Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;)V", "getSsid", "()Ljava/lang/String;", "getBand", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getChannel", "()I", "getFrequencyMHz", "getSecurity", "()Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ManualApConfiguration {
        private final java.lang.Integer band;
        private final int channel;
        private final java.lang.Integer frequencyMHz;
        private final com.shilapi.xcertplay.transport.Iap2WirelessSecurity security;
        private final java.lang.String ssid;

        public ManualApConfiguration(java.lang.String str, java.lang.Integer num, int i, java.lang.Integer num2, com.shilapi.xcertplay.transport.Iap2WirelessSecurity iap2WirelessSecurity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2WirelessSecurity, "security");
            this.ssid = str;
            this.band = num;
            this.channel = i;
            this.frequencyMHz = num2;
            this.security = iap2WirelessSecurity;
        }

        public final java.lang.String getSsid() {
            return this.ssid;
        }

        public final java.lang.Integer getBand() {
            return this.band;
        }

        public final int getChannel() {
            return this.channel;
        }

        /* JADX INFO: renamed from: fpFetchFrequencyMHz, reason: from getter */
        public final java.lang.Integer getFrequencyMHz() {
            return this.frequencyMHz;
        }

        /* JADX INFO: renamed from: fpFetchSecurity, reason: from getter */
        public final com.shilapi.xcertplay.transport.Iap2WirelessSecurity getSecurity() {
            return this.security;
        }
    }

    /* JADX INFO: compiled from: ManualHotspotManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/network/ManualHotspotManager$LocalHotspotInterface;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hostAddress", "Ljava/net/InetAddress;", "hardwareAddress", "<init>", "(Ljava/lang/String;Ljava/net/InetAddress;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getHostAddress", "()Ljava/net/InetAddress;", "getHardwareAddress", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class LocalHotspotInterface {
        private final java.lang.String hardwareAddress;
        private final java.net.InetAddress hostAddress;
        private final java.lang.String name;

        public LocalHotspotInterface(java.lang.String str, java.net.InetAddress inetAddress, java.lang.String str2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "hostAddress");
            this.name = str;
            this.hostAddress = inetAddress;
            this.hardwareAddress = str2;
        }

        public final java.lang.String getName() {
            return this.name;
        }

        public final java.net.InetAddress getHostAddress() {
            return this.hostAddress;
        }

        public final java.lang.String getHardwareAddress() {
            return this.hardwareAddress;
        }
    }

    /* JADX INFO: compiled from: ManualHotspotManager.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/network/ManualHotspotManager$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "FIVE_GHZ_SUFFIXES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isFiveGhzCompanion", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "apSsid", "expectedSsid", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean fpVerifyFiveGhzCompanion(java.lang.String str, java.lang.String str2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "apSsid");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "expectedSsid");
            if (str.length() <= 0) {
                return false;
            }
            java.util.List list = com.shilapi.xcertplay.network.ManualHotspotManager.FIVE_GHZ_SUFFIXES;
            if ((list instanceof java.util.Collection) && list.isEmpty()) {
                return false;
            }
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                if (kotlin.text.StringsKt.equals(str2, str + ((java.lang.String) it.next()), true)) {
                    return true;
                }
            }
            return false;
        }
    }
}
