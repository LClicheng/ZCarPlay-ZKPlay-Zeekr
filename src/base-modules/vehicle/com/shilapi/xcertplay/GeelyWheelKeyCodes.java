package com.shilapi.xcertplay;

import kotlin.Metadata;

/* JADX INFO: compiled from: GeelyWheelKeyCodes.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/GeelyWheelKeyCodes;", "", "<init>", "()V", "KEY_PLAY_PAUSE", "", "KEY_NEXT", "KEY_PREVIOUS", "KEY_VOICE_ASSIST", "ALL", "", "getALL", "()[I", "SIRI_ONLY", "getSIRI_ONLY", "registeredCodes", "bluetoothAudio", "", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeelyWheelKeyCodes {
    public static final GeelyWheelKeyCodes INSTANCE = new GeelyWheelKeyCodes();
    public static final int KEY_PLAY_PAUSE = 200085;
    public static final int KEY_NEXT = 200087;
    public static final int KEY_PREVIOUS = 200088;
    public static final int KEY_VOICE_ASSIST = 200231;
    private static final int[] ALL = {KEY_PLAY_PAUSE, KEY_NEXT, KEY_PREVIOUS, KEY_VOICE_ASSIST};
    private static final int[] SIRI_ONLY = {KEY_VOICE_ASSIST};

    private GeelyWheelKeyCodes() {
    }

    public final int[] fpFetchEvery() {
        return ALL;
    }

    public final int[] fpFetchOnly() {
        return SIRI_ONLY;
    }

    public final int[] fpOpRegisteredCodes(boolean z) {
        return z ? SIRI_ONLY : ALL;
    }
}
