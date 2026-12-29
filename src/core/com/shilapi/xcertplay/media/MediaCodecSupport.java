package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: MediaCodecSupport.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J&\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005J\u000e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u0016\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014J\u0014\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007H\u0002J&\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050!2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0014H\u0002J\u0018\u0010%\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0014H\u0002J\u0018\u0010&\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/shilapi/xcertplay/media/MediaCodecSupport;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "START_CODE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "avcParameterSets", "Lkotlin/Pair;", "codecData", "hevcCodecSpecificData", "toAnnexB", "lengthPrefixed", "isRandomAccess", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "annexB", "codec", "Lcom/shilapi/xcertplay/airplay/VideoCodec;", "adtsFrame", "accessUnit", "sampleRate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "channels", "writeAdtsHeader", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "target", "accessUnitLength", "aacAccessUnit", "rtpPayload", "aacChannelConfiguration", "aacAudioSpecificConfig", "aacFrequencyIndex", "emptySet", "readParameterSets", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "source", "offset", "count", "readU16Be", "readU32Be", "HEVC_FIXED_RECORD_SIZE", "HEVC_ARRAY_COUNT_OFFSET", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MediaCodecSupport {
    private static final int HEVC_ARRAY_COUNT_OFFSET = 22;
    private static final int HEVC_FIXED_RECORD_SIZE = 23;
    public static final com.shilapi.xcertplay.media.MediaCodecSupport INSTANCE = new com.shilapi.xcertplay.media.MediaCodecSupport();
    private static final byte[] START_CODE = {0, 0, 0, 1};

    public final int fpAacFrequencySlot(int i) {
        switch (i) {
            case 7350:
                return 12;
            case 8000:
                return 11;
            case 11025:
                return 10;
            case 12000:
                return 9;
            case 16000:
                return 8;
            case 22050:
                return 7;
            case 24000:
                return 6;
            case 32000:
                return 5;
            case 44100:
                return 4;
            case 48000:
                return 3;
            case 64000:
                return 2;
            case 88200:
                return 1;
            case 96000:
                return 0;
            default:
                return 3;
        }
    }

    private MediaCodecSupport() {
    }

    public final kotlin.Pair<byte[], byte[]> avcParameterSets(byte[] codecData) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codecData, "codecData");
        if (codecData.length < 7) {
            return emptySet();
        }
        java.util.List<byte[]> listFpScanParameterSets = fpScanParameterSets(codecData, 6, codecData[5] & 31);
        java.util.Iterator<T> it = listFpScanParameterSets.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((byte[]) it.next()).length + 2;
        }
        int i = 6 + length;
        if (i >= codecData.length) {
            return emptySet();
        }
        java.util.List<byte[]> listFpScanParameterSets2 = fpScanParameterSets(codecData, length + 7, codecData[i] & 255);
        byte[] bArr = (byte[]) kotlin.collections.CollectionsKt.firstOrNull(listFpScanParameterSets);
        if (bArr == null) {
            bArr = new byte[0];
        }
        byte[] bArr2 = (byte[]) kotlin.collections.CollectionsKt.firstOrNull(listFpScanParameterSets2);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return kotlin.TuplesKt.to(bArr, bArr2);
    }

    public final byte[] hevcCodecSpecificData(byte[] codecData) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codecData, "codecData");
        int length = codecData.length;
        int i = HEVC_FIXED_RECORD_SIZE;
        if (length < HEVC_FIXED_RECORD_SIZE || codecData[0] != 1) {
            return new byte[0];
        }
        int i2 = codecData[22] & 255;
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        for (int i3 = 0; i3 < i2; i3++) {
            if (i >= codecData.length) {
                return new byte[0];
            }
            int i4 = i + 1;
            i += 3;
            if (i > codecData.length) {
                return new byte[0];
            }
            int iFpScanU16Be = INSTANCE.fpScanU16Be(codecData, i4);
            int i5 = 0;
            while (i5 < iFpScanU16Be) {
                int i6 = i + 2;
                if (i6 > codecData.length) {
                    return new byte[0];
                }
                int iFpScanU16Be2 = INSTANCE.fpScanU16Be(codecData, i);
                int i7 = i6 + iFpScanU16Be2;
                if (i7 > codecData.length) {
                    return new byte[0];
                }
                byteArrayOutputStream.write(START_CODE);
                byteArrayOutputStream.write(codecData, i6, iFpScanU16Be2);
                i5++;
                i = i7;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public final byte[] toAnnexB(byte[] lengthPrefixed) {
        int iFpScanU32Be;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lengthPrefixed, "lengthPrefixed");
        int i = 0;
        if (lengthPrefixed.length >= 4 && lengthPrefixed[0] == 0 && lengthPrefixed[1] == 0 && lengthPrefixed[2] == 0 && lengthPrefixed[3] == 1) {
            return lengthPrefixed;
        }
        int i2 = 0;
        int length = 0;
        while (true) {
            int i3 = i2 + 4;
            if (i3 <= lengthPrefixed.length) {
                int iFpScanU32Be2 = fpScanU32Be(lengthPrefixed, i2);
                if (iFpScanU32Be2 <= 0 || iFpScanU32Be2 > lengthPrefixed.length - i3) {
                    break;
                }
                byte[] bArr = START_CODE;
                if (iFpScanU32Be2 > (Integer.MAX_VALUE - length) - bArr.length) {
                    return new byte[0];
                }
                length += bArr.length + iFpScanU32Be2;
                i2 = iFpScanU32Be2 + i3;
            } else {
                if (length == 0 || i2 != lengthPrefixed.length) {
                    return new byte[0];
                }
                byte[] bArr2 = new byte[length];
                int i4 = 0;
                while (true) {
                    int i5 = i + 4;
                    if (i5 > lengthPrefixed.length || (iFpScanU32Be = fpScanU32Be(lengthPrefixed, i)) <= 0 || (i = i5 + iFpScanU32Be) > lengthPrefixed.length) {
                        break;
                    }
                    byte[] bArr3 = START_CODE;
                    kotlin.collections.ArraysKt.copyInto$default(bArr3, bArr2, i4, 0, 0, 12, (java.lang.Object) null);
                    int length2 = i4 + bArr3.length;
                    kotlin.collections.ArraysKt.copyInto(lengthPrefixed, bArr2, length2, i5, i);
                    i4 = length2 + iFpScanU32Be;
                }
                return bArr2;
            }
        }
        return new byte[0];
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d  */
    public final boolean isRandomAccess(byte[] annexB, com.shilapi.xcertplay.airplay.VideoCodec codec) {
        int i;
        int i2;
        int i3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(annexB, "annexB");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codec, "codec");
        int i4 = 0;
        while (true) {
            int i5 = i4 + 3;
            if (i5 >= annexB.length) {
                return false;
            }
            if (annexB[i4] == 0 && annexB[i4 + 1] == 0) {
                byte b = annexB[i4 + 2];
                if (b == 1) {
                    i = 3;
                } else if (b == 0 && annexB[i5] == 1) {
                    i = 4;
                } else {
                    i = 0;
                }
            } else {
                i = 0;
            }
            if (i <= 0 || (i2 = i + i4) >= annexB.length) {
                i4++;
            } else {
                byte b2 = annexB[i2];
                int i6 = b2 & 255;
                if (codec == com.shilapi.xcertplay.airplay.VideoCodec.H264 && (b2 & 31) == 5) {
                    return true;
                }
                if (codec == com.shilapi.xcertplay.airplay.VideoCodec.H265 && i2 + 1 < annexB.length && 16 <= (i3 = (i6 >> 1) & 63) && i3 < 22) {
                    return true;
                }
                i4 = i2;
            }
        }
    }

    public final byte[] adtsFrame(byte[] accessUnit, int sampleRate, int channels) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessUnit, "accessUnit");
        byte[] bArr = new byte[accessUnit.length + 7];
        writeAdtsHeader(bArr, accessUnit.length, sampleRate, channels);
        kotlin.collections.ArraysKt.copyInto$default(accessUnit, bArr, 7, 0, 0, 12, (java.lang.Object) null);
        return bArr;
    }

    public final void writeAdtsHeader(byte[] target, int accessUnitLength, int sampleRate, int channels) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(target, "target");
        int iFpAacFrequencySlot = fpAacFrequencySlot(sampleRate);
        int iFpAacChSpec = fpAacChSpec(channels);
        int i = accessUnitLength + 7;
        target[0] = -1;
        target[1] = -15;
        target[2] = (byte) ((iFpAacFrequencySlot << 2) | 64 | (iFpAacChSpec >>> 2));
        target[3] = (byte) (((iFpAacChSpec & 3) << 6) | (i >>> 11));
        target[4] = (byte) ((i >>> 3) & 255);
        target[5] = (byte) (((i & 7) << 5) | 31);
        target[6] = -4;
    }

    public final byte[] fpOpAacAccessUnit(byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "rtpPayload");
        if (bArr.length < 4) {
            return new byte[0];
        }
        int iFpScanU16Be = fpScanU16Be(bArr, 0);
        if (iFpScanU16Be < 16 || iFpScanU16Be % 16 != 0) {
            return new byte[0];
        }
        int i = (iFpScanU16Be / 8) + 2;
        if (i > bArr.length) {
            return new byte[0];
        }
        int iMin = java.lang.Math.min(((fpScanU16Be(bArr, 2) >> 3) & 8191) + i, bArr.length);
        return iMin <= i ? new byte[0] : kotlin.collections.ArraysKt.copyOfRange(bArr, i, iMin);
    }

    public final int fpAacChSpec(int i) {
        if (1 <= i && i < 7) {
            return i;
        }
        if (i == 8) {
            return 7;
        }
        throw new java.lang.IllegalStateException(("Unsupported AAC channel configuration: " + i).toString());
    }

    public final byte[] aacAudioSpecificConfig(int sampleRate, int channels) {
        int iFpAacFrequencySlot = (fpAacFrequencySlot(sampleRate) << 7) | com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES | (fpAacChSpec(channels) << 3);
        return new byte[]{(byte) (iFpAacFrequencySlot >>> 8), (byte) iFpAacFrequencySlot};
    }

    private final kotlin.Pair<byte[], byte[]> emptySet() {
        return kotlin.TuplesKt.to(new byte[0], new byte[0]);
    }

    private final java.util.List<byte[]> fpScanParameterSets(byte[] bArr, int i, int i2) {
        java.util.ArrayList arrayList = new java.util.ArrayList(i2);
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i + 2;
            if (i4 > bArr.length) {
                break;
            }
            i3++;
            i = fpScanU16Be(bArr, i) + i4;
            if (i > bArr.length) {
                break;
            }
            arrayList.add(kotlin.collections.ArraysKt.copyOfRange(bArr, i4, i));
        }
        return arrayList;
    }

    private final int fpScanU16Be(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    private final int fpScanU32Be(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
