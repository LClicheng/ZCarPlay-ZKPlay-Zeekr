package com.zcplay.plugin.sdk;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: compiled from: PluginModels.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/zcplay/plugin/sdk/PluginMeta;", "", "extensionId", "", "moduleId", "displayName", "version", "versionCode", "", ErrorBundle.SUMMARY_ENTRY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getExtensionId", "()Ljava/lang/String;", "getModuleId", "getDisplayName", "getVersion", "getVersionCode", "()I", "getSummary", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PluginMeta {
    private final String displayName;
    private final String extensionId;
    private final String moduleId;
    private final String summary;
    private final String version;
    private final int versionCode;

    public static /* synthetic */ PluginMeta copy$default(PluginMeta pluginMeta, String str, String str2, String str3, String str4, int i, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pluginMeta.extensionId;
        }
        if ((i2 & 2) != 0) {
            str2 = pluginMeta.moduleId;
        }
        if ((i2 & 4) != 0) {
            str3 = pluginMeta.displayName;
        }
        if ((i2 & 8) != 0) {
            str4 = pluginMeta.version;
        }
        if ((i2 & 16) != 0) {
            i = pluginMeta.versionCode;
        }
        if ((i2 & 32) != 0) {
            str5 = pluginMeta.summary;
        }
        int i3 = i;
        String str6 = str5;
        return pluginMeta.copy(str, str2, str3, str4, i3, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExtensionId() {
        return this.extensionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModuleId() {
        return this.moduleId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    public final String component4() {
        return "1.0";
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVersionCode() {
        return this.versionCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    public final PluginMeta copy(String extensionId, String moduleId, String displayName, String version, int versionCode, String summary) {
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(summary, "summary");
        return new PluginMeta(extensionId, moduleId, displayName, version, versionCode, summary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PluginMeta)) {
            return false;
        }
        PluginMeta pluginMeta = (PluginMeta) other;
        return Intrinsics.areEqual(this.extensionId, pluginMeta.extensionId) && Intrinsics.areEqual(this.moduleId, pluginMeta.moduleId) && Intrinsics.areEqual(this.displayName, pluginMeta.displayName) && Intrinsics.areEqual(this.version, pluginMeta.version) && this.versionCode == pluginMeta.versionCode && Intrinsics.areEqual(this.summary, pluginMeta.summary);
    }

    public final String getVersion() {
        return "1.0";
    }

    public int hashCode() {
        return (((((((((this.extensionId.hashCode() * 31) + this.moduleId.hashCode()) * 31) + this.displayName.hashCode()) * 31) + this.version.hashCode()) * 31) + Integer.hashCode(this.versionCode)) * 31) + this.summary.hashCode();
    }

    public String toString() {
        return "PluginMeta(extensionId=" + this.extensionId + ", moduleId=" + this.moduleId + ", displayName=" + this.displayName + ", version=" + this.version + ", versionCode=" + this.versionCode + ", summary=" + this.summary + ")";
    }

    public PluginMeta(String extensionId, String moduleId, String displayName, String version, int i, String summary) {
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(summary, "summary");
        this.extensionId = extensionId;
        this.moduleId = moduleId;
        this.displayName = displayName;
        this.version = version;
        this.versionCode = i;
        this.summary = summary;
    }

    public final String getExtensionId() {
        return this.extensionId;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public /* synthetic */ PluginMeta(String str, String str2, String str3, String str4, int i, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, i, (i2 & 32) != 0 ? "" : str5);
    }

    public final String getSummary() {
        return this.summary;
    }
}
