package com.zcplay.ext.performance;

import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: EngineClips.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\fJ\u0016\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\fR\u0018\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/zcplay/ext/performance/EngineClips;", "", "clips", "", "", "<init>", "([[F)V", "[[F", "event", "at", "", "level", "", "phase", "", "variant", "available", "", "getAvailable", "()Z", "reset", "", "trigger", "type", "Lcom/zcplay/ext/performance/ExhaustEvent;", "strength", "next", "rpm", "load", "Companion", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class EngineClips {
    private int at;
    private final boolean available;
    private final float[][] clips;
    private float[] event;
    private double level;
    private final double[] phase;
    private int variant;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final double[] BASE_RPM = {1200.0d, 3200.0d, 6300.0d};
    private static final List<String> names = CollectionsKt.listOf(new String[]{"shift1", "shift2", "lift1", "lift2", "crackle1", "crackle2", "1200", "3200", "6300"});

    public EngineClips(float[][] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "clips");
        this.clips = fArr;
        this.phase = new double[3];
        boolean z = false;
        for (float[] fArr2 : fArr) {
            if (fArr2 != null) {
                z = true;
                break;
            }
        }
        this.available = z;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final void reset() {
        this.event = null;
        ArraysKt.fill$default(this.phase, 0.0d, 0, 0, 6, (Object) null);
    }

    public final void fpFire(ExhaustEvent exhaustEvent, double d) {
        Intrinsics.checkNotNullParameter(exhaustEvent, "type");
        int iOrdinal = (exhaustEvent.ordinal() - 1) * 2;
        if (iOrdinal < 0) {
            return;
        }
        float[][] fArr = this.clips;
        int i = this.variant;
        this.variant = i + 1;
        float[] fArr2 = fArr[(i & 1) + iOrdinal];
        if (fArr2 == null && (fArr2 = fArr[iOrdinal]) == null) {
            fArr2 = fArr[iOrdinal + 1];
        }
        this.event = fArr2;
        this.at = 0;
        this.level = d;
    }

    public final double next(double rpm, double load) {
        double d;
        float[] fArr = this.event;
        double d2 = 0.0d;
        if (fArr != null) {
            int i = this.at;
            int i2 = i + 1;
            this.at = i2;
            d = ((double) fArr[i]) * this.level * 0.64d;
            if (i2 == fArr.length) {
                this.event = null;
            }
        } else {
            d = 0.0d;
        }
        int i3 = 0;
        while (i3 < 3) {
            float[] fArr2 = this.clips[i3 + 6];
            if (fArr2 != null) {
                double d3 = rpm / BASE_RPM[i3];
                double dCoerceAtLeast = RangesKt.coerceAtLeast(((double) 1) - (Math.abs(d3 - 1.0d) * 1.65d), d2);
                double d4 = this.phase[i3];
                int i4 = (int) d4;
                int i5 = i4 == ArraysKt.getLastIndex(fArr2) ? 0 : i4 + 1;
                float f = fArr2[i4];
                d += (((double) f) + ((d4 - ((double) i4)) * ((double) (fArr2[i5] - f)))) * dCoerceAtLeast * ((0.27d * load) + 0.17d);
                double length = d4 + d3;
                double[] dArr = this.phase;
                if (length >= fArr2.length) {
                    length -= (double) fArr2.length;
                }
                dArr[i3] = length;
            }
            i3++;
            d2 = 0.0d;
        }
        return d;
    }

    /* JADX INFO: compiled from: EngineClips.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0012\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zcplay/ext/performance/EngineClips$Companion;", "", "<init>", "()V", "BASE_RPM", "", "names", "", "", "load", "Lcom/zcplay/ext/performance/EngineClips;", "root", "Ljava/io/File;", "model", "decode", "", "bytes", "", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final EngineClips load(File root, String model) {
            Object obj;
            Intrinsics.checkNotNullParameter(model, "model");
            if (root == null) {
                return null;
            }
            File file = new File(root, "engines/" + model);
            if (!file.isDirectory()) {
                return null;
            }
            int size = EngineClips.names.size();
            float[][] fArr = new float[size][];
            for (int i = 0; i < size; i++) {
                Companion companion = EngineClips.INSTANCE;
                try {
                    Result.Companion companion2 = Result.Companion;
                    File file2 = new File(file, EngineClips.names.get(i) + ".wav");
                    long length = file2.length();
                    obj = Result.constructor-impl((44 > length || length >= 300001) ? null : companion.decode(FilesKt.readBytes(file2)));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                fArr[i] = obj;
            }
            EngineClips engineClips = new EngineClips(fArr);
            if (engineClips.getAvailable()) {
                return engineClips;
            }
            return null;
        }

        public final float[] decode(byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            int length = bytes.length;
            if (44 <= length && length < 300001) {
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN);
                if (byteBufferOrder.getInt(0) == 1179011410 && byteBufferOrder.getInt(8) == 1163280727) {
                    int i = 12;
                    boolean z = false;
                    while (i <= bytes.length - 8) {
                        int i2 = byteBufferOrder.getInt(i);
                        int i3 = byteBufferOrder.getInt(i + 4);
                        int i4 = i + 8;
                        if (i3 < 0 || i3 > bytes.length - i4) {
                            break;
                        }
                        if (i2 == 544501094) {
                            z = i3 >= 16 && byteBufferOrder.getShort(i4) == 1 && byteBufferOrder.getShort(i + 10) == 1 && byteBufferOrder.getInt(i + 12) == 48000 && byteBufferOrder.getShort(i + 22) == 16;
                        }
                        if (i2 == 1635017060 && z && i3 >= 512 && i3 % 2 == 0) {
                            int i5 = i3 / 2;
                            float[] fArr = new float[i5];
                            for (int i6 = 0; i6 < i5; i6++) {
                                fArr[i6] = byteBufferOrder.getShort((i6 * 2) + i4) / 32768.0f;
                            }
                            return fArr;
                        }
                        i = i4 + i3 + (i3 & 1);
                    }
                }
            }
            return null;
        }
    }
}
