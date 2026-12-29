package com.shilapi.xcertplay.compat;

/* JADX INFO: compiled from: PlatformCompat.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005¨\u0006\u0006"}, d2 = {"closeCompat", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/net/wifi/p2p/WifiP2pManager$Channel;", "isLocationEnabledCompat", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/location/LocationManager;", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PlatformCompatKt {
    public static final void fpShutCompat(android.net.wifi.p2p.WifiP2pManager.Channel channel) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channel, "<this>");
        if (android.os.Build.VERSION.SDK_INT >= 27) {
            channel.close();
        }
    }

    public static final boolean fpVerifyGeoEnabledCompat(android.location.LocationManager locationManager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locationManager, "<this>");
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            return locationManager.isLocationEnabled();
        }
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }
}
