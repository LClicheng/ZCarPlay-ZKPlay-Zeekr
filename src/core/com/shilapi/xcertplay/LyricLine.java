package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayLyrics.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/LyricLine;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "text", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(JLjava/lang/String;)V", "getTimeMillis", "()J", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LyricLine {
    private final java.lang.String text;
    private final long timeMillis;

    public static /* synthetic */ com.shilapi.xcertplay.LyricLine copy$default(com.shilapi.xcertplay.LyricLine lyricLine, long j, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            j = lyricLine.timeMillis;
        }
        if ((i & 2) != 0) {
            str = lyricLine.text;
        }
        return lyricLine.copy(j, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimeMillis() {
        return this.timeMillis;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getText() {
        return this.text;
    }

    public final com.shilapi.xcertplay.LyricLine copy(long timeMillis, java.lang.String text) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
        return new com.shilapi.xcertplay.LyricLine(timeMillis, text);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.LyricLine)) {
            return false;
        }
        com.shilapi.xcertplay.LyricLine lyricLine = (com.shilapi.xcertplay.LyricLine) other;
        return this.timeMillis == lyricLine.timeMillis && kotlin.jvm.internal.Intrinsics.areEqual(this.text, lyricLine.text);
    }

    public int hashCode() {
        return (java.lang.Long.hashCode(this.timeMillis) * 31) + this.text.hashCode();
    }

    public java.lang.String toString() {
        return "LyricLine(timeMillis=" + this.timeMillis + ", text=" + this.text + ")";
    }

    public LyricLine(long j, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "text");
        this.timeMillis = j;
        this.text = str;
    }

    public final java.lang.String getText() {
        return this.text;
    }

    public final long getTimeMillis() {
        return this.timeMillis;
    }
}
