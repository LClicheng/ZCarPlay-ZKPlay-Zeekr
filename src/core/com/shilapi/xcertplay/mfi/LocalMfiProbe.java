package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: LocalMfiProbe.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/mfi/LocalMfiProbe;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "main", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "arguments", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([Ljava/lang/String;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocalMfiProbe {
    public static final com.shilapi.xcertplay.mfi.LocalMfiProbe INSTANCE = new com.shilapi.xcertplay.mfi.LocalMfiProbe();

    private LocalMfiProbe() {
    }

    @kotlin.jvm.JvmStatic
    public static final void main(java.lang.String[] arguments) throws java.security.NoSuchAlgorithmException, java.security.SignatureException, java.security.InvalidKeyException, java.security.cert.CertificateException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (arguments.length != 1) {
            throw new java.lang.IllegalArgumentException("Expected private identity directory".toString());
        }
        final kotlin.jvm.internal.Ref.IntRef intRef = new kotlin.jvm.internal.Ref.IntRef();
        int i = 0;
        while (true) {
            int i2 = 2;
            if (i < 2) {
                com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient localMfiAuthenticationClientLoad = com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.INSTANCE.load(new java.io.File((java.lang.String) kotlin.collections.ArraysKt.single(arguments)), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.mfi.LocalMfiProbe$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.mfi.LocalMfiProbe.main$lambda$5$lambda$1(intRef, ((java.lang.Integer) obj).intValue());
                    }
                });
                java.util.Collection<? extends java.security.cert.Certificate> collectionGenerateCertificates = java.security.cert.CertificateFactory.getInstance("X.509").generateCertificates(new java.io.ByteArrayInputStream(com.shilapi.xcertplay.mfi.MfiAuthenticator.readCertificate$default(localMfiAuthenticationClientLoad, 0, 1, null)));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionGenerateCertificates, "generateCertificates(...)");
                java.security.cert.Certificate certificate = (java.security.cert.Certificate) kotlin.collections.CollectionsKt.single(collectionGenerateCertificates);
                int i3 = 0;
                while (i3 < 3) {
                    byte[] bArr = new byte[32];
                    new java.security.SecureRandom().nextBytes(bArr);
                    byte[] bArrSignChallenge = localMfiAuthenticationClientLoad.signChallenge(bArr);
                    if (bArrSignChallenge.length != 64) {
                        throw new java.lang.IllegalStateException("Check failed.");
                    }
                    org.bouncycastle.asn1.ASN1Encodable[] aSN1EncodableArr = new org.bouncycastle.asn1.ASN1Integer[i2];
                    aSN1EncodableArr[0] = new org.bouncycastle.asn1.ASN1Integer(new java.math.BigInteger(1, kotlin.collections.ArraysKt.copyOfRange(bArrSignChallenge, 0, 32)));
                    aSN1EncodableArr[1] = new org.bouncycastle.asn1.ASN1Integer(new java.math.BigInteger(1, kotlin.collections.ArraysKt.copyOfRange(bArrSignChallenge, 32, 64)));
                    byte[] encoded = new org.bouncycastle.asn1.DERSequence(aSN1EncodableArr).getEncoded();
                    java.security.Signature signature = java.security.Signature.getInstance("NONEwithECDSA");
                    signature.initVerify(certificate.getPublicKey());
                    signature.update(bArr);
                    if (!signature.verify(encoded)) {
                        throw new java.lang.IllegalStateException("Signature verification failed".toString());
                    }
                    bArr[0] = (byte) (bArr[0] ^ 1);
                    signature.initVerify(certificate.getPublicKey());
                    signature.update(bArr);
                    if (signature.verify(encoded)) {
                        throw new java.lang.IllegalStateException("Changed challenge was incorrectly accepted".toString());
                    }
                    i3++;
                    java.lang.System.out.println((java.lang.Object) ("offline-probe startup=" + (i + 1) + " trial=" + i3 + " signatureBytes=64 verifies=true changedChallengeRejected=true"));
                    i2 = 2;
                }
                i++;
            } else {
                java.lang.System.out.println((java.lang.Object) ("offline-probe PASS localSignatures=" + intRef.element + " remoteRequests=0 (provider has no network operations)"));
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit main$lambda$5$lambda$1(kotlin.jvm.internal.Ref.IntRef intRef, int i) {
        intRef.element++;
        return kotlin.Unit.INSTANCE;
    }
}
