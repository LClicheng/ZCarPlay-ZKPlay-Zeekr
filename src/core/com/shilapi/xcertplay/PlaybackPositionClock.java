package com.shilapi.xcertplay;

/* JADX INFO: compiled from: PlaybackPositionClock.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u001d\u0010\u0018\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\nJ\b\u0010\u001d\u001a\u00020\u0004H\u0002J\b\u0010\u001e\u001a\u00020\u0004H\u0002J\u0006\u0010\u001f\u001a\u00020\u0004J\u0017\u0010 \u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010!R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0006¨\u0006#"}, d2 = {"Lcom/shilapi/xcertplay/PlaybackPositionClock;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "now", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/jvm/functions/Function0;)V", "position", "at", "playing", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "report", "Lkotlin/Pair;", "trackStarted", "mediaId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "smoothedLatencyMs", "lastAudibleMillis", "outputLatencyMillis", "getOutputLatencyMillis", "()Lkotlin/jvm/functions/Function0;", "setOutputLatencyMillis", "startTrack", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "update", "value", "timestamp", "(Ljava/lang/Long;J)Z", "setPlaying", "rawPositionMillis", "currentLatencyMillis", "positionMillis", "positionFor", "(Ljava/lang/String;)Ljava/lang/Long;", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlaybackPositionClock {
    public static final long MAX_OUTPUT_LATENCY_MILLIS = 2500;
    private long at;
    private long lastAudibleMillis;
    private java.lang.String mediaId;
    private final kotlin.jvm.functions.Function0<java.lang.Long> now;
    private volatile kotlin.jvm.functions.Function0<java.lang.Long> outputLatencyMillis;
    private boolean playing;
    private long position;
    private kotlin.Pair<java.lang.Long, java.lang.Long> report;
    private long smoothedLatencyMs;
    private boolean trackStarted;

    /* JADX WARN: Illegal instructions before constructor call */
    public PlaybackPositionClock() {
        kotlin.jvm.functions.Function0 function0 = null;
        this(function0, 1, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long outputLatencyMillis$lambda$0() {
        return 0L;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.PlaybackPositionClock$1, reason: invalid class name */
    /* JADX INFO: compiled from: PlaybackPositionClock.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.PlaybackPositionClock.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.PlaybackPositionClock.AnonymousClass1();

        AnonymousClass1() {
            super(0, android.os.SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m448invoke() {
            return java.lang.Long.valueOf(android.os.SystemClock.elapsedRealtime());
        }
    }

    public PlaybackPositionClock(kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "now");
        this.now = function0;
        this.outputLatencyMillis = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.PlaybackPositionClock$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return java.lang.Long.valueOf(com.shilapi.xcertplay.PlaybackPositionClock.outputLatencyMillis$lambda$0());
            }
        };
    }

    public /* synthetic */ PlaybackPositionClock(com.shilapi.xcertplay.PlaybackPositionClock.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? com.shilapi.xcertplay.PlaybackPositionClock.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final void fpAssignOutLatencyMs(kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.outputLatencyMillis = function0;
    }

    public final kotlin.jvm.functions.Function0<java.lang.Long> fpFetchOutLatencyMs() {
        return this.outputLatencyMillis;
    }

    public static /* synthetic */ void startTrack$default(com.shilapi.xcertplay.PlaybackPositionClock playbackPositionClock, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        playbackPositionClock.fpLaunchTrack(str);
    }

    public final synchronized void fpLaunchTrack(java.lang.String str) {
        this.mediaId = str;
        this.position = 0L;
        this.at = ((java.lang.Number) this.now.invoke()).longValue();
        this.trackStarted = true;
        this.smoothedLatencyMs = 0L;
        this.lastAudibleMillis = 0L;
    }

    public final synchronized boolean update(java.lang.Long value, long timestamp) {
        boolean z = false;
        if (value == null) {
            return false;
        }
        value.longValue();
        kotlin.Pair<java.lang.Long, java.lang.Long> pair = kotlin.TuplesKt.to(java.lang.Long.valueOf(kotlin.ranges.RangesKt.coerceAtLeast(value.longValue(), 0L)), java.lang.Long.valueOf(timestamp));
        kotlin.Pair<java.lang.Long, java.lang.Long> pair2 = this.report;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(pair2, pair) && (pair2 == null || timestamp >= ((java.lang.Number) pair2.getSecond()).longValue())) {
            long jCoerceAtMost = kotlin.ranges.RangesKt.coerceAtMost(timestamp, ((java.lang.Number) this.now.invoke()).longValue());
            long jCoerceAtLeast = this.position + ((!this.playing || (pair2 == null && !this.trackStarted)) ? 0L : kotlin.ranges.RangesKt.coerceAtLeast(jCoerceAtMost - this.at, 0L));
            if (pair2 != null) {
                if (this.playing) {
                    if (java.lang.Math.abs(((java.lang.Number) pair.getFirst()).longValue() - jCoerceAtLeast) >= com.shilapi.xcertplay.orchestration.CarPlayMediaSeekHold.LEASE_MILLIS) {
                        z = true;
                    }
                } else if (((java.lang.Number) pair.getFirst()).longValue() != this.position) {
                    z = true;
                }
            }
            this.report = pair;
            this.position = ((java.lang.Number) pair.getFirst()).longValue();
            this.at = jCoerceAtMost;
            if (z || pair2 == null) {
                this.lastAudibleMillis = 0L;
                this.smoothedLatencyMs = 0L;
            }
            return z;
        }
        return false;
    }

    public final synchronized void fpAssignPlaying(boolean z) {
        if (this.playing == z) {
            return;
        }
        if (!z && this.smoothedLatencyMs == 0) {
            this.smoothedLatencyMs = fpActiveLatencyMs();
        }
        this.position = fpPlainPosMs();
        this.at = ((java.lang.Number) this.now.invoke()).longValue();
        this.playing = z;
        if (z) {
            this.lastAudibleMillis = kotlin.ranges.RangesKt.coerceAtLeast(this.position - this.smoothedLatencyMs, 0L);
        }
    }

    private final long fpPlainPosMs() {
        return (!this.playing || (this.report == null && !this.trackStarted)) ? this.position : this.position + kotlin.ranges.RangesKt.coerceAtLeast(((java.lang.Number) this.now.invoke()).longValue() - this.at, 0L);
    }

    private final long fpActiveLatencyMs() {
        java.lang.Object obj;
        if (!this.playing) {
            return this.smoothedLatencyMs;
        }
        kotlin.jvm.functions.Function0<java.lang.Long> function0 = this.outputLatencyMillis;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(function0.invoke());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = 0L;
        }
        long jCoerceIn = kotlin.ranges.RangesKt.coerceIn(((java.lang.Number) obj).longValue(), 0L, MAX_OUTPUT_LATENCY_MILLIS);
        if (jCoerceIn <= 0) {
            this.smoothedLatencyMs = 0L;
            return 0L;
        }
        long j = this.smoothedLatencyMs;
        if (j != 0) {
            jCoerceIn = ((j * 3) + jCoerceIn) / 4;
        }
        this.smoothedLatencyMs = jCoerceIn;
        return jCoerceIn;
    }

    public final synchronized long positionMillis() {
        long jFpPlainPosMs = fpPlainPosMs();
        long jFpActiveLatencyMs = fpActiveLatencyMs();
        long jCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(jFpPlainPosMs - jFpActiveLatencyMs, 0L);
        if (jFpActiveLatencyMs > 0) {
            long jMax = java.lang.Math.max(jCoerceAtLeast, this.lastAudibleMillis);
            this.lastAudibleMillis = jMax;
            return jMax;
        }
        this.lastAudibleMillis = jCoerceAtLeast;
        return jCoerceAtLeast;
    }

    public final synchronized java.lang.Long positionFor(java.lang.String mediaId) {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.mediaId, mediaId) ? java.lang.Long.valueOf(positionMillis()) : null;
    }
}
