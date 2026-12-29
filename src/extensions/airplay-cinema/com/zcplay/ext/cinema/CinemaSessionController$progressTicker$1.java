package com.zcplay.ext.cinema;

import android.os.SystemClock;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.exoplayer.ExoPlayer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaSessionController.kt */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/zcplay/ext/cinema/CinemaSessionController$progressTicker$1", "Ljava/lang/Runnable;", "run", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaSessionController$progressTicker$1 implements Runnable {
    CinemaSessionController$progressTicker$1() {
    }

    @Override // java.lang.Runnable
    public void run() {
        ExoPlayer exoPlayer = CinemaSessionController.exoPlayer;
        if (exoPlayer != null) {
            Long lValueOf = Long.valueOf(exoPlayer.getDuration());
            long jLongValue = lValueOf.longValue();
            if (jLongValue == -9223372036854775807L || jLongValue <= 0) {
                lValueOf = null;
            }
            final long jLongValue2 = lValueOf != null ? lValueOf.longValue() : 0L;
            final long jCoerceAtLeast = RangesKt.coerceAtLeast(exoPlayer.getCurrentPosition(), 0L);
            final boolean zIsPlaying = exoPlayer.isPlaying();
            final boolean zIsCurrentMediaItemLive = exoPlayer.isCurrentMediaItemLive();
            boolean z = false;
            if (zIsCurrentMediaItemLive && !CinemaPlaybackSpeed.INSTANCE.isDefault(CinemaSessionController.requestedPlaybackSpeed)) {
                CinemaSessionController cinemaSessionController = CinemaSessionController.INSTANCE;
                CinemaSessionController.requestedPlaybackSpeed = 1.0f;
                CinemaSessionController cinemaSessionController2 = CinemaSessionController.INSTANCE;
                CinemaSessionController.remoteSpeedControlled = false;
                exoPlayer.setPlaybackParameters(PlaybackParameters.DEFAULT);
            }
            CinemaChannel cinemaChannelFpLiveNetCh = CinemaSessionController.INSTANCE.fpLiveNetCh();
            if (cinemaChannelFpLiveNetCh != null && !CinemaSessionController.pendingNetworkChannels.isEmpty() && exoPlayer.getPlayWhenReady() && exoPlayer.getPlaybackState() == 2) {
                z = true;
            }
            if (CinemaSessionController.bufferTimeout.expired(SystemClock.elapsedRealtime(), z) && cinemaChannelFpLiveNetCh != null) {
                CinemaChannelHealth.INSTANCE.put(cinemaChannelFpLiveNetCh, new CinemaChannelCheck(false, "缓冲超时", 0L, 4, null));
                if (CinemaSessionController.INSTANCE.fpAttemptUpcomingNetCh(exoPlayer) || CinemaSessionController.exoPlayer != exoPlayer) {
                    return;
                }
            }
            CinemaSessionController.INSTANCE.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$progressTicker$1$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return CinemaSessionController$progressTicker$1.run$lambda$1(zIsPlaying, jCoerceAtLeast, jLongValue2, zIsCurrentMediaItemLive, (CinemaUiState) obj);
                }
            });
            CinemaSessionController.INSTANCE.fpEnqueueMainDelayed(this, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState run$lambda$1(boolean z, long j, long j2, boolean z2, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, z, j, j2, CinemaSessionController.requestedPlaybackSpeed, z2, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -1015809, 15, null);
    }
}
