package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: MicrophonePacketizer.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nJ \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J \u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J \u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/airplay/MicrophonePacketizer;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "RTP_HEADER_LEN", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TAG_LEN", "NONCE_LEN", "SEAL_OVERHEAD", "sealPacket", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "key", "payloadType", "counters", "Lcom/shilapi/xcertplay/airplay/MicrophoneCounters;", "body", "samples", "toWirePcm", "pcmLittleEndian", "putU16Be", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "target", "offset", "value", "putU32Be", "putU64Le", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MicrophonePacketizer {
    public static final com.shilapi.xcertplay.airplay.MicrophonePacketizer INSTANCE = new com.shilapi.xcertplay.airplay.MicrophonePacketizer();
    public static final int NONCE_LEN = 8;
    public static final int RTP_HEADER_LEN = 12;
    public static final int SEAL_OVERHEAD = 36;
    public static final int TAG_LEN = 16;

    private MicrophonePacketizer() {
    }

    public final byte[] sealPacket(byte[] key, int payloadType, com.shilapi.xcertplay.airplay.MicrophoneCounters counters, byte[] body, int samples) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(counters, "counters");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
        byte[] bArr = new byte[12];
        bArr[0] = -128;
        bArr[1] = (byte) (payloadType & 127);
        fpPlaceU16Be(bArr, 2, counters.getSequence());
        fpPlaceU32Be(bArr, 4, counters.getTimestamp());
        byte[] bArr2 = new byte[12];
        fpPlaceU64Le(bArr2, 4, counters.getNonce());
        byte[] bArrFpOpChachaSeal = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpOpChachaSeal(key, bArr2, body, kotlin.collections.ArraysKt.copyOfRange(bArr, 4, 12));
        byte[] bArr3 = new byte[bArrFpOpChachaSeal.length + 20];
        kotlin.collections.ArraysKt.copyInto$default(bArr, bArr3, 0, 0, 0, 12, (java.lang.Object) null);
        kotlin.collections.ArraysKt.copyInto$default(bArrFpOpChachaSeal, bArr3, 12, 0, 0, 12, (java.lang.Object) null);
        fpPlaceU64Le(bArr3, bArrFpOpChachaSeal.length + 12, counters.getNonce());
        counters.fpAssignSequence((counters.getSequence() + 1) & 65535);
        counters.setTimestamp(counters.getTimestamp() + samples);
        counters.setNonce(counters.getNonce() + 1);
        return bArr3;
    }

    public final byte[] toWirePcm(byte[] pcmLittleEndian) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pcmLittleEndian, "pcmLittleEndian");
        byte[] bArrCopyOf = java.util.Arrays.copyOf(pcmLittleEndian, pcmLittleEndian.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 >= bArrCopyOf.length) {
                return bArrCopyOf;
            }
            byte b = bArrCopyOf[i];
            bArrCopyOf[i] = bArrCopyOf[i2];
            bArrCopyOf[i2] = b;
            i += 2;
        }
    }

    private final void fpPlaceU16Be(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >>> 8);
        bArr[i + 1] = (byte) i2;
    }

    private final void fpPlaceU32Be(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >>> 24);
        bArr[i + 1] = (byte) (i2 >>> 16);
        bArr[i + 2] = (byte) (i2 >>> 8);
        bArr[i + 3] = (byte) i2;
    }

    private final void fpPlaceU64Le(byte[] bArr, int i, long j) {
        for (int i2 = 0; i2 < 8; i2++) {
            bArr[i + i2] = (byte) j;
            j >>>= 8;
        }
    }
}
