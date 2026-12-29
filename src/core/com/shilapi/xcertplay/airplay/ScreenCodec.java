package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: ScreenStream.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J&\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007J>\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0007J\u000e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007J\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00142\u0006\u0010\u0012\u001a\u00020\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0007H\u0002J\u0018\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\tH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/airplay/ScreenCodec;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "senderNanos", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "header", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SENDER_TIME_OFFSET", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "decryptFrame", "key", "counter", "body", "bodyOffset", "bodyLength", "nonceScratch", "lengthPrefixedToAnnexB", "payload", "detectConfig", "Lkotlin/Pair;", "Lcom/shilapi/xcertplay/airplay/VideoCodec;", "looksLikeAvcC", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readU16Be", "source", "offset", "TAG_SIZE", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenCodec {
    public static final com.shilapi.xcertplay.airplay.ScreenCodec INSTANCE = new com.shilapi.xcertplay.airplay.ScreenCodec();
    private static final int SENDER_TIME_OFFSET = 8;
    public static final int TAG_SIZE = 16;

    private ScreenCodec() {
    }

    public final long fpOpSenderNanos(byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "header");
        long j = 0;
        if (bArr.length < 16) {
            return 0L;
        }
        for (int i = 7; -1 < i; i--) {
            j = (j << 8) | (((long) bArr[i + 8]) & 255);
        }
        return ((j >>> 32) * 1000000000) + (((j & 4294967295L) * 1000000000) >>> 32);
    }

    public final byte[] fpDecipherSlice(byte[] bArr, long j, byte[] bArr2, byte[] bArr3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "header");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr3, "body");
        return com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpChachaEnterCore(bArr, com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpOpNonce64(j), bArr3, bArr2);
    }

    public final byte[] fpDecipherSliceCore(byte[] bArr, long j, byte[] bArr2, byte[] bArr3, int i, int i2, byte[] bArr4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "header");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr3, "body");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr4, "nonceScratch");
        com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpEmitNonce64(j, bArr4);
        return com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpChachaEnter(bArr, bArr4, bArr3, i, i2, bArr2, 0, bArr2.length);
    }

    public final byte[] fpOpLengthPrefixedToAnnexB(byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "payload");
        if (bArr.length >= 4 && !com.shilapi.xcertplay.airplay.ScreenStreamKt.fpStartsWithLaunchCode(bArr)) {
            int i = 0;
            do {
                int i2 = i + 4;
                if (i2 <= bArr.length) {
                    int iFpScanU32Be = com.shilapi.xcertplay.airplay.ScreenStreamKt.fpScanU32Be(bArr, i);
                    if (iFpScanU32Be <= 0) {
                        break;
                    }
                    i = iFpScanU32Be + i2;
                } else {
                    if (i != bArr.length) {
                        break;
                    }
                    int i3 = 0;
                    while (i3 + 4 <= bArr.length) {
                        int iFpScanU32Be2 = com.shilapi.xcertplay.airplay.ScreenStreamKt.fpScanU32Be(bArr, i3);
                        bArr[i3] = 0;
                        bArr[i3 + 1] = 0;
                        bArr[i3 + 2] = 0;
                        bArr[i3 + 3] = 1;
                        i3 += iFpScanU32Be2 + 4;
                    }
                    break;
                }
            } while (i <= bArr.length);
        }
        return bArr;
    }

    public final kotlin.Pair<com.shilapi.xcertplay.airplay.VideoCodec, byte[]> fpDetectSpec(byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "payload");
        int length = bArr.length - 4;
        if (4 <= length) {
            int i = 4;
            while (true) {
                java.lang.String str = new java.lang.String(bArr, i, 4, kotlin.text.Charsets.US_ASCII);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(str, "hvcC")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(str, "avcC")) {
                        if (i == length) {
                            break;
                        }
                        i++;
                    } else {
                        return kotlin.TuplesKt.to(com.shilapi.xcertplay.airplay.VideoCodec.H264, kotlin.collections.ArraysKt.copyOfRange(bArr, i + 4, bArr.length));
                    }
                } else {
                    return kotlin.TuplesKt.to(com.shilapi.xcertplay.airplay.VideoCodec.H265, kotlin.collections.ArraysKt.copyOfRange(bArr, i + 4, bArr.length));
                }
            }
        }
        return fpOpLooksLikeAvcC(bArr) ? kotlin.TuplesKt.to(com.shilapi.xcertplay.airplay.VideoCodec.H264, bArr) : kotlin.TuplesKt.to(com.shilapi.xcertplay.airplay.VideoCodec.H265, bArr);
    }

    private final boolean fpOpLooksLikeAvcC(byte[] bArr) {
        return bArr.length >= 9 && (bArr[5] & 31) >= 1 && fpScanU16Be(bArr, 6) + 8 <= bArr.length && (bArr[8] & 31) == 7;
    }

    private final int fpScanU16Be(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }
}
