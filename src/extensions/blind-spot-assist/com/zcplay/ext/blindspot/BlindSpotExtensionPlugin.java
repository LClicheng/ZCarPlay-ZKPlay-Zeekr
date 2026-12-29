package com.zcplay.ext.blindspot;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.zcplay.plugin.sdk.BackgroundTaskHook;
import com.zcplay.plugin.sdk.PluginChoiceOption;
import com.zcplay.plugin.sdk.PluginMeta;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.plugin.sdk.PluginSettingsAnchor;
import com.zcplay.plugin.sdk.PluginSettingsContributor;
import com.zcplay.plugin.sdk.PluginSettingsItem;
import com.zcplay.plugin.sdk.StreamingMirrorController;
import com.zcplay.plugin.sdk.VideoDisplayHook;
import com.zcplay.plugin.sdk.ZkExtensionPlugin;
import com.zcplay.shell.api.ServiceDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BlindSpotExtensionPlugin.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001-B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0012H\u0016J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001f\u001a\u00020\u001dH\u0002J\"\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u001a\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020*H\u0016J\u0018\u0010+\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020%H\u0002R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotExtensionPlugin;", "Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;", "Lcom/zcplay/plugin/sdk/PluginSettingsContributor;", "Lcom/zcplay/plugin/sdk/VideoDisplayHook;", "Lcom/zcplay/plugin/sdk/BackgroundTaskHook;", "<init>", "()V", "meta", "Lcom/zcplay/plugin/sdk/PluginMeta;", "getMeta", "()Lcom/zcplay/plugin/sdk/PluginMeta;", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "runtimeHost", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "onPluginAttach", "", "host", "registry", "Lcom/zcplay/plugin/sdk/PluginRegistry;", "onPluginDetach", "contributeSettings", "", "Lcom/zcplay/plugin/sdk/PluginSettingsItem;", "anchor", "Lcom/zcplay/plugin/sdk/PluginSettingsAnchor;", "context", "Landroid/content/Context;", "buildSettingsItems", "ctx", "createSecondaryOverlayView", "Landroid/view/View;", "displayId", "", "darkMode", "", "createServiceDelegate", "Lcom/zcplay/shell/api/ServiceDelegate;", "action", "service", "Landroid/app/Service;", "requestCameraPermissionIfPossible", "zh", "Companion", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotExtensionPlugin implements ZkExtensionPlugin, PluginSettingsContributor, VideoDisplayHook, BackgroundTaskHook {
    public static final int CARPLAY_HOST_OVERLAY_DISPLAY_ID = -1001;
    public static final String EXTENSION_ID = "blind_spot_assist";
    public static final String MODULE_ID = "ext-blind-spot";
    private static final int REQ_CAMERA_PERMISSION = 9182;
    public static final int VERSION_CODE = 10021;
    public static final String VERSION_NAME = "1.0.21";
    private volatile PluginRuntimeHost runtimeHost;
    private final PluginMeta meta = new PluginMeta(EXTENSION_ID, MODULE_ID, "转向灯自动补盲", VERSION_NAME, VERSION_CODE, "打转向灯自动弹出侧视盲区画面，支持鱼眼实时正畸、可调位置与大小的低速画中画及仪表/副屏/主屏显示");
    private final String extensionId = EXTENSION_ID;

    public StreamingMirrorController streamingMirrorController() {
        return super.streamingMirrorController();
    }

    public PluginMeta getMeta() {
        return this.meta;
    }

    public String getExtensionId() {
        return this.extensionId;
    }

    public void onPluginAttach(PluginRuntimeHost host, PluginRegistry registry) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.runtimeHost = host;
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotExtensionPlugin blindSpotExtensionPlugin = this;
            registry.registerSettingsContributor(this);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            BlindSpotExtensionPlugin blindSpotExtensionPlugin2 = this;
            registry.registerVideoHook(this);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        try {
            Result.Companion companion5 = Result.Companion;
            BlindSpotExtensionPlugin blindSpotExtensionPlugin3 = this;
            registry.registerBackgroundHook(this);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
        try {
            Result.Companion companion7 = Result.Companion;
            BlindSpotExtensionPlugin blindSpotExtensionPlugin4 = this;
            BlindSpotController.INSTANCE.attach(host);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th4));
        }
        Throwable th5 = Result.exceptionOrNull-impl(obj);
        if (th5 != null) {
            Throwable cause = th5.getCause();
            if (cause != null) {
                str = " cause=" + cause.getClass().getSimpleName() + ": " + cause.getMessage();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            BlindSpotDiagLog.INSTANCE.i(host, "ZCarPlay-BlindSpot", "onPluginAttach error: " + th5.getClass().getSimpleName() + ": " + th5.getMessage() + str);
        }
    }

    public void onPluginDetach() {
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotExtensionPlugin blindSpotExtensionPlugin = this;
            BlindSpotCalibrationDialog.fpDismissIfOpen(null);
            BlindSpotController.INSTANCE.detach();
            BlindSpotCameraController.fpReleaseSharedCamThread();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.runtimeHost = null;
    }

    public List<PluginSettingsItem> contributeSettings(PluginSettingsAnchor anchor, Context context) {
        Object objEmptyList;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        if (anchor != PluginSettingsAnchor.VEHICLE_CONTROLS) {
            return CollectionsKt.emptyList();
        }
        String str = null;
        if (context == null) {
            PluginRuntimeHost pluginRuntimeHost = this.runtimeHost;
            context = pluginRuntimeHost != null ? pluginRuntimeHost.getApplicationContext() : null;
            if (context == null) {
                return CollectionsKt.emptyList();
            }
        }
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotExtensionPlugin blindSpotExtensionPlugin = this;
            objEmptyList = Result.constructor-impl(buildSettingsItems(context));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objEmptyList = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(objEmptyList);
        if (th2 != null) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                str = " cause=" + cause.getClass().getSimpleName() + ": " + cause.getMessage();
            }
            if (str == null) {
                str = "";
            }
            BlindSpotDiagLog.INSTANCE.i(this.runtimeHost, "ZCarPlay-BlindSpot", "contributeSettings error: " + th2.getClass().getSimpleName() + ": " + th2.getMessage() + str);
            objEmptyList = CollectionsKt.emptyList();
        }
        return (List) objEmptyList;
    }

    private final List<PluginSettingsItem> buildSettingsItems(final Context ctx) {
        Object objValueOf;
        Set<Integer> setFpPanelIds;
        ArrayList arrayList;
        String str;
        String str2;
        Iterator it;
        ArrayList arrayList2;
        Set<Integer> set;
        Object next;
        StringBuilder sb;
        String str3;
        String string;
        PluginSettingsItem.ActionItem actionItem;
        StringBuilder sb2;
        String str4;
        if (ctx instanceof Activity) {
            BlindSpotController.INSTANCE.fpMemoPeerActivity((Activity) ctx);
        }
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotExtensionPlugin blindSpotExtensionPlugin = this;
            objValueOf = Result.constructor-impl(Boolean.valueOf(BlindSpotLanguageKt.fpSideZoneChinese(ctx)));
            while (true) {
                if (!it.hasNext()) {
                    arrayList2 = arrayList;
                    set = setFpPanelIds;
                    next = null;
                    break;
                }
                next = it.next();
                BlindSpotDisplayOption blindSpotDisplayOption = (BlindSpotDisplayOption) next;
                if (setFpPanelIds.contains(Integer.valueOf(blindSpotDisplayOption.getDisplayId()))) {
                    arrayList2 = arrayList;
                    set = setFpPanelIds;
                    if (BlindSpotHudProjectionLayoutKt.fpUsesSideZoneHudProjection(blindSpotDisplayOption.getDisplayId(), blindSpotDisplayOption.getWidth(), blindSpotDisplayOption.getHeight(), blindSpotDisplayOption.getName(), BlindSpotPrefs.INSTANCE.fpPullPanelNote(ctx, blindSpotDisplayOption.getDisplayId()))) {
                        break;
                    }
                } else {
                    arrayList2 = arrayList;
                    set = setFpPanelIds;
                }
                setFpPanelIds = set;
                arrayList = arrayList2;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objValueOf) != null) {
            objValueOf = Boolean.valueOf(StringsKt.equals(Locale.getDefault().getLanguage(), "zh", true));
        }
        final boolean zBooleanValue = ((Boolean) objValueOf).booleanValue();
        boolean zLoadEnabled = BlindSpotPrefs.INSTANCE.loadEnabled(ctx);
        boolean zHasCameraPermission = BlindSpotDeviceScanner.INSTANCE.hasCameraPermission(ctx);
        List<BlindSpotCameraOption> listListCameras$default = BlindSpotDeviceScanner.listCameras$default(BlindSpotDeviceScanner.INSTANCE, ctx, false, 2, null);
        List<BlindSpotDisplayOption> listListSecondaryDisplays$default = BlindSpotDeviceScanner.listSecondaryDisplays$default(BlindSpotDeviceScanner.INSTANCE, ctx, false, 2, null);
        String strFpPullLhLensUid = BlindSpotPrefs.INSTANCE.fpPullLhLensUid(ctx);
        String strFpPullRhLensUid = BlindSpotPrefs.INSTANCE.fpPullRhLensUid(ctx);
        boolean zFpPullFisheyeDewarp = BlindSpotPrefs.INSTANCE.fpPullFisheyeDewarp(ctx);
        boolean zFpPullLowVelPip = BlindSpotPrefs.INSTANCE.fpPullLowVelPip(ctx);
        int iFpPullPipMaxVelKmh = BlindSpotPrefs.INSTANCE.fpPullPipMaxVelKmh(ctx);
        boolean zFpPullPresentLensLabels = BlindSpotPrefs.INSTANCE.fpPullPresentLensLabels(ctx);
        long jFpPullHoldMs = BlindSpotPrefs.INSTANCE.fpPullHoldMs(ctx);
        boolean zFpPullDashFit169 = BlindSpotPrefs.INSTANCE.fpPullDashFit169(ctx);
        boolean zFpPullHazardShield = BlindSpotPrefs.INSTANCE.fpPullHazardShield(ctx);
        BlindSpotPrefs blindSpotPrefs = BlindSpotPrefs.INSTANCE;
        List<BlindSpotDisplayOption> list = listListSecondaryDisplays$default;
        char c = '\n';
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Integer.valueOf(((BlindSpotDisplayOption) it2.next()).getDisplayId()));
            c = c;
        }
        char c2 = c;
        setFpPanelIds = blindSpotPrefs.fpPanelIds(ctx, arrayList3);
        boolean zAreEqual = Intrinsics.areEqual(setFpPanelIds, SetsKt.setOf(0));
        int[] iArrFpFetchKmh = BlindSpotPrefs.INSTANCE.fpFetchKmh();
        ArrayList arrayList4 = new ArrayList(iArrFpFetchKmh.length);
        int length = iArrFpFetchKmh.length;
        int i = 0;
        while (i < length) {
            boolean z = zHasCameraPermission;
            int i2 = iArrFpFetchKmh[i];
            arrayList4.add(new PluginChoiceOption(String.valueOf(i2), i2 + " km/h", (String) null, 4, (DefaultConstructorMarker) null));
            i++;
            zHasCameraPermission = z;
            listListCameras$default = listListCameras$default;
        }
        boolean z2 = zHasCameraPermission;
        List<BlindSpotCameraOption> list2 = listListCameras$default;
        ArrayList arrayList5 = arrayList4;
        long[] jArrFpFetchMs = BlindSpotPrefs.INSTANCE.fpFetchMs();
        ArrayList arrayList6 = new ArrayList(jArrFpFetchMs.length);
        int length2 = jArrFpFetchMs.length;
        int i3 = 0;
        while (i3 < length2) {
            long j = jArrFpFetchMs[i3];
            boolean z3 = zAreEqual;
            int i4 = length2;
            int i5 = (int) (j / 1000);
            String strValueOf = String.valueOf(j);
            if (zBooleanValue) {
                sb2 = new StringBuilder();
                sb2.append(i5);
                str4 = " 秒";
            } else {
                sb2 = new StringBuilder();
                sb2.append(i5);
                str4 = "s";
            }
            sb2.append(str4);
            arrayList6.add(new PluginChoiceOption(strValueOf, sb2.toString(), (String) null, 4, (DefaultConstructorMarker) null));
            i3++;
            zAreEqual = z3;
            length2 = i4;
        }
        boolean z4 = zAreEqual;
        arrayList = arrayList6;
        if (!z2) {
            str = zBooleanValue ? "需授予相机权限后使用；打左右转向灯时自动弹出侧视盲区画面，完全不影响 CarPlay 音频。" : "Camera permission required; shows side blind-spot feed on turn signals without affecting audio.";
        } else if (StringsKt.isBlank(strFpPullLhLensUid) && StringsKt.isBlank(strFpPullRhLensUid)) {
            str = zBooleanValue ? "请先在下方绑定左右补盲摄像头，或进入「左右补盲实时调校」实时预览选镜头。" : "Bind left/right side cameras below or open Live Calibration to preview and pick cameras.";
        } else if (z4) {
            str = zBooleanValue ? "进入 CarPlay 后打左/右转向灯即自动弹出浮窗，回灯自动收起。" : "Pops up automatically in CarPlay on turn signal and closes afterward.";
        } else {
            str = zBooleanValue ? "打左/右转向灯自动在所选屏幕弹出对应侧盲区，回灯后自动恢复；支持仪表屏、副屏与 CarPlay 自动浮窗。" : "Automatically opens side blind-spot camera on turn signal and restores afterward.";
        }
        if (z4) {
            str2 = zBooleanValue ? "打转向灯时在 CarPlay 界面自动弹出可拖动浮窗。" : "Pops up a draggable window in CarPlay on turn signal.";
        } else {
            str2 = zBooleanValue ? "可多选仪表、HUD 和副屏。主屏浮窗仅在 CarPlay 内显示。" : "Select multiple displays. The main screen uses the CarPlay pop-up.";
        }
        String str5 = str2;
        it = list.iterator();
        final BlindSpotDisplayOption blindSpotDisplayOption2 = (BlindSpotDisplayOption) next;
        PluginSettingsItem[] pluginSettingsItemArr = new PluginSettingsItem[13];
        pluginSettingsItemArr[0] = new PluginSettingsItem.ToggleItem(EXTENSION_ID, "blind_spot_enabled", zBooleanValue ? "开启转向灯自动补盲" : "Turn-Signal Blind-Spot Assist", str, zLoadEnabled, false, 10, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return BlindSpotExtensionPlugin.buildSettingsItems$lambda$16(ctx, this, zBooleanValue, ((Boolean) obj).booleanValue());
            }
        }, 32, (DefaultConstructorMarker) null);
        String str6 = zBooleanValue ? "补盲显示屏幕" : "Blind-Spot Display";
        if (set.size() == 1) {
            string = BlindSpotPickerDialogs.INSTANCE.fpShapePanelPill(ctx, ((Number) CollectionsKt.first(set)).intValue(), listListSecondaryDisplays$default, zBooleanValue);
        } else {
            int size = set.size();
            if (zBooleanValue) {
                sb = new StringBuilder("已选 ");
                sb.append(size);
                str3 = " 块屏幕";
            } else {
                sb = new StringBuilder();
                sb.append(size);
                str3 = " displays";
            }
            sb.append(str3);
            string = sb.toString();
        }
        pluginSettingsItemArr[1] = new PluginSettingsItem.ActionItem(EXTENSION_ID, "blind_spot_display", str6, str5, string, false, 20, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return BlindSpotExtensionPlugin.buildSettingsItems$lambda$24(this.f$0, zBooleanValue, (Context) obj);
            }
        }, 32, (DefaultConstructorMarker) null);
        if (blindSpotDisplayOption2 != null) {
            actionItem = new PluginSettingsItem.ActionItem(EXTENSION_ID, "blind_spot_hud_calibration", zBooleanValue ? "HUD 补盲调校" : "HUD Calibration", zBooleanValue ? "停车后调整左右画面的位置和大小，以及 HUD 对比度和饱和度。" : "While parked, adjust HUD placement, size, contrast and saturation.", zBooleanValue ? "调校" : "Adjust", false, 25, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda7
                public final Object invoke(Object obj) {
                    return BlindSpotExtensionPlugin.buildSettingsItems$lambda$27(this.f$0, zBooleanValue, blindSpotDisplayOption2, (Context) obj);
                }
            }, 32, (DefaultConstructorMarker) null);
        } else {
            actionItem = null;
        }
        pluginSettingsItemArr[2] = actionItem;
        pluginSettingsItemArr[3] = new PluginSettingsItem.ActionItem(EXTENSION_ID, "blind_spot_left_cam", zBooleanValue ? "左侧补盲摄像头" : "Left Blind-Spot Camera", "", BlindSpotPickerDialogs.INSTANCE.fpShapeLensPill(ctx, strFpPullLhLensUid, list2, zBooleanValue), false, 30, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda8
            public final Object invoke(Object obj) {
                return BlindSpotExtensionPlugin.buildSettingsItems$lambda$34(this.f$0, zBooleanValue, (Context) obj);
            }
        }, 32, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[4] = new PluginSettingsItem.ActionItem(EXTENSION_ID, "blind_spot_right_cam", zBooleanValue ? "右侧补盲摄像头" : "Right Blind-Spot Camera", "", BlindSpotPickerDialogs.INSTANCE.fpShapeLensPill(ctx, strFpPullRhLensUid, list2, zBooleanValue), false, 40, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda9
            public final Object invoke(Object obj) {
                return BlindSpotExtensionPlugin.buildSettingsItems$lambda$41(this.f$0, zBooleanValue, (Context) obj);
            }
        }, 32, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[5] = new PluginSettingsItem.ToggleItem(EXTENSION_ID, "blind_spot_dewarp", zBooleanValue ? "自动矫正鱼眼镜头" : "Auto Fisheye Dewarp", zBooleanValue ? "默认开启：将侧视广角鱼眼实时线性展开为自然平直视角；关闭则显示摄像头原始画面。" : "Default on: rectifies side fisheye lens in real time; turn off for raw feed.", zFpPullFisheyeDewarp, false, 50, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda10
            public final Object invoke(Object obj) {
                return BlindSpotExtensionPlugin.buildSettingsItems$lambda$42(ctx, ((Boolean) obj).booleanValue());
            }
        }, 32, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[6] = new PluginSettingsItem.ToggleItem(EXTENSION_ID, "blind_spot_low_speed_pip", zBooleanValue ? "低速前轮沿画中画" : "Low-Speed Front-Curb PiP", zBooleanValue ? "开启后在设定时速以下自动叠加前轮沿防刮画中画。" : "Shows front-curb PiP below the speed threshold.", zFpPullLowVelPip, zFpPullFisheyeDewarp, 60, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda11
            public final Object invoke(Object obj) {
                return BlindSpotExtensionPlugin.buildSettingsItems$lambda$43(ctx, ((Boolean) obj).booleanValue());
            }
        });
        pluginSettingsItemArr[7] = new PluginSettingsItem.SingleChoiceItem(EXTENSION_ID, "blind_spot_pip_speed_preset", zBooleanValue ? "画中画触发车速上限（低于此速显示）" : "PiP Max Speed Threshold", (String) null, arrayList5, String.valueOf(iFpPullPipMaxVelKmh), zFpPullFisheyeDewarp && zFpPullLowVelPip, 70, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda12
            public final Object invoke(Object obj) {
                return BlindSpotExtensionPlugin.buildSettingsItems$lambda$44(ctx, (String) obj);
            }
        }, 8, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[8] = new PluginSettingsItem.ToggleItem(EXTENSION_ID, "blind_spot_show_camera_labels", zBooleanValue ? "补盲镜头标识" : "Blind-Spot Camera Labels", zBooleanValue ? "开启后在补盲画面显示左右前轮沿、左右后盲区等文字标识。" : "Shows text labels such as front-curb and blind-spot tags on the video feed.", zFpPullPresentLensLabels, false, 75, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda13
            public final Object invoke(Object obj) {
                return BlindSpotExtensionPlugin.buildSettingsItems$lambda$45(ctx, ((Boolean) obj).booleanValue());
            }
        }, 32, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[9] = new PluginSettingsItem.SingleChoiceItem(EXTENSION_ID, "blind_spot_hold_preset", zBooleanValue ? "回灯延时恢复" : "Post-Signal Hold Delay", (String) null, arrayList2, String.valueOf(jFpPullHoldMs), false, 80, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda14
            public final Object invoke(Object obj) {
                return BlindSpotExtensionPlugin.buildSettingsItems$lambda$46(ctx, (String) obj);
            }
        }, 72, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[c2] = new PluginSettingsItem.ToggleItem(EXTENSION_ID, "blind_spot_cluster_fit_169", zBooleanValue ? "宽屏仪表居中适配（16:9）" : "Ultra-Wide Cluster 16:9 Fit", zBooleanValue ? "适配超宽带鱼仪表屏中间可视窗口，防止补盲视野与画中画被两侧仪表读数遮挡。" : "Fits video and PiP strictly inside the centered 16:9 cutout on ultra-wide clusters.", zFpPullDashFit169, false, 90, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return BlindSpotExtensionPlugin.buildSettingsItems$lambda$47(ctx, ((Boolean) obj).booleanValue());
            }
        }, 32, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[11] = new PluginSettingsItem.ToggleItem(EXTENSION_ID, "blind_spot_hazard_shield", zBooleanValue ? "双闪自动屏蔽" : "Ignore Hazard Flashers", zBooleanValue ? "开启双闪警示灯时不弹出补盲。" : "Suppresses blind-spot popup on hazard lights.", zFpPullHazardShield, false, 100, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return BlindSpotExtensionPlugin.buildSettingsItems$lambda$48(ctx, ((Boolean) obj).booleanValue());
            }
        }, 32, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[12] = new PluginSettingsItem.ActionItem(EXTENSION_ID, "blind_spot_live_calibration", zBooleanValue ? "左右补盲实时调校与预览" : "Live Blind-Spot Calibration", zBooleanValue ? "实时预览侧摄画面，支持拖动画中画位置、拉角调节画中画大小，并设置触发车速与旋转缩放。" : "Preview side cameras live, move & resize PiP, and tune rotation, zoom, and pitch.", zBooleanValue ? "立即进入" : "Open", false, 110, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return BlindSpotExtensionPlugin.buildSettingsItems$lambda$53(this.f$0, zBooleanValue, (Context) obj);
            }
        }, 32, (DefaultConstructorMarker) null);
        return CollectionsKt.listOfNotNull(pluginSettingsItemArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$16(Context context, BlindSpotExtensionPlugin blindSpotExtensionPlugin, boolean z, boolean z2) {
        if (z2 && !BlindSpotDeviceScanner.INSTANCE.hasCameraPermission(context)) {
            blindSpotExtensionPlugin.fpReqLensGrantIfPossible(context, z);
        }
        BlindSpotPrefs.INSTANCE.saveEnabled(context, z2);
        BlindSpotController.INSTANCE.fpSyncSpec(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$24(final BlindSpotExtensionPlugin blindSpotExtensionPlugin, boolean z, Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "clickCtx");
        String str = null;
        final Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return Unit.INSTANCE;
        }
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotController.INSTANCE.fpMemoPeerActivity(activity);
            List listListSecondaryDisplays$default = BlindSpotDeviceScanner.listSecondaryDisplays$default(BlindSpotDeviceScanner.INSTANCE, activity, false, 2, null);
            BlindSpotPrefs blindSpotPrefs = BlindSpotPrefs.INSTANCE;
            Activity activity2 = activity;
            List list = listListSecondaryDisplays$default;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((BlindSpotDisplayOption) it.next()).getDisplayId()));
            }
            BlindSpotPickerDialogs.INSTANCE.fpPresentPanelPicker(activity, z ? "选择补盲显示屏幕" : "Blind-Spot Display", blindSpotPrefs.fpPanelIds(activity2, arrayList), new Function3() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda17
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return BlindSpotExtensionPlugin.buildSettingsItems$lambda$24$lambda$20$lambda$18(activity, blindSpotExtensionPlugin, (Set) obj2, (Boolean) obj3, ((Boolean) obj4).booleanValue());
                }
            }, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda18
                public final Object invoke() {
                    return BlindSpotExtensionPlugin.buildSettingsItems$lambda$24$lambda$20$lambda$19(this.f$0);
                }
            });
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                str = " cause=" + cause.getClass().getSimpleName() + ": " + cause.getMessage();
            }
            if (str == null) {
                str = "";
            }
            BlindSpotDiagLog.INSTANCE.i(blindSpotExtensionPlugin.runtimeHost, "ZCarPlay-BlindSpot", "showDisplayPicker error: " + th2.getClass().getSimpleName() + ": " + th2.getMessage() + str);
            try {
                Result.Companion companion3 = Result.Companion;
                Toast.makeText(activity, z ? "打开屏幕选择失败，请查看诊断日志" : "Failed to open display picker", 0).show();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$24$lambda$20$lambda$18(Activity activity, BlindSpotExtensionPlugin blindSpotExtensionPlugin, Set set, Boolean bool, boolean z) {
        Intrinsics.checkNotNullParameter(set, "ids");
        BlindSpotPrefs.INSTANCE.fpStoreDisplays(activity, set, bool, z);
        BlindSpotController.INSTANCE.fpReconcileLiveDestNow();
        PluginRuntimeHost pluginRuntimeHost = blindSpotExtensionPlugin.runtimeHost;
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.notifySettingsChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$24$lambda$20$lambda$19(BlindSpotExtensionPlugin blindSpotExtensionPlugin) {
        PluginRuntimeHost pluginRuntimeHost = blindSpotExtensionPlugin.runtimeHost;
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.notifySettingsChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$27(BlindSpotExtensionPlugin blindSpotExtensionPlugin, boolean z, BlindSpotDisplayOption blindSpotDisplayOption, Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "clickCtx");
        if (!BlindSpotDeviceScanner.INSTANCE.hasCameraPermission(context)) {
            blindSpotExtensionPlugin.fpReqLensGrantIfPossible(context, z);
            return Unit.INSTANCE;
        }
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotController.INSTANCE.fpEnterHudCalibration(context, blindSpotDisplayOption.getDisplayId());
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            BlindSpotDiagLog.INSTANCE.i(blindSpotExtensionPlugin.runtimeHost, "ZCarPlay-BlindSpot", "HUD calibration failed: " + th2.getClass().getSimpleName());
            Toast.makeText(context, z ? "无法打开 HUD 调校" : "Cannot open HUD calibration", 0).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$34(final BlindSpotExtensionPlugin blindSpotExtensionPlugin, boolean z, Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "clickCtx");
        String str = null;
        final Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return Unit.INSTANCE;
        }
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotController.INSTANCE.fpMemoPeerActivity(activity);
            BlindSpotPickerDialogs.INSTANCE.fpPresentLensPicker(activity, z ? "选择左侧补盲摄像头" : "Left Blind-Spot Camera", BlindSpotPrefs.INSTANCE.fpPullLhLensUid(activity), BlindSpotPrefs.INSTANCE.fpPullRhLensUid(activity), new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda0
                public final Object invoke(Object obj2) {
                    return BlindSpotExtensionPlugin.buildSettingsItems$lambda$34$lambda$30$lambda$28(activity, blindSpotExtensionPlugin, (String) obj2);
                }
            }, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return BlindSpotExtensionPlugin.buildSettingsItems$lambda$34$lambda$30$lambda$29(this.f$0);
                }
            });
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                str = " cause=" + cause.getClass().getSimpleName() + ": " + cause.getMessage();
            }
            if (str == null) {
                str = "";
            }
            BlindSpotDiagLog.INSTANCE.i(blindSpotExtensionPlugin.runtimeHost, "ZCarPlay-BlindSpot", "showLeftCameraPicker error: " + th2.getClass().getSimpleName() + ": " + th2.getMessage() + str);
            try {
                Result.Companion companion3 = Result.Companion;
                Toast.makeText(activity, z ? "打开摄像头选择失败，请查看诊断日志" : "Failed to open camera picker", 0).show();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$34$lambda$30$lambda$28(Activity activity, BlindSpotExtensionPlugin blindSpotExtensionPlugin, String str) {
        Intrinsics.checkNotNullParameter(str, "camId");
        BlindSpotPrefs.INSTANCE.fpStoreLhLensUid(activity, str);
        BlindSpotController.INSTANCE.fpSyncSpec(true);
        PluginRuntimeHost pluginRuntimeHost = blindSpotExtensionPlugin.runtimeHost;
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.notifySettingsChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$34$lambda$30$lambda$29(BlindSpotExtensionPlugin blindSpotExtensionPlugin) {
        PluginRuntimeHost pluginRuntimeHost = blindSpotExtensionPlugin.runtimeHost;
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.notifySettingsChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$41(final BlindSpotExtensionPlugin blindSpotExtensionPlugin, boolean z, Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "clickCtx");
        String str = null;
        final Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return Unit.INSTANCE;
        }
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotController.INSTANCE.fpMemoPeerActivity(activity);
            BlindSpotPickerDialogs.INSTANCE.fpPresentLensPicker(activity, z ? "选择右侧补盲摄像头" : "Right Blind-Spot Camera", BlindSpotPrefs.INSTANCE.fpPullRhLensUid(activity), BlindSpotPrefs.INSTANCE.fpPullLhLensUid(activity), new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda15
                public final Object invoke(Object obj2) {
                    return BlindSpotExtensionPlugin.buildSettingsItems$lambda$41$lambda$37$lambda$35(activity, blindSpotExtensionPlugin, (String) obj2);
                }
            }, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotExtensionPlugin$$ExternalSyntheticLambda16
                public final Object invoke() {
                    return BlindSpotExtensionPlugin.buildSettingsItems$lambda$41$lambda$37$lambda$36(this.f$0);
                }
            });
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                str = " cause=" + cause.getClass().getSimpleName() + ": " + cause.getMessage();
            }
            if (str == null) {
                str = "";
            }
            BlindSpotDiagLog.INSTANCE.i(blindSpotExtensionPlugin.runtimeHost, "ZCarPlay-BlindSpot", "showRightCameraPicker error: " + th2.getClass().getSimpleName() + ": " + th2.getMessage() + str);
            try {
                Result.Companion companion3 = Result.Companion;
                Toast.makeText(activity, z ? "打开摄像头选择失败，请查看诊断日志" : "Failed to open camera picker", 0).show();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$41$lambda$37$lambda$35(Activity activity, BlindSpotExtensionPlugin blindSpotExtensionPlugin, String str) {
        Intrinsics.checkNotNullParameter(str, "camId");
        BlindSpotPrefs.INSTANCE.fpStoreRhLensUid(activity, str);
        BlindSpotController.INSTANCE.fpSyncSpec(true);
        PluginRuntimeHost pluginRuntimeHost = blindSpotExtensionPlugin.runtimeHost;
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.notifySettingsChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$41$lambda$37$lambda$36(BlindSpotExtensionPlugin blindSpotExtensionPlugin) {
        PluginRuntimeHost pluginRuntimeHost = blindSpotExtensionPlugin.runtimeHost;
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.notifySettingsChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$42(Context context, boolean z) {
        BlindSpotPrefs.INSTANCE.fpStoreFisheyeDewarp(context, z);
        BlindSpotController.INSTANCE.fpSyncSpec(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$43(Context context, boolean z) {
        BlindSpotPrefs.INSTANCE.fpStoreLowVelPip(context, z);
        BlindSpotController.INSTANCE.fpSyncSpec(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$44(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "raw");
        Integer intOrNull = StringsKt.toIntOrNull(str);
        BlindSpotPrefs.INSTANCE.fpStorePipMaxVelKmh(context, intOrNull != null ? intOrNull.intValue() : 10);
        BlindSpotController.INSTANCE.fpSyncSpec(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$45(Context context, boolean z) {
        BlindSpotPrefs.INSTANCE.fpStorePresentLensLabels(context, z);
        BlindSpotController.INSTANCE.fpSyncSpec(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$46(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "raw");
        Long longOrNull = StringsKt.toLongOrNull(str);
        BlindSpotPrefs.INSTANCE.fpStoreHoldMs(context, longOrNull != null ? longOrNull.longValue() : BlindSpotPrefs.DEFAULT_HOLD_MS);
        BlindSpotController.INSTANCE.fpSyncSpec(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$47(Context context, boolean z) {
        BlindSpotPrefs.INSTANCE.fpStoreDashFit169(context, z);
        BlindSpotController.INSTANCE.fpSyncSpec(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$48(Context context, boolean z) {
        BlindSpotPrefs.INSTANCE.fpStoreHazardShield(context, z);
        BlindSpotController.INSTANCE.fpSyncSpec(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$53(BlindSpotExtensionPlugin blindSpotExtensionPlugin, boolean z, Context context) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(context, "clickCtx");
        try {
            Result.Companion companion = Result.Companion;
            if (!BlindSpotDeviceScanner.INSTANCE.hasCameraPermission(context)) {
                blindSpotExtensionPlugin.fpReqLensGrantIfPossible(context, z);
                return Unit.INSTANCE;
            }
            BlindSpotController.INSTANCE.fpEnterCalibrationModal(context, true);
            obj = Result.constructor-impl(Unit.INSTANCE);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    str = " cause=" + cause.getClass().getSimpleName() + ": " + cause.getMessage();
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                BlindSpotDiagLog.INSTANCE.i(blindSpotExtensionPlugin.runtimeHost, "ZCarPlay-BlindSpot", "openCalibrationDialog error: " + th.getClass().getSimpleName() + ": " + th.getMessage() + str);
                try {
                    Result.Companion companion2 = Result.Companion;
                    Toast.makeText(context, z ? "打开补盲调校失败，请查看诊断日志" : "Failed to open calibration", 0).show();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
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
        return new BlindSpotCarPlayOverlayView(activity, pluginRuntimeHost);
    }

    public ServiceDelegate createServiceDelegate(String action, Service service) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(service, "service");
        if (Intrinsics.areEqual(action, BlindSpotController.ACTION_KEEP_ALIVE)) {
            return BlindSpotController.INSTANCE.createServiceDelegate(service);
        }
        return null;
    }

    private final void fpReqLensGrantIfPossible(Context context, boolean z) {
        if (context instanceof Activity) {
            try {
                Result.Companion companion = Result.Companion;
                BlindSpotExtensionPlugin blindSpotExtensionPlugin = this;
                ((Activity) context).requestPermissions(new String[]{"android.permission.CAMERA"}, REQ_CAMERA_PERMISSION);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        try {
            Result.Companion companion3 = Result.Companion;
            BlindSpotExtensionPlugin blindSpotExtensionPlugin2 = this;
            Toast.makeText(context, z ? "请先授予相机权限后再开启补盲" : "Please grant camera permission first", 0).show();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }
}
