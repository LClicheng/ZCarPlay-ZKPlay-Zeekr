package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: LocalMfiAuthenticationClient.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B-\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/mfi/LocalMfiAuthenticationClient;", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "privateKey", "Ljava/security/PrivateKey;", "certificate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onSignature", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/security/PrivateKey;[BLkotlin/jvm/functions/Function1;)V", "protocolMajor", "readCertificate", "maximumOutputLength", "signChallenge", "challenge", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocalMfiAuthenticationClient implements com.shilapi.xcertplay.mfi.MfiAuthenticator {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.Companion INSTANCE = new com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.Companion(null);
    public static final java.lang.String DIRECTORY = "offline-mfi";
    private static final int MAX_FILE_BYTES = 16384;
    private final byte[] certificate;
    private final kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> onSignature;
    private final java.security.PrivateKey privateKey;

    public /* synthetic */ LocalMfiAuthenticationClient(java.security.PrivateKey privateKey, byte[] bArr, kotlin.jvm.functions.Function1 function1, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(privateKey, bArr, function1);
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public int protocolMajor() {
        return 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private LocalMfiAuthenticationClient(java.security.PrivateKey privateKey, byte[] bArr, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> function1) {
        this.privateKey = privateKey;
        this.certificate = bArr;
        this.onSignature = function1;
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public com.shilapi.xcertplay.mfi.BaaCertificatePair baaCertificates() {
        return super.baaCertificates();
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public com.shilapi.xcertplay.mfi.MfiCertificateType getCertificateType() {
        return super.getCertificateType();
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public byte[] readCertificate(int maximumOutputLength) {
        if (maximumOutputLength > 0) {
            byte[] bArr = this.certificate;
            if (bArr.length <= maximumOutputLength) {
                byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                return bArrCopyOf;
            }
        }
        throw new java.lang.IllegalArgumentException("Local certificate exceeds the requested output limit".toString());
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public byte[] signChallenge(byte[] challenge) throws java.security.NoSuchAlgorithmException, java.security.SignatureException, java.security.InvalidKeyException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(challenge, "challenge");
        if (challenge.length != 32) {
            throw new java.lang.IllegalArgumentException("Local MFi v3 expects a 32-byte digest".toString());
        }
        java.security.Signature signature = java.security.Signature.getInstance("NONEwithECDSA");
        signature.initSign(this.privateKey);
        signature.update(challenge);
        com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.Companion companion = INSTANCE;
        byte[] bArrSign = signature.sign();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrSign, "sign(...)");
        byte[] bArrDerToRaw$shared = companion.derToRaw$shared(bArrSign);
        this.onSignature.invoke(java.lang.Integer.valueOf(challenge.length));
        return bArrDerToRaw$shared;
    }

    /* JADX INFO: compiled from: LocalMfiAuthenticationClient.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\rJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0002J\u0015\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/mfi/LocalMfiAuthenticationClient$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DIRECTORY", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_FILE_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "load", "Lcom/shilapi/xcertplay/mfi/LocalMfiAuthenticationClient;", "directory", "Ljava/io/File;", "onSignature", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readBounded", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "file", "derToRaw", "der", "derToRaw$shared", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient load$default(com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.Companion companion, java.io.File file, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
            if ((i & 2) != 0) {
                function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient$Companion$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.Companion.load$lambda$0(((java.lang.Integer) obj2).intValue());
                    }
                };
            }
            return companion.load(file, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit load$lambda$0(int i) {
            return kotlin.Unit.INSTANCE;
        }

        public final com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient load(java.io.File directory, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onSignature) throws java.security.NoSuchAlgorithmException, java.security.SignatureException, java.security.InvalidKeyException, java.security.cert.CertificateException {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(directory, "directory");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onSignature, "onSignature");
            if (!directory.isDirectory()) {
                throw new java.lang.IllegalArgumentException("Offline MFi directory is missing or invalid".toString());
            }
            byte[] bArrFpScanBounded = fpScanBounded(new java.io.File(directory, "identity.pk8"));
            try {
                java.security.PrivateKey privateKeyGeneratePrivate = java.security.KeyFactory.getInstance("EC").generatePrivate(new java.security.spec.PKCS8EncodedKeySpec(bArrFpScanBounded));
                kotlin.collections.ArraysKt.fill$default(bArrFpScanBounded, (byte) 0, 0, 0, 6, (java.lang.Object) null);
                byte[] bArrFpScanBounded2 = fpScanBounded(new java.io.File(directory, "certificate.p7b"));
                java.util.Collection<? extends java.security.cert.Certificate> collectionGenerateCertificates = java.security.cert.CertificateFactory.getInstance("X.509").generateCertificates(new java.io.ByteArrayInputStream(bArrFpScanBounded2));
                if (collectionGenerateCertificates.size() != 1) {
                    throw new java.lang.IllegalArgumentException("Expected one accessory certificate".toString());
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(collectionGenerateCertificates);
                java.security.PublicKey publicKey = ((java.security.cert.Certificate) kotlin.collections.CollectionsKt.single(collectionGenerateCertificates)).getPublicKey();
                kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
                java.security.interfaces.ECPublicKey eCPublicKey = publicKey instanceof java.security.interfaces.ECPublicKey ? (java.security.interfaces.ECPublicKey) publicKey : null;
                if (eCPublicKey == null) {
                    throw new java.lang.IllegalStateException("Expected an EC accessory certificate".toString());
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(eCPublicKey.getParams().getOrder().toString(16), "ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551")) {
                    throw new java.lang.IllegalArgumentException("Expected a P-256 accessory certificate".toString());
                }
                byte[] bArr = new byte[32];
                new java.security.SecureRandom().nextBytes(bArr);
                java.security.Signature signature = java.security.Signature.getInstance("NONEwithECDSA");
                signature.initSign(privateKeyGeneratePrivate);
                signature.update(bArr);
                byte[] bArrSign = signature.sign();
                java.security.Signature signature2 = java.security.Signature.getInstance("NONEwithECDSA");
                signature2.initVerify(eCPublicKey);
                signature2.update(bArr);
                if (!signature2.verify(bArrSign)) {
                    throw new java.lang.IllegalArgumentException("Local private key does not match certificate".toString());
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(privateKeyGeneratePrivate);
                return new com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient(privateKeyGeneratePrivate, bArrFpScanBounded2, onSignature, defaultConstructorMarker);
            } catch (java.lang.Throwable th) {
                kotlin.collections.ArraysKt.fill$default(bArrFpScanBounded, (byte) 0, 0, 0, 6, (java.lang.Object) null);
                throw th;
            }
        }

        private final byte[] fpScanBounded(java.io.File file) {
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
            try {
                java.io.FileInputStream fileInputStream2 = fileInputStream;
                java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = fileInputStream2.read(bArr);
                    if (i >= 0) {
                        if (byteArrayOutputStream.size() + i > 16384) {
                            throw new java.lang.IllegalArgumentException("Local identity file is too large".toString());
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(byteArray);
                        if (!(byteArray.length == 0)) {
                            kotlin.io.CloseableKt.closeFinally(fileInputStream, (java.lang.Throwable) null);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "use(...)");
                            return byteArray;
                        }
                        throw new java.lang.IllegalArgumentException("Local identity file is empty".toString());
                    }
                }
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        }

        public final byte[] derToRaw$shared(byte[] der) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(der, "der");
            org.bouncycastle.asn1.ASN1Sequence aSN1Sequence = org.bouncycastle.asn1.ASN1Sequence.getInstance(der);
            if (aSN1Sequence.size() != 2) {
                throw new java.lang.IllegalArgumentException("Invalid ECDSA signature".toString());
            }
            byte[] bArr = new byte[64];
            for (int i = 0; i < 2; i++) {
                java.math.BigInteger value = org.bouncycastle.asn1.ASN1Integer.getInstance(aSN1Sequence.getObjectAt(i)).getValue();
                if (value.signum() <= 0 || value.bitLength() > 256) {
                    throw new java.lang.IllegalArgumentException("Invalid ECDSA integer".toString());
                }
                byte[] byteArray = value.toByteArray();
                int i2 = (byteArray.length == 33 && byteArray[0] == 0) ? 1 : 0;
                int length = byteArray.length - i2;
                kotlin.jvm.internal.Intrinsics.checkNotNull(byteArray);
                kotlin.collections.ArraysKt.copyInto$default(byteArray, bArr, ((i * 32) + 32) - length, i2, 0, 8, (java.lang.Object) null);
            }
            return bArr;
        }
    }
}
