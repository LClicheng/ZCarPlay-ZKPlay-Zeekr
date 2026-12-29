package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MicrophoneCaptureStats.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/media/MicrophoneFailureStage;", "", "<init>", "(Ljava/lang/String;I)V", "MIN_BUFFER", "ENCODER", "RECORDER_CREATION", "RECORDER_INITIALIZATION", "SOCKET_CREATION", "RECORDING", "READ", "CAPTURE", "START", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public enum MicrophoneFailureStage {
    MIN_BUFFER,
    ENCODER,
    RECORDER_CREATION,
    RECORDER_INITIALIZATION,
    SOCKET_CREATION,
    RECORDING,
    READ,
    CAPTURE,
    START;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<MicrophoneFailureStage> getEntries() {
        return $ENTRIES;
    }
}
