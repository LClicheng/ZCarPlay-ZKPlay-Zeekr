package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationPlayback.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/media/NavigationPlaybackSnapshot;", "", "active", "", "legacyStreamType", "", "priorityVoiceActive", "<init>", "(ZLjava/lang/Integer;Z)V", "getActive", "()Z", "getLegacyStreamType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPriorityVoiceActive", "component1", "component2", "component3", "copy", "(ZLjava/lang/Integer;Z)Lcom/shilapi/xcertplay/media/NavigationPlaybackSnapshot;", "equals", "other", "hashCode", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final /* data */ class NavigationPlaybackSnapshot {
    private final boolean active;
    private final Integer legacyStreamType;
    private final boolean priorityVoiceActive;

    public static /* synthetic */ NavigationPlaybackSnapshot copy$default(NavigationPlaybackSnapshot navigationPlaybackSnapshot, boolean z, Integer num, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = navigationPlaybackSnapshot.active;
        }
        if ((i & 2) != 0) {
            num = navigationPlaybackSnapshot.legacyStreamType;
        }
        if ((i & 4) != 0) {
            z2 = navigationPlaybackSnapshot.priorityVoiceActive;
        }
        return navigationPlaybackSnapshot.copy(z, num, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getLegacyStreamType() {
        return this.legacyStreamType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getPriorityVoiceActive() {
        return this.priorityVoiceActive;
    }

    public final NavigationPlaybackSnapshot copy(boolean active, Integer legacyStreamType, boolean priorityVoiceActive) {
        return new NavigationPlaybackSnapshot(active, legacyStreamType, priorityVoiceActive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationPlaybackSnapshot)) {
            return false;
        }
        NavigationPlaybackSnapshot navigationPlaybackSnapshot = (NavigationPlaybackSnapshot) other;
        return this.active == navigationPlaybackSnapshot.active && Intrinsics.areEqual(this.legacyStreamType, navigationPlaybackSnapshot.legacyStreamType) && this.priorityVoiceActive == navigationPlaybackSnapshot.priorityVoiceActive;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.active) * 31;
        Integer num = this.legacyStreamType;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.priorityVoiceActive);
    }

    public String toString() {
        return "NavigationPlaybackSnapshot(active=" + this.active + ", legacyStreamType=" + this.legacyStreamType + ", priorityVoiceActive=" + this.priorityVoiceActive + ")";
    }

    public NavigationPlaybackSnapshot(boolean z, Integer num, boolean z2) {
        this.active = z;
        this.legacyStreamType = num;
        this.priorityVoiceActive = z2;
    }

    public /* synthetic */ NavigationPlaybackSnapshot(boolean z, Integer num, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, num, (i & 4) != 0 ? false : z2);
    }

    public final boolean getActive() {
        return this.active;
    }

    public final Integer getLegacyStreamType() {
        return this.legacyStreamType;
    }

    public final boolean getPriorityVoiceActive() {
        return this.priorityVoiceActive;
    }
}
