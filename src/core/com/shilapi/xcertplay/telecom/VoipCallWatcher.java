package com.shilapi.xcertplay.telecom;

/* JADX INFO: compiled from: VoipCallWatcher.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0002\u0014\u0017\b\u0001\u0018\u0000  2\u00020\u0001:\u0001 B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0019\u001a\u00020\u0007J\u0006\u0010\u001a\u001a\u00020\u0007J,\u0010\u001b\u001a\u00020\u00072\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00102\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0010H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/telecom/VoipCallWatcher;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "onChange", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "audio", "Landroid/media/AudioManager;", "kotlin.jvm.PlatformType", "handler", "Landroid/os/Handler;", "recordingSources", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "playbackUsages", "recordingCallback", "com/shilapi/xcertplay/telecom/VoipCallWatcher$recordingCallback$1", "Lcom/shilapi/xcertplay/telecom/VoipCallWatcher$recordingCallback$1;", "playbackCallback", "com/shilapi/xcertplay/telecom/VoipCallWatcher$playbackCallback$1", "Lcom/shilapi/xcertplay/telecom/VoipCallWatcher$playbackCallback$1;", "start", "stop", "update", "recordings", "Landroid/media/AudioRecordingConfiguration;", "playbacks", "Landroid/media/AudioPlaybackConfiguration;", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VoipCallWatcher {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.telecom.VoipCallWatcher.Companion INSTANCE = new com.shilapi.xcertplay.telecom.VoipCallWatcher.Companion(null);
    private static final java.lang.String TAG = "DiPlay-PhoneAudio";
    private final android.media.AudioManager audio;
    private final android.os.Handler handler;
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> onChange;
    private final com.shilapi.xcertplay.telecom.VoipCallWatcher$playbackCallback$1 playbackCallback;
    private java.util.List<java.lang.Integer> playbackUsages;
    private final com.shilapi.xcertplay.telecom.VoipCallWatcher$recordingCallback$1 recordingCallback;
    private java.util.List<java.lang.Integer> recordingSources;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.shilapi.xcertplay.telecom.VoipCallWatcher$recordingCallback$1] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.shilapi.xcertplay.telecom.VoipCallWatcher$playbackCallback$1] */
    public VoipCallWatcher(android.content.Context context, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onChange");
        this.onChange = function1;
        this.audio = (android.media.AudioManager) context.getApplicationContext().getSystemService(android.media.AudioManager.class);
        this.handler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.recordingSources = kotlin.collections.CollectionsKt.emptyList();
        this.playbackUsages = kotlin.collections.CollectionsKt.emptyList();
        this.recordingCallback = new android.media.AudioManager.AudioRecordingCallback() { // from class: com.shilapi.xcertplay.telecom.VoipCallWatcher$recordingCallback$1
            @Override // android.media.AudioManager.AudioRecordingCallback
            public void onRecordingConfigChanged(java.util.List<android.media.AudioRecordingConfiguration> configs) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(configs, "configs");
                com.shilapi.xcertplay.telecom.VoipCallWatcher.update$default(this.this$0, configs, null, 2, null);
            }
        };
        this.playbackCallback = new android.media.AudioManager.AudioPlaybackCallback() { // from class: com.shilapi.xcertplay.telecom.VoipCallWatcher$playbackCallback$1
            @Override // android.media.AudioManager.AudioPlaybackCallback
            public void onPlaybackConfigChanged(java.util.List<android.media.AudioPlaybackConfiguration> configs) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(configs, "configs");
                com.shilapi.xcertplay.telecom.VoipCallWatcher.update$default(this.this$0, null, configs, 1, null);
            }
        };
    }

    public final void start() {
        android.media.AudioManager audioManager = this.audio;
        if (audioManager == null) {
            return;
        }
        audioManager.registerAudioRecordingCallback(this.recordingCallback, this.handler);
        audioManager.registerAudioPlaybackCallback(this.playbackCallback, this.handler);
        update(audioManager.getActiveRecordingConfigurations(), audioManager.getActivePlaybackConfigurations());
    }

    public final void stop() {
        android.media.AudioManager audioManager = this.audio;
        if (audioManager != null) {
            audioManager.unregisterAudioRecordingCallback(this.recordingCallback);
        }
        android.media.AudioManager audioManager2 = this.audio;
        if (audioManager2 != null) {
            audioManager2.unregisterAudioPlaybackCallback(this.playbackCallback);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void update$default(com.shilapi.xcertplay.telecom.VoipCallWatcher voipCallWatcher, java.util.List list, java.util.List list2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            list2 = null;
        }
        voipCallWatcher.update(list, list2);
    }

    private final void update(java.util.List<android.media.AudioRecordingConfiguration> recordings, java.util.List<android.media.AudioPlaybackConfiguration> playbacks) {
        if (recordings != null) {
            java.util.List<android.media.AudioRecordingConfiguration> list = recordings;
            java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list, 10));
            java.util.Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(java.lang.Integer.valueOf(((android.media.AudioRecordingConfiguration) it.next()).getClientAudioSource()));
            }
            this.recordingSources = arrayList;
        }
        if (playbacks != null) {
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            java.util.Iterator<T> it2 = playbacks.iterator();
            while (it2.hasNext()) {
                android.media.AudioAttributes audioAttributes = ((android.media.AudioPlaybackConfiguration) it2.next()).getAudioAttributes();
                java.lang.Integer numValueOf = audioAttributes != null ? java.lang.Integer.valueOf(audioAttributes.getUsage()) : null;
                if (numValueOf != null) {
                    arrayList2.add(numValueOf);
                }
            }
            this.playbackUsages = arrayList2;
        }
        boolean z = INSTANCE.fpVoipLive(this.recordingSources, this.playbackUsages) && !com.shilapi.xcertplay.telecom.PhoneAudioRoute.INSTANCE.ownCarPlayCallActive$shared();
        com.shilapi.xcertplay.DiagnosticLog.i(TAG, "recording sources=" + this.recordingSources + " playback usages=" + this.playbackUsages + " voip=" + z);
        this.onChange.invoke(java.lang.Boolean.valueOf(z));
    }

    /* JADX INFO: compiled from: VoipCallWatcher.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/telecom/VoipCallWatcher$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "voipActive", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "recordingSources", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "playbackUsages", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean fpVoipLive(java.util.List<java.lang.Integer> list, java.util.List<java.lang.Integer> list2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "recordingSources");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list2, "playbackUsages");
            java.util.List<java.lang.Integer> list3 = list;
            if ((list3 instanceof java.util.Collection) && list3.isEmpty()) {
                return false;
            }
            java.util.Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                if (((java.lang.Number) it.next()).intValue() == 7) {
                    java.util.List<java.lang.Integer> list4 = list2;
                    if ((list4 instanceof java.util.Collection) && list4.isEmpty()) {
                        return false;
                    }
                    java.util.Iterator<T> it2 = list4.iterator();
                    while (it2.hasNext()) {
                        if (((java.lang.Number) it2.next()).intValue() == 2) {
                            return true;
                        }
                    }
                    return false;
                }
            }
            return false;
        }
    }
}
