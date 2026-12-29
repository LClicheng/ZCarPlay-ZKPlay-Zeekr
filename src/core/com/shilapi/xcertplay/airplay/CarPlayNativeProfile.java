package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: CarPlayNativeProfile.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0007H\u0007J\b\u0010\u0013\u001a\u00020\u0012H\u0007J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0015\u001a\u00020\u0007J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\f\u001a\u00020\u0007J#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u0019H\u0082\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlayNativeProfile;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "AAC_BOOTSTRAP", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "BUFFER_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "orderedSpatialIndices", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "spatialChannels", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "channels", "index", "(I)Ljava/lang/Integer;", "supportsChannels", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rejectIndex", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "clearRejectedIndices", "offer", "maxOutputChannels", "offerExact", "offerMatching", "matches", "Lkotlin/Function1;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayNativeProfile {
    public static final long AAC_BOOTSTRAP = 4194304;
    public static final int BUFFER_BYTES = 21168000;
    public static final com.shilapi.xcertplay.airplay.CarPlayNativeProfile INSTANCE = new com.shilapi.xcertplay.airplay.CarPlayNativeProfile();
    private static final java.util.List<java.lang.Integer> orderedSpatialIndices = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{92, 68, 77, 76, 67, 66, 65});
    private static final java.util.Map<java.lang.Integer, java.lang.Integer> spatialChannels = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to(65, 6), kotlin.TuplesKt.to(66, 8), kotlin.TuplesKt.to(67, 8), kotlin.TuplesKt.to(68, 12), kotlin.TuplesKt.to(76, 10), kotlin.TuplesKt.to(77, 10), kotlin.TuplesKt.to(92, 16)});

    @kotlin.Deprecated(message = "No global rejection state")
    public final void fpPurgeRejectedIndices() {
    }

    @kotlin.Deprecated(message = "Decoder failures are local to the media renderer")
    public final void fpRejectSlot(int i) {
    }

    private CarPlayNativeProfile() {
    }

    public final java.lang.Integer channels(int index) {
        return spatialChannels.get(java.lang.Integer.valueOf(index));
    }

    public final boolean supportsChannels(int channels) {
        return spatialChannels.values().contains(java.lang.Integer.valueOf(channels));
    }

    private final java.util.List<java.lang.Integer> fpOpOfferMatching(kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> function1) {
        java.util.List<java.lang.Integer> list = orderedSpatialIndices;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : list) {
            if (((java.lang.Boolean) function1.invoke(kotlin.collections.MapsKt.getValue(spatialChannels, java.lang.Integer.valueOf(((java.lang.Number) obj).intValue())))).booleanValue()) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        return arrayList2.isEmpty() ? kotlin.collections.CollectionsKt.emptyList() : kotlin.collections.CollectionsKt.plus(arrayList2, 23);
    }

    public final java.util.List<java.lang.Integer> offer(int maxOutputChannels) {
        java.util.List<java.lang.Integer> list = orderedSpatialIndices;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : list) {
            if (((java.lang.Number) kotlin.collections.MapsKt.getValue(spatialChannels, java.lang.Integer.valueOf(((java.lang.Number) obj).intValue()))).intValue() <= maxOutputChannels) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        return arrayList2.isEmpty() ? kotlin.collections.CollectionsKt.emptyList() : kotlin.collections.CollectionsKt.plus(arrayList2, 23);
    }

    public final java.util.List<java.lang.Integer> fpOpOfferExact(int i) {
        java.util.List<java.lang.Integer> list = orderedSpatialIndices;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : list) {
            if (((java.lang.Number) kotlin.collections.MapsKt.getValue(spatialChannels, java.lang.Integer.valueOf(((java.lang.Number) obj).intValue()))).intValue() == i) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        return arrayList2.isEmpty() ? kotlin.collections.CollectionsKt.emptyList() : kotlin.collections.CollectionsKt.plus(arrayList2, 23);
    }
}
