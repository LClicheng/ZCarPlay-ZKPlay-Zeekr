package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: VehicleSpeedNmea.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/transport/VehicleSpeedReading;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "gear", "Lcom/shilapi/xcertplay/transport/VehicleGear;", "samples", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/transport/VehicleSpeedSample;", "<init>", "(Lcom/shilapi/xcertplay/transport/VehicleGear;Ljava/util/List;)V", "getGear", "()Lcom/shilapi/xcertplay/transport/VehicleGear;", "getSamples", "()Ljava/util/List;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VehicleSpeedReading {
    private final com.shilapi.xcertplay.transport.VehicleGear gear;
    private final java.util.List<com.shilapi.xcertplay.transport.VehicleSpeedSample> samples;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.transport.VehicleSpeedReading copy$default(com.shilapi.xcertplay.transport.VehicleSpeedReading vehicleSpeedReading, com.shilapi.xcertplay.transport.VehicleGear vehicleGear, java.util.List list, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            vehicleGear = vehicleSpeedReading.gear;
        }
        if ((i & 2) != 0) {
            list = vehicleSpeedReading.samples;
        }
        return vehicleSpeedReading.copy(vehicleGear, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final com.shilapi.xcertplay.transport.VehicleGear getGear() {
        return this.gear;
    }

    public final java.util.List<com.shilapi.xcertplay.transport.VehicleSpeedSample> component2() {
        return this.samples;
    }

    public final com.shilapi.xcertplay.transport.VehicleSpeedReading copy(com.shilapi.xcertplay.transport.VehicleGear gear, java.util.List<com.shilapi.xcertplay.transport.VehicleSpeedSample> samples) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(gear, "gear");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(samples, "samples");
        return new com.shilapi.xcertplay.transport.VehicleSpeedReading(gear, samples);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.transport.VehicleSpeedReading)) {
            return false;
        }
        com.shilapi.xcertplay.transport.VehicleSpeedReading vehicleSpeedReading = (com.shilapi.xcertplay.transport.VehicleSpeedReading) other;
        return this.gear == vehicleSpeedReading.gear && kotlin.jvm.internal.Intrinsics.areEqual(this.samples, vehicleSpeedReading.samples);
    }

    public int hashCode() {
        return (this.gear.hashCode() * 31) + this.samples.hashCode();
    }

    public java.lang.String toString() {
        return "VehicleSpeedReading(gear=" + this.gear + ", samples=" + this.samples + ")";
    }

    public VehicleSpeedReading(com.shilapi.xcertplay.transport.VehicleGear vehicleGear, java.util.List<com.shilapi.xcertplay.transport.VehicleSpeedSample> list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(vehicleGear, "gear");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "samples");
        this.gear = vehicleGear;
        this.samples = list;
    }

    public final com.shilapi.xcertplay.transport.VehicleGear getGear() {
        return this.gear;
    }

    public final java.util.List<com.shilapi.xcertplay.transport.VehicleSpeedSample> getSamples() {
        return this.samples;
    }
}
