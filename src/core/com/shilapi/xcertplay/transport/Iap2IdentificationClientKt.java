package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2IdentificationClient.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u001c\n\u0002\u0010\b\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0012\u0010\u0006\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\t0\bH\u0002¨\u0006\n"}, d2 = {"forWirelessLink", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationConfig;", "role", "Lcom/shilapi/xcertplay/transport/Iap2WirelessLinkRole;", "wirelessIdentification", "Lcom/shilapi/xcertplay/transport/Iap2WirelessIdentification;", "hexadecimalIds", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class Iap2IdentificationClientKt {

    /* JADX INFO: compiled from: Iap2IdentificationClient.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.transport.Iap2WirelessLinkRole.values().length];
            try {
                iArr[com.shilapi.xcertplay.transport.Iap2WirelessLinkRole.BLUETOOTH_BOOTSTRAP.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.transport.Iap2WirelessLinkRole.RUNTIME_TUNNEL.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final com.shilapi.xcertplay.transport.Iap2IdentificationConfig fpForRadioLink(com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, com.shilapi.xcertplay.transport.Iap2WirelessLinkRole iap2WirelessLinkRole, com.shilapi.xcertplay.transport.Iap2WirelessIdentification iap2WirelessIdentification) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2IdentificationConfig, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2WirelessLinkRole, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2WirelessIdentification, "wirelessIdentification");
        com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfigCopy = iap2IdentificationConfig.copy((15871 & 1) != 0 ? iap2IdentificationConfig.name : null, (15871 & 2) != 0 ? iap2IdentificationConfig.modelIdentifier : null, (15871 & 4) != 0 ? iap2IdentificationConfig.manufacturer : null, (15871 & 8) != 0 ? iap2IdentificationConfig.serialNumber : null, (15871 & 16) != 0 ? iap2IdentificationConfig.firmwareVersion : null, (15871 & 32) != 0 ? iap2IdentificationConfig.hardwareVersion : null, (15871 & 64) != 0 ? iap2IdentificationConfig.carPlayUsbInterfaceNumber : 0, (15871 & 128) != 0 ? iap2IdentificationConfig.language : null, (15871 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? iap2IdentificationConfig.externalAccessoryProtocol : null, (15871 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? iap2IdentificationConfig.wireless : iap2WirelessIdentification, (15871 & 1024) != 0 ? iap2IdentificationConfig.locationInformationEnabled : false, (15871 & 2048) != 0 ? iap2IdentificationConfig.vehicleStatusEnabled : false, (15871 & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? iap2IdentificationConfig.chargingConnectors : null, (15871 & com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES) != 0 ? iap2IdentificationConfig.vehicleSpeedEnabled : false);
        int i = com.shilapi.xcertplay.transport.Iap2IdentificationClientKt.WhenMappings.$EnumSwitchMapping$0[iap2WirelessLinkRole.ordinal()];
        if (i == 1) {
            return iap2IdentificationConfigCopy.copy((15871 & 1) != 0 ? iap2IdentificationConfigCopy.name : null, (15871 & 2) != 0 ? iap2IdentificationConfigCopy.modelIdentifier : null, (15871 & 4) != 0 ? iap2IdentificationConfigCopy.manufacturer : null, (15871 & 8) != 0 ? iap2IdentificationConfigCopy.serialNumber : null, (15871 & 16) != 0 ? iap2IdentificationConfigCopy.firmwareVersion : null, (15871 & 32) != 0 ? iap2IdentificationConfigCopy.hardwareVersion : null, (15871 & 64) != 0 ? iap2IdentificationConfigCopy.carPlayUsbInterfaceNumber : 0, (15871 & 128) != 0 ? iap2IdentificationConfigCopy.language : null, (15871 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? iap2IdentificationConfigCopy.externalAccessoryProtocol : null, (15871 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? iap2IdentificationConfigCopy.wireless : null, (15871 & 1024) != 0 ? iap2IdentificationConfigCopy.locationInformationEnabled : false, (15871 & 2048) != 0 ? iap2IdentificationConfigCopy.vehicleStatusEnabled : false, (15871 & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? iap2IdentificationConfigCopy.chargingConnectors : null, (15871 & com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES) != 0 ? iap2IdentificationConfigCopy.vehicleSpeedEnabled : false);
        }
        if (i == 2) {
            return iap2IdentificationConfigCopy;
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String fpOpHexadecimalIds(java.lang.Iterable<java.lang.Integer> iterable) {
        return kotlin.collections.CollectionsKt.joinToString$default(iterable, (java.lang.CharSequence) null, "[", "]", 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2IdentificationClientKt$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.Iap2IdentificationClientKt.hexadecimalIds$lambda$0(((java.lang.Integer) obj).intValue());
            }
        }, 25, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence hexadecimalIds$lambda$0(int i) {
        java.lang.String string = java.lang.Integer.toString(i, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return "0x" + kotlin.text.StringsKt.padStart(string, 4, '0');
    }
}
