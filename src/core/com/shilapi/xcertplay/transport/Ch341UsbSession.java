package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Ch341UsbHost.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0001%B)\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016J-\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u001cJ\b\u0010\u001d\u001a\u00020\u0011H\u0016J2\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u000fH\u0002J\u0018\u0010#\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020!H\u0002J\f\u0010$\u001a\u00020!*\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341UsbSession;", "Ljava/io/Closeable;", "connection", "Landroid/hardware/usb/UsbDeviceConnection;", "usbInterface", "Landroid/hardware/usb/UsbInterface;", "inputEndpoint", "Landroid/hardware/usb/UsbEndpoint;", "outputEndpoint", "<init>", "(Landroid/hardware/usb/UsbDeviceConnection;Landroid/hardware/usb/UsbInterface;Landroid/hardware/usb/UsbEndpoint;Landroid/hardware/usb/UsbEndpoint;)V", "getInputEndpoint", "()Landroid/hardware/usb/UsbEndpoint;", "getOutputEndpoint", "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bulkWrite", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "data", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bulkWrite$shared", "bulkReadAtMost", "maxLength", "firstPacketMillis", "quietMillis", "allowEmpty", "bulkReadAtMost$shared", "close", "transfer", "endpoint", "operation", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "clearHaltOnFailure", "clearEndpointHalt", "toHexPreview", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Ch341UsbSession implements java.io.Closeable {
    private static final com.shilapi.xcertplay.transport.Ch341UsbSession.Companion Companion = new com.shilapi.xcertplay.transport.Ch341UsbSession.Companion(null);

    @java.lang.Deprecated
    public static final int MAX_USB_PACKET_BYTES = 32;

    @java.lang.Deprecated
    public static final long NANOS_PER_MILLI = 1000000;

    @java.lang.Deprecated
    public static final int RECOVERY_TIMEOUT_MILLIS = 200;

    @java.lang.Deprecated
    public static final java.lang.String TAG = "Ch341UsbHost";

    @java.lang.Deprecated
    public static final int USB_FEATURE_ENDPOINT_HALT = 0;

    @java.lang.Deprecated
    public static final int USB_RECIP_ENDPOINT = 2;

    @java.lang.Deprecated
    public static final int USB_REQUEST_CLEAR_FEATURE = 1;
    private boolean closed;
    private final android.hardware.usb.UsbDeviceConnection connection;
    private final android.hardware.usb.UsbEndpoint inputEndpoint;
    private final android.hardware.usb.UsbEndpoint outputEndpoint;
    private final android.hardware.usb.UsbInterface usbInterface;

    public Ch341UsbSession(android.hardware.usb.UsbDeviceConnection usbDeviceConnection, android.hardware.usb.UsbInterface usbInterface, android.hardware.usb.UsbEndpoint usbEndpoint, android.hardware.usb.UsbEndpoint usbEndpoint2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDeviceConnection, "connection");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbInterface, "usbInterface");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbEndpoint, "inputEndpoint");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbEndpoint2, "outputEndpoint");
        this.connection = usbDeviceConnection;
        this.usbInterface = usbInterface;
        this.inputEndpoint = usbEndpoint;
        this.outputEndpoint = usbEndpoint2;
    }

    /* JADX INFO: renamed from: fpFetchInEndpoint, reason: from getter */
    public final android.hardware.usb.UsbEndpoint getInputEndpoint() {
        return this.inputEndpoint;
    }

    /* JADX INFO: renamed from: fpFetchOutEndpoint, reason: from getter */
    public final android.hardware.usb.UsbEndpoint getOutputEndpoint() {
        return this.outputEndpoint;
    }

    public final synchronized void bulkWrite$shared(byte[] data, int timeoutMillis) throws java.lang.Throwable {
        try {
            try {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
                int iTransfer$default = transfer$default(this, this.outputEndpoint, data, timeoutMillis, "write", false, 16, null);
                if (iTransfer$default == data.length) {
                    return;
                }
                com.shilapi.xcertplay.DiagnosticLog.w(TAG, "bulk write sent " + iTransfer$default + " of " + data.length + " bytes: " + fpOpToHexPreview(data));
                throw new com.shilapi.xcertplay.transport.I2cTransportException.Protocol("CH341 bulk write transferred " + iTransfer$default + " of " + data.length + " bytes", null, 2, null);
            } catch (java.lang.Throwable th) {
                th = th;
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
        }
    }

    public final synchronized byte[] bulkReadAtMost$shared(int maxLength, int firstPacketMillis, int quietMillis, boolean allowEmpty) {
        if (maxLength < 0) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest("Bulk read length must not be negative");
        }
        if (maxLength == 0) {
            return new byte[0];
        }
        if (firstPacketMillis <= 0 || quietMillis <= 0) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest("Bulk transfer timeout must be positive");
        }
        byte[] bArr = new byte[maxLength];
        int iMin = java.lang.Math.min(kotlin.ranges.RangesKt.coerceAtLeast(this.inputEndpoint.getMaxPacketSize(), 1), 32);
        int i = 0;
        while (i < maxLength) {
            byte[] bArr2 = new byte[java.lang.Math.min(maxLength - i, iMin)];
            int i2 = i == 0 ? firstPacketMillis : quietMillis;
            try {
                int iTransfer = transfer(this.inputEndpoint, bArr2, i2, "read", i == 0 && !allowEmpty);
                if (iTransfer <= 0) {
                    if (i > 0 || allowEmpty) {
                        break;
                        break;
                    }
                    throw new com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable("CH341 bulk read returned no data", null, 2, null);
                }
                java.lang.System.arraycopy(bArr2, 0, bArr, i, iTransfer);
                i += iTransfer;
            } catch (com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable e) {
                if (i <= 0 && !allowEmpty) {
                    throw e;
                }
                com.shilapi.xcertplay.DiagnosticLog.d(TAG, "bulk read ended early at " + i + " of " + maxLength + " bytes (quiet-packet timeout of " + i2 + "ms; accepted as end of answer)");
            }
        }
        if (i != maxLength) {
            com.shilapi.xcertplay.DiagnosticLog.d(TAG, "bulk read answered " + i + " of " + maxLength + " bytes (allowEmpty=" + allowEmpty + ")");
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, i);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.connection.releaseInterface(this.usbInterface);
        this.connection.close();
    }

    static /* synthetic */ int transfer$default(com.shilapi.xcertplay.transport.Ch341UsbSession ch341UsbSession, android.hardware.usb.UsbEndpoint usbEndpoint, byte[] bArr, int i, java.lang.String str, boolean z, int i2, java.lang.Object obj) {
        if ((i2 & 16) != 0) {
            z = true;
        }
        return ch341UsbSession.transfer(usbEndpoint, bArr, i, str, z);
    }

    private final int transfer(android.hardware.usb.UsbEndpoint endpoint, byte[] data, int timeoutMillis, java.lang.String operation, boolean clearHaltOnFailure) throws com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest, com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable, com.shilapi.xcertplay.transport.I2cTransportException.PermissionDenied {
        if (this.closed) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable("CH341 USB session is closed", null, 2, null);
        }
        if (data.length == 0) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest("Bulk " + operation + " data must not be empty");
        }
        if (timeoutMillis <= 0) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest("Bulk transfer timeout must be positive");
        }
        try {
            int iBulkTransfer = this.connection.bulkTransfer(endpoint, data, data.length, timeoutMillis);
            if (iBulkTransfer >= 0) {
                return iBulkTransfer;
            }
            fpPurgeEndpointHalt(endpoint, operation);
            throw new com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable("CH341 bulk " + operation + " failed or timed out", null, 2, null);
        } catch (java.lang.SecurityException unused) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.PermissionDenied("USB permission was denied during bulk " + operation);
        } catch (java.lang.RuntimeException e) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable("CH341 bulk " + operation + " failed", e);
        }
    }

    private final void fpPurgeEndpointHalt(android.hardware.usb.UsbEndpoint usbEndpoint, java.lang.String str) {
        int iControlTransfer;
        try {
            iControlTransfer = this.connection.controlTransfer(2, 1, 0, usbEndpoint.getAddress(), null, 0, 200);
        } catch (java.lang.RuntimeException e) {
            com.shilapi.xcertplay.DiagnosticLog.w(TAG, "halt clear on endpoint " + usbEndpoint.getAddress() + " threw after failed bulk " + str, e);
            iControlTransfer = -1;
        }
        com.shilapi.xcertplay.DiagnosticLog.w(TAG, "bulk " + str + " failed; halt clear on endpoint " + usbEndpoint.getAddress() + " returned " + iControlTransfer);
    }

    private final java.lang.String fpOpToHexPreview(byte[] bArr) {
        return kotlin.collections.ArraysKt.joinToString$default(bArr, " ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Ch341UsbSession$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.Ch341UsbSession.toHexPreview$lambda$0(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence toHexPreview$lambda$0(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Byte.valueOf(b)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: compiled from: Ch341UsbHost.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341UsbSession$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "NANOS_PER_MILLI", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_USB_PACKET_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RECOVERY_TIMEOUT_MILLIS", "USB_REQUEST_CLEAR_FEATURE", "USB_FEATURE_ENDPOINT_HALT", "USB_RECIP_ENDPOINT", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
