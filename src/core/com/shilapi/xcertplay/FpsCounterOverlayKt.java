package com.shilapi.xcertplay;

/* JADX INFO: compiled from: FpsCounterOverlay.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0003"}, d2 = {"fpsCounterColor", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shownFps", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FpsCounterOverlayKt {
    public static final int fpFpsCounterTint(int i) {
        if (i >= 50) {
            return -11740828;
        }
        return i >= 30 ? -13312 : -50384;
    }
}
