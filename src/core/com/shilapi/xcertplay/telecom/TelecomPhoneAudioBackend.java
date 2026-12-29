package com.shilapi.xcertplay.telecom;

/* JADX INFO: compiled from: TelecomPhoneAudioBackend.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0003J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/telecom/TelecomPhoneAudioBackend;", "Lcom/shilapi/xcertplay/telecom/PhoneAudioBackend;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "start", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "place", "stop", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isActive", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TelecomPhoneAudioBackend implements com.shilapi.xcertplay.telecom.PhoneAudioBackend {
    private final android.content.Context context;

    public TelecomPhoneAudioBackend(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.shilapi.xcertplay.telecom.PhoneAudioBackend
    public boolean start() {
        if (android.os.Build.VERSION.SDK_INT < 26) {
            com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-PhoneAudio", "self-managed calls need Android 8 or newer");
            return false;
        }
        return place();
    }

    private final boolean place() {
        android.telecom.TelecomManager telecomManager = (android.telecom.TelecomManager) this.context.getSystemService(android.telecom.TelecomManager.class);
        if (telecomManager == null) {
            return false;
        }
        android.telecom.PhoneAccountHandle phoneAccountHandle = new android.telecom.PhoneAccountHandle(new android.content.ComponentName(this.context, (java.lang.Class<?>) com.shilapi.xcertplay.telecom.PhoneAudioConnectionService.class), "diplay-car-phone-audio");
        try {
            telecomManager.registerPhoneAccount(android.telecom.PhoneAccount.builder(phoneAccountHandle, "ZCarPlay call audio").setCapabilities(2048).addSupportedUriScheme("sip").build());
            java.util.concurrent.CountDownLatch countDownLatchExpect = com.shilapi.xcertplay.telecom.PhoneAudioCall.INSTANCE.expect();
            android.net.Uri uriFromParts = android.net.Uri.fromParts("sip", "carplay@diplay", null);
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putParcelable("android.telecom.extra.PHONE_ACCOUNT_HANDLE", phoneAccountHandle);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            telecomManager.placeCall(uriFromParts, bundle);
            return countDownLatchExpect.await(3000L, java.util.concurrent.TimeUnit.MILLISECONDS) && com.shilapi.xcertplay.telecom.PhoneAudioCall.INSTANCE.isActive();
        } catch (java.lang.SecurityException e) {
            com.shilapi.xcertplay.DiagnosticLog.w("DiPlay-PhoneAudio", "Telecom call not allowed", e);
            return false;
        } catch (java.lang.RuntimeException e2) {
            com.shilapi.xcertplay.DiagnosticLog.w("DiPlay-PhoneAudio", "Telecom call failed", e2);
            return false;
        }
    }

    @Override // com.shilapi.xcertplay.telecom.PhoneAudioBackend
    public void stop() {
        com.shilapi.xcertplay.telecom.PhoneAudioCall.INSTANCE.end();
    }

    @Override // com.shilapi.xcertplay.telecom.PhoneAudioBackend
    public boolean isActive() {
        return com.shilapi.xcertplay.telecom.PhoneAudioCall.INSTANCE.isActive();
    }
}
