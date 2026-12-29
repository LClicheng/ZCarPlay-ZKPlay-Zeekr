package com.shilapi.xcertplay;

/* JADX INFO: compiled from: VehiclePanelData.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\bH\u0016J\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\bH\u0016J\u0014\u0010\f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/SharedVehiclePanelSource;", "Lcom/shilapi/xcertplay/VehiclePanelSource;", "<init>", "()V", "observe", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "listener", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/ZeekrVehicleReading;", "observeSpeed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "acquire", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "context", "Landroid/content/Context;", "status", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class SharedVehiclePanelSource implements com.shilapi.xcertplay.VehiclePanelSource {
    public static final com.shilapi.xcertplay.SharedVehiclePanelSource INSTANCE = new com.shilapi.xcertplay.SharedVehiclePanelSource();

    private SharedVehiclePanelSource() {
    }

    @Override // com.shilapi.xcertplay.VehiclePanelSource
    public kotlin.jvm.functions.Function0<kotlin.Unit> observe(kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.ZeekrVehicleReading, kotlin.Unit> listener) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        return com.shilapi.xcertplay.ZeekrVehicleSignals.INSTANCE.observe(listener);
    }

    @Override // com.shilapi.xcertplay.VehiclePanelSource
    public kotlin.jvm.functions.Function0<kotlin.Unit> observeSpeed(kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> listener) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        return com.shilapi.xcertplay.ZeekrVehicleSignals.INSTANCE.observeSpeed(listener);
    }

    @Override // com.shilapi.xcertplay.VehiclePanelSource
    public java.lang.AutoCloseable acquire(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return com.shilapi.xcertplay.ZeekrVehicleSignals.INSTANCE.acquire(context, true);
    }

    @Override // com.shilapi.xcertplay.VehiclePanelSource
    public java.lang.String status() {
        return com.shilapi.xcertplay.ZeekrVehicleSignals.INSTANCE.status();
    }
}
