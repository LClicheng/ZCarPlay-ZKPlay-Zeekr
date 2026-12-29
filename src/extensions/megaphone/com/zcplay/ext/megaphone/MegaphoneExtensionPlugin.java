package com.zcplay.ext.megaphone;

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
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MegaphoneExtensionPlugin.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 /2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001/B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0012H\u0016J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020!H\u0002J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010#\u001a\u00020\u001dH\u0002J\"\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0016J\u001a\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020.H\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneExtensionPlugin;", "Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;", "Lcom/zcplay/plugin/sdk/PluginSettingsContributor;", "Lcom/zcplay/plugin/sdk/VideoDisplayHook;", "Lcom/zcplay/plugin/sdk/BackgroundTaskHook;", "<init>", "()V", "meta", "Lcom/zcplay/plugin/sdk/PluginMeta;", "getMeta", "()Lcom/zcplay/plugin/sdk/PluginMeta;", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "runtimeHost", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "onPluginAttach", "", "host", "registry", "Lcom/zcplay/plugin/sdk/PluginRegistry;", "onPluginDetach", "contributeSettings", "", "Lcom/zcplay/plugin/sdk/PluginSettingsItem;", "anchor", "Lcom/zcplay/plugin/sdk/PluginSettingsAnchor;", "context", "Landroid/content/Context;", "logPluginError", "stage", "err", "", "buildSettingsItems", "ctx", "createSecondaryOverlayView", "Landroid/view/View;", "displayId", "", "darkMode", "", "createServiceDelegate", "Lcom/zcplay/shell/api/ServiceDelegate;", "action", "service", "Landroid/app/Service;", "Companion", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphoneExtensionPlugin implements ZkExtensionPlugin, PluginSettingsContributor, VideoDisplayHook, BackgroundTaskHook {
    public static final int CARPLAY_HOST_OVERLAY_DISPLAY_ID = -1001;
    public static final String EXTENSION_ID = "megaphone";
    public static final String MODULE_ID = "ext-megaphone";
    public static final int VERSION_CODE = 10003;
    public static final String VERSION_NAME = "1.0.3";
    private volatile PluginRuntimeHost runtimeHost;
    private final PluginMeta meta = new PluginMeta("megaphone", "ext-megaphone", "车外喊话", "1.0.3", 10003, "通过车厢麦克风实时向车外扬声器喊话，提供 CarPlay 喇叭浮标与紧凑控制弹层，支持车外音量实时调节，无车速限制");
    private final String extensionId = "megaphone";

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
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.runtimeHost = host;
        try {
            Result.Companion companion = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin = this;
            registry.registerSettingsContributor(this);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            fpTraceModFault("registerSettingsContributor", th2);
        }
        try {
            Result.Companion companion3 = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin2 = this;
            registry.registerVideoHook(this);
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            fpTraceModFault("registerVideoHook", th4);
        }
        try {
            Result.Companion companion5 = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin3 = this;
            registry.registerBackgroundHook(this);
            obj3 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th5) {
            Result.Companion companion6 = Result.Companion;
            obj3 = Result.constructor-impl(ResultKt.createFailure(th5));
        }
        Throwable th6 = Result.exceptionOrNull-impl(obj3);
        if (th6 != null) {
            fpTraceModFault("registerBackgroundHook", th6);
        }
        try {
            Result.Companion companion7 = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin4 = this;
            MegaphoneRuntime.INSTANCE.attach(host);
            obj4 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th7) {
            Result.Companion companion8 = Result.Companion;
            obj4 = Result.constructor-impl(ResultKt.createFailure(th7));
        }
        Throwable th8 = Result.exceptionOrNull-impl(obj4);
        if (th8 != null) {
            fpTraceModFault("MegaphoneRuntime.attach", th8);
        }
    }

    public void onPluginDetach() {
        try {
            Result.Companion companion = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin = this;
            MegaphoneRuntime.INSTANCE.detach();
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
        if (context == null) {
            PluginRuntimeHost pluginRuntimeHost = this.runtimeHost;
            context = pluginRuntimeHost != null ? pluginRuntimeHost.getApplicationContext() : null;
            if (context == null) {
                return CollectionsKt.emptyList();
            }
        }
        try {
            Result.Companion companion = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin = this;
            objEmptyList = Result.constructor-impl(buildSettingsItems(context));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objEmptyList = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(objEmptyList);
        if (th2 != null) {
            fpTraceModFault("contributeSettings", th2);
            objEmptyList = CollectionsKt.emptyList();
        }
        return (List) objEmptyList;
    }

    private final void fpTraceModFault(String str, Throwable th) {
        String str2;
        Unit unit;
        Throwable cause = th.getCause();
        Unit unit2 = null;
        if (cause != null) {
            str2 = " cause=" + cause.getClass().getSimpleName() + ": " + cause.getMessage();
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str + " failed: " + th.getClass().getSimpleName() + ": " + th.getMessage() + str2;
        try {
            Result.Companion companion = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin = this;
            PluginRuntimeHost pluginRuntimeHost = this.runtimeHost;
            if (pluginRuntimeHost != null) {
                pluginRuntimeHost.log("ZCarPlay-Megaphone", str3);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin2 = this;
            Function2 diagnosticLogSink = PluginRegistry.INSTANCE.getDiagnosticLogSink();
            if (diagnosticLogSink != null) {
                diagnosticLogSink.invoke("ZCarPlay-Megaphone", str3);
                unit2 = Unit.INSTANCE;
            }
            Result.constructor-impl(unit2);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
    }

    private final List<PluginSettingsItem> buildSettingsItems(final Context ctx) {
        Object objValueOf;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        String str;
        String str2;
        String str3;
        String str4;
        try {
            Result.Companion companion = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin = this;
            objValueOf = Result.constructor-impl(Boolean.valueOf(MegaphonePrefsKt.fpHornChinese(ctx)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objValueOf) != null) {
            objValueOf = Boolean.valueOf(StringsKt.equals(Locale.getDefault().getLanguage(), "zh", true));
        }
        final boolean zBooleanValue = ((Boolean) objValueOf).booleanValue();
        try {
            Result.Companion companion3 = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin2 = this;
            obj = Result.constructor-impl(Boolean.valueOf(MegaphonePrefs.INSTANCE.loadEnabled(ctx)));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
        try {
            Result.Companion companion5 = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin3 = this;
            obj2 = Result.constructor-impl(Boolean.valueOf(MegaphonePrefs.INSTANCE.fpPullFloatCtrlEnabled(ctx)));
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = true;
        }
        boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
        try {
            Result.Companion companion7 = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin4 = this;
            obj3 = Result.constructor-impl(Integer.valueOf(MegaphonePrefs.INSTANCE.fpPullGain(ctx)));
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.Companion;
            obj3 = Result.constructor-impl(ResultKt.createFailure(th4));
        }
        if (Result.isFailure-impl(obj3)) {
            obj3 = 100;
        }
        int iIntValue = ((Number) obj3).intValue();
        try {
            Result.Companion companion9 = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin5 = this;
            obj4 = Result.constructor-impl(Integer.valueOf(MegaphonePrefs.INSTANCE.fpPullBoost(ctx)));
        } catch (Throwable th5) {
            Result.Companion companion10 = Result.Companion;
            obj4 = Result.constructor-impl(ResultKt.createFailure(th5));
        }
        if (Result.isFailure-impl(obj4)) {
            obj4 = 1;
        }
        int iIntValue2 = ((Number) obj4).intValue();
        try {
            Result.Companion companion11 = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin6 = this;
            obj5 = Result.constructor-impl(Boolean.valueOf(MegaphoneRuntime.INSTANCE.fpHoldsCaptureSoundGrant(ctx)));
        } catch (Throwable th6) {
            Result.Companion companion12 = Result.Companion;
            obj5 = Result.constructor-impl(ResultKt.createFailure(th6));
        }
        if (Result.isFailure-impl(obj5)) {
            obj5 = false;
        }
        boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
        try {
            Result.Companion companion13 = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin7 = this;
            obj6 = Result.constructor-impl(Boolean.valueOf(MegaphoneRuntime.INSTANCE.isActive()));
        } catch (Throwable th7) {
            Result.Companion companion14 = Result.Companion;
            obj6 = Result.constructor-impl(ResultKt.createFailure(th7));
        }
        if (Result.isFailure-impl(obj6)) {
            obj6 = false;
        }
        boolean zBooleanValue5 = ((Boolean) obj6).booleanValue();
        try {
            Result.Companion companion15 = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin8 = this;
            obj7 = Result.constructor-impl(Boolean.valueOf((MegaphonePrefs.INSTANCE.loadCustomPosition(ctx) == null && MegaphonePrefs.INSTANCE.fpPullPopupPos(ctx) == null) ? false : true));
        } catch (Throwable th8) {
            Result.Companion companion16 = Result.Companion;
            obj7 = Result.constructor-impl(ResultKt.createFailure(th8));
        }
        if (Result.isFailure-impl(obj7)) {
            obj7 = false;
        }
        boolean zBooleanValue6 = ((Boolean) obj7).booleanValue();
        try {
            Result.Companion companion17 = Result.Companion;
            MegaphoneExtensionPlugin megaphoneExtensionPlugin9 = this;
            obj8 = Result.constructor-impl(MegaphoneSpeakerDialog.INSTANCE.fpShapePill(ctx, zBooleanValue));
        } catch (Throwable th9) {
            Result.Companion companion18 = Result.Companion;
            obj8 = Result.constructor-impl(ResultKt.createFailure(th9));
        }
        if (Result.isFailure-impl(obj8)) {
            obj8 = MegaphonePrefsKt.DEFAULT_OUTER_BUS_ADDRESS;
        }
        String str5 = (String) obj8;
        PluginChoiceOption[] pluginChoiceOptionArr = new PluginChoiceOption[3];
        pluginChoiceOptionArr[0] = new PluginChoiceOption("1", zBooleanValue ? "标准" : "Normal", (String) null, 4, (DefaultConstructorMarker) null);
        pluginChoiceOptionArr[1] = new PluginChoiceOption("2", zBooleanValue ? "增强" : "High", (String) null, 4, (DefaultConstructorMarker) null);
        pluginChoiceOptionArr[2] = new PluginChoiceOption("3", zBooleanValue ? "极强" : "Max", (String) null, 4, (DefaultConstructorMarker) null);
        List listListOf = CollectionsKt.listOf(pluginChoiceOptionArr);
        if (!zBooleanValue4) {
            str = zBooleanValue ? "需授予麦克风权限；开启后不限车速，随时可通过车外扬声器实时喊话。" : "Microphone permission required; speak through the exterior speaker at any speed.";
        } else if (zBooleanValue2 && zBooleanValue3) {
            str = zBooleanValue ? "已启用：进入 CarPlay 后将显示喇叭浮标，点击打开紧凑喊话弹层，不限车速随时可说。" : "Enabled: megaphone button is active in CarPlay with no speed restriction.";
        } else if (zBooleanValue2) {
            str = zBooleanValue ? "已开启车外喊话（喇叭浮标未启用，可在下方开启浮标或直接测试喊话）。" : "Enabled (CarPlay button is off; enable it below or test here).";
        } else {
            str = zBooleanValue ? "通过车厢麦克风向车外扬声器实时喊话，不限车速，不影响 CarPlay 音频与通话。" : "Speak outside using the cabin mic at any speed without interrupting CarPlay audio.";
        }
        String str6 = str;
        PluginSettingsItem[] pluginSettingsItemArr = new PluginSettingsItem[6];
        pluginSettingsItemArr[0] = new PluginSettingsItem.ToggleItem("megaphone", "megaphone_enabled", zBooleanValue ? "开启车外喊话" : "Exterior Megaphone", str6, zBooleanValue2, false, 10, new Function1() { // from class: com.zcplay.ext.megaphone.MegaphoneExtensionPlugin$$ExternalSyntheticLambda0
            public final Object invoke(Object obj9) {
                return MegaphoneExtensionPlugin.buildSettingsItems$lambda$24(ctx, ((Boolean) obj9).booleanValue());
            }
        }, 32, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[1] = new PluginSettingsItem.ToggleItem("megaphone", "megaphone_floating_button", zBooleanValue ? "CarPlay 喇叭浮标" : "CarPlay Megaphone Button", zBooleanValue ? "与上方总开关同时开启时，在 CarPlay 界面显示喇叭浮标；点击展开紧凑喊话弹层，长按可自由拖动位置。" : "Shows the megaphone button in CarPlay when enabled above; tap to open the compact control panel, long-press to drag.", zBooleanValue3, false, 20, new Function1() { // from class: com.zcplay.ext.megaphone.MegaphoneExtensionPlugin$$ExternalSyntheticLambda1
            public final Object invoke(Object obj9) {
                return MegaphoneExtensionPlugin.buildSettingsItems$lambda$25(ctx, ((Boolean) obj9).booleanValue());
            }
        }, 32, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[2] = new PluginSettingsItem.SliderItem("megaphone", "megaphone_volume", zBooleanValue ? "车外喊话音量" : "Exterior Volume", zBooleanValue ? "调节车外扬声器输出音量，与 CarPlay 喊话弹层滑块实时同步。" : "Adjusts outside speaker output volume, synced live with the CarPlay pop-up slider.", 0, 100, iIntValue, "%", false, 30, new Function1() { // from class: com.zcplay.ext.megaphone.MegaphoneExtensionPlugin$$ExternalSyntheticLambda2
            public final Object invoke(Object obj9) {
                return MegaphoneExtensionPlugin.buildSettingsItems$lambda$26(ctx, ((Integer) obj9).intValue());
            }
        }, 256, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[3] = new PluginSettingsItem.SingleChoiceItem("megaphone", "megaphone_boost", zBooleanValue ? "麦克风拾音增益" : "Microphone Boost", zBooleanValue ? "声音偏轻时可适当调高；若出现环境回声建议保持「标准」。" : "Increase if speech sounds quiet; keep Normal to minimize acoustic feedback.", listListOf, String.valueOf(iIntValue2), false, 40, new Function1() { // from class: com.zcplay.ext.megaphone.MegaphoneExtensionPlugin$$ExternalSyntheticLambda3
            public final Object invoke(Object obj9) {
                return MegaphoneExtensionPlugin.buildSettingsItems$lambda$27(ctx, (String) obj9);
            }
        }, 64, (DefaultConstructorMarker) null);
        pluginSettingsItemArr[4] = new PluginSettingsItem.ActionItem("megaphone", "megaphone_speakers", zBooleanValue ? "车外扬声器通道" : "Outside Speaker Bus", zBooleanValue ? "默认绑定 BUS12_OUTER_NOTIFY 车外通道，支持查看与自定义输出总线。" : "Uses BUS12_OUTER_NOTIFY by default; inspect or customize output buses.", str5, false, 50, new Function1() { // from class: com.zcplay.ext.megaphone.MegaphoneExtensionPlugin$$ExternalSyntheticLambda4
            public final Object invoke(Object obj9) {
                return MegaphoneExtensionPlugin.buildSettingsItems$lambda$29((Context) obj9);
            }
        }, 32, (DefaultConstructorMarker) null);
        if (zBooleanValue5) {
            str2 = zBooleanValue ? "正在车外喊话" : "Exterior Megaphone Live";
        } else {
            str2 = zBooleanValue ? "测试车外喊话" : "Test Exterior Megaphone";
        }
        String str7 = str2;
        if (zBooleanValue5) {
            str3 = zBooleanValue ? "当前正在通过车外扬声器实时播报，点击右侧按钮立即停止。" : "Broadcasting outside now; tap to stop.";
        } else {
            str3 = zBooleanValue ? "无需进入 CarPlay，点击即可立即试麦并测试车外扬声器音量。" : "Test cabin mic and outside speaker immediately.";
        }
        String str8 = str3;
        if (zBooleanValue5) {
            str4 = zBooleanValue ? "停止喊话" : "Stop";
        } else {
            str4 = zBooleanValue ? "开始说话" : "Speak";
        }
        pluginSettingsItemArr[5] = new PluginSettingsItem.ActionItem("megaphone", "megaphone_quick_toggle", str7, str8, str4, false, 60, new Function1() { // from class: com.zcplay.ext.megaphone.MegaphoneExtensionPlugin$$ExternalSyntheticLambda5
            public final Object invoke(Object obj9) {
                return MegaphoneExtensionPlugin.buildSettingsItems$lambda$30((Context) obj9);
            }
        }, 32, (DefaultConstructorMarker) null);
        List<PluginSettingsItem> listMutableListOf = CollectionsKt.mutableListOf(pluginSettingsItemArr);
        if (zBooleanValue6) {
            listMutableListOf.add(new PluginSettingsItem.ActionItem("megaphone", "megaphone_reset_pos", zBooleanValue ? "重置浮标与弹层位置" : "Reset Button & Panel Position", zBooleanValue ? "恢复喇叭浮标回到 CarPlay 默认 Dock 队列位置。" : "Restore the button to the default CarPlay Dock slot.", zBooleanValue ? "重置" : "Reset", false, 70, new Function1() { // from class: com.zcplay.ext.megaphone.MegaphoneExtensionPlugin$$ExternalSyntheticLambda6
                public final Object invoke(Object obj9) {
                    return MegaphoneExtensionPlugin.buildSettingsItems$lambda$32(this.f$0, zBooleanValue, (Context) obj9);
                }
            }, 32, (DefaultConstructorMarker) null));
        }
        return listMutableListOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$24(Context context, boolean z) {
        if (z && !MegaphoneRuntime.INSTANCE.fpHoldsCaptureSoundGrant(context)) {
            MegaphoneRuntime.INSTANCE.fpReqCaptureSoundGrant(context);
        }
        MegaphonePrefs.INSTANCE.saveEnabled(context, z);
        MegaphoneRuntime.INSTANCE.fpOnSpecChanged(context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$25(Context context, boolean z) {
        MegaphonePrefs.INSTANCE.fpStoreFloatCtrlEnabled(context, z);
        MegaphoneRuntime.INSTANCE.fpOnSpecChanged(context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$26(Context context, int i) {
        MegaphoneRuntime.INSTANCE.setVolume(context, i, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$27(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "raw");
        Integer intOrNull = StringsKt.toIntOrNull(str);
        MegaphoneRuntime.INSTANCE.fpAssignBoost(context, intOrNull != null ? intOrNull.intValue() : 1, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$29(Context context) {
        Intrinsics.checkNotNullParameter(context, "clickCtx");
        final Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return Unit.INSTANCE;
        }
        MegaphoneSpeakerDialog.INSTANCE.show(activity, new Function2() { // from class: com.zcplay.ext.megaphone.MegaphoneExtensionPlugin$$ExternalSyntheticLambda7
            public final Object invoke(Object obj, Object obj2) {
                return MegaphoneExtensionPlugin.buildSettingsItems$lambda$29$lambda$28(activity, (List) obj, ((Boolean) obj2).booleanValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$29$lambda$28(Activity activity, List list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "selected");
        if (z) {
            MegaphonePrefs.INSTANCE.fpStoreSpeakers(activity, list, true);
        } else {
            MegaphonePrefs.INSTANCE.fpRewindSpeakersToBase(activity);
        }
        MegaphoneRuntime.INSTANCE.fpOpOnSpeakersUpdated(activity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$30(Context context) {
        Intrinsics.checkNotNullParameter(context, "clickCtx");
        MegaphoneRuntime.INSTANCE.fpFlipSpeaking(context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSettingsItems$lambda$32(MegaphoneExtensionPlugin megaphoneExtensionPlugin, boolean z, Context context) {
        Intrinsics.checkNotNullParameter(context, "clickCtx");
        MegaphonePrefs.INSTANCE.fpPurgeCustomPos(context);
        MegaphonePrefs.INSTANCE.fpPurgePopupPos(context);
        MegaphoneRuntime.INSTANCE.fpOnSpecChanged(context);
        try {
            Result.Companion companion = Result.Companion;
            Toast.makeText(context, z ? "已重置浮标与弹层位置" : "Button and panel position reset", 0).show();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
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
        return new MegaphoneFloatingOverlayView(activity, pluginRuntimeHost, darkMode);
    }

    public ServiceDelegate createServiceDelegate(String action, Service service) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(service, "service");
        if (Intrinsics.areEqual(action, MegaphoneRuntime.ACTION_KEEP_ALIVE)) {
            return MegaphoneRuntime.INSTANCE.createServiceDelegate(service);
        }
        return null;
    }
}
