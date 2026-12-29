package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RaceEngine.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a,\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0000\u001a\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0000¨\u0006\n"}, d2 = {"projectToGate", "Lkotlin/Pair;", "", "line", "Lcom/zcplay/ext/performance/GateLine;", "lat", "lon", "headingDeltaDeg", "a", "b", "ext-performance"}, k = SoundProfile.V8, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class RaceEngineKt {
    public static final Pair<Double, Double> fpOpProjectToGate(GateLine gateLine, double d, double d2) {
        Intrinsics.checkNotNullParameter(gateLine, "line");
        double radians = Math.toRadians(gateLine.getBearing());
        double dFpFetchLon = (d2 - gateLine.fpFetchLon()) * 111320.0d * Math.cos(Math.toRadians(gateLine.fpFetchLat()));
        double dFpFetchLat = (d - gateLine.fpFetchLat()) * 111320.0d;
        return TuplesKt.to(Double.valueOf((Math.sin(radians) * dFpFetchLon) + (Math.cos(radians) * dFpFetchLat)), Double.valueOf((dFpFetchLon * Math.cos(radians)) - (dFpFetchLat * Math.sin(radians))));
    }

    public static final double fpOpHeadingDeltaDeg(double d, double d2) {
        return Math.abs((((d - d2) + 540.0d) % 360.0d) - 180.0d);
    }
}
