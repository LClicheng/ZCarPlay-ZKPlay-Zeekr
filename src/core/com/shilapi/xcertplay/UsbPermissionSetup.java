package com.shilapi.xcertplay;

/* JADX INFO: compiled from: UsbPermissionSetup.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\bÀ\u0002\u0018\u00002\u00020\u0001:\u0005\u001b\u001c\u001d\u001e\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0002J\u001d\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000eR\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/shilapi/xcertplay/UsbPermissionSetup;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "accessibilityLock", "getAccessibilityLock$common", "()Ljava/lang/Object;", "snapshot", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/UsbPermissionSetup$Permission;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "EXIT_MARKER", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "grantAttachedIphoneBestEffort", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "adb", "Lcom/shilapi/xcertplay/UsbPermissionSetup$Client;", "withExitStatus", "command", "quote", "value", "permission", "packageName", "command$common", "manualCommand", "Permission", "Client", "AdbClient", "Result", "Operation", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UsbPermissionSetup {
    private static final java.lang.String EXIT_MARKER = "DIPLAY_PERMISSION_EXIT";
    public static final com.shilapi.xcertplay.UsbPermissionSetup INSTANCE = new com.shilapi.xcertplay.UsbPermissionSetup();
    private static final java.lang.Object accessibilityLock = new java.lang.Object();

    /* JADX INFO: compiled from: UsbPermissionSetup.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/UsbPermissionSetup$Client;", "Ljava/io/Closeable;", "connect", "Lcom/shilapi/xcertplay/adb/LocalAdb$Access;", "shell", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "command", "cancel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Client extends java.io.Closeable {
        void cancel();

        com.shilapi.xcertplay.adb.LocalAdb.Access connect();

        java.lang.String shell(java.lang.String command);
    }

    /* JADX INFO: compiled from: UsbPermissionSetup.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.UsbPermissionSetup.Permission.values().length];
            try {
                iArr[com.shilapi.xcertplay.UsbPermissionSetup.Permission.USAGE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.UsbPermissionSetup.Permission.OVERLAY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.UsbPermissionSetup.Permission.ACCESSIBILITY.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private UsbPermissionSetup() {
    }

    public final java.lang.Object getAccessibilityLock$common() {
        return accessibilityLock;
    }

    /* JADX INFO: compiled from: UsbPermissionSetup.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/UsbPermissionSetup$Permission;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "ACCESSIBILITY", "USAGE", "OVERLAY", "granted", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Permission {
        ACCESSIBILITY,
        USAGE,
        OVERLAY;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        /* JADX INFO: compiled from: UsbPermissionSetup.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[com.shilapi.xcertplay.UsbPermissionSetup.Permission.values().length];
                try {
                    iArr[com.shilapi.xcertplay.UsbPermissionSetup.Permission.ACCESSIBILITY.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[com.shilapi.xcertplay.UsbPermissionSetup.Permission.USAGE.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.shilapi.xcertplay.UsbPermissionSetup.Permission.OVERLAY.ordinal()] = 3;
                } catch (java.lang.NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.UsbPermissionSetup.Permission> getEntries() {
            return $ENTRIES;
        }

        public final boolean granted(android.content.Context context) {
            java.lang.Object obj;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.UsbPermissionSetup.Permission permission = this;
                int i = com.shilapi.xcertplay.UsbPermissionSetup.Permission.WhenMappings.$EnumSwitchMapping$0[ordinal()];
                boolean zFpHoldsAccess = true;
                if (i != 1) {
                    if (i == 2) {
                        zFpHoldsAccess = com.shilapi.xcertplay.HomeScreenMonitor.INSTANCE.fpHoldsAccess(context);
                    } else {
                        if (i != 3) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        }
                        zFpHoldsAccess = android.provider.Settings.canDrawOverlays(context);
                    }
                } else if (!com.shilapi.xcertplay.UsbAutoConfirmService.INSTANCE.isEnabled(context) || android.provider.Settings.Secure.getInt(context.getContentResolver(), "accessibility_enabled", 0) != 1) {
                    zFpHoldsAccess = false;
                }
                obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(zFpHoldsAccess));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = false;
            }
            return ((java.lang.Boolean) obj).booleanValue();
        }
    }

    public final java.util.Map<com.shilapi.xcertplay.UsbPermissionSetup.Permission, java.lang.Boolean> snapshot(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.Iterable entries = com.shilapi.xcertplay.UsbPermissionSetup.Permission.getEntries();
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(entries, 10)), 16));
        for (java.lang.Object obj : entries) {
            linkedHashMap.put(obj, java.lang.Boolean.valueOf(((com.shilapi.xcertplay.UsbPermissionSetup.Permission) obj).granted(context)));
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UsbPermissionSetup.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/UsbPermissionSetup$AdbClient;", "Lcom/shilapi/xcertplay/UsbPermissionSetup$Client;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "adb", "Lcom/shilapi/xcertplay/adb/LocalAdb;", "connect", "Lcom/shilapi/xcertplay/adb/LocalAdb$Access;", "shell", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "command", "cancel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "close", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class AdbClient implements com.shilapi.xcertplay.UsbPermissionSetup.Client {
        private final com.shilapi.xcertplay.adb.LocalAdb adb;

        public AdbClient(android.content.Context context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            this.adb = new com.shilapi.xcertplay.adb.LocalAdb(com.shilapi.xcertplay.adb.AdbKeys.INSTANCE.load(context), null, 0, 6, null);
        }

        @Override // com.shilapi.xcertplay.UsbPermissionSetup.Client
        public com.shilapi.xcertplay.adb.LocalAdb.Access connect() {
            return this.adb.connect(true);
        }

        @Override // com.shilapi.xcertplay.UsbPermissionSetup.Client
        public java.lang.String shell(java.lang.String command) {
            java.lang.String strShell;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(command, "command");
            synchronized (com.shilapi.xcertplay.UsbPermissionSetup.INSTANCE.getAccessibilityLock$common()) {
                strShell = this.adb.shell(command);
            }
            return strShell;
        }

        @Override // com.shilapi.xcertplay.UsbPermissionSetup.Client
        public void cancel() {
            this.adb.fpAbortQueuedOperations();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.adb.close();
        }
    }

    /* JADX INFO: compiled from: UsbPermissionSetup.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/UsbPermissionSetup$Result;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "access", "Lcom/shilapi/xcertplay/adb/LocalAdb$Access;", "verified", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/UsbPermissionSetup$Permission;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "commandsFailed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/adb/LocalAdb$Access;Ljava/util/Map;Ljava/util/Set;)V", "getAccess", "()Lcom/shilapi/xcertplay/adb/LocalAdb$Access;", "getVerified", "()Ljava/util/Map;", "getCommandsFailed", "()Ljava/util/Set;", "complete", "getComplete", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Result {
        private final com.shilapi.xcertplay.adb.LocalAdb.Access access;
        private final java.util.Set<com.shilapi.xcertplay.UsbPermissionSetup.Permission> commandsFailed;
        private final java.util.Map<com.shilapi.xcertplay.UsbPermissionSetup.Permission, java.lang.Boolean> verified;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.UsbPermissionSetup.Result copy$default(com.shilapi.xcertplay.UsbPermissionSetup.Result result, com.shilapi.xcertplay.adb.LocalAdb.Access access, java.util.Map map, java.util.Set set, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                access = result.access;
            }
            if ((i & 2) != 0) {
                map = result.verified;
            }
            if ((i & 4) != 0) {
                set = result.commandsFailed;
            }
            return result.copy(access, map, set);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.adb.LocalAdb.Access getAccess() {
            return this.access;
        }

        public final java.util.Map<com.shilapi.xcertplay.UsbPermissionSetup.Permission, java.lang.Boolean> component2() {
            return this.verified;
        }

        public final java.util.Set<com.shilapi.xcertplay.UsbPermissionSetup.Permission> component3() {
            return this.commandsFailed;
        }

        public final com.shilapi.xcertplay.UsbPermissionSetup.Result copy(com.shilapi.xcertplay.adb.LocalAdb.Access access, java.util.Map<com.shilapi.xcertplay.UsbPermissionSetup.Permission, java.lang.Boolean> verified, java.util.Set<? extends com.shilapi.xcertplay.UsbPermissionSetup.Permission> commandsFailed) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(access, "access");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(verified, "verified");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(commandsFailed, "commandsFailed");
            return new com.shilapi.xcertplay.UsbPermissionSetup.Result(access, verified, commandsFailed);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.UsbPermissionSetup.Result)) {
                return false;
            }
            com.shilapi.xcertplay.UsbPermissionSetup.Result result = (com.shilapi.xcertplay.UsbPermissionSetup.Result) other;
            return this.access == result.access && kotlin.jvm.internal.Intrinsics.areEqual(this.verified, result.verified) && kotlin.jvm.internal.Intrinsics.areEqual(this.commandsFailed, result.commandsFailed);
        }

        public int hashCode() {
            return (((this.access.hashCode() * 31) + this.verified.hashCode()) * 31) + this.commandsFailed.hashCode();
        }

        public java.lang.String toString() {
            return "Result(access=" + this.access + ", verified=" + this.verified + ", commandsFailed=" + this.commandsFailed + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Result(com.shilapi.xcertplay.adb.LocalAdb.Access access, java.util.Map<com.shilapi.xcertplay.UsbPermissionSetup.Permission, java.lang.Boolean> map, java.util.Set<? extends com.shilapi.xcertplay.UsbPermissionSetup.Permission> set) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(access, "access");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "verified");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(set, "commandsFailed");
            this.access = access;
            this.verified = map;
            this.commandsFailed = set;
        }

        public final com.shilapi.xcertplay.adb.LocalAdb.Access fpFetchAccess() {
            return this.access;
        }

        public final java.util.Map<com.shilapi.xcertplay.UsbPermissionSetup.Permission, java.lang.Boolean> fpFetchVerified() {
            return this.verified;
        }

        public /* synthetic */ Result(com.shilapi.xcertplay.adb.LocalAdb.Access access, java.util.Map map, java.util.Set set, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(access, map, (i & 4) != 0 ? kotlin.collections.SetsKt.emptySet() : set);
        }

        public final java.util.Set<com.shilapi.xcertplay.UsbPermissionSetup.Permission> fpFetchCommandsFailed() {
            return this.commandsFailed;
        }

        public final boolean getComplete() {
            if (this.access != com.shilapi.xcertplay.adb.LocalAdb.Access.READY || !this.commandsFailed.isEmpty() || this.verified.size() != com.shilapi.xcertplay.UsbPermissionSetup.Permission.getEntries().size()) {
                return false;
            }
            java.util.Collection<java.lang.Boolean> collectionValues = this.verified.values();
            if ((collectionValues instanceof java.util.Collection) && collectionValues.isEmpty()) {
                return true;
            }
            java.util.Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                if (!((java.lang.Boolean) it.next()).booleanValue()) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: UsbPermissionSetup.kt */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/UsbPermissionSetup$Operation;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "factory", "Lkotlin/Function0;", "Lcom/shilapi/xcertplay/UsbPermissionSetup$Client;", "granted", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/UsbPermissionSetup$Permission;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED, "Ljava/util/concurrent/atomic/AtomicBoolean;", "lock", "client", "isCancelled", "()Z", "cancel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "run", "Lcom/shilapi/xcertplay/UsbPermissionSetup$Result;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Operation {
        private final java.util.concurrent.atomic.AtomicBoolean cancelled;
        private com.shilapi.xcertplay.UsbPermissionSetup.Client client;
        private final android.content.Context context;
        private final kotlin.jvm.functions.Function0<com.shilapi.xcertplay.UsbPermissionSetup.Client> factory;
        private final kotlin.jvm.functions.Function1<com.shilapi.xcertplay.UsbPermissionSetup.Permission, java.lang.Boolean> granted;
        private final java.lang.Object lock;

        /* JADX WARN: Multi-variable type inference failed */
        public Operation(android.content.Context context, kotlin.jvm.functions.Function0<? extends com.shilapi.xcertplay.UsbPermissionSetup.Client> function0, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.UsbPermissionSetup.Permission, java.lang.Boolean> function1) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "factory");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "granted");
            this.context = context;
            this.factory = function0;
            this.granted = function1;
            this.cancelled = new java.util.concurrent.atomic.AtomicBoolean(false);
            this.lock = new java.lang.Object();
        }

        public /* synthetic */ Operation(final android.content.Context context, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i & 2) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.UsbPermissionSetup$Operation$$ExternalSyntheticLambda0
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.UsbPermissionSetup.Operation._init_$lambda$0(context);
                }
            } : function0, (i & 4) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.UsbPermissionSetup$Operation$$ExternalSyntheticLambda1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.UsbPermissionSetup.Operation._init_$lambda$1(context, (com.shilapi.xcertplay.UsbPermissionSetup.Permission) obj));
                }
            } : function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.shilapi.xcertplay.UsbPermissionSetup.AdbClient _init_$lambda$0(android.content.Context context) {
            return new com.shilapi.xcertplay.UsbPermissionSetup.AdbClient(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean _init_$lambda$1(android.content.Context context, com.shilapi.xcertplay.UsbPermissionSetup.Permission permission) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(permission, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return permission.granted(context);
        }

        public final boolean isCancelled() {
            return this.cancelled.get();
        }

        public final void cancel() {
            com.shilapi.xcertplay.UsbPermissionSetup.Client client;
            this.cancelled.set(true);
            synchronized (this.lock) {
                client = this.client;
            }
            if (client != null) {
                client.cancel();
            }
        }

        /* JADX WARN: Code duplicated, block: B:113:0x0179 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:62:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:69:0x0119  */
        /* JADX WARN: Code duplicated, block: B:70:0x011e  */
        /* JADX WARN: Code duplicated, block: B:73:0x0143  */
        /* JADX WARN: Code duplicated, block: B:80:0x0178  */
        /* JADX WARN: Code duplicated, block: B:95:0x010e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public final com.shilapi.xcertplay.UsbPermissionSetup.Result run() {
            java.lang.Object obj;
            java.util.LinkedHashMap linkedHashMap;
            java.util.LinkedHashMap linkedHashMapEmptyMap;
            java.lang.Object obj2;
            kotlin.sequences.Sequence sequenceLineSequence;
            com.shilapi.xcertplay.adb.LocalAdb.Access accessConnect = com.shilapi.xcertplay.adb.LocalAdb.Access.UNREACHABLE;
            java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
            if (isCancelled()) {
                return new com.shilapi.xcertplay.UsbPermissionSetup.Result(accessConnect, kotlin.collections.MapsKt.emptyMap(), null, 4, null);
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.UsbPermissionSetup.Operation operation = this;
                java.io.Closeable closeable = (java.io.Closeable) this.factory.invoke();
                try {
                    com.shilapi.xcertplay.UsbPermissionSetup.Client client = (com.shilapi.xcertplay.UsbPermissionSetup.Client) closeable;
                    synchronized (this.lock) {
                        this.client = client;
                        if (isCancelled()) {
                            client.cancel();
                        }
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    }
                    if (!isCancelled() && (accessConnect = client.connect()) == com.shilapi.xcertplay.adb.LocalAdb.Access.READY && !isCancelled()) {
                        for (com.shilapi.xcertplay.UsbPermissionSetup.Permission permission : com.shilapi.xcertplay.UsbPermissionSetup.Permission.getEntries()) {
                            if (isCancelled()) {
                                break;
                            }
                            if (!((java.lang.Boolean) this.granted.invoke(permission)).booleanValue()) {
                                com.shilapi.xcertplay.UsbPermissionSetup usbPermissionSetup = com.shilapi.xcertplay.UsbPermissionSetup.INSTANCE;
                                java.lang.String packageName = this.context.getPackageName();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                                java.lang.String strCommand$common = usbPermissionSetup.command$common(permission, packageName);
                                if (isCancelled()) {
                                    break;
                                }
                                java.lang.String strShell = client.shell(com.shilapi.xcertplay.UsbPermissionSetup.INSTANCE.fpWithExitState(strCommand$common));
                                if (isCancelled()) {
                                    break;
                                }
                                if (!kotlin.jvm.internal.Intrinsics.areEqual((strShell == null || (sequenceLineSequence = kotlin.text.StringsKt.lineSequence(strShell)) == null) ? null : (java.lang.String) kotlin.sequences.SequencesKt.lastOrNull(sequenceLineSequence), "DIPLAY_PERMISSION_EXIT:0")) {
                                    linkedHashSet.add(permission);
                                }
                            }
                        }
                        if (!isCancelled()) {
                            com.shilapi.xcertplay.UsbPermissionSetup.INSTANCE.fpGrantAttachedHandsetBestEffort(this.context, client);
                        }
                    }
                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                    kotlin.io.CloseableKt.closeFinally(closeable, (java.lang.Throwable) null);
                    obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th) {
                    try {
                        throw th;
                    } catch (java.lang.Throwable th2) {
                        try {
                            kotlin.io.CloseableKt.closeFinally(closeable, th);
                            throw th2;
                        } catch (java.lang.Throwable th3) {
                            th = th3;
                            accessConnect = accessConnect;
                            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                            if (kotlin.Result.exceptionOrNull-impl(obj) != null) {
                                kotlin.collections.CollectionsKt.addAll(linkedHashSet, com.shilapi.xcertplay.UsbPermissionSetup.Permission.getEntries());
                            }
                            synchronized (this.lock) {
                                this.client = null;
                                kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                if (isCancelled()) {
                                    linkedHashMapEmptyMap = kotlin.collections.MapsKt.emptyMap();
                                } else {
                                    java.lang.Iterable entries = com.shilapi.xcertplay.UsbPermissionSetup.Permission.getEntries();
                                    linkedHashMap = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(entries, 10)), 16));
                                    for (java.lang.Object obj3 : entries) {
                                        java.util.LinkedHashMap linkedHashMap2 = linkedHashMap;
                                        com.shilapi.xcertplay.UsbPermissionSetup.Permission permission2 = (com.shilapi.xcertplay.UsbPermissionSetup.Permission) obj3;
                                        try {
                                            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                                            com.shilapi.xcertplay.UsbPermissionSetup.Operation operation2 = this;
                                            java.lang.Boolean bool = (java.lang.Boolean) this.granted.invoke(permission2);
                                            bool.booleanValue();
                                            obj2 = kotlin.Result.constructor-impl(bool);
                                        } catch (java.lang.Throwable th4) {
                                            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                                            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
                                        }
                                        if (kotlin.Result.isFailure-impl(obj2)) {
                                            obj2 = false;
                                        }
                                        java.lang.Boolean bool2 = (java.lang.Boolean) obj2;
                                        bool2.booleanValue();
                                        linkedHashMap2.put(obj3, bool2);
                                    }
                                    linkedHashMapEmptyMap = linkedHashMap;
                                }
                                return new com.shilapi.xcertplay.UsbPermissionSetup.Result(accessConnect, linkedHashMapEmptyMap, linkedHashSet);
                            }
                        }
                    }
                }
            } catch (java.lang.Throwable th5) {
                th = th5;
            }
            if (kotlin.Result.exceptionOrNull-impl(obj) != null) {
                kotlin.collections.CollectionsKt.addAll(linkedHashSet, com.shilapi.xcertplay.UsbPermissionSetup.Permission.getEntries());
            }
            synchronized (this.lock) {
                this.client = null;
                kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
            }
            if (isCancelled()) {
                linkedHashMapEmptyMap = kotlin.collections.MapsKt.emptyMap();
            } else {
                java.lang.Iterable entries2 = com.shilapi.xcertplay.UsbPermissionSetup.Permission.getEntries();
                linkedHashMap = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(entries2, 10)), 16));
                while (r4.hasNext()) {
                    java.util.LinkedHashMap linkedHashMap3 = linkedHashMap;
                    com.shilapi.xcertplay.UsbPermissionSetup.Permission permission3 = (com.shilapi.xcertplay.UsbPermissionSetup.Permission) obj3;
                    kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.UsbPermissionSetup.Operation operation3 = this;
                    java.lang.Boolean bool3 = (java.lang.Boolean) this.granted.invoke(permission3);
                    bool3.booleanValue();
                    obj2 = kotlin.Result.constructor-impl(bool3);
                    if (kotlin.Result.isFailure-impl(obj2)) {
                        obj2 = false;
                    }
                    java.lang.Boolean bool4 = (java.lang.Boolean) obj2;
                    bool4.booleanValue();
                    linkedHashMap3.put(obj3, bool4);
                }
                linkedHashMapEmptyMap = linkedHashMap;
            }
            return new com.shilapi.xcertplay.UsbPermissionSetup.Result(accessConnect, linkedHashMapEmptyMap, linkedHashSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpGrantAttachedHandsetBestEffort(android.content.Context context, com.shilapi.xcertplay.UsbPermissionSetup.Client client) {
        int i;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.UsbPermissionSetup usbPermissionSetup = this;
            if (com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.supported$default(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.INSTANCE, 0, 1, null)) {
                java.lang.String strAdbHelperClasspath = com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.adbHelperClasspath(context);
                java.lang.String str = !kotlin.text.StringsKt.isBlank(strAdbHelperClasspath) ? strAdbHelperClasspath : null;
                if (str != null && (i = context.getApplicationInfo().uid) >= 10000 && com.shilapi.xcertplay.UsbAttachAutoConnect.INSTANCE.fpHoldsAttachedHandset(context)) {
                    com.shilapi.xcertplay.transport.IphoneUsbAdbGrant iphoneUsbAdbGrant = com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.INSTANCE;
                    java.lang.String packageName = context.getPackageName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    kotlin.Result.constructor-impl(client.shell(iphoneUsbAdbGrant.command(str, packageName, i, 1452, -1)));
                }
            }
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String fpWithExitState(java.lang.String str) {
        return "( " + str + " ); result=$?; printf '\\nDIPLAY_PERMISSION_EXIT:%s\\n' \"$result\"";
    }

    private final java.lang.String quote(java.lang.String value) {
        return "'" + kotlin.text.StringsKt.replace$default(value, "'", "'\\''", false, 4, (java.lang.Object) null) + "'";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String command$common(com.shilapi.xcertplay.UsbPermissionSetup.Permission permission, java.lang.String packageName) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(permission, "permission");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (!new kotlin.text.Regex("[A-Za-z0-9_]+(?:\\.[A-Za-z0-9_]+)+").matches(packageName)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        java.lang.String strQuote = quote(packageName);
        int i = com.shilapi.xcertplay.UsbPermissionSetup.WhenMappings.$EnumSwitchMapping$0[permission.ordinal()];
        if (i == 1) {
            return "appops set " + strQuote + " GET_USAGE_STATS allow";
        }
        if (i == 2) {
            return "appops set " + strQuote + " SYSTEM_ALERT_WINDOW allow";
        }
        if (i != 3) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.trimIndent("current=$(settings get secure enabled_accessibility_services) || exit 1;\n                    case \"$current\" in null|\"\") current=\"\";; esac;\n                    case \"$current\" in *[!a-zA-Z0-9_./:$]*) exit 1;; esac;\n                    service=" + quote(packageName + "/com.shilapi.xcertplay.UsbAutoConfirmService") + ";\n                    case \":$current:\" in *\":$service:\"*) ;; *)\n                        if [ -n \"$current\" ]; then current=\"$current:$service\"; else current=\"$service\"; fi;;\n                    esac;\n                    settings put secure enabled_accessibility_services \"$current\" &&\n                    settings put secure accessibility_enabled 1"), "\n", " ", false, 4, (java.lang.Object) null);
    }

    public final java.lang.String fpCustomCommand(final java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "packageName");
        return kotlin.collections.CollectionsKt.joinToString$default(com.shilapi.xcertplay.UsbPermissionSetup.Permission.getEntries(), " && ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.UsbPermissionSetup$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.UsbPermissionSetup.manualCommand$lambda$3(str, (com.shilapi.xcertplay.UsbPermissionSetup.Permission) obj);
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence manualCommand$lambda$3(java.lang.String str, com.shilapi.xcertplay.UsbPermissionSetup.Permission permission) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(permission, com.shilapi.xcertplay.AppLocale.ITALIAN);
        com.shilapi.xcertplay.UsbPermissionSetup usbPermissionSetup = INSTANCE;
        return "adb shell " + usbPermissionSetup.quote(usbPermissionSetup.command$common(permission, str));
    }
}
