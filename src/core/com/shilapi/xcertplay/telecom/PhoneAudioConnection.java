package com.shilapi.xcertplay.telecom;

/* JADX INFO: compiled from: TelecomPhoneAudioBackend.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/telecom/PhoneAudioConnection;", "Landroid/telecom/Connection;", "<init>", "()V", "onDisconnect", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onAbort", "onReject", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class PhoneAudioConnection extends android.telecom.Connection {
    public PhoneAudioConnection() {
        setConnectionProperties(128);
        setAudioModeIsVoip(true);
        setAddress(android.net.Uri.fromParts("sip", "carplay@diplay", null), 1);
        setCallerDisplayName("ZCarPlay call audio", 1);
        setActive();
    }

    @Override // android.telecom.Connection
    public void onDisconnect() {
        setDisconnected(new android.telecom.DisconnectCause(2));
        destroy();
        com.shilapi.xcertplay.telecom.PhoneAudioCall.INSTANCE.released(this);
    }

    @Override // android.telecom.Connection
    public void onAbort() {
        onDisconnect();
    }

    @Override // android.telecom.Connection
    public void onReject() {
        onDisconnect();
    }
}
