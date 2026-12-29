package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LockdownPairRecord.kt */
@kotlin.Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001HB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bJ@\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u000bH\u0002J \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020\u000bH\u0002J\u0018\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020#H\u0002J \u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020\u000bH\u0002J\u0010\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0010\u0010+\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0014H\u0002J\u0012\u0010,\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010&H\u0002J\u0018\u0010*\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020\u000bH\u0002J\u0010\u00100\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&H\u0002J!\u00101\u001a\u00020\u000b2\u0012\u00102\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b03\"\u00020\u000bH\u0002¢\u0006\u0002\u00104J!\u00105\u001a\u00020\u000b2\u0012\u00102\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b03\"\u00020\u000bH\u0002¢\u0006\u0002\u00104J\u0018\u00106\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u000bH\u0002J\u0010\u00108\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020&H\u0002J\u0010\u00109\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u0007H\u0002J\u0010\u0010;\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020<H\u0002J\u0010\u0010=\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020#H\u0002J\u0010\u0010>\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000bH\u0002J\u001a\u0010?\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010@\u001a\u00020\u0005H\u0002J\u0010\u0010A\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020&H\u0002J\u0018\u0010B\u001a\u00020\u001c2\u0006\u0010C\u001a\u00020D2\u0006\u0010(\u001a\u00020\u0007H\u0002J\u0018\u0010/\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u000bH\u0002J!\u0010G\u001a\u00020\u000b2\u0012\u00102\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b03\"\u00020\u000bH\u0002¢\u0006\u0002\u00104R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/shilapi/xcertplay/transport/CertificateMaterialGenerator;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "RSA_KEY_BITS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "CERTIFICATE_LIFETIME_SECONDS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MILLIS_PER_SECOND", "UTC_TIME_LAST_YEAR", "sha256WithRsa", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rsaEncryption", "generate", "Lcom/shilapi/xcertplay/transport/CertificateMaterial;", "devicePublicKeyPem", "certificate", "issuer", "subject", "certificatePublicKey", "Ljava/security/interfaces/RSAPublicKey;", "signingKey", "Ljava/security/PrivateKey;", "signingPublicKey", "Ljava/security/PublicKey;", "nowMillis", com.shilapi.xcertplay.update.UpdateNotices.EXTENSIONS, "verifyGeneratedCertificate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "tbs", "signature", "rootExtensions", "leafExtensions", "publicKey", "includeSubjectKeyIdentifier", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "extension", "oid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "critical", "value", "parsePkcs1RsaPublicKey", "pem", "pkcs1PublicKey", "distinguishedName", "commonName", "label", "der", "algorithmIdentifier", "sequence", "values", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([[B)[B", "set", "explicit", "number", "utf8String", "certificateTime", "valueMillis", "integer", "Ljava/math/BigInteger;", "boolean", "octetString", "bitString", "unusedBits", "objectIdentifier", "writeBase128", "output", "Ljava/io/ByteArrayOutputStream;", "tag", "content", "concatenate", "DerReader", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class CertificateMaterialGenerator {
    private static final long CERTIFICATE_LIFETIME_SECONDS = 315360000;
    public static final com.shilapi.xcertplay.transport.CertificateMaterialGenerator INSTANCE;
    private static final long MILLIS_PER_SECOND = 1000;
    private static final int RSA_KEY_BITS = 2048;
    private static final int UTC_TIME_LAST_YEAR = 2049;
    private static final byte[] rsaEncryption;
    private static final byte[] sha256WithRsa;

    private CertificateMaterialGenerator() {
    }

    static {
        com.shilapi.xcertplay.transport.CertificateMaterialGenerator certificateMaterialGenerator = new com.shilapi.xcertplay.transport.CertificateMaterialGenerator();
        INSTANCE = certificateMaterialGenerator;
        sha256WithRsa = certificateMaterialGenerator.fpOpAlgorithmIdentifier("1.2.840.113549.1.1.11");
        rsaEncryption = certificateMaterialGenerator.fpOpAlgorithmIdentifier("1.2.840.113549.1.1.1");
    }

    public final com.shilapi.xcertplay.transport.CertificateMaterial generate(byte[] devicePublicKeyPem) throws java.security.GeneralSecurityException, java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(devicePublicKeyPem, "devicePublicKeyPem");
        java.security.interfaces.RSAPublicKey rSAPublicKeyFpDecodePkcs1RsaPublicTok = fpDecodePkcs1RsaPublicTok(devicePublicKeyPem);
        java.security.KeyPairGenerator keyPairGenerator = java.security.KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);
        java.security.KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        java.security.KeyPairGenerator keyPairGenerator2 = java.security.KeyPairGenerator.getInstance("RSA");
        keyPairGenerator2.initialize(2048);
        java.security.KeyPair keyPairGenerateKeyPair2 = keyPairGenerator2.generateKeyPair();
        java.security.PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        java.security.interfaces.RSAPublicKey rSAPublicKey = publicKey instanceof java.security.interfaces.RSAPublicKey ? (java.security.interfaces.RSAPublicKey) publicKey : null;
        if (rSAPublicKey == null) {
            throw new java.security.GeneralSecurityException("Generated root key is not RSA");
        }
        java.security.PublicKey publicKey2 = keyPairGenerateKeyPair2.getPublic();
        java.security.interfaces.RSAPublicKey rSAPublicKey2 = publicKey2 instanceof java.security.interfaces.RSAPublicKey ? (java.security.interfaces.RSAPublicKey) publicKey2 : null;
        if (rSAPublicKey2 == null) {
            throw new java.security.GeneralSecurityException("Generated host key is not RSA");
        }
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        byte[] bArrDistinguishedName = distinguishedName(null);
        java.security.PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(privateKey, "getPrivate(...)");
        java.security.interfaces.RSAPublicKey rSAPublicKey3 = rSAPublicKey;
        byte[] bArrCertificate = certificate(bArrDistinguishedName, bArrDistinguishedName, rSAPublicKey, privateKey, rSAPublicKey3, jCurrentTimeMillis, fpRootAddons());
        java.security.PrivateKey privateKey2 = keyPairGenerateKeyPair.getPrivate();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(privateKey2, "getPrivate(...)");
        byte[] bArrCertificate2 = certificate(bArrDistinguishedName, bArrDistinguishedName, rSAPublicKey2, privateKey2, rSAPublicKey3, jCurrentTimeMillis, fpLeafAddons(rSAPublicKey2, false));
        java.security.PrivateKey privateKey3 = keyPairGenerateKeyPair.getPrivate();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(privateKey3, "getPrivate(...)");
        byte[] bArrFpOpPem = fpOpPem("CERTIFICATE", certificate(bArrDistinguishedName, bArrDistinguishedName, rSAPublicKeyFpDecodePkcs1RsaPublicTok, privateKey3, rSAPublicKey3, jCurrentTimeMillis, fpLeafAddons(rSAPublicKeyFpDecodePkcs1RsaPublicTok, true)));
        byte[] encoded = keyPairGenerateKeyPair2.getPrivate().getEncoded();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
        byte[] bArrFpOpPem2 = fpOpPem("PRIVATE KEY", encoded);
        byte[] bArrFpOpPem3 = fpOpPem("CERTIFICATE", bArrCertificate2);
        byte[] encoded2 = keyPairGenerateKeyPair.getPrivate().getEncoded();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(encoded2, "getEncoded(...)");
        return new com.shilapi.xcertplay.transport.CertificateMaterial(bArrFpOpPem, bArrFpOpPem2, bArrFpOpPem3, fpOpPem("PRIVATE KEY", encoded2), fpOpPem("CERTIFICATE", bArrCertificate));
    }

    private final byte[] certificate(byte[] issuer, byte[] subject, java.security.interfaces.RSAPublicKey certificatePublicKey, java.security.PrivateKey signingKey, java.security.PublicKey signingPublicKey, long nowMillis, byte[] extensions) throws java.security.GeneralSecurityException {
        byte[] bArrFpPkcs1PublicTok = fpPkcs1PublicTok(certificatePublicKey);
        long j = 315360000000L + nowMillis;
        if (0 > nowMillis || nowMillis >= j) {
            throw new java.lang.IllegalArgumentException("Invalid certificate validity".toString());
        }
        java.math.BigInteger bigIntegerValueOf = java.math.BigInteger.valueOf(2L);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        byte[] bArrExplicit = explicit(0, integer(bigIntegerValueOf));
        java.math.BigInteger bigInteger = java.math.BigInteger.ZERO;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigInteger, "ZERO");
        byte[] bArrInteger = integer(bigInteger);
        byte[] bArr = sha256WithRsa;
        byte[] bArrSequence = sequence(bArrExplicit, bArrInteger, bArr, issuer, sequence(fpCertificateClk(nowMillis), fpCertificateClk(j)), subject, sequence(rsaEncryption, bitString$default(this, bArrFpPkcs1PublicTok, 0, 2, null)), explicit(3, extensions));
        java.security.Signature signature = java.security.Signature.getInstance("SHA256withRSA");
        signature.initSign(signingKey);
        signature.update(bArrSequence);
        byte[] bArrSign = signature.sign();
        kotlin.jvm.internal.Intrinsics.checkNotNull(bArrSign);
        byte[] bArrSequence2 = sequence(bArrSequence, bArr, bitString$default(this, bArrSign, 0, 2, null));
        fpConfirmGeneratedCertificate(bArrSequence, bArrSign, signingPublicKey);
        return bArrSequence2;
    }

    private final void fpConfirmGeneratedCertificate(byte[] bArr, byte[] bArr2, java.security.PublicKey publicKey) throws java.security.GeneralSecurityException {
        java.security.Signature signature = java.security.Signature.getInstance("SHA256withRSA");
        signature.initVerify(publicKey);
        signature.update(bArr);
        if (!signature.verify(bArr2)) {
            throw new java.security.GeneralSecurityException("Generated certificate signature does not verify");
        }
    }

    private final byte[] fpRootAddons() {
        return sequence(extension("2.5.29.19", true, sequence(m714boolean(true))));
    }

    private final byte[] fpLeafAddons(java.security.interfaces.RSAPublicKey rSAPublicKey, boolean z) {
        java.util.List listMutableListOf = kotlin.collections.CollectionsKt.mutableListOf(new byte[][]{extension("2.5.29.19", true, sequence(new byte[0][]))});
        if (z) {
            byte[] bArrDigest = java.security.MessageDigest.getInstance("SHA-1").digest(fpPkcs1PublicTok(rSAPublicKey));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            listMutableListOf.add(extension("2.5.29.14", false, fpOpOctetString(bArrDigest)));
        }
        java.util.List list = listMutableListOf;
        list.add(extension("2.5.29.15", true, fpOpBitString(new byte[]{-96}, 5)));
        byte[][] bArr = (byte[][]) list.toArray(new byte[0][]);
        return sequence((byte[][]) java.util.Arrays.copyOf(bArr, bArr.length));
    }

    private final byte[] extension(java.lang.String oid, boolean critical, byte[] value) {
        if (critical) {
            return sequence(fpOpObjectIdentifier(oid), m714boolean(true), fpOpOctetString(value));
        }
        return sequence(fpOpObjectIdentifier(oid), fpOpOctetString(value));
    }

    private final java.security.interfaces.RSAPublicKey fpDecodePkcs1RsaPublicTok(byte[] bArr) throws java.security.spec.InvalidKeySpecException, java.io.IOException {
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.US_ASCII;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(charset, "US_ASCII");
        java.lang.String string = kotlin.text.StringsKt.trim(new java.lang.String(bArr, charset)).toString();
        if (!kotlin.text.StringsKt.startsWith$default(string, "-----BEGIN RSA PUBLIC KEY-----", false, 2, (java.lang.Object) null) || !kotlin.text.StringsKt.endsWith$default(string, "-----END RSA PUBLIC KEY-----", false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("Expected a PKCS#1 RSA public key".toString());
        }
        java.lang.String strSubstring = string.substring(30, string.length() - 28);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        java.lang.String str = strSubstring;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!kotlin.text.CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        com.shilapi.xcertplay.transport.CertificateMaterialGenerator.DerReader derReader = new com.shilapi.xcertplay.transport.CertificateMaterialGenerator.DerReader(com.shilapi.xcertplay.compat.Base64Compat.INSTANCE.decode(sb.toString()));
        com.shilapi.xcertplay.transport.CertificateMaterialGenerator.DerReader derReaderFpScanConstructed = derReader.fpScanConstructed(48);
        java.math.BigInteger bigIntegerFpScanPositiveInteger = derReaderFpScanConstructed.fpScanPositiveInteger();
        java.math.BigInteger bigIntegerFpScanPositiveInteger2 = derReaderFpScanConstructed.fpScanPositiveInteger();
        if (!derReaderFpScanConstructed.fpOpExhausted() || !derReader.fpOpExhausted()) {
            throw new java.lang.IllegalArgumentException("Trailing data in RSA public key".toString());
        }
        java.security.PublicKey publicKeyGeneratePublic = java.security.KeyFactory.getInstance("RSA").generatePublic(new java.security.spec.RSAPublicKeySpec(bigIntegerFpScanPositiveInteger, bigIntegerFpScanPositiveInteger2));
        kotlin.jvm.internal.Intrinsics.checkNotNull(publicKeyGeneratePublic, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
        return (java.security.interfaces.RSAPublicKey) publicKeyGeneratePublic;
    }

    private final byte[] fpPkcs1PublicTok(java.security.interfaces.RSAPublicKey rSAPublicKey) {
        java.math.BigInteger modulus = rSAPublicKey.getModulus();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(modulus, "getModulus(...)");
        byte[] bArrInteger = integer(modulus);
        java.math.BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(publicExponent, "getPublicExponent(...)");
        return sequence(bArrInteger, integer(publicExponent));
    }

    private final byte[] distinguishedName(java.lang.String commonName) {
        return commonName == null ? sequence(new byte[0][]) : sequence(set(sequence(fpOpObjectIdentifier("2.5.4.3"), fpOpUtf8String(commonName))));
    }

    private final byte[] fpOpPem(java.lang.String str, byte[] bArr) {
        java.lang.String str2 = "-----BEGIN " + str + "-----\n" + com.shilapi.xcertplay.compat.Base64Compat.INSTANCE.fpPackLines(bArr, 64, "\n") + "\n-----END " + str + "-----\n";
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.US_ASCII;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(charset, "US_ASCII");
        byte[] bytes = str2.getBytes(charset);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    private final byte[] fpOpAlgorithmIdentifier(java.lang.String str) {
        return sequence(fpOpObjectIdentifier(str), der(5, new byte[0]));
    }

    private final byte[] sequence(byte[]... values) {
        byte[][] bArr = values;
        return der(48, concatenate((byte[][]) java.util.Arrays.copyOf(bArr, bArr.length)));
    }

    private final byte[] set(byte[]... values) {
        byte[][] bArr = values;
        return der(49, concatenate((byte[][]) java.util.Arrays.copyOf(bArr, bArr.length)));
    }

    private final byte[] explicit(int number, byte[] value) {
        return der(number + com.shilapi.xcertplay.airplay.CarPlayDisplayScale.MAX_PERCENT, value);
    }

    private final byte[] fpOpUtf8String(java.lang.String str) {
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        byte[] bytes = str.getBytes(charset);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return der(12, bytes);
    }

    private final byte[] fpCertificateClk(long j) {
        java.util.TimeZone timeZone = java.util.TimeZone.getTimeZone("UTC");
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("yyyy", java.util.Locale.US);
        simpleDateFormat.setTimeZone(timeZone);
        java.lang.String str = simpleDateFormat.format(new java.util.Date(j));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        boolean z = java.lang.Integer.parseInt(str) <= UTC_TIME_LAST_YEAR;
        java.text.SimpleDateFormat simpleDateFormat2 = new java.text.SimpleDateFormat(z ? "yyMMddHHmmss'Z'" : "yyyyMMddHHmmss'Z'", java.util.Locale.US);
        simpleDateFormat2.setTimeZone(timeZone);
        int i = z ? 23 : 24;
        java.lang.String str2 = simpleDateFormat2.format(new java.util.Date(j));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.US_ASCII;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(charset, "US_ASCII");
        byte[] bytes = str2.getBytes(charset);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return der(i, bytes);
    }

    private final byte[] integer(java.math.BigInteger value) {
        if (value.signum() < 0) {
            throw new java.lang.IllegalArgumentException("DER integer must be non-negative".toString());
        }
        byte[] byteArray = value.toByteArray();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return der(2, byteArray);
    }

    /* JADX INFO: renamed from: boolean, reason: not valid java name */
    private final byte[] m714boolean(boolean value) {
        return der(1, new byte[]{value ? (byte) -1 : (byte) 0});
    }

    private final byte[] fpOpOctetString(byte[] bArr) {
        return der(4, bArr);
    }

    static /* synthetic */ byte[] bitString$default(com.shilapi.xcertplay.transport.CertificateMaterialGenerator certificateMaterialGenerator, byte[] bArr, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return certificateMaterialGenerator.fpOpBitString(bArr, i);
    }

    private final byte[] fpOpBitString(byte[] bArr, int i) {
        if (i < 0 || i >= 8) {
            throw new java.lang.IllegalArgumentException("Invalid number of unused bits".toString());
        }
        return der(3, kotlin.collections.ArraysKt.plus(new byte[]{(byte) i}, bArr));
    }

    private final byte[] fpOpObjectIdentifier(java.lang.String str) {
        java.util.List listSplit$default = kotlin.text.StringsKt.split$default(str, new char[]{'.'}, false, 0, 6, (java.lang.Object) null);
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        java.util.Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(java.lang.Long.valueOf(java.lang.Long.parseLong((java.lang.String) it.next())));
        }
        java.util.ArrayList arrayList2 = arrayList;
        if (arrayList2.size() >= 2) {
            long jLongValue = ((java.lang.Number) arrayList2.get(0)).longValue();
            if (0 <= jLongValue && jLongValue < 3 && ((java.lang.Number) arrayList2.get(1)).longValue() >= 0 && (((java.lang.Number) arrayList2.get(0)).longValue() == 2 || ((java.lang.Number) arrayList2.get(1)).longValue() < 40)) {
                java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                fpEmitBase128(byteArrayOutputStream, (((java.lang.Number) arrayList2.get(0)).longValue() * ((long) 40)) + ((java.lang.Number) arrayList2.get(1)).longValue());
                java.util.Iterator it2 = kotlin.collections.CollectionsKt.drop(arrayList2, 2).iterator();
                while (it2.hasNext()) {
                    long jLongValue2 = ((java.lang.Number) it2.next()).longValue();
                    if (jLongValue2 < 0) {
                        throw new java.lang.IllegalArgumentException("Invalid object identifier".toString());
                    }
                    INSTANCE.fpEmitBase128(byteArrayOutputStream, jLongValue2);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                return der(6, byteArray);
            }
        }
        throw new java.lang.IllegalArgumentException("Invalid object identifier".toString());
    }

    private final void fpEmitBase128(java.io.ByteArrayOutputStream byteArrayOutputStream, long j) {
        byte[] bArr = new byte[10];
        int i = 9;
        bArr[9] = (byte) (j & 127);
        while (true) {
            j >>>= 7;
            if (j != 0) {
                i--;
                bArr[i] = (byte) ((j & 127) | 128);
            } else {
                byteArrayOutputStream.write(bArr, i, 10 - i);
                return;
            }
        }
    }

    private final byte[] der(int tag, byte[] content) {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(content.length + 6);
        byteArrayOutputStream.write(tag);
        if (content.length < 128) {
            byteArrayOutputStream.write(content.length);
        } else {
            int i = 4;
            byte[] bArr = new byte[4];
            for (int length = content.length; length != 0; length >>>= 8) {
                i--;
                bArr[i] = (byte) length;
            }
            int i2 = 4 - i;
            byteArrayOutputStream.write(i2 | 128);
            byteArrayOutputStream.write(bArr, i, i2);
        }
        byteArrayOutputStream.write(content);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    private final byte[] concatenate(byte[]... values) {
        byte[][] bArr = values;
        int length = 0;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(length);
        for (byte[] bArr3 : bArr) {
            byteArrayOutputStream.write(bArr3);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX INFO: compiled from: LockdownPairRecord.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/transport/CertificateMaterialGenerator$DerReader;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "([B)V", "offset", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readConstructed", "expectedTag", "readPositiveInteger", "Ljava/math/BigInteger;", "exhausted", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readValue", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class DerReader {
        private final byte[] bytes;
        private int offset;

        public DerReader(byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
            this.bytes = bArr;
        }

        public final com.shilapi.xcertplay.transport.CertificateMaterialGenerator.DerReader fpScanConstructed(int i) {
            return new com.shilapi.xcertplay.transport.CertificateMaterialGenerator.DerReader(fpScanVal(i));
        }

        public final java.math.BigInteger fpScanPositiveInteger() {
            byte[] bArrFpScanVal = fpScanVal(2);
            if (!(bArrFpScanVal.length == 0)) {
                byte b = bArrFpScanVal[0];
                if ((b & 128) == 0) {
                    if (bArrFpScanVal.length != 1 && b == 0 && (bArrFpScanVal[1] & 128) == 0) {
                        throw new java.lang.IllegalArgumentException("Non-minimal positive DER integer".toString());
                    }
                    return new java.math.BigInteger(bArrFpScanVal);
                }
            }
            throw new java.lang.IllegalArgumentException("Invalid positive DER integer".toString());
        }

        public final boolean fpOpExhausted() {
            return this.offset == this.bytes.length;
        }

        private final byte[] fpScanVal(int i) {
            int i2 = this.offset;
            byte[] bArr = this.bytes;
            if (i2 < bArr.length) {
                int i3 = i2 + 1;
                this.offset = i3;
                if ((bArr[i2] & 255) == i) {
                    if (i3 >= bArr.length) {
                        throw new java.lang.IllegalArgumentException("Missing DER length".toString());
                    }
                    int i4 = i2 + 2;
                    this.offset = i4;
                    byte b = bArr[i3];
                    int i5 = b & 255;
                    if (i5 >= 128) {
                        int i6 = b & 127;
                        if (1 > i6 || i6 >= 5 || i4 + i6 > bArr.length) {
                            throw new java.lang.IllegalArgumentException("Invalid DER length".toString());
                        }
                        if (bArr[i4] == 0) {
                            throw new java.lang.IllegalArgumentException("Non-minimal DER length".toString());
                        }
                        i5 = 0;
                        for (int i7 = 0; i7 < i6; i7++) {
                            byte[] bArr2 = this.bytes;
                            int i8 = this.offset;
                            this.offset = i8 + 1;
                            i5 = (i5 << 8) | (bArr2[i8] & 255);
                        }
                        int iNumberOfLeadingZeros = (39 - java.lang.Integer.numberOfLeadingZeros(i5)) / 8;
                        if (i5 < 128 || i6 != iNumberOfLeadingZeros) {
                            throw new java.lang.IllegalArgumentException("Non-minimal DER length".toString());
                        }
                    }
                    if (i5 >= 0) {
                        int i9 = this.offset;
                        int i10 = i9 + i5;
                        byte[] bArr3 = this.bytes;
                        if (i10 <= bArr3.length) {
                            byte[] bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(bArr3, i9, i9 + i5);
                            this.offset += i5;
                            return bArrCopyOfRange;
                        }
                    }
                    throw new java.lang.IllegalArgumentException("DER value is truncated".toString());
                }
            }
            throw new java.lang.IllegalArgumentException("Unexpected DER tag".toString());
        }
    }
}
