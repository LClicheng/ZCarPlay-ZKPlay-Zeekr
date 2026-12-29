package com.shilapi.xcertplay.telecom;

/* JADX INFO: compiled from: TelecomPhoneAudioBackend.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\n\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\r\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/telecom/PhoneAudioConnectionService;", "Landroid/telecom/ConnectionService;", "<init>", "()V", "onCreateOutgoingConnection", "Landroid/telecom/Connection;", "connectionManagerPhoneAccount", "Landroid/telecom/PhoneAccountHandle;", "request", "Landroid/telecom/ConnectionRequest;", "onCreateIncomingConnection", "onCreateOutgoingConnectionFailed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onCreateIncomingConnectionFailed", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhoneAudioConnectionService extends android.telecom.ConnectionService {
    @Override // android.telecom.ConnectionService
    public android.telecom.Connection onCreateOutgoingConnection(android.telecom.PhoneAccountHandle connectionManagerPhoneAccount, android.telecom.ConnectionRequest request) {
        return com.shilapi.xcertplay.telecom.PhoneAudioCall.INSTANCE.create();
    }

    @Override // android.telecom.ConnectionService
    public android.telecom.Connection onCreateIncomingConnection(android.telecom.PhoneAccountHandle connectionManagerPhoneAccount, android.telecom.ConnectionRequest request) {
        return com.shilapi.xcertplay.telecom.PhoneAudioCall.INSTANCE.create();
    }

    @Override // android.telecom.ConnectionService
    public void onCreateOutgoingConnectionFailed(android.telecom.PhoneAccountHandle connectionManagerPhoneAccount, android.telecom.ConnectionRequest request) {
        com.shilapi.xcertplay.telecom.PhoneAudioCall.INSTANCE.failed();
    }

    @Override // android.telecom.ConnectionService
    public void onCreateIncomingConnectionFailed(android.telecom.PhoneAccountHandle connectionManagerPhoneAccount, android.telecom.ConnectionRequest request) {
        com.shilapi.xcertplay.telecom.PhoneAudioCall.INSTANCE.failed();
    }
}
