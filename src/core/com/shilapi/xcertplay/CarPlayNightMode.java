package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayNightMode.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayNightMode;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "SYSTEM", "AMBIENT", "DAY", "NIGHT", "SCHEDULE", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum CarPlayNightMode {
    SYSTEM(com.shilapi.xcertplay.AppLocale.SYSTEM),
    AMBIENT("ambient"),
    DAY("day"),
    NIGHT("night"),
    SCHEDULE("schedule");

    private final java.lang.String key;
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.CarPlayNightMode.Companion INSTANCE = new com.shilapi.xcertplay.CarPlayNightMode.Companion(null);

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.CarPlayNightMode> getEntries() {
        return $ENTRIES;
    }

    CarPlayNightMode(java.lang.String str) {
        this.key = str;
    }

    public final java.lang.String getKey() {
        return this.key;
    }

    /* JADX INFO: compiled from: CarPlayNightMode.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayNightMode$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "fromKey", "Lcom/shilapi/xcertplay/CarPlayNightMode;", "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.CarPlayNightMode fromKey(java.lang.String key) {
            java.lang.Object next;
            java.util.Iterator it = com.shilapi.xcertplay.CarPlayNightMode.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.CarPlayNightMode) next).getKey(), key));
            com.shilapi.xcertplay.CarPlayNightMode carPlayNightMode = (com.shilapi.xcertplay.CarPlayNightMode) next;
            return carPlayNightMode == null ? com.shilapi.xcertplay.CarPlayNightMode.SYSTEM : carPlayNightMode;
        }
    }
}
