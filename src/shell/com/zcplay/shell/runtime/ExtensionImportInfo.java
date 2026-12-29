package com.zcplay.shell.runtime;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionIdentity.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0015\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003Jo\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001J\u0013\u0010'\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u000eHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/zcplay/shell/runtime/ExtensionImportInfo;", "", TtmlNode.ATTR_ID, "", "name", "nameEn", "version", "free", "", "self", "authorized", "module", "dependencies", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/util/Map;)V", "getId", "()Ljava/lang/String;", "getName", "getNameEn", "getVersion", "getFree", "()Z", "getSelf", "getAuthorized", "getModule", "getDependencies", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExtensionImportInfo {
    private final boolean authorized;
    private final Map<String, Integer> dependencies;
    private final boolean free;
    private final String id;
    private final String module;
    private final String name;
    private final String nameEn;
    private final boolean self;
    private final String version;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExtensionImportInfo copy$default(ExtensionImportInfo extensionImportInfo, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, String str5, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = extensionImportInfo.id;
        }
        if ((i & 2) != 0) {
            str2 = extensionImportInfo.name;
        }
        if ((i & 4) != 0) {
            str3 = extensionImportInfo.nameEn;
        }
        if ((i & 8) != 0) {
            str4 = extensionImportInfo.version;
        }
        if ((i & 16) != 0) {
            z = extensionImportInfo.free;
        }
        if ((i & 32) != 0) {
            z2 = extensionImportInfo.self;
        }
        if ((i & 64) != 0) {
            z3 = extensionImportInfo.authorized;
        }
        if ((i & 128) != 0) {
            str5 = extensionImportInfo.module;
        }
        if ((i & 256) != 0) {
            map = extensionImportInfo.dependencies;
        }
        String str6 = str5;
        Map map2 = map;
        boolean z4 = z2;
        boolean z5 = z3;
        boolean z6 = z;
        String str7 = str3;
        return extensionImportInfo.copy(str, str2, str7, str4, z6, z4, z5, str6, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNameEn() {
        return this.nameEn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getFree() {
        return this.free;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSelf() {
        return this.self;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAuthorized() {
        return this.authorized;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getModule() {
        return this.module;
    }

    public final Map<String, Integer> component9() {
        return this.dependencies;
    }

    public final ExtensionImportInfo copy(String id, String name, String nameEn, String version, boolean free, boolean self, boolean authorized, String module, Map<String, Integer> dependencies) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameEn, "nameEn");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        return new ExtensionImportInfo(id, name, nameEn, version, free, self, authorized, module, dependencies);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionImportInfo)) {
            return false;
        }
        ExtensionImportInfo extensionImportInfo = (ExtensionImportInfo) other;
        return Intrinsics.areEqual(this.id, extensionImportInfo.id) && Intrinsics.areEqual(this.name, extensionImportInfo.name) && Intrinsics.areEqual(this.nameEn, extensionImportInfo.nameEn) && Intrinsics.areEqual(this.version, extensionImportInfo.version) && this.free == extensionImportInfo.free && this.self == extensionImportInfo.self && this.authorized == extensionImportInfo.authorized && Intrinsics.areEqual(this.module, extensionImportInfo.module) && Intrinsics.areEqual(this.dependencies, extensionImportInfo.dependencies);
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.nameEn.hashCode()) * 31) + this.version.hashCode()) * 31) + Boolean.hashCode(this.free)) * 31) + Boolean.hashCode(this.self)) * 31) + Boolean.hashCode(this.authorized)) * 31) + this.module.hashCode()) * 31) + this.dependencies.hashCode();
    }

    public String toString() {
        return "ExtensionImportInfo(id=" + this.id + ", name=" + this.name + ", nameEn=" + this.nameEn + ", version=" + this.version + ", free=" + this.free + ", self=" + this.self + ", authorized=" + this.authorized + ", module=" + this.module + ", dependencies=" + this.dependencies + ")";
    }

    public ExtensionImportInfo(String id, String name, String nameEn, String version, boolean z, boolean z2, boolean z3, String module, Map<String, Integer> dependencies) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameEn, "nameEn");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        this.id = id;
        this.name = name;
        this.nameEn = nameEn;
        this.version = version;
        this.free = z;
        this.self = z2;
        this.authorized = z3;
        this.module = module;
        this.dependencies = dependencies;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameEn() {
        return this.nameEn;
    }

    public final String getVersion() {
        return this.version;
    }

    public final boolean getAuthorized() {
        return this.authorized;
    }

    public final boolean getFree() {
        return this.free;
    }

    public final boolean getSelf() {
        return this.self;
    }

    public final Map<String, Integer> getDependencies() {
        return this.dependencies;
    }

    public final String getModule() {
        return this.module;
    }
}
