package com.zcplay.ext.cinema;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.AudioProcessorChain;
import androidx.media3.common.audio.SonicAudioProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaAudioPipeline.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0016¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaExoAudioProcessorChain;", "Landroidx/media3/common/audio/AudioProcessorChain;", "cinemaProcessor", "Landroidx/media3/common/audio/AudioProcessor;", "sonicProcessor", "Landroidx/media3/common/audio/SonicAudioProcessor;", "<init>", "(Landroidx/media3/common/audio/AudioProcessor;Landroidx/media3/common/audio/SonicAudioProcessor;)V", "processors", "", "[Landroidx/media3/common/audio/AudioProcessor;", "getAudioProcessors", "()[Landroidx/media3/common/audio/AudioProcessor;", "applyPlaybackParameters", "Landroidx/media3/common/PlaybackParameters;", "playbackParameters", "applySkipSilenceEnabled", "", "skipSilenceEnabled", "getMediaDuration", "", "playoutDuration", "getSkippedOutputFrameCount", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaExoAudioProcessorChain implements AudioProcessorChain {
    private final AudioProcessor cinemaProcessor;
    private final AudioProcessor[] processors;
    private final SonicAudioProcessor sonicProcessor;

    public boolean applySkipSilenceEnabled(boolean skipSilenceEnabled) {
        return false;
    }

    public long getSkippedOutputFrameCount() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CinemaExoAudioProcessorChain(AudioProcessor audioProcessor, SonicAudioProcessor sonicAudioProcessor) {
        Intrinsics.checkNotNullParameter(audioProcessor, "cinemaProcessor");
        Intrinsics.checkNotNullParameter(sonicAudioProcessor, "sonicProcessor");
        this.cinemaProcessor = audioProcessor;
        this.sonicProcessor = sonicAudioProcessor;
        this.processors = new AudioProcessor[]{sonicAudioProcessor, audioProcessor};
    }

    public /* synthetic */ CinemaExoAudioProcessorChain(AudioProcessor audioProcessor, SonicAudioProcessor sonicAudioProcessor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(audioProcessor, (i & 2) != 0 ? new SonicAudioProcessor() : sonicAudioProcessor);
    }

    /* JADX INFO: renamed from: getAudioProcessors, reason: from getter */
    public AudioProcessor[] getProcessors() {
        return this.processors;
    }

    public PlaybackParameters applyPlaybackParameters(PlaybackParameters playbackParameters) {
        Intrinsics.checkNotNullParameter(playbackParameters, "playbackParameters");
        float fSanitize = CinemaPlaybackSpeed.INSTANCE.sanitize(playbackParameters.speed);
        Float fValueOf = Float.valueOf(playbackParameters.pitch);
        float fFloatValue = fValueOf.floatValue();
        if (Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue <= 0.0f) {
            fValueOf = null;
        }
        float fCoerceIn = fValueOf != null ? RangesKt.coerceIn(fValueOf.floatValue(), 0.5f, 2.0f) : 1.0f;
        this.sonicProcessor.setSpeed(fSanitize);
        this.sonicProcessor.setPitch(fCoerceIn);
        return new PlaybackParameters(fSanitize, fCoerceIn);
    }

    public long getMediaDuration(long playoutDuration) {
        return this.sonicProcessor.isActive() ? this.sonicProcessor.getMediaDuration(playoutDuration) : playoutDuration;
    }
}
