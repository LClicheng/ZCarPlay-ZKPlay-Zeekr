package com.shilapi.xcertplay.iap2.message;

/* JADX INFO: compiled from: Iap2Messages.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J2\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/iap2/message/Iap2WirelessMessages;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "requestWiFiInformation", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "accessoryWiFiConfiguration", "ssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "passphrase", "channel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "securityType", "bssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wifiInformation", "Lcom/shilapi/xcertplay/iap2/message/Iap2WifiInformation;", "frame", "wirelessCarPlayAvailability", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deviceTransportIdentifier", "Lcom/shilapi/xcertplay/iap2/message/Iap2DeviceTransportIdentifier;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2WirelessMessages {
    public static final com.shilapi.xcertplay.iap2.message.Iap2WirelessMessages INSTANCE = new com.shilapi.xcertplay.iap2.message.Iap2WirelessMessages();

    private Iap2WirelessMessages() {
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpReqWiFiInformation() {
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        return com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchInformationImpl()).build();
    }

    public static /* synthetic */ com.shilapi.xcertplay.iap2.wire.Iap2Frame accessoryWiFiConfiguration$default(com.shilapi.xcertplay.iap2.message.Iap2WirelessMessages iap2WirelessMessages, java.lang.String str, java.lang.String str2, int i, int i2, byte[] bArr, int i3, java.lang.Object obj) {
        if ((i3 & 16) != 0) {
            bArr = null;
        }
        return iap2WirelessMessages.fpAccessoryWiFiSpec(str, str2, i, i2, bArr);
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpAccessoryWiFiSpec(java.lang.String str, java.lang.String str2, int i, int i2, byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "passphrase");
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchSpec());
        iap2BodyBuilderOf.fpOpOptionalBytes(0, bArr);
        iap2BodyBuilderOf.string(1, str);
        iap2BodyBuilderOf.string(2, str2);
        iap2BodyBuilderOf.u8(3, i2);
        iap2BodyBuilderOf.u8(4, i);
        return iap2BodyBuilderOf.build();
    }

    public final com.shilapi.xcertplay.iap2.message.Iap2WifiInformation fpWlanInformation(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, "frame");
        if (iap2Frame.getMessageId() != com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchInformationAlt().getId()) {
            java.lang.String string = java.lang.Integer.toString(iap2Frame.getMessageId(), kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            throw new java.lang.IllegalArgumentException(("Expected WiFiInformation, got 0x" + string).toString());
        }
        com.shilapi.xcertplay.iap2.body.Iap2BodyReader erVar = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE.reader(iap2Frame);
        int iU8 = erVar.u8(0);
        if (iU8 != 0) {
            return new com.shilapi.xcertplay.iap2.message.Iap2WifiInformation(iU8, null, null, null, 14, null);
        }
        return new com.shilapi.xcertplay.iap2.message.Iap2WifiInformation(iU8, erVar.fpOpOptionalU8(1), erVar.fpOpOptionalString(2), erVar.fpOpOptionalString(3));
    }

    public final boolean fpRadioAutoStreamAvailability(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, "frame");
        if (iap2Frame.getMessageId() != com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchPatch4().getId()) {
            java.lang.String string = java.lang.Integer.toString(iap2Frame.getMessageId(), kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            throw new java.lang.IllegalArgumentException(("Expected WirelessCarPlayUpdate, got 0x" + string).toString());
        }
        int iU8 = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE.reader(iap2Frame).u8(0);
        if (iU8 == 0) {
            return false;
        }
        if (iU8 == 1) {
            return true;
        }
        throw new com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException("WirelessCarPlayUpdate availability must be 0 or 1, got " + iU8, null, 2, null);
    }

    public final com.shilapi.xcertplay.iap2.message.Iap2DeviceTransportIdentifier fpNodeLinkIdentifier(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, "frame");
        if (iap2Frame.getMessageId() != com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchIdentifier().getId()) {
            java.lang.String string = java.lang.Integer.toString(iap2Frame.getMessageId(), kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            throw new java.lang.IllegalArgumentException(("Expected DeviceTransportIdentifierNotification, got 0x" + string).toString());
        }
        com.shilapi.xcertplay.iap2.body.Iap2BodyReader erVar = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE.reader(iap2Frame);
        return new com.shilapi.xcertplay.iap2.message.Iap2DeviceTransportIdentifier(erVar.fpOpOptionalString(0), erVar.fpOpOptionalString(1));
    }
}
