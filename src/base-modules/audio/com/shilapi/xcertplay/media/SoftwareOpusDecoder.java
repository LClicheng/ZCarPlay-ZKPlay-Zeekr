package com.shilapi.xcertplay.media;

import java.io.Closeable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.concentus.OpusDecoder;

/* JADX INFO: compiled from: SoftwareOpusDecoder.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0017\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0015J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J\b\u0010\u0019\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/media/SoftwareOpusDecoder;", "Ljava/io/Closeable;", "sampleRate", "", "channels", "onError", "Lkotlin/Function1;", "", "", "<init>", "(IILkotlin/jvm/functions/Function1;)V", "decoder", "Lorg/concentus/OpusDecoder;", "samples", "", "reportedFailures", "available", "", "getAvailable", "()Z", "decode", "", "packet", "reportFailure", "error", "close", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class SoftwareOpusDecoder implements Closeable {
    private final int channels;
    private OpusDecoder decoder;
    private final Function1<Throwable, Unit> onError;
    private int reportedFailures;
    private final int sampleRate;
    private final short[] samples;

    /* JADX WARN: Multi-variable type inference failed */
    public SoftwareOpusDecoder(int i, int i2, Function1<? super Throwable, Unit> function1) {
        Object obj;
        Intrinsics.checkNotNullParameter(function1, "onError");
        this.sampleRate = i;
        this.channels = i2;
        this.onError = function1;
        try {
            Result.Companion companion = Result.Companion;
            SoftwareOpusDecoder softwareOpusDecoder = this;
            obj = Result.constructor-impl(new OpusDecoder(this.sampleRate, this.channels));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.decoder = (OpusDecoder) (Result.isFailure-impl(obj) ? null : obj);
        this.samples = new short[RangesKt.coerceAtLeast((this.sampleRate * 120) / MediaAudioBuffer.MOST_STABLE_MILLIS, 1) * RangesKt.coerceIn(this.channels, 1, 2)];
    }

    public /* synthetic */ SoftwareOpusDecoder(int i, int i2, Function1 function1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? new Function1() { // from class: com.shilapi.xcertplay.media.SoftwareOpusDecoder$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return SoftwareOpusDecoder._init_$lambda$0((Throwable) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "it");
        return Unit.INSTANCE;
    }

    public final boolean getAvailable() {
        return this.decoder != null;
    }

    public final byte[] decode(byte[] packet) {
        Intrinsics.checkNotNullParameter(packet, "packet");
        OpusDecoder opusDecoder = this.decoder;
        if (opusDecoder == null || OpusPacketValidation.INSTANCE.fpOpSamplesAt48K(packet) == null) {
            return null;
        }
        try {
            int length = packet.length;
            short[] sArr = this.samples;
            int iDecode = opusDecoder.decode(packet, 0, length, sArr, 0, sArr.length / this.channels, false);
            int i = this.channels;
            byte[] bArr = new byte[iDecode * i * 2];
            int i2 = iDecode * i;
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i3 * 2;
                short s = this.samples[i3];
                bArr[i4] = (byte) s;
                bArr[i4 + 1] = (byte) (s >> 8);
            }
            return bArr;
        } catch (AssertionError e) {
            reportFailure(e);
            try {
                Result.Companion companion = Result.Companion;
                opusDecoder.resetState();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            return null;
        } catch (Exception e2) {
            reportFailure(e2);
            try {
                Result.Companion companion3 = Result.Companion;
                opusDecoder.resetState();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            return null;
        }
    }

    private final void reportFailure(Throwable error) {
        int i = this.reportedFailures;
        this.reportedFailures = i + 1;
        if (i < 3) {
            try {
                Result.Companion companion = Result.Companion;
                SoftwareOpusDecoder softwareOpusDecoder = this;
                this.onError.invoke(error);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.decoder = null;
    }
}
