package com.zcplay.ext.cinema;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaSourceLibrary.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaSource;", "", "id", "", "name", "remoteUrl", "channels", "", "Lcom/zcplay/ext/cinema/CinemaChannel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getName", "getRemoteUrl", "getChannels", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CinemaSource {
    private final List<CinemaChannel> channels;
    private final String id;
    private final String name;
    private final String remoteUrl;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CinemaSource copy$default(CinemaSource cinemaSource, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cinemaSource.id;
        }
        if ((i & 2) != 0) {
            str2 = cinemaSource.name;
        }
        if ((i & 4) != 0) {
            str3 = cinemaSource.remoteUrl;
        }
        if ((i & 8) != 0) {
            list = cinemaSource.channels;
        }
        return cinemaSource.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRemoteUrl() {
        return this.remoteUrl;
    }

    public final List<CinemaChannel> component4() {
        return this.channels;
    }

    public final CinemaSource copy(String id, String name, String remoteUrl, List<CinemaChannel> channels) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(channels, "channels");
        return new CinemaSource(id, name, remoteUrl, channels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CinemaSource)) {
            return false;
        }
        CinemaSource cinemaSource = (CinemaSource) other;
        return Intrinsics.areEqual(this.id, cinemaSource.id) && Intrinsics.areEqual(this.name, cinemaSource.name) && Intrinsics.areEqual(this.remoteUrl, cinemaSource.remoteUrl) && Intrinsics.areEqual(this.channels, cinemaSource.channels);
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.remoteUrl;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.channels.hashCode();
    }

    public String toString() {
        return "CinemaSource(id=" + this.id + ", name=" + this.name + ", remoteUrl=" + this.remoteUrl + ", channels=" + this.channels + ")";
    }

    public CinemaSource(String str, String str2, String str3, List<CinemaChannel> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(list, "channels");
        this.id = str;
        this.name = str2;
        this.remoteUrl = str3;
        this.channels = list;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String fpFetchPeerUri() {
        return this.remoteUrl;
    }

    public final List<CinemaChannel> getChannels() {
        return this.channels;
    }
}
