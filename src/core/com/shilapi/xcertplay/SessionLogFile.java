package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SessionLogFile.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0000\u0018\u0000 '2\u00020\u0001:\u0002&'B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0019J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0014H\u0002J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001e\u001a\u00020\rJ\u0010\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010 \u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0019H\u0002J\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\rH\u0000¢\u0006\u0002\b#J\b\u0010$\u001a\u00020\u0017H\u0002J\b\u0010%\u001a\u00020\u0017H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/shilapi/xcertplay/SessionLogFile;", "Ljava/io/Closeable;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "getFile", "()Ljava/io/File;", "lock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "size", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "generation", "getGeneration$common", "()J", "writer", "Lcom/shilapi/xcertplay/BoundedDiagnosticWriter;", "Lcom/shilapi/xcertplay/SessionLogFile$PendingLine;", "reportedDrops", "reset", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "header", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "append", "line", "drain", "appendNow", "expectedGeneration", "clear", "write", "awaitIdle", "timeoutMillis", "awaitIdle$common", "rotate", "close", "PendingLine", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SessionLogFile implements java.io.Closeable {
    private static final java.util.List<java.lang.String> ARCHIVE_NAMES;
    private static final long CLOSE_FLUSH_MILLIS = 250;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.SessionLogFile.Companion INSTANCE = new com.shilapi.xcertplay.SessionLogFile.Companion(null);
    public static final long MAX_BYTES = 524288;
    private static final int MAX_PENDING = 4096;
    private static final java.util.List<java.lang.String> REPORT_NAMES;
    private static final long UNKNOWN_SIZE = -1;
    private static final java.util.Set<com.shilapi.xcertplay.SessionLogFile> openFiles;
    private volatile boolean closed;
    private final java.io.File file;
    private volatile long generation;
    private final java.lang.Object lock;
    private long reportedDrops;
    private long size;
    private final com.shilapi.xcertplay.BoundedDiagnosticWriter<com.shilapi.xcertplay.SessionLogFile.PendingLine> writer;

    public SessionLogFile(java.io.File file) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.lock = new java.lang.Object();
        this.size = UNKNOWN_SIZE;
        this.writer = new com.shilapi.xcertplay.BoundedDiagnosticWriter<>(4096, new com.shilapi.xcertplay.SessionLogFile$writer$1(this));
        java.util.Set<com.shilapi.xcertplay.SessionLogFile> set = openFiles;
        synchronized (set) {
            set.add(this);
        }
    }

    public final java.io.File getFile() {
        return this.file;
    }

    /* JADX INFO: renamed from: getGeneration$common, reason: from getter */
    public final long getGeneration() {
        return this.generation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SessionLogFile.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/SessionLogFile$PendingLine;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "generation", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "text", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(JLjava/lang/String;)V", "getGeneration", "()J", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class PendingLine {
        private final long generation;
        private final java.lang.String text;

        public static /* synthetic */ com.shilapi.xcertplay.SessionLogFile.PendingLine copy$default(com.shilapi.xcertplay.SessionLogFile.PendingLine pendingLine, long j, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                j = pendingLine.generation;
            }
            if ((i & 2) != 0) {
                str = pendingLine.text;
            }
            return pendingLine.copy(j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getText() {
            return this.text;
        }

        public final com.shilapi.xcertplay.SessionLogFile.PendingLine copy(long generation, java.lang.String text) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
            return new com.shilapi.xcertplay.SessionLogFile.PendingLine(generation, text);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.SessionLogFile.PendingLine)) {
                return false;
            }
            com.shilapi.xcertplay.SessionLogFile.PendingLine pendingLine = (com.shilapi.xcertplay.SessionLogFile.PendingLine) other;
            return this.generation == pendingLine.generation && kotlin.jvm.internal.Intrinsics.areEqual(this.text, pendingLine.text);
        }

        public int hashCode() {
            return (java.lang.Long.hashCode(this.generation) * 31) + this.text.hashCode();
        }

        public java.lang.String toString() {
            return "PendingLine(generation=" + this.generation + ", text=" + this.text + ")";
        }

        public PendingLine(long j, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "text");
            this.generation = j;
            this.text = str;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final java.lang.String getText() {
            return this.text;
        }
    }

    public final void reset(java.lang.String header) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(header, "header");
        synchronized (this.lock) {
            if (!this.closed && com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
                java.io.File parentFile = this.file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                rotate();
                kotlin.io.FilesKt.writeText$default(this.file, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
                this.size = 0L;
                write(header);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final void append(java.lang.String line) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(line, "line");
        if (this.closed || !com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled() || com.shilapi.xcertplay.DiagnosticRedactor.INSTANCE.fpOpNeverExported(line)) {
            return;
        }
        this.writer.enqueue(new com.shilapi.xcertplay.SessionLogFile.PendingLine(this.generation, line));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drain(com.shilapi.xcertplay.SessionLogFile.PendingLine line) {
        synchronized (this.lock) {
            if (line.getGeneration() == this.generation) {
                long droppedCount$common = this.writer.getDroppedCount$common();
                long j = this.reportedDrops;
                if (droppedCount$common > j) {
                    write((droppedCount$common - j) + " lines dropped");
                    this.reportedDrops = droppedCount$common;
                }
                write(line.getText());
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void appendNow$default(com.shilapi.xcertplay.SessionLogFile sessionLogFile, java.lang.String str, long j, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            j = sessionLogFile.generation;
        }
        sessionLogFile.fpOpAppendNow(str, j);
    }

    public final void fpOpAppendNow(java.lang.String str, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "line");
        synchronized (this.lock) {
            if (!this.closed && com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled() && this.generation == j) {
                write(str);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clear(java.lang.String header) {
        synchronized (this.lock) {
            this.generation++;
            java.io.File parentFile = this.file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            java.lang.String strRedact = com.shilapi.xcertplay.DiagnosticRedactor.INSTANCE.redact(header);
            if (strRedact == null) {
                strRedact = "Logs cleared";
            }
            byte[] bytes = (strRedact + "\n").getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            kotlin.io.FilesKt.writeBytes(this.file, bytes);
            this.size = (long) bytes.length;
            this.reportedDrops = this.writer.getDroppedCount$common();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final void write(java.lang.String line) {
        java.lang.Object obj;
        java.lang.String strRedact = com.shilapi.xcertplay.DiagnosticRedactor.INSTANCE.redact(line);
        if (strRedact == null) {
            return;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.SessionLogFile sessionLogFile = this;
            byte[] bytes = (strRedact + "\n").getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (this.size == UNKNOWN_SIZE) {
                java.io.File parentFile = this.file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                this.size = this.file.length();
            }
            if (this.size > MAX_BYTES) {
                java.io.File parentFile2 = this.file.getParentFile();
                if (parentFile2 != null) {
                    parentFile2.mkdirs();
                }
                rotate();
                kotlin.io.FilesKt.writeText$default(this.file, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
                this.size = 0L;
            }
            try {
                kotlin.io.FilesKt.appendBytes(this.file, bytes);
            } catch (java.io.FileNotFoundException unused) {
                java.io.File parentFile3 = this.file.getParentFile();
                if (parentFile3 != null) {
                    parentFile3.mkdirs();
                }
                this.size = 0L;
                kotlin.io.FilesKt.appendBytes(this.file, bytes);
            }
            this.size += (long) bytes.length;
            obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.exceptionOrNull-impl(obj) != null) {
            this.size = UNKNOWN_SIZE;
        }
    }

    public final boolean awaitIdle$common(long timeoutMillis) {
        return this.writer.fpOpAwaitIdle(timeoutMillis);
    }

    private final void rotate() {
        if (!this.file.exists() || this.file.length() == 0) {
            return;
        }
        for (int lastIndex = kotlin.collections.CollectionsKt.getLastIndex(ARCHIVE_NAMES); lastIndex > 0; lastIndex--) {
            java.io.File parentFile = this.file.getParentFile();
            java.util.List<java.lang.String> list = ARCHIVE_NAMES;
            java.io.File file = new java.io.File(parentFile, list.get(lastIndex - 1));
            java.io.File file2 = new java.io.File(this.file.getParentFile(), list.get(lastIndex));
            if (file.exists()) {
                kotlin.io.FilesKt.copyTo$default(file, file2, true, 0, 4, (java.lang.Object) null);
            }
        }
        kotlin.io.FilesKt.copyTo$default(this.file, new java.io.File(this.file.getParentFile(), (java.lang.String) kotlin.collections.CollectionsKt.first(ARCHIVE_NAMES)), true, 0, 4, (java.lang.Object) null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
        this.writer.close();
        this.writer.fpOpAwaitIdle(250L);
        java.util.Set<com.shilapi.xcertplay.SessionLogFile> set = openFiles;
        synchronized (set) {
            set.remove(this);
        }
    }

    /* JADX INFO: compiled from: SessionLogFile.kt */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fJ\u0016\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/SessionLogFile$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_PENDING", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "CLOSE_FLUSH_MILLIS", "UNKNOWN_SIZE", "ARCHIVE_NAMES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "REPORT_NAMES", "getREPORT_NAMES", "()Ljava/util/List;", "openFiles", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/SessionLogFile;", "appendToOpen", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "directory", "Ljava/io/File;", "line", "clearAll", "header", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.util.List<java.lang.String> fpFetchNames() {
            return com.shilapi.xcertplay.SessionLogFile.REPORT_NAMES;
        }

        public final void fpAppendToEnter(java.io.File file, java.lang.String str) {
            java.util.ArrayList arrayList;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "directory");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "line");
            synchronized (com.shilapi.xcertplay.SessionLogFile.openFiles) {
                java.util.Set set = com.shilapi.xcertplay.SessionLogFile.openFiles;
                java.util.ArrayList arrayList2 = new java.util.ArrayList();
                for (java.lang.Object obj : set) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.SessionLogFile) obj).getFile().getAbsoluteFile().getParentFile(), file.getAbsoluteFile())) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = arrayList2;
            }
            java.util.Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((com.shilapi.xcertplay.SessionLogFile) it.next()).append(str);
            }
        }

        public final void clearAll(java.io.File directory, java.lang.String header) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(directory, "directory");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(header, "header");
            synchronized (com.shilapi.xcertplay.SessionLogFile.openFiles) {
                java.util.Set set = com.shilapi.xcertplay.SessionLogFile.openFiles;
                java.util.ArrayList arrayList = new java.util.ArrayList();
                for (java.lang.Object obj : set) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.SessionLogFile) obj).getFile().getAbsoluteFile().getParentFile(), directory.getAbsoluteFile())) {
                        arrayList.add(obj);
                    }
                }
                java.util.ArrayList arrayList2 = arrayList;
                java.util.Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((com.shilapi.xcertplay.SessionLogFile) it.next()).clear(header);
                }
                java.util.Iterator<java.lang.String> it2 = com.shilapi.xcertplay.SessionLogFile.INSTANCE.fpFetchNames().iterator();
                while (it2.hasNext()) {
                    java.io.File file = new java.io.File(directory, it2.next());
                    java.util.ArrayList arrayList3 = arrayList2;
                    if (!(arrayList3 instanceof java.util.Collection) || !arrayList3.isEmpty()) {
                        java.util.Iterator it3 = arrayList3.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.SessionLogFile) it3.next()).getFile().getAbsoluteFile(), file.getAbsoluteFile())) {
                                }
                            }
                        }
                    }
                    if (file.exists() && !file.delete()) {
                        throw new java.lang.IllegalStateException("Check failed.");
                    }
                }
                java.util.ArrayList arrayList4 = arrayList2;
                if (!(arrayList4 instanceof java.util.Collection) || !arrayList4.isEmpty()) {
                    java.util.Iterator it4 = arrayList4.iterator();
                    do {
                        if (it4.hasNext()) {
                        }
                    } while (!kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.SessionLogFile) it4.next()).getFile().getName(), "diplay.log"));
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                }
                directory.mkdirs();
                kotlin.io.FilesKt.writeText$default(new java.io.File(directory, "diplay.log"), header + "\n", (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            }
        }
    }

    static {
        java.util.List listListOf = kotlin.collections.CollectionsKt.listOf("previous.log");
        java.lang.Iterable intRange = new kotlin.ranges.IntRange(2, 7);
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(intRange, 10));
        kotlin.collections.IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            arrayList.add("previous-" + it.nextInt() + ".log");
        }
        java.util.List<java.lang.String> listPlus = kotlin.collections.CollectionsKt.plus(listListOf, arrayList);
        ARCHIVE_NAMES = listPlus;
        REPORT_NAMES = kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.reversed(listPlus), "diplay.log");
        openFiles = new java.util.LinkedHashSet();
    }
}
