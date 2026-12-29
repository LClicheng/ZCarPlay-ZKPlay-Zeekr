package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2WirelessControlClient.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u000b\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0005J\u0016\u0010\r\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0005R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/transport/WirelessControlDeadline;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nowNanos", "Lkotlin/Function0;", "<init>", "(JLkotlin/jvm/functions/Function0;)V", "extendedForLiveSession", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deadlineNanos", "remainingMillis", "keepAlive", "requireRemaining", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WirelessControlDeadline {
    private static final com.shilapi.xcertplay.transport.WirelessControlDeadline.Companion Companion = new com.shilapi.xcertplay.transport.WirelessControlDeadline.Companion(null);

    @java.lang.Deprecated
    public static final long MAX_POLL_MILLIS = 300000;

    @java.lang.Deprecated
    public static final long NANOS_PER_MILLISECOND = 1000000;
    private final long deadlineNanos;
    private boolean extendedForLiveSession;
    private final kotlin.jvm.functions.Function0<java.lang.Long> nowNanos;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean remainingMillis$lambda$0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean requireRemaining$lambda$1() {
        return false;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.transport.WirelessControlDeadline$1, reason: invalid class name */
    /* JADX INFO: compiled from: Iap2WirelessControlClient.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.transport.WirelessControlDeadline.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.transport.WirelessControlDeadline.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m750invoke() {
            return java.lang.Long.valueOf(java.lang.System.nanoTime());
        }
    }

    public WirelessControlDeadline(long j, kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "nowNanos");
        this.nowNanos = function0;
        long j2 = Long.MAX_VALUE;
        if (j != Long.MAX_VALUE) {
            long jLongValue = ((java.lang.Number) function0.invoke()).longValue();
            long j3 = j * 1000000;
            if (jLongValue <= Long.MAX_VALUE - j3) {
                j2 = jLongValue + j3;
            }
        }
        this.deadlineNanos = j2;
    }

    public /* synthetic */ WirelessControlDeadline(long j, com.shilapi.xcertplay.transport.WirelessControlDeadline.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? com.shilapi.xcertplay.transport.WirelessControlDeadline.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ long remainingMillis$default(com.shilapi.xcertplay.transport.WirelessControlDeadline wirelessControlDeadline, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            function0 = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.WirelessControlDeadline$$ExternalSyntheticLambda1
                public final java.lang.Object invoke() {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.transport.WirelessControlDeadline.remainingMillis$lambda$0());
                }
            };
        }
        return wirelessControlDeadline.fpRemainingMs(function0);
    }

    public final long fpRemainingMs(kotlin.jvm.functions.Function0<java.lang.Boolean> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "keepAlive");
        if (this.extendedForLiveSession) {
            return ((java.lang.Boolean) function0.invoke()).booleanValue() ? 300000L : 0L;
        }
        long j = this.deadlineNanos;
        if (j == Long.MAX_VALUE) {
            return 300000L;
        }
        long jLongValue = j - ((java.lang.Number) this.nowNanos.invoke()).longValue();
        if (jLongValue <= 0) {
            if (!((java.lang.Boolean) function0.invoke()).booleanValue()) {
                return 0L;
            }
            this.extendedForLiveSession = true;
            return 300000L;
        }
        return java.lang.Math.min(300000L, (jLongValue + 999999) / 1000000);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ long requireRemaining$default(com.shilapi.xcertplay.transport.WirelessControlDeadline wirelessControlDeadline, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            function0 = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.WirelessControlDeadline$$ExternalSyntheticLambda0
                public final java.lang.Object invoke() {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.transport.WirelessControlDeadline.requireRemaining$lambda$1());
                }
            };
        }
        return wirelessControlDeadline.fpOpRequireRemaining(function0);
    }

    public final long fpOpRequireRemaining(kotlin.jvm.functions.Function0<java.lang.Boolean> function0) throws com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "keepAlive");
        long jFpRemainingMs = fpRemainingMs(function0);
        if (jFpRemainingMs != 0) {
            return jFpRemainingMs;
        }
        throw new com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut("Timed out during wireless iAP2 control bring-up", null, 2, null);
    }

    /* JADX INFO: compiled from: Iap2WirelessControlClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/transport/WirelessControlDeadline$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "NANOS_PER_MILLISECOND", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_POLL_MILLIS", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
