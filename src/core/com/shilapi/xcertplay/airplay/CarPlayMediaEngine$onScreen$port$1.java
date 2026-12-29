package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: CarPlayMediaEngine.kt */
@kotlin.Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0011\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0096\u0001J\u0011\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0001J!\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0001J\u0011\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH\u0096\u0001¨\u0006\u0011"}, d2 = {"com/shilapi/xcertplay/airplay/CarPlayMediaEngine$onScreen$port$1", "Lcom/shilapi/xcertplay/airplay/ScreenStream$Listener;", "onClosed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cause", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onCodec", "codec", "Lcom/shilapi/xcertplay/airplay/VideoCodec;", "onConfig", "codecData", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onFrame", "naluBytes", "senderNanos", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "arrivalNanos", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayMediaEngine$onScreen$port$1 implements com.shilapi.xcertplay.airplay.ScreenStream.Listener {
    private final /* synthetic */ com.shilapi.xcertplay.airplay.ScreenStream.Listener $$delegate_0;
    final /* synthetic */ com.shilapi.xcertplay.airplay.ScreenStream $screen;
    final /* synthetic */ com.shilapi.xcertplay.airplay.AirPlaySession $session;
    final /* synthetic */ com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey $streamKey;
    final /* synthetic */ int $type;
    final /* synthetic */ com.shilapi.xcertplay.airplay.CarPlayMediaEngine this$0;

    @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
    public void onCodec(com.shilapi.xcertplay.airplay.VideoCodec codec) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codec, "codec");
        this.$$delegate_0.onCodec(codec);
    }

    @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
    public void onConfig(byte[] codecData) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codecData, "codecData");
        this.$$delegate_0.onConfig(codecData);
    }

    @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
    public void onFrame(byte[] naluBytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(naluBytes, "naluBytes");
        this.$$delegate_0.onFrame(naluBytes);
    }

    @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
    public void onFrame(byte[] naluBytes, long senderNanos, long arrivalNanos) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(naluBytes, "naluBytes");
        this.$$delegate_0.onFrame(naluBytes, senderNanos, arrivalNanos);
    }

    CarPlayMediaEngine$onScreen$port$1(int i, final com.shilapi.xcertplay.airplay.CarPlayMediaEngine carPlayMediaEngine, final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey, final com.shilapi.xcertplay.airplay.ScreenStream screenStream, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
        this.$type = i;
        this.this$0 = carPlayMediaEngine;
        this.$streamKey = streamKey;
        this.$screen = screenStream;
        this.$session = airPlaySession;
        this.$$delegate_0 = com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt.fpActiveSurfaceSink(i, carPlayMediaEngine.sink, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$onScreen$port$1$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.airplay.CarPlayMediaEngine$onScreen$port$1.__delegate_0$lambda$0(carPlayMediaEngine, streamKey, screenStream));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean __delegate_0$lambda$0(com.shilapi.xcertplay.airplay.CarPlayMediaEngine carPlayMediaEngine, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey, com.shilapi.xcertplay.airplay.ScreenStream screenStream) {
        return carPlayMediaEngine.streams.get(streamKey) == screenStream;
    }

    @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
    public void onClosed(java.lang.Throwable cause) {
        java.lang.String message;
        int i = this.$type;
        if (cause == null || (message = cause.getMessage()) == null) {
            message = "peer EOF";
        }
        com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "screen stream ended type=" + i + " reason=" + message);
        if (this.this$0.streams.remove(this.$streamKey, this.$screen)) {
            this.this$0.sink.onScreenStreamActive(this.$type, false);
        }
        this.$session.close();
    }
}
