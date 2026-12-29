package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarHotspotConfigWrite.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotCredentials;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "passphrase", "security", "Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;", "band", "Lcom/shilapi/xcertplay/orchestration/ManualHotspotBand;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;Lcom/shilapi/xcertplay/orchestration/ManualHotspotBand;)V", "getSsid", "()Ljava/lang/String;", "getPassphrase", "getSecurity", "()Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;", "getBand", "()Lcom/shilapi/xcertplay/orchestration/ManualHotspotBand;", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HotspotCredentials {
    private final com.shilapi.xcertplay.orchestration.ManualHotspotBand band;
    private final java.lang.String passphrase;
    private final com.shilapi.xcertplay.orchestration.ManualHotspotSecurity security;
    private final java.lang.String ssid;

    public static /* synthetic */ com.shilapi.xcertplay.network.HotspotCredentials copy$default(com.shilapi.xcertplay.network.HotspotCredentials hotspotCredentials, java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity, com.shilapi.xcertplay.orchestration.ManualHotspotBand manualHotspotBand, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = hotspotCredentials.ssid;
        }
        if ((i & 2) != 0) {
            str2 = hotspotCredentials.passphrase;
        }
        if ((i & 4) != 0) {
            manualHotspotSecurity = hotspotCredentials.security;
        }
        if ((i & 8) != 0) {
            manualHotspotBand = hotspotCredentials.band;
        }
        return hotspotCredentials.copy(str, str2, manualHotspotSecurity, manualHotspotBand);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getSsid() {
        return this.ssid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getPassphrase() {
        return this.passphrase;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final com.shilapi.xcertplay.orchestration.ManualHotspotSecurity getSecurity() {
        return this.security;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final com.shilapi.xcertplay.orchestration.ManualHotspotBand getBand() {
        return this.band;
    }

    public final com.shilapi.xcertplay.network.HotspotCredentials copy(java.lang.String ssid, java.lang.String passphrase, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity security, com.shilapi.xcertplay.orchestration.ManualHotspotBand band) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ssid, "ssid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(passphrase, "passphrase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(security, "security");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(band, "band");
        return new com.shilapi.xcertplay.network.HotspotCredentials(ssid, passphrase, security, band);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.network.HotspotCredentials)) {
            return false;
        }
        com.shilapi.xcertplay.network.HotspotCredentials hotspotCredentials = (com.shilapi.xcertplay.network.HotspotCredentials) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.ssid, hotspotCredentials.ssid) && kotlin.jvm.internal.Intrinsics.areEqual(this.passphrase, hotspotCredentials.passphrase) && this.security == hotspotCredentials.security && this.band == hotspotCredentials.band;
    }

    public int hashCode() {
        return (((((this.ssid.hashCode() * 31) + this.passphrase.hashCode()) * 31) + this.security.hashCode()) * 31) + this.band.hashCode();
    }

    public java.lang.String toString() {
        return "HotspotCredentials(ssid=" + this.ssid + ", passphrase=" + this.passphrase + ", security=" + this.security + ", band=" + this.band + ")";
    }

    public HotspotCredentials(java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity, com.shilapi.xcertplay.orchestration.ManualHotspotBand manualHotspotBand) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "passphrase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manualHotspotSecurity, "security");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manualHotspotBand, "band");
        this.ssid = str;
        this.passphrase = str2;
        this.security = manualHotspotSecurity;
        this.band = manualHotspotBand;
    }

    public final java.lang.String getSsid() {
        return this.ssid;
    }

    public final java.lang.String getPassphrase() {
        return this.passphrase;
    }

    public final com.shilapi.xcertplay.orchestration.ManualHotspotSecurity fpFetchSecurity() {
        return this.security;
    }

    public /* synthetic */ HotspotCredentials(java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity, com.shilapi.xcertplay.orchestration.ManualHotspotBand manualHotspotBand, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, manualHotspotSecurity, (i & 8) != 0 ? com.shilapi.xcertplay.orchestration.ManualHotspotBand.AUTO : manualHotspotBand);
    }

    public final com.shilapi.xcertplay.orchestration.ManualHotspotBand getBand() {
        return this.band;
    }
}
