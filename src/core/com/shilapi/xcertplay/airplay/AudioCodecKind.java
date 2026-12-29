package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AudioStream.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AudioCodecKind;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "AAC_LC", "OPUS", "LPCM", "AC3", "EAC3", "EAC3_JOC", "APAC", "dolby", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getDolby", "()Z", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum AudioCodecKind {
    AAC_LC,
    OPUS,
    LPCM,
    AC3,
    EAC3,
    EAC3_JOC,
    APAC;

    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.airplay.AudioCodecKind> getEntries() {
        return $ENTRIES;
    }

    public final boolean getDolby() {
        return this == AC3 || this == EAC3 || this == EAC3_JOC;
    }
}
