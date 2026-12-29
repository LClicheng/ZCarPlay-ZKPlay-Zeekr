package com.shilapi.xcertplay.media;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.concentus.OpusApplication;
import org.concentus.OpusBandwidth;
import org.concentus.OpusSignal;

/* JADX INFO: compiled from: SoftwareOpusEncoder.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\b\u0000\u0018\u0000  2\u00020\u0001:\u0001 BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b2\u0006\u0010\u001c\u001a\u00020\u0014H\u0016J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\bH\u0002J\b\u0010\u001f\u001a\u00020\tH\u0016R \u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/media/SoftwareOpusEncoder;", "Lcom/shilapi/xcertplay/media/MicrophoneOpusEncoder;", "bitrate", "", "complexity", "onError", "Lkotlin/Function2;", "", "", "", "create", "Lkotlin/Function0;", "Lorg/concentus/OpusEncoder;", "<init>", "(IILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "implementation", "getImplementation", "()Ljava/lang/String;", "encoder", "output", "", "failures", "available", "", "getAvailable", "()Z", "encode", "", "pcm", "failed", "error", "close", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class SoftwareOpusEncoder implements MicrophoneOpusEncoder {
    public static final int CHANNELS = 1;
    public static final int DEFAULT_COMPLEXITY = 0;
    public static final int FRAME_BYTES = 1920;
    public static final int FRAME_SAMPLES = 960;
    private static final int MAX_PACKET_BYTES = 1275;
    private static final int MAX_REPORTED_FAILURES = 3;
    public static final int SAMPLE_RATE = 48000;
    private org.concentus.OpusEncoder encoder;
    private int failures;
    private final String implementation;
    private final Function2<String, Throwable, Unit> onError;
    private final byte[] output;

    /* JADX WARN: Multi-variable type inference failed */
    public SoftwareOpusEncoder(int i, int i2, Function2<? super String, ? super Throwable, Unit> function2, Function0<? extends org.concentus.OpusEncoder> function0) {
        org.concentus.OpusEncoder opusEncoder;
        Intrinsics.checkNotNullParameter(function2, "onError");
        Intrinsics.checkNotNullParameter(function0, "create");
        this.onError = function2;
        this.implementation = "software";
        try {
            Object objInvoke = function0.invoke();
            org.concentus.OpusEncoder opusEncoder2 = (org.concentus.OpusEncoder) objInvoke;
            opusEncoder2.setBitrate(i);
            opusEncoder2.setComplexity(i2);
            opusEncoder2.setSignalType(OpusSignal.OPUS_SIGNAL_VOICE);
            opusEncoder2.setMaxBandwidth(OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND);
            opusEncoder = (org.concentus.OpusEncoder) objInvoke;
        } catch (Throwable th) {
            this.onError.invoke("software Opus encoder unavailable", th);
            opusEncoder = null;
        }
        this.encoder = opusEncoder;
        this.output = new byte[MAX_PACKET_BYTES];
    }

    public /* synthetic */ SoftwareOpusEncoder(int i, int i2, Function2 function2, Function0 function0, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? new Function2() { // from class: com.shilapi.xcertplay.media.SoftwareOpusEncoder$$ExternalSyntheticLambda0
            public final Object invoke(Object obj, Object obj2) {
                return SoftwareOpusEncoder._init_$lambda$0((String) obj, (Throwable) obj2);
            }
        } : function2, (i3 & 8) != 0 ? new Function0() { // from class: com.shilapi.xcertplay.media.SoftwareOpusEncoder$$ExternalSyntheticLambda1
            public final Object invoke() {
                return SoftwareOpusEncoder._init_$lambda$1();
            }
        } : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str, Throwable th) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(th, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final org.concentus.OpusEncoder _init_$lambda$1() {
        return new org.concentus.OpusEncoder(48000, 1, OpusApplication.OPUS_APPLICATION_VOIP);
    }

    @Override // com.shilapi.xcertplay.media.MicrophoneOpusEncoder
    public String getImplementation() {
        return this.implementation;
    }

    @Override // com.shilapi.xcertplay.media.MicrophoneOpusEncoder
    public boolean getAvailable() {
        return this.encoder != null;
    }

    @Override // com.shilapi.xcertplay.media.MicrophoneOpusEncoder
    public List<byte[]> encode(byte[] pcm) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        org.concentus.OpusEncoder opusEncoder = this.encoder;
        if (opusEncoder != null && pcm.length == 1920) {
            try {
                byte[] bArr = this.output;
                int iEncode = opusEncoder.encode(pcm, 0, FRAME_SAMPLES, bArr, 0, bArr.length);
                if (iEncode <= 0) {
                    return CollectionsKt.emptyList();
                }
                byte[] bArrCopyOf = Arrays.copyOf(this.output, iEncode);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                return CollectionsKt.listOf(bArrCopyOf);
            } catch (AssertionError e) {
                return failed(opusEncoder, e);
            } catch (Exception e2) {
                return failed(opusEncoder, e2);
            }
        }
        return CollectionsKt.emptyList();
    }

    private final List<byte[]> failed(org.concentus.OpusEncoder encoder, Throwable error) {
        int i = this.failures;
        this.failures = i + 1;
        if (i < 3) {
            this.onError.invoke("software Opus encode failed", error);
        }
        try {
            Result.Companion companion = Result.Companion;
            SoftwareOpusEncoder softwareOpusEncoder = this;
            encoder.resetState();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return CollectionsKt.emptyList();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.encoder = null;
    }
}
