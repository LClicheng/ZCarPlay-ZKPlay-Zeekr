package com.shilapi.xcertplay;

/* JADX INFO: compiled from: HarmanFullscreenCompat.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/HarmanFullscreenCompat;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "OEM_FULLSCREEN_BIT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SYSTEM_UI_FLAGS", "apply", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "window", "Landroid/view/Window;", "clear", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HarmanFullscreenCompat {
    public static final com.shilapi.xcertplay.HarmanFullscreenCompat INSTANCE = new com.shilapi.xcertplay.HarmanFullscreenCompat();
    public static final int OEM_FULLSCREEN_BIT = 8;
    public static final int SYSTEM_UI_FLAGS = 2062;

    private HarmanFullscreenCompat() {
    }

    public final void apply(android.view.Window window) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(window, "window");
        window.getDecorView().setSystemUiVisibility(SYSTEM_UI_FLAGS);
    }

    public final void clear(android.view.Window window) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(window, "window");
        window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() & (-9));
    }
}
