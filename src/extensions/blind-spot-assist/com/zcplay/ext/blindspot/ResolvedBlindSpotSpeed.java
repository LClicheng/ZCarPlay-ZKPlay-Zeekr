package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotSignalMonitor.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/zcplay/ext/blindspot/ResolvedBlindSpotSpeed;", "", "speedKmh", "", "source", "Lcom/zcplay/ext/blindspot/BlindSpotSpeedSource;", "<init>", "(FLcom/zcplay/ext/blindspot/BlindSpotSpeedSource;)V", "getSpeedKmh", "()F", "getSource", "()Lcom/zcplay/ext/blindspot/BlindSpotSpeedSource;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ResolvedBlindSpotSpeed {
    private final BlindSpotSpeedSource source;
    private final float speedKmh;

    public static /* synthetic */ ResolvedBlindSpotSpeed copy$default(ResolvedBlindSpotSpeed resolvedBlindSpotSpeed, float f, BlindSpotSpeedSource blindSpotSpeedSource, int i, Object obj) {
        if ((i & 1) != 0) {
            f = resolvedBlindSpotSpeed.speedKmh;
        }
        if ((i & 2) != 0) {
            blindSpotSpeedSource = resolvedBlindSpotSpeed.source;
        }
        return resolvedBlindSpotSpeed.copy(f, blindSpotSpeedSource);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getSpeedKmh() {
        return this.speedKmh;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BlindSpotSpeedSource getSource() {
        return this.source;
    }

    public final ResolvedBlindSpotSpeed copy(float speedKmh, BlindSpotSpeedSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new ResolvedBlindSpotSpeed(speedKmh, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResolvedBlindSpotSpeed)) {
            return false;
        }
        ResolvedBlindSpotSpeed resolvedBlindSpotSpeed = (ResolvedBlindSpotSpeed) other;
        return Float.compare(this.speedKmh, resolvedBlindSpotSpeed.speedKmh) == 0 && this.source == resolvedBlindSpotSpeed.source;
    }

    public int hashCode() {
        return (Float.hashCode(this.speedKmh) * 31) + this.source.hashCode();
    }

    public String toString() {
        return "ResolvedBlindSpotSpeed(speedKmh=" + this.speedKmh + ", source=" + this.source + ")";
    }

    public ResolvedBlindSpotSpeed(float f, BlindSpotSpeedSource blindSpotSpeedSource) {
        Intrinsics.checkNotNullParameter(blindSpotSpeedSource, "source");
        this.speedKmh = f;
        this.source = blindSpotSpeedSource;
    }

    public final float fpFetchVelKmh() {
        return this.speedKmh;
    }

    public final BlindSpotSpeedSource getSource() {
        return this.source;
    }
}
