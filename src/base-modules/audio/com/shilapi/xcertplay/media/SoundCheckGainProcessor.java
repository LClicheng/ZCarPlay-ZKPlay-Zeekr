package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ApacStreamEnvelope.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nJ&\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/media/SoundCheckGainProcessor;", "", "sampleRate", "", "<init>", "(I)V", "rampFramesTotal", "initialized", "", "currentGain", "", "targetGain", "rampStepPerFrame", "rampRemainingFrames", "updateTarget", "", "nextGain", "applyInPlace", "pcm", "", "offset", "bytes", "channels", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class SoundCheckGainProcessor {
    private float currentGain;
    private boolean initialized;
    private final int rampFramesTotal;
    private int rampRemainingFrames;
    private float rampStepPerFrame;
    private float targetGain;

    public SoundCheckGainProcessor() {
        this(0, 1, null);
    }

    public SoundCheckGainProcessor(int i) {
        this.rampFramesTotal = RangesKt.coerceAtLeast((i * 20) / MediaAudioBuffer.MOST_STABLE_MILLIS, 1);
        this.currentGain = 1.0f;
        this.targetGain = 1.0f;
    }

    public /* synthetic */ SoundCheckGainProcessor(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 48000 : i);
    }

    public final void fpPatchDest(float f) {
        if (Math.abs(f) > Float.MAX_VALUE || f < 0.0f) {
            f = 1.0f;
        }
        if (!this.initialized) {
            this.initialized = true;
            this.currentGain = f;
            this.targetGain = f;
            this.rampRemainingFrames = 0;
            return;
        }
        if (Math.abs(f - this.targetGain) < 1.0E-4f) {
            return;
        }
        this.targetGain = f;
        int i = this.rampFramesTotal;
        this.rampRemainingFrames = i;
        this.rampStepPerFrame = (f - this.currentGain) / i;
    }

    public final void fpCommitInPlace(byte[] bArr, int i, int i2, int i3) {
        float f;
        Intrinsics.checkNotNullParameter(bArr, "pcm");
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        if (this.rampRemainingFrames != 0 || Math.abs(this.currentGain - 1.0f) >= 1.0E-4f) {
            int i4 = i2 / (i3 * 2);
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = this.rampRemainingFrames;
                if (i6 > 0) {
                    this.currentGain += this.rampStepPerFrame;
                    int i7 = i6 - 1;
                    this.rampRemainingFrames = i7;
                    if (i7 == 0) {
                        this.currentGain = this.targetGain;
                    }
                    f = this.currentGain;
                } else {
                    f = this.currentGain;
                }
                for (int i8 = 0; i8 < i3; i8++) {
                    int i9 = i + 1;
                    int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(((short) ((bArr[i] & 255) | (bArr[i9] << 8))) * f), -32768, 32767);
                    bArr[i] = (byte) iCoerceIn;
                    bArr[i9] = (byte) (iCoerceIn >> 8);
                    i += 2;
                }
            }
        }
    }
}
