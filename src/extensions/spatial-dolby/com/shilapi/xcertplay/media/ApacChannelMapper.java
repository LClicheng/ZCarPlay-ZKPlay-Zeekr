package com.shilapi.xcertplay.media;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ApacChannelMapper.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001+B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0003H\u0000¢\u0006\u0002\b$J\u0006\u0010%\u001a\u00020&J\u001e\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006,"}, d2 = {"Lcom/shilapi/xcertplay/media/ApacChannelMapper;", "", "sourceChannels", "", "layoutTag", "bitmap", "numDescriptions", "labels", "", "<init>", "(IIII[B)V", "getSourceChannels", "()I", "androidMask", "getAndroidMask", "outputChannels", "getOutputChannels", "directSourceForDest", "", "isIdentityPermutation", "", "mixMatrix", "", "", "[[F", "sourceLayout", "Lcom/shilapi/xcertplay/media/ApacChannelMapper$Companion$SourceLayout;", "directPermutation", "getDirectPermutation$ext_spatial_dolby", "()[I", "value", "output", "getOutput", "()[B", "ensureOutputCapacity", "bytes", "ensureOutputCapacity$ext_spatial_dolby", "channelOrderDiagnostic", "", "process", "pcmIn", "frameOffset", "frameCount", "Companion", "ext-spatial-dolby"}, k = ApacNative.EXPECTED_API_VERSION, mv = {ApacChannelMapper.FL, ApacChannelMapper.FL, 0}, xi = 48)
public final class ApacChannelMapper {
    private final int androidMask;
    private final int[] directSourceForDest;
    private final boolean isIdentityPermutation;
    private final float[][] mixMatrix;
    private byte[] output;
    private final int outputChannels;
    private final int sourceChannels;
    private final Companion.SourceLayout sourceLayout;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int FL = 2;
    private static final int FR = 3;
    private static final int FC = 4;
    private static final int LFE = 5;
    private static final int BL = 6;
    private static final int BR = 7;
    private static final int FLC = 8;
    private static final int FRC = 9;
    private static final int SL = 11;
    private static final int SR = 12;
    private static final int TFL = 14;
    private static final int TFR = 16;
    private static final int TSL = 20;
    private static final int TSR = 21;
    private static final int TBL = 17;
    private static final int TBR = 19;
    private static final int FWL = 26;
    private static final int FWR = 27;
    private static final int BC = 10;
    private static final int LFE2 = 25;
    private static final int TFC = 15;
    private static final int TC = 13;
    private static final int TBC = 18;
    private static final int BFL = 22;
    private static final int BFR = 24;
    private static final int BFC = 23;
    private static final Map<Integer, int[]> KNOWN_TAG_POSITIONS = MapsKt.mapOf(new Pair[]{TuplesKt.to(6553601, new int[]{FL}), TuplesKt.to(6619138, new int[]{FL, FR}), TuplesKt.to(7929862, new int[]{FL, FR, FC, LFE, BL, BR}), TuplesKt.to(7995398, new int[]{FL, FR, BL, BR, FC, LFE}), TuplesKt.to(8060934, new int[]{FL, FC, FR, BL, BR, LFE}), TuplesKt.to(8126470, new int[]{FC, FL, FR, BL, BR, LFE}), TuplesKt.to(8257544, new int[]{FL, FR, FC, LFE, BL, BR, FLC, FRC}), TuplesKt.to(8323080, new int[]{FC, FLC, FRC, FL, FR, BL, BR, LFE}), TuplesKt.to(8388616, new int[]{FL, FR, FC, LFE, SL, SR, BL, BR}), TuplesKt.to(11993096, new int[]{FC, FL, FR, SL, SR, BL, BR, LFE}), TuplesKt.to(12058632, new int[]{FC, FL, FR, BL, BR, TFL, TFR, LFE}), TuplesKt.to(12713992, new int[]{FL, FR, FC, LFE, BL, BR, TSL, TSR}), TuplesKt.to(12779530, new int[]{FL, FR, FC, LFE, BL, BR, TFL, TFR, TBL, TBR}), TuplesKt.to(12845066, new int[]{FL, FR, FC, LFE, SL, SR, BL, BR, TSL, TSR}), TuplesKt.to(12582924, new int[]{FL, FR, FC, LFE, SL, SR, BL, BR, TFL, TFR, TBL, TBR}), TuplesKt.to(12648464, new int[]{FL, FR, FC, LFE, SL, SR, BL, BR, FWL, FWR, TFL, TFR, TSL, TSR, TBL, TBR}), TuplesKt.to(12910606, new int[]{FL, FR, FC, LFE, SL, SR, BL, BR, FWL, FWR, TFL, TFR, TBL, TBR}), TuplesKt.to(12124184, new int[]{FL, FR, FC, LFE, BL, BR, FLC, FRC, BC, LFE2, SL, SR, TFL, TFR, TFC, TC, TBL, TBR, TSL, TSR, TBC, BFL, BFR, BFC})});
    private static final int[] DEFAULT_CANONICAL_ORDER = {FL, FR, FC, LFE, SL, SR, BL, BR, FWL, FWR, TFL, TFR, TSL, TSR, TBL, TBR, FLC, FRC, BC, TFC, TC, TBC, BFL, BFR, BFC, LFE2};

    public ApacChannelMapper(int i, int i2, int i3, int i4, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "labels");
        this.sourceChannels = i;
        int i5 = 1;
        boolean z = true;
        if (1 > i || i >= 65) {
            throw new IllegalArgumentException(("Invalid APAC channel count: " + i).toString());
        }
        Companion.SourceLayout sourceLayoutResolveSourceSpeakerBits = INSTANCE.resolveSourceSpeakerBits(i, i2, i3, i4, bArr);
        this.sourceLayout = sourceLayoutResolveSourceSpeakerBits;
        this.output = new byte[0];
        int[] bits = sourceLayoutResolveSourceSpeakerBits.getBits();
        int i6 = 0;
        for (int i7 : bits) {
            i6 |= 1 << i7;
        }
        i6 = i6 == 0 ? this.sourceChannels == 1 ? FC : SR : i6;
        this.androidMask = i6;
        Iterable intRange = new IntRange(FL, 30);
        ArrayList arrayList = new ArrayList();
        for (Object obj : intRange) {
            if (((1 << ((Number) obj).intValue()) & i6) != 0) {
                arrayList.add(obj);
            }
        }
        int[] intArray = CollectionsKt.toIntArray(arrayList);
        int length = intArray.length;
        this.outputChannels = length;
        if (length == this.sourceChannels) {
            int[] iArr = new int[length];
            int length2 = intArray.length;
            for (int i8 = 0; i8 < length2; i8++) {
                int i9 = intArray[i8];
                int length3 = bits.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length3) {
                        i10 = -1;
                        break;
                    } else if (bits[i10] == i9) {
                        break;
                    } else {
                        i10++;
                    }
                }
                iArr[i8] = i10;
            }
            this.directSourceForDest = iArr;
            for (int i11 = 0; i11 < length; i11++) {
                if (iArr[i11] != i11) {
                    z = false;
                    break;
                }
            }
            this.isIdentityPermutation = z;
            this.mixMatrix = null;
            return;
        }
        this.directSourceForDest = null;
        this.isIdentityPermutation = false;
        float[][] fArr = new float[length][];
        for (int i12 = 0; i12 < length; i12++) {
            fArr[i12] = new float[this.sourceChannels];
        }
        int i13 = this.sourceChannels;
        for (int i14 = 0; i14 < i13; i14++) {
            int iIndexOf = ArraysKt.indexOf(intArray, bits[i14]);
            if (iIndexOf >= 0) {
                float[] fArr2 = fArr[iIndexOf];
                fArr2[i14] = fArr2[i14] + 1.0f;
            } else if (intArray.length >= FL) {
                float[] fArr3 = fArr[0];
                fArr3[i14] = fArr3[i14] + 0.5f;
                float[] fArr4 = fArr[1];
                fArr4[i14] = fArr4[i14] + 0.5f;
            } else {
                float[] fArr5 = fArr[0];
                fArr5[i14] = fArr5[i14] + 1.0f;
            }
        }
        float[][] fArr6 = fArr;
        if (fArr6.length == 0) {
            throw new NoSuchElementException();
        }
        float fSum = ArraysKt.sum(fArr6[0]);
        int lastIndex = ArraysKt.getLastIndex(fArr6);
        if (1 <= lastIndex) {
            while (true) {
                fSum = Math.max(fSum, ArraysKt.sum(fArr6[i5]));
                if (i5 == lastIndex) {
                    break;
                } else {
                    i5++;
                }
            }
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(fSum, 1.0f);
        if (fCoerceAtLeast > 1.0f) {
            int length4 = fArr6.length;
            for (int i15 = 0; i15 < length4; i15++) {
                float[] fArr7 = fArr[i15];
                int length5 = fArr7.length;
                for (int i16 = 0; i16 < length5; i16++) {
                    fArr7[i16] = fArr7[i16] / fCoerceAtLeast;
                }
            }
        }
        this.mixMatrix = fArr;
    }

    public final int getSourceChannels() {
        return this.sourceChannels;
    }

    public final int getAndroidMask() {
        return this.androidMask;
    }

    public final int getOutputChannels() {
        return this.outputChannels;
    }

    /* JADX INFO: renamed from: getDirectPermutation$ext_spatial_dolby, reason: from getter */
    public final int[] getDirectSourceForDest() {
        return this.directSourceForDest;
    }

    public final byte[] getOutput() {
        return this.output;
    }

    public final byte[] ensureOutputCapacity$ext_spatial_dolby(int bytes) {
        if (bytes > this.output.length) {
            this.output = new byte[bytes];
        }
        return this.output;
    }

    public final String channelOrderDiagnostic() {
        return "orderSource=" + this.sourceLayout.getOrigin() + " sourcePositions=" + ArraysKt.joinToString$default(this.sourceLayout.getBits(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + " outputPositions=" + CollectionsKt.joinToString$default(CollectionsKt.sorted(ArraysKt.distinct(this.sourceLayout.getBits())), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public final int process(byte[] pcmIn, int frameOffset, int frameCount) {
        Intrinsics.checkNotNullParameter(pcmIn, "pcmIn");
        int i = 0;
        if (frameCount <= 0) {
            return 0;
        }
        int i2 = this.outputChannels * frameCount * FL;
        if (this.output.length < i2) {
            this.output = new byte[i2];
        }
        int[] iArr = this.directSourceForDest;
        if (iArr != null) {
            if (this.isIdentityPermutation) {
                System.arraycopy(pcmIn, this.sourceChannels * frameOffset * FL, this.output, 0, i2);
                return i2;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < frameCount; i4++) {
                int i5 = (frameOffset + i4) * this.sourceChannels;
                int i6 = this.outputChannels;
                for (int i7 = 0; i7 < i6; i7++) {
                    int i8 = (iArr[i7] + i5) * FL;
                    byte[] bArr = this.output;
                    int i9 = i3 + 1;
                    bArr[i3] = pcmIn[i8];
                    i3 += FL;
                    bArr[i9] = pcmIn[i8 + 1];
                }
            }
        } else {
            float[][] fArr = this.mixMatrix;
            if (fArr == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            float[][] fArr2 = fArr;
            int i10 = 0;
            int i11 = 0;
            while (i10 < frameCount) {
                int i12 = (frameOffset + i10) * this.sourceChannels;
                int length = fArr2.length;
                int i13 = i;
                while (i13 < length) {
                    float[] fArr3 = fArr2[i13];
                    int i14 = this.sourceChannels;
                    float f = 0.0f;
                    for (int i15 = i; i15 < i14; i15++) {
                        float f2 = fArr3[i15];
                        if (f2 != 0.0f) {
                            int i16 = (i12 + i15) * FL;
                            f += ((short) ((pcmIn[i16] & 255) | (pcmIn[i16 + 1] << 8))) * f2;
                        }
                    }
                    int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(f), -32768, 32767);
                    byte[] bArr2 = this.output;
                    int i17 = i11 + 1;
                    bArr2[i11] = (byte) iCoerceIn;
                    i11 += FL;
                    bArr2[i17] = (byte) (iCoerceIn >> FLC);
                    i13++;
                    i = 0;
                }
                i10++;
                i = 0;
            }
        }
        return i2;
    }

    /* JADX INFO: compiled from: ApacChannelMapper.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010$\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u00012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005H\u0002J \u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/shilapi/xcertplay/media/ApacChannelMapper$Companion;", "", "<init>", "()V", "FL", "", "FR", "FC", "LFE", "BL", "BR", "FLC", "FRC", "BC", "SL", "SR", "TC", "TFL", "TFC", "TFR", "TBL", "TBC", "TBR", "TSL", "TSR", "BFL", "BFC", "BFR", "LFE2", "FWL", "FWR", "KNOWN_TAG_POSITIONS", "", "", "DEFAULT_CANONICAL_ORDER", "resolveSourceSpeakerBits", "Lcom/shilapi/xcertplay/media/ApacChannelMapper$Companion$SourceLayout;", "channels", "layoutTag", "bitmap", "numDescriptions", "labels", "", "coreAudioBitmapBitToAndroid", "bit", "coreAudioLabelToAndroidBit", "label", "hasRearPair", "", "slotIndex", "SourceLayout", "ext-spatial-dolby"}, k = ApacNative.EXPECTED_API_VERSION, mv = {ApacChannelMapper.FL, ApacChannelMapper.FL, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: ApacChannelMapper.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/media/ApacChannelMapper$Companion$SourceLayout;", "", "bits", "", "origin", "", "<init>", "([ILjava/lang/String;)V", "getBits", "()[I", "getOrigin", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ext-spatial-dolby"}, k = ApacNative.EXPECTED_API_VERSION, mv = {ApacChannelMapper.FL, ApacChannelMapper.FL, 0}, xi = 48)
        private static final /* data */ class SourceLayout {
            private final int[] bits;
            private final String origin;

            public static /* synthetic */ SourceLayout copy$default(SourceLayout sourceLayout, int[] iArr, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    iArr = sourceLayout.bits;
                }
                if ((i & ApacChannelMapper.FL) != 0) {
                    str = sourceLayout.origin;
                }
                return sourceLayout.copy(iArr, str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int[] getBits() {
                return this.bits;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getOrigin() {
                return this.origin;
            }

            public final SourceLayout copy(int[] bits, String origin) {
                Intrinsics.checkNotNullParameter(bits, "bits");
                Intrinsics.checkNotNullParameter(origin, "origin");
                return new SourceLayout(bits, origin);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SourceLayout)) {
                    return false;
                }
                SourceLayout sourceLayout = (SourceLayout) other;
                return Intrinsics.areEqual(this.bits, sourceLayout.bits) && Intrinsics.areEqual(this.origin, sourceLayout.origin);
            }

            public int hashCode() {
                return (Arrays.hashCode(this.bits) * 31) + this.origin.hashCode();
            }

            public String toString() {
                return "SourceLayout(bits=" + Arrays.toString(this.bits) + ", origin=" + this.origin + ")";
            }

            public SourceLayout(int[] iArr, String str) {
                Intrinsics.checkNotNullParameter(iArr, "bits");
                Intrinsics.checkNotNullParameter(str, "origin");
                this.bits = iArr;
                this.origin = str;
            }

            public final int[] getBits() {
                return this.bits;
            }

            public final String getOrigin() {
                return this.origin;
            }
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final SourceLayout resolveSourceSpeakerBits(int channels, int layoutTag, int bitmap, int numDescriptions, byte[] labels) {
            int[] iArr;
            int[] iArrCopyOf;
            int[] iArr2 = (int[]) ApacChannelMapper.KNOWN_TAG_POSITIONS.get(Integer.valueOf(layoutTag));
            if (iArr2 != null) {
                if (iArr2.length != channels) {
                    iArr2 = null;
                }
                if (iArr2 != null) {
                    return new SourceLayout(iArr2, "tag");
                }
            }
            int i = 0;
            boolean z = true;
            if (layoutTag == 65536 && bitmap != 0) {
                ArrayList arrayList = new ArrayList(channels);
                for (int i2 = 0; i2 < ApacChannelMapper.FWL; i2++) {
                    if (((1 << i2) & bitmap) != 0) {
                        arrayList.add(Integer.valueOf(coreAudioBitmapBitToAndroid(i2)));
                    }
                }
                if (arrayList.size() == channels) {
                    return new SourceLayout(CollectionsKt.toIntArray(arrayList), "bitmap");
                }
            }
            if (numDescriptions >= channels && labels.length >= channels) {
                int[] iArr3 = new int[channels];
                Iterable iterableUntil = RangesKt.until(0, channels);
                if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
                    IntIterator it = iterableUntil.iterator();
                    do {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                    } while (!SetsKt.setOf(new Integer[]{33, 34}).contains(Integer.valueOf(labels[it.nextInt()] & 255)));
                } else {
                    z = false;
                    break;
                }
                while (i < channels) {
                    iArr3[i] = coreAudioLabelToAndroidBit(labels[i] & 255, z, i);
                    i++;
                }
                return new SourceLayout(iArr3, "descriptions");
            }
            if (channels == 1) {
                iArr = new int[]{ApacChannelMapper.FL};
            } else {
                if (channels == ApacChannelMapper.FL) {
                    iArr = new int[]{ApacChannelMapper.FL, ApacChannelMapper.FR};
                } else if (channels == ApacChannelMapper.BL) {
                    int[] iArr4 = (int[]) MapsKt.getValue(ApacChannelMapper.KNOWN_TAG_POSITIONS, 7929862);
                    iArrCopyOf = Arrays.copyOf(iArr4, iArr4.length);
                    Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                } else if (channels == ApacChannelMapper.FLC) {
                    int[] iArr5 = (int[]) MapsKt.getValue(ApacChannelMapper.KNOWN_TAG_POSITIONS, 12713992);
                    iArrCopyOf = Arrays.copyOf(iArr5, iArr5.length);
                    Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                } else if (channels == ApacChannelMapper.BC) {
                    int[] iArr6 = (int[]) MapsKt.getValue(ApacChannelMapper.KNOWN_TAG_POSITIONS, 12779530);
                    iArrCopyOf = Arrays.copyOf(iArr6, iArr6.length);
                    Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                } else if (channels == ApacChannelMapper.SR) {
                    int[] iArr7 = (int[]) MapsKt.getValue(ApacChannelMapper.KNOWN_TAG_POSITIONS, 12582924);
                    iArrCopyOf = Arrays.copyOf(iArr7, iArr7.length);
                    Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                } else if (channels == ApacChannelMapper.TFL) {
                    int[] iArr8 = (int[]) MapsKt.getValue(ApacChannelMapper.KNOWN_TAG_POSITIONS, 12910606);
                    iArrCopyOf = Arrays.copyOf(iArr8, iArr8.length);
                    Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                } else if (channels == ApacChannelMapper.TFR) {
                    int[] iArr9 = (int[]) MapsKt.getValue(ApacChannelMapper.KNOWN_TAG_POSITIONS, 12648464);
                    iArrCopyOf = Arrays.copyOf(iArr9, iArr9.length);
                    Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                } else if (channels == ApacChannelMapper.BFR) {
                    int[] iArr10 = (int[]) MapsKt.getValue(ApacChannelMapper.KNOWN_TAG_POSITIONS, 12124184);
                    iArrCopyOf = Arrays.copyOf(iArr10, iArr10.length);
                    Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                } else {
                    iArrCopyOf = new int[channels];
                    while (i < channels) {
                        iArrCopyOf[i] = ApacChannelMapper.DEFAULT_CANONICAL_ORDER[i % ApacChannelMapper.DEFAULT_CANONICAL_ORDER.length];
                        i++;
                    }
                }
                return new SourceLayout(iArrCopyOf, "inferred-from-count");
            }
            iArrCopyOf = iArr;
            return new SourceLayout(iArrCopyOf, "inferred-from-count");
        }

        private final int coreAudioBitmapBitToAndroid(int bit) {
            switch (bit) {
                case 0:
                    return ApacChannelMapper.FL;
                case ApacNative.EXPECTED_API_VERSION /* 1 */:
                    return ApacChannelMapper.FR;
                case ApacChannelMapper.FL /* 2 */:
                    return ApacChannelMapper.FC;
                case ApacChannelMapper.FR /* 3 */:
                    return ApacChannelMapper.LFE;
                case ApacChannelMapper.FC /* 4 */:
                    return ApacChannelMapper.BL;
                case ApacChannelMapper.LFE /* 5 */:
                    return ApacChannelMapper.BR;
                case ApacChannelMapper.BL /* 6 */:
                    return ApacChannelMapper.FLC;
                case ApacChannelMapper.BR /* 7 */:
                    return ApacChannelMapper.FRC;
                case ApacChannelMapper.FLC /* 8 */:
                    return ApacChannelMapper.BC;
                case ApacChannelMapper.FRC /* 9 */:
                    return ApacChannelMapper.SL;
                case ApacChannelMapper.BC /* 10 */:
                    return ApacChannelMapper.SR;
                case ApacChannelMapper.SL /* 11 */:
                    return ApacChannelMapper.TC;
                case ApacChannelMapper.SR /* 12 */:
                    return ApacChannelMapper.TFL;
                case ApacChannelMapper.TC /* 13 */:
                    return ApacChannelMapper.TFC;
                case ApacChannelMapper.TFL /* 14 */:
                    return ApacChannelMapper.TFR;
                case ApacChannelMapper.TFC /* 15 */:
                    return ApacChannelMapper.TBL;
                case ApacChannelMapper.TFR /* 16 */:
                    return ApacChannelMapper.TBC;
                case ApacChannelMapper.TBL /* 17 */:
                    return ApacChannelMapper.TBR;
                default:
                    return ApacChannelMapper.DEFAULT_CANONICAL_ORDER[bit % ApacChannelMapper.DEFAULT_CANONICAL_ORDER.length];
            }
        }

        private final int coreAudioLabelToAndroidBit(int label, boolean hasRearPair, int slotIndex) {
            switch (label) {
                case ApacNative.EXPECTED_API_VERSION /* 1 */:
                    return ApacChannelMapper.FL;
                case ApacChannelMapper.FL /* 2 */:
                    return ApacChannelMapper.FR;
                case ApacChannelMapper.FR /* 3 */:
                    return ApacChannelMapper.FC;
                case ApacChannelMapper.FC /* 4 */:
                    return ApacChannelMapper.LFE;
                case ApacChannelMapper.LFE /* 5 */:
                    return hasRearPair ? ApacChannelMapper.SL : ApacChannelMapper.BL;
                case ApacChannelMapper.BL /* 6 */:
                    return hasRearPair ? ApacChannelMapper.SR : ApacChannelMapper.BR;
                case ApacChannelMapper.BR /* 7 */:
                    return ApacChannelMapper.FLC;
                case ApacChannelMapper.FLC /* 8 */:
                    return ApacChannelMapper.FRC;
                case ApacChannelMapper.FRC /* 9 */:
                    return ApacChannelMapper.BC;
                case ApacChannelMapper.BC /* 10 */:
                    return ApacChannelMapper.SL;
                case ApacChannelMapper.SL /* 11 */:
                    return ApacChannelMapper.SR;
                case ApacChannelMapper.SR /* 12 */:
                    return ApacChannelMapper.TC;
                case ApacChannelMapper.TC /* 13 */:
                    return ApacChannelMapper.TFL;
                case ApacChannelMapper.TFL /* 14 */:
                    return ApacChannelMapper.TFC;
                case ApacChannelMapper.TFC /* 15 */:
                    return ApacChannelMapper.TFR;
                case ApacChannelMapper.TFR /* 16 */:
                    return ApacChannelMapper.TBL;
                case ApacChannelMapper.TBL /* 17 */:
                    return ApacChannelMapper.TBC;
                case ApacChannelMapper.TBC /* 18 */:
                    return ApacChannelMapper.TBR;
                default:
                    switch (label) {
                        case 33:
                            return ApacChannelMapper.BL;
                        case 34:
                            return ApacChannelMapper.BR;
                        case 35:
                            return ApacChannelMapper.FWL;
                        case 36:
                            return ApacChannelMapper.FWR;
                        case 37:
                            return ApacChannelMapper.LFE2;
                        default:
                            switch (label) {
                                case 44:
                                    return ApacChannelMapper.TFL;
                                case 45:
                                    return ApacChannelMapper.TFC;
                                case 46:
                                    return ApacChannelMapper.TFR;
                                default:
                                    switch (label) {
                                        case 49:
                                            return ApacChannelMapper.TSL;
                                        case 50:
                                            return ApacChannelMapper.TC;
                                        case 51:
                                            return ApacChannelMapper.TSR;
                                        case 52:
                                            return ApacChannelMapper.TBL;
                                        case 53:
                                            return ApacChannelMapper.TBC;
                                        case 54:
                                            return ApacChannelMapper.TBR;
                                        case 55:
                                            return ApacChannelMapper.BFL;
                                        case 56:
                                            return ApacChannelMapper.BFC;
                                        case 57:
                                            return ApacChannelMapper.BFR;
                                        default:
                                            return ApacChannelMapper.DEFAULT_CANONICAL_ORDER[slotIndex % ApacChannelMapper.DEFAULT_CANONICAL_ORDER.length];
                                    }
                            }
                    }
            }
        }
    }
}
