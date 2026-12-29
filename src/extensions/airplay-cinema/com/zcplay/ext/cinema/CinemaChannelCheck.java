package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaChannelHealth.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaChannelCheck;", "", "reachable", "", "label", "", "checkedAt", "", "<init>", "(ZLjava/lang/String;J)V", "getReachable", "()Z", "getLabel", "()Ljava/lang/String;", "getCheckedAt", "()J", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CinemaChannelCheck {
    private final long checkedAt;
    private final String label;
    private final boolean reachable;

    public static /* synthetic */ CinemaChannelCheck copy$default(CinemaChannelCheck cinemaChannelCheck, boolean z, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            z = cinemaChannelCheck.reachable;
        }
        if ((i & 2) != 0) {
            str = cinemaChannelCheck.label;
        }
        if ((i & 4) != 0) {
            j = cinemaChannelCheck.checkedAt;
        }
        return cinemaChannelCheck.copy(z, str, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getReachable() {
        return this.reachable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCheckedAt() {
        return this.checkedAt;
    }

    public final CinemaChannelCheck copy(boolean reachable, String label, long checkedAt) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new CinemaChannelCheck(reachable, label, checkedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CinemaChannelCheck)) {
            return false;
        }
        CinemaChannelCheck cinemaChannelCheck = (CinemaChannelCheck) other;
        return this.reachable == cinemaChannelCheck.reachable && Intrinsics.areEqual(this.label, cinemaChannelCheck.label) && this.checkedAt == cinemaChannelCheck.checkedAt;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.reachable) * 31) + this.label.hashCode()) * 31) + Long.hashCode(this.checkedAt);
    }

    public String toString() {
        return "CinemaChannelCheck(reachable=" + this.reachable + ", label=" + this.label + ", checkedAt=" + this.checkedAt + ")";
    }

    public CinemaChannelCheck(boolean z, String str, long j) {
        Intrinsics.checkNotNullParameter(str, "label");
        this.reachable = z;
        this.label = str;
        this.checkedAt = j;
    }

    public final boolean fpFetchReachable() {
        return this.reachable;
    }

    public final String getLabel() {
        return this.label;
    }

    public /* synthetic */ CinemaChannelCheck(boolean z, String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, (i & 4) != 0 ? System.currentTimeMillis() : j);
    }

    public final long fpFetchCheckedAt() {
        return this.checkedAt;
    }
}
