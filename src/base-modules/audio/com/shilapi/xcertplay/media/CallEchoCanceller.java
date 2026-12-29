package com.shilapi.xcertplay.media;

import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: compiled from: SpeexEchoCanceller.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0017\n\u0000\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/media/CallEchoCanceller;", "Ljava/io/Closeable;", "frameSamples", "", "getFrameSamples", "()I", "process", "", "frame", "", "reference", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public interface CallEchoCanceller extends Closeable {
    int getFrameSamples();

    boolean process(byte[] frame, short[] reference);
}
