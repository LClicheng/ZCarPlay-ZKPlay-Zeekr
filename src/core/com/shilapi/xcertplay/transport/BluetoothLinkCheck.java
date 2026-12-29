package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: BluetoothLinkCheck.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000fR\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/transport/BluetoothLinkCheck;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "looksUnreal", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "connectMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bytesReceived", "controlProvesUnreal", "controlConnected", "controlMillis", "INSTANT_CONNECT_MILLIS", "SILENCE_MILLIS", "UNREAL_MARK", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "socketServiceMissing", "failure", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "connectFailure", "Ljava/io/IOException;", "address", "NO_SOCKETS_MARK", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BluetoothLinkCheck {
    public static final com.shilapi.xcertplay.transport.BluetoothLinkCheck INSTANCE = new com.shilapi.xcertplay.transport.BluetoothLinkCheck();
    public static final long INSTANT_CONNECT_MILLIS = 50;
    public static final java.lang.String NO_SOCKETS_MARK = "cannot open connections for apps";
    public static final long SILENCE_MILLIS = 12000;
    public static final java.lang.String UNREAL_MARK = "connections that are not real";

    public final boolean fpOpControlProvesUnreal(boolean z, long j) {
        return z && j < 50;
    }

    public final boolean fpOpLooksUnreal(long j, long j2) {
        return j < 50 && j2 == 0;
    }

    private BluetoothLinkCheck() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Throwable socketServiceMissing$lambda$0(java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return th.getCause();
    }

    public final boolean fpPipeSvcMissing(java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, "failure");
        for (java.lang.Throwable th2 : kotlin.sequences.SequencesKt.take(kotlin.sequences.SequencesKt.generateSequence(th, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.BluetoothLinkCheck$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.BluetoothLinkCheck.socketServiceMissing$lambda$0((java.lang.Throwable) obj);
            }
        }), 4)) {
            java.lang.String message = th2.getMessage();
            if (message == null) {
                message = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            if ((th2 instanceof java.lang.NullPointerException) && kotlin.text.StringsKt.contains$default(message, "IBluetoothSocketManager", false, 2, (java.lang.Object) null)) {
                return true;
            }
            if ((th2 instanceof java.io.IOException) && kotlin.text.StringsKt.contains$default(message, "get socket manager failed", false, 2, (java.lang.Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final java.io.IOException fpAttachFailure(java.lang.Throwable th, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, "failure");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "address");
        if (fpPipeSvcMissing(th)) {
            com.shilapi.xcertplay.network.WirelessStartupException wirelessStartupException = new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.BLUETOOTH_UNUSABLE, "Android Bluetooth on this head unit cannot open connections for apps: its Bluetooth service has no socket manager", null, 4, null);
            wirelessStartupException.initCause(th);
            return wirelessStartupException;
        }
        if (th instanceof java.io.IOException) {
            return (java.io.IOException) th;
        }
        return new java.io.IOException("Could not connect RFCOMM to " + str, th);
    }
}
