package com.zcplay.ext.cinema;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaSourceLibrary.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaSourceSnapshot;", "", "sources", "", "Lcom/zcplay/ext/cinema/CinemaSource;", "favorites", "Lcom/zcplay/ext/cinema/CinemaChannel;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getSources", "()Ljava/util/List;", "getFavorites", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CinemaSourceSnapshot {
    private final List<CinemaChannel> favorites;
    private final List<CinemaSource> sources;

    /* JADX WARN: Illegal instructions before constructor call */
    public CinemaSourceSnapshot() {
        List list = null;
        this(list, list, 3, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CinemaSourceSnapshot copy$default(CinemaSourceSnapshot cinemaSourceSnapshot, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = cinemaSourceSnapshot.sources;
        }
        if ((i & 2) != 0) {
            list2 = cinemaSourceSnapshot.favorites;
        }
        return cinemaSourceSnapshot.copy(list, list2);
    }

    public final List<CinemaSource> component1() {
        return this.sources;
    }

    public final List<CinemaChannel> component2() {
        return this.favorites;
    }

    public final CinemaSourceSnapshot copy(List<CinemaSource> sources, List<CinemaChannel> favorites) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(favorites, "favorites");
        return new CinemaSourceSnapshot(sources, favorites);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CinemaSourceSnapshot)) {
            return false;
        }
        CinemaSourceSnapshot cinemaSourceSnapshot = (CinemaSourceSnapshot) other;
        return Intrinsics.areEqual(this.sources, cinemaSourceSnapshot.sources) && Intrinsics.areEqual(this.favorites, cinemaSourceSnapshot.favorites);
    }

    public int hashCode() {
        return (this.sources.hashCode() * 31) + this.favorites.hashCode();
    }

    public String toString() {
        return "CinemaSourceSnapshot(sources=" + this.sources + ", favorites=" + this.favorites + ")";
    }

    public CinemaSourceSnapshot(List<CinemaSource> list, List<CinemaChannel> list2) {
        Intrinsics.checkNotNullParameter(list, "sources");
        Intrinsics.checkNotNullParameter(list2, "favorites");
        this.sources = list;
        this.favorites = list2;
    }

    public /* synthetic */ CinemaSourceSnapshot(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final List<CinemaSource> getSources() {
        return this.sources;
    }

    public final List<CinemaChannel> fpFetchFavorites() {
        return this.favorites;
    }
}
