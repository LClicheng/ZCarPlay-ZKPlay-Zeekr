package com.shilapi.xcertplay.iap2.message;

/* JADX INFO: compiled from: Iap2Messages.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J{\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cJ!\u0010\u001d\u001a\u0004\u0018\u00010\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0002\u0010 ¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/iap2/message/Iap2CarPlayMessages;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "startSession", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "airPlayPort", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "publicKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sourceVersion", "wiredIpv6Addresses", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wiredReserved", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wireless", "Lcom/shilapi/xcertplay/iap2/message/Iap2WirelessSessionParameters;", "deviceIdentifier", "sdkVersion", "clusterAsset", "Lcom/shilapi/xcertplay/iap2/message/Iap2ClusterAsset;", "mutualAuth", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;Lcom/shilapi/xcertplay/iap2/message/Iap2WirelessSessionParameters;Ljava/lang/String;Ljava/lang/String;Lcom/shilapi/xcertplay/iap2/message/Iap2ClusterAsset;Ljava/lang/Boolean;)Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "availability", "Lcom/shilapi/xcertplay/iap2/message/Iap2CarPlayAvailability;", "frame", "payload", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "decodeAvailability", "value", "label", "(Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/Boolean;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2CarPlayMessages {
    public static final com.shilapi.xcertplay.iap2.message.Iap2CarPlayMessages INSTANCE = new com.shilapi.xcertplay.iap2.message.Iap2CarPlayMessages();

    private Iap2CarPlayMessages() {
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame startSession(int airPlayPort, java.lang.String publicKey, java.lang.String sourceVersion, final java.util.List<java.lang.String> wiredIpv6Addresses, final java.lang.Long wiredReserved, final com.shilapi.xcertplay.iap2.message.Iap2WirelessSessionParameters wireless, java.lang.String deviceIdentifier, java.lang.String sdkVersion, final com.shilapi.xcertplay.iap2.message.Iap2ClusterAsset clusterAsset, java.lang.Boolean mutualAuth) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sourceVersion, "sourceVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wiredIpv6Addresses, "wiredIpv6Addresses");
        if (1 > airPlayPort || airPlayPort >= 65536) {
            throw new java.lang.IllegalArgumentException("airPlayPort must be in 1..65535".toString());
        }
        if (publicKey.length() <= 0) {
            throw new java.lang.IllegalArgumentException("publicKey must not be empty".toString());
        }
        if (sourceVersion.length() <= 0) {
            throw new java.lang.IllegalArgumentException("sourceVersion must not be empty".toString());
        }
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchSess());
        if (!wiredIpv6Addresses.isEmpty() || wiredReserved != null) {
            iap2BodyBuilderOf.group(0, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.message.Iap2CarPlayMessages$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.iap2.message.Iap2CarPlayMessages.startSession$lambda$11$lambda$4(wiredIpv6Addresses, wiredReserved, (com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj);
                }
            });
        }
        if (wireless != null) {
            iap2BodyBuilderOf.group(1, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.message.Iap2CarPlayMessages$$ExternalSyntheticLambda1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.iap2.message.Iap2CarPlayMessages.startSession$lambda$11$lambda$7$lambda$6(wireless, (com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj);
                }
            });
        }
        iap2BodyBuilderOf.u32(2, airPlayPort);
        iap2BodyBuilderOf.fpOpOptionalString(3, deviceIdentifier);
        iap2BodyBuilderOf.string(4, publicKey);
        iap2BodyBuilderOf.string(5, sourceVersion);
        iap2BodyBuilderOf.fpOpOptionalString(6, sdkVersion);
        if (clusterAsset != null) {
            iap2BodyBuilderOf.group(7, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.message.Iap2CarPlayMessages$$ExternalSyntheticLambda2
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.iap2.message.Iap2CarPlayMessages.startSession$lambda$11$lambda$9$lambda$8(clusterAsset, (com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj);
                }
            });
        }
        iap2BodyBuilderOf.fpOpOptionalU8(8, mutualAuth != null ? java.lang.Integer.valueOf(mutualAuth.booleanValue() ? 1 : 0) : null);
        return iap2BodyBuilderOf.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startSession$lambda$11$lambda$4(java.util.List list, java.lang.Long l, com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            iap2BodyBuilder.string(0, (java.lang.String) it.next());
        }
        iap2BodyBuilder.fpOpOptionalU32(1, l);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startSession$lambda$11$lambda$7$lambda$6(com.shilapi.xcertplay.iap2.message.Iap2WirelessSessionParameters iap2WirelessSessionParameters, com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
        iap2BodyBuilder.string(0, iap2WirelessSessionParameters.getSsid());
        iap2BodyBuilder.string(1, iap2WirelessSessionParameters.getPassphrase());
        iap2BodyBuilder.u8(2, iap2WirelessSessionParameters.getChannel());
        java.util.Iterator<T> it = iap2WirelessSessionParameters.fpFetchIpAddresses().iterator();
        while (it.hasNext()) {
            iap2BodyBuilder.string(3, (java.lang.String) it.next());
        }
        iap2BodyBuilder.u8(4, iap2WirelessSessionParameters.getSecurityType());
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startSession$lambda$11$lambda$9$lambda$8(com.shilapi.xcertplay.iap2.message.Iap2ClusterAsset iap2ClusterAsset, com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
        iap2BodyBuilder.string(0, iap2ClusterAsset.fpFetchAssetUid());
        iap2BodyBuilder.u32(1, iap2ClusterAsset.fpFetchAssetRev());
        return kotlin.Unit.INSTANCE;
    }

    public final com.shilapi.xcertplay.iap2.message.Iap2CarPlayAvailability availability(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        if (frame.getMessageId() != com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchAvailability().getId()) {
            java.lang.String string = java.lang.Integer.toString(frame.getMessageId(), kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            throw new java.lang.IllegalArgumentException(("Expected CarPlayAvailability, got 0x" + string).toString());
        }
        return availability(frame.getPayload());
    }

    public final com.shilapi.xcertplay.iap2.message.Iap2CarPlayAvailability availability(byte[] payload) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payload, "payload");
        com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReaderOf = com.shilapi.xcertplay.iap2.body.Iap2BodyReader.INSTANCE.of(com.shilapi.xcertplay.iap2.wire.Iap2ParameterList.INSTANCE.parse(payload));
        com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReaderFpOpOptionalGroup = iap2BodyReaderOf.fpOpOptionalGroup(0);
        com.shilapi.xcertplay.iap2.message.Iap2AvailabilityState iap2AvailabilityState = iap2BodyReaderFpOpOptionalGroup != null ? new com.shilapi.xcertplay.iap2.message.Iap2AvailabilityState(INSTANCE.fpUnpackAvailability(iap2BodyReaderFpOpOptionalGroup.fpOpOptionalU8(0), "wired"), iap2BodyReaderFpOpOptionalGroup.fpOpOptionalString(1)) : null;
        com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReaderFpOpOptionalGroup2 = iap2BodyReaderOf.fpOpOptionalGroup(1);
        com.shilapi.xcertplay.iap2.message.Iap2AvailabilityState iap2AvailabilityState2 = iap2BodyReaderFpOpOptionalGroup2 != null ? new com.shilapi.xcertplay.iap2.message.Iap2AvailabilityState(INSTANCE.fpUnpackAvailability(iap2BodyReaderFpOpOptionalGroup2.fpOpOptionalU8(0), "wireless"), iap2BodyReaderFpOpOptionalGroup2.fpOpOptionalString(1)) : null;
        com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReaderFpOpOptionalGroup3 = iap2BodyReaderOf.fpOpOptionalGroup(2);
        return new com.shilapi.xcertplay.iap2.message.Iap2CarPlayAvailability(iap2AvailabilityState, iap2AvailabilityState2, iap2BodyReaderFpOpOptionalGroup3 != null ? new com.shilapi.xcertplay.iap2.message.Iap2AvailabilityState(INSTANCE.fpUnpackAvailability(iap2BodyReaderFpOpOptionalGroup3.fpOpOptionalU8(0), "themeAssets"), null) : null);
    }

    private final java.lang.Boolean fpUnpackAvailability(java.lang.Integer num, java.lang.String str) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        if (num == null) {
            return null;
        }
        if (new kotlin.ranges.IntRange(0, 1).contains(num.intValue())) {
            return java.lang.Boolean.valueOf(num.intValue() == 1);
        }
        throw new com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException(str + " availability must be 0 or 1, got " + num, null, 2, null);
    }
}
