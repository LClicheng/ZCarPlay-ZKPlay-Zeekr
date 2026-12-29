package com.zcplay.plugin.sdk;

import android.content.Context;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/VideoDisplayHook;", "", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "streamingMirrorController", "Lcom/zcplay/plugin/sdk/StreamingMirrorController;", "createSecondaryOverlayView", "Landroid/view/View;", "context", "Landroid/content/Context;", "displayId", "", "darkMode", "", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VideoDisplayHook {
    default View createSecondaryOverlayView(Context context, int displayId, boolean darkMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    String getExtensionId();

    default StreamingMirrorController streamingMirrorController() {
        return null;
    }

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static StreamingMirrorController streamingMirrorController(VideoDisplayHook videoDisplayHook) {
            return VideoDisplayHook.super.streamingMirrorController();
        }

        @Deprecated
        public static View createSecondaryOverlayView(VideoDisplayHook videoDisplayHook, Context context, int i, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            return VideoDisplayHook.super.createSecondaryOverlayView(context, i, z);
        }
    }
}
