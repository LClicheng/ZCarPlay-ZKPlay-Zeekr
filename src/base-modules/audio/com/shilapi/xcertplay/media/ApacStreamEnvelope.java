package com.shilapi.xcertplay.media;

import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ApacStreamEnvelope.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u00010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u0016\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0005JP\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u001c2\u0006\u0010&\u001a\u00020\u001cJ\u0010\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020\u001cJ3\u0010*\u001a\u00020$2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020$0,2\b\u0010-\u001a\u0004\u0018\u00010\u00052\b\u0010.\u001a\u0004\u0018\u00010\u001c¢\u0006\u0002\u0010/R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/shilapi/xcertplay/media/ApacStreamEnvelope;", "", "<init>", "()V", "KIND_APAC", "", "KIND_AAC_LC", "KIND_LPCM_48K", "KIND_AAC_LC_44K", "KIND_AAC_LC_MONO_48K", "KIND_AAC_LC_MONO_44K", "MAGIC_0", "", "MAGIC_1", "MAGIC_2", "MAGIC_3", "HEADER_BYTES", "isAacKind", "", "kind", "aacSampleRate", "aacChannels", "aacKindFor", "sampleRate", "channels", "kindLabel", "", "packIntoRtp", "", "sequence", "timestamp", "", "formatIndex", "trimStartFrames", "trimEndFrames", "soundCheckGain", "", "cookie", "audio", "unpackFromRtp", "Lcom/shilapi/xcertplay/media/ApacStreamEnvelope$Unpacked;", "rtp", "computeSoundCheckGain", "setupTargets", "", "mediaKind", "loudnessBytes", "(Ljava/util/Map;Ljava/lang/Integer;[B)F", "Unpacked", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class ApacStreamEnvelope {
    private static final int HEADER_BYTES = 16;
    public static final ApacStreamEnvelope INSTANCE = new ApacStreamEnvelope();
    public static final int KIND_AAC_LC = 2;
    public static final int KIND_AAC_LC_44K = 4;
    public static final int KIND_AAC_LC_MONO_44K = 6;
    public static final int KIND_AAC_LC_MONO_48K = 5;
    public static final int KIND_APAC = 1;
    public static final int KIND_LPCM_48K = 3;
    private static final byte MAGIC_0 = 90;
    private static final byte MAGIC_1 = 65;
    private static final byte MAGIC_2 = 80;
    private static final byte MAGIC_3 = 49;

    public final int aacKindFor(int sampleRate, int channels) {
        if (sampleRate == 44100 && channels == 1) {
            return 6;
        }
        if (sampleRate == 44100) {
            return 4;
        }
        return channels == 1 ? 5 : 2;
    }

    public final int aacSampleRate(int kind) {
        return (kind == 4 || kind == 6) ? 44100 : 48000;
    }

    public final int fpOpAacChannels(int i) {
        return (i == 5 || i == 6) ? 1 : 2;
    }

    public final boolean isAacKind(int kind) {
        return kind == 2 || kind == 4 || kind == 5 || kind == 6;
    }

    private ApacStreamEnvelope() {
    }

    public final String kindLabel(int kind) {
        if (kind == 1) {
            return "APAC";
        }
        if (kind == 3) {
            return "LPCM_48K";
        }
        if (kind == 4) {
            return "AAC_LC_44K";
        }
        if (kind == 5) {
            return "AAC_LC_MONO_48K";
        }
        if (kind == 6) {
            return "AAC_LC_MONO_44K";
        }
        return "AAC_LC";
    }

    /* JADX INFO: compiled from: ApacStreamEnvelope.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0010\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/media/ApacStreamEnvelope$Unpacked;", "", "kind", "", "formatIndex", "trimStartFrames", "trimEndFrames", "soundCheckGain", "", "cookie", "", "payloadOffset", "payloadLength", "<init>", "(IIIIF[BII)V", "getKind", "()I", "getFormatIndex", "getTrimStartFrames", "getTrimEndFrames", "getSoundCheckGain", "()F", "getCookie", "()[B", "getPayloadOffset", "getPayloadLength", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final class Unpacked {
        private final byte[] cookie;
        private final int formatIndex;
        private final int kind;
        private final int payloadLength;
        private final int payloadOffset;
        private final float soundCheckGain;
        private final int trimEndFrames;
        private final int trimStartFrames;

        public Unpacked(int i, int i2, int i3, int i4, float f, byte[] bArr, int i5, int i6) {
            this.kind = i;
            this.formatIndex = i2;
            this.trimStartFrames = i3;
            this.trimEndFrames = i4;
            this.soundCheckGain = f;
            this.cookie = bArr;
            this.payloadOffset = i5;
            this.payloadLength = i6;
        }

        public final int getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: fpFetchShapeSlot, reason: from getter */
        public final int getFormatIndex() {
            return this.formatIndex;
        }

        /* JADX INFO: renamed from: fpFetchClipLaunchFrames, reason: from getter */
        public final int getTrimStartFrames() {
            return this.trimStartFrames;
        }

        /* JADX INFO: renamed from: fpFetchClipEndFrames, reason: from getter */
        public final int getTrimEndFrames() {
            return this.trimEndFrames;
        }

        /* JADX INFO: renamed from: fpFetchSoundAuditGain, reason: from getter */
        public final float getSoundCheckGain() {
            return this.soundCheckGain;
        }

        public final byte[] getCookie() {
            return this.cookie;
        }

        /* JADX INFO: renamed from: fpFetchPayloadOffset, reason: from getter */
        public final int getPayloadOffset() {
            return this.payloadOffset;
        }

        /* JADX INFO: renamed from: fpFetchPayloadLength, reason: from getter */
        public final int getPayloadLength() {
            return this.payloadLength;
        }
    }

    public final byte[] packIntoRtp(int sequence, long timestamp, int kind, int formatIndex, int trimStartFrames, int trimEndFrames, float soundCheckGain, byte[] cookie, byte[] audio) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(audio, "audio");
        byte[] bArr2 = cookie == null ? new byte[0] : cookie;
        if (bArr2.length > 65535) {
            throw new IllegalArgumentException("APAP cookie exceeds 64 KiB".toString());
        }
        byte[] bArr3 = new byte[bArr2.length + 28 + audio.length];
        bArr3[0] = -128;
        bArr3[1] = 96;
        bArr3[2] = (byte) (sequence >>> 8);
        bArr3[3] = (byte) sequence;
        for (int i = 0; i < 4; i++) {
            bArr3[i + 4] = (byte) (timestamp >>> (24 - (i * 8)));
        }
        bArr3[12] = MAGIC_0;
        bArr3[13] = MAGIC_1;
        bArr3[14] = MAGIC_2;
        bArr3[15] = MAGIC_3;
        bArr3[16] = (byte) kind;
        bArr3[17] = (byte) RangesKt.coerceIn(formatIndex, 0, 255);
        int iCoerceIn = RangesKt.coerceIn(trimStartFrames, 0, 65535);
        bArr3[18] = (byte) (iCoerceIn >>> 8);
        bArr3[19] = (byte) iCoerceIn;
        int iCoerceIn2 = RangesKt.coerceIn(trimEndFrames, 0, 65535);
        bArr3[20] = (byte) (iCoerceIn2 >>> 8);
        bArr3[21] = (byte) iCoerceIn2;
        int iFloatToRawIntBits = Float.floatToRawIntBits(soundCheckGain);
        bArr3[22] = (byte) (iFloatToRawIntBits >>> 24);
        bArr3[23] = (byte) (iFloatToRawIntBits >>> 16);
        bArr3[24] = (byte) (iFloatToRawIntBits >>> 8);
        bArr3[25] = (byte) iFloatToRawIntBits;
        bArr3[26] = (byte) (bArr2.length >>> 8);
        bArr3[27] = (byte) bArr2.length;
        int length = 28;
        if (bArr2.length == 0) {
            bArr = bArr3;
        } else {
            byte[] bArr4 = bArr2;
            bArr = bArr3;
            ArraysKt.copyInto$default(bArr4, bArr, 28, 0, 0, 12, (Object) null);
            length = 28 + bArr4.length;
        }
        ArraysKt.copyInto$default(audio, bArr, length, 0, 0, 12, (Object) null);
        return bArr;
    }

    public final Unpacked fpOpUnpackFromRtp(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "rtp");
        if (bArr.length < 28 || bArr[12] != 90 || bArr[13] != 65 || bArr[14] != 80 || bArr[15] != 49) {
            return null;
        }
        int i = bArr[16] & 255;
        int i2 = bArr[17] & 255;
        int i3 = ((bArr[18] & 255) << 8) | (bArr[19] & 255);
        int i4 = ((bArr[20] & 255) << 8) | (bArr[21] & 255);
        float fIntBitsToFloat = Float.intBitsToFloat(((bArr[23] & 255) << 16) | ((bArr[22] & 255) << 24) | ((bArr[24] & 255) << 8) | (bArr[25] & 255));
        if (Math.abs(fIntBitsToFloat) > Float.MAX_VALUE || fIntBitsToFloat < 0.0f) {
            fIntBitsToFloat = 1.0f;
        }
        float f = fIntBitsToFloat;
        int i5 = ((bArr[26] & 255) << 8) | (bArr[27] & 255);
        int i6 = i5 + 28;
        if (i6 > bArr.length) {
            return null;
        }
        return new Unpacked(i, i2, i3, i4, f, i5 > 0 ? ArraysKt.copyOfRange(bArr, 28, i6) : null, i6, bArr.length - i6);
    }

    public final float computeSoundCheckGain(Map<Integer, Float> setupTargets, Integer mediaKind, byte[] loudnessBytes) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(setupTargets, "setupTargets");
        if (loudnessBytes != null && loudnessBytes.length >= 12 && !setupTargets.isEmpty()) {
            Float f = mediaKind != null ? setupTargets.get(mediaKind) : null;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                Float f2 = setupTargets.get(1);
                if (f2 != null) {
                    fFloatValue = f2.floatValue();
                }
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(loudnessBytes);
            float f3 = byteBufferWrap.getFloat();
            float f4 = byteBufferWrap.getFloat();
            float f5 = byteBufferWrap.getFloat();
            if (Math.abs(f3) <= Float.MAX_VALUE && Math.abs(f4) <= Float.MAX_VALUE && Math.abs(f5) <= Float.MAX_VALUE) {
                float fMin = fFloatValue - f3;
                if (fMin > 0.0f) {
                    fMin = Math.min(fMin, RangesKt.coerceAtLeast((-1.0f) - f5, 0.0f));
                }
                return (float) Math.pow(10.0d, Math.min(Math.floor(fMin + 0.5f), 20.0d) / 20.0d);
            }
        }
        return 1.0f;
    }
}
