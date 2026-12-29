package com.zcplay.ext.cinema;

import android.view.Surface;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: CinemaVideoDecoder.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b`\u0018\u00002\u00060\u0001j\u0002`\u0002J\"\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J \u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J8\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\t2\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J\b\u0010\u0015\u001a\u00020\u0004H&J\b\u0010\u0016\u001a\u00020\u0004H&J\b\u0010\u0017\u001a\u00020\u0004H\u0016¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaVideoFrameSink;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "attachSurface", "", "surface", "Landroid/view/Surface;", "shouldAbort", "Lkotlin/Function0;", "", "onConfig", "config", "Lcom/zcplay/ext/cinema/MirrorVideoConfig;", "onFrame", "annexB", "", "length", "", "ptsUs", "", "isKeyFrame", "invalidateChain", "stopSession", "close", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CinemaVideoFrameSink extends AutoCloseable {
    /* JADX INFO: Access modifiers changed from: private */
    static boolean attachSurface$lambda$0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean onConfig$lambda$1() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean onFrame$lambda$2() {
        return false;
    }

    void attachSurface(Surface surface, Function0<Boolean> shouldAbort);

    void invalidateChain();

    void onConfig(MirrorVideoConfig config, Function0<Boolean> shouldAbort);

    void onFrame(byte[] annexB, int length, long ptsUs, boolean isKeyFrame, Function0<Boolean> shouldAbort);

    void stopSession();

    /* JADX INFO: compiled from: CinemaVideoDecoder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void close(CinemaVideoFrameSink cinemaVideoFrameSink) {
            CinemaVideoFrameSink.super.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void attachSurface$default(CinemaVideoFrameSink cinemaVideoFrameSink, Surface surface, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachSurface");
        }
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.zcplay.ext.cinema.CinemaVideoFrameSink$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return Boolean.valueOf(CinemaVideoFrameSink.attachSurface$lambda$0());
                }
            };
        }
        cinemaVideoFrameSink.attachSurface(surface, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void onConfig$default(CinemaVideoFrameSink cinemaVideoFrameSink, MirrorVideoConfig mirrorVideoConfig, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onConfig");
        }
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.zcplay.ext.cinema.CinemaVideoFrameSink$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return Boolean.valueOf(CinemaVideoFrameSink.onConfig$lambda$1());
                }
            };
        }
        cinemaVideoFrameSink.onConfig(mirrorVideoConfig, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void onFrame$default(CinemaVideoFrameSink cinemaVideoFrameSink, byte[] bArr, int i, long j, boolean z, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFrame");
        }
        if ((i2 & 16) != 0) {
            function0 = new Function0() { // from class: com.zcplay.ext.cinema.CinemaVideoFrameSink$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return Boolean.valueOf(CinemaVideoFrameSink.onFrame$lambda$2());
                }
            };
        }
        cinemaVideoFrameSink.onFrame(bArr, i, j, z, function0);
    }

    @Override // java.lang.AutoCloseable
    default void close() {
        stopSession();
    }
}
