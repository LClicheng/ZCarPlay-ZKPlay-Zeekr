package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateClient.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0000¢\u0006\u0002\b\u0015J9\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00170\u001bH\u0000¢\u0006\u0002\b\u001cJ\u0018\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/shilapi/xcertplay/update/UpdateClient;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "RELEASES_URL", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "CONNECT_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "READ_TIMEOUT_MILLIS", "MAXIMUM_DOWNLOAD_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAXIMUM_TEXT_BYTES", "BUFFER_BYTES", "fetchText", "url", "accept", "userAgent", "openConnection", "Lkotlin/Function1;", "Ljava/net/URL;", "Ljava/net/URLConnection;", "fetchText$common", "download", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "destination", "Ljava/io/File;", "onProgress", "Lkotlin/Function2;", "download$common", "readUtf8Limited", "stream", "Ljava/io/InputStream;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateClient {
    private static final int BUFFER_BYTES = 65536;
    private static final int CONNECT_TIMEOUT_MILLIS = 10000;
    public static final com.shilapi.xcertplay.update.UpdateClient INSTANCE = new com.shilapi.xcertplay.update.UpdateClient();
    public static final long MAXIMUM_DOWNLOAD_BYTES = 67108864;
    private static final int MAXIMUM_TEXT_BYTES = 4194304;
    private static final int READ_TIMEOUT_MILLIS = 30000;
    public static final java.lang.String RELEASES_URL = "https://offline.invalid/updates";

    public final void download$common(java.lang.String url, java.io.File destination, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Long, kotlin.Unit> onProgress) throws java.io.IOException {
        throw new java.io.IOException("offline");
    }

    public final java.lang.String fetchText$common(java.lang.String url, java.lang.String accept, java.lang.String userAgent, kotlin.jvm.functions.Function1<? super java.net.URL, ? extends java.net.URLConnection> openConnection) throws java.io.IOException {
        throw new java.io.IOException("offline");
    }

    private UpdateClient() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ java.lang.String fetchText$common$default(com.shilapi.xcertplay.update.UpdateClient updateClient, java.lang.String str, java.lang.String str2, java.lang.String str3, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.update.UpdateClient$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.update.UpdateClient.fetchText$lambda$0((java.net.URL) obj2);
                }
            };
        }
        return updateClient.fetchText$common(str, str2, str3, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.net.URLConnection fetchText$lambda$0(java.net.URL url) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return url.openConnection();
    }

    private final java.lang.String fpScanUtf8Limited(java.lang.String str, java.io.InputStream inputStream) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        byte[] bArr = new byte[com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES];
        int i = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 < 0) {
                java.lang.String string = byteArrayOutputStream.toString("UTF-8");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            i += i2;
            if (i > 4194304) {
                throw new java.io.IOException("Response from " + str + " is too large");
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }
}
