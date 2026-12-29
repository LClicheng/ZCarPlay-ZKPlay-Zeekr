package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: HotspotJoinRepair.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0004\u0014\u0015\u0016\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinRepair;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED, "Ljava/util/concurrent/atomic/AtomicBoolean;", "adb", "Lcom/shilapi/xcertplay/adb/LocalAdb;", "request", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "app", "Landroid/content/Context;", "run", "Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Result;", "context", "action", "Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Action;", "token", "cancel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Action", "Code", "Result", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotJoinRepair {
    public static final java.lang.String HEADER = "DIPLAY_HOTSPOT_JOIN_V1";
    private volatile com.shilapi.xcertplay.adb.LocalAdb adb;
    private volatile android.content.Context app;
    private final java.util.concurrent.atomic.AtomicBoolean cancelled = new java.util.concurrent.atomic.AtomicBoolean();
    private volatile java.lang.String request;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.network.HotspotJoinRepair.Companion INSTANCE = new com.shilapi.xcertplay.network.HotspotJoinRepair.Companion(null);
    private static final java.util.concurrent.locks.ReentrantLock operations = new java.util.concurrent.locks.ReentrantLock();

    /* JADX INFO: compiled from: HotspotJoinRepair.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Action;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "CHECK", "APPLY", "RESTORE", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Action {
        CHECK,
        APPLY,
        RESTORE;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.network.HotspotJoinRepair.Action> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: HotspotJoinRepair.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Code;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "READY", "ALREADY_PRESENT", "APPLIED", "RESTORED", "UNSUPPORTED", "DRIFT", "FIRMWARE_CHANGED", "HOTSPOT_ON", "UNKNOWN_STATE", "CANCELLED", "FAILED_ROLLED_BACK", "RECOVERY_REQUIRED", "STORAGE_FAILED", "BUSY", "ADB_OFF", "NOT_APPROVED", "PAIRING_ONLY", "UNKNOWN", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Code {
        READY,
        ALREADY_PRESENT,
        APPLIED,
        RESTORED,
        UNSUPPORTED,
        DRIFT,
        FIRMWARE_CHANGED,
        HOTSPOT_ON,
        UNKNOWN_STATE,
        CANCELLED,
        FAILED_ROLLED_BACK,
        RECOVERY_REQUIRED,
        STORAGE_FAILED,
        BUSY,
        ADB_OFF,
        NOT_APPROVED,
        PAIRING_ONLY,
        UNKNOWN;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.network.HotspotJoinRepair.Code> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: HotspotJoinRepair.kt */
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

    /* JADX INFO: compiled from: HotspotJoinRepair.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Result;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "code", "Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Code;", "token", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rollback", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Code;Ljava/lang/String;Z)V", "getCode", "()Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Code;", "getToken", "()Ljava/lang/String;", "getRollback", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Result {
        private final com.shilapi.xcertplay.network.HotspotJoinRepair.Code code;
        private final boolean rollback;
        private final java.lang.String token;

        public static /* synthetic */ com.shilapi.xcertplay.network.HotspotJoinRepair.Result copy$default(com.shilapi.xcertplay.network.HotspotJoinRepair.Result result, com.shilapi.xcertplay.network.HotspotJoinRepair.Code code, java.lang.String str, boolean z, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                code = result.code;
            }
            if ((i & 2) != 0) {
                str = result.token;
            }
            if ((i & 4) != 0) {
                z = result.rollback;
            }
            return result.copy(code, str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.network.HotspotJoinRepair.Code getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getToken() {
            return this.token;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getRollback() {
            return this.rollback;
        }

        public final com.shilapi.xcertplay.network.HotspotJoinRepair.Result copy(com.shilapi.xcertplay.network.HotspotJoinRepair.Code code, java.lang.String token, boolean rollback) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(code, "code");
            return new com.shilapi.xcertplay.network.HotspotJoinRepair.Result(code, token, rollback);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.HotspotJoinRepair.Result)) {
                return false;
            }
            com.shilapi.xcertplay.network.HotspotJoinRepair.Result result = (com.shilapi.xcertplay.network.HotspotJoinRepair.Result) other;
            return this.code == result.code && kotlin.jvm.internal.Intrinsics.areEqual(this.token, result.token) && this.rollback == result.rollback;
        }

        public int hashCode() {
            int iHashCode = this.code.hashCode() * 31;
            java.lang.String str = this.token;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + java.lang.Boolean.hashCode(this.rollback);
        }

        public java.lang.String toString() {
            return "Result(code=" + this.code + ", token=" + this.token + ", rollback=" + this.rollback + ")";
        }

        public Result(com.shilapi.xcertplay.network.HotspotJoinRepair.Code code, java.lang.String str, boolean z) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
            this.token = str;
            this.rollback = z;
        }

        public /* synthetic */ Result(com.shilapi.xcertplay.network.HotspotJoinRepair.Code code, java.lang.String str, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(code, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z);
        }

        public final boolean fpFetchRollback() {
            return this.rollback;
        }

        public final com.shilapi.xcertplay.network.HotspotJoinRepair.Code getCode() {
            return this.code;
        }

        public final java.lang.String getToken() {
            return this.token;
        }
    }

    public static /* synthetic */ com.shilapi.xcertplay.network.HotspotJoinRepair.Result run$default(com.shilapi.xcertplay.network.HotspotJoinRepair hotspotJoinRepair, android.content.Context context, com.shilapi.xcertplay.network.HotspotJoinRepair.Action action, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return hotspotJoinRepair.run(context, action, str);
    }

    public final com.shilapi.xcertplay.network.HotspotJoinRepair.Result run(android.content.Context context, com.shilapi.xcertplay.network.HotspotJoinRepair.Action action, java.lang.String token) {
        com.shilapi.xcertplay.network.HotspotJoinRepair.Result result;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(action, "action");
        java.util.concurrent.locks.ReentrantLock reentrantLock = operations;
        if (!reentrantLock.tryLock()) {
            return new com.shilapi.xcertplay.network.HotspotJoinRepair.Result(com.shilapi.xcertplay.network.HotspotJoinRepair.Code.BUSY, null, false, 6, null);
        }
        try {
            try {
                if (this.cancelled.get()) {
                    result = new com.shilapi.xcertplay.network.HotspotJoinRepair.Result(com.shilapi.xcertplay.network.HotspotJoinRepair.Code.CANCELLED, null, false, 6, null);
                } else {
                    android.content.Context applicationContext = context.getApplicationContext();
                    this.app = applicationContext;
                    java.lang.String string = java.util.UUID.randomUUID().toString();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    this.request = string;
                    com.shilapi.xcertplay.adb.AdbKeys adbKeys = com.shilapi.xcertplay.adb.AdbKeys.INSTANCE;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(applicationContext);
                    com.shilapi.xcertplay.adb.LocalAdb localAdb = new com.shilapi.xcertplay.adb.LocalAdb(adbKeys.load(applicationContext), null, 0, 6, null);
                    this.adb = localAdb;
                    com.shilapi.xcertplay.adb.LocalAdb localAdb2 = localAdb;
                    try {
                        com.shilapi.xcertplay.adb.LocalAdb localAdb3 = localAdb2;
                        int i = com.shilapi.xcertplay.network.HotspotJoinRepair.WhenMappings.$EnumSwitchMapping$0[localAdb3.connect(action == com.shilapi.xcertplay.network.HotspotJoinRepair.Action.CHECK).ordinal()];
                        if (i == 1) {
                            result = new com.shilapi.xcertplay.network.HotspotJoinRepair.Result(com.shilapi.xcertplay.network.HotspotJoinRepair.Code.NOT_APPROVED, null, false, 6, null);
                            kotlin.io.CloseableKt.closeFinally(localAdb2, (java.lang.Throwable) null);
                        } else if (i == 2) {
                            result = new com.shilapi.xcertplay.network.HotspotJoinRepair.Result(com.shilapi.xcertplay.network.HotspotJoinRepair.Code.ADB_OFF, null, false, 6, null);
                            kotlin.io.CloseableKt.closeFinally(localAdb2, (java.lang.Throwable) null);
                        } else {
                            if (i != 3) {
                                if (i != 4) {
                                    throw new kotlin.NoWhenBranchMatchedException();
                                }
                                if (this.cancelled.get()) {
                                    com.shilapi.xcertplay.network.HotspotJoinRepair.Result result2 = new com.shilapi.xcertplay.network.HotspotJoinRepair.Result(com.shilapi.xcertplay.network.HotspotJoinRepair.Code.CANCELLED, null, false, 6, null);
                                    kotlin.io.CloseableKt.closeFinally(localAdb2, (java.lang.Throwable) null);
                                    this.adb = null;
                                    this.request = null;
                                    reentrantLock.unlock();
                                    return result2;
                                }
                                com.shilapi.xcertplay.network.HotspotJoinRepair.Companion companion = INSTANCE;
                                java.lang.String strAdbHelperClasspath = com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.adbHelperClasspath(applicationContext);
                                java.lang.String packageName = applicationContext.getPackageName();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                                java.lang.String lowerCase = action.name().toLowerCase(java.util.Locale.ROOT);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                com.shilapi.xcertplay.network.HotspotJoinRepair.Result result3 = companion.parse$shared(localAdb3.shell(companion.command$shared(strAdbHelperClasspath, packageName, lowerCase, string, token), com.shilapi.xcertplay.adb.LocalAdb.MAX_COMMAND_TIMEOUT_MS));
                                kotlin.io.CloseableKt.closeFinally(localAdb2, (java.lang.Throwable) null);
                                this.adb = null;
                                this.request = null;
                                reentrantLock.unlock();
                                return result3;
                            }
                            result = new com.shilapi.xcertplay.network.HotspotJoinRepair.Result(com.shilapi.xcertplay.network.HotspotJoinRepair.Code.PAIRING_ONLY, null, false, 6, null);
                            kotlin.io.CloseableKt.closeFinally(localAdb2, (java.lang.Throwable) null);
                        }
                    } catch (java.lang.Throwable th) {
                        try {
                            throw th;
                        } catch (java.lang.Throwable th2) {
                            kotlin.io.CloseableKt.closeFinally(localAdb2, th);
                            throw th2;
                        }
                    }
                }
                this.adb = null;
                this.request = null;
                reentrantLock.unlock();
                return result;
            } catch (java.lang.Exception unused) {
                com.shilapi.xcertplay.network.HotspotJoinRepair.Result result4 = new com.shilapi.xcertplay.network.HotspotJoinRepair.Result(com.shilapi.xcertplay.network.HotspotJoinRepair.Code.UNKNOWN, null, false, 6, null);
                this.adb = null;
                this.request = null;
                operations.unlock();
                return result4;
            }
        } catch (java.lang.Throwable th3) {
            this.adb = null;
            this.request = null;
            operations.unlock();
            throw th3;
        }
    }

    public final void cancel() {
        this.cancelled.set(true);
        final java.lang.String str = this.request;
        final android.content.Context context = this.app;
        com.shilapi.xcertplay.adb.LocalAdb localAdb = this.adb;
        if (localAdb != null) {
            localAdb.fpAbortQueuedOperations();
        }
        if (str == null || context == null) {
            return;
        }
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.HotspotJoinRepair$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.network.HotspotJoinRepair.cancel$lambda$4(this.f$0, context, str);
            }
        }, "diplay-hotspot-cancel");
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cancel$lambda$4(com.shilapi.xcertplay.network.HotspotJoinRepair hotspotJoinRepair, android.content.Context context, java.lang.String str) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.adb.LocalAdb localAdb = new com.shilapi.xcertplay.adb.LocalAdb(com.shilapi.xcertplay.adb.AdbKeys.INSTANCE.load(context), null, 0, 6, null);
            try {
                com.shilapi.xcertplay.adb.LocalAdb localAdb2 = localAdb;
                if (localAdb2.connect(false) == com.shilapi.xcertplay.adb.LocalAdb.Access.READY) {
                    com.shilapi.xcertplay.network.HotspotJoinRepair.Companion companion2 = INSTANCE;
                    java.lang.String strAdbHelperClasspath = com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.adbHelperClasspath(context);
                    java.lang.String packageName = context.getPackageName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    localAdb2.shell(companion2.command$shared(strAdbHelperClasspath, packageName, "cancel", str, null));
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                kotlin.io.CloseableKt.closeFinally(localAdb, (java.lang.Throwable) null);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(localAdb, th);
                    throw th2;
                }
            }
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
    }

    /* JADX INFO: compiled from: HotspotJoinRepair.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000bJ7\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\u0012J\u0017\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "operations", "Ljava/util/concurrent/locks/ReentrantLock;", "HEADER", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "validToken", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "validToken$shared", "command", "apk", "packageName", "action", "request", "token", "command$shared", "parse", "Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Result;", "output", "parse$shared", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean validToken$shared(java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            return new kotlin.text.Regex("[0-9a-f]{8}(?:-[0-9a-f]{4}){3}-[0-9a-f]{12}").matches(value);
        }

        public final java.lang.String command$shared(java.lang.String apk, java.lang.String packageName, java.lang.String action, java.lang.String request, java.lang.String token) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apk, "apk");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageName, "packageName");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(action, "action");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
            if (!new kotlin.text.Regex("[a-zA-Z][a-zA-Z0-9_]*(?:\\.[a-zA-Z0-9_]+)+").matches(packageName)) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            if (!kotlin.collections.SetsKt.setOf(new java.lang.String[]{"check", "apply", com.shilapi.xcertplay.network.WifiScanPauseMain.RESTORE, "cancel"}).contains(action) || !validToken$shared(request)) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            if (token != null && !validToken$shared(token)) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            if (kotlin.collections.SetsKt.setOf(new java.lang.String[]{"apply", com.shilapi.xcertplay.network.WifiScanPauseMain.RESTORE}).contains(action) && token == null) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            java.lang.String str = "'" + kotlin.text.StringsKt.replace$default(apk, "'", "'\"'\"'", false, 4, (java.lang.Object) null) + "'";
            java.lang.String name = com.shilapi.xcertplay.network.HotspotJoinRepairMain.class.getName();
            if (token == null) {
                token = "-";
            }
            return "umask 077; CLASSPATH=" + str + " app_process /system/bin " + name + " " + packageName + " " + action + " " + request + " " + token;
        }

        public final com.shilapi.xcertplay.network.HotspotJoinRepair.Result parse$shared(java.lang.String output) {
            java.lang.String string;
            java.util.List listSplit$default;
            java.lang.Object next;
            if (output == null || (string = kotlin.text.StringsKt.trim(output).toString()) == null || (listSplit$default = kotlin.text.StringsKt.split$default(string, new char[]{'|'}, false, 0, 6, (java.lang.Object) null)) == null) {
                return new com.shilapi.xcertplay.network.HotspotJoinRepair.Result(com.shilapi.xcertplay.network.HotspotJoinRepair.Code.UNKNOWN, null, false, 6, null);
            }
            if (listSplit$default.size() != 4 || !kotlin.jvm.internal.Intrinsics.areEqual(listSplit$default.get(0), com.shilapi.xcertplay.network.HotspotJoinRepair.HEADER) || !kotlin.collections.SetsKt.setOf(new java.lang.String[]{"0", "1"}).contains(listSplit$default.get(3))) {
                return new com.shilapi.xcertplay.network.HotspotJoinRepair.Result(com.shilapi.xcertplay.network.HotspotJoinRepair.Code.UNKNOWN, null, false, 6, null);
            }
            java.util.Iterator it = com.shilapi.xcertplay.network.HotspotJoinRepair.Code.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.network.HotspotJoinRepair.Code) next).name(), listSplit$default.get(1)));
            com.shilapi.xcertplay.network.HotspotJoinRepair.Code code = (com.shilapi.xcertplay.network.HotspotJoinRepair.Code) next;
            if (code == null) {
                return new com.shilapi.xcertplay.network.HotspotJoinRepair.Result(com.shilapi.xcertplay.network.HotspotJoinRepair.Code.UNKNOWN, null, false, 6, null);
            }
            java.lang.Object obj = listSplit$default.get(2);
            java.lang.String str = (java.lang.String) (com.shilapi.xcertplay.network.HotspotJoinRepair.INSTANCE.validToken$shared((java.lang.String) obj) ? obj : null);
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(listSplit$default.get(2), "-") && str == null) || (kotlin.collections.SetsKt.setOf(new com.shilapi.xcertplay.network.HotspotJoinRepair.Code[]{com.shilapi.xcertplay.network.HotspotJoinRepair.Code.READY, com.shilapi.xcertplay.network.HotspotJoinRepair.Code.APPLIED}).contains(code) && str == null)) {
                return new com.shilapi.xcertplay.network.HotspotJoinRepair.Result(com.shilapi.xcertplay.network.HotspotJoinRepair.Code.UNKNOWN, null, false, 6, null);
            }
            return new com.shilapi.xcertplay.network.HotspotJoinRepair.Result(code, str, kotlin.jvm.internal.Intrinsics.areEqual(listSplit$default.get(3), "1"));
        }
    }
}
