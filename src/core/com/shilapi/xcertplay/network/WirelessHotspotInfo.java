package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WirelessHotspotManager.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0019\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010,\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/shilapi/xcertplay/network/WirelessHotspotInfo;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "passphrase", "security", "Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;", "channel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frequencyMHz", "bssid", "interfaceName", "hostAddress", "Ljava/net/InetAddress;", "bandLabel", "backend", "Lcom/shilapi/xcertplay/network/WirelessHotspotBackend;", "hostAddresses", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "accessPointBssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/net/InetAddress;Ljava/lang/String;Lcom/shilapi/xcertplay/network/WirelessHotspotBackend;Ljava/util/List;[B)V", "getSsid", "()Ljava/lang/String;", "getPassphrase", "getSecurity", "()Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;", "getChannel", "()I", "getFrequencyMHz", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBssid", "getInterfaceName", "getHostAddress", "()Ljava/net/InetAddress;", "getBandLabel", "getBackend", "()Lcom/shilapi/xcertplay/network/WirelessHotspotBackend;", "getHostAddresses", "()Ljava/util/List;", "getAccessPointBssid", "()[B", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WirelessHotspotInfo {
    private final byte[] accessPointBssid;
    private final com.shilapi.xcertplay.network.WirelessHotspotBackend backend;
    private final java.lang.String bandLabel;
    private final java.lang.String bssid;
    private final int channel;
    private final java.lang.Integer frequencyMHz;
    private final java.net.InetAddress hostAddress;
    private final java.util.List<java.net.InetAddress> hostAddresses;
    private final java.lang.String interfaceName;
    private final java.lang.String passphrase;
    private final com.shilapi.xcertplay.transport.Iap2WirelessSecurity security;
    private final java.lang.String ssid;

    /* JADX WARN: Multi-variable type inference failed */
    public WirelessHotspotInfo(java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.transport.Iap2WirelessSecurity iap2WirelessSecurity, int i, java.lang.Integer num, java.lang.String str3, java.lang.String str4, java.net.InetAddress inetAddress, java.lang.String str5, com.shilapi.xcertplay.network.WirelessHotspotBackend wirelessHotspotBackend, java.util.List<? extends java.net.InetAddress> list, byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "passphrase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2WirelessSecurity, "security");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "bandLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wirelessHotspotBackend, "backend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "hostAddresses");
        this.ssid = str;
        this.passphrase = str2;
        this.security = iap2WirelessSecurity;
        this.channel = i;
        this.frequencyMHz = num;
        this.bssid = str3;
        this.interfaceName = str4;
        this.hostAddress = inetAddress;
        this.bandLabel = str5;
        this.backend = wirelessHotspotBackend;
        this.hostAddresses = list;
        this.accessPointBssid = bArr;
    }

    public final java.lang.String getSsid() {
        return this.ssid;
    }

    public final java.lang.String getPassphrase() {
        return this.passphrase;
    }

    /* JADX INFO: renamed from: fpFetchSecurity, reason: from getter */
    public final com.shilapi.xcertplay.transport.Iap2WirelessSecurity getSecurity() {
        return this.security;
    }

    public final int getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: fpFetchFrequencyMHz, reason: from getter */
    public final java.lang.Integer getFrequencyMHz() {
        return this.frequencyMHz;
    }

    public final java.lang.String getBssid() {
        return this.bssid;
    }

    public final java.lang.String getInterfaceName() {
        return this.interfaceName;
    }

    public final java.net.InetAddress getHostAddress() {
        return this.hostAddress;
    }

    /* JADX INFO: renamed from: fpFetchFreqCaption, reason: from getter */
    public final java.lang.String getBandLabel() {
        return this.bandLabel;
    }

    /* JADX INFO: renamed from: fpFetchBackend, reason: from getter */
    public final com.shilapi.xcertplay.network.WirelessHotspotBackend getBackend() {
        return this.backend;
    }

    public /* synthetic */ WirelessHotspotInfo(java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.transport.Iap2WirelessSecurity iap2WirelessSecurity, int i, java.lang.Integer num, java.lang.String str3, java.lang.String str4, java.net.InetAddress inetAddress, java.lang.String str5, com.shilapi.xcertplay.network.WirelessHotspotBackend wirelessHotspotBackend, java.util.List list, byte[] bArr, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, iap2WirelessSecurity, i, num, str3, str4, inetAddress, str5, wirelessHotspotBackend, (i2 & 1024) != 0 ? kotlin.collections.CollectionsKt.listOfNotNull(inetAddress) : list, (i2 & 2048) != 0 ? null : bArr);
    }

    public final java.util.List<java.net.InetAddress> getHostAddresses() {
        return this.hostAddresses;
    }

    /* JADX INFO: renamed from: fpFetchAccessPointBssid, reason: from getter */
    public final byte[] getAccessPointBssid() {
        return this.accessPointBssid;
    }

    public java.lang.String toString() {
        return "WirelessHotspotInfo(backend=" + this.backend.getLabel() + ", ssid='" + this.ssid + "', passphrase=<redacted>, security=" + this.security + ", channel=" + this.channel + ", frequencyMHz=" + this.frequencyMHz + ", bssid='" + this.bssid + "', interfaceName=" + this.interfaceName + ", hostAddress=" + this.hostAddress + ", bandLabel='" + this.bandLabel + "')";
    }
}
