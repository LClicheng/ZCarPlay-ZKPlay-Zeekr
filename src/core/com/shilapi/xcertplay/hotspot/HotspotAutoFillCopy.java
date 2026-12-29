package com.shilapi.xcertplay.hotspot;

/* JADX INFO: compiled from: HotspotAutoFillCopy.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u001a\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\tJ\u0016\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\t¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/hotspot/HotspotAutoFillCopy;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "lang", "Lcom/shilapi/xcertplay/hotspot/HotspotAutoFillCopy$Lang;", "locale", "Ljava/util/Locale;", "openZeekrCastHotspotButton", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "autoFillEntryButton", "iapConnectingStatus", "iapAwaitingApprovalStatus", "iapSessionBusyStatus", "iapUnsupportedStatus", "iapDeclinedStatus", "iapPhoneNotOnWifiStatus", "iapNoIphoneStatus", "iapTimeoutOrFailedStatus", "detail", "importedToast", "ssid", "Lang", "Panel", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotAutoFillCopy {
    public static final com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy INSTANCE = new com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy();

    /* JADX INFO: compiled from: HotspotAutoFillCopy.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/hotspot/HotspotAutoFillCopy$Lang;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "ZH_CN", "ZH_TW", "EN", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum Lang {
        ZH_CN,
        ZH_TW,
        EN;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Lang> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: HotspotAutoFillCopy.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Lang.values().length];
            try {
                iArr[com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Lang.ZH_CN.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Lang.ZH_TW.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Lang.EN.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private HotspotAutoFillCopy() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Lang lang(java.util.Locale locale) {
        java.lang.String language = locale.getLanguage();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        java.util.Locale locale2 = java.util.Locale.ROOT;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
        java.lang.String lowerCase = language.toLowerCase(locale2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        java.lang.String country = locale.getCountry();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
        java.util.Locale locale3 = java.util.Locale.ROOT;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale3, "ROOT");
        java.lang.String upperCase = country.toUpperCase(locale3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        java.lang.String script = locale.getScript();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(script, "getScript(...)");
        java.util.Locale locale4 = java.util.Locale.ROOT;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale4, "ROOT");
        java.lang.String lowerCase2 = script.toLowerCase(locale4);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (kotlin.jvm.internal.Intrinsics.areEqual(lowerCase, com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE)) {
            return (kotlin.jvm.internal.Intrinsics.areEqual(lowerCase2, "hant") || kotlin.collections.SetsKt.setOf(new java.lang.String[]{"TW", "HK", "MO"}).contains(upperCase)) ? com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Lang.ZH_TW : com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Lang.ZH_CN;
        }
        return com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Lang.EN;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String fpEnterZeekrMirrorApCtrl(java.util.Locale locale) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locale, "locale");
        int i = com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.WhenMappings.$EnumSwitchMapping$0[lang(locale).ordinal()];
        if (i == 1) {
            return "打开车机投屏热点页（开启热点 / 扫码连接）";
        }
        if (i == 2) {
            return "開啟車機投屏熱點頁（開啟熱點 / 掃碼連線）";
        }
        if (i != 3) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return "Open Car Casting Hotspot (Turn On & Scan QR)";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String fpSmartFillEntryCtrl(java.util.Locale locale) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locale, "locale");
        int i = com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.WhenMappings.$EnumSwitchMapping$0[lang(locale).ordinal()];
        if (i == 1) {
            return "免手输自动获取热点";
        }
        if (i == 2) {
            return "免手輸自動取得熱點";
        }
        if (i != 3) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return "Auto-Fill Hotspot";
    }

    /* JADX INFO: compiled from: HotspotAutoFillCopy.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b/\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0018\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u001a\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\u001c\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011R\u0011\u0010\u001e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0011R\u0011\u0010 \u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0011R\u0011\u0010\"\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0011R\u0011\u0010$\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0011R\u0011\u0010&\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0011R\u0011\u0010(\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0011R\u0011\u0010*\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0011R\u0011\u0010,\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0011R\u0011\u0010.\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0011R\u0011\u00100\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0011R\u0011\u00102\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0011R\u0011\u00104\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0011R\u0011\u00106\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0011R\u0011\u00108\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0011¨\u0006:"}, d2 = {"Lcom/shilapi/xcertplay/hotspot/HotspotAutoFillCopy$Panel;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "locale", "Ljava/util/Locale;", "castInstalled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/util/Locale;Z)V", "language", "Lcom/shilapi/xcertplay/hotspot/HotspotAutoFillCopy$Lang;", "text", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cn", "tw", com.shilapi.xcertplay.AppLocale.ENGLISH, "title", "getTitle", "()Ljava/lang/String;", "shortTitle", "getShortTitle", "first", "getFirst", "connectHint", "getConnectHint", "briefConnect", "getBriefConnect", "open", "getOpen", "shortOpen", "getShortOpen", "methodA", "getMethodA", "methodB", "getMethodB", "bluetooth", "getBluetooth", "bluetoothHint", "getBluetoothHint", "briefBluetooth", "getBriefBluetooth", "sync", "getSync", "shortSync", "getShortSync", "syncing", "getSyncing", "scan", "getScan", "address", "getAddress", "scanHint", "getScanHint", "waiting", "getWaiting", "unavailable", "getUnavailable", "useUrl", "getUseUrl", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Panel {
        private final java.lang.String address;
        private final java.lang.String bluetooth;
        private final java.lang.String bluetoothHint;
        private final java.lang.String briefBluetooth;
        private final java.lang.String briefConnect;
        private final boolean castInstalled;
        private final java.lang.String connectHint;
        private final java.lang.String first;
        private final com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Lang language;
        private final java.lang.String methodA;
        private final java.lang.String methodB;
        private final java.lang.String open;
        private final java.lang.String scan;
        private final java.lang.String scanHint;
        private final java.lang.String shortOpen;
        private final java.lang.String shortSync;
        private final java.lang.String shortTitle;
        private final java.lang.String sync;
        private final java.lang.String syncing;
        private final java.lang.String title;
        private final java.lang.String unavailable;
        private final java.lang.String useUrl;
        private final java.lang.String waiting;

        /* JADX INFO: compiled from: HotspotAutoFillCopy.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Lang.values().length];
                try {
                    iArr[com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Lang.ZH_CN.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Lang.ZH_TW.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Lang.EN.ordinal()] = 3;
                } catch (java.lang.NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public Panel(java.util.Locale locale, boolean z) throws kotlin.NoWhenBranchMatchedException {
            java.lang.String strText;
            java.lang.String strText2;
            java.lang.String strText3;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locale, "locale");
            this.castInstalled = z;
            this.language = com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.INSTANCE.lang(locale);
            this.title = text("自动获取并填入车机热点", "自動取得並填入車機熱點", "Auto-Fill Car Hotspot");
            this.shortTitle = text("自动获取热点", "自動取得熱點", "Auto-Fill Hotspot");
            this.first = text("先连接车机热点", "先連接車機熱點", "Join the hotspot");
            if (z) {
                strText = text("用 iPhone 扫描车机投屏页的二维码。\n连上热点后返回这里，选择方式 A 或 B。", "用 iPhone 掃描車機投影頁的 QR Code。\n連上熱點後回到這裡，選擇方式 A 或 B。", "Scan the QR code on the car casting page with your iPhone. Once connected, return here and choose A or B.");
            } else {
                strText = text("开启车机热点，让 iPhone 连接后返回这里，选择方式 A 或 B。", "開啟車機熱點，讓 iPhone 連上後回到這裡，選擇方式 A 或 B。", "Turn on the car hotspot, join it on your iPhone, then return here and choose A or B.");
            }
            this.connectHint = strText;
            if (z) {
                strText2 = text("用 iPhone 扫投屏页的码，连上热点后返回。", "用 iPhone 掃描投影頁的 QR Code，連上熱點後返回。", "Scan the casting QR code on your iPhone, then come back.");
            } else {
                strText2 = text("用 iPhone 连上车机热点后返回。", "用 iPhone 連上車機熱點後返回。", "Join the hotspot on your iPhone, then return.");
            }
            this.briefConnect = strText2;
            if (z) {
                strText3 = text("打开车机投屏热点页", "開啟車機投影熱點頁", "Open Car Casting Hotspot");
            } else {
                strText3 = text("打开车机热点设置", "開啟車機熱點設定", "Open Car Hotspot Settings");
            }
            this.open = strText3;
            this.shortOpen = text("打开热点页", "開啟熱點頁", "Hotspot");
            this.methodA = text("方式 A", "方式 A", "A");
            this.methodB = text("方式 B", "方式 B", "B");
            this.bluetooth = text("蓝牙同步", "藍牙同步", "Bluetooth");
            this.bluetoothHint = text("点击同步，在已配对的 iPhone 上点「允许」。\n车机会自动填入 Wi-Fi 名称和密码。", "點選同步，在已配對的 iPhone 上點「允許」。\n車機會自動填入 Wi-Fi 名稱和密碼。", "Tap Sync, then allow Wi-Fi sharing on your paired iPhone to fill in the network name and password.");
            this.briefBluetooth = text("在已配对的 iPhone 上允许共享 Wi-Fi。", "在已配對的 iPhone 上允許分享 Wi-Fi。", "Allow Wi-Fi sharing on your paired iPhone.");
            this.sync = text("从 iPhone 同步当前 Wi-Fi", "從 iPhone 同步目前的 Wi-Fi", "Sync Wi-Fi from iPhone");
            this.shortSync = text("同步 Wi-Fi", "同步 Wi-Fi", "Sync Wi-Fi");
            this.syncing = text("同步中…", "同步中…", "Syncing…");
            this.scan = text("手机扫码", "手機掃碼", "Scan QR");
            this.address = text("查看网址", "查看網址", "View URL");
            this.scanHint = text("用 iPhone 扫此码，再按提示拍摄投屏二维码。", "用 iPhone 掃描此碼，再依指示拍攝投影 QR Code。", "Scan with your iPhone, then follow the instructions to photograph the casting QR code.");
            this.waiting = text("开启车机热点后，二维码会自动显示。", "開啟車機熱點後，QR Code 會自動顯示。", "Turn on the car hotspot to display the QR code.");
            this.unavailable = text("扫码服务暂时不可用，请重新打开此窗口。", "掃碼服務暫時無法使用，請重新開啟此視窗。", "Reopen this window to retry the QR service.");
            this.useUrl = text("二维码生成失败，请点「查看网址」。", "QR Code 產生失敗，請點「查看網址」。", "Unable to create the QR code. Tap View URL.");
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final java.lang.String text(java.lang.String cn, java.lang.String tw, java.lang.String en) throws kotlin.NoWhenBranchMatchedException {
            int i = com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Panel.WhenMappings.$EnumSwitchMapping$0[this.language.ordinal()];
            if (i == 1) {
                return cn;
            }
            if (i == 2) {
                return tw;
            }
            if (i == 3) {
                return en;
            }
            throw new kotlin.NoWhenBranchMatchedException();
        }

        public final java.lang.String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: fpFetchShortHeading, reason: from getter */
        public final java.lang.String getShortTitle() {
            return this.shortTitle;
        }

        public final java.lang.String getFirst() {
            return this.first;
        }

        /* JADX INFO: renamed from: fpFetchAttachHint, reason: from getter */
        public final java.lang.String getConnectHint() {
            return this.connectHint;
        }

        /* JADX INFO: renamed from: fpFetchBriefAttach, reason: from getter */
        public final java.lang.String getBriefConnect() {
            return this.briefConnect;
        }

        /* JADX INFO: renamed from: fpFetchEnter, reason: from getter */
        public final java.lang.String getOpen() {
            return this.open;
        }

        /* JADX INFO: renamed from: fpFetchShortEnter, reason: from getter */
        public final java.lang.String getShortOpen() {
            return this.shortOpen;
        }

        /* JADX INFO: renamed from: fpFetchMethodA, reason: from getter */
        public final java.lang.String getMethodA() {
            return this.methodA;
        }

        /* JADX INFO: renamed from: fpFetchMethodB, reason: from getter */
        public final java.lang.String getMethodB() {
            return this.methodB;
        }

        /* JADX INFO: renamed from: fpFetchBt, reason: from getter */
        public final java.lang.String getBluetooth() {
            return this.bluetooth;
        }

        /* JADX INFO: renamed from: fpFetchBtHint, reason: from getter */
        public final java.lang.String getBluetoothHint() {
            return this.bluetoothHint;
        }

        /* JADX INFO: renamed from: fpFetchBriefBt, reason: from getter */
        public final java.lang.String getBriefBluetooth() {
            return this.briefBluetooth;
        }

        /* JADX INFO: renamed from: fpFetchReconcile, reason: from getter */
        public final java.lang.String getSync() {
            return this.sync;
        }

        /* JADX INFO: renamed from: fpFetchShortReconcile, reason: from getter */
        public final java.lang.String getShortSync() {
            return this.shortSync;
        }

        /* JADX INFO: renamed from: fpFetchSyncing, reason: from getter */
        public final java.lang.String getSyncing() {
            return this.syncing;
        }

        /* JADX INFO: renamed from: fpFetchSweep, reason: from getter */
        public final java.lang.String getScan() {
            return this.scan;
        }

        public final java.lang.String getAddress() {
            return this.address;
        }

        /* JADX INFO: renamed from: fpFetchSweepHint, reason: from getter */
        public final java.lang.String getScanHint() {
            return this.scanHint;
        }

        /* JADX INFO: renamed from: fpFetchWaiting, reason: from getter */
        public final java.lang.String getWaiting() {
            return this.waiting;
        }

        /* JADX INFO: renamed from: fpFetchUnavailable, reason: from getter */
        public final java.lang.String getUnavailable() {
            return this.unavailable;
        }

        /* JADX INFO: renamed from: fpFetchUseUri, reason: from getter */
        public final java.lang.String getUseUrl() {
            return this.useUrl;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String fpIapConnectingState(java.util.Locale locale) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locale, "locale");
        int i = com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.WhenMappings.$EnumSwitchMapping$0[lang(locale).ordinal()];
        if (i == 1) {
            return "正在通过蓝牙连接已配对的 iPhone…";
        }
        if (i == 2) {
            return "正在透過藍牙連線已配對的 iPhone…";
        }
        if (i != 3) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return "Connecting to paired iPhone over Bluetooth…";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String fpIapAwaitingApprovalState(java.util.Locale locale) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locale, "locale");
        int i = com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.WhenMappings.$EnumSwitchMapping$0[lang(locale).ordinal()];
        if (i == 1) {
            return "已发送请求！请在 iPhone 弹出的系统提示中点击「允许」共享当前 Wi-Fi…";
        }
        if (i == 2) {
            return "已傳送請求！請在 iPhone 彈出的系統提示中點擊「允許」共享目前 Wi-Fi…";
        }
        if (i != 3) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return "Request sent! Tap 'Allow' on your iPhone prompt to share the connected Wi-Fi…";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String fpIapSessBusyState(java.util.Locale locale) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locale, "locale");
        int i = com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.WhenMappings.$EnumSwitchMapping$0[lang(locale).ordinal()];
        if (i == 1) {
            return "当前已有无线/有线会话正在运行，请先断开或直接使用方式 B。";
        }
        if (i == 2) {
            return "目前已有連線工作階段正在執行，請先中斷或直接使用方式 B。";
        }
        if (i != 3) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return "A CarPlay session is active. Disconnect first or use the QR code in Method B.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String fpIapUnsupportedState(java.util.Locale locale) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locale, "locale");
        int i = com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.WhenMappings.$EnumSwitchMapping$0[lang(locale).ordinal()];
        if (i == 1) {
            return "当前认证证书或 iOS 蓝牙通道未开放 0x5700 Wi-Fi 共享权限，请使用方式 B。";
        }
        if (i == 2) {
            return "目前認證憑證或 iOS 藍牙通道未開放 0x5700 Wi-Fi 共享權限，請使用方式 B。";
        }
        if (i != 3) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return "Current certificate or iOS Bluetooth link does not allow 0x5700 Wi-Fi sharing. Use Method B instead.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String fpIapDeclinedState(java.util.Locale locale) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locale, "locale");
        int i = com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.WhenMappings.$EnumSwitchMapping$0[lang(locale).ordinal()];
        if (i == 1) {
            return "iPhone 端未允许共享 Wi-Fi 信息，可重试或使用方式 B。";
        }
        if (i == 2) {
            return "iPhone 端未允許共享 Wi-Fi 資訊，可重試或使用方式 B。";
        }
        if (i != 3) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return "Wi-Fi sharing was declined on iPhone. Retry or use Method B.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String fpIapHandsetNotOnWlanState(java.util.Locale locale) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locale, "locale");
        int i = com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.WhenMappings.$EnumSwitchMapping$0[lang(locale).ordinal()];
        if (i == 1) {
            return "iPhone 当前尚未连上车机热点，请先在 iPhone 上连接车机热点。";
        }
        if (i == 2) {
            return "iPhone 目前尚未連上車機熱點，請先在 iPhone 上連接車機熱點。";
        }
        if (i != 3) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return "Your iPhone is not connected to a Wi-Fi hotspot yet. Complete Step 1 first.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String fpIapNoHandsetState(java.util.Locale locale) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locale, "locale");
        int i = com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.WhenMappings.$EnumSwitchMapping$0[lang(locale).ordinal()];
        if (i == 1) {
            return "未找到已配对的 iPhone，请确认车机蓝牙已开启并与 iPhone 配对，或直接使用方式 B。";
        }
        if (i == 2) {
            return "找不到已配對的 iPhone，請確認車機藍牙已開啟並與 iPhone 配對，或直接使用方式 B。";
        }
        if (i != 3) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return "No paired iPhone found over Bluetooth. Pair Bluetooth first or use Method B.";
    }

    public static /* synthetic */ java.lang.String iapTimeoutOrFailedStatus$default(com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy hotspotAutoFillCopy, java.util.Locale locale, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return hotspotAutoFillCopy.fpIapDeadlineOrFailedState(locale, str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String fpIapDeadlineOrFailedState(java.util.Locale locale, java.lang.String str) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locale, "locale");
        int i = com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.WhenMappings.$EnumSwitchMapping$0[lang(locale).ordinal()];
        java.lang.String str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        java.lang.String str3 = null;
        if (i == 1) {
            if (str != null) {
                if (kotlin.text.StringsKt.isBlank(str)) {
                    str = null;
                }
                if (str != null) {
                    str3 = "（" + str + "）";
                }
            }
            if (str3 != null) {
                str2 = str3;
            }
            return "未收到 iPhone 的 Wi-Fi 信息" + str2 + "，请使用方式 B。";
        }
        if (i == 2) {
            if (str != null) {
                if (kotlin.text.StringsKt.isBlank(str)) {
                    str = null;
                }
                if (str != null) {
                    str3 = "（" + str + "）";
                }
            }
            if (str3 != null) {
                str2 = str3;
            }
            return "未收到 iPhone 的 Wi-Fi 資訊" + str2 + "，請使用方式 B。";
        }
        if (i != 3) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        if (str != null) {
            if (kotlin.text.StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                str3 = " (" + str + ")";
            }
        }
        if (str3 != null) {
            str2 = str3;
        }
        return "Did not receive Wi-Fi details from iPhone" + str2 + ". Use Method B.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String fpImportedHint(java.util.Locale locale, java.lang.String str) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locale, "locale");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
        int i = com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.WhenMappings.$EnumSwitchMapping$0[lang(locale).ordinal()];
        if (i == 1) {
            return "已自动填入并保存车机热点：" + str;
        }
        if (i == 2) {
            return "已自動填入並儲存車機熱點：" + str;
        }
        if (i != 3) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return "Auto-filled and saved car hotspot: " + str;
    }
}
