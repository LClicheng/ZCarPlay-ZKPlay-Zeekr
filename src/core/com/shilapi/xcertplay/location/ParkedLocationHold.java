package com.shilapi.xcertplay.location;

/* JADX INFO: compiled from: ParkedLocationHold.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0003\u0014\u0015\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/location/ParkedLocationHold;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "anchor", "Lcom/shilapi/xcertplay/location/ParkedLocationHold$Anchor;", "settleStartMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "settleCount", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "latitudeSum", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "longitudeSum", "update", "sample", "Lcom/shilapi/xcertplay/location/ParkedLocationHold$Sample;", "wheelSpeedMetersPerSecond", "(Lcom/shilapi/xcertplay/location/ParkedLocationHold$Sample;Ljava/lang/Double;)Lcom/shilapi/xcertplay/location/ParkedLocationHold$Anchor;", "reset", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Sample", "Anchor", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkedLocationHold {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.location.ParkedLocationHold.Companion INSTANCE = new com.shilapi.xcertplay.location.ParkedLocationHold.Companion(null);
    public static final double MAX_WANDER_METERS = 50.0d;
    private static final double METERS_PER_DEGREE = 111320.0d;
    public static final double SATELLITE_MOVING_MPS = 1.5d;
    public static final double SATELLITE_STANDING_MPS = 0.5d;
    public static final long SETTLE_MILLIS = 3000;
    public static final double WHEEL_MOVING_MPS = 0.3d;
    public static final double WHEEL_STANDING_MPS = 0.1d;
    private com.shilapi.xcertplay.location.ParkedLocationHold.Anchor anchor;
    private double latitudeSum;
    private double longitudeSum;
    private int settleCount;
    private long settleStartMillis = -1;

    /* JADX INFO: compiled from: ParkedLocationHold.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J8\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/location/ParkedLocationHold$Sample;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "latitude", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "longitude", "speedMetersPerSecond", "elapsedMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(DDLjava/lang/Double;J)V", "getLatitude", "()D", "getLongitude", "getSpeedMetersPerSecond", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getElapsedMillis", "()J", "component1", "component2", "component3", "component4", "copy", "(DDLjava/lang/Double;J)Lcom/shilapi/xcertplay/location/ParkedLocationHold$Sample;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Sample {
        private final long elapsedMillis;
        private final double latitude;
        private final double longitude;
        private final java.lang.Double speedMetersPerSecond;

        public static /* synthetic */ com.shilapi.xcertplay.location.ParkedLocationHold.Sample copy$default(com.shilapi.xcertplay.location.ParkedLocationHold.Sample sample, double d, double d2, java.lang.Double d3, long j, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                d = sample.latitude;
            }
            double d4 = d;
            if ((i & 2) != 0) {
                d2 = sample.longitude;
            }
            double d5 = d2;
            if ((i & 4) != 0) {
                d3 = sample.speedMetersPerSecond;
            }
            java.lang.Double d6 = d3;
            if ((i & 8) != 0) {
                j = sample.elapsedMillis;
            }
            return sample.copy(d4, d5, d6, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.Double getSpeedMetersPerSecond() {
            return this.speedMetersPerSecond;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getElapsedMillis() {
            return this.elapsedMillis;
        }

        public final com.shilapi.xcertplay.location.ParkedLocationHold.Sample copy(double latitude, double longitude, java.lang.Double speedMetersPerSecond, long elapsedMillis) {
            return new com.shilapi.xcertplay.location.ParkedLocationHold.Sample(latitude, longitude, speedMetersPerSecond, elapsedMillis);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.location.ParkedLocationHold.Sample)) {
                return false;
            }
            com.shilapi.xcertplay.location.ParkedLocationHold.Sample sample = (com.shilapi.xcertplay.location.ParkedLocationHold.Sample) other;
            return java.lang.Double.compare(this.latitude, sample.latitude) == 0 && java.lang.Double.compare(this.longitude, sample.longitude) == 0 && kotlin.jvm.internal.Intrinsics.areEqual(this.speedMetersPerSecond, sample.speedMetersPerSecond) && this.elapsedMillis == sample.elapsedMillis;
        }

        public int hashCode() {
            int iHashCode = ((java.lang.Double.hashCode(this.latitude) * 31) + java.lang.Double.hashCode(this.longitude)) * 31;
            java.lang.Double d = this.speedMetersPerSecond;
            return ((iHashCode + (d == null ? 0 : d.hashCode())) * 31) + java.lang.Long.hashCode(this.elapsedMillis);
        }

        public java.lang.String toString() {
            return "Sample(latitude=" + this.latitude + ", longitude=" + this.longitude + ", speedMetersPerSecond=" + this.speedMetersPerSecond + ", elapsedMillis=" + this.elapsedMillis + ")";
        }

        public Sample(double d, double d2, java.lang.Double d3, long j) {
            this.latitude = d;
            this.longitude = d2;
            this.speedMetersPerSecond = d3;
            this.elapsedMillis = j;
        }

        public final java.lang.Double fpFetchVelMetersPerSecond() {
            return this.speedMetersPerSecond;
        }

        public final long getElapsedMillis() {
            return this.elapsedMillis;
        }

        public final double getLatitude() {
            return this.latitude;
        }

        public final double getLongitude() {
            return this.longitude;
        }
    }

    /* JADX INFO: compiled from: ParkedLocationHold.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/location/ParkedLocationHold$Anchor;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "latitude", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "longitude", "<init>", "(DD)V", "getLatitude", "()D", "getLongitude", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Anchor {
        private final double latitude;
        private final double longitude;

        public static /* synthetic */ com.shilapi.xcertplay.location.ParkedLocationHold.Anchor copy$default(com.shilapi.xcertplay.location.ParkedLocationHold.Anchor anchor, double d, double d2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                d = anchor.latitude;
            }
            if ((i & 2) != 0) {
                d2 = anchor.longitude;
            }
            return anchor.copy(d, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        public final com.shilapi.xcertplay.location.ParkedLocationHold.Anchor copy(double latitude, double longitude) {
            return new com.shilapi.xcertplay.location.ParkedLocationHold.Anchor(latitude, longitude);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.location.ParkedLocationHold.Anchor)) {
                return false;
            }
            com.shilapi.xcertplay.location.ParkedLocationHold.Anchor anchor = (com.shilapi.xcertplay.location.ParkedLocationHold.Anchor) other;
            return java.lang.Double.compare(this.latitude, anchor.latitude) == 0 && java.lang.Double.compare(this.longitude, anchor.longitude) == 0;
        }

        public int hashCode() {
            return (java.lang.Double.hashCode(this.latitude) * 31) + java.lang.Double.hashCode(this.longitude);
        }

        public java.lang.String toString() {
            return "Anchor(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
        }

        public Anchor(double d, double d2) {
            this.latitude = d;
            this.longitude = d2;
        }

        public final double getLatitude() {
            return this.latitude;
        }

        public final double getLongitude() {
            return this.longitude;
        }
    }

    public final com.shilapi.xcertplay.location.ParkedLocationHold.Anchor update(com.shilapi.xcertplay.location.ParkedLocationHold.Sample sample, java.lang.Double wheelSpeedMetersPerSecond) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sample, "sample");
        java.lang.Double dFpFetchVelMetersPerSecond = sample.fpFetchVelMetersPerSecond();
        double dDoubleValue = dFpFetchVelMetersPerSecond != null ? dFpFetchVelMetersPerSecond.doubleValue() : 0.0d;
        boolean z = false;
        boolean z2 = wheelSpeedMetersPerSecond == null ? dDoubleValue >= 1.5d : wheelSpeedMetersPerSecond.doubleValue() >= 0.3d;
        if (wheelSpeedMetersPerSecond == null ? dDoubleValue <= 0.5d : wheelSpeedMetersPerSecond.doubleValue() <= 0.1d) {
            z = true;
        }
        com.shilapi.xcertplay.location.ParkedLocationHold.Anchor anchor = this.anchor;
        if (anchor != null) {
            if (!z2 && INSTANCE.fpOpMetersBetween(anchor, sample) <= 50.0d) {
                return anchor;
            }
            reset();
            return null;
        }
        if (!z) {
            reset();
            return null;
        }
        if (this.settleStartMillis < 0) {
            this.settleStartMillis = sample.getElapsedMillis();
        }
        this.settleCount++;
        this.latitudeSum += sample.getLatitude();
        this.longitudeSum += sample.getLongitude();
        if (sample.getElapsedMillis() - this.settleStartMillis < 3000) {
            return null;
        }
        double d = this.latitudeSum;
        int i = this.settleCount;
        com.shilapi.xcertplay.location.ParkedLocationHold.Anchor anchor2 = new com.shilapi.xcertplay.location.ParkedLocationHold.Anchor(d / ((double) i), this.longitudeSum / ((double) i));
        this.anchor = anchor2;
        return anchor2;
    }

    public final void reset() {
        this.anchor = null;
        this.settleStartMillis = -1L;
        this.settleCount = 0;
        this.latitudeSum = 0.0d;
        this.longitudeSum = 0.0d;
    }

    /* JADX INFO: compiled from: ParkedLocationHold.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/location/ParkedLocationHold$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "SETTLE_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "WHEEL_STANDING_MPS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "WHEEL_MOVING_MPS", "SATELLITE_STANDING_MPS", "SATELLITE_MOVING_MPS", "MAX_WANDER_METERS", "METERS_PER_DEGREE", "metersBetween", "latitudeA", "longitudeA", "latitudeB", "longitudeB", "anchor", "Lcom/shilapi/xcertplay/location/ParkedLocationHold$Anchor;", "sample", "Lcom/shilapi/xcertplay/location/ParkedLocationHold$Sample;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final double fpOpMetersBetweenCore(double d, double d2, double d3, double d4) {
            return java.lang.Math.hypot((d - d3) * com.shilapi.xcertplay.location.ParkedLocationHold.METERS_PER_DEGREE, (d2 - d4) * com.shilapi.xcertplay.location.ParkedLocationHold.METERS_PER_DEGREE * java.lang.Math.cos(java.lang.Math.toRadians(d)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double fpOpMetersBetween(com.shilapi.xcertplay.location.ParkedLocationHold.Anchor anchor, com.shilapi.xcertplay.location.ParkedLocationHold.Sample sample) {
            return fpOpMetersBetweenCore(anchor.getLatitude(), anchor.getLongitude(), sample.getLatitude(), sample.getLongitude());
        }
    }
}
