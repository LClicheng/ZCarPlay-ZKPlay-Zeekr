package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BlindSpotSignalMonitor.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006#"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotStateConfig;", "", "holdMs", "", "hazardShieldEnabled", "", "lowSpeedPipEnabled", "pipMaxSpeedKmh", "", "leftCameraConfigured", "rightCameraConfigured", "<init>", "(JZZFZZ)V", "getHoldMs", "()J", "getHazardShieldEnabled", "()Z", "getLowSpeedPipEnabled", "getPipMaxSpeedKmh", "()F", "getLeftCameraConfigured", "getRightCameraConfigured", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BlindSpotStateConfig {
    private final boolean hazardShieldEnabled;
    private final long holdMs;
    private final boolean leftCameraConfigured;
    private final boolean lowSpeedPipEnabled;
    private final float pipMaxSpeedKmh;
    private final boolean rightCameraConfigured;

    public BlindSpotStateConfig() {
        this(0L, false, false, 0.0f, false, false, 63, null);
    }

    public static /* synthetic */ BlindSpotStateConfig copy$default(BlindSpotStateConfig blindSpotStateConfig, long j, boolean z, boolean z2, float f, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            j = blindSpotStateConfig.holdMs;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            z = blindSpotStateConfig.hazardShieldEnabled;
        }
        boolean z5 = z;
        if ((i & 4) != 0) {
            z2 = blindSpotStateConfig.lowSpeedPipEnabled;
        }
        boolean z6 = z2;
        if ((i & 8) != 0) {
            f = blindSpotStateConfig.pipMaxSpeedKmh;
        }
        float f2 = f;
        if ((i & 16) != 0) {
            z3 = blindSpotStateConfig.leftCameraConfigured;
        }
        boolean z7 = z3;
        if ((i & 32) != 0) {
            z4 = blindSpotStateConfig.rightCameraConfigured;
        }
        return blindSpotStateConfig.copy(j2, z5, z6, f2, z7, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getHoldMs() {
        return this.holdMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHazardShieldEnabled() {
        return this.hazardShieldEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getLowSpeedPipEnabled() {
        return this.lowSpeedPipEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getPipMaxSpeedKmh() {
        return this.pipMaxSpeedKmh;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getLeftCameraConfigured() {
        return this.leftCameraConfigured;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getRightCameraConfigured() {
        return this.rightCameraConfigured;
    }

    public final BlindSpotStateConfig copy(long holdMs, boolean hazardShieldEnabled, boolean lowSpeedPipEnabled, float pipMaxSpeedKmh, boolean leftCameraConfigured, boolean rightCameraConfigured) {
        return new BlindSpotStateConfig(holdMs, hazardShieldEnabled, lowSpeedPipEnabled, pipMaxSpeedKmh, leftCameraConfigured, rightCameraConfigured);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlindSpotStateConfig)) {
            return false;
        }
        BlindSpotStateConfig blindSpotStateConfig = (BlindSpotStateConfig) other;
        return this.holdMs == blindSpotStateConfig.holdMs && this.hazardShieldEnabled == blindSpotStateConfig.hazardShieldEnabled && this.lowSpeedPipEnabled == blindSpotStateConfig.lowSpeedPipEnabled && Float.compare(this.pipMaxSpeedKmh, blindSpotStateConfig.pipMaxSpeedKmh) == 0 && this.leftCameraConfigured == blindSpotStateConfig.leftCameraConfigured && this.rightCameraConfigured == blindSpotStateConfig.rightCameraConfigured;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.holdMs) * 31) + Boolean.hashCode(this.hazardShieldEnabled)) * 31) + Boolean.hashCode(this.lowSpeedPipEnabled)) * 31) + Float.hashCode(this.pipMaxSpeedKmh)) * 31) + Boolean.hashCode(this.leftCameraConfigured)) * 31) + Boolean.hashCode(this.rightCameraConfigured);
    }

    public String toString() {
        return "BlindSpotStateConfig(holdMs=" + this.holdMs + ", hazardShieldEnabled=" + this.hazardShieldEnabled + ", lowSpeedPipEnabled=" + this.lowSpeedPipEnabled + ", pipMaxSpeedKmh=" + this.pipMaxSpeedKmh + ", leftCameraConfigured=" + this.leftCameraConfigured + ", rightCameraConfigured=" + this.rightCameraConfigured + ")";
    }

    public BlindSpotStateConfig(long j, boolean z, boolean z2, float f, boolean z3, boolean z4) {
        this.holdMs = j;
        this.hazardShieldEnabled = z;
        this.lowSpeedPipEnabled = z2;
        this.pipMaxSpeedKmh = f;
        this.leftCameraConfigured = z3;
        this.rightCameraConfigured = z4;
    }

    public /* synthetic */ BlindSpotStateConfig(long j, boolean z, boolean z2, float f, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? BlindSpotPrefs.DEFAULT_HOLD_MS : j, (i & 2) != 0 ? true : z, (i & 4) != 0 ? true : z2, (i & 8) != 0 ? 10.0f : f, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4);
    }

    public final long fpFetchHoldMs() {
        return this.holdMs;
    }

    public final boolean fpFetchHazardShieldEnabled() {
        return this.hazardShieldEnabled;
    }

    public final boolean fpFetchLowVelPipEnabled() {
        return this.lowSpeedPipEnabled;
    }

    public final float fpFetchPipMaxVelKmh() {
        return this.pipMaxSpeedKmh;
    }

    public final boolean fpFetchLhLensConfigured() {
        return this.leftCameraConfigured;
    }

    public final boolean fpFetchRhLensConfigured() {
        return this.rightCameraConfigured;
    }
}
