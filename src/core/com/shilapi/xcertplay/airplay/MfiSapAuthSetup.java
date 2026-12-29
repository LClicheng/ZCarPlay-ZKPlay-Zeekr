package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: MfiSapAuthSetup.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bJ \u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0002J(\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0002J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0002J!\u0010\u0015\u001a\u00020\b2\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0017\"\u00020\bH\u0002¢\u0006\u0002\u0010\u0018J!\u0010\u0019\u001a\u00020\b2\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0017\"\u00020\bH\u0002¢\u0006\u0002\u0010\u0018J%\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001c2\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0017H\u0002¢\u0006\u0002\u0010\u001dJ \u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\bH\u0002J \u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/airplay/MfiSapAuthSetup;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "VERSION", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PUBLIC_KEY_BYTES", "handle", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "body", "mfi", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "buildMfiResponse", "publicKey", "certificate", "encryptedSignature", "buildBaaResponse", "leaf", "baicBlob", "encodeBaaIntermediate", "intermediate", "sha1", "parts", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([[B)[B", "sha256", "digest", "algorithm", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/lang/String;[[B)[B", "aesCtr128", "key", "iv", "data", "putU32", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "target", "offset", "value", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MfiSapAuthSetup {
    public static final com.shilapi.xcertplay.airplay.MfiSapAuthSetup INSTANCE = new com.shilapi.xcertplay.airplay.MfiSapAuthSetup();
    private static final int PUBLIC_KEY_BYTES = 32;
    private static final int VERSION = 1;

    /* JADX INFO: compiled from: MfiSapAuthSetup.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.mfi.MfiCertificateType.values().length];
            try {
                iArr[com.shilapi.xcertplay.mfi.MfiCertificateType.MFI.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.mfi.MfiCertificateType.BAA.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private MfiSapAuthSetup() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final byte[] handle(byte[] body, com.shilapi.xcertplay.mfi.MfiAuthenticator mfi) throws javax.crypto.BadPaddingException, kotlin.NoWhenBranchMatchedException, javax.crypto.NoSuchPaddingException, javax.crypto.IllegalBlockSizeException, java.security.NoSuchAlgorithmException, com.shilapi.xcertplay.mfi.MfiInvalidDataException, java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
        byte[] bArrSha256;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mfi, "mfi");
        if (body.length == 33 && body[0] == 1) {
            byte[] bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(body, 1, body.length);
            com.shilapi.xcertplay.airplay.AirPlayCrypto.X25519KeyPair x25519KeyPairFpOpX25519Generate = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpOpX25519Generate();
            byte[] bArrFpOpX25519Shared = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpOpX25519Shared(x25519KeyPairFpOpX25519Generate.getPrivateKey(), bArrCopyOfRange);
            for (byte b : bArrFpOpX25519Shared) {
                if (b != 0) {
                    byte[] bArrCopyOf = java.util.Arrays.copyOf(fpOpSha1(com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes("AES-KEY"), bArrFpOpX25519Shared), 16);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    byte[] bArrCopyOf2 = java.util.Arrays.copyOf(fpOpSha1(com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes("AES-IV"), bArrFpOpX25519Shared), 16);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(...)");
                    int i = com.shilapi.xcertplay.airplay.MfiSapAuthSetup.WhenMappings.$EnumSwitchMapping$0[mfi.getCertificateType().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        }
                        com.shilapi.xcertplay.mfi.BaaCertificatePair baaCertificatePairBaaCertificates = mfi.baaCertificates();
                        return fpComposeBaaResp(x25519KeyPairFpOpX25519Generate.getPublicKey(), baaCertificatePairBaaCertificates.getLeaf(), fpOpAesCtr128(bArrCopyOf, bArrCopyOf2, mfi.signChallenge(kotlin.collections.ArraysKt.plus(x25519KeyPairFpOpX25519Generate.getPublicKey(), bArrCopyOfRange))), fpPackBaaIntermediate(baaCertificatePairBaaCertificates.getIntermediate()));
                    }
                    byte[] certificate$default = com.shilapi.xcertplay.mfi.MfiAuthenticator.readCertificate$default(mfi, 0, 1, null);
                    if (mfi.protocolMajor() == 2) {
                        bArrSha256 = fpOpSha1(x25519KeyPairFpOpX25519Generate.getPublicKey(), bArrCopyOfRange);
                    } else {
                        bArrSha256 = sha256(x25519KeyPairFpOpX25519Generate.getPublicKey(), bArrCopyOfRange);
                    }
                    return fpComposeMfiResp(x25519KeyPairFpOpX25519Generate.getPublicKey(), certificate$default, fpOpAesCtr128(bArrCopyOf, bArrCopyOf2, mfi.signChallenge(bArrSha256)));
                }
            }
        }
        return null;
    }

    private final byte[] fpComposeMfiResp(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[bArr2.length + 40 + bArr3.length];
        kotlin.collections.ArraysKt.copyInto$default(bArr, bArr4, 0, 0, 0, 12, (java.lang.Object) null);
        fpPlaceU32(bArr4, 32, bArr2.length);
        kotlin.collections.ArraysKt.copyInto$default(bArr2, bArr4, 36, 0, 0, 12, (java.lang.Object) null);
        fpPlaceU32(bArr4, bArr2.length + 36, bArr3.length);
        kotlin.collections.ArraysKt.copyInto$default(bArr3, bArr4, bArr2.length + 40, 0, 0, 12, (java.lang.Object) null);
        return bArr4;
    }

    private final byte[] fpComposeBaaResp(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        byte[] bArr5 = new byte[bArr2.length + 40 + bArr3.length + 4 + bArr4.length];
        kotlin.collections.ArraysKt.copyInto$default(bArr, bArr5, 0, 0, 0, 12, (java.lang.Object) null);
        fpPlaceU32(bArr5, 32, bArr2.length);
        kotlin.collections.ArraysKt.copyInto$default(bArr2, bArr5, 36, 0, 0, 12, (java.lang.Object) null);
        int length = bArr2.length;
        fpPlaceU32(bArr5, 36 + length, bArr3.length);
        int i = length + 40;
        kotlin.collections.ArraysKt.copyInto$default(bArr3, bArr5, i, 0, 0, 12, (java.lang.Object) null);
        int length2 = i + bArr3.length;
        fpPlaceU32(bArr5, length2, bArr4.length);
        kotlin.collections.ArraysKt.copyInto$default(bArr4, bArr5, length2 + 4, 0, 0, 12, (java.lang.Object) null);
        return bArr5;
    }

    private final byte[] fpPackBaaIntermediate(byte[] bArr) {
        byte[] bArr2;
        if (bArr.length <= 32) {
            bArr2 = new byte[]{-31, 68, 98, 97, 73, 67, (byte) (bArr.length + 112)};
        } else if (bArr.length <= 255) {
            bArr2 = new byte[]{-31, 68, 98, 97, 73, 67, -111, (byte) bArr.length};
        } else if (bArr.length <= 65535) {
            bArr2 = new byte[]{-31, 68, 98, 97, 73, 67, -110, (byte) bArr.length, (byte) (bArr.length >>> 8)};
        } else {
            bArr2 = new byte[]{-31, 68, 98, 97, 73, 67, -109, (byte) bArr.length, (byte) (bArr.length >>> 8), (byte) (bArr.length >>> 16), (byte) (bArr.length >>> 24)};
        }
        return kotlin.collections.ArraysKt.plus(bArr2, bArr);
    }

    private final byte[] fpOpSha1(byte[]... bArr) {
        return digest("SHA-1", bArr);
    }

    private final byte[] sha256(byte[]... parts) {
        return digest("SHA-256", parts);
    }

    private final byte[] digest(java.lang.String algorithm, byte[][] parts) throws java.security.NoSuchAlgorithmException {
        java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance(algorithm);
        for (byte[] bArr : parts) {
            messageDigest.update(bArr);
        }
        byte[] bArrDigest = messageDigest.digest();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return bArrDigest;
    }

    private final byte[] fpOpAesCtr128(byte[] bArr, byte[] bArr2, byte[] bArr3) throws javax.crypto.BadPaddingException, javax.crypto.NoSuchPaddingException, javax.crypto.IllegalBlockSizeException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
        javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/CTR/NoPadding");
        cipher.init(1, new javax.crypto.spec.SecretKeySpec(bArr, "AES"), new javax.crypto.spec.IvParameterSpec(bArr2));
        byte[] bArrDoFinal = cipher.doFinal(bArr3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    private final void fpPlaceU32(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >>> 24);
        bArr[i + 1] = (byte) (i2 >>> 16);
        bArr[i + 2] = (byte) (i2 >>> 8);
        bArr[i + 3] = (byte) i2;
    }
}
