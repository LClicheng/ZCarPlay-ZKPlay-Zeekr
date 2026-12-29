package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Ntb16Codec.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0005J.\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000fJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00172\u0006\u0010\u0018\u001a\u00020\u000fJ$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J-\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J \u0010 \u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J\u0018\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0018\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ntb16Codec;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "NTH16_SIG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "NDP16_SIG", "NTH_LENGTH", "NDP_LENGTH", "DATAGRAM_INDEX", "USB_PACKET_SIZE", "MAX_ENTRIES_PER_BLOCK", "encodedMaxSize", "frameLength", "build", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frame", "sequence", "buildInto", "offset", "length", "target", "parse", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "block", "ranges", "out", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ranges$shared", "putU16", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "putU32", "readU16", "source", "readU32", "MAX_DATAGRAM_BYTES", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Ntb16Codec {
    private static final int DATAGRAM_INDEX = 28;
    public static final com.shilapi.xcertplay.transport.Ntb16Codec INSTANCE = new com.shilapi.xcertplay.transport.Ntb16Codec();
    private static final int MAX_DATAGRAM_BYTES = 65507;
    public static final int MAX_ENTRIES_PER_BLOCK = 256;
    public static final int NDP16_SIG = 810369870;
    private static final int NDP_LENGTH = 16;
    public static final int NTH16_SIG = 1213023054;
    private static final int NTH_LENGTH = 12;
    private static final int USB_PACKET_SIZE = 512;

    public final int fpEncodedMaxDim(int i) {
        return i + 29;
    }

    private Ntb16Codec() {
    }

    public final byte[] build(byte[] frame, int sequence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        if (frame.length == 0) {
            throw new java.lang.IllegalArgumentException("frame must not be empty".toString());
        }
        if (frame.length > MAX_DATAGRAM_BYTES) {
            throw new java.lang.IllegalArgumentException("frame exceeds the NTB16 length field".toString());
        }
        if (sequence < 0 || sequence >= 65536) {
            throw new java.lang.IllegalArgumentException("sequence must fit in u16".toString());
        }
        int length = frame.length;
        int i = length + 28;
        if (i % 512 == 0) {
            i = length + 29;
        }
        byte[] bArr = new byte[i];
        fpComposeInto(frame, 0, frame.length, sequence, bArr);
        return bArr;
    }

    public final int fpComposeInto(byte[] bArr, int i, int i2, int i3, byte[] bArr2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "frame");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "target");
        if (i2 <= 0) {
            throw new java.lang.IllegalArgumentException("frame must not be empty".toString());
        }
        if (i < 0 || i > bArr.length - i2) {
            throw new java.lang.IllegalArgumentException("frame range is outside the source buffer".toString());
        }
        if (i2 > MAX_DATAGRAM_BYTES) {
            throw new java.lang.IllegalArgumentException("frame exceeds the NTB16 length field".toString());
        }
        if (i3 < 0 || i3 >= 65536) {
            throw new java.lang.IllegalArgumentException("sequence must fit in u16".toString());
        }
        int i4 = i2 + 28;
        boolean z = i4 % 512 == 0;
        int i5 = z ? i2 + 29 : i4;
        if (bArr2.length < i5) {
            throw new java.lang.IllegalArgumentException("target buffer too small for NTB16 block".toString());
        }
        fpPlaceU32(bArr2, 0, NTH16_SIG);
        fpPlaceU16(bArr2, 4, 12);
        fpPlaceU16(bArr2, 6, i3);
        fpPlaceU16(bArr2, 8, i4);
        fpPlaceU16(bArr2, 10, 12);
        fpPlaceU32(bArr2, 12, NDP16_SIG);
        fpPlaceU16(bArr2, 16, 16);
        fpPlaceU16(bArr2, 18, 0);
        fpPlaceU16(bArr2, 20, 28);
        fpPlaceU16(bArr2, 22, i2);
        fpPlaceU16(bArr2, 24, 0);
        fpPlaceU16(bArr2, 26, 0);
        kotlin.collections.ArraysKt.copyInto(bArr, bArr2, 28, i, i2 + i);
        if (z) {
            bArr2[i4] = 0;
        }
        return i5;
    }

    public final java.util.List<byte[]> parse(byte[] block) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(block, "block");
        return parse(block, 0, block.length);
    }

    public final java.util.List<byte[]> parse(byte[] block, int offset, int length) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(block, "block");
        int[] iArr = new int[512];
        int iRanges$shared = ranges$shared(block, offset, length, iArr);
        java.util.ArrayList arrayList = new java.util.ArrayList(iRanges$shared);
        for (int i = 0; i < iRanges$shared; i++) {
            int i2 = i * 2;
            int i3 = iArr[i2];
            arrayList.add(kotlin.collections.ArraysKt.copyOfRange(block, i3, iArr[i2 + 1] + i3));
        }
        return arrayList;
    }

    public final int ranges$shared(byte[] block, int offset, int length, int[] out) {
        com.shilapi.xcertplay.transport.Ntb16Codec ntb16Codec = this;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(block, "block");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        if (out.length < 512) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (offset < 0 || length < 0 || offset > block.length - length) {
            throw new java.lang.IllegalArgumentException("NTB16 range is outside the source buffer".toString());
        }
        int i = offset + length;
        int i2 = 0;
        if (length < 12 || readU32(block, offset) != 1213023054) {
            return 0;
        }
        int iFpScanU16 = ntb16Codec.fpScanU16(block, offset + 10) + offset;
        int i3 = -1;
        java.util.HashSet hashSet = null;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (iFpScanU16 != 0 && iFpScanU16 >= offset && iFpScanU16 + 12 <= i) {
            if (i3 < 0) {
                i3 = iFpScanU16;
            } else {
                if (hashSet == null) {
                    hashSet = new java.util.HashSet(4);
                    hashSet.add(java.lang.Integer.valueOf(i3));
                }
                if (!hashSet.add(java.lang.Integer.valueOf(iFpScanU16))) {
                    return i2;
                }
            }
            if ((ntb16Codec.readU32(block, iFpScanU16) & 16777215) != 5063502) {
                break;
            }
            int iFpScanU17 = ntb16Codec.fpScanU16(block, iFpScanU16 + 4);
            int iFpScanU18 = ntb16Codec.fpScanU16(block, iFpScanU16 + 6);
            int i7 = iFpScanU16 + 8;
            int iMin = java.lang.Math.min(iFpScanU16 + iFpScanU17, i);
            while (true) {
                int i8 = i7 + 4;
                if (i8 > iMin) {
                    break;
                }
                int iFpScanU19 = ntb16Codec.fpScanU16(block, i7);
                int iFpScanU110 = ntb16Codec.fpScanU16(block, i7 + 2);
                if (iFpScanU19 == 0 || iFpScanU110 == 0) {
                    break;
                }
                i5++;
                int i9 = i2;
                if (i5 > 256) {
                    return i9;
                }
                int i10 = offset + iFpScanU19;
                int i11 = i10 + iFpScanU110;
                if (i10 >= offset && i10 <= i && i11 <= i) {
                    i6 += iFpScanU110;
                    if (i6 > length) {
                        return i9;
                    }
                    int i12 = i4 + 1;
                    out[i4] = i10;
                    i4 += 2;
                    out[i12] = iFpScanU110;
                }
                ntb16Codec = this;
                i7 = i8;
                i2 = i9;
            }
            int i13 = i2;
            iFpScanU16 = iFpScanU18 == 0 ? i13 : offset + iFpScanU18;
            ntb16Codec = this;
            i2 = i13;
        }
        return i4 / 2;
    }

    private final void fpPlaceU16(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) i2;
        bArr[i + 1] = (byte) (i2 >>> 8);
    }

    private final void fpPlaceU32(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) i2;
        bArr[i + 1] = (byte) (i2 >>> 8);
        bArr[i + 2] = (byte) (i2 >>> 16);
        bArr[i + 3] = (byte) (i2 >>> 24);
    }

    private final int fpScanU16(byte[] bArr, int i) {
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
    }

    private final int readU32(byte[] source, int offset) {
        return ((source[offset + 3] & 255) << 24) | (source[offset] & 255) | ((source[offset + 1] & 255) << 8) | ((source[offset + 2] & 255) << 16);
    }
}
