package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarHotspotConfigWrite.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002,-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007JN\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013J]\u0010\u0016\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00132\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0000¢\u0006\u0002\b\u001aJ,\u0010\u001b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0002J\u0017\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0002\b\u001eJ\u001d\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b J\u001f\u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u00182\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b#JB\u0010$\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0002J]\u0010%\u001a\u00020\t2\"\u0010&\u001a\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0006\u0012\u0004\u0018\u00010\u00140'2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u00072\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0000¢\u0006\u0002\b+¨\u0006."}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotConfigWrite;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "supported", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sdk", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "write", "Lcom/shilapi/xcertplay/network/CarHotspotConfigWrite$WriteOutcome;", "context", "Landroid/content/Context;", "credentials", "Lcom/shilapi/xcertplay/network/HotspotCredentials;", "deadline", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isCancelled", "Lkotlin/Function0;", "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "writeApp", "newConfig", "Landroid/net/wifi/WifiConfiguration;", "readBack", "writeApp$shared", "writeWithApp", "isSecured", "config", "isSecured$shared", "applyTo", "applyTo$shared", "matches", "saved", "matches$shared", "writeWithAdb", "writeAdb", "shell", "Lkotlin/Function3;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "apk", "timeoutMillis", "writeAdb$shared", "Result", "WriteOutcome", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarHotspotConfigWrite {
    public static final com.shilapi.xcertplay.network.CarHotspotConfigWrite INSTANCE = new com.shilapi.xcertplay.network.CarHotspotConfigWrite();

    /* JADX INFO: compiled from: CarHotspotConfigWrite.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.values().length];
            try {
                iArr[com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean write$lambda$0() {
        return false;
    }

    public final boolean supported(int sdk) {
        return sdk == 25 || sdk >= 30;
    }

    /* JADX INFO: compiled from: CarHotspotConfigWrite.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotConfigWrite$Result;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "diagnostic", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDiagnostic", "()Ljava/lang/String;", "WRITTEN", "SKIPPED", "UNSUPPORTED_SDK", "ADB_UNAVAILABLE", "FAILED", "OPEN_REJECTED", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Result {
        WRITTEN("car hotspot configuration written"),
        SKIPPED("car hotspot configuration write skipped"),
        UNSUPPORTED_SDK("this Android version does not allow writing the car hotspot configuration"),
        ADB_UNAVAILABLE("ADB access is missing for the car hotspot configuration write"),
        FAILED("the car hotspot configuration write failed"),
        OPEN_REJECTED("an open hotspot does not overwrite the car's password");

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());
        private final java.lang.String diagnostic;

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result> getEntries() {
            return $ENTRIES;
        }

        Result(java.lang.String str) {
            this.diagnostic = str;
        }

        public final java.lang.String getDiagnostic() {
            return this.diagnostic;
        }
    }

    private CarHotspotConfigWrite() {
    }

    /* JADX INFO: compiled from: CarHotspotConfigWrite.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotConfigWrite$WriteOutcome;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "result", "Lcom/shilapi/xcertplay/network/CarHotspotConfigWrite$Result;", "ssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/network/CarHotspotConfigWrite$Result;Ljava/lang/String;)V", "getResult", "()Lcom/shilapi/xcertplay/network/CarHotspotConfigWrite$Result;", "getSsid", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class WriteOutcome {
        private final com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result result;
        private final java.lang.String ssid;

        public static /* synthetic */ com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome copy$default(com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome writeOutcome, com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result result, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                result = writeOutcome.result;
            }
            if ((i & 2) != 0) {
                str = writeOutcome.ssid;
            }
            return writeOutcome.copy(result, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getSsid() {
            return this.ssid;
        }

        public final com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome copy(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result result, java.lang.String ssid) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(result, "result");
            return new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(result, ssid);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome)) {
                return false;
            }
            com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome writeOutcome = (com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome) other;
            return this.result == writeOutcome.result && kotlin.jvm.internal.Intrinsics.areEqual(this.ssid, writeOutcome.ssid);
        }

        public int hashCode() {
            int iHashCode = this.result.hashCode() * 31;
            java.lang.String str = this.ssid;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public java.lang.String toString() {
            return "WriteOutcome(result=" + this.result + ", ssid=" + this.ssid + ")";
        }

        public WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result result, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
            this.ssid = str;
        }

        public /* synthetic */ WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result result, java.lang.String str, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(result, (i & 2) != 0 ? null : str);
        }

        public final com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result getResult() {
            return this.result;
        }

        public final java.lang.String getSsid() {
            return this.ssid;
        }
    }

    public static /* synthetic */ boolean supported$default(com.shilapi.xcertplay.network.CarHotspotConfigWrite carHotspotConfigWrite, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = android.os.Build.VERSION.SDK_INT;
        }
        return carHotspotConfigWrite.supported(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome write$default(com.shilapi.xcertplay.network.CarHotspotConfigWrite carHotspotConfigWrite, android.content.Context context, com.shilapi.xcertplay.network.HotspotCredentials hotspotCredentials, long j, kotlin.jvm.functions.Function0 function0, int i, kotlin.jvm.functions.Function1 function1, int i2, java.lang.Object obj) {
        if ((i2 & 4) != 0) {
            j = Long.MAX_VALUE;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            function0 = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotConfigWrite$$ExternalSyntheticLambda1
                public final java.lang.Object invoke() {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.CarHotspotConfigWrite.write$lambda$0());
                }
            };
        }
        return carHotspotConfigWrite.write(context, hotspotCredentials, j2, function0, (i2 & 16) != 0 ? android.os.Build.VERSION.SDK_INT : i, function1);
    }

    public final com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome write(android.content.Context context, com.shilapi.xcertplay.network.HotspotCredentials credentials, long deadline, kotlin.jvm.functions.Function0<java.lang.Boolean> isCancelled, int sdk, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(credentials, "credentials");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        int i = 2;
        java.lang.String str = null;
        if (!supported(sdk)) {
            log.invoke("car hotspot config: unsupported Android " + sdk);
            return new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.UNSUPPORTED_SDK, str, i, str);
        }
        if (credentials.fpFetchSecurity() != com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN && credentials.fpFetchSecurity() != com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2) {
            log.invoke("car hotspot config: a " + credentials.fpFetchSecurity() + " hotspot is not rewritten");
            return new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.SKIPPED, str, i, str);
        }
        java.util.List<java.lang.String> listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{credentials.getSsid(), credentials.getPassphrase()});
        if (!(listListOf instanceof java.util.Collection) || !listListOf.isEmpty()) {
            for (java.lang.String str2 : listListOf) {
                if (kotlin.text.StringsKt.contains$default(str2, '\n', false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str2, '\r', false, 2, (java.lang.Object) null)) {
                    log.invoke("car hotspot config: credentials contain a line break");
                    return new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.SKIPPED, str, i, str);
                }
            }
        }
        if (sdk <= 25) {
            return fpEmitWithClient(context, credentials, log);
        }
        return fpEmitWithDbg(context, credentials, deadline, isCancelled, log);
    }

    public final com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome writeApp$shared(com.shilapi.xcertplay.network.HotspotCredentials credentials, kotlin.jvm.functions.Function0<? extends android.net.wifi.WifiConfiguration> newConfig, kotlin.jvm.functions.Function1<? super android.net.wifi.WifiConfiguration, java.lang.Boolean> write, kotlin.jvm.functions.Function0<? extends android.net.wifi.WifiConfiguration> readBack, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) {
        android.net.wifi.WifiConfiguration wifiConfiguration;
        com.shilapi.xcertplay.network.HotspotCredentials hotspotCredentialsCopy$default;
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(credentials, "credentials");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(write, "write");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(readBack, "readBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        int i = 2;
        java.lang.String str2 = null;
        try {
            android.net.wifi.WifiConfiguration wifiConfiguration2 = (android.net.wifi.WifiConfiguration) readBack.invoke();
            if (credentials.fpFetchSecurity() == com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN && isSecured$shared(wifiConfiguration2)) {
                log.invoke("car hotspot config: an open hotspot does not overwrite the car's password");
                return new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.OPEN_REJECTED, str2, i, str2);
            }
            if (wifiConfiguration2 == null || (str = wifiConfiguration2.SSID) == null || !(!kotlin.text.StringsKt.isBlank(str))) {
                wifiConfiguration = wifiConfiguration2;
                hotspotCredentialsCopy$default = credentials;
            } else {
                java.lang.String str3 = wifiConfiguration2.SSID;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str3, "SSID");
                wifiConfiguration = wifiConfiguration2;
                hotspotCredentialsCopy$default = com.shilapi.xcertplay.network.HotspotCredentials.copy$default(credentials, str3, null, null, null, 14, null);
            }
            java.lang.Object objInvoke = newConfig.invoke();
            android.net.wifi.WifiConfiguration wifiConfiguration3 = (android.net.wifi.WifiConfiguration) objInvoke;
            INSTANCE.applyTo$shared(wifiConfiguration3, hotspotCredentialsCopy$default);
            if (wifiConfiguration != null) {
                wifiConfiguration3.hiddenSSID = wifiConfiguration.hiddenSSID;
                int i2 = wifiConfiguration.getClass().getField("apBand").getInt(wifiConfiguration);
                int i3 = android.net.wifi.WifiConfiguration.class.getField("AP_BAND_5GHZ").getInt(null);
                if (credentials.getBand() != com.shilapi.xcertplay.orchestration.ManualHotspotBand.GHZ_5 || i2 == i3) {
                    wifiConfiguration3.getClass().getField("apBand").setInt(wifiConfiguration3, i2);
                    wifiConfiguration3.getClass().getField("apChannel").setInt(wifiConfiguration3, wifiConfiguration.getClass().getField("apChannel").getInt(wifiConfiguration));
                }
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(write.invoke((android.net.wifi.WifiConfiguration) objInvoke), false)) {
                log.invoke("car hotspot config: the framework rejected the configuration");
                return new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.FAILED, str2, 2, str2);
            }
            android.net.wifi.WifiConfiguration wifiConfiguration4 = (android.net.wifi.WifiConfiguration) readBack.invoke();
            if (wifiConfiguration4 == null) {
                log.invoke("car hotspot config: no configuration to read back");
                return new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.FAILED, str2, 2, str2);
            }
            if (matches$shared(wifiConfiguration4, hotspotCredentialsCopy$default)) {
                return new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.WRITTEN, hotspotCredentialsCopy$default.getSsid());
            }
            log.invoke("car hotspot config: readback does not match the written credentials");
            return new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.FAILED, str2, 2, str2);
        } catch (java.lang.Exception e) {
            log.invoke("car hotspot config: app write failed " + com.shilapi.xcertplay.network.CarHotspotTethering.INSTANCE.describe$shared(e));
            return new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.FAILED, str2, 2, str2);
        }
    }

    private final com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome fpEmitWithClient(android.content.Context context, com.shilapi.xcertplay.network.HotspotCredentials hotspotCredentials, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        final android.net.wifi.WifiManager wifiManager = (android.net.wifi.WifiManager) context.getApplicationContext().getSystemService(android.net.wifi.WifiManager.class);
        if (wifiManager == null) {
            java.lang.String str = null;
            com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome writeOutcome = new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.FAILED, str, 2, str);
            function1.invoke("car hotspot config: no Wi-Fi manager");
            return writeOutcome;
        }
        final java.lang.Class<android.net.wifi.WifiManager> cls = android.net.wifi.WifiManager.class;
        return writeApp$shared(hotspotCredentials, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotConfigWrite$$ExternalSyntheticLambda2
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.CarHotspotConfigWrite.writeWithApp$lambda$4();
            }
        }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.CarHotspotConfigWrite$$ExternalSyntheticLambda3
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.CarHotspotConfigWrite.writeWithApp$lambda$5(cls, wifiManager, (android.net.wifi.WifiConfiguration) obj);
            }
        }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotConfigWrite$$ExternalSyntheticLambda4
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.CarHotspotConfigWrite.writeWithApp$lambda$6(cls, wifiManager);
            }
        }, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.net.wifi.WifiConfiguration writeWithApp$lambda$4() {
        return new android.net.wifi.WifiConfiguration();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Boolean writeWithApp$lambda$5(java.lang.Class cls, android.net.wifi.WifiManager wifiManager, android.net.wifi.WifiConfiguration wifiConfiguration) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wifiConfiguration, "config");
        java.lang.Object objInvoke = cls.getMethod("setWifiApConfiguration", android.net.wifi.WifiConfiguration.class).invoke(wifiManager, wifiConfiguration);
        if (objInvoke instanceof java.lang.Boolean) {
            return (java.lang.Boolean) objInvoke;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.net.wifi.WifiConfiguration writeWithApp$lambda$6(java.lang.Class cls, android.net.wifi.WifiManager wifiManager) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        java.lang.Object objInvoke = cls.getMethod("getWifiApConfiguration", null).invoke(wifiManager, null);
        if (objInvoke instanceof android.net.wifi.WifiConfiguration) {
            return (android.net.wifi.WifiConfiguration) objInvoke;
        }
        return null;
    }

    public final boolean isSecured$shared(android.net.wifi.WifiConfiguration config) {
        if (config == null || config.allowedKeyManagement.get(0)) {
            return false;
        }
        java.lang.String str = config.preSharedKey;
        return ((str == null || str.length() == 0) && config.allowedKeyManagement.cardinality() == 0) ? false : true;
    }

    public final void applyTo$shared(android.net.wifi.WifiConfiguration config, com.shilapi.xcertplay.network.HotspotCredentials credentials) throws java.lang.IllegalAccessException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(credentials, "credentials");
        config.SSID = credentials.getSsid();
        if (credentials.fpFetchSecurity() == com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2) {
            config.allowedKeyManagement.set(4);
            config.preSharedKey = credentials.getPassphrase();
        }
        if (credentials.getBand() == com.shilapi.xcertplay.orchestration.ManualHotspotBand.GHZ_5) {
            config.getClass().getField("apBand").set(config, java.lang.Integer.valueOf(android.net.wifi.WifiConfiguration.class.getField("AP_BAND_5GHZ").getInt(null)));
        }
    }

    public final boolean matches$shared(android.net.wifi.WifiConfiguration saved, com.shilapi.xcertplay.network.HotspotCredentials credentials) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(credentials, "credentials");
        if (saved == null) {
            return false;
        }
        int i = com.shilapi.xcertplay.network.CarHotspotConfigWrite.WhenMappings.$EnumSwitchMapping$0[credentials.fpFetchSecurity().ordinal()];
        if (i == 1 ? !(!saved.allowedKeyManagement.get(4) || !kotlin.jvm.internal.Intrinsics.areEqual(saved.preSharedKey, credentials.getPassphrase())) : !(i != 2 || (saved.allowedKeyManagement.cardinality() != 0 && !saved.allowedKeyManagement.get(0)))) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(saved.SSID, credentials.getSsid())) {
                return true;
            }
        }
        return false;
    }

    private final com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome fpEmitWithDbg(final android.content.Context context, final com.shilapi.xcertplay.network.HotspotCredentials hotspotCredentials, final long j, final kotlin.jvm.functions.Function0<java.lang.Boolean> function0, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        final java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
        final java.util.concurrent.atomic.AtomicReference atomicReference2 = new java.util.concurrent.atomic.AtomicReference();
        com.shilapi.xcertplay.network.CarHotspotAdbFallback.INSTANCE.bounded$shared(j, function0, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotConfigWrite$$ExternalSyntheticLambda5
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.CarHotspotConfigWrite.writeWithAdb$lambda$7(atomicReference);
            }
        }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotConfigWrite$$ExternalSyntheticLambda6
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.CarHotspotConfigWrite.writeWithAdb$lambda$10(context, atomicReference, function0, j, function1, atomicReference2, hotspotCredentials));
            }
        });
        com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome writeOutcome = (com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome) atomicReference2.get();
        if (writeOutcome != null) {
            return writeOutcome;
        }
        java.lang.String str = null;
        com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome writeOutcome2 = new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.FAILED, str, 2, str);
        function1.invoke("car hotspot config: ADB write did not finish");
        return writeOutcome2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit writeWithAdb$lambda$7(java.util.concurrent.atomic.AtomicReference atomicReference) {
        com.shilapi.xcertplay.adb.LocalAdb localAdb = (com.shilapi.xcertplay.adb.LocalAdb) atomicReference.get();
        if (localAdb != null) {
            localAdb.fpAbortQueuedOperations();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final boolean writeWithAdb$lambda$10(android.content.Context context, java.util.concurrent.atomic.AtomicReference atomicReference, kotlin.jvm.functions.Function0 function0, long j, kotlin.jvm.functions.Function1 function1, java.util.concurrent.atomic.AtomicReference atomicReference2, com.shilapi.xcertplay.network.HotspotCredentials hotspotCredentials) {
        kotlin.jvm.functions.Function1 function2;
        final com.shilapi.xcertplay.adb.LocalAdb localAdb = new com.shilapi.xcertplay.adb.LocalAdb(com.shilapi.xcertplay.adb.AdbKeys.INSTANCE.load(context), null, 0, 6, null);
        atomicReference.set(localAdb);
        com.shilapi.xcertplay.adb.LocalAdb localAdb2 = localAdb;
        try {
            boolean z = false;
            java.lang.String str = null;
            com.shilapi.xcertplay.adb.LocalAdb.Access accessConnect = (((java.lang.Boolean) function0.invoke()).booleanValue() || java.lang.Thread.currentThread().isInterrupted() || java.lang.System.nanoTime() >= j) ? null : localAdb.connect(false);
            if (accessConnect == null || accessConnect == com.shilapi.xcertplay.adb.LocalAdb.Access.READY) {
                function2 = function1;
            } else {
                function2 = function1;
                function2.invoke("car hotspot config: ADB access=" + accessConnect);
            }
            if (accessConnect != com.shilapi.xcertplay.adb.LocalAdb.Access.READY) {
                atomicReference2.set(new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.ADB_UNAVAILABLE, str, 2, str));
            } else {
                atomicReference2.set(INSTANCE.writeAdb$shared(new kotlin.jvm.functions.Function3() { // from class: com.shilapi.xcertplay.network.CarHotspotConfigWrite$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
                        return com.shilapi.xcertplay.network.CarHotspotConfigWrite.writeWithAdb$lambda$10$lambda$9$lambda$8(localAdb, (java.lang.String) obj, ((java.lang.Integer) obj2).intValue(), (byte[]) obj3);
                    }
                }, com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.adbHelperClasspath(context), hotspotCredentials, (int) kotlin.ranges.RangesKt.coerceIn((j - java.lang.System.nanoTime()) / 1000000, 1000L, 30000L), function2));
                com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome writeOutcome = (com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome) atomicReference2.get();
                if ((writeOutcome != null ? writeOutcome.getResult() : null) == com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.WRITTEN) {
                    z = true;
                }
            }
            kotlin.io.CloseableKt.closeFinally(localAdb2, (java.lang.Throwable) null);
            return z;
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(localAdb2, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String writeWithAdb$lambda$10$lambda$9$lambda$8(com.shilapi.xcertplay.adb.LocalAdb localAdb, java.lang.String str, int i, byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "command");
        return localAdb.shell(str, i, bArr);
    }

    public final com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome writeAdb$shared(kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.Integer, ? super byte[], java.lang.String> shell, java.lang.String apk, com.shilapi.xcertplay.network.HotspotCredentials credentials, int timeoutMillis, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(shell, "shell");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apk, "apk");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(credentials, "credentials");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        byte[] bytes = credentials.getPassphrase().getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bytes2 = (bytes.length + "\n").getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        java.lang.String strFpDecodeApSpec = com.shilapi.xcertplay.network.CarHotspotStartMain.INSTANCE.fpDecodeApSpec((java.lang.String) shell.invoke(com.shilapi.xcertplay.network.CarHotspotStartMain.INSTANCE.fpApSpecCommand(apk, credentials), java.lang.Integer.valueOf(timeoutMillis), kotlin.collections.ArraysKt.plus(bytes2, bytes)));
        if (strFpDecodeApSpec != null && com.shilapi.xcertplay.network.CarHotspotStartMain.INSTANCE.fpApSpecAccepted(strFpDecodeApSpec)) {
            return new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.WRITTEN, com.shilapi.xcertplay.network.CarHotspotStartMain.INSTANCE.fpApSpecSsid(strFpDecodeApSpec));
        }
        int i = 2;
        java.lang.String str = null;
        if (kotlin.jvm.internal.Intrinsics.areEqual(strFpDecodeApSpec, "error open")) {
            return new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.OPEN_REJECTED, str, i, str);
        }
        com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome writeOutcome = new com.shilapi.xcertplay.network.CarHotspotConfigWrite.WriteOutcome(com.shilapi.xcertplay.network.CarHotspotConfigWrite.Result.FAILED, str, i, str);
        if (strFpDecodeApSpec == null) {
            strFpDecodeApSpec = "no reply";
        }
        log.invoke("car hotspot config: shell write failed: " + strFpDecodeApSpec);
        return writeOutcome;
    }
}
