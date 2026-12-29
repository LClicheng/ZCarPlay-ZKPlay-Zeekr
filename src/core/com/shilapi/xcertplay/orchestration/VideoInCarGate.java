package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayVideoListener.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015BC\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u000f\u001a\u00020\u0007J\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0007H\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/VideoInCarGate;", "Ljava/io/Closeable;", "readParked", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onChanged", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onObserved", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "closed", "observed", "lastParked", "Ljava/lang/Boolean;", "start", "update", "parked", "update$shared", "(Ljava/lang/Boolean;)V", "close", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoInCarGate implements java.io.Closeable {
    private static final com.shilapi.xcertplay.orchestration.VideoInCarGate.Companion Companion = new com.shilapi.xcertplay.orchestration.VideoInCarGate.Companion(null);

    @java.lang.Deprecated
    public static final long POLL_MILLIS = 1000;
    private volatile boolean closed;
    private java.lang.Boolean lastParked;
    private boolean observed;
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> onChanged;
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> onObserved;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> readParked;

    /* JADX WARN: Multi-variable type inference failed */
    public VideoInCarGate(kotlin.jvm.functions.Function0<java.lang.Boolean> function0, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "readParked");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onChanged");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "onObserved");
        this.readParked = function0;
        this.onChanged = function1;
        this.onObserved = function2;
    }

    public /* synthetic */ VideoInCarGate(kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function1, (i & 4) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.VideoInCarGate$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.orchestration.VideoInCarGate._init_$lambda$0((java.lang.Boolean) obj);
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.Boolean bool) {
        return kotlin.Unit.INSTANCE;
    }

    public final void start() {
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.VideoInCarGate$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.VideoInCarGate.start$lambda$1(this.f$0);
            }
        }, "diplay-video-gate");
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$1(com.shilapi.xcertplay.orchestration.VideoInCarGate videoInCarGate) {
        java.lang.Object obj;
        while (!videoInCarGate.closed) {
            kotlin.jvm.functions.Function0<java.lang.Boolean> function0 = videoInCarGate.readParked;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(function0.invoke());
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = null;
            }
            videoInCarGate.update$shared((java.lang.Boolean) obj);
            try {
                java.lang.Thread.sleep(1000L);
            } catch (java.lang.InterruptedException unused) {
                return;
            }
        }
    }

    public final void update$shared(java.lang.Boolean parked) {
        if (!this.observed || !kotlin.jvm.internal.Intrinsics.areEqual(parked, this.lastParked)) {
            this.observed = true;
            this.lastParked = parked;
            this.onObserved.invoke(parked);
        }
        boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(parked, true);
        if (zAreEqual == com.shilapi.xcertplay.airplay.VideoInCar.INSTANCE.getAllowed() || this.closed) {
            return;
        }
        com.shilapi.xcertplay.airplay.VideoInCar.INSTANCE.fpAssignAllowed(zAreEqual);
        this.onChanged.invoke(java.lang.Boolean.valueOf(zAreEqual));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
        com.shilapi.xcertplay.airplay.VideoInCar.INSTANCE.fpAssignAllowed(false);
    }

    /* JADX INFO: compiled from: CarPlayVideoListener.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/VideoInCarGate$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "POLL_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
