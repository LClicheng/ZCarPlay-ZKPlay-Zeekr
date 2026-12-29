package com.zcplay.plugin.sdk;

/** 编译期桩：对应宿主 0.5.3 的 ZkExtensionPlugin。 */
public interface ZkExtensionPlugin {
    PluginMeta getMeta();

    void onPluginAttach(PluginRuntimeHost host, PluginRegistry registry);

    default void onPluginDetach() {
    }
}
