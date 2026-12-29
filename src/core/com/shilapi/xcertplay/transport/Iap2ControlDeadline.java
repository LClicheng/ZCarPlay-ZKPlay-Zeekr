package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2ControlDeadline.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2ControlDeadline;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "clockNanos", "Lkotlin/Function0;", "<init>", "(JLkotlin/jvm/functions/Function0;)V", "unlimited", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "startedNanos", "authenticated", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "remainingMillis", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2ControlDeadline {
    public static final long HANDSHAKE_MILLIS = 60000;
    public static final long MAX_POLL_MILLIS = 30000;
    private boolean authenticated;
    private final kotlin.jvm.functions.Function0<java.lang.Long> clockNanos;
    private final long startedNanos;
    private final long timeoutMillis;
    private final boolean unlimited;

    public Iap2ControlDeadline(long j, kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "clockNanos");
        this.timeoutMillis = j;
        this.clockNanos = function0;
        this.unlimited = j == Long.MAX_VALUE;
        this.startedNanos = ((java.lang.Number) function0.invoke()).longValue();
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.transport.Iap2ControlDeadline$1, reason: invalid class name */
    /* JADX INFO: compiled from: Iap2ControlDeadline.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.transport.Iap2ControlDeadline.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.transport.Iap2ControlDeadline.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m715invoke() {
            return java.lang.Long.valueOf(java.lang.System.nanoTime());
        }
    }

    public /* synthetic */ Iap2ControlDeadline(long j, com.shilapi.xcertplay.transport.Iap2ControlDeadline.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? com.shilapi.xcertplay.transport.Iap2ControlDeadline.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final void fpOpAuthenticated() {
        this.authenticated = true;
    }

    public final long fpRemainingMs() {
        boolean z = this.unlimited;
        if (z && this.authenticated) {
            return 30000L;
        }
        long j = 1000000;
        long jCoerceAtLeast = ((z ? 60000L : this.timeoutMillis) * j) - kotlin.ranges.RangesKt.coerceAtLeast(((java.lang.Number) this.clockNanos.invoke()).longValue() - this.startedNanos, 0L);
        if (jCoerceAtLeast <= 0) {
            return 0L;
        }
        return kotlin.ranges.RangesKt.coerceAtMost((jCoerceAtLeast + ((long) 999999)) / j, 30000L);
    }
}
