package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2VehicleStatus.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2VehicleStatus;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "START_VEHICLE_STATUS_UPDATES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "VEHICLE_STATUS_UPDATE", "STOP_VEHICLE_STATUS_UPDATES", "UPDATE_INTERVAL_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ENGINE_TYPE_ELECTRIC", "electricVehicleComponents", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/iap2/body/Iap2BodyBuilder;", "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "connectors", "Lcom/shilapi/xcertplay/transport/EvChargingConnectors;", "update", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "status", "Lcom/shilapi/xcertplay/transport/VehicleStatusSnapshot;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2VehicleStatus {
    private static final int ENGINE_TYPE_ELECTRIC = 2;
    public static final com.shilapi.xcertplay.transport.Iap2VehicleStatus INSTANCE = new com.shilapi.xcertplay.transport.Iap2VehicleStatus();
    public static final int START_VEHICLE_STATUS_UPDATES = 41216;
    public static final int STOP_VEHICLE_STATUS_UPDATES = 41218;
    public static final long UPDATE_INTERVAL_MILLIS = 30000;
    public static final int VEHICLE_STATUS_UPDATE = 41217;

    private Iap2VehicleStatus() {
    }

    public final void fpElectricCarComponents(com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder, final java.lang.String str, final com.shilapi.xcertplay.transport.EvChargingConnectors evChargingConnectors) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(evChargingConnectors, "connectors");
        iap2BodyBuilder.group(20, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2VehicleStatus$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.Iap2VehicleStatus.electricVehicleComponents$lambda$0(str, evChargingConnectors, (com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj);
            }
        });
        iap2BodyBuilder.group(21, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2VehicleStatus$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.Iap2VehicleStatus.electricVehicleComponents$lambda$1(str, (com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit electricVehicleComponents$lambda$0(java.lang.String str, com.shilapi.xcertplay.transport.EvChargingConnectors evChargingConnectors, com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
        iap2BodyBuilder.u16(0, 3);
        iap2BodyBuilder.string(1, str);
        iap2BodyBuilder.u8(2, 2);
        iap2BodyBuilder.string(6, str);
        iap2BodyBuilder.string(8, str);
        for (int i : evChargingConnectors.getWireValues()) {
            iap2BodyBuilder.u8(11, i);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit electricVehicleComponents$lambda$1(java.lang.String str, com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
        iap2BodyBuilder.u16(0, 4);
        iap2BodyBuilder.string(1, str);
        iap2BodyBuilder.m534void(3);
        iap2BodyBuilder.m534void(6);
        iap2BodyBuilder.m534void(11);
        iap2BodyBuilder.m534void(15);
        iap2BodyBuilder.m534void(21);
        iap2BodyBuilder.m534void(30);
        return kotlin.Unit.INSTANCE;
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame update(com.shilapi.xcertplay.transport.VehicleStatusSnapshot status) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(status, "status");
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOpaque = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.opaque(VEHICLE_STATUS_UPDATE);
        iap2BodyBuilderOpaque.u16(3, kotlin.ranges.RangesKt.coerceIn(status.getRangeKm(), 0, 65535));
        iap2BodyBuilderOpaque.bool(6, status.fpFetchEnduranceWarning());
        iap2BodyBuilderOpaque.u16(11, kotlin.ranges.RangesKt.coerceIn(status.getRangeKm(), 0, 65535));
        iap2BodyBuilderOpaque.bool(15, status.fpFetchEnduranceWarning());
        if (status.fpFetchActiveChargeWh() != null || status.fpFetchMaxChargeWh() != null) {
            iap2BodyBuilderOpaque.u32(21, 0L);
        }
        java.lang.Long lFpFetchActiveChargeWh = status.fpFetchActiveChargeWh();
        if (lFpFetchActiveChargeWh != null) {
            iap2BodyBuilderOpaque.u32(22, kotlin.ranges.RangesKt.coerceAtLeast(lFpFetchActiveChargeWh.longValue(), 0L));
        }
        java.lang.Long lFpFetchMaxChargeWh = status.fpFetchMaxChargeWh();
        if (lFpFetchMaxChargeWh != null) {
            iap2BodyBuilderOpaque.u32(23, kotlin.ranges.RangesKt.coerceAtLeast(lFpFetchMaxChargeWh.longValue(), 0L));
        }
        iap2BodyBuilderOpaque.u32(24, kotlin.math.MathKt.roundToLong(kotlin.ranges.RangesKt.coerceIn(status.getBatteryPercent(), 0.0d, 100.0d) * ((double) 1000)));
        iap2BodyBuilderOpaque.bool(25, status.fpFetchCharging());
        iap2BodyBuilderOpaque.u16(30, kotlin.ranges.RangesKt.coerceIn(status.fpFetchMaxEnduranceKm(), 0, 65535));
        return iap2BodyBuilderOpaque.build();
    }
}
