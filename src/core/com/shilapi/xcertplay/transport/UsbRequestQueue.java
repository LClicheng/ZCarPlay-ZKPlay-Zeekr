package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: UsbRequestQueue.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/transport/UsbRequestQueue;", "Ljava/io/Closeable;", "connection", "Landroid/hardware/usb/UsbDeviceConnection;", "threadName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/hardware/usb/UsbDeviceConnection;Ljava/lang/String;)V", "reaper", "Lcom/shilapi/xcertplay/transport/UsbCompletionReaper;", "Landroid/hardware/usb/UsbRequest;", "queue", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "request", "buffer", "Ljava/nio/ByteBuffer;", "await", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "close", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UsbRequestQueue implements java.io.Closeable {
    private final android.hardware.usb.UsbDeviceConnection connection;
    private final com.shilapi.xcertplay.transport.UsbCompletionReaper<android.hardware.usb.UsbRequest> reaper;

    public UsbRequestQueue(android.hardware.usb.UsbDeviceConnection usbDeviceConnection, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDeviceConnection, "connection");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "threadName");
        this.connection = usbDeviceConnection;
        this.reaper = android.os.Build.VERSION.SDK_INT >= 26 ? null : new com.shilapi.xcertplay.transport.UsbCompletionReaper<>(str, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.UsbRequestQueue$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.transport.UsbRequestQueue.reaper$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.hardware.usb.UsbRequest reaper$lambda$0(com.shilapi.xcertplay.transport.UsbRequestQueue usbRequestQueue) {
        return usbRequestQueue.connection.requestWait();
    }

    public final boolean queue(android.hardware.usb.UsbRequest request, java.nio.ByteBuffer buffer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            return request.queue(buffer);
        }
        if (buffer.position() != 0) {
            throw new java.lang.IllegalArgumentException("Android 7 USB reads must start at buffer position 0".toString());
        }
        boolean zQueue = request.queue(buffer, buffer.remaining());
        if (zQueue) {
            com.shilapi.xcertplay.transport.UsbCompletionReaper<android.hardware.usb.UsbRequest> usbCompletionReaper = this.reaper;
            kotlin.jvm.internal.Intrinsics.checkNotNull(usbCompletionReaper);
            usbCompletionReaper.fpOpQueued();
        }
        return zQueue;
    }

    public final android.hardware.usb.UsbRequest await(long timeoutMillis) throws java.util.concurrent.TimeoutException {
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            return this.connection.requestWait(timeoutMillis);
        }
        com.shilapi.xcertplay.transport.UsbCompletionReaper<android.hardware.usb.UsbRequest> usbCompletionReaper = this.reaper;
        kotlin.jvm.internal.Intrinsics.checkNotNull(usbCompletionReaper);
        return usbCompletionReaper.await(timeoutMillis);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.shilapi.xcertplay.transport.UsbCompletionReaper<android.hardware.usb.UsbRequest> usbCompletionReaper = this.reaper;
        if (usbCompletionReaper != null) {
            usbCompletionReaper.close();
        }
    }
}
