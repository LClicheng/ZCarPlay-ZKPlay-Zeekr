package com.zcplay.ext.cinema;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.bouncycastle.crypto.params.X25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.X25519PublicKeyParameters;

/* JADX INFO: compiled from: AirPlayMirrorCrypto.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\tJ\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/zcplay/ext/cinema/PairVerifySession;", "", "identity", "Lcom/zcplay/ext/cinema/AirPlayIdentity;", "random", "Ljava/security/SecureRandom;", "<init>", "(Lcom/zcplay/ext/cinema/AirPlayIdentity;Ljava/security/SecureRandom;)V", "serverEphemeralPub", "", "clientEphemeralPub", "clientEd25519Pub", "ctrCipher", "Ljavax/crypto/Cipher;", "value", "ecdhSecret", "getEcdhSecret", "()[B", "", "isVerified", "()Z", "handlePairVerify", "body", "handleStage1", "handleStage2", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PairVerifySession {
    private byte[] clientEd25519Pub;
    private byte[] clientEphemeralPub;
    private Cipher ctrCipher;
    private volatile byte[] ecdhSecret;
    private final AirPlayIdentity identity;
    private volatile boolean isVerified;
    private final SecureRandom random;
    private byte[] serverEphemeralPub;

    public PairVerifySession(AirPlayIdentity airPlayIdentity, SecureRandom secureRandom) {
        Intrinsics.checkNotNullParameter(airPlayIdentity, "identity");
        Intrinsics.checkNotNullParameter(secureRandom, "random");
        this.identity = airPlayIdentity;
        this.random = secureRandom;
    }

    public /* synthetic */ PairVerifySession(AirPlayIdentity airPlayIdentity, SecureRandom secureRandom, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(airPlayIdentity, (i & 2) != 0 ? new SecureRandom() : secureRandom);
    }

    /* JADX INFO: renamed from: fpFetchEcdhSecret, reason: from getter */
    public final byte[] getEcdhSecret() {
        return this.ecdhSecret;
    }

    /* JADX INFO: renamed from: fpVerifyVerified, reason: from getter */
    public final boolean getIsVerified() {
        return this.isVerified;
    }

    public final byte[] fpProcessPairConfirm(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "body");
        if (bArr.length < 68) {
            return null;
        }
        int i = bArr[0] & 255;
        if (i == 0) {
            return fpProcessStage2(bArr);
        }
        if (i != 1) {
            return null;
        }
        return fpProcessStage1(bArr);
    }

    private final byte[] fpProcessStage1(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArr, 4, 36);
        byte[] bArrCopyOfRange2 = ArraysKt.copyOfRange(bArr, 36, 68);
        this.clientEphemeralPub = bArrCopyOfRange;
        this.clientEd25519Pub = bArrCopyOfRange2;
        X25519PrivateKeyParameters x25519PrivateKeyParameters = new X25519PrivateKeyParameters(this.random);
        byte[] encoded = x25519PrivateKeyParameters.generatePublicKey().getEncoded();
        this.serverEphemeralPub = encoded;
        byte[] bArr2 = new byte[32];
        x25519PrivateKeyParameters.generateSecret(new X25519PublicKeyParameters(bArrCopyOfRange, 0), bArr2, 0);
        this.ecdhSecret = bArr2;
        AirPlayIdentity.Companion companion = AirPlayIdentity.INSTANCE;
        Charset charset = StandardCharsets.US_ASCII;
        Intrinsics.checkNotNullExpressionValue(charset, "US_ASCII");
        byte[] bytes = "Pair-Verify-AES-Key".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrCopyOfRange3 = ArraysKt.copyOfRange(companion.sha512(bytes, bArr2), 0, 16);
        AirPlayIdentity.Companion companion2 = AirPlayIdentity.INSTANCE;
        Charset charset2 = StandardCharsets.US_ASCII;
        Intrinsics.checkNotNullExpressionValue(charset2, "US_ASCII");
        byte[] bytes2 = "Pair-Verify-AES-IV".getBytes(charset2);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        byte[] bArrCopyOfRange4 = ArraysKt.copyOfRange(companion2.sha512(bytes2, bArr2), 0, 16);
        Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
        cipher.init(1, new SecretKeySpec(bArrCopyOfRange3, "AES"), new IvParameterSpec(bArrCopyOfRange4));
        this.ctrCipher = cipher;
        byte[] bArr3 = new byte[64];
        System.arraycopy(encoded, 0, bArr3, 0, 32);
        System.arraycopy(bArrCopyOfRange, 0, bArr3, 32, 32);
        byte[] bArrUpdate = cipher.update(this.identity.fpStampEd25519(bArr3));
        if (bArrUpdate == null) {
            bArrUpdate = new byte[0];
        }
        byte[] bArr4 = new byte[96];
        System.arraycopy(encoded, 0, bArr4, 0, 32);
        System.arraycopy(bArrUpdate, 0, bArr4, 32, RangesKt.coerceAtMost(bArrUpdate.length, 64));
        return bArr4;
    }

    private final byte[] fpProcessStage2(byte[] bArr) {
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        byte[] bArrUpdate;
        Cipher cipher = this.ctrCipher;
        if (cipher == null || (bArr2 = this.serverEphemeralPub) == null || (bArr3 = this.clientEphemeralPub) == null || (bArr4 = this.clientEd25519Pub) == null || (bArrUpdate = cipher.update(ArraysKt.copyOfRange(bArr, 4, 68))) == null) {
            return null;
        }
        byte[] bArr5 = new byte[64];
        System.arraycopy(bArr3, 0, bArr5, 0, 32);
        System.arraycopy(bArr2, 0, bArr5, 32, 32);
        if (!AirPlayIdentity.INSTANCE.fpConfirmEd25519(bArr4, bArr5, bArrUpdate)) {
            return null;
        }
        this.isVerified = true;
        return new byte[0];
    }
}
