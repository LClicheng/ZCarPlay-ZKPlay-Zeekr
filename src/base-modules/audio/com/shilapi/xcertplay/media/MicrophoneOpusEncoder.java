package com.shilapi.xcertplay.media;

import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MicrophoneOpusEncoder.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/media/MicrophoneOpusEncoder;", "Ljava/io/Closeable;", "implementation", "", "getImplementation", "()Ljava/lang/String;", "available", "", "getAvailable", "()Z", "encode", "", "", "pcm", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public interface MicrophoneOpusEncoder extends Closeable {
    List<byte[]> encode(byte[] pcm);

    boolean getAvailable();

    String getImplementation();
}
