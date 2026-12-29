package com.shilapi.xcertplay.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PcmChannelRemixer.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/media/PcmChannelRemixer;", "", "sourceMask", "", "destinationMask", "<init>", "(II)V", "source", "", "destination", "taps", "", "Lcom/shilapi/xcertplay/media/PcmChannelRemixer$Tap;", "[[Lcom/shilapi/xcertplay/media/PcmChannelRemixer$Tap;", "value", "", "output", "getOutput", "()[B", "process", "input", "offset", "length", "Tap", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class PcmChannelRemixer {
    private final List<Integer> destination;
    private byte[] output;
    private final List<Integer> source;
    private final Tap[][] taps;

    /* JADX INFO: compiled from: PcmChannelRemixer.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/media/PcmChannelRemixer$Tap;", "", "byteOffset", "", "gain", "", "<init>", "(IF)V", "getByteOffset", "()I", "getGain", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final /* data */ class Tap {
        private final int byteOffset;
        private final float gain;

        public static /* synthetic */ Tap copy$default(Tap tap, int i, float f, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = tap.byteOffset;
            }
            if ((i2 & 2) != 0) {
                f = tap.gain;
            }
            return tap.copy(i, f);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getByteOffset() {
            return this.byteOffset;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getGain() {
            return this.gain;
        }

        public final Tap copy(int byteOffset, float gain) {
            return new Tap(byteOffset, gain);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tap)) {
                return false;
            }
            Tap tap = (Tap) other;
            return this.byteOffset == tap.byteOffset && Float.compare(this.gain, tap.gain) == 0;
        }

        public int hashCode() {
            return (Integer.hashCode(this.byteOffset) * 31) + Float.hashCode(this.gain);
        }

        public String toString() {
            return "Tap(byteOffset=" + this.byteOffset + ", gain=" + this.gain + ")";
        }

        public Tap(int i, float f) {
            this.byteOffset = i;
            this.gain = f;
        }

        public final int getByteOffset() {
            return this.byteOffset;
        }

        public final float getGain() {
            return this.gain;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PcmChannelRemixer(int i, int i2) {
        int i3;
        int i4;
        Iterable intRange = new IntRange(2, 31);
        ArrayList arrayList = new ArrayList();
        Iterator it = intRange.iterator();
        while (true) {
            i3 = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if ((i & (1 << ((Number) next).intValue())) != 0) {
                arrayList.add(next);
            }
        }
        this.source = arrayList;
        Iterable intRange2 = new IntRange(2, 31);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : intRange2) {
            if ((i2 & (1 << ((Number) obj).intValue())) != 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        this.destination = arrayList3;
        int i5 = 0;
        this.output = new byte[0];
        if (this.source.isEmpty() || arrayList3.isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int size = arrayList3.size();
        float[][] fArr = new float[size][];
        for (int i6 = 0; i6 < size; i6++) {
            fArr[i6] = new float[this.source.size()];
        }
        Iterator<T> it2 = this.source.iterator();
        int i7 = 0;
        while (it2.hasNext()) {
            int i8 = i7 + 1;
            int iIntValue = ((Number) it2.next()).intValue();
            int iIndexOf = this.destination.indexOf(Integer.valueOf(iIntValue));
            if (iIndexOf >= 0) {
                fArr[iIndexOf][i7] = 1.0f;
                i4 = i5;
            } else {
                int i9 = (iIntValue == 6 || iIntValue == 8 || iIntValue == 11 || iIntValue == 14 || iIntValue == 17 || iIntValue == 20 || iIntValue == 22 || iIntValue == 26) ? i3 : i5;
                i4 = i5;
                int i10 = (iIntValue == 7 || iIntValue == 9 || iIntValue == 12 || iIntValue == 16 || iIntValue == 19 || iIntValue == 21 || iIntValue == 24 || iIntValue == 27) ? i3 : i4;
                if (iIntValue == 20 && this.destination.contains(14) && this.destination.contains(17)) {
                    _init_$add(this, fArr, i7, 14, 0.5f);
                    _init_$add(this, fArr, i7, 17, 0.5f);
                } else if (iIntValue == 21 && this.destination.contains(16) && this.destination.contains(19)) {
                    _init_$add(this, fArr, i7, 16, 0.5f);
                    _init_$add(this, fArr, i7, 19, 0.5f);
                } else if (i9 != 0) {
                    _init_$add(this, fArr, i7, 2, 0.5f);
                } else if (i10 != 0) {
                    _init_$add(this, fArr, i7, 3, 0.5f);
                } else if (iIntValue == 25 && this.destination.contains(5)) {
                    _init_$add(this, fArr, i7, 5, 0.5f);
                } else if (iIntValue == 5 || iIntValue == 25) {
                    _init_$add(this, fArr, i7, 2, 0.25f);
                    _init_$add(this, fArr, i7, 3, 0.25f);
                } else {
                    _init_$add(this, fArr, i7, 2, 0.5f);
                    _init_$add(this, fArr, i7, 3, 0.5f);
                }
            }
            i5 = i4;
            i7 = i8;
            i3 = 1;
        }
        int i11 = i5;
        if (this.destination.size() == 1) {
            IntIterator it3 = ArraysKt.getIndices(fArr[i11]).iterator();
            while (it3.hasNext()) {
                fArr[i11][it3.nextInt()] = 1.0f / this.source.size();
            }
        }
        float[][] fArr2 = fArr;
        if (fArr2.length == 0) {
            throw new NoSuchElementException();
        }
        float fSum = ArraysKt.sum(fArr2[i11]);
        int lastIndex = ArraysKt.getLastIndex(fArr2);
        if (1 <= lastIndex) {
            int i12 = 1;
            while (true) {
                fSum = Math.max(fSum, ArraysKt.sum(fArr2[i12]));
                if (i12 == lastIndex) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(fSum, 1.0f);
        int size2 = this.destination.size();
        Tap[][] tapArr = new Tap[size2][];
        for (int i13 = i11; i13 < size2; i13++) {
            Iterable indices = CollectionsKt.getIndices(this.source);
            ArrayList arrayList4 = new ArrayList();
            IntIterator it4 = indices.iterator();
            while (it4.hasNext()) {
                int iNextInt = it4.nextInt();
                float f = fArr[i13][iNextInt];
                Tap tap = f == 0.0f ? null : new Tap(iNextInt * 2, f / fCoerceAtLeast);
                if (tap != null) {
                    arrayList4.add(tap);
                }
            }
            tapArr[i13] = arrayList4.toArray(new Tap[i11]);
        }
        this.taps = tapArr;
    }

    public final byte[] getOutput() {
        return this.output;
    }

    private static final void _init_$add(PcmChannelRemixer pcmChannelRemixer, float[][] fArr, int i, int i2, float f) {
        Integer numValueOf = Integer.valueOf(pcmChannelRemixer.destination.indexOf(Integer.valueOf(i2)));
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            float[] fArr2 = fArr[numValueOf.intValue()];
            fArr2[i] = fArr2[i] + f;
        }
    }

    public final int process(byte[] input, int offset, int length) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (length % (this.source.size() * 2) != 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int size = length / (this.source.size() * 2);
        int size2 = this.destination.size() * size * 2;
        if (this.output.length < size2) {
            this.output = new byte[size2];
        }
        int size3 = this.source.size() * 2;
        int i = offset;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            for (Tap[] tapArr : this.taps) {
                float gain = 0.0f;
                for (Tap tap : tapArr) {
                    int byteOffset = i + tap.getByteOffset();
                    gain += ((input[byteOffset] & 255) | (input[byteOffset + 1] << 8)) * tap.getGain();
                }
                int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(gain), -32768, 32767);
                byte[] bArr = this.output;
                int i4 = i2 + 1;
                bArr[i2] = (byte) iCoerceIn;
                i2 += 2;
                bArr[i4] = (byte) (iCoerceIn >> 8);
            }
            i += size3;
        }
        return size2;
    }
}
