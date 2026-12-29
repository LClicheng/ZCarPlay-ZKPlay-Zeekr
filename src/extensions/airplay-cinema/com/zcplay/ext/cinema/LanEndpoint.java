package com.zcplay.ext.cinema;

import java.net.InetAddress;
import java.net.NetworkInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaMdnsAdvertiser.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/zcplay/ext/cinema/LanEndpoint;", "", "iface", "Ljava/net/NetworkInterface;", "address", "Ljava/net/InetAddress;", "score", "", "<init>", "(Ljava/net/NetworkInterface;Ljava/net/InetAddress;I)V", "getIface", "()Ljava/net/NetworkInterface;", "getAddress", "()Ljava/net/InetAddress;", "getScore", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LanEndpoint {
    private final InetAddress address;
    private final NetworkInterface iface;
    private final int score;

    public static /* synthetic */ LanEndpoint copy$default(LanEndpoint lanEndpoint, NetworkInterface networkInterface, InetAddress inetAddress, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            networkInterface = lanEndpoint.iface;
        }
        if ((i2 & 2) != 0) {
            inetAddress = lanEndpoint.address;
        }
        if ((i2 & 4) != 0) {
            i = lanEndpoint.score;
        }
        return lanEndpoint.copy(networkInterface, inetAddress, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NetworkInterface getIface() {
        return this.iface;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InetAddress getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getScore() {
        return this.score;
    }

    public final LanEndpoint copy(NetworkInterface iface, InetAddress address, int score) {
        Intrinsics.checkNotNullParameter(iface, "iface");
        Intrinsics.checkNotNullParameter(address, "address");
        return new LanEndpoint(iface, address, score);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanEndpoint)) {
            return false;
        }
        LanEndpoint lanEndpoint = (LanEndpoint) other;
        return Intrinsics.areEqual(this.iface, lanEndpoint.iface) && Intrinsics.areEqual(this.address, lanEndpoint.address) && this.score == lanEndpoint.score;
    }

    public int hashCode() {
        return (((this.iface.hashCode() * 31) + this.address.hashCode()) * 31) + Integer.hashCode(this.score);
    }

    public String toString() {
        return "LanEndpoint(iface=" + this.iface + ", address=" + this.address + ", score=" + this.score + ")";
    }

    public LanEndpoint(NetworkInterface networkInterface, InetAddress inetAddress, int i) {
        Intrinsics.checkNotNullParameter(networkInterface, "iface");
        Intrinsics.checkNotNullParameter(inetAddress, "address");
        this.iface = networkInterface;
        this.address = inetAddress;
        this.score = i;
    }

    public final NetworkInterface fpFetchIface() {
        return this.iface;
    }

    public final InetAddress getAddress() {
        return this.address;
    }

    public final int getScore() {
        return this.score;
    }
}
