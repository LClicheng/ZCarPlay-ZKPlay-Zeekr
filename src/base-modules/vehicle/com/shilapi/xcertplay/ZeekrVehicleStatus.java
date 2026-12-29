package com.shilapi.xcertplay;

import com.shilapi.xcertplay.transport.VehicleStatusProvider;
import com.shilapi.xcertplay.transport.VehicleStatusSnapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ZeekrVehicleSignals.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrVehicleStatus;", "Lcom/shilapi/xcertplay/transport/VehicleStatusProvider;", "<init>", "()V", "RANGE_WARNING_PERCENT", "", "MIN_PERCENT_FOR_FULL_RANGE", "snapshot", "Lcom/shilapi/xcertplay/transport/VehicleStatusSnapshot;", "of", "reading", "Lcom/shilapi/xcertplay/ZeekrVehicleReading;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZeekrVehicleStatus implements VehicleStatusProvider {
    public static final ZeekrVehicleStatus INSTANCE = new ZeekrVehicleStatus();
    private static final float MIN_PERCENT_FOR_FULL_RANGE = 5.0f;
    private static final float RANGE_WARNING_PERCENT = 10.0f;

    private ZeekrVehicleStatus() {
    }

    public VehicleStatusSnapshot snapshot() {
        ZeekrVehicleReading zeekrVehicleReadingFresh = ZeekrVehicleSignals.INSTANCE.fresh();
        if (zeekrVehicleReadingFresh != null) {
            return of(zeekrVehicleReadingFresh);
        }
        return null;
    }

    public final VehicleStatusSnapshot of(ZeekrVehicleReading reading) {
        Intrinsics.checkNotNullParameter(reading, "reading");
        Float rangeKm = reading.getRangeKm();
        if (rangeKm != null) {
            float fFloatValue = rangeKm.floatValue();
            Float batteryPercent = reading.getBatteryPercent();
            if (batteryPercent != null) {
                float fFloatValue2 = batteryPercent.floatValue();
                return new VehicleStatusSnapshot(MathKt.roundToInt(fFloatValue), fFloatValue2 < RANGE_WARNING_PERCENT, fFloatValue2, (Long) null, (Long) null, RangesKt.coerceAtLeast(MathKt.roundToInt(fFloatValue2 >= MIN_PERCENT_FOR_FULL_RANGE ? (100.0f * fFloatValue) / fFloatValue2 : fFloatValue), MathKt.roundToInt(fFloatValue)), false, 64, (DefaultConstructorMarker) null);
            }
        }
        return null;
    }
}
