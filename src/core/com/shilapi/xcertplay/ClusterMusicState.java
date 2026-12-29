package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ClusterMusicState.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bJ\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/ClusterMusicState;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "main", "Landroid/os/Handler;", "listeners", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/ClusterMusicState$Snapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "state", "publish", "info", "Lcom/shilapi/xcertplay/media/CarPlayNowPlaying;", "artwork", "Landroid/graphics/Bitmap;", "observe", "Lkotlin/Function0;", "listener", "trackChanged", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "old", "next", "Snapshot", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterMusicState {
    public static final com.shilapi.xcertplay.ClusterMusicState INSTANCE = new com.shilapi.xcertplay.ClusterMusicState();
    private static final android.os.Handler main = new android.os.Handler(android.os.Looper.getMainLooper());
    private static final java.util.Set<kotlin.jvm.functions.Function1<com.shilapi.xcertplay.ClusterMusicState.Snapshot, kotlin.Unit>> listeners = new java.util.LinkedHashSet();
    private static com.shilapi.xcertplay.ClusterMusicState.Snapshot state = new com.shilapi.xcertplay.ClusterMusicState.Snapshot(null, null, 0, 0, 15, null);

    /* JADX INFO: compiled from: ClusterMusicState.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/ClusterMusicState$Snapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "info", "Lcom/shilapi/xcertplay/media/CarPlayNowPlaying;", "artwork", "Landroid/graphics/Bitmap;", "changedAt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "revision", "<init>", "(Lcom/shilapi/xcertplay/media/CarPlayNowPlaying;Landroid/graphics/Bitmap;JJ)V", "getInfo", "()Lcom/shilapi/xcertplay/media/CarPlayNowPlaying;", "getArtwork", "()Landroid/graphics/Bitmap;", "getChangedAt", "()J", "getRevision", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Snapshot {
        private final android.graphics.Bitmap artwork;
        private final long changedAt;
        private final com.shilapi.xcertplay.media.CarPlayNowPlaying info;
        private final long revision;

        public Snapshot() {
            this(null, null, 0L, 0L, 15, null);
        }

        public static /* synthetic */ com.shilapi.xcertplay.ClusterMusicState.Snapshot copy$default(com.shilapi.xcertplay.ClusterMusicState.Snapshot snapshot, com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying, android.graphics.Bitmap bitmap, long j, long j2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                carPlayNowPlaying = snapshot.info;
            }
            if ((i & 2) != 0) {
                bitmap = snapshot.artwork;
            }
            if ((i & 4) != 0) {
                j = snapshot.changedAt;
            }
            if ((i & 8) != 0) {
                j2 = snapshot.revision;
            }
            long j3 = j2;
            return snapshot.copy(carPlayNowPlaying, bitmap, j, j3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.media.CarPlayNowPlaying getInfo() {
            return this.info;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final android.graphics.Bitmap getArtwork() {
            return this.artwork;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getChangedAt() {
            return this.changedAt;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getRevision() {
            return this.revision;
        }

        public final com.shilapi.xcertplay.ClusterMusicState.Snapshot copy(com.shilapi.xcertplay.media.CarPlayNowPlaying info, android.graphics.Bitmap artwork, long changedAt, long revision) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(info, "info");
            return new com.shilapi.xcertplay.ClusterMusicState.Snapshot(info, artwork, changedAt, revision);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.ClusterMusicState.Snapshot)) {
                return false;
            }
            com.shilapi.xcertplay.ClusterMusicState.Snapshot snapshot = (com.shilapi.xcertplay.ClusterMusicState.Snapshot) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.info, snapshot.info) && kotlin.jvm.internal.Intrinsics.areEqual(this.artwork, snapshot.artwork) && this.changedAt == snapshot.changedAt && this.revision == snapshot.revision;
        }

        public int hashCode() {
            int iHashCode = this.info.hashCode() * 31;
            android.graphics.Bitmap bitmap = this.artwork;
            return ((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + java.lang.Long.hashCode(this.changedAt)) * 31) + java.lang.Long.hashCode(this.revision);
        }

        public java.lang.String toString() {
            return "Snapshot(info=" + this.info + ", artwork=" + this.artwork + ", changedAt=" + this.changedAt + ", revision=" + this.revision + ")";
        }

        public Snapshot(com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying, android.graphics.Bitmap bitmap, long j, long j2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayNowPlaying, "info");
            this.info = carPlayNowPlaying;
            this.artwork = bitmap;
            this.changedAt = j;
            this.revision = j2;
        }

        public /* synthetic */ Snapshot(com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying, android.graphics.Bitmap bitmap, long j, long j2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new com.shilapi.xcertplay.media.CarPlayNowPlaying(null, null, null, null, null, null, null, false, null, 511, null) : carPlayNowPlaying, (i & 2) != 0 ? null : bitmap, (i & 4) != 0 ? 0L : j, (i & 8) != 0 ? 0L : j2);
        }

        public final android.graphics.Bitmap getArtwork() {
            return this.artwork;
        }

        public final com.shilapi.xcertplay.media.CarPlayNowPlaying getInfo() {
            return this.info;
        }

        public final long fpFetchChangedAt() {
            return this.changedAt;
        }

        public final long getRevision() {
            return this.revision;
        }
    }

    private ClusterMusicState() {
    }

    public final void publish(final com.shilapi.xcertplay.media.CarPlayNowPlaying info, final android.graphics.Bitmap artwork) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(info, "info");
        main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.ClusterMusicState$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.ClusterMusicState.publish$lambda$2(info, artwork);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void publish$lambda$2(com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying, android.graphics.Bitmap bitmap) {
        java.lang.String artist;
        boolean zFpOpTrackChanged = INSTANCE.fpOpTrackChanged(state.getInfo(), carPlayNowPlaying);
        java.lang.String title = carPlayNowPlaying.getTitle();
        state = new com.shilapi.xcertplay.ClusterMusicState.Snapshot(carPlayNowPlaying, (((title == null || kotlin.text.StringsKt.isBlank(title)) && ((artist = carPlayNowPlaying.getArtist()) == null || kotlin.text.StringsKt.isBlank(artist))) || (bitmap == null && ((bitmap = state.getArtwork()) == null || bitmap.isRecycled()))) ? null : bitmap, zFpOpTrackChanged ? android.os.SystemClock.elapsedRealtime() : state.fpFetchChangedAt(), (zFpOpTrackChanged ? 1L : 0L) + state.getRevision());
        java.util.Iterator it = kotlin.collections.CollectionsKt.toList(listeners).iterator();
        while (it.hasNext()) {
            ((kotlin.jvm.functions.Function1) it.next()).invoke(state);
        }
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> observe(final kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.ClusterMusicState.Snapshot, kotlin.Unit> listener) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
        listeners.add(listener);
        listener.invoke(state);
        return new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.ClusterMusicState$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.ClusterMusicState.observe$lambda$3(listener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit observe$lambda$3(kotlin.jvm.functions.Function1 function1) {
        listeners.remove(function1);
        return kotlin.Unit.INSTANCE;
    }

    public final boolean fpOpTrackChanged(com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying, com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayNowPlaying, "old");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayNowPlaying2, "next");
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlaying.getTitle(), carPlayNowPlaying2.getTitle()) && kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlaying.getArtist(), carPlayNowPlaying2.getArtist()) && kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlaying.getAlbum(), carPlayNowPlaying2.getAlbum()) && kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlaying.fpFetchOriginClient(), carPlayNowPlaying2.fpFetchOriginClient())) {
            return (carPlayNowPlaying.getDurationMillis() == null || carPlayNowPlaying2.getDurationMillis() == null || kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlaying.getDurationMillis(), carPlayNowPlaying2.getDurationMillis())) ? false : true;
        }
        return true;
    }
}
