package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoSurfaceHandoff.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¨\u0006\b"}, d2 = {"detachAction", "Lcom/shilapi/xcertplay/media/DetachOutcome;", "current", "", "leaving", "park", "", "hasDecoder", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class VideoSurfaceHandoffKt {
    public static final DetachOutcome fpUnmountOp(Object obj, Object obj2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(obj2, "leaving");
        if (obj != obj2) {
            return DetachOutcome.NOT_RENDERING;
        }
        if (z && z2) {
            return DetachOutcome.PARKED;
        }
        return DetachOutcome.RELEASED;
    }
}
