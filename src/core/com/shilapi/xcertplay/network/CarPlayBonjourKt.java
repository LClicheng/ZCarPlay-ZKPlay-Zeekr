package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarPlayBonjour.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"diagnosticSummary", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent;", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CarPlayBonjourKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final java.lang.String diagnosticSummary(com.shilapi.xcertplay.network.CarPlayBonjourEvent carPlayBonjourEvent) throws kotlin.NoWhenBranchMatchedException {
        java.lang.Class<?> cls;
        java.lang.String simpleName;
        kotlin.text.MatchResult matchResultFind$default;
        java.util.List groupValues;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayBonjourEvent, "<this>");
        if (carPlayBonjourEvent instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery) {
            com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery discovery = (com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery) carPlayBonjourEvent;
            return "control discovery stage=" + discovery.getStage() + " ipv4=" + discovery.fpFetchIpv4Tally() + " ipv6=" + discovery.fpFetchIpv6Tally();
        }
        boolean z = carPlayBonjourEvent instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.Resolved;
        java.lang.String str = com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6;
        java.lang.String str2 = null;
        if (z) {
            com.shilapi.xcertplay.network.CarPlayBonjourEvent.Resolved resolved = (com.shilapi.xcertplay.network.CarPlayBonjourEvent.Resolved) carPlayBonjourEvent;
            if (!kotlin.text.StringsKt.contains$default(resolved.getEndpoint().getHost(), ':', false, 2, (java.lang.Object) null)) {
                str = com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV4;
            }
            return "control resolved family=" + str + " port=" + resolved.getEndpoint().getPort();
        }
        if (carPlayBonjourEvent instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed) {
            com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed probed = (com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed) carPlayBonjourEvent;
            java.lang.String strFpFetchStateLine = probed.fpFetchStateLine();
            if (strFpFetchStateLine != null && (matchResultFind$default = kotlin.text.Regex.find$default(new kotlin.text.Regex("^HTTP/\\d(?:\\.\\d)? (\\d{3})(?: |$)"), strFpFetchStateLine, 0, 2, (java.lang.Object) null)) != null && (groupValues = matchResultFind$default.getGroupValues()) != null) {
                str2 = (java.lang.String) groupValues.get(1);
            }
            int iFpFetchAttempts = probed.fpFetchAttempts();
            java.lang.String str3 = "none";
            if (str2 == null) {
                str2 = "none";
            }
            java.io.IOException error = probed.getError();
            if (error != null && (cls = error.getClass()) != null && (simpleName = cls.getSimpleName()) != null) {
                str3 = simpleName;
            }
            return "control probe attempts=" + iFpFetchAttempts + " status=" + str2 + " error=" + str3;
        }
        if (carPlayBonjourEvent instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress) {
            com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress probeProgress = (com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress) carPlayBonjourEvent;
            com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage stage = probeProgress.getStage();
            int attempt = probeProgress.getAttempt();
            if (!probeProgress.fpFetchIpv6()) {
                str = com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV4;
            }
            return "control probe stage=" + stage + " attempt=" + attempt + " family=" + str;
        }
        if (!(carPlayBonjourEvent instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeFailed)) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeFailed probeFailed = (com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeFailed) carPlayBonjourEvent;
        return "control probe failed after=" + probeFailed.getStage() + " attempt=" + probeFailed.getAttempt() + " failureClass=" + probeFailed.getError().getClass().getSimpleName();
    }
}
