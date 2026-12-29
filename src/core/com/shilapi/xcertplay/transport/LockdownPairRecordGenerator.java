package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LockdownPairRecord.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPairRecordGenerator;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "generate", "Lcom/shilapi/xcertplay/transport/LockdownPairRecord;", "devicePublicKeyPkcs1Pem", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wifiAddress", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hostId", "systemBuid", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LockdownPairRecordGenerator {
    public static final com.shilapi.xcertplay.transport.LockdownPairRecordGenerator INSTANCE = new com.shilapi.xcertplay.transport.LockdownPairRecordGenerator();

    private LockdownPairRecordGenerator() {
    }

    public final com.shilapi.xcertplay.transport.LockdownPairRecord generate(byte[] devicePublicKeyPkcs1Pem, java.lang.String wifiAddress, java.lang.String hostId, java.lang.String systemBuid) throws java.security.GeneralSecurityException, java.lang.IllegalArgumentException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(devicePublicKeyPkcs1Pem, "devicePublicKeyPkcs1Pem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wifiAddress, "wifiAddress");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostId, "hostId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(systemBuid, "systemBuid");
        if (devicePublicKeyPkcs1Pem.length == 0) {
            throw new java.lang.IllegalArgumentException("devicePublicKeyPkcs1Pem must not be empty".toString());
        }
        if (kotlin.text.StringsKt.isBlank(wifiAddress)) {
            throw new java.lang.IllegalArgumentException("wifiAddress must not be blank".toString());
        }
        if (kotlin.text.StringsKt.isBlank(hostId)) {
            throw new java.lang.IllegalArgumentException("hostId must not be blank".toString());
        }
        if (kotlin.text.StringsKt.isBlank(systemBuid)) {
            throw new java.lang.IllegalArgumentException("systemBuid must not be blank".toString());
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(devicePublicKeyPkcs1Pem, devicePublicKeyPkcs1Pem.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return com.shilapi.xcertplay.transport.LockdownPairRecord.INSTANCE.create$shared(hostId, systemBuid, wifiAddress, bArrCopyOf, com.shilapi.xcertplay.transport.CertificateMaterialGenerator.INSTANCE.generate(bArrCopyOf));
    }
}
