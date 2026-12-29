package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayVideoSurface.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u001a.\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0000\u001a&\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0000\u001a\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000\u001a(\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0000\u001a\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u0000\"\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"carPlayVideoSurfaceMode", "Lcom/shilapi/xcertplay/CarPlayVideoSurfaceMode;", "hardwareAccelerated", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "smoothVideo", "directVideoOutput", "textureUnsafeDecoder", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "decoders", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/VideoDecoderInfo;", "mimes", "FFMPEG_CODEC2_PREFIX", "smoothVideoDelayMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fps", "lastPictureDone", "rendered", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "baseline", "elapsedMillis", "maxMillis", "backgroundSessionMatchesView", "sinkPaces", "viewSmoothVideo", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CarPlayVideoSurfaceKt {
    private static final java.lang.String FFMPEG_CODEC2_PREFIX = "c2.ffmpeg.";

    public static final boolean fpBgSessMatchesWidget(boolean z, boolean z2) {
        return z == z2;
    }

    public static final boolean fpFinalImgDone(long j, long j2, long j3, long j4) {
        return (j > 0 && j != j2) || j3 > j4;
    }

    public static /* synthetic */ com.shilapi.xcertplay.CarPlayVideoSurfaceMode carPlayVideoSurfaceMode$default(boolean z, boolean z2, boolean z3, boolean z4, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        if ((i & 8) != 0) {
            z4 = false;
        }
        return fpAutoStreamVisualSurfaceProfile(z, z2, z3, z4);
    }

    public static final com.shilapi.xcertplay.CarPlayVideoSurfaceMode fpAutoStreamVisualSurfaceProfile(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z && !z2 && !z3 && !z4) {
            return com.shilapi.xcertplay.CarPlayVideoSurfaceMode.TEXTURE;
        }
        return com.shilapi.xcertplay.CarPlayVideoSurfaceMode.SURFACE;
    }

    public static final java.lang.String fpTextureUnsafeUnpacker(final java.util.List<com.shilapi.xcertplay.VideoDecoderInfo> list, java.util.List<java.lang.String> list2) {
        java.lang.Object next;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "decoders");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list2, "mimes");
        java.util.Iterator it = kotlin.sequences.SequencesKt.mapNotNull(kotlin.collections.CollectionsKt.asSequence(list2), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayVideoSurfaceKt$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.CarPlayVideoSurfaceKt.textureUnsafeDecoder$lambda$2(list, (java.lang.String) obj);
            }
        }).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.text.StringsKt.startsWith(((com.shilapi.xcertplay.VideoDecoderInfo) next).getName(), FFMPEG_CODEC2_PREFIX, true));
        com.shilapi.xcertplay.VideoDecoderInfo videoDecoderInfo = (com.shilapi.xcertplay.VideoDecoderInfo) next;
        if (videoDecoderInfo != null) {
            return videoDecoderInfo.getName();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.VideoDecoderInfo textureUnsafeDecoder$lambda$2(java.util.List list, java.lang.String str) {
        java.lang.Object next;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "mime");
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            java.util.List<java.lang.String> types = ((com.shilapi.xcertplay.VideoDecoderInfo) next).getTypes();
            if (!(types instanceof java.util.Collection) || !types.isEmpty()) {
                java.util.Iterator<T> it2 = types.iterator();
                while (it2.hasNext()) {
                    if (kotlin.text.StringsKt.equals((java.lang.String) it2.next(), str, true)) {
                        return (com.shilapi.xcertplay.VideoDecoderInfo) next;
                    }
                }
            }
        }
        next = null;
        return (com.shilapi.xcertplay.VideoDecoderInfo) next;
    }

    public static final int fpSmoothVisualWaitMs(int i) {
        return (3000 / kotlin.ranges.RangesKt.coerceIn(i, 30, 60)) + 40;
    }
}
