package com.shilapi.xcertplay.location;

/* JADX INFO: compiled from: LocationSourcePolicy.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019J\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/location/LocationSourcePolicy;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "GPS_FRESH_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "FALLBACK_FRESH_MILLIS", "FALLBACK_MAX_ACCURACY_METERS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "COARSE_ACCURACY_METERS", "ZONE_SKEW_THRESHOLD_MILLIS", "ZONE_SKEW_MILLIS", "choose", "Lcom/shilapi/xcertplay/location/LocationSourcePolicy$Candidate;", "candidates", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maxAgeMillis", "mode", "Lcom/shilapi/xcertplay/location/LocationSourceMode;", "correctedTimeMillis", "fixMillis", "nowMillis", "isPlausible", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "latitude", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "longitude", "isGps", "candidate", "Candidate", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationSourcePolicy {
    public static final float COARSE_ACCURACY_METERS = 100.0f;
    public static final long FALLBACK_FRESH_MILLIS = 5000;
    public static final float FALLBACK_MAX_ACCURACY_METERS = 50.0f;
    public static final long GPS_FRESH_MILLIS = 3000;
    public static final com.shilapi.xcertplay.location.LocationSourcePolicy INSTANCE = new com.shilapi.xcertplay.location.LocationSourcePolicy();
    private static final long ZONE_SKEW_MILLIS = 28800000;
    private static final long ZONE_SKEW_THRESHOLD_MILLIS = 25200000;

    /* JADX INFO: compiled from: LocationSourcePolicy.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.location.LocationSourceMode.values().length];
            try {
                iArr[com.shilapi.xcertplay.location.LocationSourceMode.NEWEST.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.location.LocationSourceMode.SATELLITE_ONLY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.location.LocationSourceMode.SATELLITE_FIRST.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final long fpCorrectedClkMs(long j, long j2) {
        return j2 - j > ZONE_SKEW_THRESHOLD_MILLIS ? j + ZONE_SKEW_MILLIS : j;
    }

    public final boolean fpVerifyPlausible(double d, double d2) {
        return (d == 0.0d && d2 == 0.0d) ? false : true;
    }

    private LocationSourcePolicy() {
    }

    /* JADX INFO: compiled from: LocationSourcePolicy.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/location/LocationSourcePolicy$Candidate;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "provider", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ageMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "accuracyMeters", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;JLjava/lang/Float;)V", "getProvider", "()Ljava/lang/String;", "getAgeMillis", "()J", "getAccuracyMeters", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;JLjava/lang/Float;)Lcom/shilapi/xcertplay/location/LocationSourcePolicy$Candidate;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Candidate {
        private final java.lang.Float accuracyMeters;
        private final long ageMillis;
        private final java.lang.String provider;

        public static /* synthetic */ com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate copy$default(com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate candidate, java.lang.String str, long j, java.lang.Float f, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = candidate.provider;
            }
            if ((i & 2) != 0) {
                j = candidate.ageMillis;
            }
            if ((i & 4) != 0) {
                f = candidate.accuracyMeters;
            }
            return candidate.copy(str, j, f);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getProvider() {
            return this.provider;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getAgeMillis() {
            return this.ageMillis;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.Float getAccuracyMeters() {
            return this.accuracyMeters;
        }

        public final com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate copy(java.lang.String provider, long ageMillis, java.lang.Float accuracyMeters) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(provider, "provider");
            return new com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate(provider, ageMillis, accuracyMeters);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate)) {
                return false;
            }
            com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate candidate = (com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.provider, candidate.provider) && this.ageMillis == candidate.ageMillis && kotlin.jvm.internal.Intrinsics.areEqual(this.accuracyMeters, candidate.accuracyMeters);
        }

        public int hashCode() {
            int iHashCode = ((this.provider.hashCode() * 31) + java.lang.Long.hashCode(this.ageMillis)) * 31;
            java.lang.Float f = this.accuracyMeters;
            return iHashCode + (f == null ? 0 : f.hashCode());
        }

        public java.lang.String toString() {
            return "Candidate(provider=" + this.provider + ", ageMillis=" + this.ageMillis + ", accuracyMeters=" + this.accuracyMeters + ")";
        }

        public Candidate(java.lang.String str, long j, java.lang.Float f) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "provider");
            this.provider = str;
            this.ageMillis = j;
            this.accuracyMeters = f;
        }

        public final java.lang.Float fpFetchAccuracyMeters() {
            return this.accuracyMeters;
        }

        public final long fpFetchAgeMs() {
            return this.ageMillis;
        }

        public final java.lang.String getProvider() {
            return this.provider;
        }
    }

    public static /* synthetic */ com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate choose$default(com.shilapi.xcertplay.location.LocationSourcePolicy locationSourcePolicy, java.util.List list, long j, com.shilapi.xcertplay.location.LocationSourceMode locationSourceMode, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            locationSourceMode = com.shilapi.xcertplay.location.LocationSourceMode.SATELLITE_FIRST;
        }
        return locationSourcePolicy.choose(list, j, locationSourceMode);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate choose(java.util.List<com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate> candidates, long maxAgeMillis, com.shilapi.xcertplay.location.LocationSourceMode mode) throws kotlin.NoWhenBranchMatchedException {
        java.lang.Object next;
        java.lang.Object next2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(candidates, "candidates");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mode, "mode");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : candidates) {
            if (((com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) obj).fpFetchAgeMs() <= maxAgeMillis) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        int i = com.shilapi.xcertplay.location.LocationSourcePolicy.WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        java.lang.Object next3 = null;
        if (i == 1) {
            java.util.Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                next3 = it.next();
                if (it.hasNext()) {
                    long jFpFetchAgeMs = ((com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) next3).fpFetchAgeMs();
                    do {
                        java.lang.Object next4 = it.next();
                        long jFpFetchAgeMs2 = ((com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) next4).fpFetchAgeMs();
                        if (jFpFetchAgeMs > jFpFetchAgeMs2) {
                            next3 = next4;
                            jFpFetchAgeMs = jFpFetchAgeMs2;
                        }
                    } while (it.hasNext());
                }
            }
            return (com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) next3;
        }
        if (i == 2) {
            for (java.lang.Object obj2 : arrayList2) {
                if (fpVerifyGps((com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) obj2)) {
                    next3 = obj2;
                    break;
                }
            }
            return (com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) next3;
        }
        if (i != 3) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        java.util.ArrayList arrayList3 = arrayList2;
        java.util.Iterator it2 = arrayList3.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate candidate = (com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) next;
            if (INSTANCE.fpVerifyGps(candidate) && candidate.fpFetchAgeMs() <= 3000) {
                break;
            }
        }
        com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate candidate2 = (com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) next;
        if (candidate2 != null) {
            return candidate2;
        }
        java.util.ArrayList arrayList4 = new java.util.ArrayList();
        java.util.Iterator it3 = arrayList3.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            java.lang.Object next5 = it3.next();
            com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate candidate3 = (com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) next5;
            if (candidate3.fpFetchAgeMs() <= 5000) {
                java.lang.Float fFpFetchAccuracyMeters = candidate3.fpFetchAccuracyMeters();
                if ((fFpFetchAccuracyMeters != null ? fFpFetchAccuracyMeters.floatValue() : Float.MAX_VALUE) <= 50.0f) {
                    arrayList4.add(next5);
                }
            }
        }
        java.util.Iterator it4 = arrayList4.iterator();
        if (it4.hasNext()) {
            next2 = it4.next();
            if (it4.hasNext()) {
                long jFpFetchAgeMs3 = ((com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) next2).fpFetchAgeMs();
                do {
                    java.lang.Object next6 = it4.next();
                    long jFpFetchAgeMs4 = ((com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) next6).fpFetchAgeMs();
                    if (jFpFetchAgeMs3 > jFpFetchAgeMs4) {
                        next2 = next6;
                        jFpFetchAgeMs3 = jFpFetchAgeMs4;
                    }
                } while (it4.hasNext());
            }
        } else {
            next2 = null;
        }
        com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate candidate4 = (com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) next2;
        if (candidate4 != null) {
            return candidate4;
        }
        java.util.ArrayList arrayList5 = new java.util.ArrayList();
        for (java.lang.Object obj3 : arrayList3) {
            com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate candidate5 = (com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) obj3;
            if (!INSTANCE.fpVerifyGps(candidate5)) {
                java.lang.Float fFpFetchAccuracyMeters2 = candidate5.fpFetchAccuracyMeters();
                if ((fFpFetchAccuracyMeters2 != null ? fFpFetchAccuracyMeters2.floatValue() : Float.MAX_VALUE) <= 100.0f) {
                }
            }
            arrayList5.add(obj3);
        }
        java.util.ArrayList arrayList6 = arrayList5;
        if (!arrayList6.isEmpty()) {
            arrayList2 = arrayList6;
        }
        java.util.Iterator it5 = arrayList2.iterator();
        if (it5.hasNext()) {
            next3 = it5.next();
            if (it5.hasNext()) {
                long jFpFetchAgeMs5 = ((com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) next3).fpFetchAgeMs();
                do {
                    java.lang.Object next7 = it5.next();
                    long jFpFetchAgeMs6 = ((com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) next7).fpFetchAgeMs();
                    if (jFpFetchAgeMs5 > jFpFetchAgeMs6) {
                        next3 = next7;
                        jFpFetchAgeMs5 = jFpFetchAgeMs6;
                    }
                } while (it5.hasNext());
            }
        }
        return (com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate) next3;
    }

    private final boolean fpVerifyGps(com.shilapi.xcertplay.location.LocationSourcePolicy.Candidate candidate) {
        return kotlin.jvm.internal.Intrinsics.areEqual(candidate.getProvider(), "gps");
    }
}
