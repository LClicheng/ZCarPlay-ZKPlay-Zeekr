package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarHotspotAdbFallback.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jh\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005J!\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u0017J\u0017\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u001aJ\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ?\u0010 \u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0000¢\u0006\u0002\b#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotAdbFallback;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "EXIT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "start", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deadline", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED, "Lkotlin/Function0;", "state", "shell", "Lkotlin/Function2;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "helper", "advertisedCommand", "service", "help", "advertisedCommand$shared", "accepted", "output", "accepted$shared", "rejected", "apState", "dump", "apState$shared", "(Ljava/lang/String;)Ljava/lang/Boolean;", "bounded", "abort", "action", "bounded$shared", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarHotspotAdbFallback {
    private static final java.lang.String EXIT = "DIPLAY_HOTSPOT_EXIT:";
    public static final com.shilapi.xcertplay.network.CarHotspotAdbFallback INSTANCE = new com.shilapi.xcertplay.network.CarHotspotAdbFallback();

    private CarHotspotAdbFallback() {
    }

    private static final int start$remaining(long j) {
        return (int) kotlin.ranges.RangesKt.coerceAtMost((j - java.lang.System.nanoTime()) / 1000000, 30000L);
    }

    private static final boolean start$stopped(kotlin.jvm.functions.Function0<java.lang.Boolean> function0, long j) {
        return ((java.lang.Boolean) function0.invoke()).booleanValue() || java.lang.Thread.currentThread().isInterrupted() || start$remaining(j) <= 0;
    }

    private static final java.lang.String start$read(kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Integer, java.lang.String> function2, kotlin.jvm.functions.Function0<java.lang.Boolean> function0, long j, java.lang.String str) {
        if (start$stopped(function0, j)) {
            return null;
        }
        return (java.lang.String) function2.invoke(str, java.lang.Integer.valueOf(kotlin.ranges.RangesKt.coerceAtLeast(start$remaining(j), 1)));
    }

    private static final java.lang.Boolean start$observed(kotlin.jvm.functions.Function0<java.lang.Boolean> function0, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Integer, java.lang.String> function2, kotlin.jvm.functions.Function0<java.lang.Boolean> function1, long j) {
        java.lang.Boolean bool = (java.lang.Boolean) function0.invoke();
        return bool == null ? INSTANCE.apState$shared(start$read(function2, function1, j, "dumpsys wifi")) : bool;
    }

    public final boolean start(long deadline, kotlin.jvm.functions.Function0<java.lang.Boolean> cancelled, kotlin.jvm.functions.Function0<java.lang.Boolean> state, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Integer, java.lang.String> shell, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log, java.lang.String helper) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cancelled, com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(shell, "shell");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        if (start$stopped(cancelled, deadline)) {
            return false;
        }
        java.lang.Boolean boolStart$observed = start$observed(state, shell, cancelled, deadline);
        if (boolStart$observed == null) {
            log.invoke("car hotspot: ADB cannot read the AP state; not starting it");
            return false;
        }
        boolean zBooleanValue = boolStart$observed.booleanValue();
        if (start$stopped(cancelled, deadline)) {
            return false;
        }
        if (zBooleanValue) {
            return true;
        }
        java.lang.Object obj = null;
        java.lang.String strAdvertisedCommand$shared = null;
        for (java.lang.String str : kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"connectivity", "tethering"})) {
            strAdvertisedCommand$shared = advertisedCommand$shared(str, start$read(shell, cancelled, deadline, "cmd " + str + " help"));
            if (strAdvertisedCommand$shared != null) {
                break;
            }
        }
        if (start$stopped(cancelled, deadline)) {
            return false;
        }
        if (strAdvertisedCommand$shared == null) {
            log.invoke("car hotspot: firmware lists no hotspot start command in cmd connectivity/tethering help");
            if (helper == null) {
                return false;
            }
            java.lang.String str2 = com.shilapi.xcertplay.network.CarHotspotStartMain.INSTANCE.parse(start$read(shell, cancelled, deadline, helper));
            if (start$stopped(cancelled, deadline)) {
                return false;
            }
            if (!com.shilapi.xcertplay.network.CarHotspotStartMain.INSTANCE.accepted(str2)) {
                if (str2 == null) {
                    str2 = "no reply";
                }
                log.invoke("car hotspot: shell tethering request failed: " + str2);
                return false;
            }
            log.invoke("car hotspot: shell tethering request " + str2 + "; waiting for AP enabled state");
        } else {
            java.lang.String strStart$read = start$read(shell, cancelled, deadline, strAdvertisedCommand$shared + " 2>&1; printf '\\nDIPLAY_HOTSPOT_EXIT:%s\\n' \"$?\"");
            if (start$stopped(cancelled, deadline)) {
                return false;
            }
            if (!accepted$shared(strStart$read)) {
                java.lang.String str3 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                if (strStart$read == null) {
                    strStart$read = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
                for (java.lang.Object obj2 : kotlin.sequences.SequencesKt.map(kotlin.text.StringsKt.lineSequence(strStart$read), com.shilapi.xcertplay.network.CarHotspotAdbFallback.AnonymousClass1.INSTANCE)) {
                    if (((java.lang.String) obj2).length() > 0) {
                        obj = obj2;
                        break;
                    }
                }
                java.lang.String str4 = (java.lang.String) obj;
                if (str4 != null) {
                    str3 = str4;
                }
                log.invoke("car hotspot: firmware rejected '" + strAdvertisedCommand$shared + "': " + kotlin.text.StringsKt.take(str3, 120));
                return false;
            }
            log.invoke("car hotspot: firmware ADB start request accepted; waiting for AP enabled state");
        }
        while (!start$stopped(cancelled, deadline)) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(start$observed(state, shell, cancelled, deadline), true) && !start$stopped(cancelled, deadline)) {
                log.invoke("car hotspot: AP enabled state confirmed after local ADB request");
                return true;
            }
            try {
                java.lang.Thread.sleep(java.lang.Math.min(com.shilapi.xcertplay.transport.NcmUsbBridge.INBOUND_ACTIVE_WRITE_TIMEOUT_MILLIS, kotlin.ranges.RangesKt.coerceAtLeast(start$remaining(deadline), 1)));
            } catch (java.lang.InterruptedException unused) {
                java.lang.Thread.currentThread().interrupt();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.network.CarHotspotAdbFallback$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: CarHotspotAdbFallback.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.String, java.lang.String> {
        public static final com.shilapi.xcertplay.network.CarHotspotAdbFallback.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.network.CarHotspotAdbFallback.AnonymousClass1();

        AnonymousClass1() {
            super(1, kotlin.text.StringsKt.class, "trim", "trim(Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        public final java.lang.String invoke(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p0");
            return kotlin.text.StringsKt.trim(str).toString();
        }
    }

    public final java.lang.String advertisedCommand$shared(java.lang.String service, java.lang.String help) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(service, "service");
        if (kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"connectivity", "tethering"}).contains(service) && help != null && !rejected(help)) {
            java.util.Iterator it = kotlin.text.StringsKt.lineSequence(help).iterator();
            while (it.hasNext()) {
                kotlin.text.MatchResult matchResultMatchEntire = new kotlin.text.Regex("^\\s*(start-tethering|start)\\s+(wifi|[<\\[(][^>\\])]*\\bwifi\\b[^>\\])]*[>\\])])(?:\\s*\\[[^\\n]*])?\\s*$").matchEntire((java.lang.String) it.next());
                if (matchResultMatchEntire != null) {
                    java.lang.String str = (java.lang.String) matchResultMatchEntire.getGroupValues().get(1);
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(service, "connectivity") || kotlin.jvm.internal.Intrinsics.areEqual(str, "start-tethering")) {
                        return "cmd " + service + " " + str + " wifi";
                    }
                }
            }
        }
        return null;
    }

    public final boolean accepted$shared(java.lang.String output) {
        java.util.List groupValues;
        if (output != null && !rejected(output)) {
            java.lang.String str = null;
            kotlin.text.MatchResult matchResult = (kotlin.text.MatchResult) kotlin.sequences.SequencesKt.lastOrNull(kotlin.text.Regex.findAll$default(new kotlin.text.Regex("(?m)^DIPLAY_HOTSPOT_EXIT:(\\d+)\\s*$"), output, 0, 2, (java.lang.Object) null));
            if (matchResult != null && (groupValues = matchResult.getGroupValues()) != null) {
                str = (java.lang.String) groupValues.get(1);
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(str, "0")) {
                return true;
            }
        }
        return false;
    }

    private final boolean rejected(java.lang.String output) {
        return new kotlin.text.Regex("unknown command|permission denied|securityexception|(?:^|\\n)\\s*error:|failed|can't find service|not found|not supported|unsupported", kotlin.text.RegexOption.IGNORE_CASE).containsMatchIn(output);
    }

    public final java.lang.Boolean apState$shared(java.lang.String dump) {
        java.lang.Boolean bool;
        java.util.List groupValues;
        java.util.List groupValues2;
        java.util.List groupValues3;
        if (dump == null) {
            return null;
        }
        java.lang.String str = dump;
        java.util.List listDrop = kotlin.collections.CollectionsKt.drop(new kotlin.text.Regex("(?m)^\\s*(?:--)?Dump of SoftApManager(?:--| id=\\S+)?\\s*$").split(str, 0), 1);
        if (listDrop.isEmpty()) {
            java.util.List list = kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.map(kotlin.text.Regex.findAll$default(new kotlin.text.Regex("(?m)^\\s*(?:mWifiApState|mSoftApState|mTetheredSoftApState)\\s*[:=]\\s*(\\d+)\\s*$"), str, 0, 2, (java.lang.Object) null), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.CarHotspotAdbFallback$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.network.CarHotspotAdbFallback.apState$lambda$2((kotlin.text.MatchResult) obj);
                }
            }));
            if (!(list instanceof java.util.Collection) || !list.isEmpty()) {
                java.util.Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((java.lang.Boolean) it.next()) == null) {
                        return null;
                    }
                }
            }
            return (java.lang.Boolean) kotlin.collections.CollectionsKt.singleOrNull(kotlin.collections.CollectionsKt.distinct(list));
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : listDrop) {
            kotlin.text.MatchResult matchResultFind$default = kotlin.text.Regex.find$default(new kotlin.text.Regex("(?m)^\\s*(?:mMode|mOriginalModeConfiguration\\.targetMode):\\s*(\\d+)\\s*$"), (java.lang.String) obj, 0, 2, (java.lang.Object) null);
            if (kotlin.jvm.internal.Intrinsics.areEqual((matchResultFind$default == null || (groupValues3 = matchResultFind$default.getGroupValues()) == null) ? null : (java.lang.String) groupValues3.get(1), "1")) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList<java.lang.String> arrayList2 = arrayList;
        java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (java.lang.String str2 : arrayList2) {
            kotlin.text.MatchResult matchResultFind$default2 = kotlin.text.Regex.find$default(new kotlin.text.Regex("(?m)^\\s*current StateMachine mode:\\s*(\\w+)\\s*$"), str2, 0, 2, (java.lang.Object) null);
            java.lang.String str3 = (matchResultFind$default2 == null || (groupValues2 = matchResultFind$default2.getGroupValues()) == null) ? null : (java.lang.String) groupValues2.get(1);
            kotlin.text.MatchResult matchResultFind$default3 = kotlin.text.Regex.find$default(new kotlin.text.Regex("(?m)^\\s*mIfaceIsUp:\\s*(true|false)\\s*$"), str2, 0, 2, (java.lang.Object) null);
            java.lang.String str4 = (matchResultFind$default3 == null || (groupValues = matchResultFind$default3.getGroupValues()) == null) ? null : (java.lang.String) groupValues.get(1);
            if (kotlin.jvm.internal.Intrinsics.areEqual(str3, "StartedState") && kotlin.jvm.internal.Intrinsics.areEqual(str4, "true")) {
                bool = true;
            } else {
                bool = (kotlin.jvm.internal.Intrinsics.areEqual(str3, "IdleState") && kotlin.jvm.internal.Intrinsics.areEqual(str4, "false")) ? false : null;
            }
            arrayList3.add(bool);
        }
        java.util.ArrayList arrayList4 = arrayList3;
        if (!(arrayList4 instanceof java.util.Collection) || !arrayList4.isEmpty()) {
            java.util.Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                if (((java.lang.Boolean) it2.next()) == null) {
                    return null;
                }
            }
        }
        return (java.lang.Boolean) kotlin.collections.CollectionsKt.singleOrNull(kotlin.collections.CollectionsKt.distinct(arrayList4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Boolean apState$lambda$2(kotlin.text.MatchResult matchResult) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(matchResult, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return com.shilapi.xcertplay.network.CarHotspotStatus.INSTANCE.stateEnabled$shared(kotlin.text.StringsKt.toIntOrNull((java.lang.String) matchResult.getGroupValues().get(1)));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ba A[Catch: all -> 0x00b1, ExcHandler: InterruptedException -> 0x00ba, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00b1, InterruptedException -> 0x00ba, InterruptedException -> 0x00ba, ExecutionException -> 0x00b3, blocks: (B:10:0x004b, B:12:0x0057, B:14:0x0061, B:21:0x007a, B:34:0x00ba), top: B:45:0x004b }] */
    public final boolean bounded$shared(long deadline, kotlin.jvm.functions.Function0<java.lang.Boolean> cancelled, kotlin.jvm.functions.Function0<kotlin.Unit> abort, final kotlin.jvm.functions.Function0<java.lang.Boolean> action) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cancelled, com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(abort, "abort");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(action, "action");
        if (((java.lang.Boolean) cancelled.invoke()).booleanValue() || java.lang.Thread.currentThread().isInterrupted() || java.lang.System.nanoTime() >= deadline) {
            return false;
        }
        java.util.concurrent.FutureTask futureTask = new java.util.concurrent.FutureTask(new java.util.concurrent.Callable() { // from class: com.shilapi.xcertplay.network.CarHotspotAdbFallback$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return com.shilapi.xcertplay.network.CarHotspotAdbFallback.bounded$lambda$7(action);
            }
        });
        java.lang.Thread thread = new java.lang.Thread(futureTask, "diplay-hotspot-adb");
        thread.setDaemon(true);
        thread.start();
        while (!((java.lang.Boolean) cancelled.invoke()).booleanValue() && !java.lang.Thread.currentThread().isInterrupted()) {
            try {
                long jNanoTime = deadline - java.lang.System.nanoTime();
                if (jNanoTime > 0) {
                    try {
                        java.lang.Object obj = futureTask.get(java.lang.Math.min(jNanoTime, java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(100L)), java.util.concurrent.TimeUnit.NANOSECONDS);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        return ((java.lang.Boolean) obj).booleanValue();
                    } catch (java.util.concurrent.TimeoutException unused) {
                    }
                } else {
                    if (!futureTask.isDone()) {
                        abort.invoke();
                        futureTask.cancel(true);
                    }
                    return false;
                }
            } catch (java.lang.InterruptedException unused2) {
                java.lang.Thread.currentThread().interrupt();
            } catch (java.util.concurrent.ExecutionException unused3) {
            } finally {
                if (!futureTask.isDone()) {
                    abort.invoke();
                    futureTask.cancel(true);
                }
            }
        }
        if (!futureTask.isDone()) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Boolean bounded$lambda$7(kotlin.jvm.functions.Function0 function0) {
        return (java.lang.Boolean) function0.invoke();
    }
}
