package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayPeerDiagnostics.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayPeerDiagnostics;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "modelToken", "Lkotlin/text/Regex;", "versionToken", "summary", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "model", "osVersion", "sourceVersion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayPeerDiagnostics {
    public static final com.shilapi.xcertplay.airplay.AirPlayPeerDiagnostics INSTANCE = new com.shilapi.xcertplay.airplay.AirPlayPeerDiagnostics();
    private static final kotlin.text.Regex modelToken = new kotlin.text.Regex("(?:iPhone|iPad|iPod)[0-9]{1,3},[0-9]{1,3}");
    private static final kotlin.text.Regex versionToken = new kotlin.text.Regex("[0-9][0-9A-Za-z._-]{0,39}");

    private AirPlayPeerDiagnostics() {
    }

    private static final java.lang.String summary$version(java.lang.String str) {
        if (!versionToken.matches(str)) {
            str = null;
        }
        return str == null ? "not_reported" : str;
    }

    public final java.lang.String summary(java.lang.String model, java.lang.String osVersion, java.lang.String sourceVersion) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(model, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sourceVersion, "sourceVersion");
        if (!modelToken.matches(model)) {
            model = null;
        }
        if (model == null) {
            model = "not_reported";
        }
        return "Phone display peer model=" + model + " ios=" + summary$version(osVersion) + " airplay=" + summary$version(sourceVersion);
    }
}
