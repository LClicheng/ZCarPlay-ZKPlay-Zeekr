package com.shilapi.xcertplay;

/* JADX INFO: compiled from: VehiclePanelData.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/VehicleSignalReading;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "elapsedMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(FJ)V", "getValue", "()F", "getElapsedMillis", "()J", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VehicleSignalReading {
    private final long elapsedMillis;
    private final float value;

    public static /* synthetic */ com.shilapi.xcertplay.VehicleSignalReading copy$default(com.shilapi.xcertplay.VehicleSignalReading vehicleSignalReading, float f, long j, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            f = vehicleSignalReading.value;
        }
        if ((i & 2) != 0) {
            j = vehicleSignalReading.elapsedMillis;
        }
        return vehicleSignalReading.copy(f, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getElapsedMillis() {
        return this.elapsedMillis;
    }

    public final com.shilapi.xcertplay.VehicleSignalReading copy(float value, long elapsedMillis) {
        return new com.shilapi.xcertplay.VehicleSignalReading(value, elapsedMillis);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.VehicleSignalReading)) {
            return false;
        }
        com.shilapi.xcertplay.VehicleSignalReading vehicleSignalReading = (com.shilapi.xcertplay.VehicleSignalReading) other;
        return java.lang.Float.compare(this.value, vehicleSignalReading.value) == 0 && this.elapsedMillis == vehicleSignalReading.elapsedMillis;
    }

    public int hashCode() {
        return (java.lang.Float.hashCode(this.value) * 31) + java.lang.Long.hashCode(this.elapsedMillis);
    }

    public java.lang.String toString() {
        return "VehicleSignalReading(value=" + this.value + ", elapsedMillis=" + this.elapsedMillis + ")";
    }

    public VehicleSignalReading(float f, long j) {
        this.value = f;
        this.elapsedMillis = j;
    }

    public final long getElapsedMillis() {
        return this.elapsedMillis;
    }

    public final float getValue() {
        return this.value;
    }
}
