package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: AndroidMediaSink.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class AndroidMediaSink$newVideoDecoder$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<com.shilapi.xcertplay.media.VideoDecoder, kotlin.Unit> {
    AndroidMediaSink$newVideoDecoder$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.media.AndroidMediaSink.class, "onVideoDecoderExit", "onVideoDecoderExit(Lcom/shilapi/xcertplay/media/VideoDecoder;)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((com.shilapi.xcertplay.media.VideoDecoder) obj);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(com.shilapi.xcertplay.media.VideoDecoder videoDecoder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(videoDecoder, "p0");
        ((com.shilapi.xcertplay.media.AndroidMediaSink) this.receiver).onVideoDecoderExit(videoDecoder);
    }
}
