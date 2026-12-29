package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DlnaMediaRenderer.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b.\b\u0080\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\nHÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003J\t\u00106\u001a\u00020\nHÆ\u0003J\t\u00107\u001a\u00020\fHÆ\u0003J\t\u00108\u001a\u00020\fHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\nHÆ\u0003J\t\u0010<\u001a\u00020\u0015HÆ\u0003J\t\u0010=\u001a\u00020\fHÆ\u0003J©\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\fHÆ\u0001J\u0013\u0010?\u001a\u00020\f2\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010A\u001a\u00020\nHÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001aR\u0011\u0010\u0013\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0016\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#¨\u0006C"}, d2 = {"Lcom/zcplay/ext/cinema/DlnaPlaybackSnapshot;", "", "state", "", "currentUri", "title", "durationMs", "", "positionMs", "volumePercent", "", "muted", "", "surroundEnabled", "airplayPort", "airplayListening", "mdnsActive", "mdnsStatus", "handshakeHint", "airplayConnections", "playbackSpeed", "", "canAdjustSpeed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIZZIZZLjava/lang/String;Ljava/lang/String;IFZ)V", "getState", "()Ljava/lang/String;", "getCurrentUri", "getTitle", "getDurationMs", "()J", "getPositionMs", "getVolumePercent", "()I", "getMuted", "()Z", "getSurroundEnabled", "getAirplayPort", "getAirplayListening", "getMdnsActive", "getMdnsStatus", "getHandshakeHint", "getAirplayConnections", "getPlaybackSpeed", "()F", "getCanAdjustSpeed", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "hashCode", "toString", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DlnaPlaybackSnapshot {
    private final int airplayConnections;
    private final boolean airplayListening;
    private final int airplayPort;
    private final boolean canAdjustSpeed;
    private final String currentUri;
    private final long durationMs;
    private final String handshakeHint;
    private final boolean mdnsActive;
    private final String mdnsStatus;
    private final boolean muted;
    private final float playbackSpeed;
    private final long positionMs;
    private final String state;
    private final boolean surroundEnabled;
    private final String title;
    private final int volumePercent;

    public static /* synthetic */ DlnaPlaybackSnapshot copy$default(DlnaPlaybackSnapshot dlnaPlaybackSnapshot, String str, String str2, String str3, long j, long j2, int i, boolean z, boolean z2, int i2, boolean z3, boolean z4, String str4, String str5, int i3, float f, boolean z5, int i4, Object obj) {
        String str6 = (i4 & 1) != 0 ? dlnaPlaybackSnapshot.state : str;
        return dlnaPlaybackSnapshot.copy(str6, (i4 & 2) != 0 ? dlnaPlaybackSnapshot.currentUri : str2, (i4 & 4) != 0 ? dlnaPlaybackSnapshot.title : str3, (i4 & 8) != 0 ? dlnaPlaybackSnapshot.durationMs : j, (i4 & 16) != 0 ? dlnaPlaybackSnapshot.positionMs : j2, (i4 & 32) != 0 ? dlnaPlaybackSnapshot.volumePercent : i, (i4 & 64) != 0 ? dlnaPlaybackSnapshot.muted : z, (i4 & 128) != 0 ? dlnaPlaybackSnapshot.surroundEnabled : z2, (i4 & 256) != 0 ? dlnaPlaybackSnapshot.airplayPort : i2, (i4 & 512) != 0 ? dlnaPlaybackSnapshot.airplayListening : z3, (i4 & 1024) != 0 ? dlnaPlaybackSnapshot.mdnsActive : z4, (i4 & 2048) != 0 ? dlnaPlaybackSnapshot.mdnsStatus : str4, (i4 & 4096) != 0 ? dlnaPlaybackSnapshot.handshakeHint : str5, (i4 & 8192) != 0 ? dlnaPlaybackSnapshot.airplayConnections : i3, (i4 & 16384) != 0 ? dlnaPlaybackSnapshot.playbackSpeed : f, (i4 & 32768) != 0 ? dlnaPlaybackSnapshot.canAdjustSpeed : z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getAirplayListening() {
        return this.airplayListening;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getMdnsActive() {
        return this.mdnsActive;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMdnsStatus() {
        return this.mdnsStatus;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getHandshakeHint() {
        return this.handshakeHint;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getAirplayConnections() {
        return this.airplayConnections;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final float getPlaybackSpeed() {
        return this.playbackSpeed;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getCanAdjustSpeed() {
        return this.canAdjustSpeed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentUri() {
        return this.currentUri;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getPositionMs() {
        return this.positionMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getVolumePercent() {
        return this.volumePercent;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getMuted() {
        return this.muted;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getSurroundEnabled() {
        return this.surroundEnabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getAirplayPort() {
        return this.airplayPort;
    }

    public final DlnaPlaybackSnapshot copy(String state, String currentUri, String title, long durationMs, long positionMs, int volumePercent, boolean muted, boolean surroundEnabled, int airplayPort, boolean airplayListening, boolean mdnsActive, String mdnsStatus, String handshakeHint, int airplayConnections, float playbackSpeed, boolean canAdjustSpeed) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(currentUri, "currentUri");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(mdnsStatus, "mdnsStatus");
        Intrinsics.checkNotNullParameter(handshakeHint, "handshakeHint");
        return new DlnaPlaybackSnapshot(state, currentUri, title, durationMs, positionMs, volumePercent, muted, surroundEnabled, airplayPort, airplayListening, mdnsActive, mdnsStatus, handshakeHint, airplayConnections, playbackSpeed, canAdjustSpeed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DlnaPlaybackSnapshot)) {
            return false;
        }
        DlnaPlaybackSnapshot dlnaPlaybackSnapshot = (DlnaPlaybackSnapshot) other;
        return Intrinsics.areEqual(this.state, dlnaPlaybackSnapshot.state) && Intrinsics.areEqual(this.currentUri, dlnaPlaybackSnapshot.currentUri) && Intrinsics.areEqual(this.title, dlnaPlaybackSnapshot.title) && this.durationMs == dlnaPlaybackSnapshot.durationMs && this.positionMs == dlnaPlaybackSnapshot.positionMs && this.volumePercent == dlnaPlaybackSnapshot.volumePercent && this.muted == dlnaPlaybackSnapshot.muted && this.surroundEnabled == dlnaPlaybackSnapshot.surroundEnabled && this.airplayPort == dlnaPlaybackSnapshot.airplayPort && this.airplayListening == dlnaPlaybackSnapshot.airplayListening && this.mdnsActive == dlnaPlaybackSnapshot.mdnsActive && Intrinsics.areEqual(this.mdnsStatus, dlnaPlaybackSnapshot.mdnsStatus) && Intrinsics.areEqual(this.handshakeHint, dlnaPlaybackSnapshot.handshakeHint) && this.airplayConnections == dlnaPlaybackSnapshot.airplayConnections && Float.compare(this.playbackSpeed, dlnaPlaybackSnapshot.playbackSpeed) == 0 && this.canAdjustSpeed == dlnaPlaybackSnapshot.canAdjustSpeed;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.state.hashCode() * 31) + this.currentUri.hashCode()) * 31) + this.title.hashCode()) * 31) + Long.hashCode(this.durationMs)) * 31) + Long.hashCode(this.positionMs)) * 31) + Integer.hashCode(this.volumePercent)) * 31) + Boolean.hashCode(this.muted)) * 31) + Boolean.hashCode(this.surroundEnabled)) * 31) + Integer.hashCode(this.airplayPort)) * 31) + Boolean.hashCode(this.airplayListening)) * 31) + Boolean.hashCode(this.mdnsActive)) * 31) + this.mdnsStatus.hashCode()) * 31) + this.handshakeHint.hashCode()) * 31) + Integer.hashCode(this.airplayConnections)) * 31) + Float.hashCode(this.playbackSpeed)) * 31) + Boolean.hashCode(this.canAdjustSpeed);
    }

    public String toString() {
        return "DlnaPlaybackSnapshot(state=" + this.state + ", currentUri=" + this.currentUri + ", title=" + this.title + ", durationMs=" + this.durationMs + ", positionMs=" + this.positionMs + ", volumePercent=" + this.volumePercent + ", muted=" + this.muted + ", surroundEnabled=" + this.surroundEnabled + ", airplayPort=" + this.airplayPort + ", airplayListening=" + this.airplayListening + ", mdnsActive=" + this.mdnsActive + ", mdnsStatus=" + this.mdnsStatus + ", handshakeHint=" + this.handshakeHint + ", airplayConnections=" + this.airplayConnections + ", playbackSpeed=" + this.playbackSpeed + ", canAdjustSpeed=" + this.canAdjustSpeed + ")";
    }

    public DlnaPlaybackSnapshot(String str, String str2, String str3, long j, long j2, int i, boolean z, boolean z2, int i2, boolean z3, boolean z4, String str4, String str5, int i3, float f, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "state");
        Intrinsics.checkNotNullParameter(str2, "currentUri");
        Intrinsics.checkNotNullParameter(str3, "title");
        Intrinsics.checkNotNullParameter(str4, "mdnsStatus");
        Intrinsics.checkNotNullParameter(str5, "handshakeHint");
        this.state = str;
        this.currentUri = str2;
        this.title = str3;
        this.durationMs = j;
        this.positionMs = j2;
        this.volumePercent = i;
        this.muted = z;
        this.surroundEnabled = z2;
        this.airplayPort = i2;
        this.airplayListening = z3;
        this.mdnsActive = z4;
        this.mdnsStatus = str4;
        this.handshakeHint = str5;
        this.airplayConnections = i3;
        this.playbackSpeed = f;
        this.canAdjustSpeed = z5;
    }

    public /* synthetic */ DlnaPlaybackSnapshot(String str, String str2, String str3, long j, long j2, int i, boolean z, boolean z2, int i2, boolean z3, boolean z4, String str4, String str5, int i3, float f, boolean z5, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, j2, i, z, z2, (i4 & 256) != 0 ? 7110 : i2, (i4 & 512) != 0 ? false : z3, (i4 & 1024) != 0 ? false : z4, (i4 & 2048) != 0 ? "" : str4, (i4 & 4096) != 0 ? "" : str5, (i4 & 8192) != 0 ? 0 : i3, (i4 & 16384) != 0 ? 1.0f : f, (i4 & 32768) != 0 ? false : z5);
    }

    public final String getState() {
        return this.state;
    }

    public final String fpFetchActiveUrl() {
        return this.currentUri;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final long getPositionMs() {
        return this.positionMs;
    }

    public final int fpFetchGainPercent() {
        return this.volumePercent;
    }

    public final boolean fpFetchMuted() {
        return this.muted;
    }

    public final boolean fpFetchSpatialEnabled() {
        return this.surroundEnabled;
    }

    public final int fpFetchAirplayEp() {
        return this.airplayPort;
    }

    public final boolean fpFetchAirplayListening() {
        return this.airplayListening;
    }

    public final boolean fpFetchMdnsLive() {
        return this.mdnsActive;
    }

    public final String fpFetchMdnsState() {
        return this.mdnsStatus;
    }

    public final String fpFetchHandshakeHint() {
        return this.handshakeHint;
    }

    public final int fpFetchAirplayConnections() {
        return this.airplayConnections;
    }

    public final float getPlaybackSpeed() {
        return this.playbackSpeed;
    }

    public final boolean fpFetchCanAdjustVel() {
        return this.canAdjustSpeed;
    }
}
