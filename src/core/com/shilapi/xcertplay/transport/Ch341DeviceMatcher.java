package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Ch341DeviceMatcher.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341DeviceMatcher;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "allowedDevices", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/transport/UsbDeviceId;", "<init>", "(Ljava/util/Collection;)V", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "matches", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "vendorId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "productId", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Ch341DeviceMatcher {
    private final java.util.Set<com.shilapi.xcertplay.transport.UsbDeviceId> allowedDevices;

    public Ch341DeviceMatcher(java.util.Collection<com.shilapi.xcertplay.transport.UsbDeviceId> collection) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "allowedDevices");
        this.allowedDevices = kotlin.collections.CollectionsKt.toSet(collection);
    }

    public final boolean matches(int vendorId, int productId) {
        return this.allowedDevices.contains(new com.shilapi.xcertplay.transport.UsbDeviceId(vendorId, productId));
    }
}
