package com.shilapi.xcertplay;

/* JADX INFO: compiled from: UsbChargingCurrent.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/UsbChargingCurrent;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "milliAmps", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getKey", "()Ljava/lang/String;", "getMilliAmps", "()I", "NORMAL", "REDUCED", "LOW", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum UsbChargingCurrent {
    NORMAL("normal", com.shilapi.xcertplay.orchestration.CarPlayRuntimeConfig.DEFAULT_AVAILABLE_CURRENT_MILLI_AMPS),
    REDUCED("reduced", 1500),
    LOW("low", com.shilapi.xcertplay.settings.ZCarPlayDashboard.HERO_ART_MIN_WIDTH_DP);

    private final java.lang.String key;
    private final int milliAmps;
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.UsbChargingCurrent.Companion INSTANCE = new com.shilapi.xcertplay.UsbChargingCurrent.Companion(null);

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.UsbChargingCurrent> getEntries() {
        return $ENTRIES;
    }

    UsbChargingCurrent(java.lang.String str, int i) {
        this.key = str;
        this.milliAmps = i;
    }

    public final java.lang.String getKey() {
        return this.key;
    }

    public final int getMilliAmps() {
        return this.milliAmps;
    }

    /* JADX INFO: compiled from: UsbChargingCurrent.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/UsbChargingCurrent$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "fromKey", "Lcom/shilapi/xcertplay/UsbChargingCurrent;", "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.UsbChargingCurrent fromKey(java.lang.String key) {
            java.lang.Object next;
            java.util.Iterator it = com.shilapi.xcertplay.UsbChargingCurrent.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.UsbChargingCurrent) next).getKey(), key));
            com.shilapi.xcertplay.UsbChargingCurrent usbChargingCurrent = (com.shilapi.xcertplay.UsbChargingCurrent) next;
            return usbChargingCurrent == null ? com.shilapi.xcertplay.UsbChargingCurrent.NORMAL : usbChargingCurrent;
        }
    }
}
