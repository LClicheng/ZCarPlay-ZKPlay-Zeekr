package com.zcplay.plugin.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

/** 编译期桩：对应宿主 0.5.3 的 PluginRuntimeHost。 */
public interface PluginRuntimeHost {
    Context getApplicationContext();

    boolean launchPluginActivity(String extId, String route, Bundle extras);

    boolean launchSecondaryDisplayActivity(String extId, String route, int displayId, Bundle extras);

    void log(String tag, String message);

    void notifySettingsChanged();

    void openExtensionStore(String extId);

    SharedPreferences pluginPreferences(String extId);

    boolean startPluginService(String extId, String action, Bundle extras);
}
