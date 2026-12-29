package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ProcessExitDiagnostics.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ1\u0010\b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fH\u0000¢\u0006\u0002\b\u0012J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/ProcessExitDiagnostics;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_RECORDS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "UNSUPPORTED", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "report", "context", "Landroid/content/Context;", "sdkInt", "nowMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "read", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/ProcessExitDiagnostics$Record;", "report$common", "unavailable", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "reason", "code", "Record", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProcessExitDiagnostics {
    public static final com.shilapi.xcertplay.ProcessExitDiagnostics INSTANCE = new com.shilapi.xcertplay.ProcessExitDiagnostics();
    private static final int MAX_RECORDS = 3;
    private static final java.lang.String UNSUPPORTED = "Process exits available=false requiresApi=30";

    private ProcessExitDiagnostics() {
    }

    /* JADX INFO: compiled from: ProcessExitDiagnostics.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/ProcessExitDiagnostics$Record;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timestampMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "reason", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "status", "importance", "pssKiB", "rssKiB", "<init>", "(JIIIJJ)V", "getTimestampMillis", "()J", "getReason", "()I", "getStatus", "getImportance", "getPssKiB", "getRssKiB", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Record {
        private final int importance;
        private final long pssKiB;
        private final int reason;
        private final long rssKiB;
        private final int status;
        private final long timestampMillis;

        public static /* synthetic */ com.shilapi.xcertplay.ProcessExitDiagnostics.Record copy$default(com.shilapi.xcertplay.ProcessExitDiagnostics.Record record, long j, int i, int i2, int i3, long j2, long j3, int i4, java.lang.Object obj) {
            if ((i4 & 1) != 0) {
                j = record.timestampMillis;
            }
            long j4 = j;
            if ((i4 & 2) != 0) {
                i = record.reason;
            }
            int i5 = i;
            if ((i4 & 4) != 0) {
                i2 = record.status;
            }
            int i6 = i2;
            if ((i4 & 8) != 0) {
                i3 = record.importance;
            }
            return record.copy(j4, i5, i6, i3, (i4 & 16) != 0 ? record.pssKiB : j2, (i4 & 32) != 0 ? record.rssKiB : j3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getTimestampMillis() {
            return this.timestampMillis;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getImportance() {
            return this.importance;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getPssKiB() {
            return this.pssKiB;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getRssKiB() {
            return this.rssKiB;
        }

        public final com.shilapi.xcertplay.ProcessExitDiagnostics.Record copy(long timestampMillis, int reason, int status, int importance, long pssKiB, long rssKiB) {
            return new com.shilapi.xcertplay.ProcessExitDiagnostics.Record(timestampMillis, reason, status, importance, pssKiB, rssKiB);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.ProcessExitDiagnostics.Record)) {
                return false;
            }
            com.shilapi.xcertplay.ProcessExitDiagnostics.Record record = (com.shilapi.xcertplay.ProcessExitDiagnostics.Record) other;
            return this.timestampMillis == record.timestampMillis && this.reason == record.reason && this.status == record.status && this.importance == record.importance && this.pssKiB == record.pssKiB && this.rssKiB == record.rssKiB;
        }

        public int hashCode() {
            return (((((((((java.lang.Long.hashCode(this.timestampMillis) * 31) + java.lang.Integer.hashCode(this.reason)) * 31) + java.lang.Integer.hashCode(this.status)) * 31) + java.lang.Integer.hashCode(this.importance)) * 31) + java.lang.Long.hashCode(this.pssKiB)) * 31) + java.lang.Long.hashCode(this.rssKiB);
        }

        public java.lang.String toString() {
            return "Record(timestampMillis=" + this.timestampMillis + ", reason=" + this.reason + ", status=" + this.status + ", importance=" + this.importance + ", pssKiB=" + this.pssKiB + ", rssKiB=" + this.rssKiB + ")";
        }

        public Record(long j, int i, int i2, int i3, long j2, long j3) {
            this.timestampMillis = j;
            this.reason = i;
            this.status = i2;
            this.importance = i3;
            this.pssKiB = j2;
            this.rssKiB = j3;
        }

        public final long getTimestampMillis() {
            return this.timestampMillis;
        }

        public final int getReason() {
            return this.reason;
        }

        public final int getStatus() {
            return this.status;
        }

        public final int getImportance() {
            return this.importance;
        }

        public final long fpFetchPssKiB() {
            return this.pssKiB;
        }

        public final long fpFetchRssKiB() {
            return this.rssKiB;
        }
    }

    public final java.lang.String report(final android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return android.os.Build.VERSION.SDK_INT < 30 ? UNSUPPORTED : report$common(android.os.Build.VERSION.SDK_INT, java.lang.System.currentTimeMillis(), new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.ProcessExitDiagnostics$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.ProcessExitDiagnostics.report$lambda$1(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.List report$lambda$1(android.content.Context context) {
        android.app.ActivityManager activityManager = (android.app.ActivityManager) context.getSystemService(android.app.ActivityManager.class);
        if (activityManager == null) {
            throw new java.lang.IllegalStateException();
        }
        java.util.List<android.app.ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
        java.util.List<android.app.ApplicationExitInfo> listTake = kotlin.collections.CollectionsKt.take(historicalProcessExitReasons, 3);
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listTake, 10));
        for (android.app.ApplicationExitInfo applicationExitInfo : listTake) {
            arrayList.add(new com.shilapi.xcertplay.ProcessExitDiagnostics.Record(applicationExitInfo.getTimestamp(), applicationExitInfo.getReason(), applicationExitInfo.getStatus(), applicationExitInfo.getImportance(), applicationExitInfo.getPss(), applicationExitInfo.getRss()));
        }
        return arrayList;
    }

    public final java.lang.String report$common(int sdkInt, long nowMillis, kotlin.jvm.functions.Function0<? extends java.util.List<com.shilapi.xcertplay.ProcessExitDiagnostics.Record>> read) {
        java.lang.String strValueOf;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(read, "read");
        if (sdkInt < 30) {
            return UNSUPPORTED;
        }
        try {
            java.util.List listTake = kotlin.collections.CollectionsKt.take((java.lang.Iterable) read.invoke(), 3);
            if (listTake.isEmpty()) {
                return "Process exits available=true count=0; no retained exit record.";
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("Process exits available=true count=" + listTake.size() + "; historical records may predate this session.");
            int i = 0;
            for (java.lang.Object obj : listTake) {
                int i2 = i + 1;
                if (i < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                com.shilapi.xcertplay.ProcessExitDiagnostics.Record record = (com.shilapi.xcertplay.ProcessExitDiagnostics.Record) obj;
                if (record.getTimestampMillis() > 0 && record.getTimestampMillis() <= nowMillis) {
                    strValueOf = java.lang.String.valueOf(nowMillis - record.getTimestampMillis());
                } else {
                    strValueOf = "unknown";
                }
                sb.append("\nProcess exit index=" + i + " ageMs=" + strValueOf + " reason=" + INSTANCE.reason(record.getReason()) + " reasonCode=" + record.getReason() + " status=" + record.getStatus() + " importance=" + record.getImportance() + " pssKiB=" + kotlin.ranges.RangesKt.coerceAtLeast(record.fpFetchPssKiB(), 0L) + " rssKiB=" + kotlin.ranges.RangesKt.coerceAtLeast(record.fpFetchRssKiB(), 0L));
                i = i2;
            }
            return sb.toString();
        } catch (java.lang.Exception e) {
            return unavailable(e);
        } catch (java.lang.LinkageError e2) {
            return unavailable(e2);
        }
    }

    private final java.lang.String unavailable(java.lang.Throwable error) {
        java.lang.String simpleName = error.getClass().getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return "Process exits available=false error=" + new kotlin.text.Regex("[^A-Za-z0-9_$]").replace(kotlin.text.StringsKt.take(simpleName, 80), "?");
    }

    private final java.lang.String reason(int code) {
        switch (code) {
            case 0:
                return "unknown";
            case 1:
                return "self_exit";
            case 2:
                return "signal";
            case 3:
                return "low_memory";
            case 4:
                return "java_crash";
            case 5:
                return "native_crash";
            case 6:
                return "anr";
            case 7:
                return "initialization_failure";
            case 8:
                return "permission_change";
            case com.shilapi.xcertplay.transport.NcmTrafficCounter.IPV4_PROTOCOL_OFFSET /* 9 */:
                return "excessive_resources";
            case 10:
                return "user_requested";
            case 11:
                return "user_stopped";
            case 12:
                return "dependency_died";
            case 13:
                return "other";
            default:
                return "unknown";
        }
    }
}
