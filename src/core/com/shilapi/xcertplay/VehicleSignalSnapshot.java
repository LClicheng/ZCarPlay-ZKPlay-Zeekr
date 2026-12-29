package com.shilapi.xcertplay;

/* JADX INFO: compiled from: VehiclePanelData.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/VehicleSignalSnapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readings", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/VehicleSignal;", "Lcom/shilapi/xcertplay/VehicleSignalReading;", "status", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/util/Map;Ljava/lang/String;)V", "getReadings", "()Ljava/util/Map;", "getStatus", "()Ljava/lang/String;", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "signal", "now", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Lcom/shilapi/xcertplay/VehicleSignal;J)Ljava/lang/Float;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VehicleSignalSnapshot {
    private final java.util.Map<com.shilapi.xcertplay.VehicleSignal, com.shilapi.xcertplay.VehicleSignalReading> readings;
    private final java.lang.String status;

    /* JADX WARN: Multi-variable type inference failed */
    public VehicleSignalSnapshot() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.VehicleSignalSnapshot copy$default(com.shilapi.xcertplay.VehicleSignalSnapshot vehicleSignalSnapshot, java.util.Map map, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            map = vehicleSignalSnapshot.readings;
        }
        if ((i & 2) != 0) {
            str = vehicleSignalSnapshot.status;
        }
        return vehicleSignalSnapshot.copy(map, str);
    }

    public final java.util.Map<com.shilapi.xcertplay.VehicleSignal, com.shilapi.xcertplay.VehicleSignalReading> component1() {
        return this.readings;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getStatus() {
        return this.status;
    }

    public final com.shilapi.xcertplay.VehicleSignalSnapshot copy(java.util.Map<com.shilapi.xcertplay.VehicleSignal, com.shilapi.xcertplay.VehicleSignalReading> readings, java.lang.String status) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(readings, "readings");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(status, "status");
        return new com.shilapi.xcertplay.VehicleSignalSnapshot(readings, status);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.VehicleSignalSnapshot)) {
            return false;
        }
        com.shilapi.xcertplay.VehicleSignalSnapshot vehicleSignalSnapshot = (com.shilapi.xcertplay.VehicleSignalSnapshot) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.readings, vehicleSignalSnapshot.readings) && kotlin.jvm.internal.Intrinsics.areEqual(this.status, vehicleSignalSnapshot.status);
    }

    public int hashCode() {
        return (this.readings.hashCode() * 31) + this.status.hashCode();
    }

    public java.lang.String toString() {
        return "VehicleSignalSnapshot(readings=" + this.readings + ", status=" + this.status + ")";
    }

    public VehicleSignalSnapshot(java.util.Map<com.shilapi.xcertplay.VehicleSignal, com.shilapi.xcertplay.VehicleSignalReading> map, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "readings");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "status");
        this.readings = map;
        this.status = str;
    }

    public /* synthetic */ VehicleSignalSnapshot(java.util.Map map, java.lang.String str, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? kotlin.collections.MapsKt.emptyMap() : map, (i & 2) != 0 ? "off" : str);
    }

    public final java.util.Map<com.shilapi.xcertplay.VehicleSignal, com.shilapi.xcertplay.VehicleSignalReading> fpFetchReadings() {
        return this.readings;
    }

    public final java.lang.String getStatus() {
        return this.status;
    }

    public final java.lang.Float value(com.shilapi.xcertplay.VehicleSignal signal, long now) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(signal, "signal");
        com.shilapi.xcertplay.VehicleSignalReading vehicleSignalReading = this.readings.get(signal);
        if (vehicleSignalReading != null) {
            long staleAfterMillis = signal.getStaleAfterMillis();
            long elapsedMillis = now - vehicleSignalReading.getElapsedMillis();
            if (0 > elapsedMillis || elapsedMillis > staleAfterMillis) {
                vehicleSignalReading = null;
            }
            if (vehicleSignalReading != null) {
                return java.lang.Float.valueOf(vehicleSignalReading.getValue());
            }
        }
        return null;
    }
}
