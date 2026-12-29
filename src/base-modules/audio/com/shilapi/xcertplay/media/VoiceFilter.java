package com.shilapi.xcertplay.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: VoiceFilter.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001a\u001bB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003J \u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0002R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/media/VoiceFilter;", "", "sampleRate", "", "channels", "cutoffHz", "", "<init>", "(IID)V", "stages", "", "Lcom/shilapi/xcertplay/media/VoiceFilter$Biquad;", "state", "", "", "[[D", "process", "", "pcm", "", "offset", "length", "highPass", "rate", "cutoff", "q", "Biquad", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class VoiceFilter {
    public static final double DEFAULT_CUTOFF_HZ = 200.0d;
    private final int channels;
    private final List<Biquad> stages;
    private final double[][] state;
    private static final List<Double> BUTTERWORTH_Q = CollectionsKt.listOf(new Double[]{Double.valueOf(0.5411961d), Double.valueOf(1.306563d)});

    /* JADX INFO: compiled from: VoiceFilter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/media/VoiceFilter$Biquad;", "", "b0", "", "b1", "b2", "a1", "a2", "<init>", "(DDDDD)V", "getB0", "()D", "getB1", "getB2", "getA1", "getA2", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final class Biquad {
        private final double a1;
        private final double a2;
        private final double b0;
        private final double b1;
        private final double b2;

        public Biquad(double d, double d2, double d3, double d4, double d5) {
            this.b0 = d;
            this.b1 = d2;
            this.b2 = d3;
            this.a1 = d4;
            this.a2 = d5;
        }

        /* JADX INFO: renamed from: fpFetchA1, reason: from getter */
        public final double getA1() {
            return this.a1;
        }

        /* JADX INFO: renamed from: fpFetchA2, reason: from getter */
        public final double getA2() {
            return this.a2;
        }

        /* JADX INFO: renamed from: fpFetchB0, reason: from getter */
        public final double getB0() {
            return this.b0;
        }

        public final double getB1() {
            return this.b1;
        }

        public final double getB2() {
            return this.b2;
        }
    }

    public VoiceFilter(int i, int i2, double d) {
        this.channels = i2;
        List<Double> list = BUTTERWORTH_Q;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int i3 = i;
            arrayList.add(highPass(i3, d, ((Number) it.next()).doubleValue()));
            i = i3;
        }
        ArrayList arrayList2 = arrayList;
        this.stages = arrayList2;
        int size = arrayList2.size() * this.channels;
        double[][] dArr = new double[size][];
        for (int i4 = 0; i4 < size; i4++) {
            dArr[i4] = new double[4];
        }
        this.state = dArr;
    }

    public /* synthetic */ VoiceFilter(int i, int i2, double d, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? 200.0d : d);
    }

    public final void process(byte[] pcm, int offset, int length) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        char c = 2;
        int i = this.channels * 2;
        int i2 = length / i;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.channels;
            int i5 = 0;
            while (i5 < i4) {
                int i6 = offset + (i3 * i) + (i5 * 2);
                int i7 = i6 + 1;
                double d = (pcm[i7] << 8) | (pcm[i6] & 255);
                int i8 = 0;
                for (Object obj : this.stages) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Biquad biquad = (Biquad) obj;
                    char c2 = c;
                    double[] dArr = this.state[(i8 * this.channels) + i5];
                    double b0 = ((((biquad.getB0() * d) + (biquad.getB1() * dArr[0])) + (biquad.getB2() * dArr[1])) - (biquad.getA1() * dArr[c2])) - (biquad.getA2() * dArr[3]);
                    dArr[1] = dArr[0];
                    dArr[0] = d;
                    dArr[3] = dArr[c2];
                    dArr[c2] = b0;
                    d = b0;
                    i8 = i9;
                    c = c2;
                }
                char c3 = c;
                int iCoerceIn = RangesKt.coerceIn((int) d, -32768, 32767);
                pcm[i6] = (byte) iCoerceIn;
                pcm[i7] = (byte) (iCoerceIn >> 8);
                i5++;
                c = c3;
            }
        }
    }

    private final Biquad highPass(int rate, double cutoff, double q) {
        double d = (6.283185307179586d * cutoff) / ((double) rate);
        double d2 = 2;
        double dSin = Math.sin(d) / (d2 * q);
        double dCos = Math.cos(d);
        double d3 = 1;
        double d4 = d3 + dSin;
        double d5 = d3 + dCos;
        double d6 = (d5 / d2) / d4;
        return new Biquad(d6, (-d5) / d4, d6, (((double) (-2)) * dCos) / d4, (d3 - dSin) / d4);
    }
}
