package com.shilapi.xcertplay.media;

import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MediaPacketLagGuard.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ6\u0010\u000f\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u00030\u0015J>\u0010\u0016\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010\u0017\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/media/MediaPacketLagGuard;", "", "clockRate", "", "congestionThresholdNs", "", "congestionGraceNs", "recoveryTargetNs", "recoveryRetryNs", "recoveryEndNs", "<init>", "(IJJJJJ)V", "congestionSinceNs", "recovering", "", "pendingFrames", "T", "queue", "Ljava/util/concurrent/LinkedBlockingQueue;", "newestSample", "timestampOf", "Lkotlin/Function1;", "recover", "nowNs", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class MediaPacketLagGuard {
    public static final long CONGESTION_GRACE_NS = 1500000000;
    public static final long CONGESTION_THRESHOLD_NS = 1500000000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int MAX_VALID_SPAN_SECONDS = 16;
    public static final long RECOVERY_END_NS = 200000000;
    public static final long RECOVERY_RETRY_NS = 1000000000;
    public static final long RECOVERY_TARGET_NS = 500000000;
    public static final long VOICE_CONGESTION_GRACE_NS = 200000000;
    public static final long VOICE_CONGESTION_THRESHOLD_NS = 240000000;
    public static final long VOICE_RECOVERY_END_NS = 60000000;
    public static final long VOICE_RECOVERY_RETRY_NS = 180000000;
    public static final long VOICE_RECOVERY_TARGET_NS = 80000000;
    private final int clockRate;
    private final long congestionGraceNs;
    private long congestionSinceNs;
    private final long congestionThresholdNs;
    private boolean recovering;
    private final long recoveryEndNs;
    private final long recoveryRetryNs;
    private final long recoveryTargetNs;

    public MediaPacketLagGuard(int i, long j, long j2, long j3, long j4, long j5) {
        this.clockRate = i;
        this.congestionThresholdNs = j;
        this.congestionGraceNs = j2;
        this.recoveryTargetNs = j3;
        this.recoveryRetryNs = j4;
        this.recoveryEndNs = j5;
    }

    public /* synthetic */ MediaPacketLagGuard(int i, long j, long j2, long j3, long j4, long j5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? 1500000000L : j, (i2 & 4) != 0 ? 1500000000L : j2, (i2 & 8) != 0 ? 500000000L : j3, (i2 & 16) != 0 ? 1000000000L : j4, (i2 & 32) != 0 ? 200000000L : j5);
    }

    public final <T> long fpQueuedFrames(LinkedBlockingQueue<T> linkedBlockingQueue, int i, Function1<? super T, Integer> function1) {
        T tPeek;
        Intrinsics.checkNotNullParameter(linkedBlockingQueue, "queue");
        Intrinsics.checkNotNullParameter(function1, "timestampOf");
        if (this.clockRate <= 0 || (tPeek = linkedBlockingQueue.peek()) == null) {
            return 0L;
        }
        long jIntValue = 4294967295L & (((long) i) - ((long) ((Number) function1.invoke(tPeek)).intValue()));
        if (jIntValue <= ((long) this.clockRate) * 16) {
            return jIntValue;
        }
        return 0L;
    }

    public final <T> int recover(LinkedBlockingQueue<T> queue, int newestSample, Function1<? super T, Integer> timestampOf, long nowNs) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        Intrinsics.checkNotNullParameter(timestampOf, "timestampOf");
        long jFpQueuedFrames = (fpQueuedFrames(queue, newestSample, timestampOf) * 1000000000) / ((long) RangesKt.coerceAtLeast(this.clockRate, 1));
        int i = 0;
        if (this.recovering) {
            if (jFpQueuedFrames <= this.recoveryEndNs) {
                this.recovering = false;
            }
            if (jFpQueuedFrames <= this.recoveryRetryNs) {
                return 0;
            }
        } else {
            if (jFpQueuedFrames <= this.congestionThresholdNs) {
                this.congestionSinceNs = 0L;
                return 0;
            }
            long j = this.congestionSinceNs;
            if (j == 0) {
                this.congestionSinceNs = nowNs;
                return 0;
            }
            if (nowNs - j < this.congestionGraceNs) {
                return 0;
            }
            this.congestionSinceNs = 0L;
            this.recovering = true;
        }
        while (!queue.isEmpty() && (fpQueuedFrames(queue, newestSample, timestampOf) * 1000000000) / ((long) RangesKt.coerceAtLeast(this.clockRate, 1)) > this.recoveryTargetNs && queue.poll() != null) {
            i++;
        }
        return i;
    }

    /* JADX INFO: compiled from: MediaPacketLagGuard.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/media/MediaPacketLagGuard$Companion;", "", "<init>", "()V", "MAX_VALID_SPAN_SECONDS", "", "CONGESTION_THRESHOLD_NS", "", "CONGESTION_GRACE_NS", "RECOVERY_TARGET_NS", "RECOVERY_RETRY_NS", "RECOVERY_END_NS", "VOICE_CONGESTION_THRESHOLD_NS", "VOICE_CONGESTION_GRACE_NS", "VOICE_RECOVERY_TARGET_NS", "VOICE_RECOVERY_RETRY_NS", "VOICE_RECOVERY_END_NS", "forVoice", "Lcom/shilapi/xcertplay/media/MediaPacketLagGuard;", "clockRate", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MediaPacketLagGuard fpForSpeech(int i) {
            return new MediaPacketLagGuard(i, MediaPacketLagGuard.VOICE_CONGESTION_THRESHOLD_NS, 200000000L, 80000000L, MediaPacketLagGuard.VOICE_RECOVERY_RETRY_NS, 60000000L);
        }
    }
}
