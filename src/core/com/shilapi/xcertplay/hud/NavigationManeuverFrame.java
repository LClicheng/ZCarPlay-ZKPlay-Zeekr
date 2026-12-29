package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: NavigationManeuverFrame.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\b\u0018\u0000  2\u00020\u0001:\u0001 B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/hud/NavigationManeuverFrame;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "icon", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "roundaboutExit", "distanceMeters", "road", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "routeRemainingMeters", "routeRemainingSeconds", "<init>", "(IIILjava/lang/String;II)V", "getIcon", "()I", "getRoundaboutExit", "getDistanceMeters", "getRoad", "()Ljava/lang/String;", "getRouteRemainingMeters", "getRouteRemainingSeconds", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NavigationManeuverFrame {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.hud.NavigationManeuverFrame.Companion INSTANCE = new com.shilapi.xcertplay.hud.NavigationManeuverFrame.Companion(null);
    private static final int DESTINATION = 15;
    private static final int LEFT = 2;
    private static final int RIGHT = 3;
    private static final int ROUNDABOUT_ENTER = 11;
    private static final int ROUNDABOUT_ENTER_CLOCKWISE = 17;
    private static final int ROUNDABOUT_EXIT = 12;
    private static final int ROUNDABOUT_EXIT_CLOCKWISE = 18;
    private static final int SHARP_LEFT = 6;
    private static final int SHARP_RIGHT = 7;
    private static final int SLIGHT_LEFT = 4;
    private static final int SLIGHT_RIGHT = 5;
    private static final int STRAIGHT = 9;
    private static final int U_TURN_LEFT = 8;
    private static final int U_TURN_RIGHT = 19;
    private final int distanceMeters;
    private final int icon;
    private final java.lang.String road;
    private final int roundaboutExit;
    private final int routeRemainingMeters;
    private final int routeRemainingSeconds;

    public static /* synthetic */ com.shilapi.xcertplay.hud.NavigationManeuverFrame copy$default(com.shilapi.xcertplay.hud.NavigationManeuverFrame navigationManeuverFrame, int i, int i2, int i3, java.lang.String str, int i4, int i5, int i6, java.lang.Object obj) {
        if ((i6 & 1) != 0) {
            i = navigationManeuverFrame.icon;
        }
        if ((i6 & 2) != 0) {
            i2 = navigationManeuverFrame.roundaboutExit;
        }
        if ((i6 & 4) != 0) {
            i3 = navigationManeuverFrame.distanceMeters;
        }
        if ((i6 & 8) != 0) {
            str = navigationManeuverFrame.road;
        }
        if ((i6 & 16) != 0) {
            i4 = navigationManeuverFrame.routeRemainingMeters;
        }
        if ((i6 & 32) != 0) {
            i5 = navigationManeuverFrame.routeRemainingSeconds;
        }
        int i7 = i4;
        int i8 = i5;
        return navigationManeuverFrame.copy(i, i2, i3, str, i7, i8);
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
    public final java.lang.String getRoad() {
        return this.road;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRouteRemainingMeters() {
        return this.routeRemainingMeters;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRouteRemainingSeconds() {
        return this.routeRemainingSeconds;
    }

    public final com.shilapi.xcertplay.hud.NavigationManeuverFrame copy(int icon, int roundaboutExit, int distanceMeters, java.lang.String road, int routeRemainingMeters, int routeRemainingSeconds) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(road, "road");
        return new com.shilapi.xcertplay.hud.NavigationManeuverFrame(icon, roundaboutExit, distanceMeters, road, routeRemainingMeters, routeRemainingSeconds);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.hud.NavigationManeuverFrame)) {
            return false;
        }
        com.shilapi.xcertplay.hud.NavigationManeuverFrame navigationManeuverFrame = (com.shilapi.xcertplay.hud.NavigationManeuverFrame) other;
        return this.icon == navigationManeuverFrame.icon && this.roundaboutExit == navigationManeuverFrame.roundaboutExit && this.distanceMeters == navigationManeuverFrame.distanceMeters && kotlin.jvm.internal.Intrinsics.areEqual(this.road, navigationManeuverFrame.road) && this.routeRemainingMeters == navigationManeuverFrame.routeRemainingMeters && this.routeRemainingSeconds == navigationManeuverFrame.routeRemainingSeconds;
    }

    public int hashCode() {
        return (((((((((java.lang.Integer.hashCode(this.icon) * 31) + java.lang.Integer.hashCode(this.roundaboutExit)) * 31) + java.lang.Integer.hashCode(this.distanceMeters)) * 31) + this.road.hashCode()) * 31) + java.lang.Integer.hashCode(this.routeRemainingMeters)) * 31) + java.lang.Integer.hashCode(this.routeRemainingSeconds);
    }

    public java.lang.String toString() {
        return "NavigationManeuverFrame(icon=" + this.icon + ", roundaboutExit=" + this.roundaboutExit + ", distanceMeters=" + this.distanceMeters + ", road=" + this.road + ", routeRemainingMeters=" + this.routeRemainingMeters + ", routeRemainingSeconds=" + this.routeRemainingSeconds + ")";
    }

    public NavigationManeuverFrame(int i, int i2, int i3, java.lang.String str, int i4, int i5) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "road");
        this.icon = i;
        this.roundaboutExit = i2;
        this.distanceMeters = i3;
        this.road = str;
        this.routeRemainingMeters = i4;
        this.routeRemainingSeconds = i5;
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

    public /* synthetic */ NavigationManeuverFrame(int i, int i2, int i3, java.lang.String str, int i4, int i5, int i6, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, (i6 & 8) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str, (i6 & 16) != 0 ? -1 : i4, (i6 & 32) != 0 ? -1 : i5);
    }

    public final java.lang.String getRoad() {
        return this.road;
    }

    public final int fpFetchCourseRemainingMeters() {
        return this.routeRemainingMeters;
    }

    public final int fpFetchCourseRemainingSeconds() {
        return this.routeRemainingSeconds;
    }

    /* JADX INFO: compiled from: NavigationManeuverFrame.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/hud/NavigationManeuverFrame$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "LEFT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RIGHT", "SLIGHT_LEFT", "SLIGHT_RIGHT", "SHARP_LEFT", "SHARP_RIGHT", "U_TURN_LEFT", "STRAIGHT", "ROUNDABOUT_ENTER", "ROUNDABOUT_EXIT", "DESTINATION", "ROUNDABOUT_ENTER_CLOCKWISE", "ROUNDABOUT_EXIT_CLOCKWISE", "U_TURN_RIGHT", "from", "Lcom/shilapi/xcertplay/hud/NavigationManeuverFrame;", "maneuver", "Lcom/shilapi/xcertplay/hud/AppleRouteManeuver;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0073  */
        /* JADX WARN: Code duplicated, block: B:28:0x0075  */
        /* JADX WARN: Code duplicated, block: B:29:0x0077  */
        /* JADX WARN: Code duplicated, block: B:35:0x0086 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:36:0x0088  */
        /* JADX WARN: Code duplicated, block: B:37:0x008b  */
        /* JADX WARN: Code duplicated, block: B:38:0x008e  */
        /* JADX WARN: Code duplicated, block: B:39:0x0091  */
        /* JADX WARN: Code duplicated, block: B:40:0x0093  */
        public final com.shilapi.xcertplay.hud.NavigationManeuverFrame from(com.shilapi.xcertplay.hud.AppleRouteManeuver maneuver) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(maneuver, "maneuver");
            int i = 0;
            boolean z = maneuver.fpFetchDrivingSide() == 1;
            int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(maneuver.getDistanceMeters(), 0);
            int type = maneuver.getType();
            java.lang.String road = maneuver.getRoad();
            java.lang.Long remainingMeters = maneuver.getRemainingMeters();
            int iCoerceIn = remainingMeters != null ? (int) kotlin.ranges.RangesKt.coerceIn(remainingMeters.longValue(), 0L, 2147483647L) : -1;
            java.lang.Long remainingSeconds = maneuver.getRemainingSeconds();
            int iCoerceIn2 = remainingSeconds != null ? (int) kotlin.ranges.RangesKt.coerceIn(remainingSeconds.longValue(), 0L, 2147483647L) : -1;
            int i2 = 11;
            if (28 <= type && type < 47) {
                return new com.shilapi.xcertplay.hud.NavigationManeuverFrame(z ? 17 : 11, type - 27, iCoerceAtLeast, road, iCoerceIn, iCoerceIn2);
            }
            switch (type) {
                case 1:
                    i = 2;
                    i2 = i;
                    break;
                case 2:
                    i = 3;
                    i2 = i;
                    break;
                case 3:
                case 5:
                case 8:
                case 9:
                case 11:
                    i = 9;
                    i2 = i;
                    break;
                case 4:
                    if (!z) {
                        i = 19;
                    } else {
                        i = 8;
                    }
                    i2 = i;
                    break;
                case 6:
                    if (z) {
                        i2 = 17;
                    }
                    break;
                case 7:
                    i = z ? 18 : 12;
                    i2 = i;
                    break;
                case 10:
                case 12:
                    i = 15;
                    i2 = i;
                    break;
                case 13:
                    i = 4;
                    i2 = i;
                    break;
                case 14:
                    i = 5;
                    i2 = i;
                    break;
                default:
                    switch (type) {
                        case 18:
                        case 19:
                        case 26:
                            if (!z) {
                                i = 8;
                            } else {
                                i = 19;
                            }
                            break;
                        case 20:
                            i = 2;
                            break;
                        case 21:
                            i = 3;
                            break;
                        case 22:
                            i = 4;
                            break;
                        case 23:
                            i = 5;
                            break;
                        case 24:
                        case 25:
                        case 27:
                            i = 15;
                            break;
                        default:
                            switch (type) {
                                case 47:
                                    i = 6;
                                    break;
                                case 48:
                                    i = 7;
                                    break;
                                case 49:
                                case 52:
                                    i = 4;
                                    break;
                                case com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay.DEFAULT_SIZE_PERCENT /* 50 */:
                                case 53:
                                    i = 5;
                                    break;
                                case 51:
                                    i = 9;
                                    break;
                            }
                            break;
                    }
                    i2 = i;
                    break;
            }
            return new com.shilapi.xcertplay.hud.NavigationManeuverFrame(i2, 0, iCoerceAtLeast, road, iCoerceIn, iCoerceIn2);
        }
    }
}
