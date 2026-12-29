package com.zcplay.plugin.sdk;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014JN\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014¨\u0006$"}, d2 = {"Lcom/zcplay/plugin/sdk/NavigationGuidance;", "", "icon", "", "roundaboutExit", "distanceMeters", "road", "", "remainingMeters", "", "remainingSeconds", "<init>", "(IIILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "getIcon", "()I", "getRoundaboutExit", "getDistanceMeters", "getRoad", "()Ljava/lang/String;", "getRemainingMeters", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRemainingSeconds", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(IIILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)Lcom/zcplay/plugin/sdk/NavigationGuidance;", "equals", "", "other", "hashCode", "toString", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NavigationGuidance {
    private final int distanceMeters;
    private final int icon;
    private final Long remainingMeters;
    private final Long remainingSeconds;
    private final String road;
    private final int roundaboutExit;

    public static /* synthetic */ NavigationGuidance copy$default(NavigationGuidance navigationGuidance, int i, int i2, int i3, String str, Long l, Long l2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = navigationGuidance.icon;
        }
        if ((i4 & 2) != 0) {
            i2 = navigationGuidance.roundaboutExit;
        }
        if ((i4 & 4) != 0) {
            i3 = navigationGuidance.distanceMeters;
        }
        if ((i4 & 8) != 0) {
            str = navigationGuidance.road;
        }
        if ((i4 & 16) != 0) {
            l = navigationGuidance.remainingMeters;
        }
        if ((i4 & 32) != 0) {
            l2 = navigationGuidance.remainingSeconds;
        }
        Long l3 = l;
        Long l4 = l2;
        return navigationGuidance.copy(i, i2, i3, str, l3, l4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRoundaboutExit() {
        return this.roundaboutExit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDistanceMeters() {
        return this.distanceMeters;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRoad() {
        return this.road;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getRemainingMeters() {
        return this.remainingMeters;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getRemainingSeconds() {
        return this.remainingSeconds;
    }

    public final NavigationGuidance copy(int icon, int roundaboutExit, int distanceMeters, String road, Long remainingMeters, Long remainingSeconds) {
        Intrinsics.checkNotNullParameter(road, "road");
        return new NavigationGuidance(icon, roundaboutExit, distanceMeters, road, remainingMeters, remainingSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationGuidance)) {
            return false;
        }
        NavigationGuidance navigationGuidance = (NavigationGuidance) other;
        return this.icon == navigationGuidance.icon && this.roundaboutExit == navigationGuidance.roundaboutExit && this.distanceMeters == navigationGuidance.distanceMeters && Intrinsics.areEqual(this.road, navigationGuidance.road) && Intrinsics.areEqual(this.remainingMeters, navigationGuidance.remainingMeters) && Intrinsics.areEqual(this.remainingSeconds, navigationGuidance.remainingSeconds);
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.icon) * 31) + Integer.hashCode(this.roundaboutExit)) * 31) + Integer.hashCode(this.distanceMeters)) * 31) + this.road.hashCode()) * 31;
        Long l = this.remainingMeters;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.remainingSeconds;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "NavigationGuidance(icon=" + this.icon + ", roundaboutExit=" + this.roundaboutExit + ", distanceMeters=" + this.distanceMeters + ", road=" + this.road + ", remainingMeters=" + this.remainingMeters + ", remainingSeconds=" + this.remainingSeconds + ")";
    }

    public NavigationGuidance(int i, int i2, int i3, String road, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(road, "road");
        this.icon = i;
        this.roundaboutExit = i2;
        this.distanceMeters = i3;
        this.road = road;
        this.remainingMeters = l;
        this.remainingSeconds = l2;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final int getRoundaboutExit() {
        return this.roundaboutExit;
    }

    public final int getDistanceMeters() {
        return this.distanceMeters;
    }

    public final String getRoad() {
        return this.road;
    }

    public final Long getRemainingMeters() {
        return this.remainingMeters;
    }

    public final Long getRemainingSeconds() {
        return this.remainingSeconds;
    }
}
