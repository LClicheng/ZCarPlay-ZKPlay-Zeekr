package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SettingsReadiness.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/SettingsReadiness;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "SETUP_ERROR", "CONNECTED", "CONNECTING", "CHOOSE_IPHONE", "HOTSPOT_SETUP", "READY_WIRELESS", "READY_USB", "needsAction", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getNeedsAction", "()Z", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum SettingsReadiness {
    SETUP_ERROR,
    CONNECTED,
    CONNECTING,
    CHOOSE_IPHONE,
    HOTSPOT_SETUP,
    READY_WIRELESS,
    READY_USB;

    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.SettingsReadiness.Companion INSTANCE = new com.shilapi.xcertplay.SettingsReadiness.Companion(null);

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.SettingsReadiness> getEntries() {
        return $ENTRIES;
    }

    public final boolean getNeedsAction() {
        return this == SETUP_ERROR || this == CHOOSE_IPHONE || this == HOTSPOT_SETUP;
    }

    /* JADX INFO: compiled from: SettingsReadiness.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/SettingsReadiness$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "of", "Lcom/shilapi/xcertplay/SettingsReadiness;", "setupError", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "active", "running", "wireless", "phoneChosen", "hotspotSetupNeeded", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ com.shilapi.xcertplay.SettingsReadiness of$default(com.shilapi.xcertplay.SettingsReadiness.Companion companion, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, java.lang.Object obj) {
            if ((i & 32) != 0) {
                z6 = false;
            }
            return companion.of(z, z2, z3, z4, z5, z6);
        }

        public final com.shilapi.xcertplay.SettingsReadiness of(boolean setupError, boolean active, boolean running, boolean wireless, boolean phoneChosen, boolean hotspotSetupNeeded) {
            if (setupError) {
                return com.shilapi.xcertplay.SettingsReadiness.SETUP_ERROR;
            }
            if (active) {
                return com.shilapi.xcertplay.SettingsReadiness.CONNECTED;
            }
            if (running) {
                return com.shilapi.xcertplay.SettingsReadiness.CONNECTING;
            }
            if (wireless && !phoneChosen) {
                return com.shilapi.xcertplay.SettingsReadiness.CHOOSE_IPHONE;
            }
            if (wireless && hotspotSetupNeeded) {
                return com.shilapi.xcertplay.SettingsReadiness.HOTSPOT_SETUP;
            }
            if (wireless) {
                return com.shilapi.xcertplay.SettingsReadiness.READY_WIRELESS;
            }
            return com.shilapi.xcertplay.SettingsReadiness.READY_USB;
        }
    }
}
