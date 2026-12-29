package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2RxLog.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2RxLog;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "first", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "every", "<init>", "(II)V", "counts", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "line", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "messageId", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2RxLog {
    private static final com.shilapi.xcertplay.transport.Iap2RxLog.Companion Companion = new com.shilapi.xcertplay.transport.Iap2RxLog.Companion(null);
    private static final java.util.Set<java.lang.Integer> PERIODIC = kotlin.collections.SetsKt.setOf(new java.lang.Integer[]{20481, java.lang.Integer.valueOf(com.shilapi.xcertplay.hud.RouteGuidanceState.ROUTE_GUIDANCE_UPDATE)});
    private final java.util.HashMap<java.lang.Integer, java.lang.Integer> counts;
    private final int every;
    private final int first;

    /* JADX WARN: Illegal instructions before constructor call */
    public Iap2RxLog() {
        int i = 0;
        this(i, i, 3, null);
    }

    public Iap2RxLog(int i, int i2) {
        this.first = i;
        this.every = i2;
        this.counts = new java.util.HashMap<>();
    }

    public /* synthetic */ Iap2RxLog(int i, int i2, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 5 : i, (i3 & 2) != 0 ? 100 : i2);
    }

    public final java.lang.String line(int messageId) {
        java.lang.String string = java.lang.Integer.toString(messageId, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        java.lang.String str = "0x" + kotlin.text.StringsKt.padStart(string, 4, '0');
        if (!PERIODIC.contains(java.lang.Integer.valueOf(messageId))) {
            return "iap2 rx=" + str;
        }
        java.lang.Integer num = this.counts.get(java.lang.Integer.valueOf(messageId));
        int iIntValue = (num != null ? num.intValue() : 0) + 1;
        this.counts.put(java.lang.Integer.valueOf(messageId), java.lang.Integer.valueOf(iIntValue));
        if (iIntValue <= this.first) {
            return "iap2 rx=" + str;
        }
        if (iIntValue % this.every != 0) {
            return null;
        }
        return "iap2 rx=" + str + " count=" + iIntValue;
    }

    /* JADX INFO: compiled from: Iap2RxLog.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2RxLog$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PERIODIC", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getPERIODIC", "()Ljava/util/Set;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.util.Set<java.lang.Integer> fpFetchPeriodic() {
            return com.shilapi.xcertplay.transport.Iap2RxLog.PERIODIC;
        }
    }
}
