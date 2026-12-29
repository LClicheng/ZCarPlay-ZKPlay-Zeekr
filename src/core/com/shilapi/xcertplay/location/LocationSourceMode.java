package com.shilapi.xcertplay.location;

/* JADX INFO: compiled from: LocationSourcePolicy.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/location/LocationSourceMode;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "SATELLITE_FIRST", "SATELLITE_ONLY", "NEWEST", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum LocationSourceMode {
    SATELLITE_FIRST,
    SATELLITE_ONLY,
    NEWEST;

    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.location.LocationSourceMode> getEntries() {
        return $ENTRIES;
    }
}
