package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.concentus.OpusPacketInfo;

/* JADX INFO: compiled from: OpusPacketValidation.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/media/OpusPacketValidation;", "", "<init>", "()V", "samplesAt48k", "", "packet", "", "([B)Ljava/lang/Integer;", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class OpusPacketValidation {
    public static final OpusPacketValidation INSTANCE = new OpusPacketValidation();

    private OpusPacketValidation() {
    }

    public final Integer fpOpSamplesAt48K(byte[] bArr) {
        Object obj;
        Intrinsics.checkNotNullParameter(bArr, "packet");
        try {
            Result.Companion companion = Result.Companion;
            OpusPacketValidation opusPacketValidation = this;
            if (bArr.length == 0) {
                return null;
            }
            OpusPacketInfo.parseOpusPacket(bArr, 0, bArr.length);
            Integer numValueOf = Integer.valueOf(OpusPacketInfo.getNumSamples(bArr, 0, bArr.length, 48000));
            int iIntValue = numValueOf.intValue();
            if (1 > iIntValue || iIntValue >= 5761) {
                numValueOf = null;
            }
            obj = Result.constructor-impl(numValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (Integer) (Result.isFailure-impl(obj) ? null : obj);
    }
}
