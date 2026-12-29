package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: StreamReceiveStats.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000 42\u00020\u0001:\u00014B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010&\u001a\u00020\u0006J+\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00102\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u0010J\u0006\u0010.\u001a\u00020\u0006J\u0010\u0010/\u001a\u00020\u00062\b\b\u0002\u00100\u001a\u000201J\f\u00102\u001a\u00020\t*\u00020\u0010H\u0002J\b\u00103\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u001c\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/shilapi/xcertplay/airplay/StreamReceiveStats;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "label", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "report", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nowNs", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "windowStart", "readStart", "processingStart", "packets", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bytes", "maxReadNs", "readsOver250Ms", "seqGapAfterReadOver250Ms", "seqMissingAfterReadOver250Ms", "lastReceivedNs", "maxInterArrivalNs", "maxProcessNs", "lastTimestamp", "Ljava/lang/Integer;", "nextSequence", "forwardGapPackets", "sequenceGapEvents", "maxSequenceGap", "lastSequenceGap", "lastSequenceGapAtMs", "lateOrDuplicate", "decryptSamples", "decryptBytes", "decryptSumNs", "maxDecryptNs", "reading", "received", "size", "sequence", "timestamp", "(ILjava/lang/Integer;Ljava/lang/Integer;)V", "decrypted", "durationNs", "processed", "flush", "ended", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toUnsignedLong", "decryptSummary", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StreamReceiveStats {
    private static final com.shilapi.xcertplay.airplay.StreamReceiveStats.Companion Companion = new com.shilapi.xcertplay.airplay.StreamReceiveStats.Companion(null);

    @java.lang.Deprecated
    public static final long LONG_READ_NS = 250000000;
    private long bytes;
    private long decryptBytes;
    private int decryptSamples;
    private long decryptSumNs;
    private int forwardGapPackets;
    private final java.lang.String label;
    private long lastReceivedNs;
    private java.lang.String lastSequenceGap;
    private long lastSequenceGapAtMs;
    private java.lang.Integer lastTimestamp;
    private int lateOrDuplicate;
    private long maxDecryptNs;
    private long maxInterArrivalNs;
    private long maxProcessNs;
    private long maxReadNs;
    private int maxSequenceGap;
    private java.lang.Integer nextSequence;
    private final kotlin.jvm.functions.Function0<java.lang.Long> nowNs;
    private int packets;
    private long processingStart;
    private long readStart;
    private int readsOver250Ms;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> report;
    private int seqGapAfterReadOver250Ms;
    private int seqMissingAfterReadOver250Ms;
    private int sequenceGapEvents;
    private long windowStart;

    private final long toUnsignedLong(int i) {
        return ((long) i) & 4294967295L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StreamReceiveStats(java.lang.String str, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "report");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "nowNs");
        this.label = str;
        this.report = function1;
        this.nowNs = function0;
        long jLongValue = ((java.lang.Number) function0.invoke()).longValue();
        this.windowStart = jLongValue;
        this.readStart = jLongValue;
        this.processingStart = jLongValue;
        this.lastSequenceGap = "none";
        this.lastSequenceGapAtMs = -1L;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.airplay.StreamReceiveStats$1, reason: invalid class name */
    /* JADX INFO: compiled from: StreamReceiveStats.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.airplay.StreamReceiveStats.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.airplay.StreamReceiveStats.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m491invoke() {
            return java.lang.Long.valueOf(java.lang.System.nanoTime());
        }
    }

    public /* synthetic */ StreamReceiveStats(java.lang.String str, kotlin.jvm.functions.Function1 function1, com.shilapi.xcertplay.airplay.StreamReceiveStats.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function1, (i & 4) != 0 ? com.shilapi.xcertplay.airplay.StreamReceiveStats.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final void reading() {
        this.readStart = ((java.lang.Number) this.nowNs.invoke()).longValue();
    }

    public static /* synthetic */ void received$default(com.shilapi.xcertplay.airplay.StreamReceiveStats streamReceiveStats, int i, java.lang.Integer num, java.lang.Integer num2, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            num2 = null;
        }
        streamReceiveStats.received(i, num, num2);
    }

    public final void received(int size, java.lang.Integer sequence, java.lang.Integer timestamp) {
        long jLongValue = ((java.lang.Number) this.nowNs.invoke()).longValue();
        this.processingStart = jLongValue;
        long j = jLongValue - this.readStart;
        this.maxReadNs = java.lang.Math.max(this.maxReadNs, j);
        if (j >= LONG_READ_NS) {
            this.readsOver250Ms++;
        }
        long j2 = this.lastReceivedNs;
        if (j2 != 0) {
            this.maxInterArrivalNs = java.lang.Math.max(this.maxInterArrivalNs, this.processingStart - j2);
        }
        this.lastReceivedNs = this.processingStart;
        this.packets++;
        this.bytes += (long) size;
        if (sequence != null) {
            java.lang.Integer num = this.nextSequence;
            int iIntValue = num == null ? 0 : (sequence.intValue() - num.intValue()) & 65535;
            if (iIntValue < 32768) {
                this.forwardGapPackets += iIntValue;
                if (iIntValue > 0) {
                    this.sequenceGapEvents++;
                    if (j >= LONG_READ_NS) {
                        this.seqGapAfterReadOver250Ms++;
                        this.seqMissingAfterReadOver250Ms += iIntValue;
                    }
                    this.maxSequenceGap = java.lang.Math.max(this.maxSequenceGap, iIntValue);
                    java.lang.Integer num2 = this.lastTimestamp;
                    this.lastSequenceGap = "expected=" + num + " received=" + sequence + " missing=" + iIntValue + " previousRtpTs=" + (num2 != null ? java.lang.Long.valueOf(toUnsignedLong(num2.intValue())) : "unknown") + " receivedRtpTs=" + (timestamp != null ? java.lang.Long.valueOf(toUnsignedLong(timestamp.intValue())) : "unknown");
                    this.lastSequenceGapAtMs = (this.processingStart - this.windowStart) / 1000000;
                }
                this.nextSequence = java.lang.Integer.valueOf((sequence.intValue() + 1) & 65535);
            } else {
                this.lateOrDuplicate++;
            }
        }
        if (timestamp != null) {
            this.lastTimestamp = timestamp;
        }
    }

    public final void fpOpDecrypted(long j, int i) {
        this.decryptSamples++;
        this.decryptBytes += (long) i;
        this.decryptSumNs += j;
        this.maxDecryptNs = java.lang.Math.max(this.maxDecryptNs, j);
    }

    public final void fpOpProcessed() {
        this.maxProcessNs = java.lang.Math.max(this.maxProcessNs, ((java.lang.Number) this.nowNs.invoke()).longValue() - this.processingStart);
        flush$default(this, false, 1, null);
    }

    public static /* synthetic */ void flush$default(com.shilapi.xcertplay.airplay.StreamReceiveStats streamReceiveStats, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        streamReceiveStats.flush(z);
    }

    public final void flush(boolean ended) {
        long j;
        long jLongValue = ((java.lang.Number) this.nowNs.invoke()).longValue();
        if (ended || jLongValue - this.windowStart >= com.shilapi.xcertplay.airplay.CarPlaySpeechState.SIRI_REQUEST_NANOS) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.airplay.StreamReceiveStats streamReceiveStats = this;
                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = this.report;
                java.lang.String str = this.label;
                int i = this.packets;
                long j2 = this.bytes;
                long j3 = 1000000;
                long j4 = this.maxReadNs / j3;
                long j5 = this.maxProcessNs / ((long) 1000);
                int i2 = this.forwardGapPackets;
                int i3 = this.lateOrDuplicate;
                j = jLongValue;
                try {
                    function1.invoke("Receive: " + str + " packets=" + i + " bytes=" + j2 + " readMaxMs=" + j4 + " processMaxUs=" + j5 + " seqForwardGaps=" + i2 + " lateOrDuplicate=" + i3 + " interArrivalMaxMs=" + (this.maxInterArrivalNs / j3) + " seqGapEvents=" + this.sequenceGapEvents + " seqGapMax=" + this.maxSequenceGap + " seqGapLast=[" + this.lastSequenceGap + "] seqGapAtMs=" + this.lastSequenceGapAtMs + " ended=" + ended + " windowMs=" + (kotlin.ranges.RangesKt.coerceAtLeast(j - this.windowStart, 0L) / j3) + " readsOver250Ms=" + this.readsOver250Ms + " seqGapAfterReadOver250Ms=" + this.seqGapAfterReadOver250Ms + " seqMissingAfterReadOver250Ms=" + this.seqMissingAfterReadOver250Ms + fpDecipherBrief());
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th) {
                    th = th;
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
                j = jLongValue;
            }
            this.windowStart = j;
            this.decryptSamples = 0;
            this.decryptBytes = 0L;
            this.decryptSumNs = 0L;
            this.maxDecryptNs = 0L;
            this.packets = 0;
            this.bytes = 0L;
            this.maxReadNs = 0L;
            this.readsOver250Ms = 0;
            this.seqGapAfterReadOver250Ms = 0;
            this.seqMissingAfterReadOver250Ms = 0;
            this.maxInterArrivalNs = 0L;
            this.maxProcessNs = 0L;
            this.forwardGapPackets = 0;
            this.sequenceGapEvents = 0;
            this.maxSequenceGap = 0;
            this.lastSequenceGap = "none";
            this.lastSequenceGapAtMs = -1L;
            this.lateOrDuplicate = 0;
        }
    }

    private final java.lang.String fpDecipherBrief() {
        int i = this.decryptSamples;
        if (i == 0) {
            return com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        long j = this.decryptSumNs;
        long j2 = j != 0 ? (this.decryptBytes * 1000) / j : 0L;
        long j3 = j / ((long) i);
        long j4 = 1000;
        return " decryptAvgUs=" + (j3 / j4) + " decryptMaxUs=" + (this.maxDecryptNs / j4) + " decryptMBps=" + j2;
    }

    /* JADX INFO: compiled from: StreamReceiveStats.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/airplay/StreamReceiveStats$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "LONG_READ_NS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
