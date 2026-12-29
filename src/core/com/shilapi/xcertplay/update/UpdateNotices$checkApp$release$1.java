package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateNotices.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class UpdateNotices$checkApp$release$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.net.URL, java.net.URLConnection> {
    UpdateNotices$checkApp$release$1(java.lang.Object obj) {
        super(1, obj, android.net.Network.class, "openConnection", "openConnection(Ljava/net/URL;)Ljava/net/URLConnection;", 0);
    }

    public final java.net.URLConnection invoke(java.net.URL url) {
        return ((android.net.Network) this.receiver).openConnection(url);
    }
}
