package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayBootstrap.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eJ\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eJ\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/DefaultConnectionMode;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "LAST_USED", "WIRELESS", "USB", "WIRELESS_ONLY", "USB_ONLY", "allowsUsb", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getAllowsUsb", "()Z", "allowsWireless", "getAllowsWireless", "allows", "wireless", "constrain", "requestedWireless", "lastUsedWireless", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum DefaultConnectionMode {
    LAST_USED("last_used"),
    WIRELESS("wireless"),
    USB("usb"),
    WIRELESS_ONLY("wireless_only"),
    USB_ONLY("usb_only");

    private final java.lang.String key;
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.DefaultConnectionMode.Companion INSTANCE = new com.shilapi.xcertplay.DefaultConnectionMode.Companion(null);

    /* JADX INFO: compiled from: DiPlayBootstrap.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.DefaultConnectionMode.values().length];
            try {
                iArr[com.shilapi.xcertplay.DefaultConnectionMode.LAST_USED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.DefaultConnectionMode.WIRELESS.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.DefaultConnectionMode.WIRELESS_ONLY.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.shilapi.xcertplay.DefaultConnectionMode.USB.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.shilapi.xcertplay.DefaultConnectionMode.USB_ONLY.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.DefaultConnectionMode> getEntries() {
        return $ENTRIES;
    }

    DefaultConnectionMode(java.lang.String str) {
        this.key = str;
    }

    public final java.lang.String getKey() {
        return this.key;
    }

    public final boolean getAllowsUsb() {
        return this != WIRELESS_ONLY;
    }

    public final boolean getAllowsWireless() {
        return this != USB_ONLY;
    }

    public final boolean allows(boolean wireless) {
        return wireless ? getAllowsWireless() : getAllowsUsb();
    }

    public final boolean constrain(boolean requestedWireless) {
        if (allows(requestedWireless)) {
            return requestedWireless;
        }
        return !requestedWireless;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean wireless(boolean lastUsedWireless) throws kotlin.NoWhenBranchMatchedException {
        int i = com.shilapi.xcertplay.DefaultConnectionMode.WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return lastUsedWireless;
        }
        if (i == 2 || i == 3) {
            return true;
        }
        if (i == 4 || i == 5) {
            return false;
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    /* JADX INFO: compiled from: DiPlayBootstrap.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/DefaultConnectionMode$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "fromKey", "Lcom/shilapi/xcertplay/DefaultConnectionMode;", "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.DefaultConnectionMode fromKey(java.lang.String key) {
            java.lang.Object next;
            java.util.Iterator it = com.shilapi.xcertplay.DefaultConnectionMode.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.DefaultConnectionMode) next).getKey(), key));
            com.shilapi.xcertplay.DefaultConnectionMode defaultConnectionMode = (com.shilapi.xcertplay.DefaultConnectionMode) next;
            return defaultConnectionMode == null ? com.shilapi.xcertplay.DefaultConnectionMode.LAST_USED : defaultConnectionMode;
        }
    }
}
