package com.zcplay.plugin.sdk;

import android.content.Context;
import android.view.Surface;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/VideoSurfaceHook;", "Lcom/zcplay/plugin/sdk/VideoDisplayHook;", "createVideoSurfaceProcessor", "Lcom/zcplay/plugin/sdk/VideoSurfaceProcessor;", "spec", "Lcom/zcplay/plugin/sdk/VideoOutputSpec;", "destination", "Landroid/view/Surface;", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VideoSurfaceHook extends VideoDisplayHook {
    VideoSurfaceProcessor createVideoSurfaceProcessor(VideoOutputSpec spec, Surface destination);

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static View createSecondaryOverlayView(VideoSurfaceHook videoSurfaceHook, Context context, int i, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            return VideoSurfaceHook.super.createSecondaryOverlayView(context, i, z);
        }

        @Deprecated
        public static StreamingMirrorController streamingMirrorController(VideoSurfaceHook videoSurfaceHook) {
            return VideoSurfaceHook.super.streamingMirrorController();
        }
    }
}
