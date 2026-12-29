package com.shilapi.xcertplay;

/* JADX INFO: compiled from: MediaIntegrationDiagnostics.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0006\u0010\u0012\u001a\u00020\u000fJ\"\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\"\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/MediaIntegrationDiagnostics;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "events", "Lkotlin/collections/ArrayDeque;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "states", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "persistentLog", "Lcom/shilapi/xcertplay/SessionLogFile;", "persistentLayers", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "attachLog", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "log", "detachLog", "clear", "record", "layer", "state", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "recordInput", "report", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MediaIntegrationDiagnostics {
    private static com.shilapi.xcertplay.SessionLogFile persistentLog;
    public static final com.shilapi.xcertplay.MediaIntegrationDiagnostics INSTANCE = new com.shilapi.xcertplay.MediaIntegrationDiagnostics();
    private static final kotlin.collections.ArrayDeque<java.lang.String> events = new kotlin.collections.ArrayDeque<>();
    private static final java.util.LinkedHashMap<java.lang.String, java.lang.String> states = new java.util.LinkedHashMap<>();
    private static final java.util.Set<java.lang.String> persistentLayers = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"focus", "command", "command-input", "phone", "buffered-rate", "buffered-transition", "music-handoff", "navigation-focus", "navigation-release", "voice-focus", "zeekr-focus-check", "zeekr-icon-png", "zeekr-icon-resource", "zeekr-cover-publish", "zeekr-cover-read"});

    private MediaIntegrationDiagnostics() {
    }

    public final synchronized void fpMountTrace(com.shilapi.xcertplay.SessionLogFile sessionLogFile) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionLogFile, "log");
        persistentLog = sessionLogFile;
    }

    public final synchronized void fpUnmountTrace(com.shilapi.xcertplay.SessionLogFile sessionLogFile) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionLogFile, "log");
        if (persistentLog == sessionLogFile) {
            persistentLog = null;
        }
    }

    public final synchronized void clear() {
        events.clear();
    }

    public static /* synthetic */ void record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics mediaIntegrationDiagnostics, java.lang.String str, java.lang.String str2, java.lang.Throwable th, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        mediaIntegrationDiagnostics.record(str, str2, th);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    public final synchronized void record(java.lang.String layer, java.lang.String state, java.lang.Throwable error) {
        java.lang.String str;
        java.lang.String str2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(layer, "layer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            if (error != null) {
                str = " error=" + error.getClass().getSimpleName();
                if (str == null) {
                    str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
            } else {
                str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            if (error instanceof com.shilapi.xcertplay.ZeekrServiceRejected) {
                str2 = " code=" + ((com.shilapi.xcertplay.ZeekrServiceRejected) error).getCode();
            } else {
                str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            java.lang.String str3 = state + str + str2;
            states.put(layer, str3);
            kotlin.collections.ArrayDeque<java.lang.String> arrayDeque = events;
            if (arrayDeque.size() == 64) {
                arrayDeque.removeFirst();
            }
            arrayDeque.addLast(android.os.SystemClock.elapsedRealtime() + "ms " + layer + " " + str3);
            if (persistentLayers.contains(layer)) {
                com.shilapi.xcertplay.AsyncDiagnosticLog.append$default(com.shilapi.xcertplay.AsyncDiagnosticLog.INSTANCE, persistentLog, "Media event: " + layer + " " + str3, 0L, 4, null);
            }
        }
    }

    public static /* synthetic */ void recordInput$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics mediaIntegrationDiagnostics, java.lang.String str, java.lang.String str2, java.lang.Throwable th, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        mediaIntegrationDiagnostics.recordInput(str, str2, th);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0030  */
    public final void recordInput(java.lang.String layer, java.lang.String state, java.lang.Throwable error) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(layer, "layer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            record(layer, state, error);
            if (error != null) {
                str = " error=" + error.getClass().getSimpleName();
                if (str == null) {
                    str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
            } else {
                str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            com.shilapi.xcertplay.DiagnosticLog.i("ZCarPlay-MediaInput", layer + " " + state + str);
        }
    }

    public final synchronized java.util.List<java.lang.String> report() {
        java.util.List listPlus;
        java.util.ArrayList arrayList;
        java.util.List listListOf = kotlin.collections.CollectionsKt.listOf("Media integration revision: audio-compat-v27 lyrics-sync-v4");
        java.util.LinkedHashMap<java.lang.String, java.lang.String> linkedHashMap = states;
        java.util.ArrayList arrayList2 = new java.util.ArrayList(linkedHashMap.size());
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : linkedHashMap.entrySet()) {
            arrayList2.add("Media integration " + entry.getKey() + ": " + entry.getValue());
        }
        listPlus = kotlin.collections.CollectionsKt.plus(listListOf, arrayList2);
        java.lang.Iterable iterable = events;
        arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterable, 10));
        java.util.Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add("Media integration event: " + ((java.lang.String) it.next()));
        }
        return kotlin.collections.CollectionsKt.plus(listPlus, arrayList);
    }
}
