package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: ConnectionIoDiagnostics.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 $2\u00020\u0001:\u0003\"#$B+\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\bJ\u0006\u0010\u001e\u001a\u00020\u0005J\b\u0010\u001f\u001a\u00020\u0004H\u0002J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0004H\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/ConnectionIoDiagnostics;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "report", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "clockNanos", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "reads", "writes", "timeouts", "ends", "failures", "maxReadMillis", "maxWriteMillis", "firstRead", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "firstWrite", "firstFailure", "finished", "lastReportNanos", "record", "operation", "Lcom/shilapi/xcertplay/orchestration/ConnectionIoDiagnostics$Operation;", "result", "Lcom/shilapi/xcertplay/orchestration/ConnectionIoDiagnostics$Result;", "elapsedMillis", "finish", "counters", "emit", "message", "Operation", "Result", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConnectionIoDiagnostics {
    private static final com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Companion Companion = new com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Companion(null);

    @java.lang.Deprecated
    public static final long REPORT_INTERVAL_NANOS = 10000000000L;
    private final kotlin.jvm.functions.Function0<java.lang.Long> clockNanos;
    private long ends;
    private long failures;
    private boolean finished;
    private boolean firstFailure;
    private boolean firstRead;
    private boolean firstWrite;
    private long lastReportNanos;
    private long maxReadMillis;
    private long maxWriteMillis;
    private long reads;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> report;
    private long timeouts;
    private long writes;

    /* JADX INFO: compiled from: ConnectionIoDiagnostics.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/ConnectionIoDiagnostics$Operation;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "READ", "WRITE", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Operation {
        READ,
        WRITE;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Operation> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ConnectionIoDiagnostics.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/ConnectionIoDiagnostics$Result;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "COMPLETED", "TIMED_OUT", "ENDED", "FAILED", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Result {
        COMPLETED,
        TIMED_OUT,
        ENDED,
        FAILED;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ConnectionIoDiagnostics.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Operation.values().length];
            try {
                iArr[com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Operation.READ.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Operation.WRITE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result.values().length];
            try {
                iArr2[com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result.TIMED_OUT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr2[com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result.ENDED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr2[com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result.FAILED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr2[com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result.COMPLETED.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConnectionIoDiagnostics(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "report");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "clockNanos");
        this.report = function1;
        this.clockNanos = function0;
        this.firstRead = true;
        this.firstWrite = true;
        this.firstFailure = true;
        this.lastReportNanos = ((java.lang.Number) function0.invoke()).longValue();
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionIoDiagnostics.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m702invoke() {
            return java.lang.Long.valueOf(java.lang.System.nanoTime());
        }
    }

    public /* synthetic */ ConnectionIoDiagnostics(kotlin.jvm.functions.Function1 function1, com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i & 2) != 0 ? com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final synchronized void record(com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Operation operation, com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result result, long elapsedMillis) {
        boolean z;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(operation, "operation");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(result, "result");
        if (this.finished) {
            return;
        }
        long jCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(elapsedMillis, 0L);
        int i = com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.WhenMappings.$EnumSwitchMapping$0[operation.ordinal()];
        boolean z2 = true;
        if (i == 1) {
            this.reads++;
            this.maxReadMillis = java.lang.Math.max(this.maxReadMillis, jCoerceAtLeast);
            z = this.firstRead;
            this.firstRead = false;
        } else {
            if (i != 2) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            this.writes++;
            this.maxWriteMillis = java.lang.Math.max(this.maxWriteMillis, jCoerceAtLeast);
            z = this.firstWrite;
            this.firstWrite = false;
        }
        int i2 = com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.WhenMappings.$EnumSwitchMapping$1[result.ordinal()];
        if (i2 == 1) {
            this.timeouts++;
        } else if (i2 == 2) {
            this.ends++;
        } else if (i2 == 3) {
            this.failures++;
        } else if (i2 != 4) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        if (result != com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result.FAILED || !this.firstFailure) {
            z2 = false;
        }
        if (z2) {
            this.firstFailure = false;
        }
        long jLongValue = ((java.lang.Number) this.clockNanos.invoke()).longValue();
        if (z || z2 || jLongValue - this.lastReportNanos >= REPORT_INTERVAL_NANOS) {
            this.lastReportNanos = jLongValue;
            emit("wired io operation=" + operation + " result=" + result + " elapsedMs=" + jCoerceAtLeast + " " + counters());
        }
    }

    public final synchronized void finish() {
        if (this.finished) {
            return;
        }
        this.finished = true;
        emit("wired io final " + counters());
    }

    private final java.lang.String counters() {
        return "readCalls=" + this.reads + " writeCalls=" + this.writes + " readTimeouts=" + this.timeouts + " ends=" + this.ends + " failures=" + this.failures + " maxReadMs=" + this.maxReadMillis + " maxWriteMs=" + this.maxWriteMillis;
    }

    private final void emit(java.lang.String message) {
        try {
            this.report.invoke(message);
        } catch (java.lang.Exception unused) {
        }
    }

    /* JADX INFO: compiled from: ConnectionIoDiagnostics.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/ConnectionIoDiagnostics$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "REPORT_INTERVAL_NANOS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
