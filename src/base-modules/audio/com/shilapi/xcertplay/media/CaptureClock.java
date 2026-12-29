package com.shilapi.xcertplay.media;

import android.media.AudioRecord;
import android.media.AudioTimestamp;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MicrophoneUplink.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/media/CaptureClock;", "", "sampleRate", "", "<init>", "(I)V", "timestamp", "Landroid/media/AudioTimestamp;", "samplesRead", "", "lastReadSamples", "lastReadEndNs", "read", "", "recorder", "Landroid/media/AudioRecord;", "samples", "frameEndNs", "samplesIntoRead", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class CaptureClock {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long FALLBACK_LATENCY_NS = 20000000;
    private long lastReadEndNs;
    private int lastReadSamples;
    private final int sampleRate;
    private long samplesRead;
    private final AudioTimestamp timestamp = new AudioTimestamp();

    public CaptureClock(int i) {
        this.sampleRate = i;
    }

    public final void read(AudioRecord recorder, int samples) {
        Object obj;
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        this.samplesRead += (long) samples;
        this.lastReadSamples = samples;
        long jNanoTime = System.nanoTime();
        try {
            Result.Companion companion = Result.Companion;
            CaptureClock captureClock = this;
            obj = Result.constructor-impl(Boolean.valueOf(recorder.getTimestamp(this.timestamp, 0) == 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        this.lastReadEndNs = (!((Boolean) obj).booleanValue() || this.timestamp.nanoTime <= 0) ? jNanoTime - 20000000 : this.timestamp.nanoTime + (((this.samplesRead - this.timestamp.framePosition) * 1000000000) / ((long) this.sampleRate));
    }

    public final long fpSliceEndNs(int i) {
        return this.lastReadEndNs - ((((long) RangesKt.coerceAtLeast(this.lastReadSamples - i, 0)) * 1000000000) / ((long) this.sampleRate));
    }

    /* JADX INFO: compiled from: MicrophoneUplink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/media/CaptureClock$Companion;", "", "<init>", "()V", "FALLBACK_LATENCY_NS", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
