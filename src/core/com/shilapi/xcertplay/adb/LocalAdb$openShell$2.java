package com.shilapi.xcertplay.adb;

/* JADX INFO: compiled from: LocalAdb.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class LocalAdb$openShell$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<com.shilapi.xcertplay.adb.AdbPacket> {
    LocalAdb$openShell$2(java.lang.Object obj) {
        super(0, obj, com.shilapi.xcertplay.adb.LocalAdb.class, "receive", "receive()Lcom/shilapi/xcertplay/adb/AdbPacket;", 0);
    }

    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final com.shilapi.xcertplay.adb.AdbPacket m468invoke() {
        return ((com.shilapi.xcertplay.adb.LocalAdb) this.receiver).receive();
    }
}
