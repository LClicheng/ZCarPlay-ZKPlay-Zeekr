package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: CarPlayMediaEngine.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AudioStreamId;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "type", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "audioType", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ILjava/lang/String;)V", "getType", "()I", "getAudioType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AudioStreamId {
    private final java.lang.String audioType;
    private final int type;

    public static /* synthetic */ com.shilapi.xcertplay.airplay.AudioStreamId copy$default(com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId, int i, java.lang.String str, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = audioStreamId.type;
        }
        if ((i2 & 2) != 0) {
            str = audioStreamId.audioType;
        }
        return audioStreamId.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getAudioType() {
        return this.audioType;
    }

    public final com.shilapi.xcertplay.airplay.AudioStreamId copy(int type, java.lang.String audioType) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioType, "audioType");
        return new com.shilapi.xcertplay.airplay.AudioStreamId(type, audioType);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.airplay.AudioStreamId)) {
            return false;
        }
        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId = (com.shilapi.xcertplay.airplay.AudioStreamId) other;
        return this.type == audioStreamId.type && kotlin.jvm.internal.Intrinsics.areEqual(this.audioType, audioStreamId.audioType);
    }

    public int hashCode() {
        return (java.lang.Integer.hashCode(this.type) * 31) + this.audioType.hashCode();
    }

    public java.lang.String toString() {
        return "AudioStreamId(type=" + this.type + ", audioType=" + this.audioType + ")";
    }

    public AudioStreamId(int i, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "audioType");
        this.type = i;
        this.audioType = str;
    }

    public final java.lang.String getAudioType() {
        return this.audioType;
    }

    public final int getType() {
        return this.type;
    }
}
