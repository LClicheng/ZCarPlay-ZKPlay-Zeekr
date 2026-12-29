package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarHotspotSetup.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ&\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\b\u001a\u00020\tJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/CarHotspotSetup;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "check", "Lcom/shilapi/xcertplay/adb/LocalAdb$Access;", "context", "Landroid/content/Context;", "adb", "Lcom/shilapi/xcertplay/adb/LocalAdb;", "grant", "permissions", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/CarHotspotSetup$Permission;", "shouldStartOnLaunch", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hasSession", "Permission", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarHotspotSetup {
    public static final com.shilapi.xcertplay.CarHotspotSetup INSTANCE = new com.shilapi.xcertplay.CarHotspotSetup();

    private CarHotspotSetup() {
    }

    /* JADX INFO: compiled from: CarHotspotSetup.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/CarHotspotSetup$Permission;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "appOp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAppOp", "()Ljava/lang/String;", "HOTSPOT", "BOOT_LAUNCH", "granted", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Permission {
        HOTSPOT("WRITE_SETTINGS"),
        BOOT_LAUNCH("SYSTEM_ALERT_WINDOW");

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());
        private final java.lang.String appOp;

        /* JADX INFO: compiled from: CarHotspotSetup.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[com.shilapi.xcertplay.CarHotspotSetup.Permission.values().length];
                try {
                    iArr[com.shilapi.xcertplay.CarHotspotSetup.Permission.HOTSPOT.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[com.shilapi.xcertplay.CarHotspotSetup.Permission.BOOT_LAUNCH.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.CarHotspotSetup.Permission> getEntries() {
            return $ENTRIES;
        }

        Permission(java.lang.String str) {
            this.appOp = str;
        }

        public final java.lang.String getAppOp() {
            return this.appOp;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final boolean granted(android.content.Context context) throws kotlin.NoWhenBranchMatchedException {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            int i = com.shilapi.xcertplay.CarHotspotSetup.Permission.WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return android.provider.Settings.System.canWrite(context);
            }
            if (i != 2) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            return android.provider.Settings.canDrawOverlays(context);
        }
    }

    public static /* synthetic */ com.shilapi.xcertplay.adb.LocalAdb.Access check$default(com.shilapi.xcertplay.CarHotspotSetup carHotspotSetup, android.content.Context context, com.shilapi.xcertplay.adb.LocalAdb localAdb, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            localAdb = new com.shilapi.xcertplay.adb.LocalAdb(com.shilapi.xcertplay.adb.AdbKeys.INSTANCE.load(context), null, 0, 6, null);
        }
        return carHotspotSetup.check(context, localAdb);
    }

    public final com.shilapi.xcertplay.adb.LocalAdb.Access check(android.content.Context context, com.shilapi.xcertplay.adb.LocalAdb adb) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(adb, "adb");
        com.shilapi.xcertplay.adb.LocalAdb localAdb = adb;
        try {
            com.shilapi.xcertplay.adb.LocalAdb.Access accessConnect = localAdb.connect(false);
            kotlin.io.CloseableKt.closeFinally(localAdb, (java.lang.Throwable) null);
            return accessConnect;
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(localAdb, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ com.shilapi.xcertplay.adb.LocalAdb.Access grant$default(com.shilapi.xcertplay.CarHotspotSetup carHotspotSetup, android.content.Context context, java.util.List list, com.shilapi.xcertplay.adb.LocalAdb localAdb, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            localAdb = new com.shilapi.xcertplay.adb.LocalAdb(com.shilapi.xcertplay.adb.AdbKeys.INSTANCE.load(context), null, 0, 6, null);
        }
        return carHotspotSetup.grant(context, list, localAdb);
    }

    public final com.shilapi.xcertplay.adb.LocalAdb.Access grant(android.content.Context context, java.util.List<? extends com.shilapi.xcertplay.CarHotspotSetup.Permission> permissions, com.shilapi.xcertplay.adb.LocalAdb adb) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(permissions, "permissions");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(adb, "adb");
        com.shilapi.xcertplay.adb.LocalAdb localAdb = adb;
        try {
            com.shilapi.xcertplay.adb.LocalAdb localAdb2 = localAdb;
            com.shilapi.xcertplay.adb.LocalAdb.Access accessConnect = localAdb2.connect(true);
            com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-ADB", "switch connection: " + accessConnect);
            if (accessConnect == com.shilapi.xcertplay.adb.LocalAdb.Access.READY) {
                for (com.shilapi.xcertplay.CarHotspotSetup.Permission permission : permissions) {
                    if (!permission.granted(context)) {
                        com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-ADB", "request permission: " + permission.getAppOp());
                        localAdb2.shell("appops set " + context.getPackageName() + " " + permission.getAppOp() + " allow");
                    }
                    boolean zGranted = permission.granted(context);
                    com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-ADB", "permission " + permission.getAppOp() + ": granted=" + zGranted);
                    if (!zGranted) {
                        break;
                    }
                }
            }
            kotlin.io.CloseableKt.closeFinally(localAdb, (java.lang.Throwable) null);
            return accessConnect;
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(localAdb, th);
                throw th2;
            }
        }
    }

    public final boolean fpShouldLaunchOnLaunch(android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return !z && com.shilapi.xcertplay.network.CarHotspotSettings.INSTANCE.fpShouldActivate(context, com.shilapi.xcertplay.DiPlayPreferences.INSTANCE.fpUpcomingConnRadio(context), com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullRadioApProfile(context)) && com.shilapi.xcertplay.orchestration.ManualHotspotValidation.INSTANCE.error(com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullCustomApSsid(context), com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullCustomApPassphrase(context)) == null;
    }
}
