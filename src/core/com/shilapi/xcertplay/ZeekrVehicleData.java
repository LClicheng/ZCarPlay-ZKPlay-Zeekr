package com.shilapi.xcertplay;

/* JADX INFO: compiled from: VehiclePanelData.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0001J\u0006\u0010\f\u001a\u00020\rJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrVehicleData;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "repository", "Lcom/shilapi/xcertplay/VehiclePanelRepository;", "acquire", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "owner", "release", "snapshot", "Lcom/shilapi/xcertplay/VehicleSignalSnapshot;", "report", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZeekrVehicleData {
    public static final com.shilapi.xcertplay.ZeekrVehicleData INSTANCE = new com.shilapi.xcertplay.ZeekrVehicleData();
    private static final com.shilapi.xcertplay.VehiclePanelRepository repository = new com.shilapi.xcertplay.VehiclePanelRepository(com.shilapi.xcertplay.SharedVehiclePanelSource.INSTANCE, null, 2, null);

    private ZeekrVehicleData() {
    }

    public final void acquire(android.content.Context context, java.lang.Object owner) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        repository.acquire(context, owner);
    }

    public final void release(java.lang.Object owner) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        repository.release(owner);
    }

    public final com.shilapi.xcertplay.VehicleSignalSnapshot snapshot() {
        return repository.getCurrent();
    }

    public final java.util.List<java.lang.String> report() {
        return repository.report();
    }
}
