package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WifiScanPauseSession.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B=\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0001J\u0006\u0010\u0013\u001a\u00020\u0004J\u0006\u0010\u0014\u001a\u00020\u0004R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiScanPauseSession;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "setEnabled", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/network/WifiScanSwitchResult;", "loadJournal", "Lkotlin/Function0;", "saveJournal", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "owners", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pauseConfirmed", "acquire", "Lcom/shilapi/xcertplay/network/WifiScanPauseSession$Outcome;", "owner", "current", "release", "recover", "recoveryPending", "Outcome", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WifiScanPauseSession {

    @java.lang.Deprecated
    public static final java.lang.String CANCELLED = "cancelled";
    private static final com.shilapi.xcertplay.network.WifiScanPauseSession.Companion Companion = new com.shilapi.xcertplay.network.WifiScanPauseSession.Companion(null);

    @java.lang.Deprecated
    public static final java.lang.String JOURNAL_FAILED = "journal-failed";
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> loadJournal;
    private final java.util.Set<java.lang.Object> owners;
    private boolean pauseConfirmed;
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, java.lang.Boolean> saveJournal;
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, com.shilapi.xcertplay.network.WifiScanSwitchResult> setEnabled;

    /* JADX WARN: Multi-variable type inference failed */
    public WifiScanPauseSession(kotlin.jvm.functions.Function1<? super java.lang.Boolean, ? extends com.shilapi.xcertplay.network.WifiScanSwitchResult> function1, kotlin.jvm.functions.Function0<java.lang.Boolean> function0, kotlin.jvm.functions.Function1<? super java.lang.Boolean, java.lang.Boolean> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "setEnabled");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "loadJournal");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "saveJournal");
        this.setEnabled = function1;
        this.loadJournal = function0;
        this.saveJournal = function2;
        this.owners = new java.util.LinkedHashSet();
    }

    /* JADX INFO: compiled from: WifiScanPauseSession.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiScanPauseSession$Outcome;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "paused", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "reason", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ZLjava/lang/String;)V", "getPaused", "()Z", "getReason", "()Ljava/lang/String;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Outcome {
        private final boolean paused;
        private final java.lang.String reason;

        public Outcome(boolean z, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "reason");
            this.paused = z;
            this.reason = str;
        }

        /* JADX INFO: renamed from: fpFetchPaused, reason: from getter */
        public final boolean getPaused() {
            return this.paused;
        }

        public final java.lang.String getReason() {
            return this.reason;
        }
    }

    public final com.shilapi.xcertplay.network.WifiScanPauseSession.Outcome acquire(java.lang.Object owner, kotlin.jvm.functions.Function0<java.lang.Boolean> current) throws java.lang.Throwable {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(current, "current");
        boolean zBooleanValue = ((java.lang.Boolean) current.invoke()).booleanValue();
        java.lang.String reason = CANCELLED;
        boolean z = false;
        if (!zBooleanValue) {
            return new com.shilapi.xcertplay.network.WifiScanPauseSession.Outcome(false, CANCELLED);
        }
        this.owners.add(owner);
        if (this.pauseConfirmed) {
            return new com.shilapi.xcertplay.network.WifiScanPauseSession.Outcome(true, com.shilapi.xcertplay.network.WifiScanSwitchResult.DONE.getReason());
        }
        try {
            boolean zBooleanValue2 = ((java.lang.Boolean) this.loadJournal.invoke()).booleanValue();
            if (zBooleanValue2 || ((java.lang.Boolean) this.saveJournal.invoke(true)).booleanValue()) {
                java.lang.Object objInvoke = this.setEnabled.invoke(false);
                com.shilapi.xcertplay.network.WifiScanSwitchResult wifiScanSwitchResult = (com.shilapi.xcertplay.network.WifiScanSwitchResult) objInvoke;
                com.shilapi.xcertplay.network.WifiScanSwitchResult wifiScanSwitchResult2 = (com.shilapi.xcertplay.network.WifiScanSwitchResult) objInvoke;
                boolean z2 = wifiScanSwitchResult2 == com.shilapi.xcertplay.network.WifiScanSwitchResult.DONE || (wifiScanSwitchResult2 == com.shilapi.xcertplay.network.WifiScanSwitchResult.ALREADY_OFF && zBooleanValue2);
                this.pauseConfirmed = z2;
                boolean z3 = z2 && ((java.lang.Boolean) current.invoke()).booleanValue();
                try {
                    if (!this.pauseConfirmed && wifiScanSwitchResult2.getChangedNothing() && !zBooleanValue2) {
                        this.saveJournal.invoke(false);
                    }
                    if (!z3) {
                        this.owners.remove(owner);
                    }
                    if (z3) {
                        return new com.shilapi.xcertplay.network.WifiScanPauseSession.Outcome(true, com.shilapi.xcertplay.network.WifiScanSwitchResult.DONE.getReason());
                    }
                    if (!this.pauseConfirmed && (wifiScanSwitchResult == null || (reason = wifiScanSwitchResult.getReason()) == null)) {
                        reason = com.shilapi.xcertplay.network.WifiScanSwitchResult.UNKNOWN.getReason();
                    }
                    recover();
                    return new com.shilapi.xcertplay.network.WifiScanPauseSession.Outcome(false, reason);
                } catch (java.lang.Throwable th) {
                    z = z3;
                    th = th;
                    if (!z) {
                        this.owners.remove(owner);
                    }
                    throw th;
                }
            }
            com.shilapi.xcertplay.network.WifiScanPauseSession.Outcome outcome = new com.shilapi.xcertplay.network.WifiScanPauseSession.Outcome(false, JOURNAL_FAILED);
            this.owners.remove(owner);
            return outcome;
        } catch (java.lang.Throwable th2) {
            th = th2;
        }
    }

    public final boolean release(java.lang.Object owner) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        this.owners.remove(owner);
        return recover();
    }

    public final boolean recover() {
        if (!this.owners.isEmpty()) {
            return true;
        }
        this.pauseConfirmed = false;
        if (!((java.lang.Boolean) this.loadJournal.invoke()).booleanValue()) {
            return true;
        }
        if (this.setEnabled.invoke(true) != com.shilapi.xcertplay.network.WifiScanSwitchResult.DONE) {
            return false;
        }
        return ((java.lang.Boolean) this.saveJournal.invoke(false)).booleanValue();
    }

    public final boolean fpRescueQueued() {
        return this.owners.isEmpty() && ((java.lang.Boolean) this.loadJournal.invoke()).booleanValue();
    }

    /* JADX INFO: compiled from: WifiScanPauseSession.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiScanPauseSession$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "CANCELLED", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "JOURNAL_FAILED", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
