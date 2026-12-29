package com.shilapi.xcertplay.hotspot;

/* JADX INFO: compiled from: HotspotLanAssistServer.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/hotspot/HotspotLanEndpoint;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "port", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "token", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ILjava/lang/String;)V", "getPort", "()I", "getToken", "()Ljava/lang/String;", "url", "address", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HotspotLanEndpoint {
    private final int port;
    private final java.lang.String token;

    public static /* synthetic */ com.shilapi.xcertplay.hotspot.HotspotLanEndpoint copy$default(com.shilapi.xcertplay.hotspot.HotspotLanEndpoint hotspotLanEndpoint, int i, java.lang.String str, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = hotspotLanEndpoint.port;
        }
        if ((i2 & 2) != 0) {
            str = hotspotLanEndpoint.token;
        }
        return hotspotLanEndpoint.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getToken() {
        return this.token;
    }

    public final com.shilapi.xcertplay.hotspot.HotspotLanEndpoint copy(int port, java.lang.String token) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        return new com.shilapi.xcertplay.hotspot.HotspotLanEndpoint(port, token);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.hotspot.HotspotLanEndpoint)) {
            return false;
        }
        com.shilapi.xcertplay.hotspot.HotspotLanEndpoint hotspotLanEndpoint = (com.shilapi.xcertplay.hotspot.HotspotLanEndpoint) other;
        return this.port == hotspotLanEndpoint.port && kotlin.jvm.internal.Intrinsics.areEqual(this.token, hotspotLanEndpoint.token);
    }

    public int hashCode() {
        return (java.lang.Integer.hashCode(this.port) * 31) + this.token.hashCode();
    }

    public java.lang.String toString() {
        return "HotspotLanEndpoint(port=" + this.port + ", token=" + this.token + ")";
    }

    public HotspotLanEndpoint(int i, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "token");
        this.port = i;
        this.token = str;
    }

    public final int getPort() {
        return this.port;
    }

    public final java.lang.String getToken() {
        return this.token;
    }

    public final java.lang.String url(java.lang.String address) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(address, "address");
        return "http://" + address + ":" + this.port + "/h/" + this.token + "/";
    }
}
