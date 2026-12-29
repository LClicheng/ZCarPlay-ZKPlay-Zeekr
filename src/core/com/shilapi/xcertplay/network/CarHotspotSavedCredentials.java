package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarHotspotConfigRead.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotSavedCredentials;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "passphrase", "security", "Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;)V", "getSsid", "()Ljava/lang/String;", "getPassphrase", "getSecurity", "()Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CarHotspotSavedCredentials {
    private final java.lang.String passphrase;
    private final com.shilapi.xcertplay.orchestration.ManualHotspotSecurity security;
    private final java.lang.String ssid;

    public static /* synthetic */ com.shilapi.xcertplay.network.CarHotspotSavedCredentials copy$default(com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials, java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = carHotspotSavedCredentials.ssid;
        }
        if ((i & 2) != 0) {
            str2 = carHotspotSavedCredentials.passphrase;
        }
        if ((i & 4) != 0) {
            manualHotspotSecurity = carHotspotSavedCredentials.security;
        }
        return carHotspotSavedCredentials.copy(str, str2, manualHotspotSecurity);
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

    public final com.shilapi.xcertplay.network.CarHotspotSavedCredentials copy(java.lang.String ssid, java.lang.String passphrase, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity security) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ssid, "ssid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(passphrase, "passphrase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(security, "security");
        return new com.shilapi.xcertplay.network.CarHotspotSavedCredentials(ssid, passphrase, security);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.network.CarHotspotSavedCredentials)) {
            return false;
        }
        com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials = (com.shilapi.xcertplay.network.CarHotspotSavedCredentials) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.ssid, carHotspotSavedCredentials.ssid) && kotlin.jvm.internal.Intrinsics.areEqual(this.passphrase, carHotspotSavedCredentials.passphrase) && this.security == carHotspotSavedCredentials.security;
    }

    public int hashCode() {
        return (((this.ssid.hashCode() * 31) + this.passphrase.hashCode()) * 31) + this.security.hashCode();
    }

    public java.lang.String toString() {
        return "CarHotspotSavedCredentials(ssid=" + this.ssid + ", passphrase=" + this.passphrase + ", security=" + this.security + ")";
    }

    public CarHotspotSavedCredentials(java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "passphrase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manualHotspotSecurity, "security");
        this.ssid = str;
        this.passphrase = str2;
        this.security = manualHotspotSecurity;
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
}
