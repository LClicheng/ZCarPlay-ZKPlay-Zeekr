package com.zcplay.ext.cinema;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaPlaylist.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR)\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00070\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaChannel;", "", "url", "", "title", "group", "headers", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getGroup", "getHeaders", "()Ljava/util/Map;", "bookmarkKey", "Lkotlin/Pair;", "getBookmarkKey", "()Lkotlin/Pair;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CinemaChannel {
    private final String group;
    private final Map<String, String> headers;
    private final String title;
    private final String url;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CinemaChannel copy$default(CinemaChannel cinemaChannel, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cinemaChannel.url;
        }
        if ((i & 2) != 0) {
            str2 = cinemaChannel.title;
        }
        if ((i & 4) != 0) {
            str3 = cinemaChannel.group;
        }
        if ((i & 8) != 0) {
            map = cinemaChannel.headers;
        }
        return cinemaChannel.copy(str, str2, str3, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGroup() {
        return this.group;
    }

    public final Map<String, String> component4() {
        return this.headers;
    }

    public final CinemaChannel copy(String url, String title, String group, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return new CinemaChannel(url, title, group, headers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CinemaChannel)) {
            return false;
        }
        CinemaChannel cinemaChannel = (CinemaChannel) other;
        return Intrinsics.areEqual(this.url, cinemaChannel.url) && Intrinsics.areEqual(this.title, cinemaChannel.title) && Intrinsics.areEqual(this.group, cinemaChannel.group) && Intrinsics.areEqual(this.headers, cinemaChannel.headers);
    }

    public int hashCode() {
        return (((((this.url.hashCode() * 31) + this.title.hashCode()) * 31) + this.group.hashCode()) * 31) + this.headers.hashCode();
    }

    public String toString() {
        return "CinemaChannel(url=" + this.url + ", title=" + this.title + ", group=" + this.group + ", headers=" + this.headers + ")";
    }

    public CinemaChannel(String str, String str2, String str3, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "group");
        Intrinsics.checkNotNullParameter(map, "headers");
        this.url = str;
        this.title = str2;
        this.group = str3;
        this.headers = map;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getTitle() {
        return this.title;
    }

    public /* synthetic */ CinemaChannel(String str, String str2, String str3, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? MapsKt.emptyMap() : map);
    }

    public final String getGroup() {
        return this.group;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final Pair<String, Map<String, String>> fpFetchBookmarkTok() {
        return TuplesKt.to(this.url, this.headers);
    }
}
