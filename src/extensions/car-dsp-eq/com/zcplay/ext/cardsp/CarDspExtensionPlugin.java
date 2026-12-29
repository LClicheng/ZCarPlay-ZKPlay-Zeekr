package com.zcplay.ext.cardsp;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.View;
import com.zcplay.plugin.sdk.AudioCapabilityOverlay;
import com.zcplay.plugin.sdk.AudioPipelineHook;
import com.zcplay.plugin.sdk.CarPlayOverlayHandle;
import com.zcplay.plugin.sdk.GenericPcmProcessor;
import com.zcplay.plugin.sdk.PcmUpmixerSession;
import com.zcplay.plugin.sdk.PluginChoiceOption;
import com.zcplay.plugin.sdk.PluginMeta;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.plugin.sdk.PluginSettingsAnchor;
import com.zcplay.plugin.sdk.PluginSettingsContributor;
import com.zcplay.plugin.sdk.PluginSettingsItem;
import com.zcplay.plugin.sdk.SpatialAudioDecoderSession;
import com.zcplay.plugin.sdk.StreamingMirrorController;
import com.zcplay.plugin.sdk.SurroundLayoutSpec;
import com.zcplay.plugin.sdk.SurroundLevelsSpec;
import com.zcplay.plugin.sdk.UiContainerHook;
import com.zcplay.plugin.sdk.VehicleTelemetryController;
import com.zcplay.plugin.sdk.VideoDisplayHook;
import com.zcplay.plugin.sdk.ZkExtensionPlugin;
import com.zcplay.shell.api.ActivityDelegate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CarDspExtensionPlugin.kt */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 >2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001>B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u001aH\u0016J \u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0016J\"\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010&\u001a\u00020'2\u0006\u0010-\u001a\u00020)2\u0006\u0010.\u001a\u00020/H\u0016J\u001a\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u000204H\u0016J \u00105\u001a\b\u0012\u0004\u0012\u000207062\u0006\u00108\u001a\u0002092\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010:\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"H\u0002J\b\u0010;\u001a\u00020\u001aH\u0002J\b\u0010<\u001a\u00020\u001aH\u0002J\u0012\u0010=\u001a\u00020/2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0018\u00010\u001cj\u0004\u0018\u0001`\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspExtensionPlugin;", "Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;", "Lcom/zcplay/plugin/sdk/AudioPipelineHook;", "Lcom/zcplay/plugin/sdk/PluginSettingsContributor;", "Lcom/zcplay/plugin/sdk/VideoDisplayHook;", "Lcom/zcplay/plugin/sdk/UiContainerHook;", "<init>", "()V", "meta", "Lcom/zcplay/plugin/sdk/PluginMeta;", "getMeta", "()Lcom/zcplay/plugin/sdk/PluginMeta;", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "runtimeHost", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "prefs", "Lcom/zcplay/ext/cardsp/CarDspPrefs;", "telemetryLock", "", "boundTelemetry", "Lcom/zcplay/plugin/sdk/VehicleTelemetryController;", "speedUnsubscribe", "Lkotlin/Function0;", "", "speedAcquireHandle", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "registryListener", "onPluginAttach", "host", "registry", "Lcom/zcplay/plugin/sdk/PluginRegistry;", "onPluginDetach", "createGenericPcmProcessor", "Lcom/zcplay/plugin/sdk/GenericPcmProcessor;", "context", "Landroid/content/Context;", "sampleRate", "", "channels", "createSecondaryOverlayView", "Landroid/view/View;", "displayId", "darkMode", "", "createActivityDelegate", "Lcom/zcplay/shell/api/ActivityDelegate;", "route", "activity", "Landroid/app/Activity;", "contributeSettings", "", "Lcom/zcplay/plugin/sdk/PluginSettingsItem;", "anchor", "Lcom/zcplay/plugin/sdk/PluginSettingsAnchor;", "syncVehicleSpeedBridge", "releaseVehicleSpeedBridge", "releaseVehicleSpeedBridgeLocked", "isChineseLocale", "Companion", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarDspExtensionPlugin implements ZkExtensionPlugin, AudioPipelineHook, PluginSettingsContributor, VideoDisplayHook, UiContainerHook {
    public static final int CARPLAY_HOST_OVERLAY_DISPLAY_ID = -1001;
    public static final String EXTENSION_ID = "car_dsp_eq";
    private static final String KEY_ENABLED = "car_dsp_enabled";
    private static final String KEY_FLOATING_BUTTON = "car_dsp_floating_button";
    private static final String KEY_LFE_STACK_GUARD = "car_dsp_lfe_stack_guard";
    private static final String KEY_OPEN_CONSOLE = "car_dsp_open_console";
    private static final String KEY_PRESET = "car_dsp_preset";
    private static final String KEY_SEAT_MODE = "car_dsp_seat_mode";
    private static final String KEY_SOFT_LIMITER = "car_dsp_soft_limiter";
    private static final String KEY_SVC_MODE = "car_dsp_svc_mode";
    public static final String MODULE_ID = "ext-car-dsp-eq";
    public static final String ROUTE_CONSOLE = "car_dsp_console";
    private VehicleTelemetryController boundTelemetry;
    private volatile CarDspPrefs prefs;
    private Function0<Unit> registryListener;
    private volatile PluginRuntimeHost runtimeHost;
    private AutoCloseable speedAcquireHandle;
    private Function0<Unit> speedUnsubscribe;
    private final PluginMeta meta = new PluginMeta(EXTENSION_ID, MODULE_ID, "声学引擎 · 调音台", "2.4.3", 20403, "10 段参数均衡器、2× 过采样零混叠胆机与满血丝绸水晶激励、全场景 7.1.4 声场编排、多声道低频防叠加与随速补偿");
    private final String extensionId = EXTENSION_ID;
    private final Object telemetryLock = new Object();

    public AudioCapabilityOverlay advertiseAudioCapabilities(Context context) {
        return super.advertiseAudioCapabilities(context);
    }

    public CarPlayOverlayHandle createCarPlayOverlay(Activity activity, boolean z) {
        return super.createCarPlayOverlay(activity, z);
    }

    public View createHomeCard(Context context, boolean z) {
        return super.createHomeCard(context, z);
    }

    public PcmUpmixerSession createPcmUpmixer(int i, SurroundLayoutSpec surroundLayoutSpec, SurroundLevelsSpec surroundLevelsSpec, int i2) {
        return super.createPcmUpmixer(i, surroundLayoutSpec, surroundLevelsSpec, i2);
    }

    public SpatialAudioDecoderSession createSpatialDecoder(Context context, String str, Function1<? super String, Unit> function1) {
        return super.createSpatialDecoder(context, str, function1);
    }

    public Boolean inspectDolbyJocMetadata(byte[] bArr) {
        return super.inspectDolbyJocMetadata(bArr);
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

    public void onPluginAttach(PluginRuntimeHost host, final PluginRegistry registry) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.runtimeHost = host;
        CarDspPrefs carDspPrefs = new CarDspPrefs(host.pluginPreferences(EXTENSION_ID));
        this.prefs = carDspPrefs;
        CarDspConfig carDspConfigFpPullSpec = carDspPrefs.fpPullSpec();
        CarDspLiveState.INSTANCE.fpAssignBypassPreview(false);
        CarDspLiveState.INSTANCE.publishConfig(carDspConfigFpPullSpec);
        registry.registerSettingsContributor(this);
        registry.registerAudioHook(this);
        registry.registerVideoHook(this);
        registry.registerUiHook(this);
        Function0<Unit> function0 = new Function0() { // from class: com.zcplay.ext.cardsp.CarDspExtensionPlugin$$ExternalSyntheticLambda8
            public final Object invoke() {
                return CarDspExtensionPlugin.onPluginAttach$lambda$0(this.f$0, registry);
            }
        };
        this.registryListener = function0;
        registry.addChangeListener(function0);
        CarDspLiveState.INSTANCE.fpAssignOnSpecChanged(function0);
        fpReconcileCarVelRelay(registry);
        host.log("CarDsp", "attached preset=" + carDspConfigFpPullSpec.getPreset().getKey() + " seat=" + carDspConfigFpPullSpec.fpFetchSeatProfile().getKey() + " svc=" + carDspConfigFpPullSpec.fpFetchSvcProfile().getKey() + " guard=" + carDspConfigFpPullSpec.fpFetchLfeStackGuardEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onPluginAttach$lambda$0(CarDspExtensionPlugin carDspExtensionPlugin, PluginRegistry pluginRegistry) {
        carDspExtensionPlugin.fpReconcileCarVelRelay(pluginRegistry);
        return Unit.INSTANCE;
    }

    public void onPluginDetach() {
        CarDspConsoleController.INSTANCE.dismissModalDialog$ext_car_dsp_eq();
        CarDspLiveState.INSTANCE.fpAssignOnSpecChanged(null);
        Function0<Unit> function0 = this.registryListener;
        if (function0 != null) {
            PluginRegistry.INSTANCE.removeChangeListener(function0);
        }
        this.registryListener = null;
        fpDropCarVelRelay();
        CarDspLiveState.INSTANCE.fpAssignBypassPreview(false);
        CarDspLiveState.INSTANCE.fpAssignConsoleVisible(false);
        CarDspLiveState.INSTANCE.fpAssignLiveVelKmh(0.0f);
        CarDspLiveState.INSTANCE.fpAssignLiveVelReceived(false);
        CarDspLiveState.INSTANCE.fpFetchTelemetry().reset();
        this.prefs = null;
        this.runtimeHost = null;
    }

    public GenericPcmProcessor createGenericPcmProcessor(Context context, int sampleRate, int channels) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CarDspEngine(sampleRate, channels, null, null, null, null, null, 124, null);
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
        return new CarDspFloatingOverlayView(activity, pluginRuntimeHost);
    }

    public ActivityDelegate createActivityDelegate(String route, Activity activity) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(activity, "activity");
        PluginRuntimeHost pluginRuntimeHost = this.runtimeHost;
        if (pluginRuntimeHost != null && Intrinsics.areEqual(route, ROUTE_CONSOLE)) {
            return new CarDspConsoleActivityDelegate(activity, pluginRuntimeHost);
        }
        return null;
    }

    public List<PluginSettingsItem> contributeSettings(PluginSettingsAnchor anchor, Context context) {
        final CarDspPrefs carDspPrefs;
        final PluginRuntimeHost pluginRuntimeHost;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        if (anchor == PluginSettingsAnchor.AUDIO_DSP && (carDspPrefs = this.prefs) != null && (pluginRuntimeHost = this.runtimeHost) != null) {
            CarDspConfig carDspConfigFpPullSpec = carDspPrefs.fpPullSpec();
            CarDspLiveState.INSTANCE.publishConfig(carDspConfigFpPullSpec);
            boolean zFpVerifyChineseLocale = fpVerifyChineseLocale(context);
            ArrayList arrayList = new ArrayList(10);
            ArrayList arrayList2 = arrayList;
            String str8 = zFpVerifyChineseLocale ? "声学引擎" : "Acoustic Engine";
            if (zFpVerifyChineseLocale) {
                str = "10 段参数均衡器 · 最佳听音位 · 随速音量补偿（支持 2.0 / 5.1 / 7.1 / 7.1.4）";
            } else {
                str = "10-band parametric EQ, listening position alignment, and speed volume compensation";
            }
            arrayList2.add(new PluginSettingsItem.ToggleItem(EXTENSION_ID, KEY_ENABLED, str8, str, carDspConfigFpPullSpec.getEnabled(), false, 10, new Function1() { // from class: com.zcplay.ext.cardsp.CarDspExtensionPlugin$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return CarDspExtensionPlugin.contributeSettings$lambda$2(carDspPrefs, this, pluginRuntimeHost, ((Boolean) obj).booleanValue());
                }
            }, 32, (DefaultConstructorMarker) null));
            String str9 = zFpVerifyChineseLocale ? "CarPlay 调音浮标" : "CarPlay EQ Floating Button";
            if (zFpVerifyChineseLocale) {
                str2 = "开启后在 CarPlay 界面显示半透明圆形调音浮标，单击顺次切换调音模式";
            } else {
                str2 = "Shows a translucent circular EQ button on CarPlay; tap to cycle presets";
            }
            arrayList2.add(new PluginSettingsItem.ToggleItem(EXTENSION_ID, KEY_FLOATING_BUTTON, str9, str2, carDspConfigFpPullSpec.fpFetchFloatCtrlEnabled(), carDspConfigFpPullSpec.getEnabled(), 15, new Function1() { // from class: com.zcplay.ext.cardsp.CarDspExtensionPlugin$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return CarDspExtensionPlugin.contributeSettings$lambda$3(carDspPrefs, pluginRuntimeHost, ((Boolean) obj).booleanValue());
                }
            }));
            String str10 = carDspConfigFpPullSpec.getPreset().label(zFpVerifyChineseLocale) + " / " + carDspConfigFpPullSpec.fpFetchSeatProfile().label(zFpVerifyChineseLocale);
            String str11 = zFpVerifyChineseLocale ? "打开调音台" : "Open Acoustic Console";
            if (zFpVerifyChineseLocale) {
                str3 = "拖动 10 段频响曲线、实时跳动频谱、A/B 原声对比与座舱声场聚焦";
            } else {
                str3 = "Interactive 10-band EQ curve, live spectrum, A/B bypass, and cabin soundstage focus";
            }
            arrayList2.add(new PluginSettingsItem.ActionItem(EXTENSION_ID, KEY_OPEN_CONSOLE, str11, str3, str10, carDspConfigFpPullSpec.getEnabled(), 20, new Function1() { // from class: com.zcplay.ext.cardsp.CarDspExtensionPlugin$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return CarDspExtensionPlugin.contributeSettings$lambda$5(pluginRuntimeHost, (Context) obj);
                }
            }));
            String str12 = zFpVerifyChineseLocale ? "调音预设" : "Tuning Preset";
            String strDescription = carDspConfigFpPullSpec.getPreset().description(zFpVerifyChineseLocale);
            Iterable<CarDspPreset> entries = CarDspPreset.getEntries();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            for (CarDspPreset carDspPreset : entries) {
                arrayList3.add(new PluginChoiceOption(carDspPreset.getKey(), carDspPreset.label(zFpVerifyChineseLocale), carDspPreset.description(zFpVerifyChineseLocale)));
            }
            arrayList2.add(new PluginSettingsItem.SingleChoiceItem(EXTENSION_ID, KEY_PRESET, str12, strDescription, arrayList3, carDspConfigFpPullSpec.getPreset().getKey(), carDspConfigFpPullSpec.getEnabled(), 30, new Function1() { // from class: com.zcplay.ext.cardsp.CarDspExtensionPlugin$$ExternalSyntheticLambda3
                public final Object invoke(Object obj) {
                    return CarDspExtensionPlugin.contributeSettings$lambda$7(carDspPrefs, (String) obj);
                }
            }));
            String str13 = zFpVerifyChineseLocale ? "最佳听音位" : "Listening Position";
            if (zFpVerifyChineseLocale) {
                str4 = "通过扬声器微秒级延时补偿，把偏向车门的人声结像精准拉回所选座位正前方";
            } else {
                str4 = "Fractional-sample speaker time alignment focuses the soundstage on your seat";
            }
            String str14 = str4;
            Iterable<ListeningSeatMode> entries2 = ListeningSeatMode.getEntries();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries2, 10));
            for (ListeningSeatMode listeningSeatMode : entries2) {
                arrayList4.add(new PluginChoiceOption(listeningSeatMode.getKey(), listeningSeatMode.label(zFpVerifyChineseLocale), (String) null, 4, (DefaultConstructorMarker) null));
            }
            arrayList2.add(new PluginSettingsItem.SingleChoiceItem(EXTENSION_ID, KEY_SEAT_MODE, str13, str14, arrayList4, carDspConfigFpPullSpec.fpFetchSeatProfile().getKey(), carDspConfigFpPullSpec.getEnabled(), 40, new Function1() { // from class: com.zcplay.ext.cardsp.CarDspExtensionPlugin$$ExternalSyntheticLambda4
                public final Object invoke(Object obj) {
                    return CarDspExtensionPlugin.contributeSettings$lambda$9(carDspPrefs, (String) obj);
                }
            }));
            if (CarDspLiveState.INSTANCE.fpFetchLiveVelKmh() < 1.0f) {
                str5 = "";
            } else if (zFpVerifyChineseLocale) {
                str5 = "（当前车速 " + ((int) CarDspLiveState.INSTANCE.fpFetchLiveVelKmh()) + " km/h）";
            } else {
                str5 = " (" + ((int) CarDspLiveState.INSTANCE.fpFetchLiveVelKmh()) + " km/h)";
            }
            String str15 = zFpVerifyChineseLocale ? "随速音量补偿" : "Speed Volume Compensation";
            if (zFpVerifyChineseLocale) {
                str6 = "40–120 km/h 联动车速遥测，自动抵消高速胎噪与风噪掩蔽";
            } else {
                str6 = "Compensates road/wind noise masking dynamically between 40 and 120 km/h";
            }
            String str16 = str6 + str5;
            Iterable<SvcMode> entries3 = SvcMode.getEntries();
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries3, 10));
            for (SvcMode svcMode : entries3) {
                arrayList5.add(new PluginChoiceOption(svcMode.getKey(), svcMode.label(zFpVerifyChineseLocale), (String) null, 4, (DefaultConstructorMarker) null));
            }
            arrayList2.add(new PluginSettingsItem.SingleChoiceItem(EXTENSION_ID, KEY_SVC_MODE, str15, str16, arrayList5, carDspConfigFpPullSpec.fpFetchSvcProfile().getKey(), carDspConfigFpPullSpec.getEnabled(), 50, new Function1() { // from class: com.zcplay.ext.cardsp.CarDspExtensionPlugin$$ExternalSyntheticLambda5
                public final Object invoke(Object obj) {
                    return CarDspExtensionPlugin.contributeSettings$lambda$11(carDspPrefs, this, (String) obj);
                }
            }));
            arrayList2.add(new PluginSettingsItem.ToggleItem(EXTENSION_ID, KEY_SOFT_LIMITER, zFpVerifyChineseLocale ? "防破音保护" : "Distortion Protection", zFpVerifyChineseLocale ? "大音量或大幅拉升低音与均衡器时，自动柔化峰值防止失真破音" : "Soft peak protection prevents harsh distortion on heavy EQ boosts", carDspConfigFpPullSpec.fpFetchSoftLimiterEnabled(), carDspConfigFpPullSpec.getEnabled(), 90, new Function1() { // from class: com.zcplay.ext.cardsp.CarDspExtensionPlugin$$ExternalSyntheticLambda6
                public final Object invoke(Object obj) {
                    return CarDspExtensionPlugin.contributeSettings$lambda$12(carDspPrefs, ((Boolean) obj).booleanValue());
                }
            }));
            String str17 = zFpVerifyChineseLocale ? "多声道低频防叠加" : "Multichannel LFE Guard";
            if (zFpVerifyChineseLocale) {
                str7 = "针对 5.1 / 7.1.4 多声道独立分配低频增益，防止与上混或杜比叠加产生浑浊共振；2.0 立体声不受影响。";
            } else {
                str7 = "Balances bass gain per channel in 5.1 / 7.1.4 mixes to avoid muddy resonance with upmix or Dolby. Stereo is unaffected.";
            }
            arrayList2.add(new PluginSettingsItem.ToggleItem(EXTENSION_ID, KEY_LFE_STACK_GUARD, str17, str7, carDspConfigFpPullSpec.fpFetchLfeStackGuardEnabled(), carDspConfigFpPullSpec.getEnabled(), 95, new Function1() { // from class: com.zcplay.ext.cardsp.CarDspExtensionPlugin$$ExternalSyntheticLambda7
                public final Object invoke(Object obj) {
                    return CarDspExtensionPlugin.contributeSettings$lambda$13(carDspPrefs, ((Boolean) obj).booleanValue());
                }
            }));
            return arrayList;
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contributeSettings$lambda$2(CarDspPrefs carDspPrefs, CarDspExtensionPlugin carDspExtensionPlugin, PluginRuntimeHost pluginRuntimeHost, boolean z) {
        carDspPrefs.fpStoreSpec(CarDspConfig.copy$default(carDspPrefs.fpPullSpec(), z, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, false, 0, null, 4194302, null));
        carDspExtensionPlugin.fpReconcileCarVelRelay(PluginRegistry.INSTANCE);
        pluginRuntimeHost.notifySettingsChanged();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contributeSettings$lambda$3(CarDspPrefs carDspPrefs, PluginRuntimeHost pluginRuntimeHost, boolean z) {
        carDspPrefs.fpStoreSpec(CarDspConfig.copy$default(carDspPrefs.fpPullSpec(), false, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, z, 0, null, 3670015, null));
        pluginRuntimeHost.notifySettingsChanged();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contributeSettings$lambda$5(PluginRuntimeHost pluginRuntimeHost, Context context) {
        Intrinsics.checkNotNullParameter(context, "clickContext");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (!(activity != null ? CarDspConsoleController.INSTANCE.showModalDialog$ext_car_dsp_eq(activity, pluginRuntimeHost) : false)) {
            PluginRuntimeHost.launchPluginActivity$default(pluginRuntimeHost, EXTENSION_ID, ROUTE_CONSOLE, (Bundle) null, 4, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contributeSettings$lambda$7(CarDspPrefs carDspPrefs, String str) {
        Intrinsics.checkNotNullParameter(str, "selectedKey");
        carDspPrefs.fpCommitTune(CarDspPreset.INSTANCE.fromKey(str));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contributeSettings$lambda$9(CarDspPrefs carDspPrefs, String str) {
        Intrinsics.checkNotNullParameter(str, "selectedKey");
        carDspPrefs.fpStoreSpec(CarDspConfig.copy$default(carDspPrefs.fpPullSpec(), false, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, ListeningSeatMode.INSTANCE.fromKey(str), 0.0f, 0, 0, null, false, false, false, 0, null, 4141055, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contributeSettings$lambda$11(CarDspPrefs carDspPrefs, CarDspExtensionPlugin carDspExtensionPlugin, String str) {
        Intrinsics.checkNotNullParameter(str, "selectedKey");
        carDspPrefs.fpStoreSpec(CarDspConfig.copy$default(carDspPrefs.fpPullSpec(), false, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, SvcMode.INSTANCE.fromKey(str), false, false, false, 0, null, 4128767, null));
        carDspExtensionPlugin.fpReconcileCarVelRelay(PluginRegistry.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contributeSettings$lambda$12(CarDspPrefs carDspPrefs, boolean z) {
        carDspPrefs.fpStoreSpec(CarDspConfig.copy$default(carDspPrefs.fpPullSpec(), false, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, z, false, false, 0, null, 4063231, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contributeSettings$lambda$13(CarDspPrefs carDspPrefs, boolean z) {
        carDspPrefs.fpStoreSpec(CarDspConfig.copy$default(carDspPrefs.fpPullSpec(), false, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, z, false, 0, null, 3932159, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0063 A[Catch: all -> 0x00d0, TRY_LEAVE, TryCatch #0 {, blocks: (B:16:0x002c, B:18:0x0031, B:23:0x0054, B:26:0x005b, B:22:0x004a, B:27:0x005f, B:29:0x0063, B:34:0x0084, B:37:0x008f, B:43:0x00b0, B:47:0x00b8, B:42:0x00a6, B:33:0x007a, B:48:0x00bc, B:51:0x00c0, B:39:0x0097, B:30:0x0067, B:19:0x0036), top: B:57:0x0026, inners: #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final void fpReconcileCarVelRelay(PluginRegistry pluginRegistry) {
        Context applicationContext;
        Object obj;
        Object obj2;
        Object obj3;
        PluginRuntimeHost pluginRuntimeHost = this.runtimeHost;
        if (pluginRuntimeHost == null) {
            return;
        }
        CarDspConfig config = CarDspLiveState.INSTANCE.getConfig();
        boolean z = config.getEnabled() && config.fpFetchSvcProfile() != SvcMode.OFF;
        VehicleTelemetryController vehicleTelemetryControllerVehicleTelemetry = pluginRegistry.vehicleTelemetry();
        synchronized (this.telemetryLock) {
            if (!z || vehicleTelemetryControllerVehicleTelemetry == null) {
                fpDropCarVelRelayLocked();
                CarDspLiveState.INSTANCE.fpAssignLiveVelKmh(0.0f);
                CarDspLiveState.INSTANCE.fpAssignLiveVelReceived(false);
                return;
            }
            Object obj4 = null;
            if (this.boundTelemetry != vehicleTelemetryControllerVehicleTelemetry) {
                fpDropCarVelRelayLocked();
                this.boundTelemetry = vehicleTelemetryControllerVehicleTelemetry;
                try {
                    Result.Companion companion = Result.Companion;
                    CarDspExtensionPlugin carDspExtensionPlugin = this;
                    obj3 = Result.constructor-impl(vehicleTelemetryControllerVehicleTelemetry.observeSpeed(new Function1() { // from class: com.zcplay.ext.cardsp.CarDspExtensionPlugin$$ExternalSyntheticLambda9
                        public final Object invoke(Object obj5) {
                            return CarDspExtensionPlugin.syncVehicleSpeedBridge$lambda$19$lambda$16$lambda$15(((Float) obj5).floatValue());
                        }
                    }));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj3 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj3)) {
                    obj3 = null;
                }
                this.speedUnsubscribe = (Function0) obj3;
                if (this.speedAcquireHandle == null) {
                    applicationContext = pluginRuntimeHost.getApplicationContext();
                    try {
                        Result.Companion companion3 = Result.Companion;
                        CarDspExtensionPlugin carDspExtensionPlugin2 = this;
                        obj = Result.constructor-impl(Boolean.valueOf(vehicleTelemetryControllerVehicleTelemetry.isVehicleServicePresent(applicationContext)));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = false;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        try {
                            Result.Companion companion5 = Result.Companion;
                            CarDspExtensionPlugin carDspExtensionPlugin3 = this;
                            obj2 = Result.constructor-impl(vehicleTelemetryControllerVehicleTelemetry.acquire(applicationContext, true));
                        } catch (Throwable th3) {
                            Result.Companion companion6 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
                        }
                        if (Result.isFailure-impl(obj2)) {
                            obj4 = obj2;
                        }
                        this.speedAcquireHandle = (AutoCloseable) obj4;
                    }
                }
                Unit unit = Unit.INSTANCE;
                return;
            }
            if (this.speedAcquireHandle == null) {
                applicationContext = pluginRuntimeHost.getApplicationContext();
                Result.Companion companion7 = Result.Companion;
                CarDspExtensionPlugin carDspExtensionPlugin4 = this;
                obj = Result.constructor-impl(Boolean.valueOf(vehicleTelemetryControllerVehicleTelemetry.isVehicleServicePresent(applicationContext)));
                if (Result.isFailure-impl(obj)) {
                    obj = false;
                }
                if (((Boolean) obj).booleanValue()) {
                    Result.Companion companion8 = Result.Companion;
                    CarDspExtensionPlugin carDspExtensionPlugin5 = this;
                    obj2 = Result.constructor-impl(vehicleTelemetryControllerVehicleTelemetry.acquire(applicationContext, true));
                    if (Result.isFailure-impl(obj2)) {
                        obj4 = obj2;
                    }
                    this.speedAcquireHandle = (AutoCloseable) obj4;
                }
            }
            Unit unit2 = Unit.INSTANCE;
            return;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit syncVehicleSpeedBridge$lambda$19$lambda$16$lambda$15(float f) {
        Float fValueOf = Float.valueOf(f * 3.6f);
        if (Math.abs(fValueOf.floatValue()) > Float.MAX_VALUE) {
            fValueOf = null;
        }
        CarDspLiveState.INSTANCE.fpAssignLiveVelKmh(fValueOf != null ? RangesKt.coerceIn(fValueOf.floatValue(), 0.0f, 320.0f) : 0.0f);
        CarDspLiveState.INSTANCE.fpAssignLiveVelReceived(true);
        return Unit.INSTANCE;
    }

    private final void fpDropCarVelRelay() {
        synchronized (this.telemetryLock) {
            fpDropCarVelRelayLocked();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void fpDropCarVelRelayLocked() {
        Unit unit;
        Unit unit2;
        try {
            Result.Companion companion = Result.Companion;
            CarDspExtensionPlugin carDspExtensionPlugin = this;
            Function0<Unit> function0 = this.speedUnsubscribe;
            if (function0 != null) {
                function0.invoke();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.constructor-impl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.speedUnsubscribe = null;
        try {
            Result.Companion companion3 = Result.Companion;
            CarDspExtensionPlugin carDspExtensionPlugin2 = this;
            AutoCloseable autoCloseable = this.speedAcquireHandle;
            if (autoCloseable != null) {
                autoCloseable.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        this.speedAcquireHandle = null;
        this.boundTelemetry = null;
        CarDspLiveState.INSTANCE.fpAssignLiveVelReceived(false);
    }

    private final boolean fpVerifyChineseLocale(Context context) {
        Object obj;
        Locale locale;
        Resources resources;
        Configuration configuration;
        LocaleList locales;
        try {
            Result.Companion companion = Result.Companion;
            CarDspExtensionPlugin carDspExtensionPlugin = this;
            if (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null || (locales = configuration.getLocales()) == null || (locale = locales.get(0)) == null) {
                locale = Locale.getDefault();
            }
            obj = Result.constructor-impl(Boolean.valueOf(StringsKt.equals(locale.getLanguage(), "zh", true)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Boolean boolValueOf = Boolean.valueOf(StringsKt.equals(Locale.getDefault().getLanguage(), "zh", true));
        if (Result.isFailure-impl(obj)) {
            obj = boolValueOf;
        }
        return ((Boolean) obj).booleanValue();
    }
}
