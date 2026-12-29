package com.shilapi.xcertplay.location;

/* JADX INFO: compiled from: AndroidCarPlayLocationProvider.kt */
@kotlin.Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\"\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¨\u0006\u000f"}, d2 = {"com/shilapi/xcertplay/location/AndroidCarPlayLocationProvider$listener$1", "Landroid/location/LocationListener;", "onLocationChanged", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "location", "Landroid/location/Location;", "onProviderEnabled", "provider", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onProviderDisabled", "onStatusChanged", "status", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "extras", "Landroid/os/Bundle;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AndroidCarPlayLocationProvider$listener$1 implements android.location.LocationListener {
    final /* synthetic */ com.shilapi.xcertplay.location.AndroidCarPlayLocationProvider this$0;

    @Override // android.location.LocationListener
    public void onProviderDisabled(java.lang.String provider) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(java.lang.String provider) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(java.lang.String provider, int status, android.os.Bundle extras) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(provider, "provider");
    }

    AndroidCarPlayLocationProvider$listener$1(com.shilapi.xcertplay.location.AndroidCarPlayLocationProvider androidCarPlayLocationProvider) {
        this.this$0 = androidCarPlayLocationProvider;
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(android.location.Location location) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(location, "location");
        java.lang.String provider = location.getProvider();
        if (provider != null && this.this$0.preferredProviders.contains(provider) && com.shilapi.xcertplay.location.LocationSourcePolicy.INSTANCE.fpVerifyPlausible(location.getLatitude(), location.getLongitude())) {
            this.this$0.latestFixes.put(provider, location);
            this.this$0.fixArrived = true;
            java.lang.Object obj = this.this$0.periodLock;
            com.shilapi.xcertplay.location.AndroidCarPlayLocationProvider androidCarPlayLocationProvider = this.this$0;
            synchronized (obj) {
                java.util.TreeMap<java.lang.String, java.lang.Integer> received = androidCarPlayLocationProvider.period.getReceived();
                final com.shilapi.xcertplay.location.AndroidCarPlayLocationProvider$listener$1$onLocationChanged$1$1 androidCarPlayLocationProvider$listener$1$onLocationChanged$1$1 = com.shilapi.xcertplay.location.AndroidCarPlayLocationProvider$listener$1$onLocationChanged$1$1.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Integer onLocationChanged$lambda$1$lambda$0(kotlin.jvm.functions.Function2 function2, java.lang.Object obj, java.lang.Object obj2) {
        return (java.lang.Integer) function2.invoke(obj, obj2);
    }
}
