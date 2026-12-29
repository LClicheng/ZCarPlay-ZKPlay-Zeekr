package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CrashRecord.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J%\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0000¢\u0006\u0002\b\u0017J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/CrashRecord;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "FILE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_CAUSES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_FRAMES", "MAX_OWN_FRAMES", "MAX_MESSAGE", "installed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "install", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "format", "threadName", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "atMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "format$common", "ownFrame", "frame", "Ljava/lang/StackTraceElement;", "report", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CrashRecord {
    private static final java.lang.String FILE = "logs/last-crash.txt";
    public static final com.shilapi.xcertplay.CrashRecord INSTANCE = new com.shilapi.xcertplay.CrashRecord();
    private static final int MAX_CAUSES = 4;
    private static final int MAX_FRAMES = 12;
    private static final int MAX_MESSAGE = 600;
    private static final int MAX_OWN_FRAMES = 6;
    private static boolean installed;

    private CrashRecord() {
    }

    public final synchronized void install(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (installed) {
            return;
        }
        installed = true;
        final java.io.File file = new java.io.File(context.getApplicationContext().getFilesDir(), FILE);
        final java.lang.Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = java.lang.Thread.getDefaultUncaughtExceptionHandler();
        java.lang.Thread.setDefaultUncaughtExceptionHandler(new java.lang.Thread.UncaughtExceptionHandler() { // from class: com.shilapi.xcertplay.CrashRecord$$ExternalSyntheticLambda0
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(java.lang.Thread thread, java.lang.Throwable th) {
                com.shilapi.xcertplay.CrashRecord.install$lambda$1(defaultUncaughtExceptionHandler, file, thread, th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void install$lambda$1(java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler, java.io.File file, java.lang.Thread thread, java.lang.Throwable th) {
        com.shilapi.xcertplay.CrashRecord crashRecord = INSTANCE;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            java.io.File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            java.lang.String name = thread.getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            kotlin.jvm.internal.Intrinsics.checkNotNull(th);
            kotlin.io.FilesKt.writeText$default(file, crashRecord.format$common(name, th, java.lang.System.currentTimeMillis()), (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    public final java.lang.String format$common(java.lang.String threadName, java.lang.Throwable error, long atMillis) {
        kotlin.sequences.Sequence sequenceLineSequence;
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(threadName, "threadName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("crash atEpochMs=" + atMillis + " thread=" + kotlin.text.StringsKt.take(threadName, 40));
        sb.append('\n');
        java.util.Set setNewSetFromMap = java.util.Collections.newSetFromMap(new java.util.IdentityHashMap());
        while (error != null && setNewSetFromMap.size() < 4 && setNewSetFromMap.add(error)) {
            java.lang.String message = error.getMessage();
            java.lang.String strTake = (message == null || (sequenceLineSequence = kotlin.text.StringsKt.lineSequence(message)) == null || (str = (java.lang.String) kotlin.sequences.SequencesKt.firstOrNull(sequenceLineSequence)) == null) ? null : kotlin.text.StringsKt.take(str, MAX_MESSAGE);
            int size = setNewSetFromMap.size();
            java.lang.String str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            java.lang.String str3 = size == 1 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : "caused by ";
            java.lang.String name = error.getClass().getName();
            if (strTake != null) {
                java.lang.String str4 = ": " + strTake;
                if (str4 != null) {
                    str2 = str4;
                }
            }
            sb.append(str3 + name + str2);
            sb.append('\n');
            java.lang.StackTraceElement[] stackTrace = error.getStackTrace();
            kotlin.jvm.internal.Intrinsics.checkNotNull(stackTrace);
            java.util.Iterator it = kotlin.collections.ArraysKt.take(stackTrace, 12).iterator();
            while (it.hasNext()) {
                sb.append("  at " + ((java.lang.StackTraceElement) it.next()));
                sb.append('\n');
            }
            java.util.List listDrop = kotlin.collections.ArraysKt.drop(stackTrace, 12);
            com.shilapi.xcertplay.CrashRecord crashRecord = INSTANCE;
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj : listDrop) {
                if (crashRecord.fpOwnSlice((java.lang.StackTraceElement) obj)) {
                    arrayList.add(obj);
                }
            }
            java.util.List listTake = kotlin.collections.CollectionsKt.take(arrayList, 6);
            if (!listTake.isEmpty()) {
                sb.append("  ... ZCarPlay frames further down:\n");
                java.util.Iterator it2 = listTake.iterator();
                while (it2.hasNext()) {
                    sb.append("  at " + ((java.lang.StackTraceElement) it2.next()));
                    sb.append('\n');
                }
            }
            if (listDrop.size() > listTake.size()) {
                sb.append("  ... " + (listDrop.size() - listTake.size()) + " more");
                sb.append('\n');
            }
            error = error.getCause();
        }
        return sb.toString();
    }

    private final boolean fpOwnSlice(java.lang.StackTraceElement stackTraceElement) {
        java.lang.String className = stackTraceElement.getClassName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        if (kotlin.text.StringsKt.startsWith$default(className, "com.shilapi.", false, 2, (java.lang.Object) null)) {
            return true;
        }
        java.lang.String className2 = stackTraceElement.getClassName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
        return kotlin.text.StringsKt.startsWith$default(className2, "com.shihab.", false, 2, (java.lang.Object) null);
    }

    public final java.lang.String report(android.content.Context context) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.io.File file = new java.io.File(context.getFilesDir(), FILE);
        if (!file.isFile()) {
            return "No crash recorded by this version.";
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CrashRecord crashRecord = this;
            java.util.List lines$default = kotlin.io.FilesKt.readLines$default(file, (java.nio.charset.Charset) null, 1, (java.lang.Object) null);
            com.shilapi.xcertplay.DiagnosticRedactor diagnosticRedactor = com.shilapi.xcertplay.DiagnosticRedactor.INSTANCE;
            java.util.ArrayList arrayList = new java.util.ArrayList();
            java.util.Iterator it = lines$default.iterator();
            while (it.hasNext()) {
                java.lang.String strRedact = diagnosticRedactor.redact((java.lang.String) it.next());
                if (strRedact != null) {
                    arrayList.add(strRedact);
                }
            }
            obj = kotlin.Result.constructor-impl(kotlin.collections.CollectionsKt.joinToString$default(arrayList, "\n", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            obj = "Crash record unreadable: " + th2.getClass().getSimpleName();
        }
        return (java.lang.String) obj;
    }
}
