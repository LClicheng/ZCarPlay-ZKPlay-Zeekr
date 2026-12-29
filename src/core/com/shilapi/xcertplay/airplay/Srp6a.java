package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: Srp6a.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u0015\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nH\u0000¢\u0006\u0002\b\u0016J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0019J\u0015\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nH\u0000¢\u0006\u0002\b\u001bJ\r\u0010\u001c\u001a\u00020\nH\u0000¢\u0006\u0002\b\u001dJ\r\u0010\u001e\u001a\u00020\nH\u0000¢\u0006\u0002\b\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \f*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/shilapi/xcertplay/airplay/Srp6a;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "SALT_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PRIVATE_BYTES", "random", "Ljava/security/SecureRandom;", "n", "Ljava/math/BigInteger;", "g", "kotlin.jvm.PlatformType", "multiplier", "start", "Lcom/shilapi/xcertplay/airplay/Srp6aSession;", "username", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "password", "toBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "toBytes$shared", "toBigInt", "bytes", "toBigInt$shared", "pad", "pad$shared", "modulus", "modulus$shared", "generator", "generator$shared", "N_HEX", "N_BYTES", "COLON", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Srp6a {
    private static final byte[] COLON;
    public static final com.shilapi.xcertplay.airplay.Srp6a INSTANCE;
    private static final int N_BYTES = 384;
    private static final java.lang.String N_HEX = "FFFFFFFFFFFFFFFFC90FDAA22168C234C4C6628B80DC1CD129024E088A67CC74020BBEA63B139B22514A08798E3404DDEF9519B3CD3A431B302B0A6DF25F14374FE1356D6D51C245E485B576625E7EC6F44C42E9A637ED6B0BFF5CB6F406B7EDEE386BFB5A899FA5AE9F24117C4B1FE649286651ECE45B3DC2007CB8A163BF0598DA48361C55D39A69163FA8FD24CF5F83655D23DCA3AD961C62F356208552BB9ED529077096966D670C354E4ABC9804F1746C08CA18217C32905E462E36CE3BE39E772C180E86039B2783A2EC07A28FB5C55DF06F4C52C9DE2BCBF6955817183995497CEA956AE515D2261898FA051015728E5A8AAAC42DAD33170D04507A33A85521ABDF1CBA64ECFB850458DBEF0A8AEA71575D060C7DB3970F85A6E1E4C7ABF5AE8CDB0933D71E8C94E04A25619DCEE3D2261AD2EE6BF12FFA06D98A0864D87602733EC86A64521F2B18177B200CBBE117577A615D6C770988C0BAD946E208E24FA074E5AB3143DB5BFCE0FD108E4B82D120A93AD2CAFFFFFFFFFFFFFFFF";
    private static final int PRIVATE_BYTES = 32;
    private static final int SALT_BYTES = 16;
    private static final java.math.BigInteger g;
    private static final java.math.BigInteger multiplier;
    private static final java.math.BigInteger n;
    private static final java.security.SecureRandom random;

    private Srp6a() {
    }

    static {
        com.shilapi.xcertplay.airplay.Srp6a srp6a = new com.shilapi.xcertplay.airplay.Srp6a();
        INSTANCE = srp6a;
        random = new java.security.SecureRandom();
        java.math.BigInteger bigInteger = new java.math.BigInteger(N_HEX, 16);
        n = bigInteger;
        java.math.BigInteger bigIntegerValueOf = java.math.BigInteger.valueOf(5L);
        g = bigIntegerValueOf;
        com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE;
        byte[] bytes$shared = srp6a.toBytes$shared(bigInteger);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf, "g");
        multiplier = srp6a.toBigInt$shared(airPlayCrypto.sha512(bytes$shared, srp6a.pad$shared(bigIntegerValueOf)));
        COLON = new byte[]{58};
    }

    public final com.shilapi.xcertplay.airplay.Srp6aSession start(java.lang.String username, java.lang.String password) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(username, "username");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(password, "password");
        byte[] bArr = new byte[16];
        java.security.SecureRandom secureRandom = random;
        secureRandom.nextBytes(bArr);
        byte[] bytes = username.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bytes2 = password.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        java.math.BigInteger bigInt$shared = toBigInt$shared(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.sha512(bArr, com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.sha512(bytes, COLON, bytes2)));
        java.math.BigInteger bigInteger = g;
        java.math.BigInteger bigInteger2 = n;
        java.math.BigInteger bigIntegerModPow = bigInteger.modPow(bigInt$shared, bigInteger2);
        byte[] bArr2 = new byte[32];
        secureRandom.nextBytes(bArr2);
        java.math.BigInteger bigInt$shared2 = toBigInt$shared(bArr2);
        java.math.BigInteger bigInteger3 = multiplier;
        kotlin.jvm.internal.Intrinsics.checkNotNull(bigIntegerModPow);
        java.math.BigInteger bigIntegerMultiply = bigInteger3.multiply(bigIntegerModPow);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
        java.math.BigInteger bigIntegerModPow2 = bigInteger.modPow(bigInt$shared2, bigInteger2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigIntegerModPow2, "modPow(...)");
        java.math.BigInteger bigIntegerAdd = bigIntegerMultiply.add(bigIntegerModPow2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigIntegerAdd, "add(...)");
        java.math.BigInteger bigIntegerMod = bigIntegerAdd.mod(bigInteger2);
        kotlin.jvm.internal.Intrinsics.checkNotNull(bigIntegerMod);
        return new com.shilapi.xcertplay.airplay.Srp6aSession(bArr, bigIntegerMod, bytes, bigIntegerModPow, bigInt$shared2);
    }

    public final byte[] toBytes$shared(java.math.BigInteger value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        if (value.signum() == 0) {
            return new byte[]{0};
        }
        byte[] byteArray = value.toByteArray();
        if (byteArray.length <= 1 || byteArray[0] != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(byteArray);
            return byteArray;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(byteArray);
        return kotlin.collections.ArraysKt.copyOfRange(byteArray, 1, byteArray.length);
    }

    public final java.math.BigInteger toBigInt$shared(byte[] bytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        return new java.math.BigInteger(1, bytes);
    }

    public final byte[] pad$shared(java.math.BigInteger value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        byte[] bytes$shared = toBytes$shared(value);
        if (bytes$shared.length >= N_BYTES) {
            return bytes$shared;
        }
        byte[] bArr = new byte[N_BYTES];
        kotlin.collections.ArraysKt.copyInto$default(bytes$shared, bArr, 384 - bytes$shared.length, 0, 0, 12, (java.lang.Object) null);
        return bArr;
    }

    public final java.math.BigInteger modulus$shared() {
        return n;
    }

    public final java.math.BigInteger generator$shared() {
        java.math.BigInteger bigInteger = g;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigInteger, "g");
        return bigInteger;
    }
}
