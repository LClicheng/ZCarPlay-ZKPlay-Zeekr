package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LinuxI2cTransport.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u00012\u00020\u0002:\u0001\u0015B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/transport/LinuxI2cTransport;", "Lcom/shilapi/xcertplay/transport/I2cTransport;", "Ljava/io/Closeable;", "bridge", "Lcom/shilapi/xcertplay/transport/LinuxI2cBridge;", "handle", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/transport/LinuxI2cBridge;I)V", "lock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "transaction", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "address7Bit", "writeData", "readLength", "close", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "checkOpen", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LinuxI2cTransport implements com.shilapi.xcertplay.transport.I2cTransport, java.io.Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.transport.LinuxI2cTransport.Companion INSTANCE = new com.shilapi.xcertplay.transport.LinuxI2cTransport.Companion(null);
    private static final kotlin.text.Regex I2C_DEVICE_PATH = new kotlin.text.Regex("/dev/i2c-[0-9]+");
    private static final int MAX_MESSAGE_LENGTH = 65535;
    private final com.shilapi.xcertplay.transport.LinuxI2cBridge bridge;
    private boolean closed;
    private final int handle;
    private final java.lang.Object lock;

    public /* synthetic */ LinuxI2cTransport(com.shilapi.xcertplay.transport.LinuxI2cBridge linuxI2cBridge, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(linuxI2cBridge, i);
    }

    private LinuxI2cTransport(com.shilapi.xcertplay.transport.LinuxI2cBridge linuxI2cBridge, int i) {
        this.bridge = linuxI2cBridge;
        this.handle = i;
        this.lock = new java.lang.Object();
    }

    @Override // com.shilapi.xcertplay.transport.I2cTransport
    public byte[] transaction(int address7Bit, byte[] writeData, int readLength) {
        byte[] bArrTransaction;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(writeData, "writeData");
        synchronized (this.lock) {
            checkOpen();
            INSTANCE.fpInspectTransaction(address7Bit, writeData, readLength);
            try {
                bArrTransaction = this.bridge.transaction(this.handle, address7Bit, writeData, readLength);
                if (bArrTransaction.length != readLength) {
                    throw new com.shilapi.xcertplay.transport.I2cTransportException.Protocol("I2C backend returned " + bArrTransaction.length + " bytes, expected " + readLength, null, 2, null);
                }
            } catch (com.shilapi.xcertplay.transport.LinuxI2cNativeException e) {
                throw INSTANCE.fpAtlasNativeFault(e);
            }
        }
        return bArrTransaction;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            try {
                this.bridge.close(this.handle);
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            } catch (com.shilapi.xcertplay.transport.LinuxI2cNativeException e) {
                throw INSTANCE.fpAtlasNativeFault(e);
            }
        }
    }

    private final void checkOpen() throws com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable {
        if (this.closed) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable("Linux I2C transport is closed", null, 2, null);
        }
    }

    /* JADX INFO: compiled from: LinuxI2cTransport.kt */
    @kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001d\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eJ \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/transport/LinuxI2cTransport$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_MESSAGE_LENGTH", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "I2C_DEVICE_PATH", "Lkotlin/text/Regex;", "open", "Lcom/shilapi/xcertplay/transport/LinuxI2cTransport;", "devicePath", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bridge", "Lcom/shilapi/xcertplay/transport/LinuxI2cBridge;", "open$shared", "validateTransaction", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "address7Bit", "writeData", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readLength", "mapNativeError", "Lcom/shilapi/xcertplay/transport/I2cTransportException;", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "Lcom/shilapi/xcertplay/transport/LinuxI2cNativeException;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.transport.LinuxI2cTransport open(java.lang.String devicePath) throws com.shilapi.xcertplay.transport.I2cTransportException {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(devicePath, "devicePath");
            return open$shared(devicePath, com.shilapi.xcertplay.transport.NativeLinuxI2cBridge.INSTANCE);
        }

        public final com.shilapi.xcertplay.transport.LinuxI2cTransport open$shared(java.lang.String devicePath, com.shilapi.xcertplay.transport.LinuxI2cBridge bridge) throws com.shilapi.xcertplay.transport.I2cTransportException {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(devicePath, "devicePath");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bridge, "bridge");
            if (!com.shilapi.xcertplay.transport.LinuxI2cTransport.I2C_DEVICE_PATH.matches(devicePath)) {
                throw new com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest("I2C device path must be /dev/i2c-N: " + devicePath);
            }
            try {
                return new com.shilapi.xcertplay.transport.LinuxI2cTransport(bridge, bridge.open(devicePath), null);
            } catch (com.shilapi.xcertplay.transport.LinuxI2cNativeException e) {
                throw fpAtlasNativeFault(e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void fpInspectTransaction(int i, byte[] bArr, int i2) throws com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest {
            if (i < 0 || i >= 128) {
                java.lang.String string = java.lang.Integer.toString(i, kotlin.text.CharsKt.checkRadix(16));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                throw new com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest("I2C address must be 7-bit: 0x" + string);
            }
            if (i2 < 0 || i2 >= 65536 || bArr.length > 65535) {
                throw new com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest("I2C message length must be at most 65535 bytes");
            }
            if (bArr.length == 0 && i2 == 0) {
                throw new com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest("I2C transaction must read or write data");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final com.shilapi.xcertplay.transport.I2cTransportException fpAtlasNativeFault(com.shilapi.xcertplay.transport.LinuxI2cNativeException linuxI2cNativeException) {
            int errnoCode = linuxI2cNativeException.getErrnoCode();
            if (errnoCode != 1) {
                if (errnoCode != 2 && errnoCode != 6 && errnoCode != 9) {
                    if (errnoCode != 13) {
                        if (errnoCode != 16 && errnoCode != 19) {
                            if (errnoCode == 110) {
                                java.lang.String message = linuxI2cNativeException.getMessage();
                                if (message == null) {
                                    message = "I2C transaction timed out";
                                }
                                return new com.shilapi.xcertplay.transport.I2cTransportException.TimedOut(message, linuxI2cNativeException);
                            }
                            if (errnoCode == 121) {
                                java.lang.String message2 = linuxI2cNativeException.getMessage();
                                if (message2 == null) {
                                    message2 = "I2C remote NACK";
                                }
                                return new com.shilapi.xcertplay.transport.I2cTransportException.Nack(message2);
                            }
                            java.lang.String message3 = linuxI2cNativeException.getMessage();
                            if (message3 == null) {
                                message3 = "I2C native operation failed";
                            }
                            return new com.shilapi.xcertplay.transport.I2cTransportException.Protocol(message3, linuxI2cNativeException);
                        }
                    }
                }
                java.lang.String message4 = linuxI2cNativeException.getMessage();
                if (message4 == null) {
                    message4 = "I2C device unavailable";
                }
                return new com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable(message4, linuxI2cNativeException);
            }
            java.lang.String message5 = linuxI2cNativeException.getMessage();
            if (message5 == null) {
                message5 = "I2C permission denied";
            }
            return new com.shilapi.xcertplay.transport.I2cTransportException.PermissionDenied(message5);
        }
    }
}
