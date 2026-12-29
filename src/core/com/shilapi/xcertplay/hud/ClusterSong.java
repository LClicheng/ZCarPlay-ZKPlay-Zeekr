package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: ClusterSongState.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/hud/ClusterSong;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "text", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "playing", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "line", "source", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;)V", "getText", "()Ljava/lang/String;", "getPlaying", "()Z", "getLine", "getSource", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;)Lcom/shilapi/xcertplay/hud/ClusterSong;", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ClusterSong {
    private final java.lang.String line;
    private final boolean playing;
    private final java.lang.Integer source;
    private final java.lang.String text;

    public static /* synthetic */ com.shilapi.xcertplay.hud.ClusterSong copy$default(com.shilapi.xcertplay.hud.ClusterSong clusterSong, java.lang.String str, boolean z, java.lang.String str2, java.lang.Integer num, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = clusterSong.text;
        }
        if ((i & 2) != 0) {
            z = clusterSong.playing;
        }
        if ((i & 4) != 0) {
            str2 = clusterSong.line;
        }
        if ((i & 8) != 0) {
            num = clusterSong.source;
        }
        return clusterSong.copy(str, z, str2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPlaying() {
        return this.playing;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.String getLine() {
        return this.line;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final java.lang.Integer getSource() {
        return this.source;
    }

    public final com.shilapi.xcertplay.hud.ClusterSong copy(java.lang.String text, boolean playing, java.lang.String line, java.lang.Integer source) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(line, "line");
        return new com.shilapi.xcertplay.hud.ClusterSong(text, playing, line, source);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.hud.ClusterSong)) {
            return false;
        }
        com.shilapi.xcertplay.hud.ClusterSong clusterSong = (com.shilapi.xcertplay.hud.ClusterSong) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.text, clusterSong.text) && this.playing == clusterSong.playing && kotlin.jvm.internal.Intrinsics.areEqual(this.line, clusterSong.line) && kotlin.jvm.internal.Intrinsics.areEqual(this.source, clusterSong.source);
    }

    public int hashCode() {
        int iHashCode = ((((this.text.hashCode() * 31) + java.lang.Boolean.hashCode(this.playing)) * 31) + this.line.hashCode()) * 31;
        java.lang.Integer num = this.source;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public java.lang.String toString() {
        return "ClusterSong(text=" + this.text + ", playing=" + this.playing + ", line=" + this.line + ", source=" + this.source + ")";
    }

    public ClusterSong(java.lang.String str, boolean z, java.lang.String str2, java.lang.Integer num) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "line");
        this.text = str;
        this.playing = z;
        this.line = str2;
        this.source = num;
    }

    public /* synthetic */ ClusterSong(java.lang.String str, boolean z, java.lang.String str2, java.lang.Integer num, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i & 4) != 0 ? str : str2, (i & 8) != 0 ? null : num);
    }

    public final java.lang.String getLine() {
        return this.line;
    }

    public final boolean getPlaying() {
        return this.playing;
    }

    public final java.lang.Integer getSource() {
        return this.source;
    }

    public final java.lang.String getText() {
        return this.text;
    }
}
