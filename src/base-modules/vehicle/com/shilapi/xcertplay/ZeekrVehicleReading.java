package com.shilapi.xcertplay;

import com.zcplay.plugin.sdk.VehicleReadingSnapshot;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZeekrVehicleSignals.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001,B_\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0011\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003Jf\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\u001a2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0014\u0010\u000fR\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrVehicleReading;", "", "batteryPercent", "", "rangeKm", "odometerKm", "outsideCelsius", "insideCelsius", "tirePressureKpa", "", "elapsedMillis", "", "<init>", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;J)V", "getBatteryPercent", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getRangeKm", "getOdometerKm", "getOutsideCelsius", "getInsideCelsius", "getTirePressureKpa", "()Ljava/util/List;", "getElapsedMillis", "()J", "hasAnything", "", "getHasAnything", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;J)Lcom/shilapi/xcertplay/ZeekrVehicleReading;", "equals", "other", "hashCode", "", "toString", "", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ZeekrVehicleReading {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Float batteryPercent;
    private final long elapsedMillis;
    private final Float insideCelsius;
    private final Float odometerKm;
    private final Float outsideCelsius;
    private final Float rangeKm;
    private final List<Float> tirePressureKpa;

    public ZeekrVehicleReading() {
        this(null, null, null, null, null, null, 0L, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZeekrVehicleReading copy$default(ZeekrVehicleReading zeekrVehicleReading, Float f, Float f2, Float f3, Float f4, Float f5, List list, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            f = zeekrVehicleReading.batteryPercent;
        }
        if ((i & 2) != 0) {
            f2 = zeekrVehicleReading.rangeKm;
        }
        if ((i & 4) != 0) {
            f3 = zeekrVehicleReading.odometerKm;
        }
        if ((i & 8) != 0) {
            f4 = zeekrVehicleReading.outsideCelsius;
        }
        if ((i & 16) != 0) {
            f5 = zeekrVehicleReading.insideCelsius;
        }
        if ((i & 32) != 0) {
            list = zeekrVehicleReading.tirePressureKpa;
        }
        if ((i & 64) != 0) {
            j = zeekrVehicleReading.elapsedMillis;
        }
        long j2 = j;
        Float f6 = f5;
        List list2 = list;
        return zeekrVehicleReading.copy(f, f2, f3, f4, f6, list2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getBatteryPercent() {
        return this.batteryPercent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getRangeKm() {
        return this.rangeKm;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getOdometerKm() {
        return this.odometerKm;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getOutsideCelsius() {
        return this.outsideCelsius;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getInsideCelsius() {
        return this.insideCelsius;
    }

    public final List<Float> component6() {
        return this.tirePressureKpa;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getElapsedMillis() {
        return this.elapsedMillis;
    }

    public final ZeekrVehicleReading copy(Float batteryPercent, Float rangeKm, Float odometerKm, Float outsideCelsius, Float insideCelsius, List<Float> tirePressureKpa, long elapsedMillis) {
        Intrinsics.checkNotNullParameter(tirePressureKpa, "tirePressureKpa");
        return new ZeekrVehicleReading(batteryPercent, rangeKm, odometerKm, outsideCelsius, insideCelsius, tirePressureKpa, elapsedMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZeekrVehicleReading)) {
            return false;
        }
        ZeekrVehicleReading zeekrVehicleReading = (ZeekrVehicleReading) other;
        return Intrinsics.areEqual(this.batteryPercent, zeekrVehicleReading.batteryPercent) && Intrinsics.areEqual(this.rangeKm, zeekrVehicleReading.rangeKm) && Intrinsics.areEqual(this.odometerKm, zeekrVehicleReading.odometerKm) && Intrinsics.areEqual(this.outsideCelsius, zeekrVehicleReading.outsideCelsius) && Intrinsics.areEqual(this.insideCelsius, zeekrVehicleReading.insideCelsius) && Intrinsics.areEqual(this.tirePressureKpa, zeekrVehicleReading.tirePressureKpa) && this.elapsedMillis == zeekrVehicleReading.elapsedMillis;
    }

    public int hashCode() {
        Float f = this.batteryPercent;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.rangeKm;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.odometerKm;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.outsideCelsius;
        int iHashCode4 = (iHashCode3 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.insideCelsius;
        return ((((iHashCode4 + (f5 != null ? f5.hashCode() : 0)) * 31) + this.tirePressureKpa.hashCode()) * 31) + Long.hashCode(this.elapsedMillis);
    }

    public String toString() {
        return "ZeekrVehicleReading(batteryPercent=" + this.batteryPercent + ", rangeKm=" + this.rangeKm + ", odometerKm=" + this.odometerKm + ", outsideCelsius=" + this.outsideCelsius + ", insideCelsius=" + this.insideCelsius + ", tirePressureKpa=" + this.tirePressureKpa + ", elapsedMillis=" + this.elapsedMillis + ")";
    }

    public ZeekrVehicleReading(Float f, Float f2, Float f3, Float f4, Float f5, List<Float> list, long j) {
        Intrinsics.checkNotNullParameter(list, "tirePressureKpa");
        this.batteryPercent = f;
        this.rangeKm = f2;
        this.odometerKm = f3;
        this.outsideCelsius = f4;
        this.insideCelsius = f5;
        this.tirePressureKpa = list;
        this.elapsedMillis = j;
    }

    public final Float getBatteryPercent() {
        return this.batteryPercent;
    }

    public final Float getRangeKm() {
        return this.rangeKm;
    }

    public final Float getOdometerKm() {
        return this.odometerKm;
    }

    public final Float getOutsideCelsius() {
        return this.outsideCelsius;
    }

    public final Float getInsideCelsius() {
        return this.insideCelsius;
    }

    public /* synthetic */ ZeekrVehicleReading(Float f, Float f2, Float f3, Float f4, Float f5, List list, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : f, (i & 2) != 0 ? null : f2, (i & 4) != 0 ? null : f3, (i & 8) != 0 ? null : f4, (i & 16) != 0 ? null : f5, (i & 32) != 0 ? CollectionsKt.listOf(new Float[]{null, null, null, null}) : list, (i & 64) != 0 ? 0L : j);
    }

    public final List<Float> getTirePressureKpa() {
        return this.tirePressureKpa;
    }

    public final long getElapsedMillis() {
        return this.elapsedMillis;
    }

    public final boolean getHasAnything() {
        if (this.batteryPercent != null || this.rangeKm != null || this.odometerKm != null || this.outsideCelsius != null || this.insideCelsius != null) {
            return true;
        }
        List<Float> list = this.tirePressureKpa;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((Float) it.next()) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: ZeekrVehicleSignals.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrVehicleReading$Companion;", "", "<init>", "()V", "fromSdk", "Lcom/shilapi/xcertplay/ZeekrVehicleReading;", "s", "Lcom/zcplay/plugin/sdk/VehicleReadingSnapshot;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ZeekrVehicleReading fpOpFromSdk(VehicleReadingSnapshot vehicleReadingSnapshot) {
            Intrinsics.checkNotNullParameter(vehicleReadingSnapshot, "s");
            return new ZeekrVehicleReading(vehicleReadingSnapshot.getBatteryPercent(), vehicleReadingSnapshot.getRangeKm(), vehicleReadingSnapshot.getOdometerKm(), vehicleReadingSnapshot.getOutsideCelsius(), vehicleReadingSnapshot.getInsideCelsius(), vehicleReadingSnapshot.getTirePressureKpa(), vehicleReadingSnapshot.getElapsedMillis());
        }
    }
}
