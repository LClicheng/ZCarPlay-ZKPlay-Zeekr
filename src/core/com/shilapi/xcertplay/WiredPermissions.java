package com.shilapi.xcertplay;

/* JADX INFO: compiled from: WiredPermissions.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/WiredPermissions;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "required", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sdkInt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "carBluetoothAudio", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WiredPermissions {
    public static final com.shilapi.xcertplay.WiredPermissions INSTANCE = new com.shilapi.xcertplay.WiredPermissions();

    private WiredPermissions() {
    }

    public static /* synthetic */ java.util.List required$default(com.shilapi.xcertplay.WiredPermissions wiredPermissions, int i, boolean z, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return wiredPermissions.required(i, z);
    }

    public final java.util.List<java.lang.String> required(int sdkInt, boolean carBluetoothAudio) {
        java.util.List listCreateListBuilder = kotlin.collections.CollectionsKt.createListBuilder();
        if (!carBluetoothAudio && sdkInt >= 31) {
            listCreateListBuilder.add("android.permission.BLUETOOTH_CONNECT");
        }
        if (sdkInt >= 37) {
            listCreateListBuilder.add("android.permission.ACCESS_LOCAL_NETWORK");
        }
        return kotlin.collections.CollectionsKt.build(listCreateListBuilder);
    }
}
