package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LinuxI2cTransport.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/transport/LinuxI2cBridge;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "open", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "devicePath", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "transaction", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "handle", "address7Bit", "writeData", "readLength", "close", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LinuxI2cBridge {
    void close(int handle);

    int open(java.lang.String devicePath);

    byte[] transaction(int handle, int address7Bit, byte[] writeData, int readLength);
}
