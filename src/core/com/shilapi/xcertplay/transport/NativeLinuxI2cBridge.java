package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LinuxI2cTransport.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0005H\u0016¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/transport/NativeLinuxI2cBridge;", "Lcom/shilapi/xcertplay/transport/LinuxI2cBridge;", "<init>", "()V", "open", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "devicePath", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "transaction", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "handle", "address7Bit", "writeData", "readLength", "close", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class NativeLinuxI2cBridge implements com.shilapi.xcertplay.transport.LinuxI2cBridge {
    public static final com.shilapi.xcertplay.transport.NativeLinuxI2cBridge INSTANCE = new com.shilapi.xcertplay.transport.NativeLinuxI2cBridge();

    private NativeLinuxI2cBridge() {
    }

    static {
        java.lang.System.loadLibrary("xcertplay_i2c");
    }

    @Override // com.shilapi.xcertplay.transport.LinuxI2cBridge
    public int open(java.lang.String devicePath) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(devicePath, "devicePath");
        return com.shilapi.xcertplay.transport.LinuxI2cNative.INSTANCE.open(devicePath);
    }

    @Override // com.shilapi.xcertplay.transport.LinuxI2cBridge
    public byte[] transaction(int handle, int address7Bit, byte[] writeData, int readLength) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(writeData, "writeData");
        return com.shilapi.xcertplay.transport.LinuxI2cNative.INSTANCE.transaction(handle, address7Bit, writeData, readLength);
    }

    @Override // com.shilapi.xcertplay.transport.LinuxI2cBridge
    public void close(int handle) {
        com.shilapi.xcertplay.transport.LinuxI2cNative.INSTANCE.close(handle);
    }
}
