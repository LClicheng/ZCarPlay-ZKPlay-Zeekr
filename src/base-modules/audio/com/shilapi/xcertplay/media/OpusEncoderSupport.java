package com.shilapi.xcertplay.media;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.io.Closeable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OpusEncoderSupport.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J)\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007H\u0000¢\u0006\u0002\b\nJ\b\u0010\u0006\u001a\u00020\u0005H\u0002¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/media/OpusEncoderSupport;", "", "<init>", "()V", "isAvailable", "", "platformAvailable", "Lkotlin/Function0;", "software", "Lcom/shilapi/xcertplay/media/MicrophoneOpusEncoder;", "isAvailable$shared", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class OpusEncoderSupport {
    public static final OpusEncoderSupport INSTANCE = new OpusEncoderSupport();

    private OpusEncoderSupport() {
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.media.OpusEncoderSupport$isAvailable$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpusEncoderSupport.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Boolean> {
        AnonymousClass1(Object obj) {
            super(0, obj, OpusEncoderSupport.class, "platformAvailable", "platformAvailable()Z", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m36invoke() {
            return Boolean.valueOf(((OpusEncoderSupport) this.receiver).platformAvailable());
        }
    }

    public final boolean isAvailable() {
        return isAvailable$shared(new AnonymousClass1(this), new Function0() { // from class: com.shilapi.xcertplay.media.OpusEncoderSupport$$ExternalSyntheticLambda0
            public final Object invoke() {
                return OpusEncoderSupport.isAvailable$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MicrophoneOpusEncoder isAvailable$lambda$0() {
        return new SoftwareOpusEncoder(48000, 0, null, null, 14, null);
    }

    public final boolean isAvailable$shared(Function0<Boolean> platformAvailable, Function0<? extends MicrophoneOpusEncoder> software) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(platformAvailable, "platformAvailable");
        Intrinsics.checkNotNullParameter(software, "software");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(platformAvailable.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        boolean z = true;
        if (((Boolean) obj).booleanValue()) {
            return true;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            OpusEncoderSupport opusEncoderSupport = this;
            Closeable closeable = (Closeable) software.invoke();
            try {
                MicrophoneOpusEncoder microphoneOpusEncoder = (MicrophoneOpusEncoder) closeable;
                if (!microphoneOpusEncoder.getAvailable()) {
                    z = false;
                    break;
                }
                List<byte[]> listEncode = microphoneOpusEncoder.encode(new byte[SoftwareOpusEncoder.FRAME_BYTES]);
                if (!(listEncode instanceof Collection) || !listEncode.isEmpty()) {
                    Iterator<T> it = listEncode.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (((byte[]) it.next()).length == 0);
                }
                z = false;
                break;
                CloseableKt.closeFinally(closeable, (Throwable) null);
                obj2 = Result.constructor-impl(Boolean.valueOf(z));
                if (Result.isFailure-impl(obj2)) {
                    obj2 = false;
                }
                return ((Boolean) obj2).booleanValue();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(closeable, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean platformAvailable() {
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        Intrinsics.checkNotNullExpressionValue(codecInfos, "getCodecInfos(...)");
        for (MediaCodecInfo mediaCodecInfo : codecInfos) {
            if (mediaCodecInfo.isEncoder()) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                Intrinsics.checkNotNullExpressionValue(supportedTypes, "getSupportedTypes(...)");
                for (String str : supportedTypes) {
                    if (StringsKt.equals(str, "audio/opus", true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
