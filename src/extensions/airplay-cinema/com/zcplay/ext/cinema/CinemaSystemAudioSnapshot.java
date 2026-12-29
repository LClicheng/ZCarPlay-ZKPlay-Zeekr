package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CinemaAudioPipeline.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaSystemAudioSnapshot;", "", "navigationActive", "", "priorityVoiceActive", "activeMediaTrackCount", "", "<init>", "(ZZI)V", "getNavigationActive", "()Z", "getPriorityVoiceActive", "getActiveMediaTrackCount", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CinemaSystemAudioSnapshot {
    private final int activeMediaTrackCount;
    private final boolean navigationActive;
    private final boolean priorityVoiceActive;

    public CinemaSystemAudioSnapshot() {
        this(false, false, 0, 7, null);
    }

    public static /* synthetic */ CinemaSystemAudioSnapshot copy$default(CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot, boolean z, boolean z2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = cinemaSystemAudioSnapshot.navigationActive;
        }
        if ((i2 & 2) != 0) {
            z2 = cinemaSystemAudioSnapshot.priorityVoiceActive;
        }
        if ((i2 & 4) != 0) {
            i = cinemaSystemAudioSnapshot.activeMediaTrackCount;
        }
        return cinemaSystemAudioSnapshot.copy(z, z2, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getNavigationActive() {
        return this.navigationActive;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPriorityVoiceActive() {
        return this.priorityVoiceActive;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getActiveMediaTrackCount() {
        return this.activeMediaTrackCount;
    }

    public final CinemaSystemAudioSnapshot copy(boolean navigationActive, boolean priorityVoiceActive, int activeMediaTrackCount) {
        return new CinemaSystemAudioSnapshot(navigationActive, priorityVoiceActive, activeMediaTrackCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CinemaSystemAudioSnapshot)) {
            return false;
        }
        CinemaSystemAudioSnapshot cinemaSystemAudioSnapshot = (CinemaSystemAudioSnapshot) other;
        return this.navigationActive == cinemaSystemAudioSnapshot.navigationActive && this.priorityVoiceActive == cinemaSystemAudioSnapshot.priorityVoiceActive && this.activeMediaTrackCount == cinemaSystemAudioSnapshot.activeMediaTrackCount;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.navigationActive) * 31) + Boolean.hashCode(this.priorityVoiceActive)) * 31) + Integer.hashCode(this.activeMediaTrackCount);
    }

    public String toString() {
        return "CinemaSystemAudioSnapshot(navigationActive=" + this.navigationActive + ", priorityVoiceActive=" + this.priorityVoiceActive + ", activeMediaTrackCount=" + this.activeMediaTrackCount + ")";
    }

    public CinemaSystemAudioSnapshot(boolean z, boolean z2, int i) {
        this.navigationActive = z;
        this.priorityVoiceActive = z2;
        this.activeMediaTrackCount = i;
    }

    public /* synthetic */ CinemaSystemAudioSnapshot(boolean z, boolean z2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? 0 : i);
    }

    public final boolean fpFetchNavLive() {
        return this.navigationActive;
    }

    public final boolean getPriorityVoiceActive() {
        return this.priorityVoiceActive;
    }

    public final int fpFetchLiveMediaTrackTally() {
        return this.activeMediaTrackCount;
    }
}
