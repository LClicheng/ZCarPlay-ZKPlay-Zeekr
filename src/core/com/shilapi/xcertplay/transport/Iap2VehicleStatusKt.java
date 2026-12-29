package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2VehicleStatus.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¨\u0006\u0004"}, d2 = {"withVehicleStatusFrom", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationConfig;", "provider", "Lcom/shilapi/xcertplay/transport/VehicleStatusProvider;", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class Iap2VehicleStatusKt {
    public static final com.shilapi.xcertplay.transport.Iap2IdentificationConfig fpWithCarStateFrom(com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, com.shilapi.xcertplay.transport.VehicleStatusProvider vehicleStatusProvider) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2IdentificationConfig, "<this>");
        if (iap2IdentificationConfig.fpFetchCarStateEnabled()) {
            if ((vehicleStatusProvider != null ? vehicleStatusProvider.snapshot() : null) == null) {
                return iap2IdentificationConfig.copy((15871 & 1) != 0 ? iap2IdentificationConfig.name : null, (15871 & 2) != 0 ? iap2IdentificationConfig.modelIdentifier : null, (15871 & 4) != 0 ? iap2IdentificationConfig.manufacturer : null, (15871 & 8) != 0 ? iap2IdentificationConfig.serialNumber : null, (15871 & 16) != 0 ? iap2IdentificationConfig.firmwareVersion : null, (15871 & 32) != 0 ? iap2IdentificationConfig.hardwareVersion : null, (15871 & 64) != 0 ? iap2IdentificationConfig.carPlayUsbInterfaceNumber : 0, (15871 & 128) != 0 ? iap2IdentificationConfig.language : null, (15871 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? iap2IdentificationConfig.externalAccessoryProtocol : null, (15871 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? iap2IdentificationConfig.wireless : null, (15871 & 1024) != 0 ? iap2IdentificationConfig.locationInformationEnabled : false, (15871 & 2048) != 0 ? iap2IdentificationConfig.vehicleStatusEnabled : false, (15871 & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? iap2IdentificationConfig.chargingConnectors : null, (15871 & com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES) != 0 ? iap2IdentificationConfig.vehicleSpeedEnabled : false);
            }
        }
        return iap2IdentificationConfig;
    }
}
