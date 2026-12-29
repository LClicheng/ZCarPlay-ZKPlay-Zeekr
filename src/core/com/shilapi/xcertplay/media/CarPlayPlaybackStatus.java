package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: CarPlayPlaybackStatus.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0018J\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0002\u0010\u001aJ\r\u0010\u001b\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J'\u0010\u001e\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0002\u0010#J\"\u0010$\u001a\u0004\u0018\u00010%*\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010%H\u0002J'\u0010&\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0002\u0010#J'\u0010'\u001a\u0004\u0018\u00010!*\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u0011*\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020\u0011H\u0002R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013¨\u0006+"}, d2 = {"Lcom/shilapi/xcertplay/media/CarPlayPlaybackStatus;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "value", "Lcom/shilapi/xcertplay/media/CarPlayNowPlaying;", "nowPlaying", "getNowPlaying", "()Lcom/shilapi/xcertplay/media/CarPlayNowPlaying;", "frameSeq", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "elapsedFrameSeq", "metadataFrameSeq", "elapsedUpdateCount", "getElapsedUpdateCount", "()J", "playing", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getPlaying", "()Z", "hasFreshElapsedForCurrentMetadata", "getHasFreshElapsedForCurrentMetadata", "acceptUpdate", "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "accept", "(Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;)Ljava/lang/Boolean;", "clear", "()Ljava/lang/Boolean;", "clearAll", "updatedPersistentId", "Lcom/shilapi/xcertplay/iap2/body/Iap2BodyReader;", "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "previous", "(Lcom/shilapi/xcertplay/iap2/body/Iap2BodyReader;ILjava/lang/Long;)Ljava/lang/Long;", "updatedString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "updatedU32", "updatedU8", "(Lcom/shilapi/xcertplay/iap2/body/Iap2BodyReader;ILjava/lang/Integer;)Ljava/lang/Integer;", "updatedStatus", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayPlaybackStatus {
    private static final int ALBUM = 6;
    private static final int ARTIST = 12;
    private static final int ARTWORK_TRANSFER_ID = 26;
    private static final int DURATION = 4;
    private static final int ELAPSED = 1;
    private static final int MEDIA_ITEM = 0;
    public static final int NOW_PLAYING_UPDATE = 20481;
    private static final int PERSISTENT_ID = 0;
    private static final int PLAYBACK = 1;
    private static final int SOURCE_APP = 7;
    private static final int STATUS = 0;
    private static final int STATUS_PLAYING = 1;
    private static final int TITLE = 1;
    private long elapsedFrameSeq;
    private long elapsedUpdateCount;
    private long frameSeq;
    private long metadataFrameSeq;
    private volatile com.shilapi.xcertplay.media.CarPlayNowPlaying nowPlaying = new com.shilapi.xcertplay.media.CarPlayNowPlaying(null, null, null, null, null, null, null, false, null, 511, null);

    /* JADX INFO: renamed from: fpFetchNowPlaying, reason: from getter */
    public final com.shilapi.xcertplay.media.CarPlayNowPlaying getNowPlaying() {
        return this.nowPlaying;
    }

    /* JADX INFO: renamed from: fpFetchElapsedPatchTally, reason: from getter */
    public final long getElapsedUpdateCount() {
        return this.elapsedUpdateCount;
    }

    public final boolean getPlaying() {
        return this.nowPlaying.getPlaying();
    }

    public final boolean fpFetchHoldsFreshElapsedForActiveMetadata() {
        return this.elapsedFrameSeq >= this.metadataFrameSeq;
    }

    public final com.shilapi.xcertplay.media.CarPlayNowPlaying fpAcceptPatch(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Object obj3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, "frame");
        if (iap2Frame.getMessageId() != 20481) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.CarPlayPlaybackStatus carPlayPlaybackStatus = this;
            obj = kotlin.Result.constructor-impl(com.shilapi.xcertplay.iap2.body.Iap2BodyReader.INSTANCE.of(iap2Frame));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReader = (com.shilapi.xcertplay.iap2.body.Iap2BodyReader) obj;
        if (iap2BodyReader == null) {
            return null;
        }
        boolean z = false;
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.CarPlayPlaybackStatus carPlayPlaybackStatus2 = this;
            obj2 = kotlin.Result.constructor-impl(iap2BodyReader.fpOpOptionalGroup(0));
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReader2 = (com.shilapi.xcertplay.iap2.body.Iap2BodyReader) obj2;
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.CarPlayPlaybackStatus carPlayPlaybackStatus3 = this;
            obj3 = kotlin.Result.constructor-impl(iap2BodyReader.fpOpOptionalGroup(1));
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            obj3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        if (kotlin.Result.isFailure-impl(obj3)) {
            obj3 = null;
        }
        com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReader3 = (com.shilapi.xcertplay.iap2.body.Iap2BodyReader) obj3;
        com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying = this.nowPlaying;
        com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlayingCopy = carPlayNowPlaying.copy(fpOpUpdatedString(iap2BodyReader2, 1, carPlayNowPlaying.getTitle()), fpOpUpdatedString(iap2BodyReader2, 6, carPlayNowPlaying.getAlbum()), fpOpUpdatedString(iap2BodyReader2, 12, carPlayNowPlaying.getArtist()), fpOpUpdatedU8(iap2BodyReader2, 26, carPlayNowPlaying.fpFetchArtworkTransferUid()), fpOpUpdatedString(iap2BodyReader3, 7, carPlayNowPlaying.fpFetchOriginClient()), fpOpUpdatedU32(iap2BodyReader2, 4, carPlayNowPlaying.getDurationMillis()), fpOpUpdatedU32(iap2BodyReader3, 1, carPlayNowPlaying.getElapsedMillis()), fpUpdatedState(iap2BodyReader3, carPlayNowPlaying.getPlaying()), fpUpdatedPersistentUid(iap2BodyReader2, 0, carPlayNowPlaying.fpFetchPersistentUid()));
        long j = this.frameSeq + 1;
        this.frameSeq = j;
        if (iap2BodyReader3 != null && iap2BodyReader3.has(1)) {
            z = true;
        }
        if (z) {
            this.elapsedFrameSeq = j;
            this.elapsedUpdateCount++;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlayingCopy.getTitle(), carPlayNowPlaying.getTitle()) || !kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlayingCopy.getArtist(), carPlayNowPlaying.getArtist()) || !kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlayingCopy.getAlbum(), carPlayNowPlaying.getAlbum()) || !kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlayingCopy.getDurationMillis(), carPlayNowPlaying.getDurationMillis()) || !kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlayingCopy.fpFetchPersistentUid(), carPlayNowPlaying.fpFetchPersistentUid())) {
            this.metadataFrameSeq = j;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlayingCopy, carPlayNowPlaying) && !z) {
            return null;
        }
        this.nowPlaying = carPlayNowPlayingCopy;
        return carPlayNowPlayingCopy;
    }

    public final java.lang.Boolean accept(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        boolean playing = getPlaying();
        com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlayingFpAcceptPatch = fpAcceptPatch(frame);
        if (carPlayNowPlayingFpAcceptPatch != null) {
            boolean playing2 = carPlayNowPlayingFpAcceptPatch.getPlaying();
            java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(playing2);
            boolValueOf.getClass();
            if (playing2 != playing) {
                return boolValueOf;
            }
        }
        return null;
    }

    public final java.lang.Boolean clear() {
        if (!getPlaying()) {
            return null;
        }
        this.nowPlaying = com.shilapi.xcertplay.media.CarPlayNowPlaying.copy$default(this.nowPlaying, null, null, null, null, null, null, null, false, null, 383, null);
        return false;
    }

    public final com.shilapi.xcertplay.media.CarPlayNowPlaying clearAll() {
        this.frameSeq = 0L;
        this.elapsedFrameSeq = 0L;
        this.metadataFrameSeq = 0L;
        this.elapsedUpdateCount = 0L;
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.nowPlaying, new com.shilapi.xcertplay.media.CarPlayNowPlaying(null, null, null, null, null, null, null, false, null, 511, null))) {
            return null;
        }
        this.nowPlaying = new com.shilapi.xcertplay.media.CarPlayNowPlaying(null, null, null, null, null, null, null, false, null, 511, null);
        return this.nowPlaying;
    }

    private final java.lang.Long fpUpdatedPersistentUid(com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReader, int i, java.lang.Long l) {
        byte[] bArrFpOptionalPlain;
        java.lang.Object obj;
        if (iap2BodyReader == null || !iap2BodyReader.has(i) || (bArrFpOptionalPlain = iap2BodyReader.fpOptionalPlain(i)) == null) {
            return l;
        }
        if (bArrFpOptionalPlain.length == 0) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            java.lang.Long lValueOf = java.lang.Long.valueOf(iap2BodyReader.u64(i));
            obj = kotlin.Result.constructor-impl(lValueOf.longValue() != 0 ? lValueOf : null);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Object obj2 = l;
        if (kotlin.Result.exceptionOrNull-impl(obj) == null) {
            obj2 = obj;
        }
        return (java.lang.Long) obj2;
    }

    private final java.lang.String fpOpUpdatedString(com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReader, int i, java.lang.String str) {
        java.lang.Object obj;
        if (iap2BodyReader == null || !iap2BodyReader.has(i)) {
            return str;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            java.lang.String string = kotlin.text.StringsKt.trim(iap2BodyReader.string(i)).toString();
            if (string.length() == 0) {
                string = null;
            }
            obj = kotlin.Result.constructor-impl(string);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Object obj2 = str;
        if (kotlin.Result.exceptionOrNull-impl(obj) == null) {
            obj2 = obj;
        }
        return (java.lang.String) obj2;
    }

    private final java.lang.Long fpOpUpdatedU32(com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReader, int i, java.lang.Long l) {
        java.lang.Object obj;
        if (iap2BodyReader == null || !iap2BodyReader.has(i)) {
            return l;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(java.lang.Long.valueOf(iap2BodyReader.u32(i)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Object obj2 = l;
        if (kotlin.Result.exceptionOrNull-impl(obj) == null) {
            obj2 = obj;
        }
        return (java.lang.Long) obj2;
    }

    private final java.lang.Integer fpOpUpdatedU8(com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReader, int i, java.lang.Integer num) {
        java.lang.Object obj;
        if (iap2BodyReader == null || !iap2BodyReader.has(i)) {
            return num;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(java.lang.Integer.valueOf(iap2BodyReader.u8(i)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Object obj2 = num;
        if (kotlin.Result.exceptionOrNull-impl(obj) == null) {
            obj2 = obj;
        }
        return (java.lang.Integer) obj2;
    }

    private final boolean fpUpdatedState(com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReader, boolean z) {
        java.lang.Object objValueOf;
        if (iap2BodyReader != null) {
            if (iap2BodyReader.has(0)) {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    objValueOf = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(iap2BodyReader.u8(0) == 1));
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    objValueOf = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.exceptionOrNull-impl(objValueOf) != null) {
                    objValueOf = java.lang.Boolean.valueOf(z);
                }
                return ((java.lang.Boolean) objValueOf).booleanValue();
            }
        }
        return z;
    }
}
