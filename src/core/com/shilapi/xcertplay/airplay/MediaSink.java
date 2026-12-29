package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: CarPlayMediaEngine.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\nH\u0016J(\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u001e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012H\u0016J$\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0014H\u0016J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J \u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0005H\u0016J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0015H\u0016J(\u0010!\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0005H\u0016J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0018H\u0016J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0018H\u0016J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0005H\u0016J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0015H\u0016J\u0018\u0010.\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010/\u001a\u000200H\u0016J\u0010\u00101\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\nH\u0016J\u0010\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u0018H\u0016¨\u00066À\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/airplay/MediaSink;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onVideoCodec", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "type", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "codec", "Lcom/shilapi/xcertplay/airplay/VideoCodec;", "onVideoConfig", "codecData", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onVideoFrame", "naluBytes", "senderNanos", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "arrivalNanos", "setVideoRecoveryHandler", "handler", "Lkotlin/Function0;", "setVideoDiagnosticHandler", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onScreenStreamActive", "active", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onAudioStarted", "id", "Lcom/shilapi/xcertplay/airplay/AudioStreamId;", "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "firstSample", "onPriorityVoiceStreamSetup", "audioType", "onAudioRtp", "rtp", "sample", "onAudioStopped", "onAssistantAudioFinished", "onBufferedAudioPlayback", "playing", "onBufferedAudioDrained", "drained", "onBufferedAudioRateChanged", "rate", "onBufferedAudioTransition", "reason", "onMicrophoneStarted", "config", "Lcom/shilapi/xcertplay/airplay/MicrophoneConfig;", "onMicrophoneStopped", "onIapMessage", "bytes", "onAudioDuck", "ducked", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MediaSink {
    default void onAudioDuck(boolean ducked) {
    }

    default void onAudioRtp(com.shilapi.xcertplay.airplay.AudioStreamId id, com.shilapi.xcertplay.airplay.AudioFormat format, byte[] rtp, int sample) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(format, "format");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rtp, "rtp");
    }

    default void onAudioStarted(com.shilapi.xcertplay.airplay.AudioStreamId id, com.shilapi.xcertplay.airplay.AudioFormat format, int firstSample) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(format, "format");
    }

    default void onAudioStopped(com.shilapi.xcertplay.airplay.AudioStreamId id) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
    }

    default void onBufferedAudioDrained(boolean drained) {
    }

    default void onBufferedAudioPlayback(boolean playing) {
    }

    default void onBufferedAudioRateChanged(int rate) {
    }

    default void onBufferedAudioTransition(java.lang.String reason) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
    }

    default void onIapMessage(byte[] bytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
    }

    default void onMicrophoneStarted(com.shilapi.xcertplay.airplay.AudioStreamId id, com.shilapi.xcertplay.airplay.MicrophoneConfig config) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
    }

    default void onMicrophoneStopped(com.shilapi.xcertplay.airplay.AudioStreamId id) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
    }

    default void onPriorityVoiceStreamSetup(java.lang.String audioType) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioType, "audioType");
    }

    default void onScreenStreamActive(int type, boolean active) {
    }

    default void onVideoCodec(int type, com.shilapi.xcertplay.airplay.VideoCodec codec) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codec, "codec");
    }

    default void onVideoConfig(int type, byte[] codecData) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codecData, "codecData");
    }

    default void onVideoFrame(int type, byte[] naluBytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(naluBytes, "naluBytes");
    }

    default void setVideoDiagnosticHandler(int type, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> handler) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(handler, "handler");
    }

    default void setVideoRecoveryHandler(int type, kotlin.jvm.functions.Function0<kotlin.Unit> handler) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(handler, "handler");
    }

    /* JADX INFO: compiled from: CarPlayMediaEngine.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static void fpOnVisualCodec(com.shilapi.xcertplay.airplay.MediaSink mediaSink, int i, com.shilapi.xcertplay.airplay.VideoCodec videoCodec) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(videoCodec, "codec");
            com.shilapi.xcertplay.airplay.MediaSink.super.onVideoCodec(i, videoCodec);
        }

        @java.lang.Deprecated
        public static void onVideoConfig(com.shilapi.xcertplay.airplay.MediaSink mediaSink, int i, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "codecData");
            com.shilapi.xcertplay.airplay.MediaSink.super.onVideoConfig(i, bArr);
        }

        @java.lang.Deprecated
        public static void onVideoFrame(com.shilapi.xcertplay.airplay.MediaSink mediaSink, int i, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "naluBytes");
            com.shilapi.xcertplay.airplay.MediaSink.super.onVideoFrame(i, bArr);
        }

        @java.lang.Deprecated
        public static void onVideoFrame(com.shilapi.xcertplay.airplay.MediaSink mediaSink, int i, byte[] bArr, long j, long j2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "naluBytes");
            com.shilapi.xcertplay.airplay.MediaSink.super.onVideoFrame(i, bArr, j, j2);
        }

        @java.lang.Deprecated
        public static void fpAssignVisualRescueProc(com.shilapi.xcertplay.airplay.MediaSink mediaSink, int i, kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "handler");
            com.shilapi.xcertplay.airplay.MediaSink.super.setVideoRecoveryHandler(i, function0);
        }

        @java.lang.Deprecated
        public static void fpAssignVisualDiagProc(com.shilapi.xcertplay.airplay.MediaSink mediaSink, int i, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "handler");
            com.shilapi.xcertplay.airplay.MediaSink.super.setVideoDiagnosticHandler(i, function1);
        }

        @java.lang.Deprecated
        public static void fpOnSurfaceStreamLive(com.shilapi.xcertplay.airplay.MediaSink mediaSink, int i, boolean z) {
            com.shilapi.xcertplay.airplay.MediaSink.super.onScreenStreamActive(i, z);
        }

        @java.lang.Deprecated
        public static void fpOnSoundStarted(com.shilapi.xcertplay.airplay.MediaSink mediaSink, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, int i) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioStreamId, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioFormat, "format");
            com.shilapi.xcertplay.airplay.MediaSink.super.onAudioStarted(audioStreamId, audioFormat, i);
        }

        @java.lang.Deprecated
        public static void fpOnPrioritySpeechStreamSetup(com.shilapi.xcertplay.airplay.MediaSink mediaSink, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "audioType");
            com.shilapi.xcertplay.airplay.MediaSink.super.onPriorityVoiceStreamSetup(str);
        }

        @java.lang.Deprecated
        public static void fpOnSoundRtp(com.shilapi.xcertplay.airplay.MediaSink mediaSink, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, byte[] bArr, int i) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioStreamId, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioFormat, "format");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "rtp");
            com.shilapi.xcertplay.airplay.MediaSink.super.onAudioRtp(audioStreamId, audioFormat, bArr, i);
        }

        @java.lang.Deprecated
        public static void fpOnSoundStopped(com.shilapi.xcertplay.airplay.MediaSink mediaSink, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioStreamId, "id");
            com.shilapi.xcertplay.airplay.MediaSink.super.onAudioStopped(audioStreamId);
        }

        @java.lang.Deprecated
        public static void fpOnAssistantSoundFinished(com.shilapi.xcertplay.airplay.MediaSink mediaSink, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioStreamId, "id");
            com.shilapi.xcertplay.airplay.MediaSink.super.onAssistantAudioFinished(audioStreamId);
        }

        @java.lang.Deprecated
        public static void fpOnBufferedSoundPlayback(com.shilapi.xcertplay.airplay.MediaSink mediaSink, boolean z) {
            com.shilapi.xcertplay.airplay.MediaSink.super.onBufferedAudioPlayback(z);
        }

        @java.lang.Deprecated
        public static void fpOnBufferedSoundDrained(com.shilapi.xcertplay.airplay.MediaSink mediaSink, boolean z) {
            com.shilapi.xcertplay.airplay.MediaSink.super.onBufferedAudioDrained(z);
        }

        @java.lang.Deprecated
        public static void fpOnBufferedSoundFreqChanged(com.shilapi.xcertplay.airplay.MediaSink mediaSink, int i) {
            com.shilapi.xcertplay.airplay.MediaSink.super.onBufferedAudioRateChanged(i);
        }

        @java.lang.Deprecated
        public static void fpOnBufferedSoundTransition(com.shilapi.xcertplay.airplay.MediaSink mediaSink, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "reason");
            com.shilapi.xcertplay.airplay.MediaSink.super.onBufferedAudioTransition(str);
        }

        @java.lang.Deprecated
        public static void fpOnCaptureStarted(com.shilapi.xcertplay.airplay.MediaSink mediaSink, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId, com.shilapi.xcertplay.airplay.MicrophoneConfig microphoneConfig) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioStreamId, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(microphoneConfig, "config");
            com.shilapi.xcertplay.airplay.MediaSink.super.onMicrophoneStarted(audioStreamId, microphoneConfig);
        }

        @java.lang.Deprecated
        public static void fpOnCaptureStopped(com.shilapi.xcertplay.airplay.MediaSink mediaSink, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioStreamId, "id");
            com.shilapi.xcertplay.airplay.MediaSink.super.onMicrophoneStopped(audioStreamId);
        }

        @java.lang.Deprecated
        public static void fpOnIapPacket(com.shilapi.xcertplay.airplay.MediaSink mediaSink, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
            com.shilapi.xcertplay.airplay.MediaSink.super.onIapMessage(bArr);
        }

        @java.lang.Deprecated
        public static void fpOnSoundDuck(com.shilapi.xcertplay.airplay.MediaSink mediaSink, boolean z) {
            com.shilapi.xcertplay.airplay.MediaSink.super.onAudioDuck(z);
        }
    }

    default void onVideoFrame(int type, byte[] naluBytes, long senderNanos, long arrivalNanos) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(naluBytes, "naluBytes");
        onVideoFrame(type, naluBytes);
    }

    default void onAssistantAudioFinished(com.shilapi.xcertplay.airplay.AudioStreamId id) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        onAudioStopped(id);
    }
}
