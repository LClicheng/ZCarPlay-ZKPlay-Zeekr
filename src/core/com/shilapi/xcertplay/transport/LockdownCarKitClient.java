package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LockdownCarKitClient.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownCarKitClient;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "host", "Lcom/shilapi/xcertplay/transport/Iap2UsbMuxHost;", "<init>", "(Lcom/shilapi/xcertplay/transport/Iap2UsbMuxHost;)V", "open", "Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;", "pairedRecord", "Lcom/shilapi/xcertplay/transport/PairedRecord;", "label", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pairRecord", "Lcom/shilapi/xcertplay/transport/LockdownPairRecord;", "openService", "serviceName", "rejectError", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "response", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue$Dictionary;", "request", "CarkitServiceStream", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LockdownCarKitClient {

    @java.lang.Deprecated
    public static final java.lang.String CARKIT_SERVICE = "com.apple.carkit.service";
    private static final com.shilapi.xcertplay.transport.LockdownCarKitClient.Companion Companion = new com.shilapi.xcertplay.transport.LockdownCarKitClient.Companion(null);

    @java.lang.Deprecated
    public static final long STEP_TIMEOUT_MILLIS = 5000;
    private final com.shilapi.xcertplay.transport.Iap2UsbMuxHost host;

    public LockdownCarKitClient(com.shilapi.xcertplay.transport.Iap2UsbMuxHost iap2UsbMuxHost) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2UsbMuxHost, "host");
        this.host = iap2UsbMuxHost;
    }

    public final com.shilapi.xcertplay.transport.BlockingDuplexByteStream open(com.shilapi.xcertplay.transport.PairedRecord pairedRecord, java.lang.String label) throws java.security.GeneralSecurityException, com.shilapi.xcertplay.transport.IphoneUsbException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairedRecord, "pairedRecord");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(label, "label");
        return open(pairedRecord.getPairRecord(), label);
    }

    public final com.shilapi.xcertplay.transport.BlockingDuplexByteStream open(com.shilapi.xcertplay.transport.LockdownPairRecord pairRecord, java.lang.String label) throws java.security.GeneralSecurityException, com.shilapi.xcertplay.transport.IphoneUsbException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairRecord, "pairRecord");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(label, "label");
        return fpEnterSvc(pairRecord, label, CARKIT_SERVICE);
    }

    public final com.shilapi.xcertplay.transport.BlockingDuplexByteStream fpEnterSvc(com.shilapi.xcertplay.transport.LockdownPairRecord lockdownPairRecord, java.lang.String str, java.lang.String str2) {
        com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection iap2UsbMuxTcpConnectionOpen;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lockdownPairRecord, "pairRecord");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "serviceName");
        if (kotlin.text.StringsKt.isBlank(str)) {
            throw new java.lang.IllegalArgumentException("label must not be blank".toString());
        }
        if (kotlin.text.StringsKt.isBlank(str2)) {
            throw new java.lang.IllegalArgumentException("serviceName must not be blank".toString());
        }
        com.shilapi.xcertplay.transport.LockdownPlistChannel lockdownPlistChannel = new com.shilapi.xcertplay.transport.LockdownPlistChannel(this.host.connect(com.shilapi.xcertplay.transport.Iap2UsbMuxHost.LOCKDOWN_PORT, 5000L), 0, 0L, 6, null);
        try {
            com.shilapi.xcertplay.transport.LockdownPlistChannel lockdownPlistChannel2 = lockdownPlistChannel;
            com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary dictionaryRequest = lockdownPlistChannel2.request(new com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("Label", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text(str)), kotlin.TuplesKt.to("Request", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text("StartSession")), kotlin.TuplesKt.to("HostID", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text(lockdownPairRecord.getHostId())), kotlin.TuplesKt.to("SystemBUID", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text(lockdownPairRecord.getSystemBuid()))})), 5000L);
            fpRejectFault(dictionaryRequest, "StartSession");
            com.shilapi.xcertplay.transport.LockdownPlistValue lockdownPlistValue = dictionaryRequest.getEntries().get("EnableSessionSSL");
            com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream = null;
            com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean r2 = lockdownPlistValue instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean ? (com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean) lockdownPlistValue : null;
            if (r2 == null) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("StartSession response omitted boolean EnableSessionSSL");
            }
            if (!r2.getValue()) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("StartSession did not enable TLS");
            }
            com.shilapi.xcertplay.transport.TlsDuplexChannel tlsDuplexChannelOpen = com.shilapi.xcertplay.transport.TlsDuplexChannel.INSTANCE.open(lockdownPlistChannel2.detach(), lockdownPairRecord, 5000L);
            kotlin.io.CloseableKt.closeFinally(lockdownPlistChannel, (java.lang.Throwable) null);
            com.shilapi.xcertplay.transport.LockdownPlistChannel lockdownPlistChannel3 = new com.shilapi.xcertplay.transport.LockdownPlistChannel(tlsDuplexChannelOpen, 0, 0L, 6, null);
            try {
                com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary dictionaryRequest2 = lockdownPlistChannel3.request(new com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("Request", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text("StartService")), kotlin.TuplesKt.to("Service", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text(str2))})), 5000L);
                fpRejectFault(dictionaryRequest2, "StartService");
                com.shilapi.xcertplay.transport.LockdownPlistValue lockdownPlistValue2 = dictionaryRequest2.getEntries().get("Port");
                com.shilapi.xcertplay.transport.LockdownPlistValue.Integer integer = lockdownPlistValue2 instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Integer ? (com.shilapi.xcertplay.transport.LockdownPlistValue.Integer) lockdownPlistValue2 : null;
                if (integer == null) {
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("StartService response omitted integer Port");
                }
                long value = integer.getValue();
                if (1 > value || value >= 65536) {
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("StartService returned an invalid Port");
                }
                com.shilapi.xcertplay.transport.LockdownPlistValue lockdownPlistValue3 = dictionaryRequest2.getEntries().get("EnableServiceSSL");
                com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean r3 = lockdownPlistValue3 instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean ? (com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean) lockdownPlistValue3 : null;
                boolean value2 = r3 != null ? r3.getValue() : false;
                com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection iap2UsbMuxTcpConnectionConnect = this.host.connect((int) value, 5000L);
                if (value2) {
                    iap2UsbMuxTcpConnectionOpen = com.shilapi.xcertplay.transport.TlsDuplexChannel.INSTANCE.open(iap2UsbMuxTcpConnectionConnect, lockdownPairRecord, 5000L);
                } else {
                    iap2UsbMuxTcpConnectionOpen = iap2UsbMuxTcpConnectionConnect;
                }
                com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream2 = iap2UsbMuxTcpConnectionOpen;
                try {
                    return new com.shilapi.xcertplay.transport.LockdownCarKitClient.CarkitServiceStream(blockingDuplexByteStream2, lockdownPlistChannel3);
                } catch (java.lang.Throwable th) {
                    th = th;
                    blockingDuplexByteStream = blockingDuplexByteStream2;
                    if (blockingDuplexByteStream != null) {
                        try {
                            blockingDuplexByteStream.close();
                        } finally {
                            lockdownPlistChannel3.close();
                        }
                    }
                    throw th;
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
            }
        } catch (java.lang.Throwable th3) {
            try {
                throw th3;
            } catch (java.lang.Throwable th4) {
                kotlin.io.CloseableKt.closeFinally(lockdownPlistChannel, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: compiled from: LockdownCarKitClient.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001a\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownCarKitClient$CarkitServiceStream;", "Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;", "service", "lockdown", "Ljava/io/Closeable;", "<init>", "(Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;Ljava/io/Closeable;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "send", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "data", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "recv", "maxBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "close", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class CarkitServiceStream implements com.shilapi.xcertplay.transport.BlockingDuplexByteStream {
        private final java.util.concurrent.atomic.AtomicBoolean closed;
        private final java.io.Closeable lockdown;
        private final com.shilapi.xcertplay.transport.BlockingDuplexByteStream service;

        public CarkitServiceStream(com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream, java.io.Closeable closeable) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(blockingDuplexByteStream, "service");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(closeable, "lockdown");
            this.service = blockingDuplexByteStream;
            this.lockdown = closeable;
            this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        }

        @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream
        public void send(byte[] data) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
            this.service.send(data);
        }

        @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream
        public byte[] recv(int maxBytes, long timeoutMillis) {
            return this.service.recv(maxBytes, timeoutMillis);
        }

        @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            if (this.closed.compareAndSet(false, true)) {
                try {
                    this.service.close();
                } finally {
                    this.lockdown.close();
                }
            }
        }
    }

    private final void fpRejectFault(com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary dictionary, java.lang.String str) throws com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        java.lang.String value;
        com.shilapi.xcertplay.transport.LockdownPlistValue lockdownPlistValue = dictionary.getEntries().get("Error");
        if (lockdownPlistValue == null) {
            return;
        }
        if (lockdownPlistValue instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Text) {
            value = ((com.shilapi.xcertplay.transport.LockdownPlistValue.Text) lockdownPlistValue).getValue();
        } else {
            if (!(lockdownPlistValue instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Integer)) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol(str + " response Error was not text or integer");
            }
            com.shilapi.xcertplay.transport.LockdownPlistValue lockdownPlistValue2 = dictionary.getEntries().get("ErrorString");
            com.shilapi.xcertplay.transport.LockdownPlistValue.Text text = lockdownPlistValue2 instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Text ? (com.shilapi.xcertplay.transport.LockdownPlistValue.Text) lockdownPlistValue2 : null;
            if (text == null || (value = text.getValue()) == null) {
                value = java.lang.String.valueOf(((com.shilapi.xcertplay.transport.LockdownPlistValue.Integer) lockdownPlistValue).getValue());
            }
        }
        throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Lockdown " + str + " failed: " + value);
    }

    /* JADX INFO: compiled from: LockdownCarKitClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownCarKitClient$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "STEP_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "CARKIT_SERVICE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
