package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayVideoSurface.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/VideoDecoderInfo;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "types", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getTypes", "()Ljava/util/List;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VideoDecoderInfo {
    private final java.lang.String name;
    private final java.util.List<java.lang.String> types;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.VideoDecoderInfo copy$default(com.shilapi.xcertplay.VideoDecoderInfo videoDecoderInfo, java.lang.String str, java.util.List list, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = videoDecoderInfo.name;
        }
        if ((i & 2) != 0) {
            list = videoDecoderInfo.types;
        }
        return videoDecoderInfo.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getName() {
        return this.name;
    }

    public final java.util.List<java.lang.String> component2() {
        return this.types;
    }

    public final com.shilapi.xcertplay.VideoDecoderInfo copy(java.lang.String name, java.util.List<java.lang.String> types) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(types, "types");
        return new com.shilapi.xcertplay.VideoDecoderInfo(name, types);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.VideoDecoderInfo)) {
            return false;
        }
        com.shilapi.xcertplay.VideoDecoderInfo videoDecoderInfo = (com.shilapi.xcertplay.VideoDecoderInfo) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.name, videoDecoderInfo.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.types, videoDecoderInfo.types);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.types.hashCode();
    }

    public java.lang.String toString() {
        return "VideoDecoderInfo(name=" + this.name + ", types=" + this.types + ")";
    }

    public VideoDecoderInfo(java.lang.String str, java.util.List<java.lang.String> list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "types");
        this.name = str;
        this.types = list;
    }

    public final java.lang.String getName() {
        return this.name;
    }

    public final java.util.List<java.lang.String> getTypes() {
        return this.types;
    }
}
