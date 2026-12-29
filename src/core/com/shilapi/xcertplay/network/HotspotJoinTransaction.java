package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: HotspotJoinTransaction.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0006\u0017\u0018\u0019\u001a\u001b\u001cB3\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J \u0010\u0012\u001a\u0004\u0018\u00010\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0016\u0010\u0015\u001a\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\u0016\u0010\u0016\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinTransaction;", "C", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "port", "Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Port;", "store", "Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Store;", com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED, "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Port;Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Store;Lkotlin/jvm/functions/Function0;)V", "prepare", "Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Result;", "apply", "token", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.network.WifiScanPauseMain.RESTORE, "guard", "record", "Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Record;", "persist", "compensate", "Port", "Store", "Stage", "Status", "Result", "Record", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotJoinTransaction<C> {
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> cancelled;
    private final com.shilapi.xcertplay.network.HotspotJoinTransaction.Port<C> port;
    private final com.shilapi.xcertplay.network.HotspotJoinTransaction.Store<C> store;

    /* JADX INFO: compiled from: HotspotJoinTransaction.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\r\u0010\u0005\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0007\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0001H&¢\u0006\u0002\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\fJ\u0015\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Port;", "C", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "firmware", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "read", "()Ljava/lang/Object;", "repaired", "config", "(Ljava/lang/Object;)Ljava/lang/Object;", "hotspotOff", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "()Ljava/lang/Boolean;", "write", "(Ljava/lang/Object;)Z", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Port<C> {
        java.lang.String firmware();

        java.lang.Boolean hotspotOff();

        C read();

        C repaired(C config);

        boolean write(C config);
    }

    /* JADX INFO: compiled from: HotspotJoinTransaction.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Stage;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "PREPARED", "PENDING", "APPLIED", "RESTORED", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Stage {
        PREPARED,
        PENDING,
        APPLIED,
        RESTORED;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: HotspotJoinTransaction.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Status;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "READY", "ALREADY_PRESENT", "APPLIED", "RESTORED", "UNSUPPORTED", "DRIFT", "FIRMWARE_CHANGED", "HOTSPOT_ON", "UNKNOWN_STATE", "CANCELLED", "FAILED_ROLLED_BACK", "RECOVERY_REQUIRED", "STORAGE_FAILED", "BUSY", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Status {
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
        BUSY;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.network.HotspotJoinTransaction.Status> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: HotspotJoinTransaction.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H&J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Store;", "C", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "load", "Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Record;", "save", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "record", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Store<C> {
        com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> load();

        void save(com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> record);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    public HotspotJoinTransaction(com.shilapi.xcertplay.network.HotspotJoinTransaction.Port<C> port, com.shilapi.xcertplay.network.HotspotJoinTransaction.Store<C> store, kotlin.jvm.functions.Function0<java.lang.Boolean> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(port, "port");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(store, "store");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED);
        this.port = port;
        this.store = store;
        this.cancelled = function0;
    }

    public /* synthetic */ HotspotJoinTransaction(com.shilapi.xcertplay.network.HotspotJoinTransaction.Port port, com.shilapi.xcertplay.network.HotspotJoinTransaction.Store store, kotlin.jvm.functions.Function0 function0, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(port, store, (i & 4) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.HotspotJoinTransaction$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.HotspotJoinTransaction._init_$lambda$0());
            }
        } : function0);
    }

    /* JADX INFO: compiled from: HotspotJoinTransaction.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Result;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "status", "Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Status;", "token", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rollback", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Status;Ljava/lang/String;Z)V", "getStatus", "()Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Status;", "getToken", "()Ljava/lang/String;", "getRollback", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Result {
        private final boolean rollback;
        private final com.shilapi.xcertplay.network.HotspotJoinTransaction.Status status;
        private final java.lang.String token;

        public static /* synthetic */ com.shilapi.xcertplay.network.HotspotJoinTransaction.Result copy$default(com.shilapi.xcertplay.network.HotspotJoinTransaction.Result result, com.shilapi.xcertplay.network.HotspotJoinTransaction.Status status, java.lang.String str, boolean z, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                status = result.status;
            }
            if ((i & 2) != 0) {
                str = result.token;
            }
            if ((i & 4) != 0) {
                z = result.rollback;
            }
            return result.copy(status, str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.network.HotspotJoinTransaction.Status getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getToken() {
            return this.token;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getRollback() {
            return this.rollback;
        }

        public final com.shilapi.xcertplay.network.HotspotJoinTransaction.Result copy(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status status, java.lang.String token, boolean rollback) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(status, "status");
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(status, token, rollback);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.HotspotJoinTransaction.Result)) {
                return false;
            }
            com.shilapi.xcertplay.network.HotspotJoinTransaction.Result result = (com.shilapi.xcertplay.network.HotspotJoinTransaction.Result) other;
            return this.status == result.status && kotlin.jvm.internal.Intrinsics.areEqual(this.token, result.token) && this.rollback == result.rollback;
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            java.lang.String str = this.token;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + java.lang.Boolean.hashCode(this.rollback);
        }

        public java.lang.String toString() {
            return "Result(status=" + this.status + ", token=" + this.token + ", rollback=" + this.rollback + ")";
        }

        public Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status status, java.lang.String str, boolean z) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.token = str;
            this.rollback = z;
        }

        public /* synthetic */ Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status status, java.lang.String str, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(status, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z);
        }

        public final boolean fpFetchRollback() {
            return this.rollback;
        }

        public final com.shilapi.xcertplay.network.HotspotJoinTransaction.Status getStatus() {
            return this.status;
        }

        public final java.lang.String getToken() {
            return this.token;
        }
    }

    /* JADX INFO: compiled from: HotspotJoinTransaction.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0001\u0012\u0006\u0010\u0007\u001a\u00028\u0001\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\b\u001a\u00020\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0006\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Record;", "C", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "token", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "firmware", "original", "target", "stage", "Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Stage;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Stage;)V", "getToken", "()Ljava/lang/String;", "getFirmware", "getOriginal", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getTarget", "getStage", "()Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Stage;", "at", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Record<C> {
        private final java.lang.String firmware;
        private final C original;
        private final com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage stage;
        private final C target;
        private final java.lang.String token;

        public Record(java.lang.String str, java.lang.String str2, C c, C c2, com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage stage) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "token");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "firmware");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stage, "stage");
            this.token = str;
            this.firmware = str2;
            this.original = c;
            this.target = c2;
            this.stage = stage;
        }

        /* JADX INFO: renamed from: fpFetchFirmware, reason: from getter */
        public final java.lang.String getFirmware() {
            return this.firmware;
        }

        public final C getOriginal() {
            return this.original;
        }

        public final java.lang.String getToken() {
            return this.token;
        }

        public final com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage getStage() {
            return this.stage;
        }

        public final C getTarget() {
            return this.target;
        }

        public final com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> at(com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage stage) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stage, "stage");
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<>(this.token, this.firmware, this.original, this.target, stage);
        }
    }

    public final com.shilapi.xcertplay.network.HotspotJoinTransaction.Result prepare() {
        C cRepaired;
        if (((java.lang.Boolean) this.cancelled.invoke()).booleanValue()) {
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.CANCELLED, null, false, 6, null);
        }
        try {
            com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> recordLoad = this.store.load();
            if (recordLoad != null && kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage[]{com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.PENDING, com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.APPLIED}).contains(recordLoad.getStage())) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(recordLoad.getFirmware(), this.port.firmware())) {
                    return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(kotlin.jvm.internal.Intrinsics.areEqual(this.port.read(), recordLoad.getTarget()) ? com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.APPLIED : com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.RECOVERY_REQUIRED, recordLoad.getToken(), true);
                }
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.FIRMWARE_CHANGED, recordLoad.getToken(), true);
            }
            C c = this.port.read();
            try {
                cRepaired = this.port.repaired(c);
            } catch (java.lang.Exception unused) {
                cRepaired = null;
            }
            C c2 = cRepaired;
            if (c2 == null) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.UNSUPPORTED, null, false, 6, null);
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(c2, c)) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.ALREADY_PRESENT, null, false, 6, null);
            }
            java.lang.String string = java.util.UUID.randomUUID().toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> record = new com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<>(string, this.port.firmware(), c, c2, com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.PREPARED);
            return !persist(record) ? new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.STORAGE_FAILED, null, false, 6, null) : new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.READY, record.getToken(), false, 4, null);
        } catch (java.lang.Exception unused2) {
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.STORAGE_FAILED, null, false, 6, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.shilapi.xcertplay.network.HotspotJoinTransaction.Result apply(java.lang.String token) throws kotlin.NoWhenBranchMatchedException {
        boolean zAreEqual;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        try {
            com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> recordLoad = this.store.load();
            if (recordLoad == null) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.DRIFT, null, false, 6, null);
            }
            com.shilapi.xcertplay.network.HotspotJoinTransaction.Result resultFpOpGuard = fpOpGuard(recordLoad, token);
            if (resultFpOpGuard != null) {
                return resultFpOpGuard;
            }
            if (recordLoad.getStage() != com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.PREPARED || !kotlin.jvm.internal.Intrinsics.areEqual(this.port.read(), recordLoad.getOriginal())) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.DRIFT, token, true);
            }
            boolean z = false;
            try {
                zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(this.port.repaired(recordLoad.getOriginal()), recordLoad.getTarget());
            } catch (java.lang.Exception unused) {
                zAreEqual = false;
            }
            if (!zAreEqual) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.UNSUPPORTED, token, false, 4, null);
            }
            if (!persist(recordLoad.at(com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.PENDING))) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.STORAGE_FAILED, token, false, 4, null);
            }
            com.shilapi.xcertplay.network.HotspotJoinTransaction.Result resultFpOpGuard2 = fpOpGuard(recordLoad.at(com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.PENDING), token);
            if (resultFpOpGuard2 != null) {
                return resultFpOpGuard2;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.port.read(), recordLoad.getOriginal())) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.DRIFT, token, true);
            }
            if (((java.lang.Boolean) this.cancelled.invoke()).booleanValue()) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.CANCELLED, token, true);
            }
            try {
                if (this.port.write(recordLoad.getTarget()) && kotlin.jvm.internal.Intrinsics.areEqual(this.port.read(), recordLoad.getTarget())) {
                    z = true;
                }
            } catch (java.lang.Exception unused2) {
            }
            if (!z || ((java.lang.Boolean) this.cancelled.invoke()).booleanValue()) {
                return fpOpCompensate(recordLoad);
            }
            return !persist(recordLoad.at(com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.APPLIED)) ? new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.RECOVERY_REQUIRED, token, true) : new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.APPLIED, token, true);
        } catch (java.lang.Exception unused3) {
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.STORAGE_FAILED, null, false, 6, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.shilapi.xcertplay.network.HotspotJoinTransaction.Result restore(java.lang.String token) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        try {
            com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> recordLoad = this.store.load();
            if (recordLoad == null) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.DRIFT, null, false, 6, null);
            }
            com.shilapi.xcertplay.network.HotspotJoinTransaction.Result resultFpOpGuard = fpOpGuard(recordLoad, token);
            if (resultFpOpGuard != null) {
                return resultFpOpGuard;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(this.port.read(), recordLoad.getOriginal())) {
                if (!persist(recordLoad.at(com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.RESTORED))) {
                    return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.RECOVERY_REQUIRED, token, true);
                }
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.RESTORED, token, false, 4, null);
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.port.read(), recordLoad.getTarget())) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.DRIFT, token, true);
            }
            if (!persist(recordLoad.at(com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.PENDING))) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.STORAGE_FAILED, token, true);
            }
            com.shilapi.xcertplay.network.HotspotJoinTransaction.Result resultFpOpGuard2 = fpOpGuard(recordLoad.at(com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.PENDING), token);
            if (resultFpOpGuard2 != null) {
                return resultFpOpGuard2;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.port.read(), recordLoad.getTarget())) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.DRIFT, token, true);
            }
            if (((java.lang.Boolean) this.cancelled.invoke()).booleanValue()) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.CANCELLED, token, true);
            }
            try {
                this.port.write(recordLoad.getOriginal());
            } catch (java.lang.Exception unused) {
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.port.read(), recordLoad.getOriginal()) || !persist(recordLoad.at(com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.RESTORED))) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.RECOVERY_REQUIRED, token, true);
            }
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.RESTORED, token, false, 4, null);
        } catch (java.lang.Exception unused2) {
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.STORAGE_FAILED, null, false, 6, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final com.shilapi.xcertplay.network.HotspotJoinTransaction.Result fpOpGuard(com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> record, java.lang.String str) throws kotlin.NoWhenBranchMatchedException {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(record.getToken(), str)) {
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.DRIFT, null, false, 6, null);
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(record.getFirmware(), this.port.firmware())) {
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.FIRMWARE_CHANGED, str, true);
        }
        if (((java.lang.Boolean) this.cancelled.invoke()).booleanValue()) {
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.CANCELLED, str, record.getStage() != com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.PREPARED);
        }
        java.lang.Boolean boolHotspotOff = this.port.hotspotOff();
        if (kotlin.jvm.internal.Intrinsics.areEqual(boolHotspotOff, false)) {
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.HOTSPOT_ON, str, record.getStage() != com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.PREPARED);
        }
        if (boolHotspotOff == null) {
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.UNKNOWN_STATE, str, record.getStage() != com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.PREPARED);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(boolHotspotOff, true)) {
            return null;
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    private final boolean persist(com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> record) {
        try {
            this.store.save(record);
            com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> recordLoad = this.store.load();
            return recordLoad != null && kotlin.jvm.internal.Intrinsics.areEqual(recordLoad.getToken(), record.getToken()) && kotlin.jvm.internal.Intrinsics.areEqual(recordLoad.getFirmware(), record.getFirmware()) && recordLoad.getStage() == record.getStage() && kotlin.jvm.internal.Intrinsics.areEqual(recordLoad.getOriginal(), record.getOriginal()) && kotlin.jvm.internal.Intrinsics.areEqual(recordLoad.getTarget(), record.getTarget());
        } catch (java.lang.Exception unused) {
        }
    }

    private final com.shilapi.xcertplay.network.HotspotJoinTransaction.Result fpOpCompensate(com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> record) {
        try {
            C c = this.port.read();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(c, record.getOriginal())) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(c, record.getTarget()) && kotlin.jvm.internal.Intrinsics.areEqual(this.port.hotspotOff(), true) && kotlin.jvm.internal.Intrinsics.areEqual(this.port.firmware(), record.getFirmware())) {
                    this.port.write(record.getOriginal());
                }
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.RECOVERY_REQUIRED, record.getToken(), true);
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(this.port.read(), record.getOriginal()) && persist(record.at(com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.RESTORED))) {
                return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.FAILED_ROLLED_BACK, record.getToken(), false, 4, null);
            }
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.RECOVERY_REQUIRED, record.getToken(), true);
        } catch (java.lang.Exception unused) {
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.RECOVERY_REQUIRED, record.getToken(), true);
        }
    }
}
