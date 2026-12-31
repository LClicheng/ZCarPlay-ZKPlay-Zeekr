package com.shilapi.xcertplay.media;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.shilapi.xcertplay.DiagnosticLog;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/media/OpusEncoder;", "Lcom/shilapi/xcertplay/media/MicrophoneOpusEncoder;", "bitrate", "", "<init>", "(I)V", "implementation", "", "getImplementation", "()Ljava/lang/String;", "codec", "Landroid/media/MediaCodec;", "bufferInfo", "Landroid/media/MediaCodec$BufferInfo;", "presentationTimeUs", "", "closed", "", "outputPackets", "available", "getAvailable", "()Z", "encode", "", "", "pcm", "drain", "close", "", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class OpusEncoder implements MicrophoneOpusEncoder {

    @Deprecated
    public static final int CHANNELS = 1;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int FIRST_PACKET_LOG_COUNT = 3;

    @Deprecated
    public static final long INPUT_DURATION_US = 20000;

    @Deprecated
    public static final long INPUT_TIMEOUT_US = 10000;

    @Deprecated
    public static final int MAX_INPUT_BYTES = 4096;

    @Deprecated
    public static final int SAMPLE_RATE = 48000;

    @Deprecated
    public static final String TAG = "xcertplay-usb";
    private final MediaCodec.BufferInfo bufferInfo;
    private boolean closed;
    private final MediaCodec codec;
    private final String implementation = "mediacodec";
    private int outputPackets;
    private long presentationTimeUs;

    public OpusEncoder(int i) {
        MediaCodec mediaCodec = null;
        try {
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/opus", 48000, 1);
            mediaFormatCreateAudioFormat.setInteger("bitrate", i);
            mediaFormatCreateAudioFormat.setInteger("max-input-size", MAX_INPUT_BYTES);
            Intrinsics.checkNotNullExpressionValue(mediaFormatCreateAudioFormat, "apply(...)");
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("audio/opus");
            mediaCodec = mediaCodecCreateEncoderByType;
            mediaCodecCreateEncoderByType.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            mediaCodecCreateEncoderByType.start();
            DiagnosticLog.i("xcertplay-usb", "Opus microphone encoder started bitrate=" + i);
        } catch (Exception e) {
            if (mediaCodec != null) {
                try {
                    mediaCodec.release();
                } catch (Exception unused) {
                }
                mediaCodec = null;
            }
            DiagnosticLog.w("xcertplay-usb", "Opus microphone encoder unavailable", e);
        }
        this.codec = mediaCodec;
        this.bufferInfo = new MediaCodec.BufferInfo();
    }

    @Override // com.shilapi.xcertplay.media.MicrophoneOpusEncoder
    public String getImplementation() {
        return this.implementation;
    }

    @Override // com.shilapi.xcertplay.media.MicrophoneOpusEncoder
    public boolean getAvailable() {
        return (this.codec == null || this.closed) ? false : true;
    }

    @Override // com.shilapi.xcertplay.media.MicrophoneOpusEncoder
    public List<byte[]> encode(byte[] pcm) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        MediaCodec mediaCodec = this.codec;
        if (mediaCodec != null && !this.closed) {
            try {
                int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(INPUT_TIMEOUT_US);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer inputBuffer = mediaCodec.getInputBuffer(iDequeueInputBuffer);
                    if (inputBuffer == null || pcm.length > inputBuffer.remaining()) {
                        mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, 0, this.presentationTimeUs, 0);
                    } else {
                        inputBuffer.clear();
                        inputBuffer.put(pcm);
                        mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, pcm.length, this.presentationTimeUs, 0);
                        this.presentationTimeUs += INPUT_DURATION_US;
                    }
                }
                return drain();
            } catch (Exception e) {
                DiagnosticLog.w("xcertplay-usb", "Opus microphone input dequeue failed", e);
                return CollectionsKt.emptyList();
            }
        }
        return CollectionsKt.emptyList();
    }

    private final List<byte[]> drain() {
        MediaCodec mediaCodec = this.codec;
        if (mediaCodec == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        while (!this.closed) {
            try {
                int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(this.bufferInfo, 0L);
                if (iDequeueOutputBuffer == -1) {
                    return arrayList;
                }
                if (iDequeueOutputBuffer != -2 && iDequeueOutputBuffer >= 0) {
                    if ((this.bufferInfo.flags & 2) != 0) {
                        mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    } else {
                        ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                        if (outputBuffer != null && this.bufferInfo.size > 0) {
                            int i = this.bufferInfo.size;
                            byte[] bArr = new byte[i];
                            outputBuffer.position(this.bufferInfo.offset);
                            outputBuffer.limit(this.bufferInfo.offset + this.bufferInfo.size);
                            outputBuffer.get(bArr);
                            arrayList.add(bArr);
                            int i2 = this.outputPackets + 1;
                            this.outputPackets = i2;
                            if (i2 <= 3) {
                                DiagnosticLog.i("xcertplay-usb", "Opus microphone packet=" + i2 + " bytes=" + i);
                            }
                        }
                        mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    }
                }
            } catch (Exception e) {
                DiagnosticLog.w("xcertplay-usb", "Opus microphone output dequeue failed", e);
                return arrayList;
            }
        }
        return arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        MediaCodec mediaCodec = this.codec;
        if (mediaCodec == null) {
            return;
        }
        try {
            mediaCodec.stop();
        } catch (Exception unused) {
        }
        try {
            mediaCodec.release();
        } catch (Exception unused2) {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/media/OpusEncoder$Companion;", "", "<init>", "()V", "TAG", "", "SAMPLE_RATE", "", "CHANNELS", "INPUT_TIMEOUT_US", "", "INPUT_DURATION_US", "MAX_INPUT_BYTES", "FIRST_PACKET_LOG_COUNT", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
