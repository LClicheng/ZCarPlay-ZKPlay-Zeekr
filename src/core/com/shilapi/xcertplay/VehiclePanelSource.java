package com.shilapi.xcertplay;

/* JADX INFO: compiled from: VehiclePanelData.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b`\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006H&J\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u0006H&J\u0014\u0010\n\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/VehiclePanelSource;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "observe", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "listener", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/ZeekrVehicleReading;", "observeSpeed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "acquire", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "context", "Landroid/content/Context;", "status", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VehiclePanelSource {
    java.lang.AutoCloseable acquire(android.content.Context context);

    kotlin.jvm.functions.Function0<kotlin.Unit> observe(kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.ZeekrVehicleReading, kotlin.Unit> listener);

    kotlin.jvm.functions.Function0<kotlin.Unit> observeSpeed(kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> listener);

    java.lang.String status();
}
