package com.zcplay.ext.cinema;

import android.net.Uri;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.VideoSize;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.exoplayer.ExoPlayer;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaSessionController.kt */
@Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/zcplay/ext/cinema/CinemaSessionController$playUrlInExo$3", "Landroidx/media3/common/Player$Listener;", "onVideoSizeChanged", "", "videoSize", "Landroidx/media3/common/VideoSize;", "onRenderedFirstFrame", "onPlaybackStateChanged", "playbackState", "", "onIsPlayingChanged", "isPlaying", "", "onPlayerError", "error", "Landroidx/media3/common/PlaybackException;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaSessionController$playUrlInExo$3 implements Player.Listener {
    final /* synthetic */ boolean $autoPlay;
    final /* synthetic */ boolean $bypassAudioProcessor;
    final /* synthetic */ boolean $effectiveBypass;
    final /* synthetic */ Ref.ObjectRef<Integer> $failedLoadCode;
    final /* synthetic */ Ref.ObjectRef<Integer> $failedLoadType;
    final /* synthetic */ Ref.ObjectRef<Uri> $failedLoadUri;
    final /* synthetic */ boolean $forceHlsMime;
    final /* synthetic */ Map<String, String> $headers;
    final /* synthetic */ Function1<String, Unit> $logger;
    final /* synthetic */ CinemaMode $mode;
    final /* synthetic */ ExoPlayer $player;
    final /* synthetic */ long $startPosMs;
    final /* synthetic */ String $title;
    final /* synthetic */ String $url;

    /* JADX WARN: Multi-variable type inference failed */
    CinemaSessionController$playUrlInExo$3(ExoPlayer exoPlayer, CinemaMode cinemaMode, Function1<? super String, Unit> function1, boolean z, boolean z2, Ref.ObjectRef<Integer> objectRef, boolean z3, String str, String str2, long j, boolean z4, Map<String, String> map, Ref.ObjectRef<Uri> objectRef2, Ref.ObjectRef<Integer> objectRef3) {
        this.$player = exoPlayer;
        this.$mode = cinemaMode;
        this.$logger = function1;
        this.$bypassAudioProcessor = z;
        this.$forceHlsMime = z2;
        this.$failedLoadType = objectRef;
        this.$effectiveBypass = z3;
        this.$url = str;
        this.$title = str2;
        this.$startPosMs = j;
        this.$autoPlay = z4;
        this.$headers = map;
        this.$failedLoadUri = objectRef2;
        this.$failedLoadCode = objectRef3;
    }

    public void onVideoSizeChanged(final VideoSize videoSize) {
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        if (CinemaSessionController.exoPlayer == this.$player && videoSize.width > 0 && videoSize.height > 0) {
            CinemaSessionController.INSTANCE.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$playUrlInExo$3$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return CinemaSessionController$playUrlInExo$3.onVideoSizeChanged$lambda$0(videoSize, (CinemaUiState) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onVideoSizeChanged$lambda$0(VideoSize videoSize, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, videoSize.width, videoSize.height, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -3073, 15, null);
    }

    public void onRenderedFirstFrame() {
        CinemaChannel cinemaChannel;
        if (CinemaSessionController.exoPlayer != this.$player) {
            return;
        }
        if (this.$mode == CinemaMode.NETWORK_VIDEO && (cinemaChannel = CinemaSessionController.currentNetworkChannel) != null) {
            CinemaChannelHealth.INSTANCE.put(cinemaChannel, new CinemaChannelCheck(true, "已验证播放", 0L, 4, null));
        }
        CinemaSessionController.INSTANCE.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$playUrlInExo$3$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return CinemaSessionController$playUrlInExo$3.onRenderedFirstFrame$lambda$2((CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onRenderedFirstFrame$lambda$2(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, "", null, null, -1, 13, null);
    }

    public void onPlaybackStateChanged(int playbackState) {
        String strFpFetchPlaybackStrip;
        ExoPlayer exoPlayer = CinemaSessionController.exoPlayer;
        ExoPlayer exoPlayer2 = this.$player;
        if (exoPlayer != exoPlayer2) {
            return;
        }
        Long lValueOf = Long.valueOf(exoPlayer2.getDuration());
        long jLongValue = lValueOf.longValue();
        if (jLongValue == -9223372036854775807L || jLongValue <= 0) {
            lValueOf = null;
        }
        final long jLongValue2 = lValueOf != null ? lValueOf.longValue() : 0L;
        final boolean zIsCurrentMediaItemLive = this.$player.isCurrentMediaItemLive();
        if (zIsCurrentMediaItemLive && !CinemaPlaybackSpeed.INSTANCE.isDefault(CinemaSessionController.requestedPlaybackSpeed)) {
            CinemaSessionController cinemaSessionController = CinemaSessionController.INSTANCE;
            CinemaSessionController.requestedPlaybackSpeed = 1.0f;
            CinemaSessionController cinemaSessionController2 = CinemaSessionController.INSTANCE;
            CinemaSessionController.remoteSpeedControlled = false;
            this.$player.setPlaybackParameters(PlaybackParameters.DEFAULT);
        }
        if (playbackState == 3 && jLongValue2 > 0 && CinemaSessionController.pendingStartPositionRatio > 0.005d) {
            double d = CinemaSessionController.pendingStartPositionRatio;
            CinemaSessionController cinemaSessionController3 = CinemaSessionController.INSTANCE;
            CinemaSessionController.pendingStartPositionRatio = 0.0d;
            long jCoerceIn = RangesKt.coerceIn((long) (jLongValue2 * d), 0L, RangesKt.coerceAtLeast(jLongValue2 - 1000, 0L));
            if (jCoerceIn > 1000) {
                this.$player.seekTo(jCoerceIn);
            }
        }
        if (playbackState == 2) {
            strFpFetchPlaybackStrip = CinemaSessionController.INSTANCE.fpFetchUseChinese() ? "正在缓冲视频流..." : "Buffering…";
        } else if (playbackState == 3) {
            strFpFetchPlaybackStrip = "";
        } else if (playbackState == 4) {
            strFpFetchPlaybackStrip = CinemaSessionController.INSTANCE.fpFetchUseChinese() ? "当前视频已播放完成" : "Playback complete";
        } else {
            strFpFetchPlaybackStrip = CinemaSessionController.INSTANCE.getUiState().fpFetchPlaybackStrip();
        }
        final String str = strFpFetchPlaybackStrip;
        CinemaSessionController cinemaSessionController4 = CinemaSessionController.INSTANCE;
        final ExoPlayer exoPlayer3 = this.$player;
        cinemaSessionController4.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$playUrlInExo$3$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return CinemaSessionController$playUrlInExo$3.onPlaybackStateChanged$lambda$4(exoPlayer3, jLongValue2, zIsCurrentMediaItemLive, str, (CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onPlaybackStateChanged$lambda$4(ExoPlayer exoPlayer, long j, boolean z, String str, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, exoPlayer.isPlaying(), 0L, j, CinemaSessionController.requestedPlaybackSpeed, z, false, false, null, 0, 0, null, null, false, null, false, null, null, null, str, null, null, -950273, 13, null);
    }

    public void onIsPlayingChanged(final boolean isPlaying) {
        CinemaExoFocusController cinemaExoFocusController;
        if (CinemaSessionController.exoPlayer != this.$player) {
            return;
        }
        if (!isPlaying && (cinemaExoFocusController = CinemaSessionController.exoFocus) != null) {
            cinemaExoFocusController.fpOpOnPlaybackStoppedOrPaused(false);
        }
        CinemaSessionController.INSTANCE.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$playUrlInExo$3$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return CinemaSessionController$playUrlInExo$3.onIsPlayingChanged$lambda$5(isPlaying, (CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onIsPlayingChanged$lambda$5(boolean z, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, z, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -32769, 15, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007c  */
    public void onPlayerError(final PlaybackException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (CinemaSessionController.exoPlayer != this.$player) {
            return;
        }
        this.$logger.invoke("ExoPlayer error code=" + error.getErrorCodeName() + " bypassAudio=" + this.$bypassAudioProcessor + " forceHls=" + this.$forceHlsMime + " mode=" + this.$mode);
        if (this.$mode == CinemaMode.NETWORK_VIDEO) {
            Throwable th = (Throwable) error;
            HttpDataSource.InvalidResponseCodeException invalidResponseCodeExceptionFpLookupResp = CinemaHttpFailure.INSTANCE.fpLookupResp(th);
            Object obj = this.$failedLoadType.element;
            Ref.ObjectRef<Uri> objectRef = this.$failedLoadUri;
            Ref.ObjectRef<Integer> objectRef2 = this.$failedLoadCode;
            if (invalidResponseCodeExceptionFpLookupResp == null || !Intrinsics.areEqual(objectRef.element, invalidResponseCodeExceptionFpLookupResp.dataSpec.uri)) {
                obj = null;
            } else {
                Integer num = (Integer) objectRef2.element;
                int i = invalidResponseCodeExceptionFpLookupResp.responseCode;
                if (num == null || num.intValue() != i) {
                    obj = null;
                }
            }
            final CinemaHttpFailure cinemaHttpFailureFrom = CinemaHttpFailure.INSTANCE.from(th, (Integer) obj);
            if (cinemaHttpFailureFrom != null) {
                this.$logger.invoke("Channel HTTP failure status=" + cinemaHttpFailureFrom.getCode() + " host=" + cinemaHttpFailureFrom.getHost() + " stage=" + cinemaHttpFailureFrom.getStage());
                CinemaChannel cinemaChannel = CinemaSessionController.currentNetworkChannel;
                if (cinemaChannel != null) {
                    CinemaChannelHealth.INSTANCE.put(cinemaChannel, new CinemaChannelCheck(false, "HTTP " + cinemaHttpFailureFrom.getCode(), 0L, 4, null));
                }
                if (CinemaSessionController.INSTANCE.fpAttemptUpcomingNetCh(this.$player)) {
                    return;
                }
                CinemaSessionController.INSTANCE.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$playUrlInExo$3$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj2) {
                        return CinemaSessionController$playUrlInExo$3.onPlayerError$lambda$8(cinemaHttpFailureFrom, (CinemaUiState) obj2);
                    }
                });
                return;
            }
        }
        if ((error.errorCode == 5001 || error.errorCode == 5002 || error.errorCode == 5004 || error.errorCode == 5003) && !this.$effectiveBypass) {
            CinemaSessionController.INSTANCE.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$playUrlInExo$3$$ExternalSyntheticLambda4
                public final Object invoke(Object obj2) {
                    return CinemaSessionController$playUrlInExo$3.onPlayerError$lambda$9((CinemaUiState) obj2);
                }
            });
            CinemaSessionController.INSTANCE.fpStreamUriInExo(this.$url, this.$title, this.$mode, this.$startPosMs, this.$autoPlay, true, this.$forceHlsMime, this.$headers, true);
            return;
        }
        boolean z = error.errorCode == 3003 || error.errorCode == 3001 || error.errorCode == 3004;
        if (z && !this.$forceHlsMime) {
            CinemaSessionController.INSTANCE.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$playUrlInExo$3$$ExternalSyntheticLambda5
                public final Object invoke(Object obj2) {
                    return CinemaSessionController$playUrlInExo$3.onPlayerError$lambda$10((CinemaUiState) obj2);
                }
            });
            CinemaSessionController.INSTANCE.fpStreamUriInExo(this.$url, this.$title, this.$mode, this.$startPosMs, this.$autoPlay, this.$bypassAudioProcessor, true, this.$headers, true);
            return;
        }
        if (this.$mode == CinemaMode.NETWORK_VIDEO && (z || SetsKt.setOf(new Integer[]{2001, 2002, 2004, 2003, 2007, 2000, 3002, 4005, 4004, 4003}).contains(Integer.valueOf(error.errorCode)))) {
            CinemaChannel cinemaChannel2 = CinemaSessionController.currentNetworkChannel;
            if (cinemaChannel2 != null) {
                CinemaChannelHealth.INSTANCE.put(cinemaChannel2, new CinemaChannelCheck(false, "播放失败", 0L, 4, null));
            }
            if (CinemaSessionController.INSTANCE.fpAttemptUpcomingNetCh(this.$player)) {
                return;
            }
        }
        CinemaSessionController cinemaSessionController = CinemaSessionController.INSTANCE;
        final CinemaMode cinemaMode = this.$mode;
        cinemaSessionController.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$playUrlInExo$3$$ExternalSyntheticLambda6
            public final Object invoke(Object obj2) {
                return CinemaSessionController$playUrlInExo$3.onPlayerError$lambda$12(cinemaMode, error, (CinemaUiState) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onPlayerError$lambda$8(CinemaHttpFailure cinemaHttpFailure, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, cinemaHttpFailure.userMessage(), null, null, -32769, 13, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onPlayerError$lambda$9(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, CinemaSessionController.INSTANCE.fpFetchUseChinese() ? "切换原声 2.0 通道重试中..." : "Retrying in stereo…", null, null, -1, 13, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onPlayerError$lambda$10(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, CinemaSessionController.INSTANCE.fpFetchUseChinese() ? "尝试 HLS 流媒体模式重连..." : "Reconnecting via HLS…", null, null, -1, 13, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onPlayerError$lambda$12(CinemaMode cinemaMode, PlaybackException playbackException, CinemaUiState cinemaUiState) {
        String str;
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        if (cinemaMode == CinemaMode.NETWORK_VIDEO) {
            str = (CinemaSessionController.INSTANCE.fpFetchUseChinese() ? "频道暂不可播 (" : "Channel unavailable (") + playbackException.getErrorCodeName() + (CinemaSessionController.INSTANCE.fpFetchUseChinese() ? ")，可重试或切换频道" : "). Retry or choose another channel.");
        } else {
            str = (CinemaSessionController.INSTANCE.fpFetchUseChinese() ? "视频加载失败 (" : "Video failed to load (") + playbackException.getErrorCodeName() + (CinemaSessionController.INSTANCE.fpFetchUseChinese() ? ")，请检查车机网络或切换清晰度重试" : "). Check your network or try a different video quality.");
        }
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, str, null, null, -32769, 13, null);
    }
}
