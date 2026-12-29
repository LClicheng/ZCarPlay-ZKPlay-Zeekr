package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2VehicleStatus.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070\u0005J\u001a\u0010\u0014\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070\u0005J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nJ\u001c\u0010\u0017\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070\u0005H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2VehicleStatusReporter;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "provider", "Lcom/shilapi/xcertplay/transport/VehicleStatusProvider;", "onProgress", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nanoTime", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/transport/VehicleStatusProvider;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "active", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lastSentNanos", "handle", "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "send", "tick", "pollTimeout", "remainingMillis", "sendNow", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2VehicleStatusReporter {
    private boolean active;
    private long lastSentNanos;
    private final kotlin.jvm.functions.Function0<java.lang.Long> nanoTime;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onProgress;
    private final com.shilapi.xcertplay.transport.VehicleStatusProvider provider;

    /* JADX WARN: Multi-variable type inference failed */
    public Iap2VehicleStatusReporter(com.shilapi.xcertplay.transport.VehicleStatusProvider vehicleStatusProvider, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onProgress");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "nanoTime");
        this.provider = vehicleStatusProvider;
        this.onProgress = function1;
        this.nanoTime = function0;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.transport.Iap2VehicleStatusReporter$1, reason: invalid class name */
    /* JADX INFO: compiled from: Iap2VehicleStatus.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.transport.Iap2VehicleStatusReporter.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.transport.Iap2VehicleStatusReporter.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m727invoke() {
            return java.lang.Long.valueOf(java.lang.System.nanoTime());
        }
    }

    public /* synthetic */ Iap2VehicleStatusReporter(com.shilapi.xcertplay.transport.VehicleStatusProvider vehicleStatusProvider, kotlin.jvm.functions.Function1 function1, com.shilapi.xcertplay.transport.Iap2VehicleStatusReporter.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(vehicleStatusProvider, function1, (i & 4) != 0 ? com.shilapi.xcertplay.transport.Iap2VehicleStatusReporter.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final boolean handle(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> send) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(send, "send");
        int messageId = frame.getMessageId();
        if (messageId != 41216) {
            if (messageId != 41218) {
                return false;
            }
            this.active = false;
            this.onProgress.invoke("iap2 rx=0xa102 stop-vehicle-status");
            return true;
        }
        com.shilapi.xcertplay.transport.VehicleStatusProvider vehicleStatusProvider = this.provider;
        this.active = vehicleStatusProvider != null;
        this.onProgress.invoke("iap2 rx=0xa100 start-vehicle-status provider=" + (vehicleStatusProvider != null));
        if (this.active) {
            fpTransmitNow(send);
        }
        return true;
    }

    public final void tick(kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> send) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(send, "send");
        if (!this.active || ((java.lang.Number) this.nanoTime.invoke()).longValue() - this.lastSentNanos < 30000000000L) {
            return;
        }
        fpTransmitNow(send);
    }

    public final long fpSampleDeadline(long j) {
        return this.active ? java.lang.Math.min(j, 30000L) : j;
    }

    private final void fpTransmitNow(kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> function1) {
        com.shilapi.xcertplay.transport.VehicleStatusSnapshot vehicleStatusSnapshotSnapshot;
        com.shilapi.xcertplay.transport.VehicleStatusProvider vehicleStatusProvider = this.provider;
        if (vehicleStatusProvider == null || (vehicleStatusSnapshotSnapshot = vehicleStatusProvider.snapshot()) == null) {
            return;
        }
        function1.invoke(com.shilapi.xcertplay.transport.Iap2VehicleStatus.INSTANCE.update(vehicleStatusSnapshotSnapshot));
        this.lastSentNanos = ((java.lang.Number) this.nanoTime.invoke()).longValue();
        this.onProgress.invoke("iap2 tx=0xa101 vehicle-status range=" + vehicleStatusSnapshotSnapshot.getRangeKm() + "km battery=" + vehicleStatusSnapshotSnapshot.getBatteryPercent() + "% warning=" + vehicleStatusSnapshotSnapshot.fpFetchEnduranceWarning());
    }
}
