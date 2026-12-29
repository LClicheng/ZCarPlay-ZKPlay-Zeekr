package com.zcplay.ext.blindspot;

import kotlin.Metadata;

/* JADX INFO: compiled from: BlindSpotSignalMonitor.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a<\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\bH\u0000¨\u0006\r"}, d2 = {"telemetrySpeedMpsToKmh", "", "speedMps", "pilotSpeedMpsToKmh", "selectBestBlindSpotSpeed", "Lcom/zcplay/ext/blindspot/ResolvedBlindSpotSpeed;", "telemetrySpeedKmh", "telemetryAtMs", "", "pilotSpeedKmh", "pilotAtMs", "nowMs", "freshWindowMs", BlindSpotExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotSignalMonitorKt {
    public static final float fpPilotVelMpsToKmh(float f) {
        return f * 3.6f;
    }

    public static final float fpTelemetryVelMpsToKmh(float f) {
        return f * 3.6f;
    }

    public static final ResolvedBlindSpotSpeed fpSelectBestSideZoneVel(float f, long j, float f2, long j2, long j3, long j4) {
        if (j > 0) {
            long j5 = j3 - j;
            if (0 <= j5 && j5 <= j4 && Math.abs(f) <= Float.MAX_VALUE && 0.0f <= f && f <= 350.0f) {
                return new ResolvedBlindSpotSpeed(f, BlindSpotSpeedSource.TELEMETRY);
            }
        }
        if (j2 <= 0) {
            return null;
        }
        long j6 = j3 - j2;
        if (0 > j6 || j6 > j4 || Math.abs(f2) > Float.MAX_VALUE || 0.0f > f2 || f2 > 350.0f) {
            return null;
        }
        return new ResolvedBlindSpotSpeed(f2, BlindSpotSpeedSource.PILOT);
    }
}
