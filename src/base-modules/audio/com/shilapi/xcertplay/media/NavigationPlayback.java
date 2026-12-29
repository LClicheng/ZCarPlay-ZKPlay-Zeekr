package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationPlayback.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\r\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nJ3\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0000¢\u0006\u0002\b\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/media/NavigationPlayback;", "", "<init>", "()V", "tracker", "Lcom/shilapi/xcertplay/media/NavigationPlaybackTracker;", "snapshot", "Lcom/shilapi/xcertplay/media/NavigationPlaybackSnapshot;", "open", "Lcom/shilapi/xcertplay/media/NavigationPlaybackTracker$Token;", "open$shared", "played", "", "token", "streamType", "", "bufferedMillis", "", "priorityVoice", "", "played$shared", "(Lcom/shilapi/xcertplay/media/NavigationPlaybackTracker$Token;Ljava/lang/Integer;JZ)V", "close", "close$shared", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class NavigationPlayback {
    public static final NavigationPlayback INSTANCE = new NavigationPlayback();
    private static final NavigationPlaybackTracker tracker = new NavigationPlaybackTracker(null, 0, 3, null);

    private NavigationPlayback() {
    }

    public final NavigationPlaybackSnapshot snapshot() {
        return tracker.snapshot();
    }

    public final NavigationPlaybackTracker.Token open$shared() {
        return tracker.open();
    }

    public static /* synthetic */ void played$shared$default(NavigationPlayback navigationPlayback, NavigationPlaybackTracker.Token token, Integer num, long j, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        navigationPlayback.played$shared(token, num, j, z);
    }

    public final void played$shared(NavigationPlaybackTracker.Token token, Integer streamType, long bufferedMillis, boolean priorityVoice) {
        Intrinsics.checkNotNullParameter(token, "token");
        tracker.fpOpPlayed(token, streamType, bufferedMillis, priorityVoice);
    }

    public final void close$shared(NavigationPlaybackTracker.Token token) {
        Intrinsics.checkNotNullParameter(token, "token");
        tracker.close(token);
    }
}
