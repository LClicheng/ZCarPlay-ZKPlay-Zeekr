package com.zcplay.shell.runtime;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\"\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J*\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\"\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\"\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\"\u0010 \u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010\"\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\u0018\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R:\u0010\f\u001a.\u0012\u0004\u0012\u00020\u000e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\rj\u0016\u0012\u0004\u0012\u00020\u000e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/zcplay/shell/runtime/DefaultShellPluginRuntimeHost;", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "applicationContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getApplicationContext", "()Landroid/content/Context;", "secondarySlots", "", "Ljava/lang/Class;", "Lcom/zcplay/shell/runtime/PluginSecondaryDisplayActivity;", "secondarySlotAssignments", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "resolveSecondarySlotClass", "extensionId", "displayId", "", "pluginPreferences", "Landroid/content/SharedPreferences;", "launchPluginActivity", "", "route", "extras", "Landroid/os/Bundle;", "launchSecondaryDisplayActivity", "startPluginService", "action", "startPluginForegroundService", "stopPluginService", "buildPluginServiceIntent", "Landroid/content/Intent;", "notifySettingsChanged", "", "openExtensionStore", "log", "tag", "message", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class DefaultShellPluginRuntimeHost implements PluginRuntimeHost {
    private final Context applicationContext;
    private final LinkedHashMap<String, Class<? extends PluginSecondaryDisplayActivity>> secondarySlotAssignments;
    private final List<Class<? extends PluginSecondaryDisplayActivity>> secondarySlots;

    public DefaultShellPluginRuntimeHost(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.applicationContext = applicationContext;
        this.secondarySlots = CollectionsKt.listOf((Object[]) new Class[]{PluginSecondaryDisplayActivity.class, PluginSecondaryDisplaySlot2Activity.class, PluginSecondaryDisplaySlot3Activity.class});
        this.secondarySlotAssignments = new LinkedHashMap<>();
    }

    @Override // com.zcplay.plugin.sdk.PluginRuntimeHost
    public Context getApplicationContext() {
        return this.applicationContext;
    }

    private final synchronized Class<? extends PluginSecondaryDisplayActivity> fpLocateSubSlotClass(String str, int i) {
        Object obj;
        Object next;
        String str2 = str + "@" + i;
        Class<? extends PluginSecondaryDisplayActivity> clsRemove = this.secondarySlotAssignments.remove(str2);
        LinkedHashMap<String, Class<? extends PluginSecondaryDisplayActivity>> linkedHashMap = this.secondarySlotAssignments;
        if (clsRemove != null) {
            linkedHashMap.put(str2, clsRemove);
            return clsRemove;
        }
        Collection<Class<? extends PluginSecondaryDisplayActivity>> collectionValues = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Set set = CollectionsKt.toSet(collectionValues);
        Iterator<T> it = this.secondarySlots.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (set.contains((Class) next));
        final Class<? extends PluginSecondaryDisplayActivity> clsRemove2 = (Class) next;
        if (clsRemove2 == null) {
            for (Object obj2 : this.secondarySlots) {
                if (!PluginSecondaryDisplayActivity.INSTANCE.isSlotActive$shell_runtime((Class) obj2)) {
                    obj = obj2;
                    break;
                }
            }
            clsRemove2 = (Class) obj;
        }
        LinkedHashMap<String, Class<? extends PluginSecondaryDisplayActivity>> linkedHashMap2 = this.secondarySlotAssignments;
        if (clsRemove2 != null) {
            Set<Map.Entry<String, Class<? extends PluginSecondaryDisplayActivity>>> setEntrySet = linkedHashMap2.entrySet();
            final Function1 function1 = new Function1() { // from class: com.zcplay.shell.runtime.DefaultShellPluginRuntimeHost$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return Boolean.valueOf(DefaultShellPluginRuntimeHost.resolveSecondarySlotClass$lambda$3(clsRemove2, (Map.Entry) obj3));
                }
            };
            setEntrySet.removeIf(new Predicate() { // from class: com.zcplay.shell.runtime.DefaultShellPluginRuntimeHost$$ExternalSyntheticLambda1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj3) {
                    return ((Boolean) function1.invoke(obj3)).booleanValue();
                }
            });
        } else {
            Set<String> setKeySet = linkedHashMap2.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Object objFirst = CollectionsKt.first(setKeySet);
            Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
            clsRemove2 = this.secondarySlotAssignments.remove((String) objFirst);
            if (clsRemove2 == null) {
                clsRemove2 = (Class) CollectionsKt.first((List) this.secondarySlots);
            }
        }
        this.secondarySlotAssignments.put(str2, clsRemove2);
        return clsRemove2;
    }

    static final boolean resolveSecondarySlotClass$lambda$3(Class cls, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getValue(), cls);
    }

    @Override // com.zcplay.plugin.sdk.PluginRuntimeHost
    public SharedPreferences pluginPreferences(String extensionId) {
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("zcplay_plugin_" + new Regex("[^a-zA-Z0-9._-]").replace(extensionId, "_"), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Override // com.zcplay.plugin.sdk.PluginRuntimeHost
    public boolean launchPluginActivity(String extensionId, String route, Bundle extras) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(route, "route");
        try {
            Result.Companion companion = Result.INSTANCE;
            DefaultShellPluginRuntimeHost defaultShellPluginRuntimeHost = this;
            Intent intent = new Intent(getApplicationContext(), (Class<?>) PluginHostActivity.class);
            intent.addFlags(268435456);
            intent.putExtra("zcplay.plugin.extension_id", extensionId);
            intent.putExtra(PluginHostActivity.EXTRA_ROUTE, route);
            if (extras != null) {
                intent.putExtra("zcplay.plugin.payload", extras);
            }
            getApplicationContext().startActivity(intent);
            objM511constructorimpl = Result.m511constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = false;
        }
        return ((Boolean) objM511constructorimpl).booleanValue();
    }

    @Override // com.zcplay.plugin.sdk.PluginRuntimeHost
    public boolean launchSecondaryDisplayActivity(String extensionId, String route, int displayId, Bundle extras) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(route, "route");
        try {
            Result.Companion companion = Result.INSTANCE;
            DefaultShellPluginRuntimeHost defaultShellPluginRuntimeHost = this;
            Intent intent = new Intent(getApplicationContext(), fpLocateSubSlotClass(extensionId, displayId));
            intent.addFlags(268435456);
            intent.putExtra("zcplay.plugin.extension_id", extensionId);
            intent.putExtra(PluginHostActivity.EXTRA_ROUTE, route);
            if (extras != null) {
                intent.putExtra("zcplay.plugin.payload", extras);
            }
            if (displayId >= 0 && Build.VERSION.SDK_INT >= 26) {
                getApplicationContext().startActivity(intent, ActivityOptions.makeBasic().setLaunchDisplayId(displayId).toBundle());
            } else {
                getApplicationContext().startActivity(intent);
            }
            objM511constructorimpl = Result.m511constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = false;
        }
        return ((Boolean) objM511constructorimpl).booleanValue();
    }

    @Override // com.zcplay.plugin.sdk.PluginRuntimeHost
    public boolean startPluginService(String extensionId, String action, Bundle extras) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            Result.Companion companion = Result.INSTANCE;
            DefaultShellPluginRuntimeHost defaultShellPluginRuntimeHost = this;
            getApplicationContext().startService(fpComposeModSvcAct(extensionId, action, extras));
            objM511constructorimpl = Result.m511constructorimpl(true);
        } catch (Throwable th) {
            PluginHostRuntimeGuard.logServiceHostFailure("startPluginService", extensionId, th);
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = false;
        }
        return ((Boolean) objM511constructorimpl).booleanValue();
    }

    @Override // com.zcplay.plugin.sdk.PluginRuntimeHost
    public boolean startPluginForegroundService(String extensionId, String action, Bundle extras) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            Result.Companion companion = Result.INSTANCE;
            DefaultShellPluginRuntimeHost defaultShellPluginRuntimeHost = this;
            Intent intentFpComposeModSvcAct = fpComposeModSvcAct(extensionId, action, extras);
            intentFpComposeModSvcAct.putExtra(PluginHostService.EXTRA_FOREGROUND, true);
            if (Build.VERSION.SDK_INT >= 26) {
                getApplicationContext().startForegroundService(intentFpComposeModSvcAct);
            } else {
                getApplicationContext().startService(intentFpComposeModSvcAct);
            }
            objM511constructorimpl = Result.m511constructorimpl(true);
        } catch (Throwable th) {
            PluginHostRuntimeGuard.logServiceHostFailure("startPluginForegroundService", extensionId, th);
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = false;
        }
        return ((Boolean) objM511constructorimpl).booleanValue();
    }

    @Override // com.zcplay.plugin.sdk.PluginRuntimeHost
    public boolean stopPluginService(String extensionId) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        if (!PluginHostService.INSTANCE.isRunningFor(extensionId)) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            DefaultShellPluginRuntimeHost defaultShellPluginRuntimeHost = this;
            Intent intent = new Intent(getApplicationContext(), (Class<?>) PluginHostService.class);
            intent.setAction(PluginHostService.ACTION_STOP_DELEGATE);
            intent.putExtra("zcplay.plugin.extension_id", extensionId);
            intent.putExtra(PluginHostService.EXTRA_STOP_DELEGATE, true);
            getApplicationContext().startService(intent);
            objM511constructorimpl = Result.m511constructorimpl(true);
        } catch (Throwable th) {
            PluginHostRuntimeGuard.logServiceHostFailure("stopPluginService", extensionId, th);
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = false;
        }
        return ((Boolean) objM511constructorimpl).booleanValue();
    }

    private final Intent fpComposeModSvcAct(String str, String str2, Bundle bundle) {
        Intent intent = new Intent(getApplicationContext(), (Class<?>) PluginHostService.class);
        if (!StringsKt.isBlank(str2)) {
            intent.setAction(str2);
        }
        intent.putExtra("zcplay.plugin.extension_id", str);
        if (bundle != null) {
            intent.putExtra("zcplay.plugin.payload", bundle);
        }
        return intent;
    }

    @Override // com.zcplay.plugin.sdk.PluginRuntimeHost
    public void notifySettingsChanged() {
        PluginRegistry.INSTANCE.notifySettingsChanged();
    }

    @Override // com.zcplay.plugin.sdk.PluginRuntimeHost
    public void openExtensionStore(String extensionId) {
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        try {
            Result.Companion companion = Result.INSTANCE;
            DefaultShellPluginRuntimeHost defaultShellPluginRuntimeHost = this;
            Intent className = new Intent().setClassName(getApplicationContext().getPackageName(), "com.shilapi.xcertplay.DiPlayActivity");
            className.addFlags(805306368);
            className.putExtra("zcplay_open_page", "extensions");
            className.putExtra("zcplay_extension_id", extensionId);
            Intrinsics.checkNotNullExpressionValue(className, "apply(...)");
            getApplicationContext().startActivity(className);
            Result.m511constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.zcplay.plugin.sdk.PluginRuntimeHost
    public void log(String tag, String message) {
        Unit unit;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Log.i(tag, message);
        try {
            Result.Companion companion = Result.INSTANCE;
            DefaultShellPluginRuntimeHost defaultShellPluginRuntimeHost = this;
            Function2<String, String, Unit> diagnosticLogSink = PluginRegistry.INSTANCE.getDiagnosticLogSink();
            if (diagnosticLogSink != null) {
                diagnosticLogSink.invoke(tag, message);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }
}
