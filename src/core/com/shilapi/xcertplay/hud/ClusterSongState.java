package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: ClusterSongState.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u000f\u001a\u00020\u0010R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/hud/ClusterSongState;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "title", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "artist", "playing", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "last", "Lcom/shilapi/xcertplay/hud/ClusterSong;", "accept", "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "current", "clear", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterSongState {
    private static final int ARTIST = 12;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.hud.ClusterSongState.Companion INSTANCE = new com.shilapi.xcertplay.hud.ClusterSongState.Companion(null);
    private static final int ITEM = 0;
    public static final int NOW_PLAYING_UPDATE = 20481;
    private static final int PLAYBACK = 1;
    private static final int STATUS = 0;
    private static final int STATUS_PLAYING = 1;
    private static final int STATUS_SEEK_BACKWARD = 4;
    private static final int STATUS_SEEK_FORWARD = 3;
    private static final int TITLE = 1;
    private java.lang.String artist;
    private com.shilapi.xcertplay.hud.ClusterSong last;
    private boolean playing;
    private java.lang.String title;

    public final com.shilapi.xcertplay.hud.ClusterSong accept(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame) {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Object obj3;
        java.lang.Object obj4;
        java.lang.Object obj5;
        com.shilapi.xcertplay.hud.ClusterSong clusterSong;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        if (frame.getMessageId() != 20481) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.ClusterSongState clusterSongState = this;
            obj = kotlin.Result.constructor-impl(com.shilapi.xcertplay.iap2.body.Iap2BodyReader.INSTANCE.of(frame));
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
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.ClusterSongState clusterSongState2 = this;
            obj2 = kotlin.Result.constructor-impl(iap2BodyReader.fpOpOptionalGroup(0));
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReader2 = (com.shilapi.xcertplay.iap2.body.Iap2BodyReader) obj2;
        if (iap2BodyReader2 != null) {
            try {
                kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                com.shilapi.xcertplay.hud.ClusterSongState clusterSongState3 = this;
                obj3 = kotlin.Result.constructor-impl(iap2BodyReader2.fpOpOptionalString(1));
            } catch (java.lang.Throwable th3) {
                kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                obj3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
            }
            if (kotlin.Result.isFailure-impl(obj3)) {
                obj3 = null;
            }
            java.lang.String str = (java.lang.String) obj3;
            if (str != null) {
                this.title = str;
                if (kotlin.text.StringsKt.isBlank(str)) {
                    this.artist = null;
                }
            }
            if (str == null || !kotlin.text.StringsKt.isBlank(str)) {
                try {
                    kotlin.Result.Companion companion7 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.hud.ClusterSongState clusterSongState4 = this;
                    obj4 = kotlin.Result.constructor-impl(iap2BodyReader2.fpOpOptionalString(12));
                } catch (java.lang.Throwable th4) {
                    kotlin.Result.Companion companion8 = kotlin.Result.Companion;
                    obj4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
                }
                if (kotlin.Result.isFailure-impl(obj4)) {
                    obj4 = null;
                }
                java.lang.String str2 = (java.lang.String) obj4;
                if (str2 != null) {
                    this.artist = str2;
                }
            }
        }
        try {
            kotlin.Result.Companion companion9 = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.ClusterSongState clusterSongState5 = this;
            com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReaderFpOpOptionalGroup = iap2BodyReader.fpOpOptionalGroup(1);
            obj5 = kotlin.Result.constructor-impl(iap2BodyReaderFpOpOptionalGroup != null ? iap2BodyReaderFpOpOptionalGroup.fpOpOptionalU8(0) : null);
        } catch (java.lang.Throwable th5) {
            kotlin.Result.Companion companion10 = kotlin.Result.Companion;
            obj5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th5));
        }
        if (kotlin.Result.isFailure-impl(obj5)) {
            obj5 = null;
        }
        java.lang.Integer num = (java.lang.Integer) obj5;
        if (num != null) {
            int iIntValue = num.intValue();
            this.playing = iIntValue == 1 || iIntValue == 3 || iIntValue == 4;
        }
        java.lang.String strText = INSTANCE.text(this.title, this.artist);
        if (strText != null) {
            boolean z = this.playing;
            java.lang.String str3 = this.title;
            kotlin.jvm.internal.Intrinsics.checkNotNull(str3);
            clusterSong = new com.shilapi.xcertplay.hud.ClusterSong(strText, z, kotlin.text.StringsKt.trim(str3).toString(), null, 8, null);
        } else {
            clusterSong = null;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(clusterSong, this.last)) {
            return null;
        }
        this.last = clusterSong;
        return clusterSong;
    }

    /* JADX INFO: renamed from: current, reason: from getter */
    public final com.shilapi.xcertplay.hud.ClusterSong getLast() {
        return this.last;
    }

    public final void clear() {
        this.title = null;
        this.artist = null;
        this.playing = false;
        this.last = null;
    }

    /* JADX INFO: compiled from: ClusterSongState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/hud/ClusterSongState$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "NOW_PLAYING_UPDATE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ITEM", "TITLE", "ARTIST", "PLAYBACK", "STATUS", "STATUS_PLAYING", "STATUS_SEEK_FORWARD", "STATUS_SEEK_BACKWARD", "text", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "title", "artist", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.lang.String text(java.lang.String title, java.lang.String artist) {
            java.lang.String string;
            java.lang.String string2;
            if (title != null && (string = kotlin.text.StringsKt.trim(title).toString()) != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    if (artist != null && (string2 = kotlin.text.StringsKt.trim(artist).toString()) != null) {
                        java.lang.String str = string2.length() > 0 ? string2 : null;
                        if (str != null) {
                            java.lang.String str2 = string + " — " + str;
                            if (str2 != null) {
                                return str2;
                            }
                        }
                    }
                    return string;
                }
            }
            return null;
        }
    }
}
