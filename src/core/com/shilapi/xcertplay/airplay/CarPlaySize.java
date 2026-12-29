package com.shilapi.xcertplay.airplay;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.shilapi.xcertplay.airplay.CarPlaySize, still in use, count: 1, list:
  (r0v1 com.shilapi.xcertplay.airplay.CarPlaySize) from 0x0040: SPUT (r0v1 com.shilapi.xcertplay.airplay.CarPlaySize) (LINE:14) com.shilapi.xcertplay.airplay.CarPlaySize.DEFAULT com.shilapi.xcertplay.airplay.CarPlaySize
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: CarPlaySize.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlaySize;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "label", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "widthMillimeters", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getLabel", "()Ljava/lang/String;", "getWidthMillimeters", "()I", "LARGE", "MEDIUM", "SMALL", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlaySize {
    LARGE("Large", com.shilapi.xcertplay.transport.NcmUsbBridge.INBOUND_ACTIVE_WRITE_TIMEOUT_MILLIS),
    MEDIUM("Medium", 300),
    SMALL("Small", 350);

    private final java.lang.String label;
    private final int widthMillimeters;
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.airplay.CarPlaySize.Companion INSTANCE = new com.shilapi.xcertplay.airplay.CarPlaySize.Companion(null);
    private static final com.shilapi.xcertplay.airplay.CarPlaySize DEFAULT = new com.shilapi.xcertplay.airplay.CarPlaySize("Medium", 300);

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.airplay.CarPlaySize> getEntries() {
        return $ENTRIES;
    }

    public static com.shilapi.xcertplay.airplay.CarPlaySize valueOf(java.lang.String str) {
        return (com.shilapi.xcertplay.airplay.CarPlaySize) java.lang.Enum.valueOf(com.shilapi.xcertplay.airplay.CarPlaySize.class, str);
    }

    public static com.shilapi.xcertplay.airplay.CarPlaySize[] values() {
        return (com.shilapi.xcertplay.airplay.CarPlaySize[]) $VALUES.clone();
    }

    private CarPlaySize(java.lang.String str, int i) {
        super(str, i);
        this.label = str;
        this.widthMillimeters = i;
    }

    public final java.lang.String getLabel() {
        return this.label;
    }

    public final int getWidthMillimeters() {
        return this.widthMillimeters;
    }

    static {
    }

    /* JADX INFO: compiled from: CarPlaySize.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlaySize$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DEFAULT", "Lcom/shilapi/xcertplay/airplay/CarPlaySize;", "getDEFAULT", "()Lcom/shilapi/xcertplay/airplay/CarPlaySize;", "exact", "millimeters", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.airplay.CarPlaySize fpFetchBase() {
            return com.shilapi.xcertplay.airplay.CarPlaySize.DEFAULT;
        }

        public final com.shilapi.xcertplay.airplay.CarPlaySize exact(int millimeters) {
            java.lang.Object next;
            java.util.Iterator it = com.shilapi.xcertplay.airplay.CarPlaySize.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (((com.shilapi.xcertplay.airplay.CarPlaySize) next).getWidthMillimeters() == millimeters) {
                    return (com.shilapi.xcertplay.airplay.CarPlaySize) next;
                }
            }
            next = null;
            return (com.shilapi.xcertplay.airplay.CarPlaySize) next;
        }
    }
}
