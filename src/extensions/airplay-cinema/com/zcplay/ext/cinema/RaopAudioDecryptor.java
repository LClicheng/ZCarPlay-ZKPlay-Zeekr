package com.zcplay.ext.cinema;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AirPlayMirrorCrypto.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zcplay/ext/cinema/RaopAudioDecryptor;", "", "sessionAesKey16", "", "eiv16", "<init>", "([B[B)V", "keySpec", "Ljavax/crypto/spec/SecretKeySpec;", "ivSpec", "Ljavax/crypto/spec/IvParameterSpec;", "cipher", "Ljavax/crypto/Cipher;", "kotlin.jvm.PlatformType", "decryptPacket", "input", "offset", "", "length", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RaopAudioDecryptor {
    private final Cipher cipher;
    private final IvParameterSpec ivSpec;
    private final SecretKeySpec keySpec;

    public RaopAudioDecryptor(byte[] bArr, byte[] bArr2) {
        Intrinsics.checkNotNullParameter(bArr, "sessionAesKey16");
        Intrinsics.checkNotNullParameter(bArr2, "eiv16");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        this.keySpec = new SecretKeySpec(bArrCopyOf, "AES");
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(...)");
        this.ivSpec = new IvParameterSpec(bArrCopyOf2);
        this.cipher = Cipher.getInstance("AES/CBC/NoPadding");
    }

    public final byte[] fpDecipherPacket(byte[] bArr, int i, int i2) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException, ShortBufferException {
        byte[] bArr2;
        int i3;
        Intrinsics.checkNotNullParameter(bArr, "input");
        byte[] bArr3 = new byte[i2];
        int i4 = (i2 / 16) * 16;
        if (i4 > 0) {
            this.cipher.init(2, this.keySpec, this.ivSpec);
            bArr2 = bArr;
            i3 = i;
            int iDoFinal = this.cipher.doFinal(bArr2, i3, i4, bArr3, 0);
            if (iDoFinal < i4) {
                System.arraycopy(bArr2, i3 + iDoFinal, bArr3, iDoFinal, i4 - iDoFinal);
            }
        } else {
            bArr2 = bArr;
            i3 = i;
        }
        int i5 = i2 - i4;
        if (i5 > 0) {
            System.arraycopy(bArr2, i3 + i4, bArr3, i4, i5);
        }
        return bArr3;
    }
}
