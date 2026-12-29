package com.shilapi.xcertplay.media;

import com.shilapi.xcertplay.DiagnosticLog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeexEchoCanceller.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0017\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/media/SpeexEchoCanceller;", "Lcom/shilapi/xcertplay/media/CallEchoCanceller;", "handle", "", "frameSamples", "", "<init>", "(JI)V", "getFrameSamples", "()I", "mic", "", "out", "process", "", "frame", "", "reference", "close", "", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class SpeexEchoCanceller implements CallEchoCanceller {
    private static final int ECHO_SUPPRESS_ACTIVE_DB = -15;
    private static final int ECHO_SUPPRESS_DB = -40;
    private static final String TAG = "xcertplay-usb";
    private final int frameSamples;
    private long handle;
    private final short[] mic;
    private final short[] out;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<Boolean> available$delegate = LazyKt.lazy(new Function0() { // from class: com.shilapi.xcertplay.media.SpeexEchoCanceller$$ExternalSyntheticLambda0
        public final Object invoke() {
            return Boolean.valueOf(SpeexEchoCanceller.available_delegate$lambda$2());
        }
    });

    public /* synthetic */ SpeexEchoCanceller(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, i);
    }

    @JvmStatic
    public static final native long nativeCreate(int i, int i2, int i3, int i4, int i5);

    @JvmStatic
    public static final native void nativeDestroy(long j);

    @JvmStatic
    public static final native boolean nativeProcess(long j, short[] sArr, short[] sArr2, short[] sArr3);

    private SpeexEchoCanceller(long j, int i) {
        this.handle = j;
        this.frameSamples = i;
        this.mic = new short[getFrameSamples()];
        this.out = new short[getFrameSamples()];
    }

    @Override // com.shilapi.xcertplay.media.CallEchoCanceller
    public int getFrameSamples() {
        return this.frameSamples;
    }

    @Override // com.shilapi.xcertplay.media.CallEchoCanceller
    public synchronized boolean process(byte[] frame, short[] reference) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(reference, "reference");
        if (this.handle != 0 && frame.length >= getFrameSamples() * 2 && reference.length >= getFrameSamples()) {
            int frameSamples = getFrameSamples();
            for (int i = 0; i < frameSamples; i++) {
                int i2 = i * 2;
                this.mic[i] = (short) ((frame[i2] & 255) | (frame[i2 + 1] << 8));
            }
            if (!INSTANCE.fpOpNativeProcess(this.handle, this.mic, reference, this.out)) {
                return false;
            }
            int frameSamples2 = getFrameSamples();
            for (int i3 = 0; i3 < frameSamples2; i3++) {
                int i4 = i3 * 2;
                short s = this.out[i3];
                frame[i4] = (byte) s;
                frame[i4 + 1] = (byte) (s >> 8);
            }
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        long j = this.handle;
        this.handle = 0L;
        if (j != 0) {
            INSTANCE.nativeDestroy(j);
        }
    }

    /* JADX INFO: compiled from: SpeexEchoCanceller.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0017\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007J1\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0087 J)\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0087 J\u0011\u0010!\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u0015H\u0087 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006#"}, d2 = {"Lcom/shilapi/xcertplay/media/SpeexEchoCanceller$Companion;", "", "<init>", "()V", "TAG", "", "ECHO_SUPPRESS_DB", "", "ECHO_SUPPRESS_ACTIVE_DB", "available", "", "getAvailable", "()Z", "available$delegate", "Lkotlin/Lazy;", "create", "Lcom/shilapi/xcertplay/media/SpeexEchoCanceller;", "frameSamples", "sampleRate", "tailMillis", "nativeCreate", "", "frame", "filter", "rate", "suppress", "suppressActive", "nativeProcess", "handle", "mic", "", "reference", "out", "nativeDestroy", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean fpOpNativeProcess(long j, short[] sArr, short[] sArr2, short[] sArr3) {
            return SpeexEchoCanceller.nativeProcess(j, sArr, sArr2, sArr3);
        }

        @JvmStatic
        public final long nativeCreate(int frame, int filter, int rate, int suppress, int suppressActive) {
            return SpeexEchoCanceller.nativeCreate(frame, filter, rate, suppress, suppressActive);
        }

        @JvmStatic
        public final void nativeDestroy(long handle) {
            SpeexEchoCanceller.nativeDestroy(handle);
        }

        private Companion() {
        }

        public final boolean getAvailable() {
            return ((Boolean) SpeexEchoCanceller.available$delegate.getValue()).booleanValue();
        }

        public final SpeexEchoCanceller create(int frameSamples, int sampleRate, int tailMillis) {
            int i;
            Object obj;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!getAvailable() || frameSamples <= 0) {
                return null;
            }
            int iMax = Math.max(frameSamples, (tailMillis * sampleRate) / MediaAudioBuffer.MOST_STABLE_MILLIS);
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                i = frameSamples;
                try {
                    obj = Result.constructor-impl(Long.valueOf(nativeCreate(i, iMax, sampleRate, SpeexEchoCanceller.ECHO_SUPPRESS_DB, SpeexEchoCanceller.ECHO_SUPPRESS_ACTIVE_DB)));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion3 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                i = frameSamples;
            }
            if (Result.isFailure-impl(obj)) {
                obj = 0L;
            }
            long jLongValue = ((Number) obj).longValue();
            if (jLongValue == 0) {
                return null;
            }
            return new SpeexEchoCanceller(jLongValue, i, defaultConstructorMarker);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean available_delegate$lambda$2() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            System.loadLibrary("speex_echo");
            obj = Result.constructor-impl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            DiagnosticLog.w("xcertplay-usb", "echo canceller library unavailable", th2);
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }
}
