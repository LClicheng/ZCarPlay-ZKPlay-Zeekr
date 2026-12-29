package com.shilapi.xcertplay;

/* JADX INFO: compiled from: BluetoothDiagnosticSnapshot.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\n\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/BluetoothDiagnosticSnapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "capture", "Lcom/shilapi/xcertplay/BluetoothDiagnosticSnapshot$Snapshot;", "context", "Landroid/content/Context;", "report", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Classification", "Snapshot", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BluetoothDiagnosticSnapshot {
    public static final com.shilapi.xcertplay.BluetoothDiagnosticSnapshot INSTANCE = new com.shilapi.xcertplay.BluetoothDiagnosticSnapshot();

    /* JADX INFO: compiled from: BluetoothDiagnosticSnapshot.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/BluetoothDiagnosticSnapshot$Classification;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "ABSENT", "TURNING_ON", "TURNING_OFF", "DISABLED", "PERMISSION_ERROR", "READY", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Classification {
        ABSENT,
        TURNING_ON,
        TURNING_OFF,
        DISABLED,
        PERMISSION_ERROR,
        READY;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification> getEntries() {
            return $ENTRIES;
        }
    }

    private BluetoothDiagnosticSnapshot() {
    }

    /* JADX INFO: compiled from: BluetoothDiagnosticSnapshot.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003Jj\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0014R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006."}, d2 = {"Lcom/shilapi/xcertplay/BluetoothDiagnosticSnapshot$Snapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "apiLevel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hasBluetoothManager", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hasManagerAdapter", "hasDefaultAdapterFallback", "adapterStateName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "adapterStateCode", "isEnabled", "connectPermissionStatus", "classification", "Lcom/shilapi/xcertplay/BluetoothDiagnosticSnapshot$Classification;", "<init>", "(IZZZLjava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;Lcom/shilapi/xcertplay/BluetoothDiagnosticSnapshot$Classification;)V", "getApiLevel", "()I", "getHasBluetoothManager", "()Z", "getHasManagerAdapter", "getHasDefaultAdapterFallback", "getAdapterStateName", "()Ljava/lang/String;", "getAdapterStateCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getConnectPermissionStatus", "getClassification", "()Lcom/shilapi/xcertplay/BluetoothDiagnosticSnapshot$Classification;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IZZZLjava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;Lcom/shilapi/xcertplay/BluetoothDiagnosticSnapshot$Classification;)Lcom/shilapi/xcertplay/BluetoothDiagnosticSnapshot$Snapshot;", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Snapshot {
        private final java.lang.Integer adapterStateCode;
        private final java.lang.String adapterStateName;
        private final int apiLevel;
        private final com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification classification;
        private final java.lang.String connectPermissionStatus;
        private final boolean hasBluetoothManager;
        private final boolean hasDefaultAdapterFallback;
        private final boolean hasManagerAdapter;
        private final boolean isEnabled;

        public static /* synthetic */ com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Snapshot copy$default(com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Snapshot snapshot, int i, boolean z, boolean z2, boolean z3, java.lang.String str, java.lang.Integer num, boolean z4, java.lang.String str2, com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification classification, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                i = snapshot.apiLevel;
            }
            if ((i2 & 2) != 0) {
                z = snapshot.hasBluetoothManager;
            }
            if ((i2 & 4) != 0) {
                z2 = snapshot.hasManagerAdapter;
            }
            if ((i2 & 8) != 0) {
                z3 = snapshot.hasDefaultAdapterFallback;
            }
            if ((i2 & 16) != 0) {
                str = snapshot.adapterStateName;
            }
            if ((i2 & 32) != 0) {
                num = snapshot.adapterStateCode;
            }
            if ((i2 & 64) != 0) {
                z4 = snapshot.isEnabled;
            }
            if ((i2 & 128) != 0) {
                str2 = snapshot.connectPermissionStatus;
            }
            if ((i2 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0) {
                classification = snapshot.classification;
            }
            java.lang.String str3 = str2;
            com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification classification2 = classification;
            java.lang.Integer num2 = num;
            boolean z5 = z4;
            java.lang.String str4 = str;
            boolean z6 = z2;
            return snapshot.copy(i, z, z6, z3, str4, num2, z5, str3, classification2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getApiLevel() {
            return this.apiLevel;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getHasBluetoothManager() {
            return this.hasBluetoothManager;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getHasManagerAdapter() {
            return this.hasManagerAdapter;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getHasDefaultAdapterFallback() {
            return this.hasDefaultAdapterFallback;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final java.lang.String getAdapterStateName() {
            return this.adapterStateName;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final java.lang.Integer getAdapterStateCode() {
            return this.adapterStateCode;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final java.lang.String getConnectPermissionStatus() {
            return this.connectPermissionStatus;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification getClassification() {
            return this.classification;
        }

        public final com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Snapshot copy(int apiLevel, boolean hasBluetoothManager, boolean hasManagerAdapter, boolean hasDefaultAdapterFallback, java.lang.String adapterStateName, java.lang.Integer adapterStateCode, boolean isEnabled, java.lang.String connectPermissionStatus, com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification classification) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(adapterStateName, "adapterStateName");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connectPermissionStatus, "connectPermissionStatus");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(classification, "classification");
            return new com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Snapshot(apiLevel, hasBluetoothManager, hasManagerAdapter, hasDefaultAdapterFallback, adapterStateName, adapterStateCode, isEnabled, connectPermissionStatus, classification);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Snapshot)) {
                return false;
            }
            com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Snapshot snapshot = (com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Snapshot) other;
            return this.apiLevel == snapshot.apiLevel && this.hasBluetoothManager == snapshot.hasBluetoothManager && this.hasManagerAdapter == snapshot.hasManagerAdapter && this.hasDefaultAdapterFallback == snapshot.hasDefaultAdapterFallback && kotlin.jvm.internal.Intrinsics.areEqual(this.adapterStateName, snapshot.adapterStateName) && kotlin.jvm.internal.Intrinsics.areEqual(this.adapterStateCode, snapshot.adapterStateCode) && this.isEnabled == snapshot.isEnabled && kotlin.jvm.internal.Intrinsics.areEqual(this.connectPermissionStatus, snapshot.connectPermissionStatus) && this.classification == snapshot.classification;
        }

        public int hashCode() {
            int iHashCode = ((((((((java.lang.Integer.hashCode(this.apiLevel) * 31) + java.lang.Boolean.hashCode(this.hasBluetoothManager)) * 31) + java.lang.Boolean.hashCode(this.hasManagerAdapter)) * 31) + java.lang.Boolean.hashCode(this.hasDefaultAdapterFallback)) * 31) + this.adapterStateName.hashCode()) * 31;
            java.lang.Integer num = this.adapterStateCode;
            return ((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + java.lang.Boolean.hashCode(this.isEnabled)) * 31) + this.connectPermissionStatus.hashCode()) * 31) + this.classification.hashCode();
        }

        public java.lang.String toString() {
            return "Snapshot(apiLevel=" + this.apiLevel + ", hasBluetoothManager=" + this.hasBluetoothManager + ", hasManagerAdapter=" + this.hasManagerAdapter + ", hasDefaultAdapterFallback=" + this.hasDefaultAdapterFallback + ", adapterStateName=" + this.adapterStateName + ", adapterStateCode=" + this.adapterStateCode + ", isEnabled=" + this.isEnabled + ", connectPermissionStatus=" + this.connectPermissionStatus + ", classification=" + this.classification + ")";
        }

        public Snapshot(int i, boolean z, boolean z2, boolean z3, java.lang.String str, java.lang.Integer num, boolean z4, java.lang.String str2, com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification classification) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "adapterStateName");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "connectPermissionStatus");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(classification, "classification");
            this.apiLevel = i;
            this.hasBluetoothManager = z;
            this.hasManagerAdapter = z2;
            this.hasDefaultAdapterFallback = z3;
            this.adapterStateName = str;
            this.adapterStateCode = num;
            this.isEnabled = z4;
            this.connectPermissionStatus = str2;
            this.classification = classification;
        }

        public final int getApiLevel() {
            return this.apiLevel;
        }

        public final boolean fpFetchHoldsBtMgr() {
            return this.hasBluetoothManager;
        }

        public final boolean fpFetchHoldsMgrShim() {
            return this.hasManagerAdapter;
        }

        public final boolean fpFetchHoldsBaseShimDegrade() {
            return this.hasDefaultAdapterFallback;
        }

        public final java.lang.String fpFetchShimPhaseTag() {
            return this.adapterStateName;
        }

        public final java.lang.Integer fpFetchShimPhaseCode() {
            return this.adapterStateCode;
        }

        public final boolean isEnabled() {
            return this.isEnabled;
        }

        public final java.lang.String fpFetchAttachGrantState() {
            return this.connectPermissionStatus;
        }

        public final com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification getClassification() {
            return this.classification;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016b  */
    /* JADX WARN: Code duplicated, block: B:103:0x016f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0175  */
    /* JADX WARN: Code duplicated, block: B:106:0x0178  */
    /* JADX WARN: Code duplicated, block: B:111:0x0184  */
    /* JADX WARN: Code duplicated, block: B:116:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0192  */
    /* JADX WARN: Code duplicated, block: B:118:0x0195  */
    public final com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Snapshot capture(android.content.Context context) {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Object obj3;
        java.lang.Object obj4;
        java.lang.String str;
        java.lang.Object obj5;
        java.lang.String str2;
        java.lang.String str3;
        com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification classification;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        int i = android.os.Build.VERSION.SDK_INT;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.BluetoothDiagnosticSnapshot bluetoothDiagnosticSnapshot = this;
            obj = kotlin.Result.constructor-impl((android.bluetooth.BluetoothManager) context.getSystemService(android.bluetooth.BluetoothManager.class));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        android.bluetooth.BluetoothManager bluetoothManager = (android.bluetooth.BluetoothManager) obj;
        boolean z = true;
        boolean z2 = bluetoothManager != null;
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.BluetoothDiagnosticSnapshot bluetoothDiagnosticSnapshot2 = this;
            obj2 = kotlin.Result.constructor-impl(bluetoothManager != null ? bluetoothManager.getAdapter() : null);
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        android.bluetooth.BluetoothAdapter bluetoothAdapter = (android.bluetooth.BluetoothAdapter) obj2;
        boolean z3 = bluetoothAdapter != null;
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.BluetoothDiagnosticSnapshot bluetoothDiagnosticSnapshot3 = this;
            obj3 = kotlin.Result.constructor-impl(android.bluetooth.BluetoothAdapter.getDefaultAdapter());
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            obj3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        if (kotlin.Result.isFailure-impl(obj3)) {
            obj3 = null;
        }
        android.bluetooth.BluetoothAdapter bluetoothAdapter2 = (android.bluetooth.BluetoothAdapter) obj3;
        boolean z4 = bluetoothAdapter2 != null;
        if (bluetoothAdapter == null) {
            bluetoothAdapter = bluetoothAdapter2;
        }
        try {
            kotlin.Result.Companion companion7 = kotlin.Result.Companion;
            com.shilapi.xcertplay.BluetoothDiagnosticSnapshot bluetoothDiagnosticSnapshot4 = this;
            obj4 = kotlin.Result.constructor-impl(bluetoothAdapter != null ? java.lang.Integer.valueOf(bluetoothAdapter.getState()) : null);
        } catch (java.lang.Throwable th4) {
            kotlin.Result.Companion companion8 = kotlin.Result.Companion;
            obj4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
        }
        if (kotlin.Result.isFailure-impl(obj4)) {
            obj4 = null;
        }
        java.lang.Integer num = (java.lang.Integer) obj4;
        if (num != null && num.intValue() == 10) {
            str = "STATE_OFF";
        } else if (num != null && num.intValue() == 11) {
            str = "STATE_TURNING_ON";
        } else if (num != null && num.intValue() == 12) {
            str = "STATE_ON";
        } else if (num != null && num.intValue() == 13) {
            str = "STATE_TURNING_OFF";
        } else if (num == null) {
            str = bluetoothAdapter == null ? "ABSENT" : "UNAVAILABLE";
        } else {
            str = "UNKNOWN(" + num + ")";
        }
        java.lang.String str4 = str;
        try {
            kotlin.Result.Companion companion9 = kotlin.Result.Companion;
            com.shilapi.xcertplay.BluetoothDiagnosticSnapshot bluetoothDiagnosticSnapshot5 = this;
            if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
                z = false;
            }
            obj5 = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(z));
        } catch (java.lang.Throwable th5) {
            kotlin.Result.Companion companion10 = kotlin.Result.Companion;
            obj5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th5));
        }
        if (kotlin.Result.isFailure-impl(obj5)) {
            obj5 = false;
        }
        boolean zBooleanValue = ((java.lang.Boolean) obj5).booleanValue();
        if (android.os.Build.VERSION.SDK_INT >= 31) {
            if (context.checkSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0) {
                str2 = "GRANTED";
            } else {
                str3 = "DENIED";
            }
            if (bluetoothAdapter == null) {
                classification = com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification.ABSENT;
            } else if (kotlin.jvm.internal.Intrinsics.areEqual(str3, "DENIED")) {
                classification = com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification.PERMISSION_ERROR;
            } else if (num != null && num.intValue() == 11) {
                classification = com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification.TURNING_ON;
            } else if (num != null && num.intValue() == 13) {
                classification = com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification.TURNING_OFF;
            } else if (!zBooleanValue) {
                classification = com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification.DISABLED;
            } else {
                classification = com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification.READY;
            }
            return new com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Snapshot(i, z2, z3, z4, str4, num, zBooleanValue, str3, classification);
        }
        str2 = "NOT_REQUIRED(API " + i + ")";
        str3 = str2;
        if (bluetoothAdapter == null) {
            classification = com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification.ABSENT;
        } else if (kotlin.jvm.internal.Intrinsics.areEqual(str3, "DENIED")) {
            classification = com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification.PERMISSION_ERROR;
        } else if (num != null) {
            classification = com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification.TURNING_ON;
        } else if (num != null) {
            classification = com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification.TURNING_OFF;
        } else if (!zBooleanValue) {
            classification = com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification.DISABLED;
        } else {
            classification = com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification.READY;
        }
        return new com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Snapshot(i, z2, z3, z4, str4, num, zBooleanValue, str3, classification);
    }

    public final java.lang.String report(android.content.Context context) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Snapshot snapshotCapture = capture(context);
        if (snapshotCapture.getClassification() == com.shilapi.xcertplay.BluetoothDiagnosticSnapshot.Classification.ABSENT) {
            str = "ABSENT (Standard Bluetooth adapter is unavailable; separate OEM Bluetooth module is a possibility requiring device evidence)";
        } else {
            str = "PRESENT";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder("--- Bluetooth Diagnostic Snapshot ---\n");
        sb.append("Android API level: " + snapshotCapture.getApiLevel());
        sb.append('\n');
        sb.append("BluetoothManager service: ".concat(snapshotCapture.fpFetchHoldsBtMgr() ? "exists" : "null"));
        sb.append('\n');
        sb.append("BluetoothManager adapter: ".concat(snapshotCapture.fpFetchHoldsMgrShim() ? "exists" : "null"));
        sb.append('\n');
        sb.append("BluetoothAdapter.getDefaultAdapter(): ".concat(snapshotCapture.fpFetchHoldsBaseShimDegrade() ? "exists" : "null"));
        sb.append('\n');
        sb.append("Adapter presence: ".concat(str));
        sb.append('\n');
        sb.append("Adapter state: " + snapshotCapture.fpFetchShimPhaseTag());
        sb.append('\n');
        sb.append("isEnabled: " + snapshotCapture.isEnabled());
        sb.append('\n');
        sb.append("BLUETOOTH_CONNECT permission: " + snapshotCapture.fpFetchAttachGrantState());
        sb.append('\n');
        sb.append("Classification: " + snapshotCapture.getClassification());
        sb.append('\n');
        return sb.toString();
    }
}
