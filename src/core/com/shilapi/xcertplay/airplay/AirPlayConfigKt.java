package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayConfig.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\"\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\"\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005\"\u0018\u0010\n\u001a\u00020\u000b*\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0018\u0010\u000e\u001a\u00020\u000b*\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"sessionDolbyAudioFormats", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/airplay/AirPlayConfig;", "getSessionDolbyAudioFormats", "(Lcom/shilapi/xcertplay/airplay/AirPlayConfig;)Ljava/util/List;", "sessionApacAudioFormats", "getSessionApacAudioFormats", "sessionBufferedAudioFormats", "getSessionBufferedAudioFormats", "bufferedPcmOutputEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getBufferedPcmOutputEnabled", "(Lcom/shilapi/xcertplay/airplay/AirPlayConfig;)Z", "bufferedAudioOutputEnabled", "getBufferedAudioOutputEnabled", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AirPlayConfigKt {
    public static final java.util.List<java.lang.Integer> fpFetchSessAtmosSoundFormats(com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayConfig, "<this>");
        if (airPlayConfig.fpFetchSuspendSoundOut() || airPlayConfig.fpFetchAtmosSoundFormats().isEmpty()) {
            return kotlin.collections.CollectionsKt.emptyList();
        }
        return kotlin.collections.CollectionsKt.distinct(kotlin.collections.CollectionsKt.plus(airPlayConfig.fpFetchAtmosSoundFormats(), 23));
    }

    public static final java.util.List<java.lang.Integer> fpFetchSessApacSoundFormats(com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayConfig, "<this>");
        if (airPlayConfig.fpFetchSuspendSoundOut() || airPlayConfig.fpFetchApacSoundFormats().isEmpty()) {
            return kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.List<java.lang.Integer> listFpFetchApacSoundFormats = airPlayConfig.fpFetchApacSoundFormats();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : listFpFetchApacSoundFormats) {
            if (com.shilapi.xcertplay.airplay.CarPlayNativeProfile.INSTANCE.channels(((java.lang.Number) obj).intValue()) != null) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        return arrayList2.isEmpty() ? kotlin.collections.CollectionsKt.emptyList() : kotlin.collections.CollectionsKt.distinct(kotlin.collections.CollectionsKt.plus(arrayList2, kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{23, 22, 15})));
    }

    public static final java.util.List<java.lang.Integer> fpFetchSessBufferedSoundFormats(com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig) {
        com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbeFpFetchMediaShapeProbe;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayConfig, "<this>");
        if (airPlayConfig.fpFetchSuspendSoundOut() || ((mediaFormatProbeFpFetchMediaShapeProbe = airPlayConfig.fpFetchMediaShapeProbe()) != null && mediaFormatProbeFpFetchMediaShapeProbe.getRealtime$shared())) {
            return kotlin.collections.CollectionsKt.emptyList();
        }
        com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbeFpFetchMediaShapeProbe2 = airPlayConfig.fpFetchMediaShapeProbe();
        if (mediaFormatProbeFpFetchMediaShapeProbe2 != null) {
            return mediaFormatProbeFpFetchMediaShapeProbe2.getOfferedIndices$shared();
        }
        java.util.List<java.lang.Integer> listFpFetchSessApacSoundFormats = fpFetchSessApacSoundFormats(airPlayConfig);
        if (!listFpFetchSessApacSoundFormats.isEmpty()) {
            return listFpFetchSessApacSoundFormats;
        }
        java.util.List<java.lang.Integer> listFpOpMultichannelIndices = com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fpOpMultichannelIndices(airPlayConfig.getMultichannelAacChannels());
        java.util.List<java.lang.Integer> listFpFetchSessAtmosSoundFormats = fpFetchSessAtmosSoundFormats(airPlayConfig);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : listFpFetchSessAtmosSoundFormats) {
            if (((java.lang.Number) obj).intValue() != 23) {
                arrayList.add(obj);
            }
        }
        return kotlin.collections.CollectionsKt.distinct(kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.plus(arrayList, listFpOpMultichannelIndices), (listFpFetchSessAtmosSoundFormats.isEmpty() && listFpOpMultichannelIndices.isEmpty()) ? kotlin.collections.CollectionsKt.emptyList() : kotlin.collections.CollectionsKt.listOf(23)), fpFetchBufferedPcmOutEnabled(airPlayConfig) ? kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{23, 15}) : kotlin.collections.CollectionsKt.emptyList()));
    }

    public static final boolean fpFetchBufferedPcmOutEnabled(com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayConfig, "<this>");
        if (!airPlayConfig.fpFetchSuspendSoundOut() && airPlayConfig.fpFetchEntertainmentSampleFreq() == 48000 && fpFetchSessApacSoundFormats(airPlayConfig).isEmpty()) {
            return (!airPlayConfig.fpFetchMainBufferedSound() && airPlayConfig.fpFetchAtmosSoundFormats().isEmpty() && com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fpOpMultichannelIndices(airPlayConfig.getMultichannelAacChannels()).isEmpty()) ? false : true;
        }
        return false;
    }

    public static final boolean fpFetchBufferedSoundOutEnabled(com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayConfig, "<this>");
        com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbeFpFetchMediaShapeProbe = airPlayConfig.fpFetchMediaShapeProbe();
        if (mediaFormatProbeFpFetchMediaShapeProbe == null || !mediaFormatProbeFpFetchMediaShapeProbe.getRealtime$shared()) {
            return ((!airPlayConfig.fpFetchMainBufferedSound() && airPlayConfig.fpFetchMediaShapeProbe() == null && fpFetchSessBufferedSoundFormats(airPlayConfig).isEmpty()) || airPlayConfig.fpFetchSuspendSoundOut()) ? false : true;
        }
        return false;
    }
}
