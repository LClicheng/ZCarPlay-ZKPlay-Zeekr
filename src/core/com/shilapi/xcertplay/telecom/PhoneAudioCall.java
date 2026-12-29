package com.shilapi.xcertplay.telecom;

/* JADX INFO: compiled from: TelecomPhoneAudioBackend.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u00020\bH\u0007J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\bJ\u0006\u0010\u0011\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/telecom/PhoneAudioCall;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "lock", "created", "Ljava/util/concurrent/CountDownLatch;", "connection", "Landroid/telecom/Connection;", "expect", "isActive", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "create", "failed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "released", "owner", "end", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhoneAudioCall {
    private static android.telecom.Connection connection;
    private static java.util.concurrent.CountDownLatch created;
    public static final com.shilapi.xcertplay.telecom.PhoneAudioCall INSTANCE = new com.shilapi.xcertplay.telecom.PhoneAudioCall();
    private static final java.lang.Object lock = new java.lang.Object();

    private PhoneAudioCall() {
    }

    public final java.util.concurrent.CountDownLatch expect() {
        java.util.concurrent.CountDownLatch countDownLatch;
        synchronized (lock) {
            countDownLatch = new java.util.concurrent.CountDownLatch(1);
            created = countDownLatch;
        }
        return countDownLatch;
    }

    public final boolean isActive() {
        boolean z;
        synchronized (lock) {
            z = connection != null;
        }
        return z;
    }

    public final android.telecom.Connection create() {
        com.shilapi.xcertplay.telecom.PhoneAudioConnection phoneAudioConnection = new com.shilapi.xcertplay.telecom.PhoneAudioConnection();
        synchronized (lock) {
            connection = phoneAudioConnection;
            java.util.concurrent.CountDownLatch countDownLatch = created;
            if (countDownLatch != null) {
                countDownLatch.countDown();
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
        com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-PhoneAudio", "Telecom call active");
        return phoneAudioConnection;
    }

    public final void failed() {
        com.shilapi.xcertplay.DiagnosticLog.w("DiPlay-PhoneAudio", "Telecom did not create the call");
        synchronized (lock) {
            java.util.concurrent.CountDownLatch countDownLatch = created;
            if (countDownLatch != null) {
                countDownLatch.countDown();
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
    }

    public final void released(android.telecom.Connection owner) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        synchronized (lock) {
            if (connection == owner) {
                connection = null;
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final void end() {
        android.telecom.Connection connection2;
        synchronized (lock) {
            connection2 = connection;
            connection = null;
        }
        if (connection2 == null) {
            return;
        }
        connection2.setDisconnected(new android.telecom.DisconnectCause(2));
        connection2.destroy();
        com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-PhoneAudio", "Telecom call ended");
    }
}
