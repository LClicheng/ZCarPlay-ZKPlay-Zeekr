package com.zcplay.ext.cast;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import android.view.View;
import com.zcplay.plugin.sdk.BackgroundTaskHook;
import com.zcplay.plugin.sdk.CarPlayOverlayHandle;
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

/* JADX INFO: compiled from: SecondaryCastExtensionPlugin.kt */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 /2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001/B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\"\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u001a\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020\r2\u0006\u0010(\u001a\u00020)H\u0016J\u0018\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020.H\u0016R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/zcplay/ext/cast/SecondaryCastExtensionPlugin;", "Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;", "Lcom/zcplay/plugin/sdk/PluginSettingsContributor;", "Lcom/zcplay/plugin/sdk/VideoDisplayHook;", "Lcom/zcplay/plugin/sdk/UiContainerHook;", "Lcom/zcplay/plugin/sdk/BackgroundTaskHook;", "<init>", "()V", "meta", "Lcom/zcplay/plugin/sdk/PluginMeta;", "getMeta", "()Lcom/zcplay/plugin/sdk/PluginMeta;", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "runtimeHost", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "onPluginAttach", "", "host", "registry", "Lcom/zcplay/plugin/sdk/PluginRegistry;", "onPluginDetach", "contributeSettings", "", "Lcom/zcplay/plugin/sdk/PluginSettingsItem;", "anchor", "Lcom/zcplay/plugin/sdk/PluginSettingsAnchor;", "context", "Landroid/content/Context;", "createSecondaryOverlayView", "Landroid/view/View;", "displayId", "", "darkMode", "", "createActivityDelegate", "Lcom/zcplay/shell/api/ActivityDelegate;", "route", "activity", "Landroid/app/Activity;", "createServiceDelegate", "Lcom/zcplay/shell/api/ServiceDelegate;", "action", "service", "Landroid/app/Service;", "Companion", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SecondaryCastExtensionPlugin implements ZkExtensionPlugin, PluginSettingsContributor, VideoDisplayHook, UiContainerHook, BackgroundTaskHook {
    public static final int CARPLAY_HOST_OVERLAY_DISPLAY_ID = -1001;
    public static final String EXTENSION_ID = "secondary_cast";
    public static final String MODULE_ID = "ext-secondary-cast";
    public static final String SETTING_KEY_OVERLAY = "secondary_cast_overlay_enabled";
    private volatile PluginRuntimeHost runtimeHost;
    private final PluginMeta meta = new PluginMeta(EXTENSION_ID, MODULE_ID, "副屏投屏桌面", "1.0.2", 10002, "提供 CarPlay 圆形 A 透明浮标、副屏选择、媒体与第三方应用投屏、副屏桌面及撤回投屏");
    private final String extensionId = EXTENSION_ID;

    public CarPlayOverlayHandle createCarPlayOverlay(Activity activity, boolean z) {
        return super.createCarPlayOverlay(activity, z);
    }

    public View createHomeCard(Context context, boolean z) {
        return super.createHomeCard(context, z);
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
        SecondaryBoardManager.INSTANCE.attachHost(host);
        registry.registerSettingsContributor(this);
        registry.registerVideoHook(this);
        registry.registerUiHook(this);
        registry.registerBackgroundHook(this);
    }

    public void onPluginDetach() {
        try {
            Result.Companion companion = Result.Companion;
            SecondaryCastExtensionPlugin secondaryCastExtensionPlugin = this;
            SecondaryBoardManager.INSTANCE.fpDismissEvery();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.runtimeHost = null;
    }

    public List<PluginSettingsItem> contributeSettings(PluginSettingsAnchor anchor, Context context) {
        final PluginRuntimeHost pluginRuntimeHost;
        Locale locale;
        String str;
        Resources resources;
        Configuration configuration;
        LocaleList locales;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        if (anchor == PluginSettingsAnchor.DISPLAY_SECONDARY && (pluginRuntimeHost = this.runtimeHost) != null) {
            final CastPrefs castPrefs = new CastPrefs(pluginRuntimeHost.pluginPreferences(EXTENSION_ID));
            if (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null || (locales = configuration.getLocales()) == null || (locale = locales.get(0)) == null) {
                locale = Locale.getDefault();
            }
            boolean zEquals = StringsKt.equals(locale.getLanguage(), "zh", true);
            String str2 = zEquals ? "副屏投屏浮标" : "Secondary-screen cast button";
            if (zEquals) {
                str = "开启后在 CarPlay 界面显示半透明圆形 A 字图标（长按可拖动位置并自动记忆），点击展开透明弹层可选择投放屏幕、打开副屏桌面、投放或撤回媒体与第三方应用。";
            } else {
                str = "Show a translucent circular 'A' button over CarPlay (long-press to drag and save position) to pick a secondary display, open the secondary desktop, and cast or recall media and third-party apps.";
            }
            return CollectionsKt.listOf(new PluginSettingsItem.ToggleItem(EXTENSION_ID, SETTING_KEY_OVERLAY, str2, str, castPrefs.getOverlayEnabled(), false, 50, new Function1() { // from class: com.zcplay.ext.cast.SecondaryCastExtensionPlugin$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return SecondaryCastExtensionPlugin.contributeSettings$lambda$1(castPrefs, pluginRuntimeHost, ((Boolean) obj).booleanValue());
                }
            }, 32, (DefaultConstructorMarker) null));
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contributeSettings$lambda$1(CastPrefs castPrefs, PluginRuntimeHost pluginRuntimeHost, boolean z) {
        castPrefs.setOverlayEnabled(z);
        if (!z) {
            SecondaryBoardManager.INSTANCE.fpDismissEvery();
        }
        pluginRuntimeHost.notifySettingsChanged();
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
        return new SecondaryCastOverlayView(activity, pluginRuntimeHost, darkMode);
    }

    public ActivityDelegate createActivityDelegate(String route, Activity activity) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(activity, "activity");
        PluginRuntimeHost pluginRuntimeHost = this.runtimeHost;
        if (pluginRuntimeHost != null && Intrinsics.areEqual(route, SecondaryBoardManager.ROUTE_BOARD)) {
            return new SecondaryBoardActivityDelegate(activity, pluginRuntimeHost);
        }
        return null;
    }

    public ServiceDelegate createServiceDelegate(String action, Service service) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(service, "service");
        return new SecondaryBoardKeepAliveDelegate(service);
    }
}
