package com.shilapi.xcertplay;

/* JADX INFO: compiled from: WirelessPermissions.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0007¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/WirelessPermissions;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "required", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hotspotMode", "Lcom/shilapi/xcertplay/orchestration/WirelessHotspotMode;", "sdkInt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "refusalMessage", "missing", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WirelessPermissions {
    public static final com.shilapi.xcertplay.WirelessPermissions INSTANCE = new com.shilapi.xcertplay.WirelessPermissions();

    private WirelessPermissions() {
    }

    public final java.util.List<java.lang.String> required(com.shilapi.xcertplay.orchestration.WirelessHotspotMode hotspotMode, int sdkInt) {
        java.util.List<java.lang.String> listListOf;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hotspotMode, "hotspotMode");
        if (hotspotMode == com.shilapi.xcertplay.orchestration.WirelessHotspotMode.EXISTING_WIFI) {
            listListOf = sdkInt >= 31 ? kotlin.collections.CollectionsKt.listOf("android.permission.BLUETOOTH_CONNECT") : kotlin.collections.CollectionsKt.emptyList();
        } else if (sdkInt >= 33) {
            listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"android.permission.BLUETOOTH_CONNECT", "android.permission.NEARBY_WIFI_DEVICES"});
        } else if (sdkInt >= 31) {
            listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"android.permission.BLUETOOTH_CONNECT", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"});
        } else {
            listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"});
        }
        return sdkInt >= 37 ? kotlin.collections.CollectionsKt.plus(listListOf, "android.permission.ACCESS_LOCAL_NETWORK") : listListOf;
    }

    public final int fpRefusalPacket(java.util.Collection<java.lang.String> collection) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "missing");
        if (collection.contains("android.permission.ACCESS_FINE_LOCATION") || collection.contains("android.permission.ACCESS_COARSE_LOCATION")) {
            return com.shilapi.xcertplay.host.R.string.allow_precise_location_for_diplay_in_the_head_unit_s_app_p;
        }
        if (collection.contains("android.permission.BLUETOOTH_CONNECT") || collection.contains("android.permission.NEARBY_WIFI_DEVICES")) {
            return com.shilapi.xcertplay.host.R.string.allow_nearby_devices_for_diplay_in_the_head_unit_s_app_per;
        }
        return com.shilapi.xcertplay.host.R.string.could_not_start_carplay_return_to_diplay_and_check_app_per;
    }
}
