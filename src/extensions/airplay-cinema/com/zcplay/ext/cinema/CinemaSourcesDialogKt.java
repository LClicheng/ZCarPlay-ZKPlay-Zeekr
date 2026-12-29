package com.zcplay.ext.cinema;

import android.security.NetworkSecurityPolicy;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaSourcesDialog.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"verifyCinemaUrlNetwork", "", "url", "Ljava/net/URL;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CinemaSourcesDialogKt {
    public static final void verifyCinemaUrlNetwork(URL url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.areEqual(url.getProtocol(), "http") && !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(url.getHost())) {
            throw new IllegalArgumentException("当前系统限制 HTTP 明文链接，请选择 HTTPS 源");
        }
    }
}
