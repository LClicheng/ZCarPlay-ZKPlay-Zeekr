package com.shilapi.xcertplay.glance;

/* JADX INFO: compiled from: CarPlayGlance.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001d\u001a\u00020\u000fJ\u000e\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\rJ\u001e\u0010#\u001a\u00020\u00072\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010%\u001a\u00020&H\u0002J\n\u0010'\u001a\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u0017\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u0016R\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/shilapi/xcertplay/glance/CarPlayGlance;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "LANE_GUIDANCE_UPDATE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "route", "Lcom/shilapi/xcertplay/hud/RouteGuidanceState;", "song", "Lcom/shilapi/xcertplay/hud/ClusterSongState;", "connected", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "last", "Lcom/shilapi/xcertplay/glance/CarPlayGlance$Snapshot;", "listener", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getListener", "()Lkotlin/jvm/functions/Function1;", "setListener", "(Lkotlin/jvm/functions/Function1;)V", "laneListener", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/iap2/message/LaneGuidanceLane;", "getLaneListener", "setLaneListener", "loggedLanes", "snapshot", "onFrame", "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "setConnected", "next", "describeLanes", "lanes", "payload", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "publishLocked", "Snapshot", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayGlance {
    private static final int LANE_GUIDANCE_UPDATE = 20996;
    private static final java.lang.String TAG = "DiPlay-Lane";
    private static boolean connected;
    private static volatile kotlin.jvm.functions.Function1<? super java.util.List<com.shilapi.xcertplay.iap2.message.LaneGuidanceLane>, kotlin.Unit> laneListener;
    private static volatile kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot, kotlin.Unit> listener;
    private static java.util.List<com.shilapi.xcertplay.iap2.message.LaneGuidanceLane> loggedLanes;
    public static final com.shilapi.xcertplay.glance.CarPlayGlance INSTANCE = new com.shilapi.xcertplay.glance.CarPlayGlance();
    private static final com.shilapi.xcertplay.hud.RouteGuidanceState route = new com.shilapi.xcertplay.hud.RouteGuidanceState(null, 0, 0, false, 0, 31, null);
    private static final com.shilapi.xcertplay.hud.ClusterSongState song = new com.shilapi.xcertplay.hud.ClusterSongState();
    private static com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot last = new com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot(false, null, 0, 0, null, null, null, null, null, false, 1023, null);

    private CarPlayGlance() {
    }

    /* JADX INFO: compiled from: CarPlayGlance.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J|\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u00032\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0005HÖ\u0001J\t\u00102\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b \u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0013¨\u00063"}, d2 = {"Lcom/shilapi/xcertplay/glance/CarPlayGlance$Snapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "connected", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maneuverType", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "drivingSide", "distanceMeters", "road", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "arrivalEpochSeconds", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "remainingSeconds", "remainingMeters", "song", "playing", "<init>", "(ZLjava/lang/Integer;IILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Z)V", "getConnected", "()Z", "getManeuverType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDrivingSide", "()I", "getDistanceMeters", "getRoad", "()Ljava/lang/String;", "getArrivalEpochSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRemainingSeconds", "getRemainingMeters", "getSong", "getPlaying", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(ZLjava/lang/Integer;IILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Z)Lcom/shilapi/xcertplay/glance/CarPlayGlance$Snapshot;", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Snapshot {
        private final java.lang.Long arrivalEpochSeconds;
        private final boolean connected;
        private final int distanceMeters;
        private final int drivingSide;
        private final java.lang.Integer maneuverType;
        private final boolean playing;
        private final java.lang.Long remainingMeters;
        private final java.lang.Long remainingSeconds;
        private final java.lang.String road;
        private final java.lang.String song;

        public Snapshot() {
            this(false, null, 0, 0, null, null, null, null, null, false, 1023, null);
        }

        public static /* synthetic */ com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot copy$default(com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot snapshot, boolean z, java.lang.Integer num, int i, int i2, java.lang.String str, java.lang.Long l, java.lang.Long l2, java.lang.Long l3, java.lang.String str2, boolean z2, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                z = snapshot.connected;
            }
            if ((i3 & 2) != 0) {
                num = snapshot.maneuverType;
            }
            if ((i3 & 4) != 0) {
                i = snapshot.drivingSide;
            }
            if ((i3 & 8) != 0) {
                i2 = snapshot.distanceMeters;
            }
            if ((i3 & 16) != 0) {
                str = snapshot.road;
            }
            if ((i3 & 32) != 0) {
                l = snapshot.arrivalEpochSeconds;
            }
            if ((i3 & 64) != 0) {
                l2 = snapshot.remainingSeconds;
            }
            if ((i3 & 128) != 0) {
                l3 = snapshot.remainingMeters;
            }
            if ((i3 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0) {
                str2 = snapshot.song;
            }
            if ((i3 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0) {
                z2 = snapshot.playing;
            }
            java.lang.String str3 = str2;
            boolean z3 = z2;
            java.lang.Long l4 = l2;
            java.lang.Long l5 = l3;
            java.lang.String str4 = str;
            java.lang.Long l6 = l;
            return snapshot.copy(z, num, i, i2, str4, l6, l4, l5, str3, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getConnected() {
            return this.connected;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getPlaying() {
            return this.playing;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.Integer getManeuverType() {
            return this.maneuverType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getDrivingSide() {
            return this.drivingSide;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getDistanceMeters() {
            return this.distanceMeters;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final java.lang.String getRoad() {
            return this.road;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final java.lang.Long getArrivalEpochSeconds() {
            return this.arrivalEpochSeconds;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final java.lang.Long getRemainingSeconds() {
            return this.remainingSeconds;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final java.lang.Long getRemainingMeters() {
            return this.remainingMeters;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final java.lang.String getSong() {
            return this.song;
        }

        public final com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot copy(boolean connected, java.lang.Integer maneuverType, int drivingSide, int distanceMeters, java.lang.String road, java.lang.Long arrivalEpochSeconds, java.lang.Long remainingSeconds, java.lang.Long remainingMeters, java.lang.String song, boolean playing) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(road, "road");
            return new com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot(connected, maneuverType, drivingSide, distanceMeters, road, arrivalEpochSeconds, remainingSeconds, remainingMeters, song, playing);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot)) {
                return false;
            }
            com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot snapshot = (com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot) other;
            return this.connected == snapshot.connected && kotlin.jvm.internal.Intrinsics.areEqual(this.maneuverType, snapshot.maneuverType) && this.drivingSide == snapshot.drivingSide && this.distanceMeters == snapshot.distanceMeters && kotlin.jvm.internal.Intrinsics.areEqual(this.road, snapshot.road) && kotlin.jvm.internal.Intrinsics.areEqual(this.arrivalEpochSeconds, snapshot.arrivalEpochSeconds) && kotlin.jvm.internal.Intrinsics.areEqual(this.remainingSeconds, snapshot.remainingSeconds) && kotlin.jvm.internal.Intrinsics.areEqual(this.remainingMeters, snapshot.remainingMeters) && kotlin.jvm.internal.Intrinsics.areEqual(this.song, snapshot.song) && this.playing == snapshot.playing;
        }

        public int hashCode() {
            int iHashCode = java.lang.Boolean.hashCode(this.connected) * 31;
            java.lang.Integer num = this.maneuverType;
            int iHashCode2 = (((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + java.lang.Integer.hashCode(this.drivingSide)) * 31) + java.lang.Integer.hashCode(this.distanceMeters)) * 31) + this.road.hashCode()) * 31;
            java.lang.Long l = this.arrivalEpochSeconds;
            int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
            java.lang.Long l2 = this.remainingSeconds;
            int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
            java.lang.Long l3 = this.remainingMeters;
            int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
            java.lang.String str = this.song;
            return ((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31) + java.lang.Boolean.hashCode(this.playing);
        }

        public java.lang.String toString() {
            return "Snapshot(connected=" + this.connected + ", maneuverType=" + this.maneuverType + ", drivingSide=" + this.drivingSide + ", distanceMeters=" + this.distanceMeters + ", road=" + this.road + ", arrivalEpochSeconds=" + this.arrivalEpochSeconds + ", remainingSeconds=" + this.remainingSeconds + ", remainingMeters=" + this.remainingMeters + ", song=" + this.song + ", playing=" + this.playing + ")";
        }

        public Snapshot(boolean z, java.lang.Integer num, int i, int i2, java.lang.String str, java.lang.Long l, java.lang.Long l2, java.lang.Long l3, java.lang.String str2, boolean z2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "road");
            this.connected = z;
            this.maneuverType = num;
            this.drivingSide = i;
            this.distanceMeters = i2;
            this.road = str;
            this.arrivalEpochSeconds = l;
            this.remainingSeconds = l2;
            this.remainingMeters = l3;
            this.song = str2;
            this.playing = z2;
        }

        public final boolean fpFetchConnected() {
            return this.connected;
        }

        public final java.lang.Integer getManeuverType() {
            return this.maneuverType;
        }

        public final int fpFetchDrivingSide() {
            return this.drivingSide;
        }

        public final int getDistanceMeters() {
            return this.distanceMeters;
        }

        public /* synthetic */ Snapshot(boolean z, java.lang.Integer num, int i, int i2, java.lang.String str, java.lang.Long l, java.lang.Long l2, java.lang.Long l3, java.lang.String str2, boolean z2, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? null : num, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str, (i3 & 32) != 0 ? null : l, (i3 & 64) != 0 ? null : l2, (i3 & 128) != 0 ? null : l3, (i3 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? null : str2, (i3 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? false : z2);
        }

        public final java.lang.String getRoad() {
            return this.road;
        }

        public final java.lang.Long fpFetchArrivalEpochSeconds() {
            return this.arrivalEpochSeconds;
        }

        public final java.lang.Long getRemainingSeconds() {
            return this.remainingSeconds;
        }

        public final java.lang.Long getRemainingMeters() {
            return this.remainingMeters;
        }

        public final java.lang.String fpFetchSong() {
            return this.song;
        }

        public final boolean getPlaying() {
            return this.playing;
        }
    }

    public final kotlin.jvm.functions.Function1<com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot, kotlin.Unit> getListener() {
        return listener;
    }

    public final void setListener(kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot, kotlin.Unit> function1) {
        listener = function1;
    }

    public final void fpAssignLaneSink(kotlin.jvm.functions.Function1<? super java.util.List<com.shilapi.xcertplay.iap2.message.LaneGuidanceLane>, kotlin.Unit> function1) {
        laneListener = function1;
    }

    public final kotlin.jvm.functions.Function1<java.util.List<com.shilapi.xcertplay.iap2.message.LaneGuidanceLane>, kotlin.Unit> fpFetchLaneSink() {
        return laneListener;
    }

    public final com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot snapshot() {
        kotlin.Pair pair;
        kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot, kotlin.Unit> function1;
        synchronized (this) {
            pair = kotlin.TuplesKt.to(INSTANCE.fpOpPublishLocked(), last);
        }
        com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot snapshot = (com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot) pair.component1();
        com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot snapshot2 = (com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot) pair.component2();
        if (snapshot != null && (function1 = listener) != null) {
            function1.invoke(snapshot);
        }
        return snapshot2;
    }

    public final void onFrame(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame) {
        java.lang.Object obj;
        com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot snapshotFpOpPublishLocked;
        kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot, kotlin.Unit> function1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        if (frame.getMessageId() == LANE_GUIDANCE_UPDATE) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.glance.CarPlayGlance carPlayGlance = this;
                obj = kotlin.Result.constructor-impl(com.shilapi.xcertplay.iap2.message.Iap2LaneGuidance.INSTANCE.parse(frame.getPayload()));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.util.List listEmptyList = kotlin.collections.CollectionsKt.emptyList();
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = listEmptyList;
            }
            java.util.List<com.shilapi.xcertplay.iap2.message.LaneGuidanceLane> list = (java.util.List) obj;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(list, loggedLanes)) {
                loggedLanes = list;
                com.shilapi.xcertplay.DiagnosticLog.i(TAG, "0x5204 " + fpOpDescribeLanes(list, frame.getPayload()));
            }
            kotlin.jvm.functions.Function1<? super java.util.List<com.shilapi.xcertplay.iap2.message.LaneGuidanceLane>, kotlin.Unit> function2 = laneListener;
            if (function2 != null) {
                function2.invoke(list);
                return;
            }
            return;
        }
        synchronized (this) {
            int messageId = frame.getMessageId();
            if (messageId == 20481) {
                try {
                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(song.accept(frame));
                } catch (java.lang.Throwable th2) {
                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                }
                snapshotFpOpPublishLocked = INSTANCE.fpOpPublishLocked();
                if (snapshotFpOpPublishLocked != null) {
                    return;
                } else {
                    return;
                }
            }
            if (messageId == 20993 || messageId == 20994) {
                try {
                    kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(route.accept(frame.getMessageId(), frame.getPayload()));
                } catch (java.lang.Throwable th3) {
                    kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
                }
                snapshotFpOpPublishLocked = INSTANCE.fpOpPublishLocked();
                if (snapshotFpOpPublishLocked != null || (function1 = listener) == null) {
                    return;
                }
                function1.invoke(snapshotFpOpPublishLocked);
                return;
            }
            return;
            throw th;
        }
    }

    public final void fpAssignConnected(boolean z) {
        kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot, kotlin.Unit> function1;
        synchronized (this) {
            if (connected == z) {
                return;
            }
            com.shilapi.xcertplay.glance.CarPlayGlance carPlayGlance = INSTANCE;
            connected = z;
            if (!z) {
                route.clear();
                song.clear();
            }
            com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot snapshotFpOpPublishLocked = carPlayGlance.fpOpPublishLocked();
            if (snapshotFpOpPublishLocked == null || (function1 = listener) == null) {
                return;
            }
            function1.invoke(snapshotFpOpPublishLocked);
        }
    }

    private final java.lang.String fpOpDescribeLanes(java.util.List<com.shilapi.xcertplay.iap2.message.LaneGuidanceLane> list, byte[] bArr) {
        if (list.isEmpty()) {
            return "lane strip cleared";
        }
        java.lang.String strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(list, "; ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.glance.CarPlayGlance$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.glance.CarPlayGlance.describeLanes$lambda$9((com.shilapi.xcertplay.iap2.message.LaneGuidanceLane) obj);
            }
        }, 30, (java.lang.Object) null);
        return "lanes=" + list.size() + " [" + strJoinToString$default + "] raw=" + kotlin.collections.ArraysKt.joinToString$default(bArr, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.glance.CarPlayGlance$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.glance.CarPlayGlance.describeLanes$lambda$10(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence describeLanes$lambda$9(com.shilapi.xcertplay.iap2.message.LaneGuidanceLane laneGuidanceLane) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(laneGuidanceLane, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return "i=" + laneGuidanceLane.getIndex() + " st=" + laneGuidanceLane.getStatus() + " a=" + laneGuidanceLane.fpFetchAngle() + " h=" + laneGuidanceLane.fpFetchHighlightAngle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence describeLanes$lambda$10(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot fpOpPublishLocked() {
        com.shilapi.xcertplay.hud.AppleRouteManeuver appleRouteManeuverFpActiveApple = route.fpActiveApple();
        com.shilapi.xcertplay.hud.ClusterSong last2 = song.getLast();
        boolean z = connected;
        java.lang.Integer numValueOf = appleRouteManeuverFpActiveApple != null ? java.lang.Integer.valueOf(appleRouteManeuverFpActiveApple.getType()) : null;
        int iFpFetchDrivingSide = appleRouteManeuverFpActiveApple != null ? appleRouteManeuverFpActiveApple.fpFetchDrivingSide() : 0;
        int distanceMeters = appleRouteManeuverFpActiveApple != null ? appleRouteManeuverFpActiveApple.getDistanceMeters() : 0;
        java.lang.String road = appleRouteManeuverFpActiveApple != null ? appleRouteManeuverFpActiveApple.getRoad() : null;
        if (road == null) {
            road = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot snapshot = new com.shilapi.xcertplay.glance.CarPlayGlance.Snapshot(z, numValueOf, iFpFetchDrivingSide, distanceMeters, road, appleRouteManeuverFpActiveApple != null ? appleRouteManeuverFpActiveApple.fpFetchArrivalEpochSeconds() : null, appleRouteManeuverFpActiveApple != null ? appleRouteManeuverFpActiveApple.getRemainingSeconds() : null, appleRouteManeuverFpActiveApple != null ? appleRouteManeuverFpActiveApple.getRemainingMeters() : null, last2 != null ? last2.getText() : null, last2 != null ? last2.getPlaying() : false);
        if (kotlin.jvm.internal.Intrinsics.areEqual(snapshot, last)) {
            return null;
        }
        last = snapshot;
        return snapshot;
    }
}
