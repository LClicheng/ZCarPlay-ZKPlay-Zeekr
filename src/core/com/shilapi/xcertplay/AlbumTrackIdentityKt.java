package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AlbumTrackIdentity.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¨\u0006\u0005"}, d2 = {"albumTrackChanged", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "previous", "Lcom/shilapi/xcertplay/media/CarPlayNowPlaying;", "next", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AlbumTrackIdentityKt {
    public static final boolean fpOpAlbumTrackChanged(com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying, com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying2) {
        java.lang.Long elapsedMillis;
        java.lang.Long elapsedMillis2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayNowPlaying, "previous");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayNowPlaying2, "next");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlaying.fpFetchArtworkTransferUid(), carPlayNowPlaying2.fpFetchArtworkTransferUid())) {
            return true;
        }
        if (carPlayNowPlaying.fpFetchPersistentUid() != null && carPlayNowPlaying2.fpFetchPersistentUid() != null) {
            return !kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlaying.fpFetchPersistentUid(), carPlayNowPlaying2.fpFetchPersistentUid());
        }
        if (albumTrackChanged$changed(carPlayNowPlaying.fpFetchOriginClient(), carPlayNowPlaying2.fpFetchOriginClient()) || albumTrackChanged$changed(carPlayNowPlaying.getArtist(), carPlayNowPlaying2.getArtist()) || albumTrackChanged$changed(carPlayNowPlaying.getAlbum(), carPlayNowPlaying2.getAlbum()) || albumTrackChanged$changed(carPlayNowPlaying.getDurationMillis(), carPlayNowPlaying2.getDurationMillis())) {
            return true;
        }
        return (kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlaying.getTitle(), carPlayNowPlaying2.getTitle()) || (elapsedMillis = carPlayNowPlaying.getElapsedMillis()) == null || elapsedMillis.longValue() <= 15000 || (elapsedMillis2 = carPlayNowPlaying2.getElapsedMillis()) == null || elapsedMillis2.longValue() >= 3000) ? false : true;
    }

    private static final boolean albumTrackChanged$changed(java.lang.Object obj, java.lang.Object obj2) {
        return (obj == null || kotlin.jvm.internal.Intrinsics.areEqual(obj, obj2)) ? false : true;
    }
}
