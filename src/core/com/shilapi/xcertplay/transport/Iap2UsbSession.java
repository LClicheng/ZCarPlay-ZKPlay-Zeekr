package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: IphoneUsbHost.kt */
@kotlin.Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u0000 02\u00020\u0001:\u00010B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010\"\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020#J\b\u0010$\u001a\u00020\nH\u0016J\b\u0010%\u001a\u00020\nH\u0002J\b\u0010&\u001a\u00020\nH\u0002J\u001a\u0010'\u001a\u0004\u0018\u00010\u001d2\u0006\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020!H\u0002J\u001c\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\t2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.H\u0002J\u0010\u0010/\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2UsbSession;", "Ljava/io/Closeable;", "connection", "Landroid/hardware/usb/UsbDeviceConnection;", "outEndpoint", "Landroid/hardware/usb/UsbEndpoint;", "inEndpoint", "onDiagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/hardware/usb/UsbDeviceConnection;Landroid/hardware/usb/UsbEndpoint;Landroid/hardware/usb/UsbEndpoint;Lkotlin/jvm/functions/Function1;)V", "stateLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readLock", "writeLock", "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "failure", "Lcom/shilapi/xcertplay/transport/IphoneUsbException;", "pendingRead", "Landroid/hardware/usb/UsbRequest;", "readQueuePolicy", "Lcom/shilapi/xcertplay/transport/UsbReadQueuePolicy;", "requests", "Lcom/shilapi/xcertplay/transport/UsbRequestQueue;", "write", "data", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "directReadBuffer", "Ljava/nio/ByteBuffer;", "read", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "close", "checkOpen", "checkOpenLocked", "drainTimedOutRead", "request", "buffer", "failSession", "Lcom/shilapi/xcertplay/transport/IphoneUsbException$DeviceUnavailable;", "message", "cause", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "requestDiagnostics", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2UsbSession implements java.io.Closeable {

    @java.lang.Deprecated
    public static final long CANCEL_DRAIN_TIMEOUT_MILLIS = 1000;
    private static final com.shilapi.xcertplay.transport.Iap2UsbSession.Companion Companion = new com.shilapi.xcertplay.transport.Iap2UsbSession.Companion(null);

    @java.lang.Deprecated
    public static final int USBMUX_READ_CHUNK_BYTES = 65536;
    private boolean closed;
    private final android.hardware.usb.UsbDeviceConnection connection;
    private final java.nio.ByteBuffer directReadBuffer;
    private com.shilapi.xcertplay.transport.IphoneUsbException failure;
    private final android.hardware.usb.UsbEndpoint inEndpoint;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onDiagnostic;
    private final android.hardware.usb.UsbEndpoint outEndpoint;
    private android.hardware.usb.UsbRequest pendingRead;
    private final java.lang.Object readLock;
    private final com.shilapi.xcertplay.transport.UsbReadQueuePolicy readQueuePolicy;
    private final com.shilapi.xcertplay.transport.UsbRequestQueue requests;
    private final java.lang.Object stateLock;
    private final java.lang.Object writeLock;

    /* JADX WARN: Multi-variable type inference failed */
    public Iap2UsbSession(android.hardware.usb.UsbDeviceConnection usbDeviceConnection, android.hardware.usb.UsbEndpoint usbEndpoint, android.hardware.usb.UsbEndpoint usbEndpoint2, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDeviceConnection, "connection");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbEndpoint, "outEndpoint");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbEndpoint2, "inEndpoint");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onDiagnostic");
        this.connection = usbDeviceConnection;
        this.outEndpoint = usbEndpoint;
        this.inEndpoint = usbEndpoint2;
        this.onDiagnostic = function1;
        this.stateLock = new java.lang.Object();
        this.readLock = new java.lang.Object();
        this.writeLock = new java.lang.Object();
        this.readQueuePolicy = com.shilapi.xcertplay.transport.UsbReadQueuePolicy.INSTANCE.fpForActivePlatform();
        this.requests = new com.shilapi.xcertplay.transport.UsbRequestQueue(usbDeviceConnection, "usbmux-read-reaper");
        java.nio.ByteBuffer byteBufferAllocateDirect = java.nio.ByteBuffer.allocateDirect(65536);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "allocateDirect(...)");
        this.directReadBuffer = byteBufferAllocateDirect;
    }

    public /* synthetic */ Iap2UsbSession(android.hardware.usb.UsbDeviceConnection usbDeviceConnection, android.hardware.usb.UsbEndpoint usbEndpoint, android.hardware.usb.UsbEndpoint usbEndpoint2, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(usbDeviceConnection, usbEndpoint, usbEndpoint2, (i & 8) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2UsbSession$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.Iap2UsbSession._init_$lambda$0((java.lang.String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final void write(byte[] data, int timeoutMillis) {
        int iBulkTransfer;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        synchronized (this.writeLock) {
            checkOpen();
            if (timeoutMillis <= 0) {
                throw new java.lang.IllegalArgumentException("timeoutMillis must be positive".toString());
            }
            if (data.length != 0 && (iBulkTransfer = this.connection.bulkTransfer(this.outEndpoint, data, data.length, timeoutMillis)) != data.length) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("USBMUX write transferred " + iBulkTransfer + " of " + data.length + " bytes", null, 2, null);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final byte[] read(long timeoutMillis) {
        com.shilapi.xcertplay.transport.UsbReadQueueResult usbReadQueueResultQueue;
        byte[] bArrFpDrainTimedOutScan;
        synchronized (this.readLock) {
            checkOpen();
            if (timeoutMillis <= 0) {
                throw new java.lang.IllegalArgumentException("timeoutMillis must be positive".toString());
            }
            final android.hardware.usb.UsbRequest usbRequest = new android.hardware.usb.UsbRequest();
            try {
                try {
                    try {
                        if (!usbRequest.initialize(this.connection, this.inEndpoint)) {
                            throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("Android could not initialize USBMUX read request (" + fpReqDiag(timeoutMillis) + ")", null, 2, null);
                        }
                        java.nio.ByteBuffer byteBuffer = this.directReadBuffer;
                        byteBuffer.clear();
                        synchronized (this.stateLock) {
                            checkOpenLocked();
                            this.pendingRead = usbRequest;
                            usbReadQueueResultQueue = this.readQueuePolicy.queue(byteBuffer, new com.shilapi.xcertplay.transport.Iap2UsbSession$read$1$queueResult$1$1(this), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2UsbSession$$ExternalSyntheticLambda0
                                public final java.lang.Object invoke(java.lang.Object obj) {
                                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.transport.Iap2UsbSession.read$lambda$9$lambda$5$lambda$4(this.f$0, usbRequest, (java.nio.ByteBuffer) obj));
                                }
                            });
                        }
                        if (!usbReadQueueResultQueue.fpFetchQueued()) {
                            java.lang.String strFpReqDiag = fpReqDiag(timeoutMillis);
                            int iFpFetchInitialBytes = usbReadQueueResultQueue.fpFetchInitialBytes();
                            java.lang.Object objFpFetchDegradeBytes = usbReadQueueResultQueue.fpFetchDegradeBytes();
                            if (objFpFetchDegradeBytes == null) {
                                objFpFetchDegradeBytes = "not_attempted";
                            }
                            throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("Android could not queue USBMUX read request (" + strFpReqDiag + " firstBytes=" + iFpFetchInitialBytes + " fallbackBytes=" + objFpFetchDegradeBytes + ")", null, 2, null);
                        }
                        if (usbReadQueueResultQueue.fpFetchDegradeBytes() != null) {
                            try {
                                kotlin.Result.Companion companion = kotlin.Result.Companion;
                                com.shilapi.xcertplay.transport.Iap2UsbSession iap2UsbSession = this;
                                this.onDiagnostic.invoke("USBMUX read queue compatibility fallback api=" + android.os.Build.VERSION.SDK_INT + " endpoint=" + com.shilapi.xcertplay.transport.IphoneUsbHostKt.fpDescribeBusEndpoint(this.inEndpoint) + " firstBytes=" + usbReadQueueResultQueue.fpFetchInitialBytes() + " fallbackBytes=" + usbReadQueueResultQueue.fpFetchDegradeBytes());
                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            } catch (java.lang.Throwable th) {
                                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                            }
                        }
                        try {
                            android.hardware.usb.UsbRequest usbRequestAwait = this.requests.await(timeoutMillis);
                            if (usbRequestAwait == null) {
                                throw failSession$default(this, "Android returned no USBMUX read request", null, 2, null);
                            }
                            if (usbRequestAwait != usbRequest) {
                                throw failSession$default(this, "Android completed an unexpected USB request", null, 2, null);
                            }
                            bArrFpDrainTimedOutScan = new byte[byteBuffer.position()];
                            byteBuffer.flip();
                            byteBuffer.get(bArrFpDrainTimedOutScan);
                            synchronized (this.stateLock) {
                                if (this.pendingRead == usbRequest) {
                                    this.pendingRead = null;
                                }
                                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                            }
                            usbRequest.cancel();
                            usbRequest.close();
                        } catch (java.util.concurrent.TimeoutException unused) {
                            bArrFpDrainTimedOutScan = fpDrainTimedOutScan(usbRequest, byteBuffer);
                            synchronized (this.stateLock) {
                                if (this.pendingRead == usbRequest) {
                                    this.pendingRead = null;
                                }
                                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                                usbRequest.cancel();
                            }
                        }
                    } catch (java.lang.Throwable th2) {
                        synchronized (this.stateLock) {
                            if (this.pendingRead == usbRequest) {
                                this.pendingRead = null;
                            }
                            kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                            if (0 != 0) {
                                usbRequest.cancel();
                            }
                            usbRequest.close();
                            throw th2;
                        }
                    }
                } catch (com.shilapi.xcertplay.transport.IphoneUsbException e) {
                    throw e;
                }
            } catch (java.lang.RuntimeException e2) {
                throw fpFailSess("USBMUX read failed", e2);
            }
        }
        return bArrFpDrainTimedOutScan;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean read$lambda$9$lambda$5$lambda$4(com.shilapi.xcertplay.transport.Iap2UsbSession iap2UsbSession, android.hardware.usb.UsbRequest usbRequest, java.nio.ByteBuffer byteBuffer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(byteBuffer, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return iap2UsbSession.requests.queue(usbRequest, byteBuffer);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.stateLock) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            android.hardware.usb.UsbRequest usbRequest = this.pendingRead;
            if (usbRequest != null) {
                usbRequest.cancel();
            }
            this.requests.close();
            this.connection.close();
        }
    }

    private final void checkOpen() {
        synchronized (this.stateLock) {
            checkOpenLocked();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkOpenLocked() throws com.shilapi.xcertplay.transport.IphoneUsbException {
        com.shilapi.xcertplay.transport.IphoneUsbException iphoneUsbException = this.failure;
        if (iphoneUsbException != null) {
            throw iphoneUsbException;
        }
        if (this.closed) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("USBMUX session is closed", null, 2, null);
        }
    }

    private final byte[] fpDrainTimedOutScan(android.hardware.usb.UsbRequest usbRequest, java.nio.ByteBuffer byteBuffer) throws com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable {
        java.lang.String str;
        boolean zCancel = usbRequest.cancel();
        try {
            if (this.requests.await(1000L) != usbRequest) {
                throw failSession$default(this, "Android did not drain the cancelled USBMUX read request", null, 2, null);
            }
            if (byteBuffer.position() == 0) {
                return null;
            }
            byte[] bArr = new byte[byteBuffer.position()];
            byteBuffer.flip();
            byteBuffer.get(bArr);
            return bArr;
        } catch (java.util.concurrent.TimeoutException unused) {
            if (zCancel) {
                str = "Timed out draining cancelled USBMUX read request";
            } else {
                str = "Android could not cancel timed out USBMUX read request";
            }
            throw failSession$default(this, str, null, 2, null);
        }
    }

    static /* synthetic */ com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable failSession$default(com.shilapi.xcertplay.transport.Iap2UsbSession iap2UsbSession, java.lang.String str, java.lang.Throwable th, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        return iap2UsbSession.fpFailSess(str, th);
    }

    private final com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable fpFailSess(java.lang.String str, java.lang.Throwable th) {
        com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable deviceUnavailable = new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable(str, th);
        synchronized (this.stateLock) {
            if (this.failure == null) {
                this.failure = deviceUnavailable;
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        return deviceUnavailable;
    }

    private final java.lang.String fpReqDiag(long j) {
        return "api=" + android.os.Build.VERSION.SDK_INT + " endpoint=" + com.shilapi.xcertplay.transport.IphoneUsbHostKt.fpDescribeBusEndpoint(this.inEndpoint) + " timeoutMs=" + j;
    }

    /* JADX INFO: compiled from: IphoneUsbHost.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2UsbSession$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "USBMUX_READ_CHUNK_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "CANCEL_DRAIN_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
