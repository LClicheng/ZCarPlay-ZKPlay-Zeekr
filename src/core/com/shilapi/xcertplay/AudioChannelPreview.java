package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AudioChannelPreview.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0015J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/AudioChannelPreview;", "Ljava/io/Closeable;", "onUnavailable", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/jvm/functions/Function1;)V", "mainHandler", "Landroid/os/Handler;", "worker", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "generation", "Ljava/util/concurrent/atomic/AtomicInteger;", "activeTrack", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroid/media/AudioTrack;", "pending", "Ljava/util/concurrent/Future;", "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "play", "channel", "navigation", "close", "tone", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioChannelPreview implements java.io.Closeable {
    private static final com.shilapi.xcertplay.AudioChannelPreview.Companion Companion = new com.shilapi.xcertplay.AudioChannelPreview.Companion(null);
    private static final int SAMPLE_RATE = 48000;
    private static final java.lang.String TAG = "DiPlayAudioPreview";
    private static final int TONE_MILLIS = 600;
    private final java.util.concurrent.atomic.AtomicReference<android.media.AudioTrack> activeTrack;
    private volatile boolean closed;
    private final java.util.concurrent.atomic.AtomicInteger generation;
    private final android.os.Handler mainHandler;
    private final kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> onUnavailable;
    private java.util.concurrent.Future<?> pending;
    private final java.util.concurrent.ExecutorService worker;

    /* JADX WARN: Multi-variable type inference failed */
    public AudioChannelPreview(kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onUnavailable");
        this.onUnavailable = function1;
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.worker = java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return com.shilapi.xcertplay.AudioChannelPreview.worker$lambda$1(runnable);
            }
        });
        this.generation = new java.util.concurrent.atomic.AtomicInteger();
        this.activeTrack = new java.util.concurrent.atomic.AtomicReference<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread worker$lambda$1(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "diplay-channel-preview");
        thread.setDaemon(true);
        return thread;
    }

    public final void play(final int channel, final boolean navigation) {
        java.lang.Object obj;
        if (this.closed) {
            return;
        }
        kotlin.ranges.IntRange intRangeFpFetchChannels = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpFetchChannels();
        int first = intRangeFpFetchChannels.getFirst();
        if (channel > intRangeFpFetchChannels.getLast() || first > channel) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        final int iIncrementAndGet = this.generation.incrementAndGet();
        java.util.concurrent.Future<?> future = this.pending;
        if (future != null) {
            future.cancel(true);
        }
        android.media.AudioTrack audioTrack = this.activeTrack.get();
        if (audioTrack != null) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.AudioChannelPreview audioChannelPreview = this;
                audioTrack.stop();
                obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            kotlin.Result.box-impl(obj);
        }
        this.pending = this.worker.submit(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() throws java.lang.Throwable {
                com.shilapi.xcertplay.AudioChannelPreview.play$lambda$10(this.f$0, iIncrementAndGet, channel, navigation);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:103:0x01c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[SYNTHETIC] */
    public static final void play$lambda$10(final com.shilapi.xcertplay.AudioChannelPreview audioChannelPreview, final int i, final int i2, boolean z) throws java.lang.Throwable {
        java.lang.Throwable th;
        android.media.AudioTrack audioTrack;
        java.lang.Throwable th2;
        android.media.AudioTrack audioTrack2;
        android.media.AudioTrack audioTrack3 = null;
        try {
            try {
                if (!audioChannelPreview.closed && audioChannelPreview.generation.get() == i) {
                    byte[] neVar = audioChannelPreview.tone();
                    int minBufferSize = android.media.AudioTrack.getMinBufferSize(SAMPLE_RATE, 4, 2);
                    if (minBufferSize <= 0) {
                        throw new java.lang.IllegalStateException("No PCM output buffer is available".toString());
                    }
                    int iMax = java.lang.Math.max(minBufferSize, 9600);
                    if (i2 == 0) {
                        audioTrack2 = new android.media.AudioTrack.Builder().setAudioAttributes(new android.media.AudioAttributes.Builder().setUsage(z ? 12 : 1).setContentType(z ? 1 : 2).build()).setAudioFormat(new android.media.AudioFormat.Builder().setEncoding(2).setSampleRate(SAMPLE_RATE).setChannelMask(4).build()).setTransferMode(1).setBufferSizeInBytes(iMax).build();
                    } else {
                        audioTrack2 = new android.media.AudioTrack(i2, SAMPLE_RATE, 4, 2, iMax, 1);
                    }
                    audioTrack = audioTrack2;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(audioTrack);
                    try {
                        if (audioTrack.getState() != 1) {
                            throw new java.lang.IllegalStateException("Audio output did not initialize".toString());
                        }
                        if (!audioChannelPreview.closed && audioChannelPreview.generation.get() == i) {
                            audioChannelPreview.activeTrack.set(audioTrack);
                            audioTrack.setVolume(0.6f);
                            audioTrack.play();
                            int i3 = 0;
                            while (i3 < neVar.length && !audioChannelPreview.closed && audioChannelPreview.generation.get() == i) {
                                int iWrite = audioTrack.write(neVar, i3, java.lang.Math.min(com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES, neVar.length - i3), 0);
                                if (iWrite <= 0) {
                                    throw new java.lang.IllegalStateException("Could not write preview tone".toString());
                                }
                                i3 += iWrite;
                            }
                            if (!audioChannelPreview.closed && audioChannelPreview.generation.get() == i && i3 == neVar.length) {
                                com.shilapi.xcertplay.DiagnosticLog.i(TAG, "Preview started channel=" + i2 + " navigation=" + z);
                            }
                            java.lang.Thread.sleep(120L);
                            com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticBackportWithForwarding0.m(audioChannelPreview.activeTrack, audioTrack, null);
                            try {
                                kotlin.Result.Companion companion = kotlin.Result.Companion;
                                audioTrack.stop();
                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            } catch (java.lang.Throwable th3) {
                                th2 = th3;
                                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                            }
                            audioTrack.release();
                            return;
                        }
                        com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticBackportWithForwarding0.m(audioChannelPreview.activeTrack, audioTrack, null);
                        try {
                            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                            audioTrack.stop();
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (java.lang.Throwable th4) {
                            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
                        }
                        audioTrack.release();
                        return;
                    } catch (java.lang.InterruptedException unused) {
                        java.lang.Thread.currentThread().interrupt();
                        com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticBackportWithForwarding0.m(audioChannelPreview.activeTrack, audioTrack, null);
                        if (audioTrack == null) {
                            return;
                        }
                        try {
                            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                            audioTrack.stop();
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (java.lang.Throwable th5) {
                            th2 = th5;
                            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                        }
                    } catch (java.lang.Exception e) {
                        e = e;
                        com.shilapi.xcertplay.DiagnosticLog.w(TAG, "Channel preview unavailable channel=" + i2, e);
                        audioChannelPreview.mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.shilapi.xcertplay.AudioChannelPreview.play$lambda$10$lambda$7(this.f$0, i, i2);
                            }
                        });
                        com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticBackportWithForwarding0.m(audioChannelPreview.activeTrack, audioTrack, null);
                        if (audioTrack == null) {
                            return;
                        }
                        try {
                            kotlin.Result.Companion companion7 = kotlin.Result.Companion;
                            audioTrack.stop();
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (java.lang.Throwable th6) {
                            th2 = th6;
                            kotlin.Result.Companion companion8 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                        }
                    }
                }
                com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticBackportWithForwarding0.m(audioChannelPreview.activeTrack, null, null);
            } catch (java.lang.Throwable th7) {
                th = th7;
                com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticBackportWithForwarding0.m(audioChannelPreview.activeTrack, null, null);
                if (0 != 0) {
                    throw th;
                }
                try {
                    kotlin.Result.Companion companion9 = kotlin.Result.Companion;
                    audioTrack3.stop();
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th8) {
                    kotlin.Result.Companion companion10 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th8));
                }
                audioTrack3.release();
                throw th;
            }
        } catch (java.lang.InterruptedException unused2) {
            audioTrack = null;
        } catch (java.lang.Exception e2) {
            e = e2;
            audioTrack = null;
        } catch (java.lang.Throwable th9) {
            th = th9;
            com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticBackportWithForwarding0.m(audioChannelPreview.activeTrack, null, null);
            if (0 != 0) {
                throw th;
            }
            kotlin.Result.Companion companion11 = kotlin.Result.Companion;
            audioTrack3.stop();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            audioTrack3.release();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void play$lambda$10$lambda$7(com.shilapi.xcertplay.AudioChannelPreview audioChannelPreview, int i, int i2) {
        if (audioChannelPreview.closed || audioChannelPreview.generation.get() != i) {
            return;
        }
        audioChannelPreview.onUnavailable.invoke(java.lang.Integer.valueOf(i2));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        java.lang.Object obj;
        this.closed = true;
        this.generation.incrementAndGet();
        java.util.concurrent.Future<?> future = this.pending;
        if (future != null) {
            future.cancel(true);
        }
        android.media.AudioTrack audioTrack = this.activeTrack.get();
        if (audioTrack != null) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.AudioChannelPreview audioChannelPreview = this;
                audioTrack.stop();
                obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            kotlin.Result.box-impl(obj);
        }
        this.worker.shutdownNow();
    }

    private final byte[] tone() {
        byte[] bArr = new byte[57600];
        for (int i = 0; i < 28800; i++) {
            double d = i;
            double d2 = 480;
            int iSin = (int) (java.lang.Math.sin((d * 5529.203070318036d) / ((double) SAMPLE_RATE)) * kotlin.ranges.RangesKt.coerceAtLeast(java.lang.Math.min(1.0d, java.lang.Math.min(d / d2, ((double) (28799 - i)) / d2)), 0.0d) * ((double) 32767) * 0.45d);
            int i2 = i * 2;
            bArr[i2] = (byte) iSin;
            bArr[i2 + 1] = (byte) (iSin >>> 8);
        }
        return bArr;
    }

    /* JADX INFO: compiled from: AudioChannelPreview.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/AudioChannelPreview$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SAMPLE_RATE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TONE_MILLIS", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
