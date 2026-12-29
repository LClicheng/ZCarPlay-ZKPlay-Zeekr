package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WifiScanPause.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0011\u001a\u00020\u0007J\u0006\u0010\u0012\u001a\u00020\u0007R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \r*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiScanPause;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "control", "Lcom/shilapi/xcertplay/network/WifiScanPauseControl;", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lcom/shilapi/xcertplay/network/WifiScanPauseControl;)V", "app", "kotlin.jvm.PlatformType", "owner", "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.network.WifiScanPauseMain.PAUSE, "close", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WifiScanPause {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.network.WifiScanPause.Companion INSTANCE = new com.shilapi.xcertplay.network.WifiScanPause.Companion(null);
    public static final java.lang.String HEADER = "DIPLAY_WIFI_SCAN_V1";
    public static final int HELPER_TIMEOUT_MS = 15000;
    public static final java.lang.String TAG = "DiPlayWifiScan";
    private final android.content.Context app;
    private volatile boolean closed;
    private final com.shilapi.xcertplay.network.WifiScanPauseControl control;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> log;
    private final java.lang.Object owner;

    /* JADX WARN: Multi-variable type inference failed */
    public WifiScanPause(android.content.Context context, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, com.shilapi.xcertplay.network.WifiScanPauseControl wifiScanPauseControl) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "log");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wifiScanPauseControl, "control");
        this.log = function1;
        this.control = wifiScanPauseControl;
        this.app = context.getApplicationContext();
        this.owner = new java.lang.Object();
    }

    public /* synthetic */ WifiScanPause(android.content.Context context, kotlin.jvm.functions.Function1 function1, com.shilapi.xcertplay.network.ProcessWifiScanPause processWifiScanPause, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function1, (i & 4) != 0 ? com.shilapi.xcertplay.network.ProcessWifiScanPause.INSTANCE : processWifiScanPause);
    }

    public final synchronized void pause() {
        if (this.closed) {
            return;
        }
        com.shilapi.xcertplay.network.WifiScanPauseControl wifiScanPauseControl = this.control;
        android.content.Context context = this.app;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "app");
        wifiScanPauseControl.acquire(context, this.owner, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.WifiScanPause$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.WifiScanPause.pause$lambda$0(this.f$0));
            }
        }, this.log);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pause$lambda$0(com.shilapi.xcertplay.network.WifiScanPause wifiScanPause) {
        return !wifiScanPause.closed;
    }

    public final synchronized void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        com.shilapi.xcertplay.network.WifiScanPauseControl wifiScanPauseControl = this.control;
        android.content.Context context = this.app;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "app");
        wifiScanPauseControl.release(context, this.owner, this.log);
    }

    /* JADX INFO: compiled from: WifiScanPause.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\nJ\u0010\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0018\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiScanPause$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "HEADER", "HELPER_TIMEOUT_MS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "eligible", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "backend", "Lcom/shilapi/xcertplay/network/WirelessHotspotBackend;", "sdk", "restoreIfNeeded", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "command", "apk", "enabled", "parse", "Lcom/shilapi/xcertplay/network/WifiScanSwitchResult;", "output", "unanswered", "access", "Lcom/shilapi/xcertplay/adb/LocalAdb$Access;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: WifiScanPause.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[com.shilapi.xcertplay.adb.LocalAdb.Access.values().length];
                try {
                    iArr[com.shilapi.xcertplay.adb.LocalAdb.Access.NOT_APPROVED.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[com.shilapi.xcertplay.adb.LocalAdb.Access.UNREACHABLE.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.shilapi.xcertplay.adb.LocalAdb.Access.UNSUPPORTED.ordinal()] = 3;
                } catch (java.lang.NoSuchFieldError unused3) {
                }
                try {
                    iArr[com.shilapi.xcertplay.adb.LocalAdb.Access.READY.ordinal()] = 4;
                } catch (java.lang.NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ boolean eligible$default(com.shilapi.xcertplay.network.WifiScanPause.Companion companion, com.shilapi.xcertplay.network.WirelessHotspotBackend wirelessHotspotBackend, int i, int i2, java.lang.Object obj) {
            if ((i2 & 2) != 0) {
                i = android.os.Build.VERSION.SDK_INT;
            }
            return companion.fpOpEligible(wirelessHotspotBackend, i);
        }

        public final boolean fpOpEligible(com.shilapi.xcertplay.network.WirelessHotspotBackend wirelessHotspotBackend, int i) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wirelessHotspotBackend, "backend");
            return wirelessHotspotBackend == com.shilapi.xcertplay.network.WirelessHotspotBackend.WIFI_P2P && i >= 25;
        }

        public final void fpRecoverIfNeeded(android.content.Context context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            com.shilapi.xcertplay.network.ProcessWifiScanPause processWifiScanPause = com.shilapi.xcertplay.network.ProcessWifiScanPause.INSTANCE;
            android.content.Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            processWifiScanPause.recover(applicationContext);
        }

        public final java.lang.String command(java.lang.String apk, boolean enabled) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apk, "apk");
            java.lang.String str = "'" + kotlin.text.StringsKt.replace$default(apk, "'", "'\"'\"'", false, 4, (java.lang.Object) null) + "'";
            java.lang.String str2 = enabled ? com.shilapi.xcertplay.network.WifiScanPauseMain.RESTORE : com.shilapi.xcertplay.network.WifiScanPauseMain.PAUSE;
            return "CLASSPATH=" + str + " app_process /system/bin " + com.shilapi.xcertplay.network.WifiScanPauseMain.class.getName() + " " + str2;
        }

        public final com.shilapi.xcertplay.network.WifiScanSwitchResult parse(java.lang.String output) {
            kotlin.sequences.Sequence sequenceLineSequence;
            kotlin.sequences.Sequence map;
            if (output != null && (sequenceLineSequence = kotlin.text.StringsKt.lineSequence(output)) != null && (map = kotlin.sequences.SequencesKt.map(sequenceLineSequence, com.shilapi.xcertplay.network.WifiScanPause$Companion$parse$line$1.INSTANCE)) != null) {
                java.lang.Object obj = null;
                java.lang.Object obj2 = null;
                for (java.lang.Object obj3 : map) {
                    if (kotlin.text.StringsKt.startsWith$default((java.lang.String) obj3, "DIPLAY_WIFI_SCAN_V1|", false, 2, (java.lang.Object) null)) {
                        obj2 = obj3;
                    }
                }
                java.lang.String str = (java.lang.String) obj2;
                if (str != null) {
                    for (java.lang.Object obj4 : com.shilapi.xcertplay.network.WifiScanSwitchResult.getEntries()) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.network.WifiScanSwitchResult) obj4).name(), kotlin.text.StringsKt.removePrefix(str, "DIPLAY_WIFI_SCAN_V1|"))) {
                            obj = obj4;
                            break;
                        }
                    }
                    com.shilapi.xcertplay.network.WifiScanSwitchResult wifiScanSwitchResult = (com.shilapi.xcertplay.network.WifiScanSwitchResult) obj;
                    return wifiScanSwitchResult == null ? com.shilapi.xcertplay.network.WifiScanSwitchResult.UNKNOWN : wifiScanSwitchResult;
                }
            }
            return com.shilapi.xcertplay.network.WifiScanSwitchResult.UNKNOWN;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final com.shilapi.xcertplay.network.WifiScanSwitchResult fpOpUnanswered(com.shilapi.xcertplay.adb.LocalAdb.Access access) throws kotlin.NoWhenBranchMatchedException {
            int i = access == null ? -1 : com.shilapi.xcertplay.network.WifiScanPause.Companion.WhenMappings.$EnumSwitchMapping$0[access.ordinal()];
            if (i != -1) {
                if (i == 1) {
                    return com.shilapi.xcertplay.network.WifiScanSwitchResult.ADB_NOT_APPROVED;
                }
                if (i == 2) {
                    return com.shilapi.xcertplay.network.WifiScanSwitchResult.ADB_OFF;
                }
                if (i == 3) {
                    return com.shilapi.xcertplay.network.WifiScanSwitchResult.ADB_PAIRING_ONLY;
                }
                if (i != 4) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
            }
            return com.shilapi.xcertplay.network.WifiScanSwitchResult.UNKNOWN;
        }
    }
}
