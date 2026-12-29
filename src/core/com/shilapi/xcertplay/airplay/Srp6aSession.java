package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: Srp6a.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/airplay/Srp6aSession;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "salt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "publicKeyB", "Ljava/math/BigInteger;", "identifier", "verifier", "privateExponent", "<init>", "([BLjava/math/BigInteger;[BLjava/math/BigInteger;Ljava/math/BigInteger;)V", "getSalt", "()[B", "publicKey", "getPublicKey", "verify", "Lcom/shilapi/xcertplay/airplay/Srp6aResult;", "publicKeyA", "clientProof", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Srp6aSession {
    private final byte[] identifier;
    private final java.math.BigInteger privateExponent;
    private final java.math.BigInteger publicKeyB;
    private final byte[] salt;
    private final java.math.BigInteger verifier;

    public Srp6aSession(byte[] bArr, java.math.BigInteger bigInteger, byte[] bArr2, java.math.BigInteger bigInteger2, java.math.BigInteger bigInteger3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "salt");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bigInteger, "publicKeyB");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "identifier");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bigInteger2, "verifier");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bigInteger3, "privateExponent");
        this.salt = bArr;
        this.publicKeyB = bigInteger;
        this.identifier = bArr2;
        this.verifier = bigInteger2;
        this.privateExponent = bigInteger3;
    }

    public final byte[] getSalt() {
        return this.salt;
    }

    public final byte[] getPublicKey() {
        return com.shilapi.xcertplay.airplay.Srp6a.INSTANCE.pad$shared(this.publicKeyB);
    }

    public final com.shilapi.xcertplay.airplay.Srp6aResult verify(byte[] publicKeyA, byte[] clientProof) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(publicKeyA, "publicKeyA");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clientProof, "clientProof");
        java.math.BigInteger bigInt$shared = com.shilapi.xcertplay.airplay.Srp6a.INSTANCE.toBigInt$shared(publicKeyA);
        java.math.BigInteger bigIntegerModulus$shared = com.shilapi.xcertplay.airplay.Srp6a.INSTANCE.modulus$shared();
        if (bigInt$shared.mod(bigIntegerModulus$shared).signum() == 0) {
            return new com.shilapi.xcertplay.airplay.Srp6aResult(false, null, null, 6, null);
        }
        java.math.BigInteger bigIntegerModPow = this.verifier.modPow(com.shilapi.xcertplay.airplay.Srp6a.INSTANCE.toBigInt$shared(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.sha512(com.shilapi.xcertplay.airplay.Srp6a.INSTANCE.pad$shared(bigInt$shared), com.shilapi.xcertplay.airplay.Srp6a.INSTANCE.pad$shared(this.publicKeyB))), bigIntegerModulus$shared);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigIntegerModPow, "modPow(...)");
        java.math.BigInteger bigIntegerMultiply = bigInt$shared.multiply(bigIntegerModPow);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
        java.math.BigInteger bigIntegerModPow2 = bigIntegerMultiply.mod(bigIntegerModulus$shared).modPow(this.privateExponent, bigIntegerModulus$shared);
        com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE;
        com.shilapi.xcertplay.airplay.Srp6a srp6a = com.shilapi.xcertplay.airplay.Srp6a.INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(bigIntegerModPow2);
        byte[] bArrSha512 = airPlayCrypto.sha512(srp6a.toBytes$shared(bigIntegerModPow2));
        byte[] bArrSha513 = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.sha512(com.shilapi.xcertplay.airplay.Srp6a.INSTANCE.toBytes$shared(bigIntegerModulus$shared));
        byte[] bArrSha514 = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.sha512(com.shilapi.xcertplay.airplay.Srp6a.INSTANCE.toBytes$shared(com.shilapi.xcertplay.airplay.Srp6a.INSTANCE.generator$shared()));
        byte[] bArr = new byte[bArrSha513.length];
        int length = bArrSha513.length;
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (bArrSha513[i] ^ bArrSha514[i]);
        }
        return !java.util.Arrays.equals(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.sha512(bArr, com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.sha512(this.identifier), this.salt, com.shilapi.xcertplay.airplay.Srp6a.INSTANCE.pad$shared(bigInt$shared), com.shilapi.xcertplay.airplay.Srp6a.INSTANCE.pad$shared(this.publicKeyB), bArrSha512), clientProof) ? new com.shilapi.xcertplay.airplay.Srp6aResult(false, null, null, 6, null) : new com.shilapi.xcertplay.airplay.Srp6aResult(true, bArrSha512, com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.sha512(com.shilapi.xcertplay.airplay.Srp6a.INSTANCE.pad$shared(bigInt$shared), clientProof, bArrSha512));
    }
}
