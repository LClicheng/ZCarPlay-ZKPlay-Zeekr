package com.zcplay.shell.api;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModuleModels.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/zcplay/shell/api/ModuleInstallResult;", "", "<init>", "()V", "Installed", "Rejected", "Failed", "Lcom/zcplay/shell/api/ModuleInstallResult$Failed;", "Lcom/zcplay/shell/api/ModuleInstallResult$Installed;", "Lcom/zcplay/shell/api/ModuleInstallResult$Rejected;", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ModuleInstallResult {
    public /* synthetic */ ModuleInstallResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ModuleInstallResult() {
    }

    /* JADX INFO: compiled from: ModuleModels.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/zcplay/shell/api/ModuleInstallResult$Installed;", "Lcom/zcplay/shell/api/ModuleInstallResult;", "descriptor", "Lcom/zcplay/shell/api/ModuleDescriptor;", "slotKey", "", "reloadMode", "Lcom/zcplay/shell/api/ModuleReloadMode;", "appliedImmediately", "", "<init>", "(Lcom/zcplay/shell/api/ModuleDescriptor;Ljava/lang/String;Lcom/zcplay/shell/api/ModuleReloadMode;Z)V", "getDescriptor", "()Lcom/zcplay/shell/api/ModuleDescriptor;", "getSlotKey", "()Ljava/lang/String;", "getReloadMode", "()Lcom/zcplay/shell/api/ModuleReloadMode;", "getAppliedImmediately", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Installed extends ModuleInstallResult {
        private final boolean appliedImmediately;
        private final ModuleDescriptor descriptor;
        private final ModuleReloadMode reloadMode;
        private final String slotKey;

        public static /* synthetic */ Installed copy$default(Installed installed, ModuleDescriptor moduleDescriptor, String str, ModuleReloadMode moduleReloadMode, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                moduleDescriptor = installed.descriptor;
            }
            if ((i & 2) != 0) {
                str = installed.slotKey;
            }
            if ((i & 4) != 0) {
                moduleReloadMode = installed.reloadMode;
            }
            if ((i & 8) != 0) {
                z = installed.appliedImmediately;
            }
            return installed.copy(moduleDescriptor, str, moduleReloadMode, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ModuleDescriptor getDescriptor() {
            return this.descriptor;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSlotKey() {
            return this.slotKey;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ModuleReloadMode getReloadMode() {
            return this.reloadMode;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getAppliedImmediately() {
            return this.appliedImmediately;
        }

        public final Installed copy(ModuleDescriptor descriptor, String slotKey, ModuleReloadMode reloadMode, boolean appliedImmediately) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(slotKey, "slotKey");
            Intrinsics.checkNotNullParameter(reloadMode, "reloadMode");
            return new Installed(descriptor, slotKey, reloadMode, appliedImmediately);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Installed)) {
                return false;
            }
            Installed installed = (Installed) other;
            return Intrinsics.areEqual(this.descriptor, installed.descriptor) && Intrinsics.areEqual(this.slotKey, installed.slotKey) && this.reloadMode == installed.reloadMode && this.appliedImmediately == installed.appliedImmediately;
        }

        public int hashCode() {
            return (((((this.descriptor.hashCode() * 31) + this.slotKey.hashCode()) * 31) + this.reloadMode.hashCode()) * 31) + Boolean.hashCode(this.appliedImmediately);
        }

        public String toString() {
            return "Installed(descriptor=" + this.descriptor + ", slotKey=" + this.slotKey + ", reloadMode=" + this.reloadMode + ", appliedImmediately=" + this.appliedImmediately + ")";
        }

        public final ModuleDescriptor getDescriptor() {
            return this.descriptor;
        }

        public final String getSlotKey() {
            return this.slotKey;
        }

        public final ModuleReloadMode getReloadMode() {
            return this.reloadMode;
        }

        public final boolean getAppliedImmediately() {
            return this.appliedImmediately;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Installed(ModuleDescriptor descriptor, String slotKey, ModuleReloadMode reloadMode, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(slotKey, "slotKey");
            Intrinsics.checkNotNullParameter(reloadMode, "reloadMode");
            this.descriptor = descriptor;
            this.slotKey = slotKey;
            this.reloadMode = reloadMode;
            this.appliedImmediately = z;
        }
    }

    /* JADX INFO: compiled from: ModuleModels.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/zcplay/shell/api/ModuleInstallResult$Rejected;", "Lcom/zcplay/shell/api/ModuleInstallResult;", "reason", "", "moduleId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getModuleId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Rejected extends ModuleInstallResult {
        private final String moduleId;
        private final String reason;

        public static /* synthetic */ Rejected copy$default(Rejected rejected, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = rejected.reason;
            }
            if ((i & 2) != 0) {
                str2 = rejected.moduleId;
            }
            return rejected.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModuleId() {
            return this.moduleId;
        }

        public final Rejected copy(String reason, String moduleId) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Rejected(reason, moduleId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rejected)) {
                return false;
            }
            Rejected rejected = (Rejected) other;
            return Intrinsics.areEqual(this.reason, rejected.reason) && Intrinsics.areEqual(this.moduleId, rejected.moduleId);
        }

        public int hashCode() {
            int iHashCode = this.reason.hashCode() * 31;
            String str = this.moduleId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Rejected(reason=" + this.reason + ", moduleId=" + this.moduleId + ")";
        }

        public /* synthetic */ Rejected(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2);
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getModuleId() {
            return this.moduleId;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rejected(String reason, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
            this.moduleId = str;
        }
    }

    /* JADX INFO: compiled from: ModuleModels.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/zcplay/shell/api/ModuleInstallResult$Failed;", "Lcom/zcplay/shell/api/ModuleInstallResult;", "reason", "", "detail", "moduleId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getDetail", "getModuleId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Failed extends ModuleInstallResult {
        private final String detail;
        private final String moduleId;
        private final String reason;

        public static /* synthetic */ Failed copy$default(Failed failed, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failed.reason;
            }
            if ((i & 2) != 0) {
                str2 = failed.detail;
            }
            if ((i & 4) != 0) {
                str3 = failed.moduleId;
            }
            return failed.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getModuleId() {
            return this.moduleId;
        }

        public final Failed copy(String reason, String detail, String moduleId) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Failed(reason, detail, moduleId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return Intrinsics.areEqual(this.reason, failed.reason) && Intrinsics.areEqual(this.detail, failed.detail) && Intrinsics.areEqual(this.moduleId, failed.moduleId);
        }

        public int hashCode() {
            int iHashCode = this.reason.hashCode() * 31;
            String str = this.detail;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.moduleId;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Failed(reason=" + this.reason + ", detail=" + this.detail + ", moduleId=" + this.moduleId + ")";
        }

        public /* synthetic */ Failed(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getModuleId() {
            return this.moduleId;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(String reason, String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
            this.detail = str;
            this.moduleId = str2;
        }
    }
}
