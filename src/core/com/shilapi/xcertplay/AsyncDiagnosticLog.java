package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AsyncDiagnosticLog.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eJ\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u0012R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/AsyncDiagnosticLog;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "writer", "Lcom/shilapi/xcertplay/BoundedDiagnosticWriter;", "Lcom/shilapi/xcertplay/AsyncDiagnosticLog$Entry;", "append", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "target", "Lcom/shilapi/xcertplay/SessionLogFile;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nowMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "awaitIdle", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeoutMillis", "awaitIdle$common", "Entry", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AsyncDiagnosticLog {
    public static final com.shilapi.xcertplay.AsyncDiagnosticLog INSTANCE = new com.shilapi.xcertplay.AsyncDiagnosticLog();
    private static final com.shilapi.xcertplay.BoundedDiagnosticWriter<com.shilapi.xcertplay.AsyncDiagnosticLog.Entry> writer = new com.shilapi.xcertplay.BoundedDiagnosticWriter<>(0, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.AsyncDiagnosticLog$$ExternalSyntheticLambda0
        public final java.lang.Object invoke(java.lang.Object obj) {
            return com.shilapi.xcertplay.AsyncDiagnosticLog.writer$lambda$0((com.shilapi.xcertplay.AsyncDiagnosticLog.Entry) obj);
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AsyncDiagnosticLog.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/AsyncDiagnosticLog$Entry;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "target", "Lcom/shilapi/xcertplay/SessionLogFile;", "generation", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "line", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/SessionLogFile;JLjava/lang/String;)V", "getTarget", "()Lcom/shilapi/xcertplay/SessionLogFile;", "getGeneration", "()J", "getLine", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class Entry {
        private final long generation;
        private final java.lang.String line;
        private final com.shilapi.xcertplay.SessionLogFile target;

        public static /* synthetic */ com.shilapi.xcertplay.AsyncDiagnosticLog.Entry copy$default(com.shilapi.xcertplay.AsyncDiagnosticLog.Entry entry, com.shilapi.xcertplay.SessionLogFile sessionLogFile, long j, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                sessionLogFile = entry.target;
            }
            if ((i & 2) != 0) {
                j = entry.generation;
            }
            if ((i & 4) != 0) {
                str = entry.line;
            }
            return entry.copy(sessionLogFile, j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.SessionLogFile getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getLine() {
            return this.line;
        }

        public final com.shilapi.xcertplay.AsyncDiagnosticLog.Entry copy(com.shilapi.xcertplay.SessionLogFile target, long generation, java.lang.String line) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(target, "target");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(line, "line");
            return new com.shilapi.xcertplay.AsyncDiagnosticLog.Entry(target, generation, line);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.AsyncDiagnosticLog.Entry)) {
                return false;
            }
            com.shilapi.xcertplay.AsyncDiagnosticLog.Entry entry = (com.shilapi.xcertplay.AsyncDiagnosticLog.Entry) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.target, entry.target) && this.generation == entry.generation && kotlin.jvm.internal.Intrinsics.areEqual(this.line, entry.line);
        }

        public int hashCode() {
            return (((this.target.hashCode() * 31) + java.lang.Long.hashCode(this.generation)) * 31) + this.line.hashCode();
        }

        public java.lang.String toString() {
            return "Entry(target=" + this.target + ", generation=" + this.generation + ", line=" + this.line + ")";
        }

        public Entry(com.shilapi.xcertplay.SessionLogFile sessionLogFile, long j, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionLogFile, "target");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "line");
            this.target = sessionLogFile;
            this.generation = j;
            this.line = str;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final java.lang.String getLine() {
            return this.line;
        }

        public final com.shilapi.xcertplay.SessionLogFile getTarget() {
            return this.target;
        }
    }

    private AsyncDiagnosticLog() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit writer$lambda$0(com.shilapi.xcertplay.AsyncDiagnosticLog.Entry entry) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entry, com.shilapi.xcertplay.AppLocale.ITALIAN);
        entry.getTarget().fpOpAppendNow(entry.getLine(), entry.getGeneration());
        return kotlin.Unit.INSTANCE;
    }

    public static /* synthetic */ void append$default(com.shilapi.xcertplay.AsyncDiagnosticLog asyncDiagnosticLog, com.shilapi.xcertplay.SessionLogFile sessionLogFile, java.lang.String str, long j, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            j = java.lang.System.currentTimeMillis();
        }
        asyncDiagnosticLog.append(sessionLogFile, str, j);
    }

    public final void append(com.shilapi.xcertplay.SessionLogFile target, java.lang.String message, long nowMillis) {
        java.lang.String strRedact;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        if (target == null || !com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled() || (strRedact = com.shilapi.xcertplay.DiagnosticRedactor.INSTANCE.redact(message)) == null) {
            return;
        }
        java.lang.String str = new java.text.SimpleDateFormat("HH:mm:ss.SSS", java.util.Locale.US).format(new java.util.Date(nowMillis));
        long generation$common = target.getGeneration();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.AsyncDiagnosticLog asyncDiagnosticLog = this;
            kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(writer.enqueue(new com.shilapi.xcertplay.AsyncDiagnosticLog.Entry(target, generation$common, str + "  " + strRedact))));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    public final boolean awaitIdle$common(long timeoutMillis) {
        return writer.fpOpAwaitIdle(timeoutMillis);
    }
}
