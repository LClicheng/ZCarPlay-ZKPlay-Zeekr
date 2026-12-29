package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CinemaAudioPipeline.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006!"}, d2 = {"Lcom/zcplay/ext/cinema/CarPlayAudioCoexistenceSnapshot;", "", "available", "", "carPlayMediaActive", "carPlayNavigationActive", "carPlayPriorityVoiceActive", "lastCarPlayNavEndedAtMs", "", "lastCarPlayMusicGrantedAtMs", "<init>", "(ZZZZJJ)V", "getAvailable", "()Z", "getCarPlayMediaActive", "getCarPlayNavigationActive", "getCarPlayPriorityVoiceActive", "getLastCarPlayNavEndedAtMs", "()J", "getLastCarPlayMusicGrantedAtMs", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CarPlayAudioCoexistenceSnapshot {
    private final boolean available;
    private final boolean carPlayMediaActive;
    private final boolean carPlayNavigationActive;
    private final boolean carPlayPriorityVoiceActive;
    private final long lastCarPlayMusicGrantedAtMs;
    private final long lastCarPlayNavEndedAtMs;

    public CarPlayAudioCoexistenceSnapshot() {
        this(false, false, false, false, 0L, 0L, 63, null);
    }

    public static /* synthetic */ CarPlayAudioCoexistenceSnapshot copy$default(CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot, boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = carPlayAudioCoexistenceSnapshot.available;
        }
        if ((i & 2) != 0) {
            z2 = carPlayAudioCoexistenceSnapshot.carPlayMediaActive;
        }
        if ((i & 4) != 0) {
            z3 = carPlayAudioCoexistenceSnapshot.carPlayNavigationActive;
        }
        if ((i & 8) != 0) {
            z4 = carPlayAudioCoexistenceSnapshot.carPlayPriorityVoiceActive;
        }
        if ((i & 16) != 0) {
            j = carPlayAudioCoexistenceSnapshot.lastCarPlayNavEndedAtMs;
        }
        if ((i & 32) != 0) {
            j2 = carPlayAudioCoexistenceSnapshot.lastCarPlayMusicGrantedAtMs;
        }
        long j3 = j2;
        long j4 = j;
        return carPlayAudioCoexistenceSnapshot.copy(z, z2, z3, z4, j4, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getCarPlayMediaActive() {
        return this.carPlayMediaActive;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getCarPlayNavigationActive() {
        return this.carPlayNavigationActive;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCarPlayPriorityVoiceActive() {
        return this.carPlayPriorityVoiceActive;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getLastCarPlayNavEndedAtMs() {
        return this.lastCarPlayNavEndedAtMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getLastCarPlayMusicGrantedAtMs() {
        return this.lastCarPlayMusicGrantedAtMs;
    }

    public final CarPlayAudioCoexistenceSnapshot copy(boolean available, boolean carPlayMediaActive, boolean carPlayNavigationActive, boolean carPlayPriorityVoiceActive, long lastCarPlayNavEndedAtMs, long lastCarPlayMusicGrantedAtMs) {
        return new CarPlayAudioCoexistenceSnapshot(available, carPlayMediaActive, carPlayNavigationActive, carPlayPriorityVoiceActive, lastCarPlayNavEndedAtMs, lastCarPlayMusicGrantedAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarPlayAudioCoexistenceSnapshot)) {
            return false;
        }
        CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot = (CarPlayAudioCoexistenceSnapshot) other;
        return this.available == carPlayAudioCoexistenceSnapshot.available && this.carPlayMediaActive == carPlayAudioCoexistenceSnapshot.carPlayMediaActive && this.carPlayNavigationActive == carPlayAudioCoexistenceSnapshot.carPlayNavigationActive && this.carPlayPriorityVoiceActive == carPlayAudioCoexistenceSnapshot.carPlayPriorityVoiceActive && this.lastCarPlayNavEndedAtMs == carPlayAudioCoexistenceSnapshot.lastCarPlayNavEndedAtMs && this.lastCarPlayMusicGrantedAtMs == carPlayAudioCoexistenceSnapshot.lastCarPlayMusicGrantedAtMs;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.available) * 31) + Boolean.hashCode(this.carPlayMediaActive)) * 31) + Boolean.hashCode(this.carPlayNavigationActive)) * 31) + Boolean.hashCode(this.carPlayPriorityVoiceActive)) * 31) + Long.hashCode(this.lastCarPlayNavEndedAtMs)) * 31) + Long.hashCode(this.lastCarPlayMusicGrantedAtMs);
    }

    public String toString() {
        return "CarPlayAudioCoexistenceSnapshot(available=" + this.available + ", carPlayMediaActive=" + this.carPlayMediaActive + ", carPlayNavigationActive=" + this.carPlayNavigationActive + ", carPlayPriorityVoiceActive=" + this.carPlayPriorityVoiceActive + ", lastCarPlayNavEndedAtMs=" + this.lastCarPlayNavEndedAtMs + ", lastCarPlayMusicGrantedAtMs=" + this.lastCarPlayMusicGrantedAtMs + ")";
    }

    public CarPlayAudioCoexistenceSnapshot(boolean z, boolean z2, boolean z3, boolean z4, long j, long j2) {
        this.available = z;
        this.carPlayMediaActive = z2;
        this.carPlayNavigationActive = z3;
        this.carPlayPriorityVoiceActive = z4;
        this.lastCarPlayNavEndedAtMs = j;
        this.lastCarPlayMusicGrantedAtMs = j2;
    }

    public /* synthetic */ CarPlayAudioCoexistenceSnapshot(boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? 0L : j, (i & 32) != 0 ? 0L : j2);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean fpFetchAutoStreamMediaLive() {
        return this.carPlayMediaActive;
    }

    public final boolean fpFetchAutoStreamNavLive() {
        return this.carPlayNavigationActive;
    }

    public final boolean fpFetchAutoStreamPrioritySpeechLive() {
        return this.carPlayPriorityVoiceActive;
    }

    public final long fpFetchFinalAutoStreamNavEndedAtMs() {
        return this.lastCarPlayNavEndedAtMs;
    }

    public final long fpFetchFinalAutoStreamTrackGrantedAtMs() {
        return this.lastCarPlayMusicGrantedAtMs;
    }
}
