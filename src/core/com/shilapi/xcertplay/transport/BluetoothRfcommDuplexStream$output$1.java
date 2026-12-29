package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: BluetoothRfcommDuplexStream.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class BluetoothRfcommDuplexStream$output$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.io.OutputStream> {
    BluetoothRfcommDuplexStream$output$1(java.lang.Object obj) {
        super(0, obj, com.shilapi.xcertplay.transport.BluetoothRfcommSocketAccess.class, "outputStream", "outputStream()Ljava/io/OutputStream;", 0);
    }

    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final java.io.OutputStream m713invoke() {
        return ((com.shilapi.xcertplay.transport.BluetoothRfcommSocketAccess) this.receiver).outputStream();
    }
}
