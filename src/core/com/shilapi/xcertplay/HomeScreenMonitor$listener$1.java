package com.shilapi.xcertplay;

/* JADX INFO: compiled from: HomeScreenMonitor.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class HomeScreenMonitor$listener$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> {
    HomeScreenMonitor$listener$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.HomeScreenMonitor.class, "handleForegroundPackage", "handleForegroundPackage(Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((java.lang.String) obj);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p0");
        ((com.shilapi.xcertplay.HomeScreenMonitor) this.receiver).handleForegroundPackage(str);
    }
}
