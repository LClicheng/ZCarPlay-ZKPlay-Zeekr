package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2LinkEngine.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Jc\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006)"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkConfig;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maxOutgoing", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maxOutgoingDelta", "acknowledgementTimeoutMillis", "zeroAcknowledgements", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "controlSessionVersion", "maximumQueuedPackets", "maximumOutOfOrderPackets", "maximumPendingOutputBytes", "maximumPendingEvents", "<init>", "(IIIZIIIII)V", "getMaxOutgoing", "()I", "getMaxOutgoingDelta", "getAcknowledgementTimeoutMillis", "getZeroAcknowledgements", "()Z", "getControlSessionVersion", "getMaximumQueuedPackets", "getMaximumOutOfOrderPackets", "getMaximumPendingOutputBytes", "getMaximumPendingEvents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Iap2LinkConfig {
    private final int acknowledgementTimeoutMillis;
    private final int controlSessionVersion;
    private final int maxOutgoing;
    private final int maxOutgoingDelta;
    private final int maximumOutOfOrderPackets;
    private final int maximumPendingEvents;
    private final int maximumPendingOutputBytes;
    private final int maximumQueuedPackets;
    private final boolean zeroAcknowledgements;

    public Iap2LinkConfig() {
        this(0, 0, 0, false, 0, 0, 0, 0, 0, 511, null);
    }

    public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2LinkConfig copy$default(com.shilapi.xcertplay.transport.Iap2LinkConfig iap2LinkConfig, int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, int i8, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            i = iap2LinkConfig.maxOutgoing;
        }
        if ((i9 & 2) != 0) {
            i2 = iap2LinkConfig.maxOutgoingDelta;
        }
        if ((i9 & 4) != 0) {
            i3 = iap2LinkConfig.acknowledgementTimeoutMillis;
        }
        if ((i9 & 8) != 0) {
            z = iap2LinkConfig.zeroAcknowledgements;
        }
        if ((i9 & 16) != 0) {
            i4 = iap2LinkConfig.controlSessionVersion;
        }
        if ((i9 & 32) != 0) {
            i5 = iap2LinkConfig.maximumQueuedPackets;
        }
        if ((i9 & 64) != 0) {
            i6 = iap2LinkConfig.maximumOutOfOrderPackets;
        }
        if ((i9 & 128) != 0) {
            i7 = iap2LinkConfig.maximumPendingOutputBytes;
        }
        if ((i9 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0) {
            i8 = iap2LinkConfig.maximumPendingEvents;
        }
        int i10 = i7;
        int i11 = i8;
        int i12 = i5;
        int i13 = i6;
        int i14 = i4;
        int i15 = i3;
        return iap2LinkConfig.copy(i, i2, i15, z, i14, i12, i13, i10, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxOutgoing() {
        return this.maxOutgoing;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxOutgoingDelta() {
        return this.maxOutgoingDelta;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAcknowledgementTimeoutMillis() {
        return this.acknowledgementTimeoutMillis;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getZeroAcknowledgements() {
        return this.zeroAcknowledgements;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getControlSessionVersion() {
        return this.controlSessionVersion;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMaximumQueuedPackets() {
        return this.maximumQueuedPackets;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMaximumOutOfOrderPackets() {
        return this.maximumOutOfOrderPackets;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getMaximumPendingOutputBytes() {
        return this.maximumPendingOutputBytes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getMaximumPendingEvents() {
        return this.maximumPendingEvents;
    }

    public final com.shilapi.xcertplay.transport.Iap2LinkConfig copy(int maxOutgoing, int maxOutgoingDelta, int acknowledgementTimeoutMillis, boolean zeroAcknowledgements, int controlSessionVersion, int maximumQueuedPackets, int maximumOutOfOrderPackets, int maximumPendingOutputBytes, int maximumPendingEvents) {
        return new com.shilapi.xcertplay.transport.Iap2LinkConfig(maxOutgoing, maxOutgoingDelta, acknowledgementTimeoutMillis, zeroAcknowledgements, controlSessionVersion, maximumQueuedPackets, maximumOutOfOrderPackets, maximumPendingOutputBytes, maximumPendingEvents);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.transport.Iap2LinkConfig)) {
            return false;
        }
        com.shilapi.xcertplay.transport.Iap2LinkConfig iap2LinkConfig = (com.shilapi.xcertplay.transport.Iap2LinkConfig) other;
        return this.maxOutgoing == iap2LinkConfig.maxOutgoing && this.maxOutgoingDelta == iap2LinkConfig.maxOutgoingDelta && this.acknowledgementTimeoutMillis == iap2LinkConfig.acknowledgementTimeoutMillis && this.zeroAcknowledgements == iap2LinkConfig.zeroAcknowledgements && this.controlSessionVersion == iap2LinkConfig.controlSessionVersion && this.maximumQueuedPackets == iap2LinkConfig.maximumQueuedPackets && this.maximumOutOfOrderPackets == iap2LinkConfig.maximumOutOfOrderPackets && this.maximumPendingOutputBytes == iap2LinkConfig.maximumPendingOutputBytes && this.maximumPendingEvents == iap2LinkConfig.maximumPendingEvents;
    }

    public int hashCode() {
        return (((((((((((((((java.lang.Integer.hashCode(this.maxOutgoing) * 31) + java.lang.Integer.hashCode(this.maxOutgoingDelta)) * 31) + java.lang.Integer.hashCode(this.acknowledgementTimeoutMillis)) * 31) + java.lang.Boolean.hashCode(this.zeroAcknowledgements)) * 31) + java.lang.Integer.hashCode(this.controlSessionVersion)) * 31) + java.lang.Integer.hashCode(this.maximumQueuedPackets)) * 31) + java.lang.Integer.hashCode(this.maximumOutOfOrderPackets)) * 31) + java.lang.Integer.hashCode(this.maximumPendingOutputBytes)) * 31) + java.lang.Integer.hashCode(this.maximumPendingEvents);
    }

    public java.lang.String toString() {
        return "Iap2LinkConfig(maxOutgoing=" + this.maxOutgoing + ", maxOutgoingDelta=" + this.maxOutgoingDelta + ", acknowledgementTimeoutMillis=" + this.acknowledgementTimeoutMillis + ", zeroAcknowledgements=" + this.zeroAcknowledgements + ", controlSessionVersion=" + this.controlSessionVersion + ", maximumQueuedPackets=" + this.maximumQueuedPackets + ", maximumOutOfOrderPackets=" + this.maximumOutOfOrderPackets + ", maximumPendingOutputBytes=" + this.maximumPendingOutputBytes + ", maximumPendingEvents=" + this.maximumPendingEvents + ")";
    }

    public Iap2LinkConfig(int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, int i8) {
        this.maxOutgoing = i;
        this.maxOutgoingDelta = i2;
        this.acknowledgementTimeoutMillis = i3;
        this.zeroAcknowledgements = z;
        this.controlSessionVersion = i4;
        this.maximumQueuedPackets = i5;
        this.maximumOutOfOrderPackets = i6;
        this.maximumPendingOutputBytes = i7;
        this.maximumPendingEvents = i8;
        if (i < 0 || i >= 256) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (i2 < 0 || i2 >= 256) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (i3 < 0 || i3 >= 65536) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (i4 < 0 || i4 >= 256) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (1 > i5 || i5 >= 257) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (1 > i6 || i6 >= 257) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (i7 < 1) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (i8 < 1) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Iap2LinkConfig(int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, int i8, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        i = (i9 & 1) != 0 ? 30 : i;
        i2 = (i9 & 2) != 0 ? 0 : i2;
        i3 = (i9 & 4) != 0 ? com.shilapi.xcertplay.settings.ZCarPlayDashboard.HERO_ART_MIN_WIDTH_DP : i3;
        z = (i9 & 8) != 0 ? false : z;
        i4 = (i9 & 16) != 0 ? 1 : i4;
        i5 = (i9 & 32) != 0 ? 64 : i5;
        i6 = (i9 & 64) != 0 ? 64 : i6;
        i7 = (i9 & 128) != 0 ? 1048576 : i7;
        int i10 = com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK;
        if ((i9 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) == 0) {
            i10 = i8;
        }
        this(i, i2, i3, z, i4, i5, i6, i7, i10);
    }

    public final int fpFetchMaxOutgoing() {
        return this.maxOutgoing;
    }

    public final int fpFetchMaxOutgoingDelta() {
        return this.maxOutgoingDelta;
    }

    public final int fpFetchAcknowledgementDeadlineMs() {
        return this.acknowledgementTimeoutMillis;
    }

    public final boolean fpFetchZeroAcknowledgements() {
        return this.zeroAcknowledgements;
    }

    public final int fpFetchControlSessRev() {
        return this.controlSessionVersion;
    }

    public final int fpFetchMaximumQueuedPackets() {
        return this.maximumQueuedPackets;
    }

    public final int fpFetchMaximumOutOfOrderPackets() {
        return this.maximumOutOfOrderPackets;
    }

    public final int fpFetchMaximumQueuedOutBytes() {
        return this.maximumPendingOutputBytes;
    }

    public final int fpFetchMaximumQueuedEvents() {
        return this.maximumPendingEvents;
    }
}
