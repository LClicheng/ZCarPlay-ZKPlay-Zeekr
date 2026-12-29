package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: LocalAdbShell.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0003J'\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017J\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/hud/LocalAdbShell;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "tag", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "adb", "Lcom/shilapi/xcertplay/adb/LocalAdb;", "retryAtMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "unavailableLogged", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "Lcom/shilapi/xcertplay/adb/LocalAdb$Access;", "lastAccess", "getLastAccess", "()Lcom/shilapi/xcertplay/adb/LocalAdb$Access;", "run", "context", "Landroid/content/Context;", "command", "readTimeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/String;", "close", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocalAdbShell {
    private static final com.shilapi.xcertplay.hud.LocalAdbShell.Companion Companion = new com.shilapi.xcertplay.hud.LocalAdbShell.Companion(null);

    @java.lang.Deprecated
    public static final long RETRY_MILLIS = 30000;
    private com.shilapi.xcertplay.adb.LocalAdb adb;
    private volatile com.shilapi.xcertplay.adb.LocalAdb.Access lastAccess;
    private long retryAtMillis;
    private final java.lang.String tag;
    private boolean unavailableLogged;

    public LocalAdbShell(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "tag");
        this.tag = str;
    }

    /* JADX INFO: renamed from: fpFetchFinalAccess, reason: from getter */
    public final com.shilapi.xcertplay.adb.LocalAdb.Access getLastAccess() {
        return this.lastAccess;
    }

    public final synchronized java.lang.String run(android.content.Context context, java.lang.String command) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(command, "command");
        return run(context, command, null);
    }

    public final synchronized java.lang.String run(android.content.Context context, java.lang.String command, java.lang.Integer readTimeoutMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(command, "command");
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        if (jElapsedRealtime < this.retryAtMillis) {
            return null;
        }
        com.shilapi.xcertplay.adb.LocalAdb localAdb = this.adb;
        if (localAdb == null) {
            com.shilapi.xcertplay.adb.LocalAdb localAdb2 = new com.shilapi.xcertplay.adb.LocalAdb(com.shilapi.xcertplay.adb.AdbKeys.INSTANCE.load(context), null, 0, 6, null);
            this.adb = localAdb2;
            localAdb = localAdb2;
        }
        com.shilapi.xcertplay.adb.LocalAdb.Access accessConnect = localAdb.connect(false);
        this.lastAccess = accessConnect;
        if (accessConnect != com.shilapi.xcertplay.adb.LocalAdb.Access.READY) {
            this.retryAtMillis = jElapsedRealtime + 30000;
            if (!this.unavailableLogged) {
                this.unavailableLogged = true;
                com.shilapi.xcertplay.DiagnosticLog.w(this.tag, "ADB access " + accessConnect);
            }
            return null;
        }
        this.unavailableLogged = false;
        return readTimeoutMillis == null ? localAdb.shell(command) : localAdb.shell(command, readTimeoutMillis.intValue());
    }

    public final synchronized void close() {
        com.shilapi.xcertplay.adb.LocalAdb localAdb = this.adb;
        if (localAdb != null) {
            localAdb.close();
        }
        this.adb = null;
    }

    /* JADX INFO: compiled from: LocalAdbShell.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/hud/LocalAdbShell$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "RETRY_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
