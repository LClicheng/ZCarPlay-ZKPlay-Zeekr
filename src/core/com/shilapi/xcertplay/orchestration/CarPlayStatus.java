package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayController.kt */
@kotlin.Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0018\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0018\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123¨\u00064"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DiscoveringMfi", "WaitingForMfi", "RequestingMfiPermission", "MfiReady", "StartingHotspot", "HotspotReady", "WaitingForPairedIphone", "ConnectingBluetooth", "RunningWireless", "WirelessActive", "WirelessActiveFallback", "DiscoveringIphone", "WaitingForIphone", "IphoneNotListed", "RequestingIphonePermission", "WaitingForReenumeration", "SelectingConfiguration", "OpeningDataPaths", "Pairing", "ConnectingControl", "AttachingNetwork", "RunningControl", "ControlEnded", "Failed", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$AttachingNetwork;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$ConnectingBluetooth;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$ConnectingControl;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$ControlEnded;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$DiscoveringIphone;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$DiscoveringMfi;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$Failed;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$HotspotReady;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$IphoneNotListed;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$MfiReady;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$OpeningDataPaths;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$Pairing;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$RequestingIphonePermission;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$RequestingMfiPermission;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$RunningControl;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$RunningWireless;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$SelectingConfiguration;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$StartingHotspot;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$WaitingForIphone;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$WaitingForMfi;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$WaitingForPairedIphone;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$WaitingForReenumeration;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$WirelessActive;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$WirelessActiveFallback;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CarPlayStatus {
    public /* synthetic */ CarPlayStatus(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$DiscoveringMfi;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DiscoveringMfi extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.DiscoveringMfi INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.DiscoveringMfi();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.DiscoveringMfi)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1203641969;
        }

        public java.lang.String toString() {
            return "DiscoveringMfi";
        }

        private DiscoveringMfi() {
            super(null);
        }
    }

    private CarPlayStatus() {
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$WaitingForMfi;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class WaitingForMfi extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForMfi INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForMfi();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForMfi)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1382976420;
        }

        public java.lang.String toString() {
            return "WaitingForMfi";
        }

        private WaitingForMfi() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$RequestingMfiPermission;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RequestingMfiPermission extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.RequestingMfiPermission INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.RequestingMfiPermission();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.RequestingMfiPermission)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1671484172;
        }

        public java.lang.String toString() {
            return "RequestingMfiPermission";
        }

        private RequestingMfiPermission() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$MfiReady;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MfiReady extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.MfiReady INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.MfiReady();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.MfiReady)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1629154635;
        }

        public java.lang.String toString() {
            return "MfiReady";
        }

        private MfiReady() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$StartingHotspot;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StartingHotspot extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.StartingHotspot INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.StartingHotspot();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.StartingHotspot)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1742142391;
        }

        public java.lang.String toString() {
            return "StartingHotspot";
        }

        private StartingHotspot() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$HotspotReady;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "ssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "band", "channel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bssid", "address", "backend", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSsid", "()Ljava/lang/String;", "getBand", "getChannel", "()I", "getBssid", "getAddress", "getBackend", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HotspotReady extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        private final java.lang.String address;
        private final java.lang.String backend;
        private final java.lang.String band;
        private final java.lang.String bssid;
        private final int channel;
        private final java.lang.String ssid;

        public static /* synthetic */ com.shilapi.xcertplay.orchestration.CarPlayStatus.HotspotReady copy$default(com.shilapi.xcertplay.orchestration.CarPlayStatus.HotspotReady hotspotReady, java.lang.String str, java.lang.String str2, int i, java.lang.String str3, java.lang.String str4, java.lang.String str5, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                str = hotspotReady.ssid;
            }
            if ((i2 & 2) != 0) {
                str2 = hotspotReady.band;
            }
            if ((i2 & 4) != 0) {
                i = hotspotReady.channel;
            }
            if ((i2 & 8) != 0) {
                str3 = hotspotReady.bssid;
            }
            if ((i2 & 16) != 0) {
                str4 = hotspotReady.address;
            }
            if ((i2 & 32) != 0) {
                str5 = hotspotReady.backend;
            }
            java.lang.String str6 = str4;
            java.lang.String str7 = str5;
            return hotspotReady.copy(str, str2, i, str3, str6, str7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getSsid() {
            return this.ssid;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getBand() {
            return this.band;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getChannel() {
            return this.channel;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final java.lang.String getBssid() {
            return this.bssid;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final java.lang.String getAddress() {
            return this.address;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final java.lang.String getBackend() {
            return this.backend;
        }

        public final com.shilapi.xcertplay.orchestration.CarPlayStatus.HotspotReady copy(java.lang.String ssid, java.lang.String band, int channel, java.lang.String bssid, java.lang.String address, java.lang.String backend) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ssid, "ssid");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(band, "band");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bssid, "bssid");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(address, "address");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backend, "backend");
            return new com.shilapi.xcertplay.orchestration.CarPlayStatus.HotspotReady(ssid, band, channel, bssid, address, backend);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.HotspotReady)) {
                return false;
            }
            com.shilapi.xcertplay.orchestration.CarPlayStatus.HotspotReady hotspotReady = (com.shilapi.xcertplay.orchestration.CarPlayStatus.HotspotReady) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.ssid, hotspotReady.ssid) && kotlin.jvm.internal.Intrinsics.areEqual(this.band, hotspotReady.band) && this.channel == hotspotReady.channel && kotlin.jvm.internal.Intrinsics.areEqual(this.bssid, hotspotReady.bssid) && kotlin.jvm.internal.Intrinsics.areEqual(this.address, hotspotReady.address) && kotlin.jvm.internal.Intrinsics.areEqual(this.backend, hotspotReady.backend);
        }

        public int hashCode() {
            return (((((((((this.ssid.hashCode() * 31) + this.band.hashCode()) * 31) + java.lang.Integer.hashCode(this.channel)) * 31) + this.bssid.hashCode()) * 31) + this.address.hashCode()) * 31) + this.backend.hashCode();
        }

        public java.lang.String toString() {
            return "HotspotReady(ssid=" + this.ssid + ", band=" + this.band + ", channel=" + this.channel + ", bssid=" + this.bssid + ", address=" + this.address + ", backend=" + this.backend + ")";
        }

        public final java.lang.String getSsid() {
            return this.ssid;
        }

        public final java.lang.String getBand() {
            return this.band;
        }

        public final int getChannel() {
            return this.channel;
        }

        public final java.lang.String getBssid() {
            return this.bssid;
        }

        public final java.lang.String getAddress() {
            return this.address;
        }

        public final java.lang.String fpFetchBackend() {
            return this.backend;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HotspotReady(java.lang.String str, java.lang.String str2, int i, java.lang.String str3, java.lang.String str4, java.lang.String str5) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "band");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "bssid");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "address");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "backend");
            this.ssid = str;
            this.band = str2;
            this.channel = i;
            this.bssid = str3;
            this.address = str4;
            this.backend = str5;
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$WaitingForPairedIphone;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class WaitingForPairedIphone extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForPairedIphone INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForPairedIphone();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForPairedIphone)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1962897426;
        }

        public java.lang.String toString() {
            return "WaitingForPairedIphone";
        }

        private WaitingForPairedIphone() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$ConnectingBluetooth;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ConnectingBluetooth extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.ConnectingBluetooth INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.ConnectingBluetooth();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.ConnectingBluetooth)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 49871902;
        }

        public java.lang.String toString() {
            return "ConnectingBluetooth";
        }

        private ConnectingBluetooth() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$RunningWireless;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RunningWireless extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.RunningWireless INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.RunningWireless();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.RunningWireless)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1755758651;
        }

        public java.lang.String toString() {
            return "RunningWireless";
        }

        private RunningWireless() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$WirelessActive;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class WirelessActive extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.WirelessActive INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.WirelessActive();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.WirelessActive)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -2033709572;
        }

        public java.lang.String toString() {
            return "WirelessActive";
        }

        private WirelessActive() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$WirelessActiveFallback;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class WirelessActiveFallback extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.WirelessActiveFallback INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.WirelessActiveFallback();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.WirelessActiveFallback)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -587047682;
        }

        public java.lang.String toString() {
            return "WirelessActiveFallback";
        }

        private WirelessActiveFallback() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$DiscoveringIphone;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DiscoveringIphone extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.DiscoveringIphone INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.DiscoveringIphone();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.DiscoveringIphone)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 878854822;
        }

        public java.lang.String toString() {
            return "DiscoveringIphone";
        }

        private DiscoveringIphone() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$WaitingForIphone;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class WaitingForIphone extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForIphone INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForIphone();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForIphone)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1265541305;
        }

        public java.lang.String toString() {
            return "WaitingForIphone";
        }

        private WaitingForIphone() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$IphoneNotListed;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "nonHubDeviceListed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Z)V", "getNonHubDeviceListed", "()Z", "component1", "copy", "equals", "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class IphoneNotListed extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        private final boolean nonHubDeviceListed;

        public static /* synthetic */ com.shilapi.xcertplay.orchestration.CarPlayStatus.IphoneNotListed copy$default(com.shilapi.xcertplay.orchestration.CarPlayStatus.IphoneNotListed iphoneNotListed, boolean z, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                z = iphoneNotListed.nonHubDeviceListed;
            }
            return iphoneNotListed.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getNonHubDeviceListed() {
            return this.nonHubDeviceListed;
        }

        public final com.shilapi.xcertplay.orchestration.CarPlayStatus.IphoneNotListed copy(boolean nonHubDeviceListed) {
            return new com.shilapi.xcertplay.orchestration.CarPlayStatus.IphoneNotListed(nonHubDeviceListed);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.IphoneNotListed) && this.nonHubDeviceListed == ((com.shilapi.xcertplay.orchestration.CarPlayStatus.IphoneNotListed) other).nonHubDeviceListed;
        }

        public int hashCode() {
            return java.lang.Boolean.hashCode(this.nonHubDeviceListed);
        }

        public java.lang.String toString() {
            return "IphoneNotListed(nonHubDeviceListed=" + this.nonHubDeviceListed + ")";
        }

        public IphoneNotListed(boolean z) {
            super(null);
            this.nonHubDeviceListed = z;
        }

        public final boolean fpFetchNonHubNodeListed() {
            return this.nonHubDeviceListed;
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$RequestingIphonePermission;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RequestingIphonePermission extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.RequestingIphonePermission INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.RequestingIphonePermission();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.RequestingIphonePermission)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 925813023;
        }

        public java.lang.String toString() {
            return "RequestingIphonePermission";
        }

        private RequestingIphonePermission() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$WaitingForReenumeration;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class WaitingForReenumeration extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForReenumeration INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForReenumeration();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForReenumeration)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1184111200;
        }

        public java.lang.String toString() {
            return "WaitingForReenumeration";
        }

        private WaitingForReenumeration() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$SelectingConfiguration;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SelectingConfiguration extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.SelectingConfiguration INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.SelectingConfiguration();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.SelectingConfiguration)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2001124072;
        }

        public java.lang.String toString() {
            return "SelectingConfiguration";
        }

        private SelectingConfiguration() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$OpeningDataPaths;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OpeningDataPaths extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.OpeningDataPaths INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.OpeningDataPaths();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.OpeningDataPaths)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 508757156;
        }

        public java.lang.String toString() {
            return "OpeningDataPaths";
        }

        private OpeningDataPaths() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$Pairing;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Pairing extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.Pairing INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.Pairing();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.Pairing)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1048855568;
        }

        public java.lang.String toString() {
            return "Pairing";
        }

        private Pairing() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$ConnectingControl;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ConnectingControl extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.ConnectingControl INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.ConnectingControl();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.ConnectingControl)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1047870157;
        }

        public java.lang.String toString() {
            return "ConnectingControl";
        }

        private ConnectingControl() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$AttachingNetwork;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AttachingNetwork extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.AttachingNetwork INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.AttachingNetwork();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.AttachingNetwork)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2102914985;
        }

        public java.lang.String toString() {
            return "AttachingNetwork";
        }

        private AttachingNetwork() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$RunningControl;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RunningControl extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.RunningControl INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.RunningControl();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.RunningControl)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1204259926;
        }

        public java.lang.String toString() {
            return "RunningControl";
        }

        private RunningControl() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$ControlEnded;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ControlEnded extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        public static final com.shilapi.xcertplay.orchestration.CarPlayStatus.ControlEnded INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayStatus.ControlEnded();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.ControlEnded)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -274653419;
        }

        public java.lang.String toString() {
            return "ControlEnded";
        }

        private ControlEnded() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$Failed;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wifiResetRequired", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "startupFailure", "Lcom/shilapi/xcertplay/network/WirelessStartupFailure;", "knownCause", "Lcom/shilapi/xcertplay/orchestration/ConnectionFailureCause;", "<init>", "(Ljava/lang/String;ZLcom/shilapi/xcertplay/network/WirelessStartupFailure;Lcom/shilapi/xcertplay/orchestration/ConnectionFailureCause;)V", "getMessage", "()Ljava/lang/String;", "getWifiResetRequired", "()Z", "getStartupFailure", "()Lcom/shilapi/xcertplay/network/WirelessStartupFailure;", "getKnownCause", "()Lcom/shilapi/xcertplay/orchestration/ConnectionFailureCause;", "component1", "component2", "component3", "component4", "copy", "equals", "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Failed extends com.shilapi.xcertplay.orchestration.CarPlayStatus {
        private final com.shilapi.xcertplay.orchestration.ConnectionFailureCause knownCause;
        private final java.lang.String message;
        private final com.shilapi.xcertplay.network.WirelessStartupFailure startupFailure;
        private final boolean wifiResetRequired;

        public static /* synthetic */ com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed copy$default(com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed failed, java.lang.String str, boolean z, com.shilapi.xcertplay.network.WirelessStartupFailure wirelessStartupFailure, com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCause, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = failed.message;
            }
            if ((i & 2) != 0) {
                z = failed.wifiResetRequired;
            }
            if ((i & 4) != 0) {
                wirelessStartupFailure = failed.startupFailure;
            }
            if ((i & 8) != 0) {
                connectionFailureCause = failed.knownCause;
            }
            return failed.copy(str, z, wirelessStartupFailure, connectionFailureCause);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getWifiResetRequired() {
            return this.wifiResetRequired;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final com.shilapi.xcertplay.network.WirelessStartupFailure getStartupFailure() {
            return this.startupFailure;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final com.shilapi.xcertplay.orchestration.ConnectionFailureCause getKnownCause() {
            return this.knownCause;
        }

        public final com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed copy(java.lang.String message, boolean wifiResetRequired, com.shilapi.xcertplay.network.WirelessStartupFailure startupFailure, com.shilapi.xcertplay.orchestration.ConnectionFailureCause knownCause) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
            return new com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed(message, wifiResetRequired, startupFailure, knownCause);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed)) {
                return false;
            }
            com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed failed = (com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.message, failed.message) && this.wifiResetRequired == failed.wifiResetRequired && this.startupFailure == failed.startupFailure && this.knownCause == failed.knownCause;
        }

        public int hashCode() {
            int iHashCode = ((this.message.hashCode() * 31) + java.lang.Boolean.hashCode(this.wifiResetRequired)) * 31;
            com.shilapi.xcertplay.network.WirelessStartupFailure wirelessStartupFailure = this.startupFailure;
            int iHashCode2 = (iHashCode + (wirelessStartupFailure == null ? 0 : wirelessStartupFailure.hashCode())) * 31;
            com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCause = this.knownCause;
            return iHashCode2 + (connectionFailureCause != null ? connectionFailureCause.hashCode() : 0);
        }

        public java.lang.String toString() {
            return "Failed(message=" + this.message + ", wifiResetRequired=" + this.wifiResetRequired + ", startupFailure=" + this.startupFailure + ", knownCause=" + this.knownCause + ")";
        }

        public /* synthetic */ Failed(java.lang.String str, boolean z, com.shilapi.xcertplay.network.WirelessStartupFailure wirelessStartupFailure, com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCause, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : wirelessStartupFailure, (i & 8) != 0 ? null : connectionFailureCause);
        }

        public final boolean fpFetchWlanRewindRequired() {
            return this.wifiResetRequired;
        }

        public final java.lang.String getMessage() {
            return this.message;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(java.lang.String str, boolean z, com.shilapi.xcertplay.network.WirelessStartupFailure wirelessStartupFailure, com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCause) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
            this.message = str;
            this.wifiResetRequired = z;
            this.startupFailure = wirelessStartupFailure;
            this.knownCause = connectionFailureCause;
        }

        public final com.shilapi.xcertplay.orchestration.ConnectionFailureCause fpFetchKnownCause() {
            return this.knownCause;
        }

        public final com.shilapi.xcertplay.network.WirelessStartupFailure fpFetchStartupFailure() {
            return this.startupFailure;
        }
    }
}
