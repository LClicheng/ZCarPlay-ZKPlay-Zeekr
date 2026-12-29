package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: BluetoothRfcommDuplexStream.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/transport/BluetoothRfcommSocketAccess;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "inputStream", "Ljava/io/InputStream;", "outputStream", "Ljava/io/OutputStream;", "close", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BluetoothRfcommSocketAccess {
    void close();

    java.io.InputStream inputStream();

    java.io.OutputStream outputStream();
}
