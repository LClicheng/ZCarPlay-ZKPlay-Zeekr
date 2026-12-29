package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: DashboardMapEligibility.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/DashboardMapEligibility;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "permits", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "initialUrl", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "physicalOutputVisible", "stream", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "uiShown", "closed", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DashboardMapEligibility {
    public static final com.shilapi.xcertplay.orchestration.DashboardMapEligibility INSTANCE = new com.shilapi.xcertplay.orchestration.DashboardMapEligibility();

    private DashboardMapEligibility() {
    }

    public final boolean permits(java.lang.String initialUrl, boolean physicalOutputVisible, int stream, boolean uiShown, boolean closed) {
        if (closed || !physicalOutputVisible || stream <= 0 || !uiShown) {
            return false;
        }
        return kotlin.jvm.internal.Intrinsics.areEqual(initialUrl, com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.MAP_URL) || kotlin.jvm.internal.Intrinsics.areEqual(initialUrl, com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.Content.INSTRUMENTS.getUrl());
    }
}
