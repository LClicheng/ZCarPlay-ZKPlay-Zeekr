package com.zcplay.ext.performance;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Toast;
import com.zcplay.plugin.sdk.BackgroundTaskHook;
import com.zcplay.plugin.sdk.CarPlayOverlayHandle;
import com.zcplay.plugin.sdk.PluginMeta;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.plugin.sdk.PluginSettingsAnchor;
import com.zcplay.plugin.sdk.PluginSettingsContributor;
import com.zcplay.plugin.sdk.PluginSettingsItem;
import com.zcplay.plugin.sdk.UiContainerHook;
import com.zcplay.plugin.sdk.ZkExtensionPlugin;
import com.zcplay.shell.api.ActivityDelegate;
import com.zcplay.shell.api.ServiceDelegate;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PerformancePlugin.kt */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u001a\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020)H\u0016J\b\u00100\u001a\u00020\u0014H\u0002J\u0018\u00101\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"2\u0006\u00102\u001a\u000203H\u0002J\u001a\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020\b2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u00107\u001a\u00020\u0014H\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/zcplay/ext/performance/PerformancePlugin;", "Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;", "Lcom/zcplay/plugin/sdk/PluginSettingsContributor;", "Lcom/zcplay/plugin/sdk/UiContainerHook;", "Lcom/zcplay/plugin/sdk/BackgroundTaskHook;", "<init>", "()V", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "meta", "Lcom/zcplay/plugin/sdk/PluginMeta;", "getMeta", "()Lcom/zcplay/plugin/sdk/PluginMeta;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "current", "Lcom/zcplay/ext/performance/Screen;", "onPluginAttach", "", "registry", "Lcom/zcplay/plugin/sdk/PluginRegistry;", "contributeSettings", "", "Lcom/zcplay/plugin/sdk/PluginSettingsItem;", "anchor", "Lcom/zcplay/plugin/sdk/PluginSettingsAnchor;", "context", "Landroid/content/Context;", "openPerformance", "createCarPlayOverlay", "Lcom/zcplay/plugin/sdk/CarPlayOverlayHandle;", "activity", "Landroid/app/Activity;", "darkMode", "", "createServiceDelegate", "Lcom/zcplay/shell/api/ServiceDelegate;", "action", "service", "Landroid/app/Service;", "preview", "Lcom/zcplay/ext/performance/Instrument;", "ui", "Landroid/os/Handler;", "endPreview", "Ljava/lang/Runnable;", "stopPreview", "previewDisplay", "id", "", "createActivityDelegate", "Lcom/zcplay/shell/api/ActivityDelegate;", "route", "onPluginDetach", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class PerformancePlugin implements ZkExtensionPlugin, PluginSettingsContributor, UiContainerHook, BackgroundTaskHook {
    private volatile Screen current;
    private PluginRuntimeHost host;
    private Instrument preview;
    private final String extensionId = SamplingKt.PERFORMANCE;
    private final PluginMeta meta = new PluginMeta(SamplingKt.PERFORMANCE, "ext-performance", "性能测试", "1.1.2", 10102, "加速、定距、制动、赛道A→B、战报长图与模拟声浪。");
    private final Handler ui = new Handler(Looper.getMainLooper());
    private final Runnable endPreview = new Runnable() { // from class: com.zcplay.ext.performance.PerformancePlugin$$ExternalSyntheticLambda8
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.stopPreview();
        }
    };

    public View createHomeCard(Context context, boolean z) {
        return super.createHomeCard(context, z);
    }

    public String getExtensionId() {
        return this.extensionId;
    }

    public PluginMeta getMeta() {
        return this.meta;
    }

    public void onPluginAttach(PluginRuntimeHost host, PluginRegistry registry) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.host = host;
        registry.registerSettingsContributor(this);
        registry.registerUiHook(this);
        registry.registerBackgroundHook(this);
        PerformanceRuntime.INSTANCE.attach(host);
    }

    public List<PluginSettingsItem> contributeSettings(PluginSettingsAnchor anchor, final Context context) {
        String strFpAxleHint;
        String str;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        if (anchor != PluginSettingsAnchor.VEHICLE_TELEMETRY) {
            return CollectionsKt.emptyList();
        }
        boolean zFpOpPerformanceChinese = PerformanceLanguageKt.fpOpPerformanceChinese(context);
        boolean z = !zFpOpPerformanceChinese;
        String str2 = !zFpOpPerformanceChinese ? "ZCarPlay Performance" : "性能测试";
        if (SamplingKt.fpOpWheels() == null) {
            strFpAxleHint = SamplingKt.fpAxleHint(z);
        } else if (!zFpOpPerformanceChinese) {
            strFpAxleHint = "Closed courses only. Powered by built-in vehicle telemetry.";
        } else {
            strFpAxleHint = "加速、定距、制动、赛道圈速与模拟声浪。仅限封闭场地，需开启车况与轮速插件。";
        }
        PluginSettingsItem actionItem = new PluginSettingsItem.ActionItem(SamplingKt.PERFORMANCE, "open_performance", str2, strFpAxleHint, (String) null, false, 0, new PerformancePlugin$contributeSettings$open$1(this), 112, (DefaultConstructorMarker) null);
        if (context == null) {
            return CollectionsKt.listOf(actionItem);
        }
        String str3 = !zFpOpPerformanceChinese ? "Performance in CarPlay" : "CarPlay 性能测试浮标";
        if (!zFpOpPerformanceChinese) {
            str = "Open Performance from the CarPlay dock (long-press to drag).";
        } else {
            str = "点击 CarPlay 侧栏或底栏的「性能」浮标打开测试（长按浮标可自由拖动位置）。";
        }
        return CollectionsKt.listOf(new PluginSettingsItem[]{InstrumentKt.fpPanelPref(context, z, new Function1() { // from class: com.zcplay.ext.performance.PerformancePlugin$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return PerformancePlugin.contributeSettings$lambda$1(context, this, ((Integer) obj).intValue());
            }
        }), InstrumentKt.fpDashFitPref(context, z, new Function1() { // from class: com.zcplay.ext.performance.PerformancePlugin$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return PerformancePlugin.contributeSettings$lambda$2(this.f$0, (String) obj);
            }
        }), new PluginSettingsItem.ToggleItem(SamplingKt.PERFORMANCE, "performance_dock", str3, str, PerformancePrefs.INSTANCE.fpPullTrayEnabled(context), false, 95, new Function1() { // from class: com.zcplay.ext.performance.PerformancePlugin$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return PerformancePlugin.contributeSettings$lambda$0(context, ((Boolean) obj).booleanValue());
            }
        }, 32, (DefaultConstructorMarker) null), actionItem});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contributeSettings$lambda$0(Context context, boolean z) {
        PerformancePrefs.INSTANCE.fpStoreTrayEnabled(context, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contributeSettings$lambda$1(Context context, PerformancePlugin performancePlugin, int i) {
        if (context instanceof Activity) {
            performancePlugin.fpPreviewPanel((Activity) context, i);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contributeSettings$lambda$2(PerformancePlugin performancePlugin, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        Screen screen = performancePlugin.current;
        if (screen != null) {
            screen.fpSyncDashFitGrid();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openPerformance(Context context) {
        PluginRuntimeHost pluginRuntimeHost;
        boolean zFpOpPerformanceChinese = PerformanceLanguageKt.fpOpPerformanceChinese(context);
        boolean z = !zFpOpPerformanceChinese;
        stopPreview();
        PluginRuntimeHost pluginRuntimeHost2 = null;
        if (SamplingKt.fpOpWheels() == null) {
            Toast.makeText(context, SamplingKt.fpAxleHint(z), 1).show();
            PluginRuntimeHost pluginRuntimeHost3 = this.host;
            if (pluginRuntimeHost3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
            } else {
                pluginRuntimeHost2 = pluginRuntimeHost3;
            }
            pluginRuntimeHost2.openExtensionStore(SamplingKt.WHEELS);
            return;
        }
        PluginRuntimeHost pluginRuntimeHost4 = this.host;
        if (pluginRuntimeHost4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
            pluginRuntimeHost = null;
        } else {
            pluginRuntimeHost = pluginRuntimeHost4;
        }
        if (PluginRuntimeHost.launchPluginActivity$default(pluginRuntimeHost, SamplingKt.PERFORMANCE, "track", (Bundle) null, 4, (Object) null)) {
            return;
        }
        Toast.makeText(context, !zFpOpPerformanceChinese ? "Unable to open Performance" : "性能测试页面启动失败", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createCarPlayOverlay$lambda$3(PerformancePlugin performancePlugin, Activity activity) {
        performancePlugin.openPerformance(activity);
        return Unit.INSTANCE;
    }

    public CarPlayOverlayHandle createCarPlayOverlay(final Activity activity, boolean darkMode) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        PluginRuntimeHost pluginRuntimeHost = this.host;
        if (pluginRuntimeHost == null) {
            pluginRuntimeHost = null;
        } else if (pluginRuntimeHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
            pluginRuntimeHost = null;
        }
        return new PerformanceDock(activity, darkMode, pluginRuntimeHost, new Function0() { // from class: com.zcplay.ext.performance.PerformancePlugin$$ExternalSyntheticLambda9
            public final Object invoke() {
                return PerformancePlugin.createCarPlayOverlay$lambda$3(this.f$0, activity);
            }
        });
    }

    public ServiceDelegate createServiceDelegate(String action, Service service) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(service, "service");
        if (Intrinsics.areEqual(action, PerformanceRuntime.ACTION_KEEP_ALIVE)) {
            return PerformanceRuntime.INSTANCE.createServiceDelegate(service);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopPreview() {
        this.ui.removeCallbacks(this.endPreview);
        Instrument instrument = this.preview;
        this.preview = null;
        if (instrument != null) {
            instrument.stop();
        }
    }

    private final void fpPreviewPanel(Activity activity, final int i) {
        stopPreview();
        if (i <= 0 || activity.isFinishing() || activity.isDestroyed() || this.current != null || SamplingKt.fpOpWheels() == null) {
            return;
        }
        Instrument instrument = new Instrument(activity, null, new Function1() { // from class: com.zcplay.ext.performance.PerformancePlugin$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return PerformancePlugin.previewDisplay$lambda$5(i, (Context) obj);
            }
        }, new Function0() { // from class: com.zcplay.ext.performance.PerformancePlugin$$ExternalSyntheticLambda6
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function1() { // from class: com.zcplay.ext.performance.PerformancePlugin$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return PerformancePlugin.previewDisplay$lambda$7(((Boolean) obj).booleanValue());
            }
        });
        this.preview = instrument;
        instrument.start(i);
        this.ui.postDelayed(this.endPreview, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View previewDisplay$lambda$5(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        return InstrumentReadoutKt.fpOpDashboardArea(context, new InstrumentReadout(context, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit previewDisplay$lambda$7(boolean z) {
        return Unit.INSTANCE;
    }

    public ActivityDelegate createActivityDelegate(String route, final Activity activity) {
        Instrument instrument;
        ActivityDelegate activityDelegateDelegate;
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(activity, "activity");
        PluginRuntimeHost pluginRuntimeHost = null;
        if (StringsKt.startsWith$default(route, InstrumentKt.DASH_ROUTE, false, 2, (Object) null)) {
            Screen screen = this.current;
            return (screen == null || (instrument = screen.getInstrument()) == null || (activityDelegateDelegate = instrument.delegate(route, activity)) == null) ? new ActivityDelegate() { // from class: com.zcplay.ext.performance.PerformancePlugin.createActivityDelegate.1
                public void onActivityResult(int i, int i2, Intent intent) {
                    super.onActivityResult(i, i2, intent);
                }

                public boolean onBackPressed() {
                    return super.onBackPressed();
                }

                public void onConfigurationChanged(Configuration configuration) {
                    super.onConfigurationChanged(configuration);
                }

                public void onDestroy() {
                    super.onDestroy();
                }

                public boolean onKeyDown(int i, KeyEvent keyEvent) {
                    return super.onKeyDown(i, keyEvent);
                }

                public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
                    super.onMultiWindowModeChanged(z, configuration);
                }

                public void onNewIntent(Intent intent) {
                    super.onNewIntent(intent);
                }

                public void onPause() {
                    super.onPause();
                }

                public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
                    super.onPictureInPictureModeChanged(z, configuration);
                }

                public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
                    super.onRequestPermissionsResult(i, strArr, iArr);
                }

                public void onResume() {
                    super.onResume();
                }

                public void onStart() {
                    super.onStart();
                }

                public void onStop() {
                    super.onStop();
                }

                public void onWindowFocusChanged(boolean z) {
                    super.onWindowFocusChanged(z);
                }

                public void onCreate(Bundle savedInstanceState) {
                    activity.finish();
                }
            } : activityDelegateDelegate;
        }
        if (!Intrinsics.areEqual(route, "track")) {
            return null;
        }
        stopPreview();
        Screen screen2 = this.current;
        if (screen2 != null) {
            screen2.fpUnmountForReplacement();
        }
        PluginRuntimeHost pluginRuntimeHost2 = this.host;
        if (pluginRuntimeHost2 != null) {
            if (pluginRuntimeHost2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
            } else {
                pluginRuntimeHost = pluginRuntimeHost2;
            }
        }
        Screen screen3 = new Screen(activity, pluginRuntimeHost, new Function1() { // from class: com.zcplay.ext.performance.PerformancePlugin$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return PerformancePlugin.createActivityDelegate$lambda$8(this.f$0, (Screen) obj);
            }
        });
        this.current = screen3;
        return screen3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createActivityDelegate$lambda$8(PerformancePlugin performancePlugin, Screen screen) {
        Intrinsics.checkNotNullParameter(screen, "it");
        if (performancePlugin.current == screen) {
            performancePlugin.current = null;
        }
        return Unit.INSTANCE;
    }

    public void onPluginDetach() {
        final Screen screen = this.current;
        this.current = null;
        this.ui.post(new Runnable() { // from class: com.zcplay.ext.performance.PerformancePlugin$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PerformancePlugin.onPluginDetach$lambda$10(this.f$0, screen);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPluginDetach$lambda$10(PerformancePlugin performancePlugin, Screen screen) {
        performancePlugin.stopPreview();
        PerformanceRuntime.INSTANCE.detach();
        if (screen != null) {
            screen.finish();
        }
    }
}
