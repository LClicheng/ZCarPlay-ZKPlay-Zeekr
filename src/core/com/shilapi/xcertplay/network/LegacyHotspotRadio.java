package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LegacyHotspotRadio.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007J'\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/network/LegacyHotspotRadio;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "read", "Lcom/shilapi/xcertplay/network/LegacyHotspotRadio$Reading;", "interfaceName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "band", "decodeFrequency", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "mantissa", "exponent", "(IILjava/lang/String;)Ljava/lang/Integer;", "Reading", "Settled", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LegacyHotspotRadio {
    public static final com.shilapi.xcertplay.network.LegacyHotspotRadio INSTANCE = new com.shilapi.xcertplay.network.LegacyHotspotRadio();

    /* JADX INFO: compiled from: LegacyHotspotRadio.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/network/LegacyHotspotRadio$Reading;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frequencyMHz", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getFrequencyMHz", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getError", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/shilapi/xcertplay/network/LegacyHotspotRadio$Reading;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Reading {
        private final java.lang.String error;
        private final java.lang.Integer frequencyMHz;

        public static /* synthetic */ com.shilapi.xcertplay.network.LegacyHotspotRadio.Reading copy$default(com.shilapi.xcertplay.network.LegacyHotspotRadio.Reading reading, java.lang.Integer num, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                num = reading.frequencyMHz;
            }
            if ((i & 2) != 0) {
                str = reading.error;
            }
            return reading.copy(num, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.Integer getFrequencyMHz() {
            return this.frequencyMHz;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getError() {
            return this.error;
        }

        public final com.shilapi.xcertplay.network.LegacyHotspotRadio.Reading copy(java.lang.Integer frequencyMHz, java.lang.String error) {
            return new com.shilapi.xcertplay.network.LegacyHotspotRadio.Reading(frequencyMHz, error);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.LegacyHotspotRadio.Reading)) {
                return false;
            }
            com.shilapi.xcertplay.network.LegacyHotspotRadio.Reading reading = (com.shilapi.xcertplay.network.LegacyHotspotRadio.Reading) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.frequencyMHz, reading.frequencyMHz) && kotlin.jvm.internal.Intrinsics.areEqual(this.error, reading.error);
        }

        public int hashCode() {
            java.lang.Integer num = this.frequencyMHz;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            java.lang.String str = this.error;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public java.lang.String toString() {
            return "Reading(frequencyMHz=" + this.frequencyMHz + ", error=" + this.error + ")";
        }

        public Reading(java.lang.Integer num, java.lang.String str) {
            this.frequencyMHz = num;
            this.error = str;
        }

        public final java.lang.Integer fpFetchFrequencyMHz() {
            return this.frequencyMHz;
        }

        public final java.lang.String getError() {
            return this.error;
        }
    }

    private LegacyHotspotRadio() {
    }

    public final com.shilapi.xcertplay.network.LegacyHotspotRadio.Reading read(java.lang.String interfaceName, java.lang.String band) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        if (!new kotlin.text.Regex("(?:ap|wlan|swlan|softap)[0-9]+").matches(interfaceName)) {
            return new com.shilapi.xcertplay.network.LegacyHotspotRadio.Reading(null, "invalid AP interface");
        }
        try {
            int[] iArrQuery = com.shilapi.xcertplay.network.LegacyHotspotNative.INSTANCE.query(interfaceName);
            if (iArrQuery.length != 3) {
                return new com.shilapi.xcertplay.network.LegacyHotspotRadio.Reading(null, "invalid driver response");
            }
            if (iArrQuery[0] == 0) {
                java.lang.Integer numFpUnpackFrequency = fpUnpackFrequency(iArrQuery[1], iArrQuery[2], band);
                return new com.shilapi.xcertplay.network.LegacyHotspotRadio.Reading(numFpUnpackFrequency, numFpUnpackFrequency == null ? "unrecognized driver frequency" : null);
            }
            return new com.shilapi.xcertplay.network.LegacyHotspotRadio.Reading(null, "driver frequency query errno=" + iArrQuery[0]);
        } catch (java.lang.LinkageError unused) {
            return new com.shilapi.xcertplay.network.LegacyHotspotRadio.Reading(null, "driver reader unavailable");
        }
    }

    public final java.lang.Integer fpUnpackFrequency(int i, int i2, java.lang.String str) {
        if (i <= 0 || i2 < 0 || i2 >= 10) {
            return null;
        }
        if (i2 == 0 && i < 1000) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(str, "2.4 GHz") && 1 <= i && i < 14) {
                return java.lang.Integer.valueOf((i * 5) + 2407);
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(str, "2.4 GHz") && i == 14) {
                return 2484;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(str, "5 GHz") || 32 > i || i >= 178) {
                return null;
            }
            return java.lang.Integer.valueOf((i * 5) + com.shilapi.xcertplay.adb.LocalAdb.READ_TIMEOUT_MS);
        }
        long j = i;
        for (int i3 = 0; i3 < i2; i3++) {
            j *= (long) 10;
        }
        long j2 = 1000000;
        if (j % j2 != 0) {
            return null;
        }
        long j3 = j / j2;
        java.lang.Integer numValueOf = java.lang.Integer.valueOf((int) j3);
        numValueOf.intValue();
        if ((2412 > j3 || j3 >= 2473 || (j3 - ((long) 2412)) % ((long) 5) != 0) && j3 != 2484 && (5160 > j3 || j3 >= 5886 || (j3 - ((long) com.shilapi.xcertplay.adb.LocalAdb.READ_TIMEOUT_MS)) % ((long) 5) != 0)) {
            return null;
        }
        return numValueOf;
    }

    /* JADX INFO: compiled from: LegacyHotspotRadio.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/network/LegacyHotspotRadio$Settled;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "frequency", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/lang/Integer;", "since", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "observe", "value", "nowMs", "(Ljava/lang/Integer;J)Ljava/lang/Integer;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Settled {
        private java.lang.Integer frequency;
        private long since;

        public final java.lang.Integer observe(java.lang.Integer value, long nowMs) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(value, this.frequency)) {
                this.frequency = value;
                this.since = nowMs;
            }
            if (value != null) {
                value.intValue();
                if (nowMs - this.since >= 2000) {
                    return value;
                }
            }
            return null;
        }
    }
}
