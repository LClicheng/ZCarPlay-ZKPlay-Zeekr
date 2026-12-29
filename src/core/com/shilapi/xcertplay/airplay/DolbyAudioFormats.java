package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: DolbyAudioFormats.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u0006J\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/airplay/DolbyAudioFormats;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "inputChannels", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "channels", "index", "(I)Ljava/lang/Integer;", "codec", "Lcom/shilapi/xcertplay/airplay/AudioCodecKind;", "offer", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maxDecoderInputChannels", "joc", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DolbyAudioFormats {
    public static final com.shilapi.xcertplay.airplay.DolbyAudioFormats INSTANCE = new com.shilapi.xcertplay.airplay.DolbyAudioFormats();
    private static final java.util.Map<java.lang.Integer, java.lang.Integer> inputChannels = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to(49, 2), kotlin.TuplesKt.to(50, 6), kotlin.TuplesKt.to(51, 8), kotlin.TuplesKt.to(52, 12), kotlin.TuplesKt.to(53, 16), kotlin.TuplesKt.to(91, 6)});

    private DolbyAudioFormats() {
    }

    public final java.lang.Integer channels(int index) {
        if (index == 23) {
            return 2;
        }
        return inputChannels.get(java.lang.Integer.valueOf(index));
    }

    public final com.shilapi.xcertplay.airplay.AudioCodecKind codec(int index) {
        if (index == 23) {
            return com.shilapi.xcertplay.airplay.AudioCodecKind.AAC_LC;
        }
        if (index != 91) {
            switch (index) {
                case 49:
                case com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay.DEFAULT_SIZE_PERCENT /* 50 */:
                    break;
                case 51:
                case 52:
                case 53:
                    return com.shilapi.xcertplay.airplay.AudioCodecKind.EAC3_JOC;
                default:
                    return null;
            }
        }
        return com.shilapi.xcertplay.airplay.AudioCodecKind.EAC3;
    }

    public final java.util.List<java.lang.Integer> offer(int maxDecoderInputChannels, boolean joc) {
        java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{53, 52, 51, 50, 49, 91});
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : listListOf) {
            int iIntValue = ((java.lang.Number) obj).intValue();
            if (((java.lang.Number) kotlin.collections.MapsKt.getValue(inputChannels, java.lang.Integer.valueOf(iIntValue))).intValue() <= maxDecoderInputChannels && (joc || INSTANCE.codec(iIntValue) != com.shilapi.xcertplay.airplay.AudioCodecKind.EAC3_JOC)) {
                arrayList.add(obj);
            }
        }
        return kotlin.collections.CollectionsKt.distinct(kotlin.collections.CollectionsKt.plus(arrayList, 23));
    }
}
