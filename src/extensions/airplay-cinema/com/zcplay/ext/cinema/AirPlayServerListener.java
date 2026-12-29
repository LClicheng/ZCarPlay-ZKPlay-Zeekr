package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AirPlayRtspServer.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J(\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H&J(\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fH&J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J0\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0012H\u0016J0\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000fH\u0016J\u0012\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020%H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020%H&J\b\u0010*\u001a\u00020\u0003H&J\u001a\u0010+\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0,H&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\rH&J\u0010\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0005H\u0016¨\u00061À\u0006\u0003"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayServerListener;", "", "onMirrorStarted", "", "clientIp", "", "sessionId", "", "onMirrorVideoConfig", "config", "Lcom/zcplay/ext/cinema/MirrorVideoConfig;", "onMirrorVideoFrame", "annexB", "", "length", "", "ptsUs", "isKeyFrame", "", "onMirrorAudioPcm", "pcm16", "offset", "sampleRate", "onMirrorConfigFor", "id", "onMirrorFrameFor", "data", "len", "pts", "key", "onMirrorAudioFor", "off", "sr", "onMirrorStopped", "onAirPlayVideoPlay", "url", "startPositionRatio", "", "onAirPlayVideoScrub", "positionSec", "onAirPlayVideoRate", "rate", "onAirPlayVideoStop", "queryAirPlayPlaybackState", "Lkotlin/Triple;", "onAirPlayPhoto", "imageBytes", "onHandshakeTrace", "message", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AirPlayServerListener {
    void onAirPlayPhoto(byte[] imageBytes);

    void onAirPlayVideoPlay(String url, double startPositionRatio);

    void onAirPlayVideoRate(double rate);

    void onAirPlayVideoScrub(double positionSec);

    void onAirPlayVideoStop();

    default void onHandshakeTrace(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    void onMirrorAudioPcm(byte[] pcm16, int offset, int length, int sampleRate);

    void onMirrorStarted(String clientIp, long sessionId);

    void onMirrorStopped(long sessionId);

    void onMirrorVideoConfig(MirrorVideoConfig config);

    void onMirrorVideoFrame(byte[] annexB, int length, long ptsUs, boolean isKeyFrame);

    Triple<Double, Double, Double> queryAirPlayPlaybackState();

    /* JADX INFO: compiled from: AirPlayRtspServer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void fpOnFlipSpecFor(AirPlayServerListener airPlayServerListener, long j, MirrorVideoConfig mirrorVideoConfig) {
            Intrinsics.checkNotNullParameter(mirrorVideoConfig, "config");
            AirPlayServerListener.super.onMirrorConfigFor(j, mirrorVideoConfig);
        }

        @Deprecated
        public static void fpOnFlipSliceFor(AirPlayServerListener airPlayServerListener, long j, byte[] bArr, int i, long j2, boolean z) {
            Intrinsics.checkNotNullParameter(bArr, "data");
            AirPlayServerListener.super.onMirrorFrameFor(j, bArr, i, j2, z);
        }

        @Deprecated
        public static void fpOnFlipSoundFor(AirPlayServerListener airPlayServerListener, long j, byte[] bArr, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(bArr, "data");
            AirPlayServerListener.super.onMirrorAudioFor(j, bArr, i, i2, i3);
        }

        @Deprecated
        public static void fpOpOnHandshakeTrace(AirPlayServerListener airPlayServerListener, String str) {
            Intrinsics.checkNotNullParameter(str, "message");
            AirPlayServerListener.super.onHandshakeTrace(str);
        }
    }

    static /* synthetic */ void onMirrorStarted$default(AirPlayServerListener airPlayServerListener, String str, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onMirrorStarted");
        }
        if ((i & 2) != 0) {
            j = 0;
        }
        airPlayServerListener.onMirrorStarted(str, j);
    }

    default void onMirrorConfigFor(long id, MirrorVideoConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        onMirrorVideoConfig(config);
    }

    default void onMirrorFrameFor(long id, byte[] data, int len, long pts, boolean key) {
        Intrinsics.checkNotNullParameter(data, "data");
        onMirrorVideoFrame(data, len, pts, key);
    }

    default void onMirrorAudioFor(long id, byte[] data, int off, int len, int sr) {
        Intrinsics.checkNotNullParameter(data, "data");
        onMirrorAudioPcm(data, off, len, sr);
    }

    static /* synthetic */ void onMirrorStopped$default(AirPlayServerListener airPlayServerListener, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onMirrorStopped");
        }
        if ((i & 1) != 0) {
            j = 0;
        }
        airPlayServerListener.onMirrorStopped(j);
    }
}
