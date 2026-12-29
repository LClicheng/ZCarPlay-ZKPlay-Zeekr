package com.shilapi.xcertplay.media;

import com.shilapi.xcertplay.airplay.VideoCodec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoDecodeQueue.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\nR\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoReferenceChain;", "", "<init>", "()V", "value", "", "needsKeyFrame", "getNeedsKeyFrame", "()Z", "reset", "", "accepts", "bytes", "", "codec", "Lcom/shilapi/xcertplay/airplay/VideoCodec;", "onQueued", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoReferenceChain {
    private boolean needsKeyFrame = true;

    /* JADX INFO: renamed from: fpFetchNeedsTokSlice, reason: from getter */
    public final boolean getNeedsKeyFrame() {
        return this.needsKeyFrame;
    }

    public final void reset() {
        this.needsKeyFrame = true;
    }

    public final boolean accepts(byte[] bytes, VideoCodec codec) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(codec, "codec");
        return !this.needsKeyFrame || MediaCodecSupport.INSTANCE.isRandomAccess(bytes, codec);
    }

    public final void fpOpOnQueued() {
        this.needsKeyFrame = false;
    }
}
