package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarHotspotConfigRead.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002()B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rJ$\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002J1\u0010\u0011\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0000¢\u0006\u0002\b\u0014J9\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0000¢\u0006\u0002\b\u0019JM\u0010\u001a\u001a\u00020\u00052\u001a\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001c2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0000¢\u0006\u0002\b\u001eJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\tH\u0000¢\u0006\u0002\b\"J:\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010 2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002¨\u0006*"}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotConfigRead;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "read", "Lcom/shilapi/xcertplay/network/CarHotspotConfigRead$Outcome;", "context", "Landroid/content/Context;", "sdk", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "mayAsk", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readWithApp", "readApp", "Lkotlin/Function0;", "Landroid/net/wifi/WifiConfiguration;", "readApp$shared", "readWithAdb", "adb", "Lcom/shilapi/xcertplay/adb/LocalAdb;", "apk", "readWithAdb$shared", "readAdb", "shell", "Lkotlin/Function2;", "timeoutMillis", "readAdb$shared", "securityOf", "Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;", "securityType", "securityOf$shared", "savedCredentials", "Lcom/shilapi/xcertplay/network/CarHotspotSavedCredentials;", "ssid", "passphrase", "security", "Reason", "Outcome", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarHotspotConfigRead {
    public static final com.shilapi.xcertplay.network.CarHotspotConfigRead INSTANCE = new com.shilapi.xcertplay.network.CarHotspotConfigRead();

    /* JADX INFO: compiled from: CarHotspotConfigRead.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotConfigRead$Reason;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "UNSUPPORTED_SDK", "ADB_UNAVAILABLE", "UNAVAILABLE", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Reason {
        UNSUPPORTED_SDK,
        ADB_UNAVAILABLE,
        UNAVAILABLE;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean readWithAdb$lambda$2() {
        return false;
    }

    private CarHotspotConfigRead() {
    }

    /* JADX INFO: compiled from: CarHotspotConfigRead.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotConfigRead$Outcome;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "credentials", "Lcom/shilapi/xcertplay/network/CarHotspotSavedCredentials;", "reason", "Lcom/shilapi/xcertplay/network/CarHotspotConfigRead$Reason;", "access", "Lcom/shilapi/xcertplay/adb/LocalAdb$Access;", "<init>", "(Lcom/shilapi/xcertplay/network/CarHotspotSavedCredentials;Lcom/shilapi/xcertplay/network/CarHotspotConfigRead$Reason;Lcom/shilapi/xcertplay/adb/LocalAdb$Access;)V", "getCredentials", "()Lcom/shilapi/xcertplay/network/CarHotspotSavedCredentials;", "getReason", "()Lcom/shilapi/xcertplay/network/CarHotspotConfigRead$Reason;", "getAccess", "()Lcom/shilapi/xcertplay/adb/LocalAdb$Access;", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Outcome {
        private final com.shilapi.xcertplay.adb.LocalAdb.Access access;
        private final com.shilapi.xcertplay.network.CarHotspotSavedCredentials credentials;
        private final com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason reason;

        public Outcome() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome copy$default(com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome outcome, com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials, com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason reason, com.shilapi.xcertplay.adb.LocalAdb.Access access, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                carHotspotSavedCredentials = outcome.credentials;
            }
            if ((i & 2) != 0) {
                reason = outcome.reason;
            }
            if ((i & 4) != 0) {
                access = outcome.access;
            }
            return outcome.copy(carHotspotSavedCredentials, reason, access);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.network.CarHotspotSavedCredentials getCredentials() {
            return this.credentials;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final com.shilapi.xcertplay.adb.LocalAdb.Access getAccess() {
            return this.access;
        }

        public final com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome copy(com.shilapi.xcertplay.network.CarHotspotSavedCredentials credentials, com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason reason, com.shilapi.xcertplay.adb.LocalAdb.Access access) {
            return new com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome(credentials, reason, access);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome)) {
                return false;
            }
            com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome outcome = (com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.credentials, outcome.credentials) && this.reason == outcome.reason && this.access == outcome.access;
        }

        public int hashCode() {
            com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials = this.credentials;
            int iHashCode = (carHotspotSavedCredentials == null ? 0 : carHotspotSavedCredentials.hashCode()) * 31;
            com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason reason = this.reason;
            int iHashCode2 = (iHashCode + (reason == null ? 0 : reason.hashCode())) * 31;
            com.shilapi.xcertplay.adb.LocalAdb.Access access = this.access;
            return iHashCode2 + (access != null ? access.hashCode() : 0);
        }

        public java.lang.String toString() {
            return "Outcome(credentials=" + this.credentials + ", reason=" + this.reason + ", access=" + this.access + ")";
        }

        public Outcome(com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials, com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason reason, com.shilapi.xcertplay.adb.LocalAdb.Access access) {
            this.credentials = carHotspotSavedCredentials;
            this.reason = reason;
            this.access = access;
        }

        public /* synthetic */ Outcome(com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials, com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason reason, com.shilapi.xcertplay.adb.LocalAdb.Access access, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : carHotspotSavedCredentials, (i & 2) != 0 ? null : reason, (i & 4) != 0 ? null : access);
        }

        public final com.shilapi.xcertplay.network.CarHotspotSavedCredentials fpFetchCredentials() {
            return this.credentials;
        }

        public final com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason getReason() {
            return this.reason;
        }

        public final com.shilapi.xcertplay.adb.LocalAdb.Access fpFetchAccess() {
            return this.access;
        }
    }

    public static /* synthetic */ com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome read$default(com.shilapi.xcertplay.network.CarHotspotConfigRead carHotspotConfigRead, android.content.Context context, int i, boolean z, kotlin.jvm.functions.Function1 function1, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = android.os.Build.VERSION.SDK_INT;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return carHotspotConfigRead.read(context, i, z, function1);
    }

    public final com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome read(android.content.Context context, int sdk, boolean mayAsk, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        if (com.shilapi.xcertplay.network.CarHotspotConfigWrite.INSTANCE.supported(sdk)) {
            if (sdk <= 25) {
                return fpScanWithClient(context, log);
            }
            return readWithAdb$shared(new com.shilapi.xcertplay.adb.LocalAdb(com.shilapi.xcertplay.adb.AdbKeys.INSTANCE.load(context), null, 0, 6, null), com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.adbHelperClasspath(context), mayAsk, log);
        }
        log.invoke("car hotspot config: unsupported Android " + sdk);
        return new com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome(null, com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason.UNSUPPORTED_SDK, null, 5, null);
    }

    private final com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome fpScanWithClient(android.content.Context context, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        final android.net.wifi.WifiManager wifiManager = (android.net.wifi.WifiManager) context.getApplicationContext().getSystemService(android.net.wifi.WifiManager.class);
        if (wifiManager == null) {
            com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome outcome = new com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome(null, com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason.UNAVAILABLE, null, 5, null);
            function1.invoke("car hotspot config: no Wi-Fi manager");
            return outcome;
        }
        final java.lang.Class<android.net.wifi.WifiManager> cls = android.net.wifi.WifiManager.class;
        return readApp$shared(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotConfigRead$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.CarHotspotConfigRead.readWithApp$lambda$1(cls, wifiManager);
            }
        }, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.net.wifi.WifiConfiguration readWithApp$lambda$1(java.lang.Class cls, android.net.wifi.WifiManager wifiManager) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        java.lang.Object objInvoke = cls.getMethod("getWifiApConfiguration", null).invoke(wifiManager, null);
        if (objInvoke instanceof android.net.wifi.WifiConfiguration) {
            return (android.net.wifi.WifiConfiguration) objInvoke;
        }
        return null;
    }

    public final com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome readApp$shared(kotlin.jvm.functions.Function0<? extends android.net.wifi.WifiConfiguration> read, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(read, "read");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        try {
            android.net.wifi.WifiConfiguration wifiConfiguration = (android.net.wifi.WifiConfiguration) read.invoke();
            com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity = null;
            java.util.BitSet bitSet = wifiConfiguration != null ? wifiConfiguration.allowedKeyManagement : null;
            java.lang.String str2 = wifiConfiguration != null ? wifiConfiguration.SSID : null;
            if (wifiConfiguration == null || (str = wifiConfiguration.preSharedKey) == null) {
                str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            if (bitSet != null) {
                if (bitSet.get(4)) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else if (bitSet.cardinality() == 0 || bitSet.get(0)) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
            }
            com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentialsFpOpSavedCredentials = fpOpSavedCredentials(str2, str, manualHotspotSecurity, log);
            return carHotspotSavedCredentialsFpOpSavedCredentials == null ? new com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome(null, com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason.UNAVAILABLE, null, 5, null) : new com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome(carHotspotSavedCredentialsFpOpSavedCredentials, null, null, 6, null);
        } catch (java.lang.Exception e) {
            log.invoke("car hotspot config: app read failed " + com.shilapi.xcertplay.network.CarHotspotTethering.INSTANCE.describe$shared(e));
            return new com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome(null, com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason.UNAVAILABLE, null, 5, null);
        }
    }

    public final com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome readWithAdb$shared(final com.shilapi.xcertplay.adb.LocalAdb adb, final java.lang.String apk, final boolean mayAsk, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(adb, "adb");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apk, "apk");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        final java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
        final long jNanoTime = java.lang.System.nanoTime() + 15000000000L + (mayAsk ? 60000000000L : 0L);
        com.shilapi.xcertplay.network.CarHotspotAdbFallback.INSTANCE.bounded$shared(jNanoTime, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotConfigRead$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.CarHotspotConfigRead.readWithAdb$lambda$2());
            }
        }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotConfigRead$$ExternalSyntheticLambda2
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.CarHotspotConfigRead.readWithAdb$lambda$3(adb);
            }
        }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotConfigRead$$ExternalSyntheticLambda3
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.CarHotspotConfigRead.readWithAdb$lambda$5(adb, jNanoTime, mayAsk, atomicReference, apk, log));
            }
        });
        com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome outcome = (com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome) atomicReference.get();
        if (outcome != null) {
            return outcome;
        }
        com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome outcome2 = new com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome(null, com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason.UNAVAILABLE, null, 5, null);
        log.invoke("car hotspot config: ADB read did not finish");
        return outcome2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit readWithAdb$lambda$3(com.shilapi.xcertplay.adb.LocalAdb localAdb) {
        localAdb.fpAbortQueuedOperations();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean readWithAdb$lambda$5(com.shilapi.xcertplay.adb.LocalAdb localAdb, long j, boolean z, java.util.concurrent.atomic.AtomicReference atomicReference, java.lang.String str, kotlin.jvm.functions.Function1 function1) {
        com.shilapi.xcertplay.adb.LocalAdb localAdb2 = localAdb;
        try {
            com.shilapi.xcertplay.adb.LocalAdb.Access accessConnect = java.lang.System.nanoTime() >= j ? null : localAdb.connect(z);
            boolean z2 = false;
            if (accessConnect != com.shilapi.xcertplay.adb.LocalAdb.Access.READY) {
                atomicReference.set(new com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome(null, com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason.ADB_UNAVAILABLE, accessConnect, 1, null));
            } else {
                atomicReference.set(INSTANCE.readAdb$shared(new com.shilapi.xcertplay.network.CarHotspotConfigRead$readWithAdb$3$1$1(localAdb), str, (int) kotlin.ranges.RangesKt.coerceIn((j - java.lang.System.nanoTime()) / 1000000, 1000L, 30000L), function1));
                com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome outcome = (com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome) atomicReference.get();
                if ((outcome != null ? outcome.fpFetchCredentials() : null) != null) {
                    z2 = true;
                }
            }
            kotlin.io.CloseableKt.closeFinally(localAdb2, (java.lang.Throwable) null);
            return z2;
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(localAdb2, th);
                throw th2;
            }
        }
    }

    public final com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome readAdb$shared(kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Integer, java.lang.String> shell, java.lang.String apk, int timeoutMillis, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(shell, "shell");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apk, "apk");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        java.lang.String strFpDecodeApSpecScan = com.shilapi.xcertplay.network.CarHotspotStartMain.INSTANCE.fpDecodeApSpecScan((java.lang.String) shell.invoke(com.shilapi.xcertplay.network.CarHotspotStartMain.INSTANCE.fpApSpecScanCommand(apk), java.lang.Integer.valueOf(timeoutMillis)));
        if (strFpDecodeApSpecScan != null) {
            com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecuritySecurityOf$shared = null;
            if (kotlin.text.StringsKt.startsWith$default(strFpDecodeApSpecScan, "ok", false, 2, (java.lang.Object) null)) {
                java.lang.String strFpApSpecSsid = com.shilapi.xcertplay.network.CarHotspotStartMain.INSTANCE.fpApSpecSsid(strFpDecodeApSpecScan);
                java.lang.String strFpApSpecPassphrase = com.shilapi.xcertplay.network.CarHotspotStartMain.INSTANCE.fpApSpecPassphrase(strFpDecodeApSpecScan);
                java.lang.Integer numFpApSpecSecurity = com.shilapi.xcertplay.network.CarHotspotStartMain.INSTANCE.fpApSpecSecurity(strFpDecodeApSpecScan);
                if (numFpApSpecSecurity != null) {
                    manualHotspotSecuritySecurityOf$shared = INSTANCE.securityOf$shared(numFpApSpecSecurity.intValue());
                }
                com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentialsFpOpSavedCredentials = fpOpSavedCredentials(strFpApSpecSsid, strFpApSpecPassphrase, manualHotspotSecuritySecurityOf$shared, log);
                if (carHotspotSavedCredentialsFpOpSavedCredentials == null) {
                    return new com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome(null, com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason.UNAVAILABLE, null, 5, null);
                }
                return new com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome(carHotspotSavedCredentialsFpOpSavedCredentials, null, null, 6, null);
            }
        }
        if (strFpDecodeApSpecScan == null) {
            strFpDecodeApSpecScan = "no reply";
        }
        log.invoke("car hotspot config: shell read failed: " + strFpDecodeApSpecScan);
        return new com.shilapi.xcertplay.network.CarHotspotConfigRead.Outcome(null, com.shilapi.xcertplay.network.CarHotspotConfigRead.Reason.UNAVAILABLE, null, 5, null);
    }

    public final com.shilapi.xcertplay.orchestration.ManualHotspotSecurity securityOf$shared(int securityType) {
        if (securityType == 0) {
            return com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
        }
        if (securityType == 1) {
            return com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
        }
        if (securityType == 2) {
            return com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA3_TRANSITION;
        }
        if (securityType != 3) {
            return null;
        }
        return com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA3;
    }

    private final com.shilapi.xcertplay.network.CarHotspotSavedCredentials fpOpSavedCredentials(java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        java.lang.String str3 = str;
        if (str3 == null || kotlin.text.StringsKt.isBlank(str3)) {
            function1.invoke("car hotspot config: the car saved no hotspot name");
            return null;
        }
        if (manualHotspotSecurity == null) {
            function1.invoke("car hotspot config: the car saved an unsupported security mode");
            return null;
        }
        if (manualHotspotSecurity == com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN && str2.length() > 0) {
            function1.invoke("car hotspot config: an open hotspot with a passphrase");
            return null;
        }
        if (manualHotspotSecurity != com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN && kotlin.text.StringsKt.isBlank(str2)) {
            function1.invoke("car hotspot config: a secured hotspot without a passphrase");
            return null;
        }
        return new com.shilapi.xcertplay.network.CarHotspotSavedCredentials(str, str2, manualHotspotSecurity);
    }
}
