package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: VehicleEnvelope.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fR#\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/media/VehicleEnvelope;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "params", "Lcom/google/crypto/tink/hybrid/HpkeParameters;", "kotlin.jvm.PlatformType", "getParams", "()Lcom/google/crypto/tink/hybrid/HpkeParameters;", "params$delegate", "Lkotlin/Lazy;", "seal", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "publicKey", "info", "data", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VehicleEnvelope {
    public static final com.shilapi.xcertplay.media.VehicleEnvelope INSTANCE = new com.shilapi.xcertplay.media.VehicleEnvelope();

    /* JADX INFO: renamed from: params$delegate, reason: from kotlin metadata */
    private static final kotlin.Lazy params = kotlin.LazyKt.lazy(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.VehicleEnvelope$$ExternalSyntheticLambda0
        public final java.lang.Object invoke() {
            return com.shilapi.xcertplay.media.VehicleEnvelope.params_delegate$lambda$0();
        }
    });

    private VehicleEnvelope() {
    }

    private final com.google.crypto.tink.hybrid.HpkeParameters getParams() {
        return (com.google.crypto.tink.hybrid.HpkeParameters) params.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.google.crypto.tink.hybrid.HpkeParameters params_delegate$lambda$0() {
        com.google.crypto.tink.hybrid.HybridConfig.register();
        return com.google.crypto.tink.hybrid.HpkeParameters.builder().setKemId(com.google.crypto.tink.hybrid.HpkeParameters.KemId.DHKEM_X25519_HKDF_SHA256).setKdfId(com.google.crypto.tink.hybrid.HpkeParameters.KdfId.HKDF_SHA256).setAeadId(com.google.crypto.tink.hybrid.HpkeParameters.AeadId.AES_256_GCM).setVariant(com.google.crypto.tink.hybrid.HpkeParameters.Variant.NO_PREFIX).build();
    }

    public final byte[] seal(byte[] publicKey, byte[] info, byte[] data) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(info, "info");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        byte[] bArrEncrypt = ((com.google.crypto.tink.HybridEncrypt) com.google.crypto.tink.KeysetHandle.newBuilder().addEntry(com.google.crypto.tink.KeysetHandle.importKey(com.google.crypto.tink.hybrid.HpkePublicKey.create(getParams(), com.google.crypto.tink.util.Bytes.copyFrom(publicKey), (java.lang.Integer) null)).withRandomId().makePrimary()).build().getPrimitive(com.google.crypto.tink.RegistryConfiguration.get(), com.google.crypto.tink.HybridEncrypt.class)).encrypt(data, info);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrEncrypt, "encrypt(...)");
        return bArrEncrypt;
    }
}
