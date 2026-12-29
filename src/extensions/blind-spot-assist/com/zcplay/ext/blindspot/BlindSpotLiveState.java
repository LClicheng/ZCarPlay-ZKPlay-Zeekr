package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotSignalMonitor.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\u000fHÆ\u0003Jc\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010*\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00060"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotLiveState;", "", "activeSide", "Lcom/zcplay/ext/blindspot/BlindSpotSide;", "speedKmh", "", "speedKnown", "", "lowSpeedPipActive", "hazardSuppressed", "nextTickAtMs", "", "turnSignalAtMs", "lastLampOnMs", "speedSource", "Lcom/zcplay/ext/blindspot/BlindSpotSpeedSource;", "<init>", "(Lcom/zcplay/ext/blindspot/BlindSpotSide;FZZZJJJLcom/zcplay/ext/blindspot/BlindSpotSpeedSource;)V", "getActiveSide", "()Lcom/zcplay/ext/blindspot/BlindSpotSide;", "getSpeedKmh", "()F", "getSpeedKnown", "()Z", "getLowSpeedPipActive", "getHazardSuppressed", "getNextTickAtMs", "()J", "getTurnSignalAtMs", "getLastLampOnMs", "getSpeedSource", "()Lcom/zcplay/ext/blindspot/BlindSpotSpeedSource;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BlindSpotLiveState {
    private final BlindSpotSide activeSide;
    private final boolean hazardSuppressed;
    private final long lastLampOnMs;
    private final boolean lowSpeedPipActive;
    private final long nextTickAtMs;
    private final float speedKmh;
    private final boolean speedKnown;
    private final BlindSpotSpeedSource speedSource;
    private final long turnSignalAtMs;

    public BlindSpotLiveState() {
        this(null, 0.0f, false, false, false, 0L, 0L, 0L, null, 511, null);
    }

    public static /* synthetic */ BlindSpotLiveState copy$default(BlindSpotLiveState blindSpotLiveState, BlindSpotSide blindSpotSide, float f, boolean z, boolean z2, boolean z3, long j, long j2, long j3, BlindSpotSpeedSource blindSpotSpeedSource, int i, Object obj) {
        if ((i & 1) != 0) {
            blindSpotSide = blindSpotLiveState.activeSide;
        }
        if ((i & 2) != 0) {
            f = blindSpotLiveState.speedKmh;
        }
        if ((i & 4) != 0) {
            z = blindSpotLiveState.speedKnown;
        }
        if ((i & 8) != 0) {
            z2 = blindSpotLiveState.lowSpeedPipActive;
        }
        if ((i & 16) != 0) {
            z3 = blindSpotLiveState.hazardSuppressed;
        }
        if ((i & 32) != 0) {
            j = blindSpotLiveState.nextTickAtMs;
        }
        if ((i & 64) != 0) {
            j2 = blindSpotLiveState.turnSignalAtMs;
        }
        if ((i & 128) != 0) {
            j3 = blindSpotLiveState.lastLampOnMs;
        }
        if ((i & 256) != 0) {
            blindSpotSpeedSource = blindSpotLiveState.speedSource;
        }
        BlindSpotSpeedSource blindSpotSpeedSource2 = blindSpotSpeedSource;
        long j4 = j3;
        long j5 = j2;
        long j6 = j;
        boolean z4 = z3;
        boolean z5 = z;
        return blindSpotLiveState.copy(blindSpotSide, f, z5, z2, z4, j6, j5, j4, blindSpotSpeedSource2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BlindSpotSide getActiveSide() {
        return this.activeSide;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getSpeedKmh() {
        return this.speedKmh;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSpeedKnown() {
        return this.speedKnown;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getLowSpeedPipActive() {
        return this.lowSpeedPipActive;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHazardSuppressed() {
        return this.hazardSuppressed;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getNextTickAtMs() {
        return this.nextTickAtMs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getTurnSignalAtMs() {
        return this.turnSignalAtMs;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getLastLampOnMs() {
        return this.lastLampOnMs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final BlindSpotSpeedSource getSpeedSource() {
        return this.speedSource;
    }

    public final BlindSpotLiveState copy(BlindSpotSide activeSide, float speedKmh, boolean speedKnown, boolean lowSpeedPipActive, boolean hazardSuppressed, long nextTickAtMs, long turnSignalAtMs, long lastLampOnMs, BlindSpotSpeedSource speedSource) {
        Intrinsics.checkNotNullParameter(activeSide, "activeSide");
        Intrinsics.checkNotNullParameter(speedSource, "speedSource");
        return new BlindSpotLiveState(activeSide, speedKmh, speedKnown, lowSpeedPipActive, hazardSuppressed, nextTickAtMs, turnSignalAtMs, lastLampOnMs, speedSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlindSpotLiveState)) {
            return false;
        }
        BlindSpotLiveState blindSpotLiveState = (BlindSpotLiveState) other;
        return this.activeSide == blindSpotLiveState.activeSide && Float.compare(this.speedKmh, blindSpotLiveState.speedKmh) == 0 && this.speedKnown == blindSpotLiveState.speedKnown && this.lowSpeedPipActive == blindSpotLiveState.lowSpeedPipActive && this.hazardSuppressed == blindSpotLiveState.hazardSuppressed && this.nextTickAtMs == blindSpotLiveState.nextTickAtMs && this.turnSignalAtMs == blindSpotLiveState.turnSignalAtMs && this.lastLampOnMs == blindSpotLiveState.lastLampOnMs && this.speedSource == blindSpotLiveState.speedSource;
    }

    public int hashCode() {
        return (((((((((((((((this.activeSide.hashCode() * 31) + Float.hashCode(this.speedKmh)) * 31) + Boolean.hashCode(this.speedKnown)) * 31) + Boolean.hashCode(this.lowSpeedPipActive)) * 31) + Boolean.hashCode(this.hazardSuppressed)) * 31) + Long.hashCode(this.nextTickAtMs)) * 31) + Long.hashCode(this.turnSignalAtMs)) * 31) + Long.hashCode(this.lastLampOnMs)) * 31) + this.speedSource.hashCode();
    }

    public String toString() {
        return "BlindSpotLiveState(activeSide=" + this.activeSide + ", speedKmh=" + this.speedKmh + ", speedKnown=" + this.speedKnown + ", lowSpeedPipActive=" + this.lowSpeedPipActive + ", hazardSuppressed=" + this.hazardSuppressed + ", nextTickAtMs=" + this.nextTickAtMs + ", turnSignalAtMs=" + this.turnSignalAtMs + ", lastLampOnMs=" + this.lastLampOnMs + ", speedSource=" + this.speedSource + ")";
    }

    public BlindSpotLiveState(BlindSpotSide blindSpotSide, float f, boolean z, boolean z2, boolean z3, long j, long j2, long j3, BlindSpotSpeedSource blindSpotSpeedSource) {
        Intrinsics.checkNotNullParameter(blindSpotSide, "activeSide");
        Intrinsics.checkNotNullParameter(blindSpotSpeedSource, "speedSource");
        this.activeSide = blindSpotSide;
        this.speedKmh = f;
        this.speedKnown = z;
        this.lowSpeedPipActive = z2;
        this.hazardSuppressed = z3;
        this.nextTickAtMs = j;
        this.turnSignalAtMs = j2;
        this.lastLampOnMs = j3;
        this.speedSource = blindSpotSpeedSource;
    }

    public /* synthetic */ BlindSpotLiveState(BlindSpotSide blindSpotSide, float f, boolean z, boolean z2, boolean z3, long j, long j2, long j3, BlindSpotSpeedSource blindSpotSpeedSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? BlindSpotSide.NONE : blindSpotSide, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) == 0 ? z3 : false, (i & 32) != 0 ? 0L : j, (i & 64) != 0 ? 0L : j2, (i & 128) == 0 ? j3 : 0L, (i & 256) != 0 ? BlindSpotSpeedSource.NONE : blindSpotSpeedSource);
    }

    public final BlindSpotSide fpFetchLiveSide() {
        return this.activeSide;
    }

    public final float fpFetchVelKmh() {
        return this.speedKmh;
    }

    public final boolean fpFetchVelKnown() {
        return this.speedKnown;
    }

    public final boolean fpFetchLowVelPipLive() {
        return this.lowSpeedPipActive;
    }

    public final boolean fpFetchHazardSuppressed() {
        return this.hazardSuppressed;
    }

    public final long fpFetchUpcomingTickAtMs() {
        return this.nextTickAtMs;
    }

    public final long fpFetchTurnSignalAtMs() {
        return this.turnSignalAtMs;
    }

    public final long fpFetchFinalLampOnMs() {
        return this.lastLampOnMs;
    }

    public final BlindSpotSpeedSource fpFetchVelOrigin() {
        return this.speedSource;
    }
}
