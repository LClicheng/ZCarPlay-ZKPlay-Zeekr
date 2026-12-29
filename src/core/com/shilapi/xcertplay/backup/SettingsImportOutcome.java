package com.shilapi.xcertplay.backup;

/* JADX INFO: compiled from: SettingsBackupCodec.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/backup/SettingsImportOutcome;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "applied", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "skipped", "invalid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(IIZ)V", "getApplied", "()I", "getSkipped", "getInvalid", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SettingsImportOutcome {
    private final int applied;
    private final boolean invalid;
    private final int skipped;

    public static /* synthetic */ com.shilapi.xcertplay.backup.SettingsImportOutcome copy$default(com.shilapi.xcertplay.backup.SettingsImportOutcome settingsImportOutcome, int i, int i2, boolean z, int i3, java.lang.Object obj) {
        if ((i3 & 1) != 0) {
            i = settingsImportOutcome.applied;
        }
        if ((i3 & 2) != 0) {
            i2 = settingsImportOutcome.skipped;
        }
        if ((i3 & 4) != 0) {
            z = settingsImportOutcome.invalid;
        }
        return settingsImportOutcome.copy(i, i2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getApplied() {
        return this.applied;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSkipped() {
        return this.skipped;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getInvalid() {
        return this.invalid;
    }

    public final com.shilapi.xcertplay.backup.SettingsImportOutcome copy(int applied, int skipped, boolean invalid) {
        return new com.shilapi.xcertplay.backup.SettingsImportOutcome(applied, skipped, invalid);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.backup.SettingsImportOutcome)) {
            return false;
        }
        com.shilapi.xcertplay.backup.SettingsImportOutcome settingsImportOutcome = (com.shilapi.xcertplay.backup.SettingsImportOutcome) other;
        return this.applied == settingsImportOutcome.applied && this.skipped == settingsImportOutcome.skipped && this.invalid == settingsImportOutcome.invalid;
    }

    public int hashCode() {
        return (((java.lang.Integer.hashCode(this.applied) * 31) + java.lang.Integer.hashCode(this.skipped)) * 31) + java.lang.Boolean.hashCode(this.invalid);
    }

    public java.lang.String toString() {
        return "SettingsImportOutcome(applied=" + this.applied + ", skipped=" + this.skipped + ", invalid=" + this.invalid + ")";
    }

    public SettingsImportOutcome(int i, int i2, boolean z) {
        this.applied = i;
        this.skipped = i2;
        this.invalid = z;
    }

    public final int fpFetchApplied() {
        return this.applied;
    }

    public final boolean fpFetchInvalid() {
        return this.invalid;
    }

    public final int getSkipped() {
        return this.skipped;
    }
}
