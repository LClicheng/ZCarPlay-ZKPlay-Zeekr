package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayAudioCoexistenceBridge.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rR\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayAudioCoexistenceBridge;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "carPlayMediaActive", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "carPlayNavigationActive", "carPlayPriorityVoiceActive", "lastCarPlayNavEndedAtMs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lastCarPlayMusicGrantedAtMs", "externalPluginMediaActive", "resetForTest", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayAudioCoexistenceBridge {
    public static final com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge INSTANCE = new com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge();
    public static volatile boolean carPlayMediaActive;
    public static volatile boolean carPlayNavigationActive;
    public static volatile boolean carPlayPriorityVoiceActive;
    public static volatile boolean externalPluginMediaActive;
    public static volatile long lastCarPlayMusicGrantedAtMs;
    public static volatile long lastCarPlayNavEndedAtMs;

    private CarPlayAudioCoexistenceBridge() {
    }

    public final void resetForTest() {
        carPlayMediaActive = false;
        carPlayNavigationActive = false;
        carPlayPriorityVoiceActive = false;
        lastCarPlayNavEndedAtMs = 0L;
        lastCarPlayMusicGrantedAtMs = 0L;
        externalPluginMediaActive = false;
    }
}
