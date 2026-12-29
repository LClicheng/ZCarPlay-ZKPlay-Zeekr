package com.zcplay.ext.performance;

import android.app.Activity;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Display;
import com.zcplay.plugin.sdk.PluginChoiceOption;
import com.zcplay.plugin.sdk.PluginSettingsItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Instrument.kt */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0002\u001a\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0002\u001a\f\u0010\n\u001a\u00020\u0001*\u00020\u0007H\u0002\u001a.\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010H\u0000\u001a.\u0010\u0012\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00110\u0010H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"DASH_ROUTE", "", "screenId", "", "Landroid/app/Activity;", "displays", "", "Landroid/view/Display;", "context", "Landroid/content/Context;", "label", "displaySetting", "Lcom/zcplay/plugin/sdk/PluginSettingsItem$SingleChoiceItem;", "en", "", "changed", "Lkotlin/Function1;", "", "clusterFitSetting", "ext-performance"}, k = SoundProfile.V8, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class InstrumentKt {
    public static final String DASH_ROUTE = "performance-display/";

    /* JADX INFO: Access modifiers changed from: private */
    public static final int fpSurfaceUid(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                Result.Companion companion = Result.Companion;
                Display display = activity.getDisplay();
                obj = Result.constructor-impl(display != null ? Integer.valueOf(display.getDisplayId()) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Integer num = (Integer) (Result.isFailure-impl(obj) ? null : obj);
            if (num != null) {
                return num.intValue();
            }
        }
        Display display2 = activity.getWindow().getDecorView().getDisplay();
        return display2 != null ? display2.getDisplayId() : activity.getWindowManager().getDefaultDisplay().getDisplayId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Display> displays(Context context) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            Integer numValueOf = activity != null ? Integer.valueOf(fpSurfaceUid(activity)) : null;
            Display[] displays = ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplays();
            Intrinsics.checkNotNullExpressionValue(displays, "getDisplays(...)");
            ArrayList arrayList = new ArrayList();
            for (Display display : displays) {
                Display display2 = display;
                if (display2.getDisplayId() > 0) {
                    int displayId = display2.getDisplayId();
                    if (numValueOf == null || displayId != numValueOf.intValue()) {
                        if (display2.isValid()) {
                            arrayList.add(display);
                        }
                    }
                }
            }
            obj = Result.constructor-impl(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.zcplay.ext.performance.InstrumentKt$displays$lambda$4$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((Display) t).getDisplayId()), Integer.valueOf(((Display) t2).getDisplayId()));
                }
            }));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (List) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    public static final String label(Display display) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(" · " + display.getMode().getPhysicalWidth() + " × " + display.getMode().getPhysicalHeight());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = "";
        }
        String str = (String) obj;
        String name = display.getName();
        if (name == null) {
            name = "Display";
        } else {
            if (StringsKt.isBlank(name)) {
                name = null;
            }
            if (name == null) {
                name = "Display";
            }
        }
        return name + "  #" + display.getDisplayId() + str;
    }

    public static /* synthetic */ PluginSettingsItem.SingleChoiceItem displaySetting$default(Context context, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.zcplay.ext.performance.InstrumentKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj2) {
                    return InstrumentKt.displaySetting$lambda$7(((Integer) obj2).intValue());
                }
            };
        }
        return fpPanelPref(context, z, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displaySetting$lambda$7(int i) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ac  */
    public static final PluginSettingsItem.SingleChoiceItem fpPanelPref(Context context, boolean z, final Function1<? super Integer, Unit> function1) {
        String str;
        StringBuilder sb;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "changed");
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        int iLoadDisplayId = PerformancePrefs.INSTANCE.loadDisplayId(applicationContext);
        PluginChoiceOption[] pluginChoiceOptionArr = new PluginChoiceOption[1];
        pluginChoiceOptionArr[0] = new PluginChoiceOption("0", z ? "Off" : "关闭", (String) null, 4, (DefaultConstructorMarker) null);
        final List listMutableListOf = CollectionsKt.mutableListOf(pluginChoiceOptionArr);
        for (Display display : displays(context)) {
            listMutableListOf.add(new PluginChoiceOption(String.valueOf(display.getDisplayId()), label(display), (String) null, 4, (DefaultConstructorMarker) null));
        }
        if (iLoadDisplayId > 0) {
            List list = listMutableListOf;
            if ((list instanceof Collection) && list.isEmpty()) {
                String strValueOf = String.valueOf(iLoadDisplayId);
                if (z) {
                    sb = new StringBuilder("Display #");
                    sb.append(iLoadDisplayId);
                    str2 = " · Offline";
                } else {
                    sb = new StringBuilder("屏幕 #");
                    sb.append(iLoadDisplayId);
                    str2 = " · 未连接";
                }
                sb.append(str2);
                listMutableListOf.add(new PluginChoiceOption(strValueOf, sb.toString(), (String) null, 4, (DefaultConstructorMarker) null));
            } else {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(((PluginChoiceOption) it.next()).getValue(), String.valueOf(iLoadDisplayId))) {
                        }
                    } else {
                        String strValueOf2 = String.valueOf(iLoadDisplayId);
                        if (z) {
                            sb = new StringBuilder("Display #");
                            sb.append(iLoadDisplayId);
                            str2 = " · Offline";
                        } else {
                            sb = new StringBuilder("屏幕 #");
                            sb.append(iLoadDisplayId);
                            str2 = " · 未连接";
                        }
                        sb.append(str2);
                        listMutableListOf.add(new PluginChoiceOption(strValueOf2, sb.toString(), (String) null, 4, (DefaultConstructorMarker) null));
                    }
                }
            }
        }
        String str3 = z ? "Performance · Instrument display" : "性能测试 · 仪表屏幕";
        if (z) {
            str = "Preview for 3 seconds. Automatically open with Performance and close on exit.";
        } else {
            str = "选屏后预览 3 秒。进入性能测试时自动投屏，退出后自动关闭。";
        }
        return new PluginSettingsItem.SingleChoiceItem(SamplingKt.PERFORMANCE, "performance_display", str3, str, listMutableListOf, String.valueOf(iLoadDisplayId), false, 90, new Function1() { // from class: com.zcplay.ext.performance.InstrumentKt$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return InstrumentKt.displaySetting$lambda$11(listMutableListOf, applicationContext, function1, (String) obj);
            }
        }, 64, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displaySetting$lambda$11(List list, Context context, Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        Integer intOrNull = StringsKt.toIntOrNull(str);
        if (intOrNull != null && intOrNull.intValue() >= 0) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((PluginChoiceOption) it.next()).getValue(), str)) {
                        PerformancePrefs.INSTANCE.saveDisplayId(context, intOrNull.intValue());
                        function1.invoke(intOrNull);
                        break;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ PluginSettingsItem.SingleChoiceItem clusterFitSetting$default(Context context, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.zcplay.ext.performance.InstrumentKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj2) {
                    return InstrumentKt.clusterFitSetting$lambda$12((String) obj2);
                }
            };
        }
        return fpDashFitPref(context, z, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clusterFitSetting$lambda$12(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    public static final PluginSettingsItem.SingleChoiceItem fpDashFitPref(Context context, boolean z, final Function1<? super String, Unit> function1) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "changed");
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        String strFpPullDashFitProfile = PerformancePrefs.INSTANCE.fpPullDashFitProfile(applicationContext);
        PluginChoiceOption[] pluginChoiceOptionArr = new PluginChoiceOption[3];
        pluginChoiceOptionArr[0] = new PluginChoiceOption(ClusterFitMode.AUTO, z ? "Auto (Recommended)" : "自动铺满（推荐）", (String) null, 4, (DefaultConstructorMarker) null);
        pluginChoiceOptionArr[1] = new PluginChoiceOption(ClusterFitMode.FILL, z ? "Full width fill (No sidebars)" : "全宽铺满（零黑边）", (String) null, 4, (DefaultConstructorMarker) null);
        pluginChoiceOptionArr[2] = new PluginChoiceOption(ClusterFitMode.CENTER_16_9, z ? "Centered 16:9 (Ultra-wide)" : "居中 16:9（超宽屏适配）", (String) null, 4, (DefaultConstructorMarker) null);
        List listListOf = CollectionsKt.listOf(pluginChoiceOptionArr);
        String str2 = z ? "Performance · Cluster fit mode" : "性能测试 · 仪表铺满模式";
        if (z) {
            str = "Auto fills wide clusters (e.g. 1920×720) edge-to-edge and centers 16:9 on ultra-wide strips.";
        } else {
            str = "默认自动识别 1920×720 宽仪表全宽铺满、超宽带鱼屏居中 16:9；若两侧有留黑可选全宽铺满。";
        }
        return new PluginSettingsItem.SingleChoiceItem(SamplingKt.PERFORMANCE, "performance_cluster_fit", str2, str, listListOf, strFpPullDashFitProfile, false, 91, new Function1() { // from class: com.zcplay.ext.performance.InstrumentKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return InstrumentKt.clusterFitSetting$lambda$13(applicationContext, function1, (String) obj);
            }
        }, 64, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clusterFitSetting$lambda$13(Context context, Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        String strNormalize = ClusterFitMode.INSTANCE.normalize(str);
        PerformancePrefs.INSTANCE.fpStoreDashFitProfile(context, strNormalize);
        function1.invoke(strNormalize);
        return Unit.INSTANCE;
    }
}
