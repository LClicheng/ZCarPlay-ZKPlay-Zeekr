package com.zcplay.ext.megaphone;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MegaphoneRuntime.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneSnapshot;", "", "state", "Lcom/zcplay/ext/megaphone/MegaphoneState;", "levelPercent", "", "routeSummary", "", "volume", "boost", "<init>", "(Lcom/zcplay/ext/megaphone/MegaphoneState;ILjava/lang/String;II)V", "getState", "()Lcom/zcplay/ext/megaphone/MegaphoneState;", "getLevelPercent", "()I", "getRouteSummary", "()Ljava/lang/String;", "getVolume", "getBoost", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final /* data */ class MegaphoneSnapshot {
    private final int boost;
    private final int levelPercent;
    private final String routeSummary;
    private final MegaphoneState state;
    private final int volume;

    public static /* synthetic */ MegaphoneSnapshot copy$default(MegaphoneSnapshot megaphoneSnapshot, MegaphoneState megaphoneState, int i, String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            megaphoneState = megaphoneSnapshot.state;
        }
        if ((i4 & 2) != 0) {
            i = megaphoneSnapshot.levelPercent;
        }
        if ((i4 & 4) != 0) {
            str = megaphoneSnapshot.routeSummary;
        }
        if ((i4 & 8) != 0) {
            i2 = megaphoneSnapshot.volume;
        }
        if ((i4 & 16) != 0) {
            i3 = megaphoneSnapshot.boost;
        }
        int i5 = i3;
        String str2 = str;
        return megaphoneSnapshot.copy(megaphoneState, i, str2, i2, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MegaphoneState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLevelPercent() {
        return this.levelPercent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRouteSummary() {
        return this.routeSummary;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getVolume() {
        return this.volume;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getBoost() {
        return this.boost;
    }

    public final MegaphoneSnapshot copy(MegaphoneState state, int levelPercent, String routeSummary, int volume, int boost) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(routeSummary, "routeSummary");
        return new MegaphoneSnapshot(state, levelPercent, routeSummary, volume, boost);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MegaphoneSnapshot)) {
            return false;
        }
        MegaphoneSnapshot megaphoneSnapshot = (MegaphoneSnapshot) other;
        return this.state == megaphoneSnapshot.state && this.levelPercent == megaphoneSnapshot.levelPercent && Intrinsics.areEqual(this.routeSummary, megaphoneSnapshot.routeSummary) && this.volume == megaphoneSnapshot.volume && this.boost == megaphoneSnapshot.boost;
    }

    public int hashCode() {
        return (((((((this.state.hashCode() * 31) + Integer.hashCode(this.levelPercent)) * 31) + this.routeSummary.hashCode()) * 31) + Integer.hashCode(this.volume)) * 31) + Integer.hashCode(this.boost);
    }

    public String toString() {
        return "MegaphoneSnapshot(state=" + this.state + ", levelPercent=" + this.levelPercent + ", routeSummary=" + this.routeSummary + ", volume=" + this.volume + ", boost=" + this.boost + ")";
    }

    public MegaphoneSnapshot(MegaphoneState megaphoneState, int i, String str, int i2, int i3) {
        Intrinsics.checkNotNullParameter(megaphoneState, "state");
        Intrinsics.checkNotNullParameter(str, "routeSummary");
        this.state = megaphoneState;
        this.levelPercent = i;
        this.routeSummary = str;
        this.volume = i2;
        this.boost = i3;
    }

    public final MegaphoneState getState() {
        return this.state;
    }

    public final int fpFetchTierPercent() {
        return this.levelPercent;
    }

    public final String fpFetchCourseBrief() {
        return this.routeSummary;
    }

    public final int getVolume() {
        return this.volume;
    }

    public final int getBoost() {
        return this.boost;
    }
}
