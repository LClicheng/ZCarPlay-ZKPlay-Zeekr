package com.zcplay.plugin.sdk;

import android.app.Activity;
import android.content.Context;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000f\u001a\u00020\u0010H&J\u001a\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H&J0\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\bH&J\u0018\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\bH&J\u0012\u0010\u001d\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\bH&J\u0010\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!H&J\b\u0010\"\u001a\u00020\bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/StreamingMirrorController;", "", "cropPresets", "", "", "getCropPresets", "()Ljava/util/List;", "hasCameraPermission", "", "context", "Landroid/content/Context;", "listCameras", "Lcom/zcplay/plugin/sdk/MirrorCameraOption;", "listSecondaryDisplays", "Lcom/zcplay/plugin/sdk/MirrorDisplayOption;", "invalidateDeviceCache", "", "ensureStartedIfEnabled", "delayMs", "", TtmlNode.START, "Lcom/zcplay/plugin/sdk/MirrorStartResult;", "cameraId", "", "displayId", "", "cropScale", "flipHorizontal", "updateTransform", "stop", "stopService", "onActivityDestroyed", "activity", "Landroid/app/Activity;", "isRunning", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface StreamingMirrorController {
    void ensureStartedIfEnabled(Context context, long delayMs);

    List<Float> getCropPresets();

    boolean hasCameraPermission(Context context);

    void invalidateDeviceCache();

    boolean isRunning();

    List<MirrorCameraOption> listCameras(Context context);

    List<MirrorDisplayOption> listSecondaryDisplays(Context context);

    void onActivityDestroyed(Activity activity);

    MirrorStartResult start(Context context, String cameraId, int displayId, float cropScale, boolean flipHorizontal);

    void stop(boolean stopService);

    void updateTransform(float cropScale, boolean flipHorizontal);

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void ensureStartedIfEnabled$default(StreamingMirrorController streamingMirrorController, Context context, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ensureStartedIfEnabled");
        }
        if ((i & 2) != 0) {
            j = 550;
        }
        streamingMirrorController.ensureStartedIfEnabled(context, j);
    }

    static /* synthetic */ void stop$default(StreamingMirrorController streamingMirrorController, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stop");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        streamingMirrorController.stop(z);
    }
}
