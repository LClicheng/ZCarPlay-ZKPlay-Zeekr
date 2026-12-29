package com.zcplay.ext.performance;

import kotlin.Metadata;

/* JADX INFO: compiled from: EngineSoundPlayer.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/zcplay/ext/performance/EngineAudioBufferPlan;", "", "<init>", "()V", "SAMPLE_RATE", "", "BLOCK_FRAMES", "MIN_RING_FRAMES", "START_THRESHOLD_FRAMES", "ringFrames", "minBufferBytes", "channels", "startThresholdFrames", "bufferFrames", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class EngineAudioBufferPlan {
    public static final int BLOCK_FRAMES = 480;
    public static final EngineAudioBufferPlan INSTANCE = new EngineAudioBufferPlan();
    public static final int MIN_RING_FRAMES = 4800;
    public static final int SAMPLE_RATE = 48000;
    public static final int START_THRESHOLD_FRAMES = 2400;

    private EngineAudioBufferPlan() {
    }

    public final int fpOpRingFrames(int i, int i2) {
        int iMax = Math.max(2, i2 * 2);
        return ((Math.max(MIN_RING_FRAMES, (((i + iMax) - 1) / iMax) * 2) + 479) / BLOCK_FRAMES) * BLOCK_FRAMES;
    }

    public final int fpLaunchThresholdFrames(int i) {
        return Math.min(START_THRESHOLD_FRAMES, Math.max(BLOCK_FRAMES, i / 2));
    }
}
