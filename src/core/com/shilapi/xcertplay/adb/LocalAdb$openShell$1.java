package com.shilapi.xcertplay.adb;

/* JADX INFO: compiled from: LocalAdb.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class LocalAdb$openShell$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<com.shilapi.xcertplay.adb.AdbPacket, kotlin.Unit> {
    LocalAdb$openShell$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.adb.LocalAdb.class, "send", "send(Lcom/shilapi/xcertplay/adb/AdbPacket;)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) throws java.io.IOException {
        invoke((com.shilapi.xcertplay.adb.AdbPacket) obj);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(com.shilapi.xcertplay.adb.AdbPacket adbPacket) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(adbPacket, "p0");
        ((com.shilapi.xcertplay.adb.LocalAdb) this.receiver).send(adbPacket);
    }
}
