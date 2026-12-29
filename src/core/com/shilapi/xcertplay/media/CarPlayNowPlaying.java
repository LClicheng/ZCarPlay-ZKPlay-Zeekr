package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: CarPlayPlaybackStatus.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010'\u001a\u00020\rHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001aJx\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\r2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0007HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001f\u0010\u001a¨\u0006/"}, d2 = {"Lcom/shilapi/xcertplay/media/CarPlayNowPlaying;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "title", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "album", "artist", "artworkTransferId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sourceApp", "durationMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "elapsedMillis", "playing", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "persistentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ZLjava/lang/Long;)V", "getTitle", "()Ljava/lang/String;", "getAlbum", "getArtist", "getArtworkTransferId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSourceApp", "getDurationMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getElapsedMillis", "getPlaying", "()Z", "getPersistentId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ZLjava/lang/Long;)Lcom/shilapi/xcertplay/media/CarPlayNowPlaying;", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CarPlayNowPlaying {
    private final java.lang.String album;
    private final java.lang.String artist;
    private final java.lang.Integer artworkTransferId;
    private final java.lang.Long durationMillis;
    private final java.lang.Long elapsedMillis;
    private final java.lang.Long persistentId;
    private final boolean playing;
    private final java.lang.String sourceApp;
    private final java.lang.String title;

    public CarPlayNowPlaying() {
        this(null, null, null, null, null, null, null, false, null, 511, null);
    }

    public static /* synthetic */ com.shilapi.xcertplay.media.CarPlayNowPlaying copy$default(com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.Integer num, java.lang.String str4, java.lang.Long l, java.lang.Long l2, boolean z, java.lang.Long l3, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = carPlayNowPlaying.title;
        }
        if ((i & 2) != 0) {
            str2 = carPlayNowPlaying.album;
        }
        if ((i & 4) != 0) {
            str3 = carPlayNowPlaying.artist;
        }
        if ((i & 8) != 0) {
            num = carPlayNowPlaying.artworkTransferId;
        }
        if ((i & 16) != 0) {
            str4 = carPlayNowPlaying.sourceApp;
        }
        if ((i & 32) != 0) {
            l = carPlayNowPlaying.durationMillis;
        }
        if ((i & 64) != 0) {
            l2 = carPlayNowPlaying.elapsedMillis;
        }
        if ((i & 128) != 0) {
            z = carPlayNowPlaying.playing;
        }
        if ((i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0) {
            l3 = carPlayNowPlaying.persistentId;
        }
        boolean z2 = z;
        java.lang.Long l4 = l3;
        java.lang.Long l5 = l;
        java.lang.Long l6 = l2;
        java.lang.String str5 = str4;
        java.lang.String str6 = str3;
        return carPlayNowPlaying.copy(str, str2, str6, num, str5, l5, l6, z2, l4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getAlbum() {
        return this.album;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.String getArtist() {
        return this.artist;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final java.lang.Integer getArtworkTransferId() {
        return this.artworkTransferId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final java.lang.String getSourceApp() {
        return this.sourceApp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final java.lang.Long getDurationMillis() {
        return this.durationMillis;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final java.lang.Long getElapsedMillis() {
        return this.elapsedMillis;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getPlaying() {
        return this.playing;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final java.lang.Long getPersistentId() {
        return this.persistentId;
    }

    public final com.shilapi.xcertplay.media.CarPlayNowPlaying copy(java.lang.String title, java.lang.String album, java.lang.String artist, java.lang.Integer artworkTransferId, java.lang.String sourceApp, java.lang.Long durationMillis, java.lang.Long elapsedMillis, boolean playing, java.lang.Long persistentId) {
        return new com.shilapi.xcertplay.media.CarPlayNowPlaying(title, album, artist, artworkTransferId, sourceApp, durationMillis, elapsedMillis, playing, persistentId);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.media.CarPlayNowPlaying)) {
            return false;
        }
        com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying = (com.shilapi.xcertplay.media.CarPlayNowPlaying) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.title, carPlayNowPlaying.title) && kotlin.jvm.internal.Intrinsics.areEqual(this.album, carPlayNowPlaying.album) && kotlin.jvm.internal.Intrinsics.areEqual(this.artist, carPlayNowPlaying.artist) && kotlin.jvm.internal.Intrinsics.areEqual(this.artworkTransferId, carPlayNowPlaying.artworkTransferId) && kotlin.jvm.internal.Intrinsics.areEqual(this.sourceApp, carPlayNowPlaying.sourceApp) && kotlin.jvm.internal.Intrinsics.areEqual(this.durationMillis, carPlayNowPlaying.durationMillis) && kotlin.jvm.internal.Intrinsics.areEqual(this.elapsedMillis, carPlayNowPlaying.elapsedMillis) && this.playing == carPlayNowPlaying.playing && kotlin.jvm.internal.Intrinsics.areEqual(this.persistentId, carPlayNowPlaying.persistentId);
    }

    public int hashCode() {
        java.lang.String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.String str2 = this.album;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.String str3 = this.artist;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        java.lang.Integer num = this.artworkTransferId;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        java.lang.String str4 = this.sourceApp;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        java.lang.Long l = this.durationMillis;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        java.lang.Long l2 = this.elapsedMillis;
        int iHashCode7 = (((iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31) + java.lang.Boolean.hashCode(this.playing)) * 31;
        java.lang.Long l3 = this.persistentId;
        return iHashCode7 + (l3 != null ? l3.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "CarPlayNowPlaying(title=" + this.title + ", album=" + this.album + ", artist=" + this.artist + ", artworkTransferId=" + this.artworkTransferId + ", sourceApp=" + this.sourceApp + ", durationMillis=" + this.durationMillis + ", elapsedMillis=" + this.elapsedMillis + ", playing=" + this.playing + ", persistentId=" + this.persistentId + ")";
    }

    public CarPlayNowPlaying(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.Integer num, java.lang.String str4, java.lang.Long l, java.lang.Long l2, boolean z, java.lang.Long l3) {
        this.title = str;
        this.album = str2;
        this.artist = str3;
        this.artworkTransferId = num;
        this.sourceApp = str4;
        this.durationMillis = l;
        this.elapsedMillis = l2;
        this.playing = z;
        this.persistentId = l3;
    }

    public /* synthetic */ CarPlayNowPlaying(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.Integer num, java.lang.String str4, java.lang.Long l, java.lang.Long l2, boolean z, java.lang.Long l3, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : l, (i & 64) != 0 ? null : l2, (i & 128) != 0 ? false : z, (i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? null : l3);
    }

    public final java.lang.String getTitle() {
        return this.title;
    }

    public final java.lang.String getAlbum() {
        return this.album;
    }

    public final java.lang.String getArtist() {
        return this.artist;
    }

    public final java.lang.Integer fpFetchArtworkTransferUid() {
        return this.artworkTransferId;
    }

    public final java.lang.String fpFetchOriginClient() {
        return this.sourceApp;
    }

    public final java.lang.Long getDurationMillis() {
        return this.durationMillis;
    }

    public final java.lang.Long getElapsedMillis() {
        return this.elapsedMillis;
    }

    public final boolean getPlaying() {
        return this.playing;
    }

    public final java.lang.Long fpFetchPersistentUid() {
        return this.persistentId;
    }
}
