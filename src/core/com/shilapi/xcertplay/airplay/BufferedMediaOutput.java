package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: BufferedMediaOutput.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 H2\u00020\u0001:\u0001HB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0012H\u0002J\f\u0010\u0017\u001a\u00020\u0006*\u00020\u000bH\u0002J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0006H\u0016J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0012H\u0016J \u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J(\u0010$\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020#H\u0016J\u0010\u0010(\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u000bH\u0016J\u0010\u0010)\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u000bH\u0002J\u0011\u0010*\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u0006H\u0096\u0001J\u0011\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020#H\u0096\u0001J\u0011\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0012H\u0096\u0001J\u0011\u00101\u001a\u00020\u00132\u0006\u00102\u001a\u00020&H\u0096\u0001J\u0019\u00103\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u00104\u001a\u000205H\u0096\u0001J\u0011\u00106\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u000bH\u0096\u0001J\u0019\u00107\u001a\u00020\u00132\u0006\u00108\u001a\u00020#2\u0006\u00109\u001a\u00020\u0006H\u0096\u0001J\u0019\u0010:\u001a\u00020\u00132\u0006\u00108\u001a\u00020#2\u0006\u0010;\u001a\u00020<H\u0096\u0001J\u0019\u0010=\u001a\u00020\u00132\u0006\u00108\u001a\u00020#2\u0006\u0010>\u001a\u00020&H\u0096\u0001J)\u0010?\u001a\u00020\u00132\u0006\u00108\u001a\u00020#2\u0006\u0010@\u001a\u00020&2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020BH\u0096\u0001J\u0019\u0010?\u001a\u00020\u00132\u0006\u00108\u001a\u00020#2\u0006\u0010@\u001a\u00020&H\u0096\u0001J%\u0010D\u001a\u00020\u00132\u0006\u00108\u001a\u00020#2\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0096\u0001J\u001f\u0010F\u001a\u00020\u00132\u0006\u00108\u001a\u00020#2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00130GH\u0096\u0001R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u000ej\b\u0012\u0004\u0012\u00020\u000b`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedMediaOutput;", "Lcom/shilapi/xcertplay/airplay/MediaSink;", "downstream", "<init>", "(Lcom/shilapi/xcertplay/airplay/MediaSink;)V", "bufferedPlaying", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bufferedDrained", "bufferedOpen", "realtimeOpen", "Ljava/util/LinkedHashSet;", "Lcom/shilapi/xcertplay/airplay/AudioStreamId;", "Lkotlin/collections/LinkedHashSet;", "suppressed", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "diagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "setDiagnostic", "report", "message", "buffered", "onBufferedAudioDrained", "drained", "onBufferedAudioPlayback", "playing", "onPriorityVoiceStreamSetup", "audioType", "onAudioStarted", "id", "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "firstSample", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onAudioRtp", "rtp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sample", "onAudioStopped", "suppress", "onAssistantAudioFinished", "onAudioDuck", "ducked", "onBufferedAudioRateChanged", "rate", "onBufferedAudioTransition", "reason", "onIapMessage", "bytes", "onMicrophoneStarted", "config", "Lcom/shilapi/xcertplay/airplay/MicrophoneConfig;", "onMicrophoneStopped", "onScreenStreamActive", "type", "active", "onVideoCodec", "codec", "Lcom/shilapi/xcertplay/airplay/VideoCodec;", "onVideoConfig", "codecData", "onVideoFrame", "naluBytes", "senderNanos", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "arrivalNanos", "setVideoDiagnosticHandler", "handler", "setVideoRecoveryHandler", "Lkotlin/Function0;", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BufferedMediaOutput implements com.shilapi.xcertplay.airplay.MediaSink {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.airplay.BufferedMediaOutput.Companion INSTANCE = new com.shilapi.xcertplay.airplay.BufferedMediaOutput.Companion(null);
    public static final int REALTIME_KEEPALIVE_MAX_RTP_BYTES = 24;
    private static final int RTP_HEADER_BYTES = 12;
    private boolean bufferedDrained;
    private boolean bufferedOpen;
    private boolean bufferedPlaying;
    private volatile kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> diagnostic;
    private final com.shilapi.xcertplay.airplay.MediaSink downstream;
    private final java.util.LinkedHashSet<com.shilapi.xcertplay.airplay.AudioStreamId> realtimeOpen;
    private final java.util.HashSet<com.shilapi.xcertplay.airplay.AudioStreamId> suppressed;

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onAssistantAudioFinished(com.shilapi.xcertplay.airplay.AudioStreamId id) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        this.downstream.onAssistantAudioFinished(id);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onAudioDuck(boolean ducked) {
        this.downstream.onAudioDuck(ducked);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onBufferedAudioRateChanged(int rate) {
        this.downstream.onBufferedAudioRateChanged(rate);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onBufferedAudioTransition(java.lang.String reason) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
        this.downstream.onBufferedAudioTransition(reason);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onIapMessage(byte[] bytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.downstream.onIapMessage(bytes);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onMicrophoneStarted(com.shilapi.xcertplay.airplay.AudioStreamId id, com.shilapi.xcertplay.airplay.MicrophoneConfig config) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
        this.downstream.onMicrophoneStarted(id, config);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onMicrophoneStopped(com.shilapi.xcertplay.airplay.AudioStreamId id) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        this.downstream.onMicrophoneStopped(id);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onScreenStreamActive(int type, boolean active) {
        this.downstream.onScreenStreamActive(type, active);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onVideoCodec(int type, com.shilapi.xcertplay.airplay.VideoCodec codec) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codec, "codec");
        this.downstream.onVideoCodec(type, codec);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onVideoConfig(int type, byte[] codecData) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codecData, "codecData");
        this.downstream.onVideoConfig(type, codecData);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onVideoFrame(int type, byte[] naluBytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(naluBytes, "naluBytes");
        this.downstream.onVideoFrame(type, naluBytes);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onVideoFrame(int type, byte[] naluBytes, long senderNanos, long arrivalNanos) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(naluBytes, "naluBytes");
        this.downstream.onVideoFrame(type, naluBytes, senderNanos, arrivalNanos);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void setVideoDiagnosticHandler(int type, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> handler) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(handler, "handler");
        this.downstream.setVideoDiagnosticHandler(type, handler);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void setVideoRecoveryHandler(int type, kotlin.jvm.functions.Function0<kotlin.Unit> handler) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(handler, "handler");
        this.downstream.setVideoRecoveryHandler(type, handler);
    }

    public BufferedMediaOutput(com.shilapi.xcertplay.airplay.MediaSink mediaSink) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mediaSink, "downstream");
        this.downstream = mediaSink;
        this.realtimeOpen = new java.util.LinkedHashSet<>();
        this.suppressed = new java.util.HashSet<>();
        this.diagnostic = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.BufferedMediaOutput$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.airplay.BufferedMediaOutput.diagnostic$lambda$0((java.lang.String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit diagnostic$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final void fpAssignDiag(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "report");
        this.diagnostic = function1;
    }

    private final void report(java.lang.String message) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.airplay.BufferedMediaOutput bufferedMediaOutput = this;
            this.diagnostic.invoke("Media output: " + message);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    private final boolean fpOpBuffered(com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
        return audioStreamId.getType() == 103 && kotlin.jvm.internal.Intrinsics.areEqual(audioStreamId.getAudioType(), "media");
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public synchronized void onBufferedAudioDrained(boolean drained) {
        if (this.bufferedPlaying && this.bufferedDrained != drained) {
            this.bufferedDrained = drained;
            if (drained) {
                report("buffered-drained=true realtimeOutputs=" + this.realtimeOpen.size());
            }
        }
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public synchronized void onBufferedAudioPlayback(boolean playing) {
        this.bufferedDrained = false;
        if (this.bufferedPlaying == playing) {
            return;
        }
        this.bufferedPlaying = playing;
        report("buffered-playing=" + playing + " realtimeOutputs=" + this.realtimeOpen.size());
        if (playing) {
            java.util.List list = kotlin.collections.CollectionsKt.toList(this.realtimeOpen);
            this.realtimeOpen.clear();
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                this.downstream.onAudioStopped((com.shilapi.xcertplay.airplay.AudioStreamId) it.next());
            }
        } else {
            this.suppressed.clear();
            if (this.bufferedOpen) {
                this.bufferedOpen = false;
                this.downstream.onAudioStopped(new com.shilapi.xcertplay.airplay.AudioStreamId(103, "media"));
            }
        }
        this.downstream.onBufferedAudioPlayback(playing);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onPriorityVoiceStreamSetup(java.lang.String audioType) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioType, "audioType");
        this.downstream.onPriorityVoiceStreamSetup(audioType);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public synchronized void onAudioStarted(com.shilapi.xcertplay.airplay.AudioStreamId id, com.shilapi.xcertplay.airplay.AudioFormat format, int firstSample) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(format, "format");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(format.getAudioType(), "media")) {
            this.downstream.onAudioStarted(id, format, firstSample);
            return;
        }
        if (fpOpBuffered(id)) {
            if (!this.bufferedPlaying) {
                return;
            } else {
                this.bufferedOpen = true;
            }
        } else if (suppress(id)) {
            return;
        } else {
            this.realtimeOpen.add(id);
        }
        report("start type=" + id.getType() + " codec=" + format.getCodec() + " inputChannels=" + format.getChannels() + " buffered=" + this.bufferedPlaying);
        this.downstream.onAudioStarted(id, format, firstSample);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public synchronized void onAudioRtp(com.shilapi.xcertplay.airplay.AudioStreamId id, com.shilapi.xcertplay.airplay.AudioFormat format, byte[] rtp, int sample) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(format, "format");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rtp, "rtp");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(format.getAudioType(), "media")) {
            this.downstream.onAudioRtp(id, format, rtp, sample);
            return;
        }
        if (fpOpBuffered(id)) {
            if (!this.bufferedPlaying) {
                return;
            }
            this.bufferedDrained = false;
            if (!this.bufferedOpen) {
                onAudioStarted(id, format, sample);
            }
            if (!this.bufferedPlaying || !this.bufferedOpen) {
                return;
            }
        } else {
            if (this.bufferedPlaying && this.bufferedDrained && !INSTANCE.fpVerifyRealtimeKeepaliveOrSilence(format, rtp)) {
                report("buffered-yielded-to-realtime type=" + id.getType() + " rtpBytes=" + rtp.length);
                onBufferedAudioPlayback(false);
            }
            if (suppress(id)) {
                return;
            }
            if (!this.realtimeOpen.contains(id)) {
                if (INSTANCE.fpVerifySilentStandbyPacket(format, rtp)) {
                    return;
                } else {
                    onAudioStarted(id, format, sample);
                }
            }
            if (!this.bufferedPlaying) {
                if (!this.realtimeOpen.contains(id)) {
                }
            }
            return;
        }
        this.downstream.onAudioRtp(id, format, rtp, sample);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public synchronized void onAudioStopped(com.shilapi.xcertplay.airplay.AudioStreamId id) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(id.getAudioType(), "media")) {
            this.downstream.onAudioStopped(id);
            return;
        }
        if (fpOpBuffered(id)) {
            if (!this.bufferedOpen) {
                return;
            } else {
                this.bufferedOpen = false;
            }
        } else if (!this.realtimeOpen.remove(id)) {
            return;
        }
        report("stop type=" + id.getType() + " buffered=" + this.bufferedPlaying);
        this.downstream.onAudioStopped(id);
    }

    private final boolean suppress(com.shilapi.xcertplay.airplay.AudioStreamId id) {
        if (!this.bufferedPlaying) {
            return false;
        }
        if (this.bufferedDrained || !this.suppressed.add(id)) {
            return true;
        }
        report("realtime-suppressed type=" + id.getType() + " reason=buffered-playing");
        return true;
    }

    /* JADX INFO: compiled from: BufferedMediaOutput.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedMediaOutput$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "RTP_HEADER_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "REALTIME_KEEPALIVE_MAX_RTP_BYTES", "isRealtimeKeepaliveOrSilence", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "rtp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isSilentStandbyPacket", "isZeroLpcmPayload", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean fpVerifyRealtimeKeepaliveOrSilence(com.shilapi.xcertplay.airplay.AudioFormat audioFormat, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioFormat, "format");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "rtp");
            if (bArr.length <= 24) {
                return true;
            }
            if (audioFormat.getCodec() == com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM) {
                return fpVerifyZeroLpcmPayload(bArr);
            }
            return false;
        }

        public final boolean fpVerifySilentStandbyPacket(com.shilapi.xcertplay.airplay.AudioFormat audioFormat, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioFormat, "format");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "rtp");
            if (audioFormat.getCodec() == com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM) {
                return bArr.length > 12 && fpVerifyZeroLpcmPayload(bArr);
            }
            return bArr.length > 12 && (bArr[0] & 192) == 128 && bArr.length <= 24;
        }

        private final boolean fpVerifyZeroLpcmPayload(byte[] bArr) {
            int length = bArr.length;
            for (int i = 12; i < length; i++) {
                if (bArr[i] != 0) {
                    return false;
                }
            }
            return true;
        }
    }
}
