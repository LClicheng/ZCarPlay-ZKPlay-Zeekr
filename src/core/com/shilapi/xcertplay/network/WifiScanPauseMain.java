package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WifiScanPauseMain.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0007¢\u0006\u0002\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0002¢\u0006\u0002\u0010\u0013J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiScanPauseMain;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PAUSE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RESTORE", "DEADLINE_MS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ROOT_UID", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SHELL_UID", "main", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "args", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([Ljava/lang/String;)V", "execute", "Lcom/shilapi/xcertplay/network/WifiScanSwitchResult;", "([Ljava/lang/String;)Lcom/shilapi/xcertplay/network/WifiScanSwitchResult;", "connect", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WifiScanPauseMain {
    private static final long DEADLINE_MS = 12000;
    public static final com.shilapi.xcertplay.network.WifiScanPauseMain INSTANCE = new com.shilapi.xcertplay.network.WifiScanPauseMain();
    public static final java.lang.String PAUSE = "pause";
    public static final java.lang.String RESTORE = "restore";
    private static final int ROOT_UID = 0;
    private static final int SHELL_UID = 2000;

    private WifiScanPauseMain() {
    }

    @kotlin.jvm.JvmStatic
    public static final void main(java.lang.String[] args) {
        com.shilapi.xcertplay.network.WifiScanSwitchResult wifiScanSwitchResultExecute;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(args, "args");
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.WifiScanPauseMain$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws java.lang.InterruptedException {
                com.shilapi.xcertplay.network.WifiScanPauseMain.main$lambda$0();
            }
        }, "wifi-scan-helper-deadline");
        thread.setDaemon(true);
        thread.start();
        try {
            wifiScanSwitchResultExecute = INSTANCE.execute(args);
        } catch (java.lang.Throwable unused) {
            wifiScanSwitchResultExecute = com.shilapi.xcertplay.network.WifiScanSwitchResult.UNKNOWN;
        }
        java.lang.System.out.println((java.lang.Object) ("DIPLAY_WIFI_SCAN_V1|" + wifiScanSwitchResultExecute.name()));
        java.lang.System.exit(0);
        throw new java.lang.RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void main$lambda$0() throws java.lang.InterruptedException {
        java.lang.Thread.sleep(12000L);
        java.lang.System.exit(2);
        throw new java.lang.RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    private final com.shilapi.xcertplay.network.WifiScanSwitchResult execute(java.lang.String[] args) {
        java.lang.Object obj;
        int iMyUid = android.os.Process.myUid();
        if (iMyUid != 2000 && iMyUid != 0) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (args.length != 1 || !kotlin.collections.SetsKt.setOf(new java.lang.String[]{PAUSE, RESTORE}).contains(args[0])) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.WifiScanPauseMain wifiScanPauseMain = this;
            obj = kotlin.Result.constructor-impl(connect());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.Object obj2 = obj;
        return obj2 == null ? com.shilapi.xcertplay.network.WifiScanSwitchResult.UNSUPPORTED : new com.shilapi.xcertplay.network.WifiAutojoinSwitch(obj2, null, 0L, 6, null).set(kotlin.jvm.internal.Intrinsics.areEqual(args[0], RESTORE));
    }

    private final java.lang.Object connect() throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        java.lang.Object objInvoke = java.lang.Class.forName("android.os.ServiceManager").getMethod("getService", java.lang.String.class).invoke(null, "wifi");
        android.os.IBinder iBinder = objInvoke instanceof android.os.IBinder ? (android.os.IBinder) objInvoke : null;
        if (iBinder == null) {
            return null;
        }
        return java.lang.Class.forName("android.net.wifi.IWifiManager$Stub").getMethod("asInterface", android.os.IBinder.class).invoke(null, iBinder);
    }
}
