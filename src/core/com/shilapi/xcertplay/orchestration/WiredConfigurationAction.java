package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: WiredConfigurationAction.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/WiredConfigurationAction;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "diagnostic", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDiagnostic", "()Ljava/lang/String;", "USE", "USE_WITHOUT_APPLE_ETHERNET", "REQUEST_TRANSITION", "REJECT", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum WiredConfigurationAction {
    USE("reuse-descriptors"),
    USE_WITHOUT_APPLE_ETHERNET("reuse-without-apple-ethernet"),
    REQUEST_TRANSITION("request-transition"),
    REJECT("reject-missing-configuration");

    private final java.lang.String diagnostic;
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.orchestration.WiredConfigurationAction.Companion INSTANCE = new com.shilapi.xcertplay.orchestration.WiredConfigurationAction.Companion(null);

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.orchestration.WiredConfigurationAction> getEntries() {
        return $ENTRIES;
    }

    WiredConfigurationAction(java.lang.String str) {
        this.diagnostic = str;
    }

    public final java.lang.String getDiagnostic() {
        return this.diagnostic;
    }

    /* JADX INFO: compiled from: WiredConfigurationAction.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0007J \u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/WiredConfigurationAction$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "choose", "Lcom/shilapi/xcertplay/orchestration/WiredConfigurationAction;", "found", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "carPlayMode", "transitionsTried", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maximumTransitions", "sessionAlreadyStarted", "fallbackAfterRejection", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean fpDegradeAfterRejection(boolean z, boolean z2, boolean z3) {
            if (z) {
                return !z2 || z3;
            }
            return false;
        }

        private Companion() {
        }

        public static /* synthetic */ com.shilapi.xcertplay.orchestration.WiredConfigurationAction choose$default(com.shilapi.xcertplay.orchestration.WiredConfigurationAction.Companion companion, boolean z, boolean z2, int i, int i2, boolean z3, int i3, java.lang.Object obj) {
            if ((i3 & 16) != 0) {
                z3 = false;
            }
            return companion.choose(z, z2, i, i2, z3);
        }

        public final com.shilapi.xcertplay.orchestration.WiredConfigurationAction choose(boolean found, boolean carPlayMode, int transitionsTried, int maximumTransitions, boolean sessionAlreadyStarted) {
            if (found && carPlayMode && sessionAlreadyStarted && transitionsTried == 0) {
                return com.shilapi.xcertplay.orchestration.WiredConfigurationAction.REQUEST_TRANSITION;
            }
            if (found && carPlayMode) {
                return com.shilapi.xcertplay.orchestration.WiredConfigurationAction.USE;
            }
            if (found && transitionsTried > 0) {
                return com.shilapi.xcertplay.orchestration.WiredConfigurationAction.USE_WITHOUT_APPLE_ETHERNET;
            }
            if (transitionsTried < maximumTransitions) {
                return com.shilapi.xcertplay.orchestration.WiredConfigurationAction.REQUEST_TRANSITION;
            }
            return com.shilapi.xcertplay.orchestration.WiredConfigurationAction.REJECT;
        }

        public static /* synthetic */ boolean fallbackAfterRejection$default(com.shilapi.xcertplay.orchestration.WiredConfigurationAction.Companion companion, boolean z, boolean z2, boolean z3, int i, java.lang.Object obj) {
            if ((i & 4) != 0) {
                z3 = false;
            }
            return companion.fpDegradeAfterRejection(z, z2, z3);
        }
    }
}
