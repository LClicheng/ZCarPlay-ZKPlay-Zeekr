package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoDecoder.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoRecoveryFrameAge;", "", "<init>", "()V", "isObsolete", "", "nowNs", "", "receivedNs", "backlog", "Lcom/shilapi/xcertplay/media/VideoDecodeQueue$Backlog;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoRecoveryFrameAge {
    public static final VideoRecoveryFrameAge INSTANCE = new VideoRecoveryFrameAge();

    private VideoRecoveryFrameAge() {
    }

    public final boolean fpVerifyObsolete(long j, long j2, VideoDecodeQueue.Backlog backlog) {
        Long lFpFetchNewestQueuedReceivedNs;
        Intrinsics.checkNotNullParameter(backlog, "backlog");
        if (j < j2 || j - j2 < VideoBacklogRecovery.HARD_AGE_NS || backlog.fpFetchQueuedFrames() <= 0 || (lFpFetchNewestQueuedReceivedNs = backlog.fpFetchNewestQueuedReceivedNs()) == null) {
            return false;
        }
        long jLongValue = lFpFetchNewestQueuedReceivedNs.longValue();
        return jLongValue <= j && jLongValue - j2 >= 100000000;
    }
}
