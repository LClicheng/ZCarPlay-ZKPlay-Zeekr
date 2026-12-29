package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateReleaseLookup.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/update/UpdateReleaseLookup;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "latest", "Lcom/shilapi/xcertplay/update/UpdateRelease;", "installedVersion", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "userAgent", "openConnection", "Lkotlin/Function1;", "Ljava/net/URL;", "Ljava/net/URLConnection;", "packageName", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateReleaseLookup {
    public static final com.shilapi.xcertplay.update.UpdateReleaseLookup INSTANCE = new com.shilapi.xcertplay.update.UpdateReleaseLookup();

    public final com.shilapi.xcertplay.update.UpdateRelease latest(java.lang.String installedVersion, java.lang.String userAgent, kotlin.jvm.functions.Function1<? super java.net.URL, ? extends java.net.URLConnection> openConnection, java.lang.String packageName) {
        return null;
    }

    private UpdateReleaseLookup() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.update.UpdateRelease latest$default(com.shilapi.xcertplay.update.UpdateReleaseLookup updateReleaseLookup, java.lang.String str, java.lang.String str2, kotlin.jvm.functions.Function1 function1, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.update.UpdateReleaseLookup$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.update.UpdateReleaseLookup.latest$lambda$0((java.net.URL) obj2);
                }
            };
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        return updateReleaseLookup.latest(str, str2, function1, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.net.URLConnection latest$lambda$0(java.net.URL url) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return url.openConnection();
    }
}
