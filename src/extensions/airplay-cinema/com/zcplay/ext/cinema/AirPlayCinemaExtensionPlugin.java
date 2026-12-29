package com.zcplay.ext.cinema;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.view.View;
import com.zcplay.plugin.sdk.BackgroundTaskHook;
import com.zcplay.plugin.sdk.CarPlayOverlayHandle;
import com.zcplay.plugin.sdk.PluginChoiceOption;
import com.zcplay.plugin.sdk.PluginMeta;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.plugin.sdk.PluginSettingsAnchor;
import com.zcplay.plugin.sdk.PluginSettingsContributor;
import com.zcplay.plugin.sdk.PluginSettingsItem;
import com.zcplay.plugin.sdk.StreamingMirrorController;
import com.zcplay.plugin.sdk.UiContainerHook;
import com.zcplay.plugin.sdk.VideoDisplayHook;
import com.zcplay.plugin.sdk.ZkExtensionPlugin;
import com.zcplay.shell.api.ActivityDelegate;
import com.zcplay.shell.api.ServiceDelegate;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AirPlayCinemaExtensionPlugin.kt */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 12\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u00011B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u0018\u0010 \u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0016J\"\u0010$\u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&2\u0006\u0010\"\u001a\u00020#H\u0016J\u001a\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020+H\u0016J\u001a\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u000200H\u0016R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayCinemaExtensionPlugin;", "Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;", "Lcom/zcplay/plugin/sdk/PluginSettingsContributor;", "Lcom/zcplay/plugin/sdk/VideoDisplayHook;", "Lcom/zcplay/plugin/sdk/UiContainerHook;", "Lcom/zcplay/plugin/sdk/BackgroundTaskHook;", "<init>", "()V", "meta", "Lcom/zcplay/plugin/sdk/PluginMeta;", "getMeta", "()Lcom/zcplay/plugin/sdk/PluginMeta;", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "runtimeHost", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "onPluginAttach", "", "host", "registry", "Lcom/zcplay/plugin/sdk/PluginRegistry;", "onPluginDetach", "contributeSettings", "", "Lcom/zcplay/plugin/sdk/PluginSettingsItem;", "anchor", "Lcom/zcplay/plugin/sdk/PluginSettingsAnchor;", "context", "Landroid/content/Context;", "buildSettingsItems", "createHomeCard", "Landroid/view/View;", "darkMode", "", "createSecondaryOverlayView", "displayId", "", "createActivityDelegate", "Lcom/zcplay/shell/api/ActivityDelegate;", "route", "activity", "Landroid/app/Activity;", "createServiceDelegate", "Lcom/zcplay/shell/api/ServiceDelegate;", "action", "service", "Landroid/app/Service;", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayCinemaExtensionPlugin implements ZkExtensionPlugin, PluginSettingsContributor, VideoDisplayHook, UiContainerHook, BackgroundTaskHook {
    public static final int CARPLAY_HOST_OVERLAY_DISPLAY_ID = -1001;
    public static final String EXTENSION_ID = "airplay_cinema";
    public static final String MODULE_ID = "ext-airplay-cinema";
    public static final String SETTING_AUDIO_FOCUS = "airplay_cinema_audio_focus";
    public static final String SETTING_BG_RECEIVER = "airplay_cinema_bg_receiver";
    public static final String SETTING_DEVICE_NAME = "airplay_cinema_device_name";
    public static final String SETTING_DISPLAY = "airplay_cinema_display";
    public static final String SETTING_HEVC_MIRROR = "airplay_cinema_hevc_mirror";
    public static final String SETTING_OPEN_STAGE = "airplay_cinema_open_stage";
    public static final String SETTING_OVERLAY = "airplay_cinema_overlay";
    public static final String SETTING_SURROUND = "airplay_cinema_surround";
    private volatile PluginRuntimeHost runtimeHost;
    private final PluginMeta meta = new PluginMeta(EXTENSION_ID, MODULE_ID, "无线影院投屏", "1.2.4", 10204, "iPhone 屏幕镜像、DLNA 视频投屏、扫码直投、7.1.4 独立影院音效与主副屏切换");
    private final String extensionId = EXTENSION_ID;

    public CarPlayOverlayHandle createCarPlayOverlay(Activity activity, boolean z) {
        return super.createCarPlayOverlay(activity, z);
    }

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
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.runtimeHost = host;
        CinemaSessionController.INSTANCE.attachHost(host, registry.nativeLibDirFor(EXTENSION_ID));
        registry.registerSettingsContributor(this);
        registry.registerVideoHook(this);
        registry.registerUiHook(this);
        registry.registerBackgroundHook(this);
    }

    public void onPluginDetach() {
        try {
            Result.Companion companion = Result.Companion;
            AirPlayCinemaExtensionPlugin airPlayCinemaExtensionPlugin = this;
            CinemaSessionController.INSTANCE.fpUnmountPeer();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.runtimeHost = null;
    }

    public List<PluginSettingsItem> contributeSettings(PluginSettingsAnchor anchor, Context context) {
        PluginRuntimeHost pluginRuntimeHost;
        Object objEmptyList;
        String str;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        if (anchor == PluginSettingsAnchor.DISPLAY_SECONDARY && (pluginRuntimeHost = this.runtimeHost) != null) {
            try {
                Result.Companion companion = Result.Companion;
                AirPlayCinemaExtensionPlugin airPlayCinemaExtensionPlugin = this;
                objEmptyList = Result.constructor-impl(buildSettingsItems(pluginRuntimeHost, context));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objEmptyList = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(objEmptyList);
            if (th2 != null) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    str = " cause=" + cause.getClass().getSimpleName() + ": " + cause.getMessage();
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                try {
                    Result.Companion companion3 = Result.Companion;
                    AirPlayCinemaExtensionPlugin airPlayCinemaExtensionPlugin2 = this;
                    pluginRuntimeHost.log("ZCarPlay-Cinema", "contributeSettings error: " + th2.getClass().getSimpleName() + ": " + th2.getMessage() + str);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th3));
                }
                objEmptyList = CollectionsKt.emptyList();
            }
            return (List) objEmptyList;
        }
        return CollectionsKt.emptyList();
    }

    private final List<PluginSettingsItem> buildSettingsItems(final PluginRuntimeHost host, Context context) {
        Object objValueOf;
        Object obj;
        final CinemaPrefs cinemaPrefs = new CinemaPrefs(host.pluginPreferences(EXTENSION_ID));
        try {
            Result.Companion companion = Result.Companion;
            AirPlayCinemaExtensionPlugin airPlayCinemaExtensionPlugin = this;
            objValueOf = Result.constructor-impl(Boolean.valueOf(CinemaLanguageKt.fpTheaterChinese(context)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objValueOf) != null) {
            objValueOf = Boolean.valueOf(StringsKt.equals(Locale.getDefault().getLanguage(), "zh", true));
        }
        boolean zBooleanValue = ((Boolean) objValueOf).booleanValue();
        try {
            Result.Companion companion3 = Result.Companion;
            AirPlayCinemaExtensionPlugin airPlayCinemaExtensionPlugin2 = this;
            obj = Result.constructor-impl(CinemaSessionController.INSTANCE.fpCatalogDisplays(context == null ? host.getApplicationContext() : context));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        List<CinemaDisplayChoice> list = (List) obj;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(new PluginChoiceOption("0", zBooleanValue ? "车机主屏" : "Main display", zBooleanValue ? "在主屏全屏播放无线投屏画面" : "Play on main screen"));
        listCreateListBuilder.add(new PluginChoiceOption("-1", zBooleanValue ? "优先外接副屏（自动）" : "Auto secondary display", zBooleanValue ? "检测到副屏时自动投放到副屏，否则回落主屏" : "Use external screen when present"));
        for (CinemaDisplayChoice cinemaDisplayChoice : list) {
            if (cinemaDisplayChoice.getDisplayId() > 0) {
                listCreateListBuilder.add(new PluginChoiceOption(String.valueOf(cinemaDisplayChoice.getDisplayId()), cinemaDisplayChoice.getLabel(), "Display #" + cinemaDisplayChoice.getDisplayId()));
            }
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        PluginSettingsItem[] pluginSettingsItemArr = new PluginSettingsItem[8];
        pluginSettingsItemArr[0] = new PluginSettingsItem.ActionItem(EXTENSION_ID, SETTING_OPEN_STAGE, zBooleanValue ? "打开无线影院投屏" : "Open Wireless Cinema", zBooleanValue ? "启动 iPhone 屏幕镜像、DLNA 视频投屏与局域网扫码直投" : "Launch AirPlay Mirroring, DLNA TV casting and QR quick-cast.", zBooleanValue ? "立即进入" : "Open", false, 60, new Function1() { // from class: com.zcplay.ext.cinema.AirPlayCinemaExtensionPlugin$$ExternalSyntheticLambda0
            public final Object invoke(Object obj2) {
                return AirPlayCinemaExtensionPlugin.buildSettingsItems$lambda$9((Context) obj2);
            }
        }, 32, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[1] = new PluginSettingsItem.ToggleItem(EXTENSION_ID, SETTING_BG_RECEIVER, zBooleanValue ? "后台常驻无线接收" : "Always-on wireless receiver", zBooleanValue ? "开启后随时可被 iPhone 屏幕镜像与视频 App TV 投屏发现并自动拉起影院界面；关闭时仅在打开影院页面期间运行。" : "Keep AirPlay & DLNA discoverable in background and auto-open stage on incoming cast.", cinemaPrefs.fpFetchBgReceiverEnabled(), false, 61, new Function1() { // from class: com.zcplay.ext.cinema.AirPlayCinemaExtensionPlugin$$ExternalSyntheticLambda1
            public final Object invoke(Object obj2) {
                return AirPlayCinemaExtensionPlugin.buildSettingsItems$lambda$10(((Boolean) obj2).booleanValue());
            }
        }, 32, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[2] = CinemaAudioPipeline.INSTANCE.fpVerifySpatialUpmixModInstalled() ? (PluginSettingsItem) new PluginSettingsItem.ToggleItem(EXTENSION_ID, SETTING_SURROUND, zBooleanValue ? "影院 7.1.4 环绕与 DSP 音效" : "Cinema 7.1.4 surround & DSP", zBooleanValue ? "已检测到多声道上混扩展：开启后无线投屏走独立 7.1.4 环绕；与 CarPlay 同时运行时建议关闭以保持最轻负载 2.0 直出。" : "Surround upmix plugin detected: enable independent 7.1.4 surround (keep off for lightest 2.0 output alongside CarPlay).", cinemaPrefs.fpFetchSpatialEnabled(), false, 62, new Function1() { // from class: com.zcplay.ext.cinema.AirPlayCinemaExtensionPlugin$$ExternalSyntheticLambda2
            public final Object invoke(Object obj2) {
                return AirPlayCinemaExtensionPlugin.buildSettingsItems$lambda$11(((Boolean) obj2).booleanValue());
            }
        }, 32, (DefaultConstructorMarker) null) : (PluginSettingsItem) new PluginSettingsItem.ActionItem(EXTENSION_ID, SETTING_SURROUND, zBooleanValue ? "影院 7.1.4 环绕与 DSP 音效" : "Cinema 7.1.4 surround & DSP", zBooleanValue ? "需先安装「多声道音乐环绕混音」扩展插件后方可启用 7.1.4 环绕，当前自动使用轻量化 2.0 原声输出。" : "Requires the Multichannel Surround Upmix extension to enable 7.1.4; currently using lightweight 2.0 stereo.", zBooleanValue ? "需上混插件" : "Plugin required", false, 62, new Function1() { // from class: com.zcplay.ext.cinema.AirPlayCinemaExtensionPlugin$$ExternalSyntheticLambda3
            public final Object invoke(Object obj2) {
                return AirPlayCinemaExtensionPlugin.buildSettingsItems$lambda$12(host, (Context) obj2);
            }
        }, 32, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[3] = new PluginSettingsItem.SingleChoiceItem(EXTENSION_ID, SETTING_DISPLAY, zBooleanValue ? "默认投放屏幕" : "Target display", zBooleanValue ? "播放时优先使用此屏幕。中控可始终打开控制页，播放中可选择其他屏幕。" : "Choose the default playback display. The center screen can always open the controls.", listBuild, String.valueOf(cinemaPrefs.fpFetchDestPanelUid()), false, 63, new Function1() { // from class: com.zcplay.ext.cinema.AirPlayCinemaExtensionPlugin$$ExternalSyntheticLambda4
            public final Object invoke(Object obj2) {
                return AirPlayCinemaExtensionPlugin.buildSettingsItems$lambda$13(cinemaPrefs, host, (String) obj2);
            }
        }, 64, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[4] = new PluginSettingsItem.ActionItem(EXTENSION_ID, SETTING_DEVICE_NAME, zBooleanValue ? "自定义投屏发现名称" : "Custom cast device name", zBooleanValue ? "点击自由修改 iPhone 屏幕镜像与视频 App TV 投屏列表中显示的车机名称，保存后立即刷新广播。" : "Tap to enter a custom AirPlay & DLNA broadcast name.", cinemaPrefs.getDeviceName(), false, 64, new Function1() { // from class: com.zcplay.ext.cinema.AirPlayCinemaExtensionPlugin$$ExternalSyntheticLambda5
            public final Object invoke(Object obj2) {
                return AirPlayCinemaExtensionPlugin.buildSettingsItems$lambda$15(cinemaPrefs, (Context) obj2);
            }
        }, 32, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[5] = new PluginSettingsItem.ToggleItem(EXTENSION_ID, SETTING_OVERLAY, zBooleanValue ? "CarPlay 界面影院快捷浮标" : "CarPlay quick cinema button", zBooleanValue ? "开启后在 CarPlay 界面显示半透明圆形「影院」浮标，点击直接弹出可自由拖动与调大小的影院浮窗（长按浮标可拖动位置）。" : "Show a circular cinema button over CarPlay that opens a draggable, resizable floating cinema window.", cinemaPrefs.getOverlayEnabled(), false, 65, new Function1() { // from class: com.zcplay.ext.cinema.AirPlayCinemaExtensionPlugin$$ExternalSyntheticLambda6
            public final Object invoke(Object obj2) {
                return AirPlayCinemaExtensionPlugin.buildSettingsItems$lambda$16(cinemaPrefs, host, ((Boolean) obj2).booleanValue());
            }
        }, 32, (DefaultConstructorMarker) null);
        String str = zBooleanValue ? "无线影院音频焦点策略" : "Cinema audio focus policy";
        String str2 = zBooleanValue ? "默认「仅混音不抢焦点」。可手动切换为「智能导航避让」，导航播报期间压低音量。" : "Mix-only is the default. Smart navigation ducking can be selected explicitly.";
        PluginChoiceOption[] pluginChoiceOptionArr = new PluginChoiceOption[2];
        pluginChoiceOptionArr[0] = new PluginChoiceOption("0", zBooleanValue ? "智能导航避让" : "Smart nav duck & auto-recover", zBooleanValue ? "导航播报时压低并自动恢复音量，通话/CarPlay 音乐自动礼让" : "Duck during navigation and recover automatically");
        pluginChoiceOptionArr[1] = new PluginChoiceOption("1", zBooleanValue ? "仅混音不抢焦点（默认）" : "Mix-only (default)", zBooleanValue ? "不向系统申请媒体焦点，适合 CarPlay 音频通道常开时无感混音" : "Do not request Android media focus");
        pluginSettingsItemArr[6] = new PluginSettingsItem.SingleChoiceItem(EXTENSION_ID, SETTING_AUDIO_FOCUS, str, str2, CollectionsKt.listOf(pluginChoiceOptionArr), String.valueOf(cinemaPrefs.fpFetchSoundSelProfile()), false, 66, new Function1() { // from class: com.zcplay.ext.cinema.AirPlayCinemaExtensionPlugin$$ExternalSyntheticLambda7
            public final Object invoke(Object obj2) {
                return AirPlayCinemaExtensionPlugin.buildSettingsItems$lambda$17((String) obj2);
            }
        }, 64, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[7] = new PluginSettingsItem.ToggleItem(EXTENSION_ID, SETTING_HEVC_MIRROR, zBooleanValue ? "优先 H.265 (HEVC) 镜像编码" : "Prefer H.265 (HEVC) mirroring", zBooleanValue ? "默认开启，向 iPhone 宣告 HEVC (H.265) 镜像支持，同码率画质更清晰；如遇花屏或黑屏可关闭切换回 H.264。" : "On by default. Advertises HEVC (H.265) screen mirroring to iPhone for sharper quality; disable to fall back to H.264 if screen flickers or goes blank.", cinemaPrefs.fpFetchHevcFlipEnabled(), false, 67, new Function1() { // from class: com.zcplay.ext.cinema.AirPlayCinemaExtensionPlugin$$ExternalSyntheticLambda8
            public final Object invoke(Object obj2) {
                return AirPlayCinemaExtensionPlugin.buildSettingsItems$lambda$18(((Boolean) obj2).booleanValue());
            }
        }, 32, (DefaultConstructorMarker) null);
        return CollectionsKt.listOf(pluginSettingsItemArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$9(Context context) {
        Intrinsics.checkNotNullParameter(context, "clickContext");
        CinemaSessionController.INSTANCE.fpEnterControlStage(context instanceof Activity ? (Activity) context : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$10(boolean z) {
        CinemaSessionController.INSTANCE.fpAssignBgReceiverEnabled(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$11(boolean z) {
        CinemaSessionController.INSTANCE.fpAssignSpatialEnabled(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$12(PluginRuntimeHost pluginRuntimeHost, Context context) {
        Intrinsics.checkNotNullParameter(context, "it");
        pluginRuntimeHost.openExtensionStore(CinemaAudioPipeline.SURROUND_UPMIX_EXTENSION_ID);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$13(CinemaPrefs cinemaPrefs, PluginRuntimeHost pluginRuntimeHost, String str) {
        Intrinsics.checkNotNullParameter(str, "raw");
        Integer intOrNull = StringsKt.toIntOrNull(str);
        cinemaPrefs.fpAssignDestPanelUid(intOrNull != null ? intOrNull.intValue() : 0);
        pluginRuntimeHost.notifySettingsChanged();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$15(CinemaPrefs cinemaPrefs, Context context) {
        Intrinsics.checkNotNullParameter(context, "clickContext");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            CinemaNameEditorDialog.show$default(CinemaNameEditorDialog.INSTANCE, activity, cinemaPrefs.getDeviceName(), null, new Function1() { // from class: com.zcplay.ext.cinema.AirPlayCinemaExtensionPlugin$$ExternalSyntheticLambda9
                public final Object invoke(Object obj) {
                    return AirPlayCinemaExtensionPlugin.buildSettingsItems$lambda$15$lambda$14((String) obj);
                }
            }, 4, null);
        } else {
            CinemaSessionController.openStage$default(CinemaSessionController.INSTANCE, null, null, 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$15$lambda$14(String str) {
        Intrinsics.checkNotNullParameter(str, "newName");
        CinemaSessionController.INSTANCE.fpPatchNodeTag(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$16(CinemaPrefs cinemaPrefs, PluginRuntimeHost pluginRuntimeHost, boolean z) {
        cinemaPrefs.setOverlayEnabled(z);
        pluginRuntimeHost.notifySettingsChanged();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$17(String str) {
        Intrinsics.checkNotNullParameter(str, "raw");
        CinemaSessionController cinemaSessionController = CinemaSessionController.INSTANCE;
        Integer intOrNull = StringsKt.toIntOrNull(str);
        cinemaSessionController.fpAssignSoundSelProfile(intOrNull != null ? intOrNull.intValue() : 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$18(boolean z) {
        CinemaSessionController.INSTANCE.fpAssignHevcFlipEnabled(z);
        return Unit.INSTANCE;
    }

    public View createHomeCard(Context context, boolean darkMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CinemaHomeCardView(context, darkMode);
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
        return new CinemaFloatingOverlayView(activity, pluginRuntimeHost, darkMode);
    }

    public ActivityDelegate createActivityDelegate(String route, Activity activity) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(route, CinemaSessionController.ROUTE_STAGE)) {
            return new CinemaStageActivityDelegate(activity);
        }
        if (Intrinsics.areEqual(route, CinemaPlaylistDocumentDelegate.ROUTE)) {
            return new CinemaPlaylistDocumentDelegate(activity);
        }
        return null;
    }

    public ServiceDelegate createServiceDelegate(String action, Service service) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(service, "service");
        if (Intrinsics.areEqual(action, CinemaSessionController.ACTION_KEEP_ALIVE)) {
            return new CinemaReceiverKeepAliveDelegate(service);
        }
        return null;
    }
}
