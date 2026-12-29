package com.zcplay.ext.megaphone;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MegaphoneEngine.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneStopReason;", "", "<init>", "(Ljava/lang/String;I)V", "USER_STOP", "NO_MIC_PERMISSION", "NO_SPEAKER", "SPEAKER_ROUTE_FAILED", "MIC_OPEN_FAILED", "IO_ERROR", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public enum MegaphoneStopReason {
    USER_STOP,
    NO_MIC_PERMISSION,
    NO_SPEAKER,
    SPEAKER_ROUTE_FAILED,
    MIC_OPEN_FAILED,
    IO_ERROR;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<MegaphoneStopReason> getEntries() {
        return $ENTRIES;
    }
}
