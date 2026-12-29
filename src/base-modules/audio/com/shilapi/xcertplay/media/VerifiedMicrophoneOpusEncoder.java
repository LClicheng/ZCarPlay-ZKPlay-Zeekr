package com.shilapi.xcertplay.media;

import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.concentus.OpusDecoder;
import org.concentus.OpusPacketInfo;

/* JADX INFO: compiled from: VerifiedMicrophoneOpusEncoder.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0017\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0007H\u0002J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0007H\u0002J\b\u0010$\u001a\u00020\bH\u0016R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/media/VerifiedMicrophoneOpusEncoder;", "Lcom/shilapi/xcertplay/media/MicrophoneOpusEncoder;", "initial", "software", "Lkotlin/Function0;", "report", "Lkotlin/Function1;", "", "", "<init>", "(Lcom/shilapi/xcertplay/media/MicrophoneOpusEncoder;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "current", "closed", "", "fellBack", "emptyRun", "", "inspected", "decoder", "Lorg/concentus/OpusDecoder;", "decoded", "", "implementation", "getImplementation", "()Ljava/lang/String;", "available", "getAvailable", "()Z", "encode", "", "", "pcm", "fallback", "reason", "emit", "line", "close", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class VerifiedMicrophoneOpusEncoder implements MicrophoneOpusEncoder {
    private volatile boolean closed;
    private MicrophoneOpusEncoder current;
    private final short[] decoded;
    private OpusDecoder decoder;
    private int emptyRun;
    private boolean fellBack;
    private int inspected;
    private final Function1<String, Unit> report;
    private final Function0<MicrophoneOpusEncoder> software;

    /* JADX WARN: Multi-variable type inference failed */
    public VerifiedMicrophoneOpusEncoder(MicrophoneOpusEncoder microphoneOpusEncoder, Function0<? extends MicrophoneOpusEncoder> function0, Function1<? super String, Unit> function1) {
        Object obj;
        Intrinsics.checkNotNullParameter(microphoneOpusEncoder, "initial");
        Intrinsics.checkNotNullParameter(function0, "software");
        Intrinsics.checkNotNullParameter(function1, "report");
        this.software = function0;
        this.report = function1;
        this.current = microphoneOpusEncoder;
        try {
            Result.Companion companion = Result.Companion;
            VerifiedMicrophoneOpusEncoder verifiedMicrophoneOpusEncoder = this;
            obj = Result.constructor-impl(new OpusDecoder(48000, 1));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.decoder = (OpusDecoder) (Result.isFailure-impl(obj) ? null : obj);
        this.decoded = new short[SoftwareOpusEncoder.FRAME_SAMPLES];
    }

    public /* synthetic */ VerifiedMicrophoneOpusEncoder(MicrophoneOpusEncoder microphoneOpusEncoder, Function0 function0, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(microphoneOpusEncoder, function0, (i & 4) != 0 ? new Function1() { // from class: com.shilapi.xcertplay.media.VerifiedMicrophoneOpusEncoder$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return VerifiedMicrophoneOpusEncoder._init_$lambda$0((String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    @Override // com.shilapi.xcertplay.media.MicrophoneOpusEncoder
    public String getImplementation() {
        String implementation;
        MicrophoneOpusEncoder microphoneOpusEncoder = this.current;
        return (microphoneOpusEncoder == null || (implementation = microphoneOpusEncoder.getImplementation()) == null) ? "unavailable" : implementation;
    }

    @Override // com.shilapi.xcertplay.media.MicrophoneOpusEncoder
    public boolean getAvailable() {
        MicrophoneOpusEncoder microphoneOpusEncoder;
        return (this.closed || (microphoneOpusEncoder = this.current) == null || !microphoneOpusEncoder.getAvailable()) ? false : true;
    }

    @Override // com.shilapi.xcertplay.media.MicrophoneOpusEncoder
    public synchronized List<byte[]> encode(byte[] pcm) {
        Object obj;
        int i;
        int i2;
        int i3;
        int i4;
        Object obj2;
        int iIntValue;
        int i5;
        String strPeakDbfs$shared;
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        if (!getAvailable()) {
            return CollectionsKt.emptyList();
        }
        MicrophoneOpusEncoder microphoneOpusEncoder = this.current;
        if (microphoneOpusEncoder == null) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            VerifiedMicrophoneOpusEncoder verifiedMicrophoneOpusEncoder = this;
            obj = Result.constructor-impl(microphoneOpusEncoder.encode(pcm));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            return fallback(pcm, "encode-failed");
        }
        List<byte[]> list = (List) obj;
        int i6 = 1;
        if (list.isEmpty()) {
            int i7 = this.emptyRun + 1;
            this.emptyRun = i7;
            if (i7 < 12 || this.fellBack) {
                return list;
            }
            return fallback(pcm, "no-output-240ms");
        }
        int i8 = 0;
        this.emptyRun = 0;
        for (byte[] bArr : list) {
            Integer numFpOpSamplesAt48K = OpusPacketValidation.INSTANCE.fpOpSamplesAt48K(bArr);
            if (numFpOpSamplesAt48K != null && numFpOpSamplesAt48K.intValue() == 960 && OpusPacketInfo.getNumEncodedChannels(bArr, i8) == i6) {
                if (this.inspected < 50) {
                    OpusDecoder opusDecoder = this.decoder;
                    if (opusDecoder == null) {
                        i = i6;
                        i2 = i8;
                        i3 = 50;
                        iIntValue = 960;
                        i4 = 960;
                    } else {
                        try {
                            Result.Companion companion3 = Result.Companion;
                            VerifiedMicrophoneOpusEncoder verifiedMicrophoneOpusEncoder2 = this;
                            try {
                                int length = bArr.length;
                                try {
                                    short[] sArr = this.decoded;
                                    i2 = i8;
                                    i3 = 50;
                                    i = i6;
                                    i4 = 960;
                                    try {
                                        obj2 = Result.constructor-impl(Integer.valueOf(opusDecoder.decode(bArr, 0, length, sArr, 0, sArr.length, false)));
                                    } catch (Throwable th2) {
                                        th = th2;
                                        Result.Companion companion4 = Result.Companion;
                                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    i = i6;
                                    i2 = i8;
                                    i3 = 50;
                                    i4 = 960;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                i = i6;
                                i2 = i8;
                                i3 = 50;
                                i4 = 960;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            i = i6;
                            i2 = i8;
                            i3 = 50;
                            i4 = 960;
                        }
                        if (Result.isFailure-impl(obj2)) {
                            obj2 = -1;
                        }
                        iIntValue = ((Number) obj2).intValue();
                    }
                    if (iIntValue != i4) {
                        return fallback(pcm, "decode-failed");
                    }
                    int i9 = this.inspected + 1;
                    this.inspected = i9;
                    if (i9 <= 3 || i9 == i3) {
                        if (opusDecoder == null) {
                            strPeakDbfs$shared = "unknown";
                            i5 = i;
                        } else {
                            MicrophoneCaptureStats.Companion companion5 = MicrophoneCaptureStats.INSTANCE;
                            short[] sArr2 = this.decoded;
                            if ((sArr2.length == 0 ? i : i2) == 0) {
                                int iAbs = Math.abs((int) sArr2[i2]);
                                int lastIndex = ArraysKt.getLastIndex(sArr2);
                                i5 = i;
                                if (i5 <= lastIndex) {
                                    int i10 = i5;
                                    while (true) {
                                        int iAbs2 = Math.abs((int) sArr2[i10]);
                                        if (iAbs < iAbs2) {
                                            iAbs = iAbs2;
                                        }
                                        if (i10 == lastIndex) {
                                            break;
                                        }
                                        i10++;
                                    }
                                }
                                strPeakDbfs$shared = companion5.peakDbfs$shared(iAbs);
                            } else {
                                throw new NoSuchElementException();
                            }
                        }
                        emit("Microphone: opus verified implementation=" + getImplementation() + " packet=" + this.inspected + " bytes=" + bArr.length + " samples48k=" + numFpOpSamplesAt48K + " decodedPeakDbfs=" + strPeakDbfs$shared);
                    } else {
                        i5 = i;
                    }
                    if (this.inspected == i3) {
                        this.decoder = null;
                    }
                    i6 = i5;
                    i8 = i2;
                }
            }
            return fallback(pcm, "invalid-20ms-mono-packet");
        }
        return list;
    }

    private final List<byte[]> fallback(byte[] pcm, String reason) {
        Unit unit;
        Object obj;
        Object obj2;
        Unit unit2;
        if (this.closed || this.fellBack) {
            if (!this.closed && this.current != null) {
                emit("Microphone: opus rejected implementation=" + getImplementation() + " reason=" + reason);
                try {
                    Result.Companion companion = Result.Companion;
                    VerifiedMicrophoneOpusEncoder verifiedMicrophoneOpusEncoder = this;
                    MicrophoneOpusEncoder microphoneOpusEncoder = this.current;
                    if (microphoneOpusEncoder != null) {
                        microphoneOpusEncoder.close();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.constructor-impl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                this.current = null;
            }
            return CollectionsKt.emptyList();
        }
        this.fellBack = true;
        try {
            Result.Companion companion3 = Result.Companion;
            VerifiedMicrophoneOpusEncoder verifiedMicrophoneOpusEncoder2 = this;
            MicrophoneOpusEncoder microphoneOpusEncoder2 = this.current;
            if (microphoneOpusEncoder2 != null) {
                microphoneOpusEncoder2.close();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.constructor-impl(unit2);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        try {
            Result.Companion companion5 = Result.Companion;
            VerifiedMicrophoneOpusEncoder verifiedMicrophoneOpusEncoder3 = this;
            obj = Result.constructor-impl((MicrophoneOpusEncoder) this.software.invoke());
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        MicrophoneOpusEncoder microphoneOpusEncoder3 = (MicrophoneOpusEncoder) obj;
        if (microphoneOpusEncoder3 == null) {
            microphoneOpusEncoder3 = null;
        } else if (!microphoneOpusEncoder3.getAvailable()) {
            try {
                Result.Companion companion7 = Result.Companion;
                VerifiedMicrophoneOpusEncoder verifiedMicrophoneOpusEncoder4 = this;
                microphoneOpusEncoder3.close();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th4));
            }
            microphoneOpusEncoder3 = null;
        }
        this.current = microphoneOpusEncoder3;
        this.emptyRun = 0;
        this.inspected = 0;
        try {
            Result.Companion companion9 = Result.Companion;
            VerifiedMicrophoneOpusEncoder verifiedMicrophoneOpusEncoder5 = this;
            obj2 = Result.constructor-impl(new OpusDecoder(48000, 1));
        } catch (Throwable th5) {
            Result.Companion companion10 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th5));
        }
        this.decoder = (OpusDecoder) (Result.isFailure-impl(obj2) ? null : obj2);
        emit("Microphone: opus fallback to=" + getImplementation() + " reason=" + reason);
        return getAvailable() ? encode(pcm) : CollectionsKt.emptyList();
    }

    private final void emit(String line) {
        try {
            Result.Companion companion = Result.Companion;
            VerifiedMicrophoneOpusEncoder verifiedMicrophoneOpusEncoder = this;
            this.report.invoke(line);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        Unit unit;
        if (this.closed) {
            return;
        }
        this.closed = true;
        try {
            Result.Companion companion = Result.Companion;
            VerifiedMicrophoneOpusEncoder verifiedMicrophoneOpusEncoder = this;
            MicrophoneOpusEncoder microphoneOpusEncoder = this.current;
            if (microphoneOpusEncoder != null) {
                microphoneOpusEncoder.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.current = null;
        this.decoder = null;
    }
}
