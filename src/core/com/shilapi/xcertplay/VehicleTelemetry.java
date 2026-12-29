package com.shilapi.xcertplay;

/* JADX INFO: compiled from: VehicleTelemetry.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006J\u0015\u0010\u000e\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0010R\"\u0010\u0004\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/VehicleTelemetry;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "speedListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "speed", "Ljava/lang/Integer;", "observeSpeed", "Lkotlin/Function0;", "listener", "updateSpeed", "kmh", "(Ljava/lang/Integer;)V", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VehicleTelemetry {
    private static volatile java.lang.Integer speed;
    public static final com.shilapi.xcertplay.VehicleTelemetry INSTANCE = new com.shilapi.xcertplay.VehicleTelemetry();
    private static final java.util.concurrent.CopyOnWriteArrayList<kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit>> speedListeners = new java.util.concurrent.CopyOnWriteArrayList<>();

    private VehicleTelemetry() {
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> observeSpeed(final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> listener) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        speedListeners.add(listener);
        listener.invoke(speed);
        return new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.VehicleTelemetry$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.VehicleTelemetry.observeSpeed$lambda$0(listener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit observeSpeed$lambda$0(kotlin.jvm.functions.Function1 function1) {
        speedListeners.remove(function1);
        return kotlin.Unit.INSTANCE;
    }

    public final void updateSpeed(java.lang.Integer kmh) {
        int iIntValue;
        if (kmh == null || (iIntValue = kmh.intValue()) < 0 || iIntValue >= 401) {
            kmh = null;
        }
        speed = kmh;
        java.util.Iterator<T> it = speedListeners.iterator();
        while (it.hasNext()) {
            kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) it.next();
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                function1.invoke(speed);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
    }
}
