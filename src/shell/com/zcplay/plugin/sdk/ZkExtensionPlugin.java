package com.zcplay.plugin.sdk;

import kotlin.Metadata;

/* JADX INFO: compiled from: PluginModels.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0007H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;", "", "meta", "Lcom/zcplay/plugin/sdk/PluginMeta;", "getMeta", "()Lcom/zcplay/plugin/sdk/PluginMeta;", "onPluginAttach", "", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "registry", "Lcom/zcplay/plugin/sdk/PluginRegistry;", "onPluginDetach", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ZkExtensionPlugin {
    PluginMeta getMeta();

    void onPluginAttach(PluginRuntimeHost host, PluginRegistry registry);

    default void onPluginDetach() {
    }

    /* JADX INFO: compiled from: PluginModels.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onPluginDetach(ZkExtensionPlugin zkExtensionPlugin) {
            ZkExtensionPlugin.super.onPluginDetach();
        }
    }
}
