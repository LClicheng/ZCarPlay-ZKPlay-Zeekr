package com.shilapi.xcertplay.compat;

/* JADX INFO: compiled from: AudioFocusRequestCompat.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/compat/AudioFocusRequestCompat;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "gain", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "attributes", "Landroid/media/AudioAttributes;", "listener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "handler", "Landroid/os/Handler;", "acceptsDelayedFocusGain", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "receiveDuckCallbacks", "<init>", "(ILandroid/media/AudioAttributes;Landroid/media/AudioManager$OnAudioFocusChangeListener;Landroid/os/Handler;ZZ)V", "getGain", "()I", "getAttributes", "()Landroid/media/AudioAttributes;", "platformRequest", "legacyListener", "listenerIdentity", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getListenerIdentity", "()Ljava/lang/String;", "request", "manager", "Landroid/media/AudioManager;", "abandon", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioFocusRequestCompat {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.compat.AudioFocusRequestCompat.Companion INSTANCE = new com.shilapi.xcertplay.compat.AudioFocusRequestCompat.Companion(null);
    private final android.media.AudioAttributes attributes;
    private final int gain;
    private final android.os.Handler handler;
    private final android.media.AudioManager.OnAudioFocusChangeListener legacyListener;
    private final android.media.AudioManager.OnAudioFocusChangeListener listener;
    private final java.lang.Object platformRequest;

    public AudioFocusRequestCompat(int i, android.media.AudioAttributes audioAttributes, android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, android.os.Handler handler, boolean z, boolean z2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioAttributes, "attributes");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onAudioFocusChangeListener, "listener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(handler, "handler");
        this.gain = i;
        this.attributes = audioAttributes;
        this.listener = onAudioFocusChangeListener;
        this.handler = handler;
        this.platformRequest = android.os.Build.VERSION.SDK_INT >= 26 ? new android.media.AudioFocusRequest.Builder(i).setAudioAttributes(audioAttributes).setWillPauseWhenDucked(z2).setAcceptsDelayedFocusGain(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build() : null;
        this.legacyListener = new android.media.AudioManager.OnAudioFocusChangeListener() { // from class: com.shilapi.xcertplay.compat.AudioFocusRequestCompat$$ExternalSyntheticLambda1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i2) {
                com.shilapi.xcertplay.compat.AudioFocusRequestCompat.legacyListener$lambda$1(this.f$0, i2);
            }
        };
    }

    public /* synthetic */ AudioFocusRequestCompat(int i, android.media.AudioAttributes audioAttributes, android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, android.os.Handler handler, boolean z, boolean z2, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i, audioAttributes, onAudioFocusChangeListener, handler, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? false : z2);
    }

    public final int getGain() {
        return this.gain;
    }

    public final android.media.AudioAttributes getAttributes() {
        return this.attributes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void legacyListener$lambda$1(final com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat, final int i) {
        if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), audioFocusRequestCompat.handler.getLooper())) {
            audioFocusRequestCompat.listener.onAudioFocusChange(i);
        } else {
            audioFocusRequestCompat.handler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.compat.AudioFocusRequestCompat$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.compat.AudioFocusRequestCompat.legacyListener$lambda$1$lambda$0(this.f$0, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void legacyListener$lambda$1$lambda$0(com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat, int i) {
        audioFocusRequestCompat.listener.onAudioFocusChange(i);
    }

    public final java.lang.String fpFetchSinkIdentity() {
        java.lang.String hexString = java.lang.Integer.toHexString(java.lang.System.identityHashCode(this.listener));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        return hexString;
    }

    public final int request(android.media.AudioManager manager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manager, "manager");
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            java.lang.Object obj = this.platformRequest;
            kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.media.AudioFocusRequest");
            return manager.requestAudioFocus((android.media.AudioFocusRequest) obj);
        }
        return manager.requestAudioFocus(this.legacyListener, INSTANCE.fpLegacyStreamKind(this.attributes.getUsage()), this.gain);
    }

    public final int abandon(android.media.AudioManager manager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manager, "manager");
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            java.lang.Object obj = this.platformRequest;
            kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.media.AudioFocusRequest");
            return manager.abandonAudioFocusRequest((android.media.AudioFocusRequest) obj);
        }
        return manager.abandonAudioFocus(this.legacyListener);
    }

    /* JADX INFO: compiled from: AudioFocusRequestCompat.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/compat/AudioFocusRequestCompat$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "legacyStreamType", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "usage", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int fpLegacyStreamKind(int i) {
            if (i == 2) {
                return 0;
            }
            int i2 = 4;
            if (i != 4) {
                i2 = 5;
                if (i != 5) {
                    return i != 6 ? 3 : 2;
                }
            }
            return i2;
        }

        private Companion() {
        }
    }
}
