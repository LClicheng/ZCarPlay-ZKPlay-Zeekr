package com.zcplay.plugin.sdk;

/** 编译期桩：对应宿主 0.5.3 的 PluginMeta。 */
public final class PluginMeta {
    private final String extensionId;
    private final String moduleId;
    private final String displayName;
    private final String version;
    private final int versionCode;
    private final String summary;

    public PluginMeta(
            String extensionId,
            String moduleId,
            String displayName,
            String version,
            int versionCode,
            String summary) {
        this.extensionId = extensionId;
        this.moduleId = moduleId;
        this.displayName = displayName;
        this.version = version;
        this.versionCode = versionCode;
        this.summary = summary;
    }

    public final String getExtensionId() {
        return extensionId;
    }

    public final String getModuleId() {
        return moduleId;
    }

    public final String getDisplayName() {
        return displayName;
    }

    public final String getVersion() {
        return version;
    }

    public final int getVersionCode() {
        return versionCode;
    }

    public final String getSummary() {
        return summary;
    }
}
