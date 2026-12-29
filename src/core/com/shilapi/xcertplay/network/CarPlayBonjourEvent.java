package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarPlayBonjour.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Discovery", "Resolved", "Probed", "ProbeProgress", "ProbeFailed", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$Discovery;", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$ProbeFailed;", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$ProbeProgress;", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$Probed;", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$Resolved;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CarPlayBonjourEvent {

    /* JADX INFO: compiled from: CarPlayBonjour.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$Discovery;", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent;", "stage", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$Discovery$Stage;", "ipv4Count", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ipv6Count", "<init>", "(Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$Discovery$Stage;II)V", "getStage", "()Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$Discovery$Stage;", "getIpv4Count", "()I", "getIpv6Count", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Stage", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Discovery implements com.shilapi.xcertplay.network.CarPlayBonjourEvent {
        private final int ipv4Count;
        private final int ipv6Count;
        private final com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage stage;

        /* JADX INFO: compiled from: CarPlayBonjour.kt */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$Discovery$Stage;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "ADDED", "NO_MATCHING_ADDRESS", "INVALID_PORT", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum Stage {
            ADDED,
            NO_MATCHING_ADDRESS,
            INVALID_PORT;

            private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

            public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage> getEntries() {
                return $ENTRIES;
            }
        }

        public static /* synthetic */ com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery copy$default(com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery discovery, com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage stage, int i, int i2, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                stage = discovery.stage;
            }
            if ((i3 & 2) != 0) {
                i = discovery.ipv4Count;
            }
            if ((i3 & 4) != 0) {
                i2 = discovery.ipv6Count;
            }
            return discovery.copy(stage, i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage getStage() {
            return this.stage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIpv4Count() {
            return this.ipv4Count;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getIpv6Count() {
            return this.ipv6Count;
        }

        public final com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery copy(com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage stage, int ipv4Count, int ipv6Count) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stage, "stage");
            return new com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery(stage, ipv4Count, ipv6Count);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery)) {
                return false;
            }
            com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery discovery = (com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery) other;
            return this.stage == discovery.stage && this.ipv4Count == discovery.ipv4Count && this.ipv6Count == discovery.ipv6Count;
        }

        public int hashCode() {
            return (((this.stage.hashCode() * 31) + java.lang.Integer.hashCode(this.ipv4Count)) * 31) + java.lang.Integer.hashCode(this.ipv6Count);
        }

        public java.lang.String toString() {
            return "Discovery(stage=" + this.stage + ", ipv4Count=" + this.ipv4Count + ", ipv6Count=" + this.ipv6Count + ")";
        }

        public Discovery(com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage stage, int i, int i2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stage, "stage");
            this.stage = stage;
            this.ipv4Count = i;
            this.ipv6Count = i2;
        }

        public /* synthetic */ Discovery(com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage stage, int i, int i2, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(stage, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
        }

        public final int fpFetchIpv4Tally() {
            return this.ipv4Count;
        }

        public final int fpFetchIpv6Tally() {
            return this.ipv6Count;
        }

        public final com.shilapi.xcertplay.network.CarPlayBonjourEvent.Discovery.Stage getStage() {
            return this.stage;
        }
    }

    /* JADX INFO: compiled from: CarPlayBonjour.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$Resolved;", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent;", "endpoint", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEndpoint;", "<init>", "(Lcom/shilapi/xcertplay/network/CarPlayBonjourEndpoint;)V", "getEndpoint", "()Lcom/shilapi/xcertplay/network/CarPlayBonjourEndpoint;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Resolved implements com.shilapi.xcertplay.network.CarPlayBonjourEvent {
        private final com.shilapi.xcertplay.network.CarPlayBonjourEndpoint endpoint;

        public static /* synthetic */ com.shilapi.xcertplay.network.CarPlayBonjourEvent.Resolved copy$default(com.shilapi.xcertplay.network.CarPlayBonjourEvent.Resolved resolved, com.shilapi.xcertplay.network.CarPlayBonjourEndpoint carPlayBonjourEndpoint, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                carPlayBonjourEndpoint = resolved.endpoint;
            }
            return resolved.copy(carPlayBonjourEndpoint);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.network.CarPlayBonjourEndpoint getEndpoint() {
            return this.endpoint;
        }

        public final com.shilapi.xcertplay.network.CarPlayBonjourEvent.Resolved copy(com.shilapi.xcertplay.network.CarPlayBonjourEndpoint endpoint) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            return new com.shilapi.xcertplay.network.CarPlayBonjourEvent.Resolved(endpoint);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.Resolved) && kotlin.jvm.internal.Intrinsics.areEqual(this.endpoint, ((com.shilapi.xcertplay.network.CarPlayBonjourEvent.Resolved) other).endpoint);
        }

        public int hashCode() {
            return this.endpoint.hashCode();
        }

        public java.lang.String toString() {
            return "Resolved(endpoint=" + this.endpoint + ")";
        }

        public Resolved(com.shilapi.xcertplay.network.CarPlayBonjourEndpoint carPlayBonjourEndpoint) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayBonjourEndpoint, "endpoint");
            this.endpoint = carPlayBonjourEndpoint;
        }

        public final com.shilapi.xcertplay.network.CarPlayBonjourEndpoint getEndpoint() {
            return this.endpoint;
        }
    }

    /* JADX INFO: compiled from: CarPlayBonjour.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$Probed;", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent;", "endpoint", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEndpoint;", "attempts", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "statusLine", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "Ljava/io/IOException;", "<init>", "(Lcom/shilapi/xcertplay/network/CarPlayBonjourEndpoint;ILjava/lang/String;Ljava/io/IOException;)V", "getEndpoint", "()Lcom/shilapi/xcertplay/network/CarPlayBonjourEndpoint;", "getAttempts", "()I", "getStatusLine", "()Ljava/lang/String;", "getError", "()Ljava/io/IOException;", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Probed implements com.shilapi.xcertplay.network.CarPlayBonjourEvent {
        private final int attempts;
        private final com.shilapi.xcertplay.network.CarPlayBonjourEndpoint endpoint;
        private final java.io.IOException error;
        private final java.lang.String statusLine;

        public static /* synthetic */ com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed copy$default(com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed probed, com.shilapi.xcertplay.network.CarPlayBonjourEndpoint carPlayBonjourEndpoint, int i, java.lang.String str, java.io.IOException iOException, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                carPlayBonjourEndpoint = probed.endpoint;
            }
            if ((i2 & 2) != 0) {
                i = probed.attempts;
            }
            if ((i2 & 4) != 0) {
                str = probed.statusLine;
            }
            if ((i2 & 8) != 0) {
                iOException = probed.error;
            }
            return probed.copy(carPlayBonjourEndpoint, i, str, iOException);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.network.CarPlayBonjourEndpoint getEndpoint() {
            return this.endpoint;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAttempts() {
            return this.attempts;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getStatusLine() {
            return this.statusLine;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final java.io.IOException getError() {
            return this.error;
        }

        public final com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed copy(com.shilapi.xcertplay.network.CarPlayBonjourEndpoint endpoint, int attempts, java.lang.String statusLine, java.io.IOException error) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            return new com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed(endpoint, attempts, statusLine, error);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed)) {
                return false;
            }
            com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed probed = (com.shilapi.xcertplay.network.CarPlayBonjourEvent.Probed) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.endpoint, probed.endpoint) && this.attempts == probed.attempts && kotlin.jvm.internal.Intrinsics.areEqual(this.statusLine, probed.statusLine) && kotlin.jvm.internal.Intrinsics.areEqual(this.error, probed.error);
        }

        public int hashCode() {
            int iHashCode = ((this.endpoint.hashCode() * 31) + java.lang.Integer.hashCode(this.attempts)) * 31;
            java.lang.String str = this.statusLine;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            java.io.IOException iOException = this.error;
            return iHashCode2 + (iOException != null ? iOException.hashCode() : 0);
        }

        public java.lang.String toString() {
            return "Probed(endpoint=" + this.endpoint + ", attempts=" + this.attempts + ", statusLine=" + this.statusLine + ", error=" + this.error + ")";
        }

        public Probed(com.shilapi.xcertplay.network.CarPlayBonjourEndpoint carPlayBonjourEndpoint, int i, java.lang.String str, java.io.IOException iOException) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayBonjourEndpoint, "endpoint");
            this.endpoint = carPlayBonjourEndpoint;
            this.attempts = i;
            this.statusLine = str;
            this.error = iOException;
        }

        public final com.shilapi.xcertplay.network.CarPlayBonjourEndpoint getEndpoint() {
            return this.endpoint;
        }

        public final int fpFetchAttempts() {
            return this.attempts;
        }

        public final java.lang.String fpFetchStateLine() {
            return this.statusLine;
        }

        public final java.io.IOException getError() {
            return this.error;
        }
    }

    /* JADX INFO: compiled from: CarPlayBonjour.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$ProbeProgress;", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent;", "stage", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$ProbeProgress$Stage;", "attempt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ipv6", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$ProbeProgress$Stage;IZ)V", "getStage", "()Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$ProbeProgress$Stage;", "getAttempt", "()I", "getIpv6", "()Z", "component1", "component2", "component3", "copy", "equals", "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Stage", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ProbeProgress implements com.shilapi.xcertplay.network.CarPlayBonjourEvent {
        private final int attempt;
        private final boolean ipv6;
        private final com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage stage;

        /* JADX INFO: compiled from: CarPlayBonjour.kt */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$ProbeProgress$Stage;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "CONNECTING", "TCP_CONNECTED", "REQUEST_SENT", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum Stage {
            CONNECTING,
            TCP_CONNECTED,
            REQUEST_SENT;

            private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

            public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage> getEntries() {
                return $ENTRIES;
            }
        }

        public static /* synthetic */ com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress copy$default(com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress probeProgress, com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage stage, int i, boolean z, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                stage = probeProgress.stage;
            }
            if ((i2 & 2) != 0) {
                i = probeProgress.attempt;
            }
            if ((i2 & 4) != 0) {
                z = probeProgress.ipv6;
            }
            return probeProgress.copy(stage, i, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage getStage() {
            return this.stage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAttempt() {
            return this.attempt;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIpv6() {
            return this.ipv6;
        }

        public final com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress copy(com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage stage, int attempt, boolean ipv6) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stage, "stage");
            return new com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress(stage, attempt, ipv6);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress)) {
                return false;
            }
            com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress probeProgress = (com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress) other;
            return this.stage == probeProgress.stage && this.attempt == probeProgress.attempt && this.ipv6 == probeProgress.ipv6;
        }

        public int hashCode() {
            return (((this.stage.hashCode() * 31) + java.lang.Integer.hashCode(this.attempt)) * 31) + java.lang.Boolean.hashCode(this.ipv6);
        }

        public java.lang.String toString() {
            return "ProbeProgress(stage=" + this.stage + ", attempt=" + this.attempt + ", ipv6=" + this.ipv6 + ")";
        }

        public ProbeProgress(com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage stage, int i, boolean z) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stage, "stage");
            this.stage = stage;
            this.attempt = i;
            this.ipv6 = z;
        }

        public final boolean fpFetchIpv6() {
            return this.ipv6;
        }

        public final int getAttempt() {
            return this.attempt;
        }

        public final com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage getStage() {
            return this.stage;
        }
    }

    /* JADX INFO: compiled from: CarPlayBonjour.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$ProbeFailed;", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent;", "stage", "Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$ProbeProgress$Stage;", "attempt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "Ljava/io/IOException;", "<init>", "(Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$ProbeProgress$Stage;ILjava/io/IOException;)V", "getStage", "()Lcom/shilapi/xcertplay/network/CarPlayBonjourEvent$ProbeProgress$Stage;", "getAttempt", "()I", "getError", "()Ljava/io/IOException;", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ProbeFailed implements com.shilapi.xcertplay.network.CarPlayBonjourEvent {
        private final int attempt;
        private final java.io.IOException error;
        private final com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage stage;

        public static /* synthetic */ com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeFailed copy$default(com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeFailed probeFailed, com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage stage, int i, java.io.IOException iOException, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                stage = probeFailed.stage;
            }
            if ((i2 & 2) != 0) {
                i = probeFailed.attempt;
            }
            if ((i2 & 4) != 0) {
                iOException = probeFailed.error;
            }
            return probeFailed.copy(stage, i, iOException);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage getStage() {
            return this.stage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAttempt() {
            return this.attempt;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.io.IOException getError() {
            return this.error;
        }

        public final com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeFailed copy(com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage stage, int attempt, java.io.IOException error) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stage, "stage");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
            return new com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeFailed(stage, attempt, error);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeFailed)) {
                return false;
            }
            com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeFailed probeFailed = (com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeFailed) other;
            return this.stage == probeFailed.stage && this.attempt == probeFailed.attempt && kotlin.jvm.internal.Intrinsics.areEqual(this.error, probeFailed.error);
        }

        public int hashCode() {
            return (((this.stage.hashCode() * 31) + java.lang.Integer.hashCode(this.attempt)) * 31) + this.error.hashCode();
        }

        public java.lang.String toString() {
            return "ProbeFailed(stage=" + this.stage + ", attempt=" + this.attempt + ", error=" + this.error + ")";
        }

        public ProbeFailed(com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage stage, int i, java.io.IOException iOException) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stage, "stage");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iOException, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
            this.stage = stage;
            this.attempt = i;
            this.error = iOException;
        }

        public final int getAttempt() {
            return this.attempt;
        }

        public final java.io.IOException getError() {
            return this.error;
        }

        public final com.shilapi.xcertplay.network.CarPlayBonjourEvent.ProbeProgress.Stage getStage() {
            return this.stage;
        }
    }
}
