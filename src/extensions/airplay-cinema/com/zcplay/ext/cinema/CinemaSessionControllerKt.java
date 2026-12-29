package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaSessionController.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"webCastLabel", "", "Lcom/zcplay/ext/cinema/CinemaUiState;", "zh", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CinemaSessionControllerKt {
    public static final String fpWebMirrorCaption(CinemaUiState cinemaUiState, boolean z) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "<this>");
        if (!StringsKt.isBlank(cinemaUiState.fpFetchWebMirrorUri())) {
            return StringsKt.substringBefore$default(cinemaUiState.fpFetchWebMirrorUri(), '#', (String) null, 2, (Object) null);
        }
        if (!cinemaUiState.fpFetchReceiverRunning()) {
            return z ? "等待投屏服务" : "Waiting for casting";
        }
        if (StringsKt.isBlank(cinemaUiState.fpFetchLanIp())) {
            return z ? "连接 Wi-Fi 或个人热点" : "Connect to Wi-Fi or a hotspot";
        }
        return z ? "扫码服务未就绪" : "Casting unavailable";
    }
}
