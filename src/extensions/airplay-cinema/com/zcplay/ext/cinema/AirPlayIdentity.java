package com.zcplay.ext.cinema;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import org.bouncycastle.crypto.signers.Ed25519Signer;

/* JADX INFO: compiled from: AirPlayMirrorCrypto.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003J\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayIdentity;", "", "ed25519Seed", "", "<init>", "([B)V", "privateKey", "Lorg/bouncycastle/crypto/params/Ed25519PrivateKeyParameters;", "publicKey", "Lorg/bouncycastle/crypto/params/Ed25519PublicKeyParameters;", "kotlin.jvm.PlatformType", "publicKeyBytes", "getPublicKeyBytes", "()[B", "publicKeyHex", "", "getPublicKeyHex", "()Ljava/lang/String;", "signEd25519", "message", "newPairVerifySession", "Lcom/zcplay/ext/cinema/PairVerifySession;", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayIdentity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] ed25519Seed;
    private final Ed25519PrivateKeyParameters privateKey;
    private final Ed25519PublicKeyParameters publicKey;

    public AirPlayIdentity(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "ed25519Seed");
        this.ed25519Seed = bArr;
        Ed25519PrivateKeyParameters ed25519PrivateKeyParameters = new Ed25519PrivateKeyParameters(bArr, 0);
        this.privateKey = ed25519PrivateKeyParameters;
        this.publicKey = ed25519PrivateKeyParameters.generatePublicKey();
    }

    public final byte[] getPublicKeyBytes() {
        byte[] encoded = this.publicKey.getEncoded();
        Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
        return encoded;
    }

    public final String getPublicKeyHex() {
        Companion companion = INSTANCE;
        byte[] encoded = this.publicKey.getEncoded();
        Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
        return companion.bytesToHex(encoded);
    }

    public final byte[] fpStampEd25519(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "message");
        Ed25519Signer ed25519Signer = new Ed25519Signer();
        ed25519Signer.init(true, this.privateKey);
        ed25519Signer.update(bArr, 0, bArr.length);
        byte[] bArrGenerateSignature = ed25519Signer.generateSignature();
        Intrinsics.checkNotNullExpressionValue(bArrGenerateSignature, "generateSignature(...)");
        return bArrGenerateSignature;
    }

    public final PairVerifySession fpNewPairConfirmSess() {
        SecureRandom secureRandom = null;
        return new PairVerifySession(this, secureRandom, 2, secureRandom);
    }

    /* JADX INFO: compiled from: AirPlayMirrorCrypto.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u001f\u0010\n\u001a\u00020\u00072\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\f\"\u00020\u0007¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007J\"\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¨\u0006\u0019"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayIdentity$Companion;", "", "<init>", "()V", "verifyEd25519", "", "publicKey32", "", "message", "signature64", "sha512", "parts", "", "([[B)[B", "deriveSessionAesKey", "rawFairPlayKey16", "ecdhSecret32", "deriveMirrorVideoKeyIv", "Lkotlin/Pair;", "sessionAesKey16", "streamConnectionId", "", "bytesToHex", "", "bytes", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean fpConfirmEd25519(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            Object obj;
            Intrinsics.checkNotNullParameter(bArr, "publicKey32");
            Intrinsics.checkNotNullParameter(bArr2, "message");
            Intrinsics.checkNotNullParameter(bArr3, "signature64");
            if (bArr.length != 32 || bArr3.length != 64) {
                return false;
            }
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                CipherParameters ed25519PublicKeyParameters = new Ed25519PublicKeyParameters(bArr, 0);
                Ed25519Signer ed25519Signer = new Ed25519Signer();
                ed25519Signer.init(false, ed25519PublicKeyParameters);
                ed25519Signer.update(bArr2, 0, bArr2.length);
                obj = Result.constructor-impl(Boolean.valueOf(ed25519Signer.verifySignature(bArr3)));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = false;
            }
            return ((Boolean) obj).booleanValue();
        }

        public final byte[] sha512(byte[]... parts) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(parts, "parts");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");
            for (byte[] bArr : parts) {
                messageDigest.update(bArr);
            }
            byte[] bArrDigest = messageDigest.digest();
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            return bArrDigest;
        }

        public final byte[] fpDeriveSessAesTok(byte[] bArr, byte[] bArr2) {
            Intrinsics.checkNotNullParameter(bArr, "rawFairPlayKey16");
            if (bArr.length != 16) {
                throw new IllegalArgumentException("rawFairPlayKey must be 16 bytes".toString());
            }
            if (bArr2 == null || bArr2.length != 32) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                return bArrCopyOf;
            }
            return ArraysKt.copyOfRange(sha512(bArr, bArr2), 0, 16);
        }

        public final Pair<byte[], byte[]> fpDeriveFlipVisualTokIv(byte[] bArr, long j) {
            Intrinsics.checkNotNullParameter(bArr, "sessionAesKey16");
            if (bArr.length != 16) {
                throw new IllegalArgumentException("sessionAesKey must be 16 bytes".toString());
            }
            String strM = CinemaTheme$$ExternalSyntheticBackport0.m(j, 10);
            Charset charset = StandardCharsets.US_ASCII;
            Intrinsics.checkNotNullExpressionValue(charset, "US_ASCII");
            byte[] bytes = ("AirPlayStreamKey" + strM).getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            Charset charset2 = StandardCharsets.US_ASCII;
            Intrinsics.checkNotNullExpressionValue(charset2, "US_ASCII");
            byte[] bytes2 = ("AirPlayStreamIV" + strM).getBytes(charset2);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            return TuplesKt.to(ArraysKt.copyOfRange(sha512(bytes, bArr), 0, 16), ArraysKt.copyOfRange(sha512(bytes2, bArr), 0, 16));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String bytesToHex(byte[] bytes) {
            StringBuilder sb = new StringBuilder(bytes.length * 2);
            for (byte b : bytes) {
                sb.append("0123456789abcdef".charAt((b >>> 4) & 15));
                sb.append("0123456789abcdef".charAt(b & 15));
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }
}
