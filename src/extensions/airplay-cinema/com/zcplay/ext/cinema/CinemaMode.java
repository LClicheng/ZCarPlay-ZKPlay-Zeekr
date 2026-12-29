package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: CinemaSessionController.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\r"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaMode;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "MIRRORING", "AIRPLAY_VIDEO", "DLNA_VIDEO", "NETWORK_VIDEO", "PHOTO", "isUrlVideo", "", "()Z", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum CinemaMode {
    IDLE,
    MIRRORING,
    AIRPLAY_VIDEO,
    DLNA_VIDEO,
    NETWORK_VIDEO,
    PHOTO;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<CinemaMode> getEntries() {
        return $ENTRIES;
    }

    public final boolean isUrlVideo() {
        return this == AIRPLAY_VIDEO || this == DLNA_VIDEO || this == NETWORK_VIDEO;
    }
}
