package com.shilapi.xcertplay.telecom;

/* JADX INFO: compiled from: PhoneAudioRoute.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/telecom/PhoneAudioBackend;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "start", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stop", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isActive", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PhoneAudioBackend {
    boolean isActive();

    boolean start();

    void stop();
}
