package com.zcplay.plugin.sdk;

import android.content.Context;
import java.util.List;

/** 编译期桩：对应宿主 0.5.3 的 PluginSettingsContributor。 */
public interface PluginSettingsContributor {
    String getExtensionId();

    List<PluginSettingsItem> contributeSettings(PluginSettingsAnchor anchor, Context context);
}
