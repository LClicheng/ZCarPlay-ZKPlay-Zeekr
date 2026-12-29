package com.shilapi.xcertplay.iap2.message;

/* JADX INFO: compiled from: Iap2Messages.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007J\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0005¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/iap2/message/Iap2AuthenticationMessages;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "accessoryCertificate", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "certificate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "accessoryCertificateBody", "body", "baaCertificatePackage", "leaf", "intermediate", "response", "signature", "challenge", "frame", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2AuthenticationMessages {
    public static final com.shilapi.xcertplay.iap2.message.Iap2AuthenticationMessages INSTANCE = new com.shilapi.xcertplay.iap2.message.Iap2AuthenticationMessages();

    private Iap2AuthenticationMessages() {
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpOpAccessoryCertificate(byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "certificate");
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchCertificate());
        iap2BodyBuilderOf.bytes(0, bArr);
        return iap2BodyBuilderOf.build();
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpOpAccessoryCertificateBody(byte[] bArr) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "body");
        com.shilapi.xcertplay.iap2.wire.Iap2ParameterList.INSTANCE.parse(bArr);
        return new com.shilapi.xcertplay.iap2.wire.Iap2Frame(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchCertificate().getId(), bArr);
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpOpBaaCertificatePackage(byte[] bArr, byte[] bArr2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "leaf");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "intermediate");
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOpaque = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.opaque(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchCertificate().getId());
        iap2BodyBuilderOpaque.bytes(0, bArr);
        iap2BodyBuilderOpaque.u8(1, 1);
        iap2BodyBuilderOpaque.bytes(2, bArr2);
        return iap2BodyBuilderOpaque.build();
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame response(byte[] signature) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(signature, "signature");
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchResp());
        iap2BodyBuilderOf.bytes(0, signature);
        return iap2BodyBuilderOf.build();
    }

    public final byte[] challenge(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        if (frame.getMessageId() != com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchRespImpl().getId()) {
            java.lang.String string = java.lang.Integer.toString(frame.getMessageId(), kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            throw new java.lang.IllegalArgumentException(("Expected RequestAuthenticationChallengeResponse, got 0x" + string).toString());
        }
        return com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE.reader(frame).bytes(0);
    }
}
