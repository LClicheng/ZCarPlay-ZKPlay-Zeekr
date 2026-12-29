package com.zcplay.ext.streaming;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.shilapi.xcertplay.StreamingMirrorPresenterImpl;
import com.zcplay.plugin.sdk.MirrorCameraFacing;
import com.zcplay.plugin.sdk.MirrorCameraOption;
import com.zcplay.plugin.sdk.MirrorDisplayOption;
import com.zcplay.plugin.sdk.MirrorStartResult;
import com.zcplay.plugin.sdk.PluginMeta;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.plugin.sdk.PluginSettingsAnchor;
import com.zcplay.plugin.sdk.PluginSettingsContributor;
import com.zcplay.plugin.sdk.PluginSettingsItem;
import com.zcplay.plugin.sdk.StreamingMirrorController;
import com.zcplay.plugin.sdk.VideoDisplayHook;
import com.zcplay.plugin.sdk.ZkExtensionPlugin;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamingMirrorExtensionPlugin.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 &2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002&'B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\"\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/zcplay/ext/streaming/StreamingMirrorExtensionPlugin;", "Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;", "Lcom/zcplay/plugin/sdk/PluginSettingsContributor;", "Lcom/zcplay/plugin/sdk/VideoDisplayHook;", "<init>", "()V", "meta", "Lcom/zcplay/plugin/sdk/PluginMeta;", "getMeta", "()Lcom/zcplay/plugin/sdk/PluginMeta;", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "runtimeHost", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "controller", "Lcom/zcplay/plugin/sdk/StreamingMirrorController;", "onPluginAttach", "", "host", "registry", "Lcom/zcplay/plugin/sdk/PluginRegistry;", "onPluginDetach", "contributeSettings", "", "Lcom/zcplay/plugin/sdk/PluginSettingsItem;", "anchor", "Lcom/zcplay/plugin/sdk/PluginSettingsAnchor;", "context", "Landroid/content/Context;", "streamingMirrorController", "createSecondaryOverlayView", "Landroid/view/View;", "displayId", "", "darkMode", "", "Companion", "StreamingMirrorControllerBridge", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StreamingMirrorExtensionPlugin implements ZkExtensionPlugin, PluginSettingsContributor, VideoDisplayHook {
    public static final int CARPLAY_HOST_OVERLAY_DISPLAY_ID = -1001;
    public static final String EXTENSION_ID = "streaming_mirror";
    public static final String SETTING_KEY_S_BUTTON = "streaming_mirror_s_button_enabled";
    private volatile PluginRuntimeHost runtimeHost;
    private final PluginMeta meta = new PluginMeta(EXTENSION_ID, "ext-streaming-mirror", "流媒体后视镜主副屏投射", "2.1.7", 20107, "1080p 车载摄像头实时采集、车机主屏 CarPlay 自由浮窗、副屏常驻投射与圆形 S 快捷开关");
    private final String extensionId = EXTENSION_ID;
    private final StreamingMirrorController controller = new StreamingMirrorControllerBridge();

    public PluginMeta getMeta() {
        return this.meta;
    }

    public String getExtensionId() {
        return this.extensionId;
    }

    /* JADX INFO: compiled from: StreamingMirrorExtensionPlugin.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J0\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\nH\u0016J\u0018\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\nH\u0016J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\nH\u0016J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\nH\u0016J\u0010\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010'J\u0010\u0010(\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010'J\b\u0010*\u001a\u0004\u0018\u00010\u0019J\b\u0010+\u001a\u0004\u0018\u00010#R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006,"}, d2 = {"Lcom/zcplay/ext/streaming/StreamingMirrorExtensionPlugin$StreamingMirrorControllerBridge;", "Lcom/zcplay/plugin/sdk/StreamingMirrorController;", "<init>", "()V", "cropPresets", "", "", "getCropPresets", "()Ljava/util/List;", "hasCameraPermission", "", "context", "Landroid/content/Context;", "listCameras", "Lcom/zcplay/plugin/sdk/MirrorCameraOption;", "listSecondaryDisplays", "Lcom/zcplay/plugin/sdk/MirrorDisplayOption;", "invalidateDeviceCache", "", "ensureStartedIfEnabled", "delayMs", "", "start", "Lcom/zcplay/plugin/sdk/MirrorStartResult;", "cameraId", "", "displayId", "", "cropScale", "horizontalFlip", "updateTransform", "stop", "stopService", "onActivityDestroyed", "activity", "Landroid/app/Activity;", "isRunning", "suspendCameraKeepWindowForHandoff", "onReleased", "Ljava/lang/Runnable;", "resumeCameraAfterHandoff", "onFirstFrameReady", "currentMirrorCameraId", "currentPresentationHostActivity", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StreamingMirrorControllerBridge implements StreamingMirrorController {

        /* JADX INFO: compiled from: StreamingMirrorExtensionPlugin.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[StreamingMirrorPresenterImpl.CameraFacing.values().length];
                try {
                    iArr[StreamingMirrorPresenterImpl.CameraFacing.BACK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StreamingMirrorPresenterImpl.CameraFacing.FRONT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StreamingMirrorPresenterImpl.CameraFacing.EXTERNAL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[StreamingMirrorPresenterImpl.CameraFacing.UNKNOWN.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public List<Float> getCropPresets() {
            return ArraysKt.toList(StreamingMirrorPresenterImpl.INSTANCE.getCROP_PRESETS());
        }

        public boolean hasCameraPermission(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return StreamingMirrorPresenterImpl.INSTANCE.hasCameraPermission(context);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public List<MirrorCameraOption> listCameras(Context context) throws NoWhenBranchMatchedException {
            MirrorCameraFacing mirrorCameraFacing;
            Intrinsics.checkNotNullParameter(context, "context");
            List<StreamingMirrorPresenterImpl.CameraOption> listListCameras = StreamingMirrorPresenterImpl.INSTANCE.listCameras(context);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListCameras, 10));
            for (StreamingMirrorPresenterImpl.CameraOption cameraOption : listListCameras) {
                int i = WhenMappings.$EnumSwitchMapping$0[cameraOption.getFacing().ordinal()];
                if (i == 1) {
                    mirrorCameraFacing = MirrorCameraFacing.BACK;
                } else if (i == 2) {
                    mirrorCameraFacing = MirrorCameraFacing.FRONT;
                } else if (i == 3) {
                    mirrorCameraFacing = MirrorCameraFacing.EXTERNAL;
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    mirrorCameraFacing = MirrorCameraFacing.UNKNOWN;
                }
                arrayList.add(new MirrorCameraOption(cameraOption.getId(), mirrorCameraFacing));
            }
            return arrayList;
        }

        public List<MirrorDisplayOption> listSecondaryDisplays(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            List<StreamingMirrorPresenterImpl.DisplayOption> listListSecondaryDisplays = StreamingMirrorPresenterImpl.INSTANCE.listSecondaryDisplays(context);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListSecondaryDisplays, 10));
            for (StreamingMirrorPresenterImpl.DisplayOption displayOption : listListSecondaryDisplays) {
                arrayList.add(new MirrorDisplayOption(displayOption.getDisplayId(), displayOption.getName(), displayOption.getWidth(), displayOption.getHeight()));
            }
            return arrayList;
        }

        public void invalidateDeviceCache() {
            StreamingMirrorPresenterImpl.INSTANCE.invalidateDeviceCache();
        }

        public void ensureStartedIfEnabled(Context context, long delayMs) {
            Intrinsics.checkNotNullParameter(context, "context");
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null) {
                return;
            }
            StreamingMirrorPresenterImpl.INSTANCE.ensureStartedIfEnabled(activity, delayMs);
        }

        public MirrorStartResult start(Context context, String cameraId, int displayId, float cropScale, boolean horizontalFlip) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null) {
                return new MirrorStartResult(false, "activity_required");
            }
            StreamingMirrorPresenterImpl.StartResult startResultStart = StreamingMirrorPresenterImpl.INSTANCE.start(activity, cameraId, displayId, cropScale, horizontalFlip);
            return new MirrorStartResult(startResultStart.getStarted(), startResultStart.getErrorCode());
        }

        public void updateTransform(float cropScale, boolean horizontalFlip) {
            StreamingMirrorPresenterImpl.INSTANCE.updateTransform(cropScale, horizontalFlip);
        }

        public void stop(boolean stopService) {
            StreamingMirrorPresenterImpl.INSTANCE.stop(stopService);
        }

        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            StreamingMirrorPresenterImpl.INSTANCE.onActivityDestroyed(activity);
        }

        public boolean isRunning() {
            return StreamingMirrorPresenterImpl.INSTANCE.isShowing();
        }

        public final boolean suspendCameraKeepWindowForHandoff(Runnable onReleased) {
            return StreamingMirrorPresenterImpl.INSTANCE.suspendCameraKeepWindowForHandoff(onReleased);
        }

        public final boolean resumeCameraAfterHandoff(Runnable onFirstFrameReady) {
            return StreamingMirrorPresenterImpl.INSTANCE.resumeCameraAfterHandoff(onFirstFrameReady);
        }

        public final String currentMirrorCameraId() {
            return StreamingMirrorPresenterImpl.INSTANCE.currentMirrorCameraId$ext_streaming_mirror();
        }

        public final Activity currentPresentationHostActivity() {
            return StreamingMirrorPresenterImpl.INSTANCE.currentPresentationHostActivity();
        }
    }

    public void onPluginAttach(PluginRuntimeHost host, PluginRegistry registry) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.runtimeHost = host;
        registry.registerComponentClass(EXTENSION_ID, "com.shilapi.xcertplay.StreamingMirrorActivity");
        registry.registerComponentClass(EXTENSION_ID, "com.shilapi.xcertplay.StreamingMirrorService");
        registry.registerSettingsContributor(this);
        registry.registerVideoHook(this);
    }

    public void onPluginDetach() {
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorExtensionPlugin streamingMirrorExtensionPlugin = this;
            StreamingMirrorPresenterImpl.INSTANCE.stop(true);
            StreamingMirrorPresenterImpl.fpReleaseSharedCameraThread();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.runtimeHost = null;
    }

    public List<PluginSettingsItem> contributeSettings(PluginSettingsAnchor anchor, Context context) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: renamed from: streamingMirrorController, reason: from getter */
    public StreamingMirrorController getController() {
        return this.controller;
    }

    public View createSecondaryOverlayView(Context context, int displayId, boolean darkMode) {
        PluginRuntimeHost pluginRuntimeHost;
        Intrinsics.checkNotNullParameter(context, "context");
        if (displayId != -1001) {
            return null;
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (pluginRuntimeHost = this.runtimeHost) == null) {
            return null;
        }
        return new StreamingMirrorOverlayView(activity, pluginRuntimeHost);
    }
}
