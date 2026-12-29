package com.zcplay.ext.cast;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CastPrefs.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/zcplay/ext/cast/CastRecord;", "", "packageName", "", "label", "displayId", "", "timestampMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "getPackageName", "()Ljava/lang/String;", "getLabel", "getDisplayId", "()I", "getTimestampMs", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CastRecord {
    private final int displayId;
    private final String label;
    private final String packageName;
    private final long timestampMs;

    public static /* synthetic */ CastRecord copy$default(CastRecord castRecord, String str, String str2, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = castRecord.packageName;
        }
        if ((i2 & 2) != 0) {
            str2 = castRecord.label;
        }
        if ((i2 & 4) != 0) {
            i = castRecord.displayId;
        }
        if ((i2 & 8) != 0) {
            j = castRecord.timestampMs;
        }
        int i3 = i;
        return castRecord.copy(str, str2, i3, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDisplayId() {
        return this.displayId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTimestampMs() {
        return this.timestampMs;
    }

    public final CastRecord copy(String packageName, String label, int displayId, long timestampMs) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(label, "label");
        return new CastRecord(packageName, label, displayId, timestampMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastRecord)) {
            return false;
        }
        CastRecord castRecord = (CastRecord) other;
        return Intrinsics.areEqual(this.packageName, castRecord.packageName) && Intrinsics.areEqual(this.label, castRecord.label) && this.displayId == castRecord.displayId && this.timestampMs == castRecord.timestampMs;
    }

    public int hashCode() {
        return (((((this.packageName.hashCode() * 31) + this.label.hashCode()) * 31) + Integer.hashCode(this.displayId)) * 31) + Long.hashCode(this.timestampMs);
    }

    public String toString() {
        return "CastRecord(packageName=" + this.packageName + ", label=" + this.label + ", displayId=" + this.displayId + ", timestampMs=" + this.timestampMs + ")";
    }

    public CastRecord(String str, String str2, int i, long j) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        Intrinsics.checkNotNullParameter(str2, "label");
        this.packageName = str;
        this.label = str2;
        this.displayId = i;
        this.timestampMs = j;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final long fpFetchTimestampMs() {
        return this.timestampMs;
    }
}
