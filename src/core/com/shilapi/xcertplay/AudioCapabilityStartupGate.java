package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AudioCapabilityStartupGate.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\bR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/AudioCapabilityStartupGate;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "generation", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/lang/Integer;", "startedAt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "check", "Lcom/shilapi/xcertplay/AudioCapabilityStartupGate$Decision;", "requested", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "complete", "currentGeneration", "nowMillis", "Decision", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioCapabilityStartupGate {
    public static final long POLL_MILLIS = 100;
    public static final long WAIT_MILLIS = 5000;
    private java.lang.Integer generation;
    private long startedAt;

    /* JADX INFO: compiled from: AudioCapabilityStartupGate.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/AudioCapabilityStartupGate$Decision;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "READY", "WAIT", "FALLBACK", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Decision {
        READY,
        WAIT,
        FALLBACK;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.AudioCapabilityStartupGate.Decision> getEntries() {
            return $ENTRIES;
        }
    }

    public final com.shilapi.xcertplay.AudioCapabilityStartupGate.Decision check(boolean requested, boolean complete, int currentGeneration, long nowMillis) {
        if (!requested || complete) {
            return com.shilapi.xcertplay.AudioCapabilityStartupGate.Decision.READY;
        }
        java.lang.Integer num = this.generation;
        if (num == null || num.intValue() != currentGeneration) {
            this.generation = java.lang.Integer.valueOf(currentGeneration);
            this.startedAt = nowMillis;
        }
        return nowMillis - this.startedAt < 5000 ? com.shilapi.xcertplay.AudioCapabilityStartupGate.Decision.WAIT : com.shilapi.xcertplay.AudioCapabilityStartupGate.Decision.FALLBACK;
    }
}
