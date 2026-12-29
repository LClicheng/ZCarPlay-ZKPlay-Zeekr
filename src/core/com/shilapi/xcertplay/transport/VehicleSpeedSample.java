package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: VehicleSpeedNmea.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/transport/VehicleSpeedSample;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "elapsedMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "metersPerSecond", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(JD)V", "getElapsedMillis", "()J", "getMetersPerSecond", "()D", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VehicleSpeedSample {
    private final long elapsedMillis;
    private final double metersPerSecond;

    public static /* synthetic */ com.shilapi.xcertplay.transport.VehicleSpeedSample copy$default(com.shilapi.xcertplay.transport.VehicleSpeedSample vehicleSpeedSample, long j, double d, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            j = vehicleSpeedSample.elapsedMillis;
        }
        if ((i & 2) != 0) {
            d = vehicleSpeedSample.metersPerSecond;
        }
        return vehicleSpeedSample.copy(j, d);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getElapsedMillis() {
        return this.elapsedMillis;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getMetersPerSecond() {
        return this.metersPerSecond;
    }

    public final com.shilapi.xcertplay.transport.VehicleSpeedSample copy(long elapsedMillis, double metersPerSecond) {
        return new com.shilapi.xcertplay.transport.VehicleSpeedSample(elapsedMillis, metersPerSecond);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.transport.VehicleSpeedSample)) {
            return false;
        }
        com.shilapi.xcertplay.transport.VehicleSpeedSample vehicleSpeedSample = (com.shilapi.xcertplay.transport.VehicleSpeedSample) other;
        return this.elapsedMillis == vehicleSpeedSample.elapsedMillis && java.lang.Double.compare(this.metersPerSecond, vehicleSpeedSample.metersPerSecond) == 0;
    }

    public int hashCode() {
        return (java.lang.Long.hashCode(this.elapsedMillis) * 31) + java.lang.Double.hashCode(this.metersPerSecond);
    }

    public java.lang.String toString() {
        return "VehicleSpeedSample(elapsedMillis=" + this.elapsedMillis + ", metersPerSecond=" + this.metersPerSecond + ")";
    }

    public VehicleSpeedSample(long j, double d) {
        this.elapsedMillis = j;
        this.metersPerSecond = d;
    }

    public final double fpFetchMetersPerSecond() {
        return this.metersPerSecond;
    }

    public final long getElapsedMillis() {
        return this.elapsedMillis;
    }
}
