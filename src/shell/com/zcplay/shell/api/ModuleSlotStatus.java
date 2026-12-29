package com.zcplay.shell.api;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModuleModels.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u000eHÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0014HÆ\u0003J\t\u0010=\u001a\u00020\u000eHÆ\u0003J\t\u0010>\u001a\u00020\u0017HÆ\u0003J¯\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0013\u0010@\u001a\u00020\u000e2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\bHÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0015\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006D"}, d2 = {"Lcom/zcplay/shell/api/ModuleSlotStatus;", "", "moduleId", "", "category", "Lcom/zcplay/shell/api/ModuleCategory;", "activeVersion", "activeVersionCode", "", "activeSlotKey", "previousVersion", "previousSlotKey", "pendingSlotKey", "confirmed", "", "crashCount", "blacklistedSlotKeys", "", "source", "reloadMode", "Lcom/zcplay/shell/api/ModuleReloadMode;", "licenseRequired", "updatedAtMs", "", "<init>", "(Ljava/lang/String;Lcom/zcplay/shell/api/ModuleCategory;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/util/Set;Ljava/lang/String;Lcom/zcplay/shell/api/ModuleReloadMode;ZJ)V", "getModuleId", "()Ljava/lang/String;", "getCategory", "()Lcom/zcplay/shell/api/ModuleCategory;", "getActiveVersion", "getActiveVersionCode", "()I", "getActiveSlotKey", "getPreviousVersion", "getPreviousSlotKey", "getPendingSlotKey", "getConfirmed", "()Z", "getCrashCount", "getBlacklistedSlotKeys", "()Ljava/util/Set;", "getSource", "getReloadMode", "()Lcom/zcplay/shell/api/ModuleReloadMode;", "getLicenseRequired", "getUpdatedAtMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "toString", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModuleSlotStatus {
    private final String activeSlotKey;
    private final String activeVersion;
    private final int activeVersionCode;
    private final Set<String> blacklistedSlotKeys;
    private final ModuleCategory category;
    private final boolean confirmed;
    private final int crashCount;
    private final boolean licenseRequired;
    private final String moduleId;
    private final String pendingSlotKey;
    private final String previousSlotKey;
    private final String previousVersion;
    private final ModuleReloadMode reloadMode;
    private final String source;
    private final long updatedAtMs;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModuleSlotStatus copy$default(ModuleSlotStatus moduleSlotStatus, String str, ModuleCategory moduleCategory, String str2, int i, String str3, String str4, String str5, String str6, boolean z, int i2, Set set, String str7, ModuleReloadMode moduleReloadMode, boolean z2, long j, int i3, Object obj) {
        long j2;
        String str8;
        String str9 = (i3 & 1) != 0 ? moduleSlotStatus.moduleId : str;
        ModuleCategory moduleCategory2 = (i3 & 2) != 0 ? moduleSlotStatus.category : moduleCategory;
        String str10 = (i3 & 4) != 0 ? moduleSlotStatus.activeVersion : str2;
        int i4 = (i3 & 8) != 0 ? moduleSlotStatus.activeVersionCode : i;
        String str11 = (i3 & 16) != 0 ? moduleSlotStatus.activeSlotKey : str3;
        String str12 = (i3 & 32) != 0 ? moduleSlotStatus.previousVersion : str4;
        String str13 = (i3 & 64) != 0 ? moduleSlotStatus.previousSlotKey : str5;
        String str14 = (i3 & 128) != 0 ? moduleSlotStatus.pendingSlotKey : str6;
        boolean z3 = (i3 & 256) != 0 ? moduleSlotStatus.confirmed : z;
        int i5 = (i3 & 512) != 0 ? moduleSlotStatus.crashCount : i2;
        Set set2 = (i3 & 1024) != 0 ? moduleSlotStatus.blacklistedSlotKeys : set;
        String str15 = (i3 & 2048) != 0 ? moduleSlotStatus.source : str7;
        ModuleReloadMode moduleReloadMode2 = (i3 & 4096) != 0 ? moduleSlotStatus.reloadMode : moduleReloadMode;
        boolean z4 = (i3 & 8192) != 0 ? moduleSlotStatus.licenseRequired : z2;
        if ((i3 & 16384) != 0) {
            str8 = str9;
            j2 = moduleSlotStatus.updatedAtMs;
        } else {
            j2 = j;
            str8 = str9;
        }
        return moduleSlotStatus.copy(str8, moduleCategory2, str10, i4, str11, str12, str13, str14, z3, i5, set2, str15, moduleReloadMode2, z4, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModuleId() {
        return this.moduleId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getCrashCount() {
        return this.crashCount;
    }

    public final Set<String> component11() {
        return this.blacklistedSlotKeys;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ModuleReloadMode getReloadMode() {
        return this.reloadMode;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getLicenseRequired() {
        return this.licenseRequired;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final long getUpdatedAtMs() {
        return this.updatedAtMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ModuleCategory getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getActiveVersion() {
        return this.activeVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getActiveVersionCode() {
        return this.activeVersionCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getActiveSlotKey() {
        return this.activeSlotKey;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPreviousVersion() {
        return this.previousVersion;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPreviousSlotKey() {
        return this.previousSlotKey;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPendingSlotKey() {
        return this.pendingSlotKey;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getConfirmed() {
        return this.confirmed;
    }

    public final ModuleSlotStatus copy(String moduleId, ModuleCategory category, String activeVersion, int activeVersionCode, String activeSlotKey, String previousVersion, String previousSlotKey, String pendingSlotKey, boolean confirmed, int crashCount, Set<String> blacklistedSlotKeys, String source, ModuleReloadMode reloadMode, boolean licenseRequired, long updatedAtMs) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(blacklistedSlotKeys, "blacklistedSlotKeys");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(reloadMode, "reloadMode");
        return new ModuleSlotStatus(moduleId, category, activeVersion, activeVersionCode, activeSlotKey, previousVersion, previousSlotKey, pendingSlotKey, confirmed, crashCount, blacklistedSlotKeys, source, reloadMode, licenseRequired, updatedAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleSlotStatus)) {
            return false;
        }
        ModuleSlotStatus moduleSlotStatus = (ModuleSlotStatus) other;
        return Intrinsics.areEqual(this.moduleId, moduleSlotStatus.moduleId) && this.category == moduleSlotStatus.category && Intrinsics.areEqual(this.activeVersion, moduleSlotStatus.activeVersion) && this.activeVersionCode == moduleSlotStatus.activeVersionCode && Intrinsics.areEqual(this.activeSlotKey, moduleSlotStatus.activeSlotKey) && Intrinsics.areEqual(this.previousVersion, moduleSlotStatus.previousVersion) && Intrinsics.areEqual(this.previousSlotKey, moduleSlotStatus.previousSlotKey) && Intrinsics.areEqual(this.pendingSlotKey, moduleSlotStatus.pendingSlotKey) && this.confirmed == moduleSlotStatus.confirmed && this.crashCount == moduleSlotStatus.crashCount && Intrinsics.areEqual(this.blacklistedSlotKeys, moduleSlotStatus.blacklistedSlotKeys) && Intrinsics.areEqual(this.source, moduleSlotStatus.source) && this.reloadMode == moduleSlotStatus.reloadMode && this.licenseRequired == moduleSlotStatus.licenseRequired && this.updatedAtMs == moduleSlotStatus.updatedAtMs;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.category.hashCode()) * 31;
        String str = this.activeVersion;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.activeVersionCode)) * 31;
        String str2 = this.activeSlotKey;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.previousVersion;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.previousSlotKey;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.pendingSlotKey;
        return ((((((((((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.confirmed)) * 31) + Integer.hashCode(this.crashCount)) * 31) + this.blacklistedSlotKeys.hashCode()) * 31) + this.source.hashCode()) * 31) + this.reloadMode.hashCode()) * 31) + Boolean.hashCode(this.licenseRequired)) * 31) + Long.hashCode(this.updatedAtMs);
    }

    public String toString() {
        return "ModuleSlotStatus(moduleId=" + this.moduleId + ", category=" + this.category + ", activeVersion=" + this.activeVersion + ", activeVersionCode=" + this.activeVersionCode + ", activeSlotKey=" + this.activeSlotKey + ", previousVersion=" + this.previousVersion + ", previousSlotKey=" + this.previousSlotKey + ", pendingSlotKey=" + this.pendingSlotKey + ", confirmed=" + this.confirmed + ", crashCount=" + this.crashCount + ", blacklistedSlotKeys=" + this.blacklistedSlotKeys + ", source=" + this.source + ", reloadMode=" + this.reloadMode + ", licenseRequired=" + this.licenseRequired + ", updatedAtMs=" + this.updatedAtMs + ")";
    }

    public ModuleSlotStatus(String moduleId, ModuleCategory category, String str, int i, String str2, String str3, String str4, String str5, boolean z, int i2, Set<String> blacklistedSlotKeys, String source, ModuleReloadMode reloadMode, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(blacklistedSlotKeys, "blacklistedSlotKeys");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(reloadMode, "reloadMode");
        this.moduleId = moduleId;
        this.category = category;
        this.activeVersion = str;
        this.activeVersionCode = i;
        this.activeSlotKey = str2;
        this.previousVersion = str3;
        this.previousSlotKey = str4;
        this.pendingSlotKey = str5;
        this.confirmed = z;
        this.crashCount = i2;
        this.blacklistedSlotKeys = blacklistedSlotKeys;
        this.source = source;
        this.reloadMode = reloadMode;
        this.licenseRequired = z2;
        this.updatedAtMs = j;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final ModuleCategory getCategory() {
        return this.category;
    }

    public final String getActiveVersion() {
        return this.activeVersion;
    }

    public final int getActiveVersionCode() {
        return this.activeVersionCode;
    }

    public final String getActiveSlotKey() {
        return this.activeSlotKey;
    }

    public final String getPreviousVersion() {
        return this.previousVersion;
    }

    public final String getPreviousSlotKey() {
        return this.previousSlotKey;
    }

    public final String getPendingSlotKey() {
        return this.pendingSlotKey;
    }

    public final boolean getConfirmed() {
        return this.confirmed;
    }

    public final int getCrashCount() {
        return this.crashCount;
    }

    public final Set<String> getBlacklistedSlotKeys() {
        return this.blacklistedSlotKeys;
    }

    public final String getSource() {
        return this.source;
    }

    public final ModuleReloadMode getReloadMode() {
        return this.reloadMode;
    }

    public final boolean getLicenseRequired() {
        return this.licenseRequired;
    }

    public final long getUpdatedAtMs() {
        return this.updatedAtMs;
    }
}
