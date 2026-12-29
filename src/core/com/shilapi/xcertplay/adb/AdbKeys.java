package com.shilapi.xcertplay.adb;

/* JADX INFO: compiled from: AdbKeys.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0017J\u0018\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/adb/AdbKeys;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DIR", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PRIVATE", "PUBLIC", "KEY_BITS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "NAME", "SHA1_DIGEST_INFO", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "loadExisting", "Ljava/security/KeyPair;", "context", "Landroid/content/Context;", "load", "sign", "token", "key", "Ljava/security/PrivateKey;", "publicKeyMessage", "Ljava/security/PublicKey;", "littleEndian", "value", "Ljava/math/BigInteger;", "size", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdbKeys {
    private static final java.lang.String DIR = "adb";
    private static final int KEY_BITS = 2048;
    private static final java.lang.String NAME = " diplay@headunit";
    private static final java.lang.String PRIVATE = "adbkey.private";
    private static final java.lang.String PUBLIC = "adbkey.public";
    public static final com.shilapi.xcertplay.adb.AdbKeys INSTANCE = new com.shilapi.xcertplay.adb.AdbKeys();
    private static final byte[] SHA1_DIGEST_INFO = {48, 33, 48, 9, 6, 5, 43, 14, 3, 2, 26, 5, 0, 4, 20};

    private AdbKeys() {
    }

    public final synchronized java.security.KeyPair fpPullExisting(android.content.Context context) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.io.File file = new java.io.File(context.getNoBackupFilesDir(), DIR);
        java.io.File file2 = new java.io.File(file, PRIVATE);
        java.io.File file3 = new java.io.File(file, PUBLIC);
        java.lang.Object obj2 = null;
        if (!file2.isFile() || !file3.isFile()) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.adb.AdbKeys adbKeys = this;
            java.security.KeyFactory keyFactory = java.security.KeyFactory.getInstance("RSA");
            obj = kotlin.Result.constructor-impl(new java.security.KeyPair(keyFactory.generatePublic(new java.security.spec.X509EncodedKeySpec(kotlin.io.FilesKt.readBytes(file3))), keyFactory.generatePrivate(new java.security.spec.PKCS8EncodedKeySpec(kotlin.io.FilesKt.readBytes(file2)))));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (!kotlin.Result.isFailure-impl(obj)) {
            obj2 = obj;
        }
        return (java.security.KeyPair) obj2;
    }

    public final synchronized java.security.KeyPair load(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.security.KeyPair keyPairFpPullExisting = fpPullExisting(context);
        if (keyPairFpPullExisting != null) {
            return keyPairFpPullExisting;
        }
        java.io.File file = new java.io.File(context.getNoBackupFilesDir(), DIR);
        java.io.File file2 = new java.io.File(file, PRIVATE);
        java.io.File file3 = new java.io.File(file, PUBLIC);
        java.security.KeyPairGenerator keyPairGenerator = java.security.KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);
        java.security.KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        file.mkdirs();
        byte[] encoded = keyPairGenerateKeyPair.getPrivate().getEncoded();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
        kotlin.io.FilesKt.writeBytes(file2, encoded);
        byte[] encoded2 = keyPairGenerateKeyPair.getPublic().getEncoded();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(encoded2, "getEncoded(...)");
        kotlin.io.FilesKt.writeBytes(file3, encoded2);
        kotlin.jvm.internal.Intrinsics.checkNotNull(keyPairGenerateKeyPair);
        return keyPairGenerateKeyPair;
    }

    public final byte[] sign(byte[] token, java.security.PrivateKey key) throws java.security.NoSuchAlgorithmException, java.security.SignatureException, java.security.InvalidKeyException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        java.security.Signature signature = java.security.Signature.getInstance("NONEwithRSA");
        signature.initSign(key);
        signature.update(kotlin.collections.ArraysKt.plus(SHA1_DIGEST_INFO, token));
        byte[] bArrSign = signature.sign();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrSign, "run(...)");
        return bArrSign;
    }

    public final byte[] fpPublicTokPacket(java.security.PublicKey publicKey) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(publicKey, "key");
        java.security.interfaces.RSAPublicKey rSAPublicKey = (java.security.interfaces.RSAPublicKey) publicKey;
        java.math.BigInteger modulus = rSAPublicKey.getModulus();
        java.math.BigInteger bigIntegerShiftLeft = java.math.BigInteger.ONE.shiftLeft(32);
        java.math.BigInteger bigIntegerSubtract = bigIntegerShiftLeft.subtract(modulus.mod(bigIntegerShiftLeft).modInverse(bigIntegerShiftLeft));
        java.math.BigInteger bigIntegerMod = java.math.BigInteger.ONE.shiftLeft(com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES).mod(modulus);
        java.nio.ByteBuffer byteBufferOrder = java.nio.ByteBuffer.allocate(524).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(64);
        byteBufferOrder.putInt(bigIntegerSubtract.intValue());
        com.shilapi.xcertplay.adb.AdbKeys adbKeys = INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(modulus);
        byteBufferOrder.put(adbKeys.fpOpLittleEndian(modulus, com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK));
        kotlin.jvm.internal.Intrinsics.checkNotNull(bigIntegerMod);
        byteBufferOrder.put(adbKeys.fpOpLittleEndian(bigIntegerMod, com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK));
        byteBufferOrder.putInt(rSAPublicKey.getPublicExponent().intValue());
        byte[] bArrArray = byteBufferOrder.array();
        com.shilapi.xcertplay.compat.Base64Compat base64Compat = com.shilapi.xcertplay.compat.Base64Compat.INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(bArrArray);
        byte[] bytes = (base64Compat.encode(bArrArray) + " diplay@headunit\u0000").getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    private final byte[] fpOpLittleEndian(java.math.BigInteger bigInteger, int i) {
        byte[] byteArray = bigInteger.toByteArray();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        java.util.List listTakeLast = kotlin.collections.ArraysKt.takeLast(byteArray, i);
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int size = (listTakeLast.size() - 1) - i2;
            bArr[i2] = ((java.lang.Number) ((size < 0 || size >= listTakeLast.size()) ? (byte) 0 : listTakeLast.get(size))).byteValue();
        }
        return bArr;
    }
}
