package com.shilapi.xcertplay.adb;

/* JADX INFO: compiled from: LocalAdb.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class LocalAdb$openShell$4 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<kotlin.Unit> {
    LocalAdb$openShell$4(java.lang.Object obj) {
        super(0, obj, com.shilapi.xcertplay.adb.LocalAdb.class, "closeQuietly", "closeQuietly()V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        m469invoke();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m469invoke() {
        ((com.shilapi.xcertplay.adb.LocalAdb) this.receiver).closeQuietly();
    }
}
