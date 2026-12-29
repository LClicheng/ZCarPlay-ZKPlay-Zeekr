package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2LocationClient.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u0005J\u001a\u0010\u0015\u001a\u00020\u00072\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u0005J\b\u0010\u0016\u001a\u00020\nH\u0002J\u000e\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nJ\b\u0010\u0019\u001a\u00020\nH\u0002J\u001c\u0010\u001a\u001a\u00020\u00072\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u0005H\u0002J\b\u0010\u001b\u001a\u00020\u000eH\u0002J\u001c\u0010\u001c\u001a\u00020\u00072\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u0005H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LocationReporter;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "provider", "Lcom/shilapi/xcertplay/transport/Iap2LocationProvider;", "onProgress", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nanoTime", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/transport/Iap2LocationProvider;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "active", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sentLogged", "lastAttemptNanos", "handle", "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "send", "tick", "repeatMillis", "pollTimeout", "remainingMillis", "sinceAttemptMillis", "start", "startProvider", "sendLatest", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2LocationReporter {
    private static final com.shilapi.xcertplay.transport.Iap2LocationReporter.Companion Companion = new com.shilapi.xcertplay.transport.Iap2LocationReporter.Companion(null);

    @java.lang.Deprecated
    public static final long POLL_INTERVAL_MILLIS = 1000;

    @java.lang.Deprecated
    public static final long REPEAT_WITHOUT_NEW_FIX_MILLIS = 1500;
    private boolean active;
    private long lastAttemptNanos;
    private final kotlin.jvm.functions.Function0<java.lang.Long> nanoTime;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onProgress;
    private final com.shilapi.xcertplay.transport.Iap2LocationProvider provider;
    private boolean sentLogged;

    /* JADX WARN: Multi-variable type inference failed */
    public Iap2LocationReporter(com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onProgress");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "nanoTime");
        this.provider = iap2LocationProvider;
        this.onProgress = function1;
        this.nanoTime = function0;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.transport.Iap2LocationReporter$1, reason: invalid class name */
    /* JADX INFO: compiled from: Iap2LocationClient.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.transport.Iap2LocationReporter.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.transport.Iap2LocationReporter.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m722invoke() {
            return java.lang.Long.valueOf(java.lang.System.nanoTime());
        }
    }

    public /* synthetic */ Iap2LocationReporter(com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider, kotlin.jvm.functions.Function1 function1, com.shilapi.xcertplay.transport.Iap2LocationReporter.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(iap2LocationProvider, function1, (i & 4) != 0 ? com.shilapi.xcertplay.transport.Iap2LocationReporter.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final boolean handle(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> send) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(send, "send");
        int messageId = frame.getMessageId();
        if (messageId != 65530) {
            if (messageId != 65532) {
                return false;
            }
            this.onProgress.invoke("iap2 rx=0xfffc stop-location-information");
            this.active = false;
            this.sentLogged = false;
            com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider = this.provider;
            if (iap2LocationProvider != null) {
                iap2LocationProvider.stop();
            }
            return true;
        }
        java.util.Set<java.lang.Integer> setFpOpRequestedComponents = com.shilapi.xcertplay.transport.Iap2LocationMessages.INSTANCE.fpOpRequestedComponents(frame);
        this.onProgress.invoke("iap2 rx=0xfffa start-location-information components=" + setFpOpRequestedComponents);
        com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider2 = this.provider;
        if (iap2LocationProvider2 != null) {
            iap2LocationProvider2.onRequested(setFpOpRequestedComponents);
        }
        start(send);
        return true;
    }

    public final void tick(kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> send) {
        com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(send, "send");
        if (this.active) {
            if (fpSinceAttemptMs() >= fpRepeatMs() || ((iap2LocationProvider = this.provider) != null && iap2LocationProvider.hasNewFix())) {
                fpTransmitNewest(send);
            }
        }
    }

    private final long fpRepeatMs() {
        com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider = this.provider;
        return (iap2LocationProvider != null ? iap2LocationProvider.getNewFixPollMillis() : null) != null ? 1500L : 1000L;
    }

    public final long fpSampleDeadline(long j) {
        java.lang.Long newFixPollMillis;
        if (!this.active) {
            return j;
        }
        long jCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(fpRepeatMs() - fpSinceAttemptMs(), 1L);
        com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider = this.provider;
        return java.lang.Math.min(j, java.lang.Math.min(jCoerceAtLeast, (iap2LocationProvider == null || (newFixPollMillis = iap2LocationProvider.getNewFixPollMillis()) == null) ? jCoerceAtLeast : newFixPollMillis.longValue()));
    }

    private final long fpSinceAttemptMs() {
        return (((java.lang.Number) this.nanoTime.invoke()).longValue() - this.lastAttemptNanos) / ((long) 1000000);
    }

    private final void start(kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> send) {
        boolean zFpLaunchSrc = fpLaunchSrc();
        this.active = zFpLaunchSrc;
        this.sentLogged = false;
        if (zFpLaunchSrc) {
            fpTransmitNewest(send);
        }
    }

    private final boolean fpLaunchSrc() {
        com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider = this.provider;
        if (iap2LocationProvider == null) {
            return false;
        }
        try {
            boolean zStart = iap2LocationProvider.start();
            if (!zStart) {
                this.onProgress.invoke("iap2 location provider did not start");
            }
            return zStart;
        } catch (java.lang.Exception e) {
            this.onProgress.invoke("iap2 location provider start failed: " + e.getMessage());
            return false;
        }
    }

    private final void fpTransmitNewest(kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> function1) {
        java.lang.String strLatestNmea;
        this.lastAttemptNanos = ((java.lang.Number) this.nanoTime.invoke()).longValue();
        com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider = this.provider;
        if (iap2LocationProvider == null || (strLatestNmea = iap2LocationProvider.latestNmea()) == null) {
            return;
        }
        for (java.lang.String str : com.shilapi.xcertplay.transport.Iap2LocationMessages.INSTANCE.sentences$shared(strLatestNmea)) {
            function1.invoke(com.shilapi.xcertplay.transport.Iap2LocationMessages.INSTANCE.fpGeoInformation(str));
            com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider2 = this.provider;
            if (iap2LocationProvider2 != null) {
                iap2LocationProvider2.onReportSent(str);
            }
        }
        if (this.sentLogged) {
            return;
        }
        this.sentLogged = true;
        java.lang.String str2 = strLatestNmea;
        java.util.Iterator it = kotlin.text.StringsKt.lineSequence(str2).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!kotlin.text.StringsKt.isBlank((java.lang.String) it.next()) && (i = i + 1) < 0) {
                kotlin.collections.CollectionsKt.throwCountOverflow();
            }
        }
        this.onProgress.invoke("iap2 tx=0xfffb location-information sentences=" + i + " position=" + kotlin.text.StringsKt.contains$default(str2, "$GPGGA,", false, 2, (java.lang.Object) null) + " wheelSpeed=" + kotlin.text.StringsKt.contains$default(str2, "$PASCD,", false, 2, (java.lang.Object) null));
    }

    /* JADX INFO: compiled from: Iap2LocationClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LocationReporter$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "POLL_INTERVAL_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "REPEAT_WITHOUT_NEW_FIX_MILLIS", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
