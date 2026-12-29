package com.zcplay.ext.cinema;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AirPlayMirrorCrypto.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000bR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zcplay/ext/cinema/MirrorStreamDecryptor;", "", "sessionAesKey16", "", "streamConnectionId", "", "<init>", "([BJ)V", "cipher", "Ljavax/crypto/Cipher;", "decrypt", "", "input", "offset", "length", "output", "outOffset", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MirrorStreamDecryptor {
    private final Cipher cipher;

    public MirrorStreamDecryptor(byte[] bArr, long j) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(bArr, "sessionAesKey16");
        Pair<byte[], byte[]> pairFpDeriveFlipVisualTokIv = AirPlayIdentity.INSTANCE.fpDeriveFlipVisualTokIv(bArr, j);
        byte[] bArr2 = (byte[]) pairFpDeriveFlipVisualTokIv.component1();
        byte[] bArr3 = (byte[]) pairFpDeriveFlipVisualTokIv.component2();
        Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
        Intrinsics.checkNotNullExpressionValue(cipher, "getInstance(...)");
        this.cipher = cipher;
        cipher.init(2, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(bArr3));
    }

    public final int decrypt(byte[] input, int offset, int length, byte[] output, int outOffset) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        if (length <= 0) {
            return 0;
        }
        return this.cipher.update(input, offset, length, output, outOffset);
    }
}
