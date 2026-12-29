package com.zcplay.plugin.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginModels.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH&J.\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH&J$\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH&J$\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "", "applicationContext", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "pluginPreferences", "Landroid/content/SharedPreferences;", "extensionId", "", "launchPluginActivity", "", "route", "extras", "Landroid/os/Bundle;", "launchSecondaryDisplayActivity", "displayId", "", "startPluginService", "action", "startPluginForegroundService", "stopPluginService", "notifySettingsChanged", "", "openExtensionStore", "log", "tag", "message", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PluginRuntimeHost {
    Context getApplicationContext();

    boolean launchPluginActivity(String extensionId, String route, Bundle extras);

    boolean launchSecondaryDisplayActivity(String extensionId, String route, int displayId, Bundle extras);

    void log(String tag, String message);

    void notifySettingsChanged();

    void openExtensionStore(String extensionId);

    SharedPreferences pluginPreferences(String extensionId);

    boolean startPluginService(String extensionId, String action, Bundle extras);

    default boolean stopPluginService(String extensionId) {
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        return false;
    }

    /* JADX INFO: compiled from: PluginModels.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean startPluginForegroundService(PluginRuntimeHost pluginRuntimeHost, String extensionId, String action, Bundle bundle) {
            Intrinsics.checkNotNullParameter(extensionId, "extensionId");
            Intrinsics.checkNotNullParameter(action, "action");
            return PluginRuntimeHost.super.startPluginForegroundService(extensionId, action, bundle);
        }

        @Deprecated
        public static boolean stopPluginService(PluginRuntimeHost pluginRuntimeHost, String extensionId) {
            Intrinsics.checkNotNullParameter(extensionId, "extensionId");
            return PluginRuntimeHost.super.stopPluginService(extensionId);
        }
    }

    static /* synthetic */ boolean launchPluginActivity$default(PluginRuntimeHost pluginRuntimeHost, String str, String str2, Bundle bundle, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchPluginActivity");
        }
        if ((i & 4) != 0) {
            bundle = null;
        }
        return pluginRuntimeHost.launchPluginActivity(str, str2, bundle);
    }

    static /* synthetic */ boolean launchSecondaryDisplayActivity$default(PluginRuntimeHost pluginRuntimeHost, String str, String str2, int i, Bundle bundle, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchSecondaryDisplayActivity");
        }
        if ((i2 & 4) != 0) {
            i = -1;
        }
        if ((i2 & 8) != 0) {
            bundle = null;
        }
        return pluginRuntimeHost.launchSecondaryDisplayActivity(str, str2, i, bundle);
    }

    static /* synthetic */ boolean startPluginService$default(PluginRuntimeHost pluginRuntimeHost, String str, String str2, Bundle bundle, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPluginService");
        }
        if ((i & 4) != 0) {
            bundle = null;
        }
        return pluginRuntimeHost.startPluginService(str, str2, bundle);
    }

    static /* synthetic */ boolean startPluginForegroundService$default(PluginRuntimeHost pluginRuntimeHost, String str, String str2, Bundle bundle, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPluginForegroundService");
        }
        if ((i & 4) != 0) {
            bundle = null;
        }
        return pluginRuntimeHost.startPluginForegroundService(str, str2, bundle);
    }

    default boolean startPluginForegroundService(String extensionId, String action, Bundle extras) {
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(action, "action");
        return startPluginService(extensionId, action, extras);
    }
}
