package com.zcplay.shell.api;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: compiled from: ModuleModels.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b.\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u0013\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u000fHÆ\u0003J\t\u0010:\u001a\u00020\u0011HÆ\u0003J\u0015\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u0013HÆ\u0003J\u0015\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013HÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J½\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u00132\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0005HÆ\u0001J\u0013\u0010@\u001a\u00020\u00112\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\u0003HÖ\u0001J\t\u0010C\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001d¨\u0006D"}, d2 = {"Lcom/zcplay/shell/api/ModuleDescriptor;", "", "schemaVersion", "", TtmlNode.ATTR_ID, "", "category", "Lcom/zcplay/shell/api/ModuleCategory;", "version", "versionCode", "minShellApi", "maxShellApi", "minKernelApi", "entryClass", "reloadMode", "Lcom/zcplay/shell/api/ModuleReloadMode;", "licenseRequired", "", "dependsOn", "", "filesSha256", "abis", "", ErrorBundle.SUMMARY_ENTRY, "<init>", "(ILjava/lang/String;Lcom/zcplay/shell/api/ModuleCategory;Ljava/lang/String;IIIILjava/lang/String;Lcom/zcplay/shell/api/ModuleReloadMode;ZLjava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V", "getSchemaVersion", "()I", "getId", "()Ljava/lang/String;", "getCategory", "()Lcom/zcplay/shell/api/ModuleCategory;", "getVersion", "getVersionCode", "getMinShellApi", "getMaxShellApi", "getMinKernelApi", "getEntryClass", "getReloadMode", "()Lcom/zcplay/shell/api/ModuleReloadMode;", "getLicenseRequired", "()Z", "getDependsOn", "()Ljava/util/Map;", "getFilesSha256", "getAbis", "()Ljava/util/List;", "getSummary", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "toString", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModuleDescriptor {
    private final List<String> abis;
    private final ModuleCategory category;
    private final Map<String, Integer> dependsOn;
    private final String entryClass;
    private final Map<String, String> filesSha256;
    private final String id;
    private final boolean licenseRequired;
    private final int maxShellApi;
    private final int minKernelApi;
    private final int minShellApi;
    private final ModuleReloadMode reloadMode;
    private final int schemaVersion;
    private final String summary;
    private final String version;
    private final int versionCode;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSchemaVersion() {
        return this.schemaVersion;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ModuleReloadMode getReloadMode() {
        return this.reloadMode;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getLicenseRequired() {
        return this.licenseRequired;
    }

    public final Map<String, Integer> component12() {
        return this.dependsOn;
    }

    public final Map<String, String> component13() {
        return this.filesSha256;
    }

    public final List<String> component14() {
        return this.abis;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ModuleCategory getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVersionCode() {
        return this.versionCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMinShellApi() {
        return this.minShellApi;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMaxShellApi() {
        return this.maxShellApi;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getMinKernelApi() {
        return this.minKernelApi;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getEntryClass() {
        return this.entryClass;
    }

    public final ModuleDescriptor copy(int schemaVersion, String id, ModuleCategory category, String version, int versionCode, int minShellApi, int maxShellApi, int minKernelApi, String entryClass, ModuleReloadMode reloadMode, boolean licenseRequired, Map<String, Integer> dependsOn, Map<String, String> filesSha256, List<String> abis, String summary) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(entryClass, "entryClass");
        Intrinsics.checkNotNullParameter(reloadMode, "reloadMode");
        Intrinsics.checkNotNullParameter(dependsOn, "dependsOn");
        Intrinsics.checkNotNullParameter(filesSha256, "filesSha256");
        Intrinsics.checkNotNullParameter(abis, "abis");
        Intrinsics.checkNotNullParameter(summary, "summary");
        return new ModuleDescriptor(schemaVersion, id, category, version, versionCode, minShellApi, maxShellApi, minKernelApi, entryClass, reloadMode, licenseRequired, dependsOn, filesSha256, abis, summary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleDescriptor)) {
            return false;
        }
        ModuleDescriptor moduleDescriptor = (ModuleDescriptor) other;
        return this.schemaVersion == moduleDescriptor.schemaVersion && Intrinsics.areEqual(this.id, moduleDescriptor.id) && this.category == moduleDescriptor.category && Intrinsics.areEqual(this.version, moduleDescriptor.version) && this.versionCode == moduleDescriptor.versionCode && this.minShellApi == moduleDescriptor.minShellApi && this.maxShellApi == moduleDescriptor.maxShellApi && this.minKernelApi == moduleDescriptor.minKernelApi && Intrinsics.areEqual(this.entryClass, moduleDescriptor.entryClass) && this.reloadMode == moduleDescriptor.reloadMode && this.licenseRequired == moduleDescriptor.licenseRequired && Intrinsics.areEqual(this.dependsOn, moduleDescriptor.dependsOn) && Intrinsics.areEqual(this.filesSha256, moduleDescriptor.filesSha256) && Intrinsics.areEqual(this.abis, moduleDescriptor.abis) && Intrinsics.areEqual(this.summary, moduleDescriptor.summary);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((Integer.hashCode(this.schemaVersion) * 31) + this.id.hashCode()) * 31) + this.category.hashCode()) * 31) + this.version.hashCode()) * 31) + Integer.hashCode(this.versionCode)) * 31) + Integer.hashCode(this.minShellApi)) * 31) + Integer.hashCode(this.maxShellApi)) * 31) + Integer.hashCode(this.minKernelApi)) * 31) + this.entryClass.hashCode()) * 31) + this.reloadMode.hashCode()) * 31) + Boolean.hashCode(this.licenseRequired)) * 31) + this.dependsOn.hashCode()) * 31) + this.filesSha256.hashCode()) * 31) + this.abis.hashCode()) * 31) + this.summary.hashCode();
    }

    public String toString() {
        return "ModuleDescriptor(schemaVersion=" + this.schemaVersion + ", id=" + this.id + ", category=" + this.category + ", version=" + this.version + ", versionCode=" + this.versionCode + ", minShellApi=" + this.minShellApi + ", maxShellApi=" + this.maxShellApi + ", minKernelApi=" + this.minKernelApi + ", entryClass=" + this.entryClass + ", reloadMode=" + this.reloadMode + ", licenseRequired=" + this.licenseRequired + ", dependsOn=" + this.dependsOn + ", filesSha256=" + this.filesSha256 + ", abis=" + this.abis + ", summary=" + this.summary + ")";
    }

    public ModuleDescriptor(int i, String id, ModuleCategory category, String version, int i2, int i3, int i4, int i5, String entryClass, ModuleReloadMode reloadMode, boolean z, Map<String, Integer> dependsOn, Map<String, String> filesSha256, List<String> abis, String summary) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(entryClass, "entryClass");
        Intrinsics.checkNotNullParameter(reloadMode, "reloadMode");
        Intrinsics.checkNotNullParameter(dependsOn, "dependsOn");
        Intrinsics.checkNotNullParameter(filesSha256, "filesSha256");
        Intrinsics.checkNotNullParameter(abis, "abis");
        Intrinsics.checkNotNullParameter(summary, "summary");
        this.schemaVersion = i;
        this.id = id;
        this.category = category;
        this.version = version;
        this.versionCode = i2;
        this.minShellApi = i3;
        this.maxShellApi = i4;
        this.minKernelApi = i5;
        this.entryClass = entryClass;
        this.reloadMode = reloadMode;
        this.licenseRequired = z;
        this.dependsOn = dependsOn;
        this.filesSha256 = filesSha256;
        this.abis = abis;
        this.summary = summary;
    }

    public final int getSchemaVersion() {
        return this.schemaVersion;
    }

    public final String getId() {
        return this.id;
    }

    public final ModuleCategory getCategory() {
        return this.category;
    }

    public final String getVersion() {
        return this.version;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public final int getMinShellApi() {
        return this.minShellApi;
    }

    public final int getMaxShellApi() {
        return this.maxShellApi;
    }

    public final int getMinKernelApi() {
        return this.minKernelApi;
    }

    public final String getEntryClass() {
        return this.entryClass;
    }

    public final ModuleReloadMode getReloadMode() {
        return this.reloadMode;
    }

    public final boolean getLicenseRequired() {
        return this.licenseRequired;
    }

    public /* synthetic */ ModuleDescriptor(int i, String str, ModuleCategory moduleCategory, String str2, int i2, int i3, int i4, int i5, String str3, ModuleReloadMode moduleReloadMode, boolean z, Map map, Map map2, List list, String str4, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, moduleCategory, str2, i2, i3, i4, (i6 & 128) != 0 ? 0 : i5, str3, moduleReloadMode, z, (i6 & 2048) != 0 ? MapsKt.emptyMap() : map, (i6 & 4096) != 0 ? MapsKt.emptyMap() : map2, (i6 & 8192) != 0 ? CollectionsKt.emptyList() : list, (i6 & 16384) != 0 ? "" : str4);
    }

    public final Map<String, Integer> getDependsOn() {
        return this.dependsOn;
    }

    public final Map<String, String> getFilesSha256() {
        return this.filesSha256;
    }

    public final List<String> getAbis() {
        return this.abis;
    }

    public final String getSummary() {
        return this.summary;
    }
}
