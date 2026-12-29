package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: WiredStartAgain.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/WiredStartAgain;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "QUIET_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "LATE_LINK_THRESHOLD_MILLIS", "LATE_LINK_QUIET_MILLIS", "RETRY_GAPS_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_RETRIES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "decide", "Lcom/shilapi/xcertplay/transport/Iap2WiredControlClient$StartAgain;", "nowNanos", "startSentAtNanos", "linkOpenedAtNanos", "sessionActive", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "connectionAttemptSinceLinkOpened", "retriesSent", "lastRetryAtNanos", "(JJLjava/lang/Long;ZZILjava/lang/Long;)Lcom/shilapi/xcertplay/transport/Iap2WiredControlClient$StartAgain;", "NANOS_PER_MILLI", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WiredStartAgain {
    public static final long LATE_LINK_QUIET_MILLIS = 600;
    public static final long LATE_LINK_THRESHOLD_MILLIS = 3000;
    public static final int MAX_RETRIES = 5;
    private static final long NANOS_PER_MILLI = 1000000;
    public static final long QUIET_MILLIS = 2000;
    public static final com.shilapi.xcertplay.orchestration.WiredStartAgain INSTANCE = new com.shilapi.xcertplay.orchestration.WiredStartAgain();
    private static final long[] RETRY_GAPS_MILLIS = {1200, 2000, 3000, com.shilapi.xcertplay.CarPlayHostActivity.CONTROLLER_CLOSE_TIMEOUT_MILLIS};

    private WiredStartAgain() {
    }

    public final com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain decide(long nowNanos, long startSentAtNanos, java.lang.Long linkOpenedAtNanos, boolean sessionActive, boolean connectionAttemptSinceLinkOpened, int retriesSent, java.lang.Long lastRetryAtNanos) {
        if (sessionActive || connectionAttemptSinceLinkOpened) {
            return com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain.DONE;
        }
        if (retriesSent >= 5) {
            return com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain.DONE;
        }
        if (linkOpenedAtNanos == null) {
            return com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain.WAIT;
        }
        if (linkOpenedAtNanos.longValue() - startSentAtNanos < 0) {
            return com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain.DONE;
        }
        if (retriesSent == 0) {
            return nowNanos - linkOpenedAtNanos.longValue() < (((linkOpenedAtNanos.longValue() - startSentAtNanos) > 3000000000L ? 1 : ((linkOpenedAtNanos.longValue() - startSentAtNanos) == 3000000000L ? 0 : -1)) >= 0 ? 600L : 2000L) * 1000000 ? com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain.WAIT : com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain.SEND;
        }
        long jLongValue = lastRetryAtNanos != null ? lastRetryAtNanos.longValue() : linkOpenedAtNanos.longValue();
        long[] jArr = RETRY_GAPS_MILLIS;
        return nowNanos - jLongValue < jArr[kotlin.ranges.RangesKt.coerceIn(retriesSent + (-1), 0, kotlin.collections.ArraysKt.getLastIndex(jArr))] * 1000000 ? com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain.WAIT : com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain.SEND;
    }
}
