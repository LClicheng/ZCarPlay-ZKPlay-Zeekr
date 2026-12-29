package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: MicrophoneStart.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\u0004J?\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102'\u0010\u0011\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00130\u0003¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00040\u0012R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/airplay/MicrophoneStart;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "start", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/jvm/functions/Function0;)V", "claimed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "silentStart", "Ljava/util/concurrent/Future;", "onDownlink", "scheduleSilentStart", "scheduler", "Ljava/util/concurrent/ScheduledExecutorService;", "delayMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "whileCurrent", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/ParameterName;", "name", "startNow", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MicrophoneStart {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.airplay.MicrophoneStart.Companion INSTANCE = new com.shilapi.xcertplay.airplay.MicrophoneStart.Companion(null);
    public static final long SILENT_START_MILLIS = 500;
    public static final long SPEECH_SILENT_START_MILLIS = 80;
    private final java.util.concurrent.atomic.AtomicBoolean claimed;
    private volatile java.util.concurrent.Future<?> silentStart;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> start;

    public MicrophoneStart(kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "start");
        this.start = function0;
        this.claimed = new java.util.concurrent.atomic.AtomicBoolean();
    }

    public final void fpOpOnDownlink() {
        java.util.concurrent.Future<?> future = this.silentStart;
        if (future != null) {
            future.cancel(false);
        }
        if (this.claimed.compareAndSet(false, true)) {
            this.start.invoke();
        }
    }

    public final void fpQueueSilentLaunch(java.util.concurrent.ScheduledExecutorService scheduledExecutorService, long j, final kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<java.lang.Boolean>, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(scheduledExecutorService, "scheduler");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "whileCurrent");
        this.silentStart = scheduledExecutorService.schedule(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.airplay.MicrophoneStart$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.airplay.MicrophoneStart.scheduleSilentStart$lambda$1(function1, this);
            }
        }, j, java.util.concurrent.TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleSilentStart$lambda$1(kotlin.jvm.functions.Function1 function1, final com.shilapi.xcertplay.airplay.MicrophoneStart microphoneStart) {
        function1.invoke(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.airplay.MicrophoneStart$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.airplay.MicrophoneStart.scheduleSilentStart$lambda$1$lambda$0(this.f$0));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean scheduleSilentStart$lambda$1$lambda$0(com.shilapi.xcertplay.airplay.MicrophoneStart microphoneStart) {
        if (!microphoneStart.claimed.compareAndSet(false, true)) {
            return false;
        }
        microphoneStart.start.invoke();
        return true;
    }

    /* JADX INFO: compiled from: MicrophoneStart.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/airplay/MicrophoneStart$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "SILENT_START_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SPEECH_SILENT_START_MILLIS", "silentStartMillis", "audioType", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "startsWithoutDownlink", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long fpSilentLaunchMs(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "audioType");
            return kotlin.jvm.internal.Intrinsics.areEqual(str, "speechrecognition") ? 80L : 500L;
        }

        public final boolean fpOpStartsWithoutDownlink(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "audioType");
            return kotlin.collections.SetsKt.setOf(new java.lang.String[]{com.shilapi.xcertplay.media.AndroidMediaSink.TELEPHONY_AUDIO_TYPE, "speechrecognition", "default", "compatibility"}).contains(str);
        }
    }
}
