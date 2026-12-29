package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: TrialAccess.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/media/TrialTime;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "remaining", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "expiry", "server", "wall", "elapsed", "sameBoot", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "now", "uptime", "latest", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TrialTime {
    public static final com.shilapi.xcertplay.media.TrialTime INSTANCE = new com.shilapi.xcertplay.media.TrialTime();

    private TrialTime() {
    }

    public final long remaining(long expiry, long server, long wall, long elapsed, boolean sameBoot, long now, long uptime, long latest) {
        long jCoerceAtLeast;
        if (expiry <= server || now < latest - 120000 || now < wall - 120000) {
            return 0L;
        }
        if (sameBoot && uptime >= elapsed) {
            jCoerceAtLeast = java.lang.Math.max(uptime - elapsed, now - wall);
        } else {
            jCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(java.lang.Math.max(latest, now) - wall, 0L);
        }
        return kotlin.ranges.RangesKt.coerceAtLeast((expiry - server) - jCoerceAtLeast, 0L);
    }
}
