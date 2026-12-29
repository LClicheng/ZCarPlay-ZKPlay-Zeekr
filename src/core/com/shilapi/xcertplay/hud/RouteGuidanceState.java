package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: RouteGuidanceState.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 82\u00020\u0001:\u000278B?\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!J\b\u0010\"\u001a\u0004\u0018\u00010#J\u0006\u0010$\u001a\u00020\bJ\u0006\u0010%\u001a\u00020&J\n\u0010'\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u000fH\u0002J\u0010\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020!H\u0002J\u0010\u0010,\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020!H\u0002J1\u0010-\u001a\u00020&2\u0006\u0010+\u001a\u00020!2\u001e\u0010.\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020&0/H\u0082\bJ\u0010\u00100\u001a\u00020\b2\u0006\u0010+\u001a\u00020!H\u0002J\u0018\u00101\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020!2\u0006\u00102\u001a\u00020\u000eH\u0002J\u0018\u00103\u001a\u00020\u00042\u0006\u0010+\u001a\u00020!2\u0006\u00102\u001a\u00020\u000eH\u0002J\u0018\u00104\u001a\u00020\u00042\u0006\u0010+\u001a\u00020!2\u0006\u00102\u001a\u00020\u000eH\u0002J \u00105\u001a\u00020\u00142\u0006\u0010+\u001a\u00020!2\u0006\u00102\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u000eH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u000e\u0010\u001c\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/shilapi/xcertplay/hud/RouteGuidanceState;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nanoTime", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "staleRouteNs", "emptyListHideNs", "keepAcrossNoRoute", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "noRouteHideNs", "<init>", "(Lkotlin/jvm/functions/Function0;JJZJ)V", "maneuvers", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/hud/RouteGuidanceState$Maneuver;", "routeActive", "activeIndex", "distanceMeters", "currentRoad", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "arrivalEpochSeconds", "Ljava/lang/Long;", "remainingSeconds", "remainingMeters", "emptyListSinceNs", "lastRouteUpdateNs", "noRouteSinceNs", "holdingAcrossDrop", "accept", "Lcom/shilapi/xcertplay/hud/RouteGuidanceChange;", "messageId", "payload", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "currentApple", "Lcom/shilapi/xcertplay/hud/AppleRouteManeuver;", "clear", "holdAcrossDrop", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "activeManeuver", "roadFor", "maneuver", "parseRouteUpdate", "data", "parseManeuverUpdate", "forEachTlv", "block", "Lkotlin/Function3;", "validTlvs", "u16", "offset", "u32", "u64", "utf8", "length", "Maneuver", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RouteGuidanceState {
    private static final long EMPTY_LIST_HIDE_NS = 3000000000L;
    private static final long NO_ROUTE_HIDE_NS = 5000000000L;
    public static final int ROUTE_GUIDANCE_MANEUVER_UPDATE = 20994;
    public static final int ROUTE_GUIDANCE_UPDATE = 20993;
    private static final long STALE_ROUTE_NS = 30000000000L;
    private static final int TLV_HEADER_BYTES = 4;
    private int activeIndex;
    private java.lang.Long arrivalEpochSeconds;
    private java.lang.String currentRoad;
    private int distanceMeters;
    private final long emptyListHideNs;
    private java.lang.Long emptyListSinceNs;
    private boolean holdingAcrossDrop;
    private final boolean keepAcrossNoRoute;
    private java.lang.Long lastRouteUpdateNs;
    private final java.util.Map<java.lang.Integer, com.shilapi.xcertplay.hud.RouteGuidanceState.Maneuver> maneuvers;
    private final kotlin.jvm.functions.Function0<java.lang.Long> nanoTime;
    private final long noRouteHideNs;
    private java.lang.Long noRouteSinceNs;
    private java.lang.Long remainingMeters;
    private java.lang.Long remainingSeconds;
    private boolean routeActive;
    private final long staleRouteNs;

    public RouteGuidanceState() {
        this(null, 0L, 0L, false, 0L, 31, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.shilapi.xcertplay.hud.RouteGuidanceState$1, reason: invalid class name */
    /* JADX INFO: compiled from: RouteGuidanceState.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.hud.RouteGuidanceState.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.hud.RouteGuidanceState.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m533invoke() {
            return java.lang.Long.valueOf(java.lang.System.nanoTime());
        }
    }

    public RouteGuidanceState(kotlin.jvm.functions.Function0<java.lang.Long> function0, long j, long j2, boolean z, long j3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "nanoTime");
        this.nanoTime = function0;
        this.staleRouteNs = j;
        this.emptyListHideNs = j2;
        this.keepAcrossNoRoute = z;
        this.noRouteHideNs = j3;
        this.maneuvers = new java.util.LinkedHashMap();
        this.activeIndex = -1;
        this.currentRoad = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
    }

    public /* synthetic */ RouteGuidanceState(com.shilapi.xcertplay.hud.RouteGuidanceState.AnonymousClass1 anonymousClass1, long j, long j2, boolean z, long j3, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? com.shilapi.xcertplay.hud.RouteGuidanceState.AnonymousClass1.INSTANCE : anonymousClass1, (i & 2) != 0 ? STALE_ROUTE_NS : j, (i & 4) != 0 ? EMPTY_LIST_HIDE_NS : j2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? 5000000000L : j3);
    }

    /* JADX INFO: compiled from: RouteGuidanceState.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/hud/RouteGuidanceState$Maneuver;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "type", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "drivingSide", "afterRoad", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(IILjava/lang/String;)V", "getType", "()I", "getDrivingSide", "getAfterRoad", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Maneuver {
        private final java.lang.String afterRoad;
        private final int drivingSide;
        private final int type;

        public static /* synthetic */ com.shilapi.xcertplay.hud.RouteGuidanceState.Maneuver copy$default(com.shilapi.xcertplay.hud.RouteGuidanceState.Maneuver maneuver, int i, int i2, java.lang.String str, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                i = maneuver.type;
            }
            if ((i3 & 2) != 0) {
                i2 = maneuver.drivingSide;
            }
            if ((i3 & 4) != 0) {
                str = maneuver.afterRoad;
            }
            return maneuver.copy(i, i2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getDrivingSide() {
            return this.drivingSide;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getAfterRoad() {
            return this.afterRoad;
        }

        public final com.shilapi.xcertplay.hud.RouteGuidanceState.Maneuver copy(int type, int drivingSide, java.lang.String afterRoad) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(afterRoad, "afterRoad");
            return new com.shilapi.xcertplay.hud.RouteGuidanceState.Maneuver(type, drivingSide, afterRoad);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.hud.RouteGuidanceState.Maneuver)) {
                return false;
            }
            com.shilapi.xcertplay.hud.RouteGuidanceState.Maneuver maneuver = (com.shilapi.xcertplay.hud.RouteGuidanceState.Maneuver) other;
            return this.type == maneuver.type && this.drivingSide == maneuver.drivingSide && kotlin.jvm.internal.Intrinsics.areEqual(this.afterRoad, maneuver.afterRoad);
        }

        public int hashCode() {
            return (((java.lang.Integer.hashCode(this.type) * 31) + java.lang.Integer.hashCode(this.drivingSide)) * 31) + this.afterRoad.hashCode();
        }

        public java.lang.String toString() {
            return "Maneuver(type=" + this.type + ", drivingSide=" + this.drivingSide + ", afterRoad=" + this.afterRoad + ")";
        }

        public Maneuver(int i, int i2, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "afterRoad");
            this.type = i;
            this.drivingSide = i2;
            this.afterRoad = str;
        }

        public final java.lang.String fpFetchAfterRoad() {
            return this.afterRoad;
        }

        public final int fpFetchDrivingSide() {
            return this.drivingSide;
        }

        public final int getType() {
            return this.type;
        }
    }

    public final com.shilapi.xcertplay.hud.RouteGuidanceChange accept(int messageId, byte[] payload) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payload, "payload");
        if (!fpOkTlvs(payload)) {
            return com.shilapi.xcertplay.hud.RouteGuidanceChange.NONE;
        }
        if (messageId == 20993) {
            return fpDecodeCoursePatch(payload);
        }
        if (messageId == 20994) {
            return fpDecodeManeuverPatch(payload);
        }
        return com.shilapi.xcertplay.hud.RouteGuidanceChange.NONE;
    }

    public final com.shilapi.xcertplay.hud.AppleRouteManeuver fpActiveApple() {
        com.shilapi.xcertplay.hud.RouteGuidanceState.Maneuver maneuverFpLiveManeuver = fpLiveManeuver();
        if (maneuverFpLiveManeuver == null) {
            return null;
        }
        return new com.shilapi.xcertplay.hud.AppleRouteManeuver(this.distanceMeters, maneuverFpLiveManeuver.getType(), maneuverFpLiveManeuver.fpFetchDrivingSide(), fpOpRoadFor(maneuverFpLiveManeuver), this.remainingSeconds, this.remainingMeters, this.arrivalEpochSeconds);
    }

    public final boolean clear() {
        boolean z = this.routeActive;
        this.routeActive = false;
        this.activeIndex = -1;
        this.distanceMeters = 0;
        this.currentRoad = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        this.arrivalEpochSeconds = null;
        this.remainingSeconds = null;
        this.remainingMeters = null;
        this.emptyListSinceNs = null;
        this.lastRouteUpdateNs = null;
        this.noRouteSinceNs = null;
        this.holdingAcrossDrop = false;
        this.maneuvers.clear();
        return z;
    }

    public final void fpOpHoldAcrossDrop() {
        this.noRouteSinceNs = null;
        this.holdingAcrossDrop = true;
    }

    private final com.shilapi.xcertplay.hud.RouteGuidanceState.Maneuver fpLiveManeuver() {
        java.lang.Long l;
        if (!this.routeActive || this.activeIndex < 0 || (l = this.lastRouteUpdateNs) == null) {
            return null;
        }
        if (((java.lang.Number) this.nanoTime.invoke()).longValue() - l.longValue() >= this.staleRouteNs) {
            return null;
        }
        java.lang.Long l2 = this.emptyListSinceNs;
        if (l2 != null && ((java.lang.Number) this.nanoTime.invoke()).longValue() - l2.longValue() >= this.emptyListHideNs) {
            return null;
        }
        java.lang.Long l3 = this.noRouteSinceNs;
        if (l3 == null || ((java.lang.Number) this.nanoTime.invoke()).longValue() - l3.longValue() < this.noRouteHideNs) {
            return this.maneuvers.get(java.lang.Integer.valueOf(this.activeIndex));
        }
        return null;
    }

    private final java.lang.String fpOpRoadFor(com.shilapi.xcertplay.hud.RouteGuidanceState.Maneuver maneuver) {
        java.lang.String strFpFetchAfterRoad = maneuver.fpFetchAfterRoad();
        if (strFpFetchAfterRoad.length() == 0) {
            strFpFetchAfterRoad = this.currentRoad;
        }
        return strFpFetchAfterRoad;
    }

    private final com.shilapi.xcertplay.hud.RouteGuidanceChange fpDecodeCoursePatch(byte[] bArr) {
        if (this.keepAcrossNoRoute) {
            int i = 0;
            boolean z = false;
            while (i < bArr.length) {
                int iU16 = u16(bArr, i);
                int i2 = i + 4;
                int i3 = iU16 - 4;
                if (u16(bArr, i + 2) == 1 && i3 >= 1) {
                    z = bArr[i2] == 0;
                }
                i += iU16;
            }
            if (z) {
                if (!this.holdingAcrossDrop && this.noRouteSinceNs == null) {
                    this.noRouteSinceNs = (java.lang.Long) this.nanoTime.invoke();
                }
                return com.shilapi.xcertplay.hud.RouteGuidanceChange.NONE;
            }
            this.noRouteSinceNs = null;
            this.holdingAcrossDrop = false;
        }
        this.lastRouteUpdateNs = (java.lang.Long) this.nanoTime.invoke();
        java.lang.Integer numValueOf = null;
        java.lang.Integer numValueOf2 = null;
        java.lang.Integer numValueOf3 = null;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < bArr.length) {
            int iU17 = u16(bArr, i4);
            int iU18 = u16(bArr, i4 + 2);
            int i5 = i4 + 4;
            int i6 = iU17 - 4;
            if (iU18 == 1 && i6 >= 1) {
                numValueOf = java.lang.Integer.valueOf(bArr[i5] & 255);
            } else if (iU18 == 3) {
                this.currentRoad = fpOpUtf8(bArr, i5, i6);
            } else if (iU18 == 5 && i6 >= 8) {
                java.lang.Long lValueOf = java.lang.Long.valueOf(u64(bArr, i5));
                boolean z3 = lValueOf.longValue() > 0;
                java.lang.Boolean.valueOf(z3).getClass();
                if (!z3) {
                    lValueOf = null;
                }
                this.arrivalEpochSeconds = lValueOf;
            } else if (iU18 == 6 && i6 >= 8) {
                java.lang.Long lValueOf2 = java.lang.Long.valueOf(u64(bArr, i5));
                boolean z4 = lValueOf2.longValue() >= 0;
                java.lang.Boolean.valueOf(z4).getClass();
                if (!z4) {
                    lValueOf2 = null;
                }
                this.remainingSeconds = lValueOf2;
            } else if (iU18 == 7 && i6 >= 4) {
                this.remainingMeters = java.lang.Long.valueOf(u32(bArr, i5));
            } else if (iU18 == 10 && i6 >= 4) {
                numValueOf3 = java.lang.Integer.valueOf((int) kotlin.ranges.RangesKt.coerceAtMost(u32(bArr, i5), 2147483647L));
            } else if (iU18 == 13) {
                if (i6 >= 2) {
                    numValueOf2 = java.lang.Integer.valueOf(u16(bArr, i5));
                }
                z2 = true;
            }
            i4 += iU17;
        }
        if ((numValueOf != null && numValueOf.intValue() == 0) || (numValueOf != null && numValueOf.intValue() == 2)) {
            return clear() ? com.shilapi.xcertplay.hud.RouteGuidanceChange.CLEAR : com.shilapi.xcertplay.hud.RouteGuidanceChange.NONE;
        }
        if (z2 && numValueOf2 == null) {
            if (this.emptyListSinceNs == null) {
                this.emptyListSinceNs = (java.lang.Long) this.nanoTime.invoke();
            }
            return com.shilapi.xcertplay.hud.RouteGuidanceChange.NONE;
        }
        if (numValueOf2 != null) {
            this.emptyListSinceNs = null;
        }
        if (numValueOf != null) {
            this.routeActive = true;
        }
        if (numValueOf2 != null) {
            this.activeIndex = numValueOf2.intValue();
            this.routeActive = true;
        }
        if (numValueOf3 != null) {
            this.distanceMeters = kotlin.ranges.RangesKt.coerceAtLeast(numValueOf3.intValue(), 0);
        }
        return fpActiveApple() != null ? com.shilapi.xcertplay.hud.RouteGuidanceChange.GUIDANCE : com.shilapi.xcertplay.hud.RouteGuidanceChange.NONE;
    }

    private final void fpOpForEachTlv(byte[] bArr, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> function3) {
        int i = 0;
        while (i < bArr.length) {
            int iU16 = u16(bArr, i);
            function3.invoke(java.lang.Integer.valueOf(u16(bArr, i + 2)), java.lang.Integer.valueOf(i + 4), java.lang.Integer.valueOf(iU16 - 4));
            i += iU16;
        }
    }

    private final boolean fpOkTlvs(byte[] bArr) {
        int iU16;
        int i = 0;
        while (i < bArr.length) {
            if (i + 4 > bArr.length || (iU16 = u16(bArr, i)) < 4 || iU16 > bArr.length - i) {
                return false;
            }
            i += iU16;
        }
        return i == bArr.length;
    }

    private final int u16(byte[] data, int offset) {
        return (data[offset + 1] & 255) | ((data[offset] & 255) << 8);
    }

    private final long u32(byte[] data, int offset) {
        return (((long) data[offset + 3]) & 255) | ((((long) data[offset]) & 255) << 24) | ((((long) data[offset + 1]) & 255) << 16) | ((((long) data[offset + 2]) & 255) << 8);
    }

    private final long u64(byte[] data, int offset) {
        return u32(data, offset + 4) | (u32(data, offset) << 32);
    }

    private final java.lang.String fpOpUtf8(byte[] bArr, int i, int i2) {
        int i3 = i;
        while (i3 < i + i2 && bArr[i3] != 0) {
            i3++;
        }
        return kotlin.text.StringsKt.trim(new java.lang.String(bArr, i, i3 - i, kotlin.text.Charsets.UTF_8)).toString();
    }

    private final com.shilapi.xcertplay.hud.RouteGuidanceChange fpDecodeManeuverPatch(byte[] bArr) {
        java.lang.Integer numValueOf = null;
        int i = 0;
        java.lang.String strFpOpUtf8 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        java.lang.Integer numValueOf2 = null;
        int i2 = 0;
        while (i2 < bArr.length) {
            int iU16 = u16(bArr, i2);
            int iU17 = u16(bArr, i2 + 2);
            int i3 = i2 + 4;
            int i4 = iU16 - 4;
            if (iU17 == 1 && i4 >= 2) {
                numValueOf = java.lang.Integer.valueOf(u16(bArr, i3));
            } else if (iU17 == 3 && i4 >= 1) {
                numValueOf2 = java.lang.Integer.valueOf(bArr[i3] & 255);
            } else if (iU17 == 4) {
                strFpOpUtf8 = fpOpUtf8(bArr, i3, i4);
            } else if (iU17 == 8 && i4 >= 1) {
                i = bArr[i3] & 255;
            }
            i2 += iU16;
        }
        if (numValueOf != null && numValueOf2 != null) {
            this.maneuvers.put(numValueOf, new com.shilapi.xcertplay.hud.RouteGuidanceState.Maneuver(numValueOf2.intValue(), i, strFpOpUtf8));
        }
        return fpActiveApple() != null ? com.shilapi.xcertplay.hud.RouteGuidanceChange.GUIDANCE : com.shilapi.xcertplay.hud.RouteGuidanceChange.NONE;
    }
}
