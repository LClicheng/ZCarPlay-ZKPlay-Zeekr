package com.zcplay.ext.cinema;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: CinemaSourceLibrary.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"replacing", "Lcom/zcplay/ext/cinema/CinemaSourceSnapshot;", "source", "Lcom/zcplay/ext/cinema/CinemaSource;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CinemaSourceLibraryKt {
    /* JADX WARN: Code duplicated, block: B:48:0x0181 A[PHI: r10
      0x0181: PHI (r10v7 com.zcplay.ext.cinema.CinemaChannel) = (r10v6 com.zcplay.ext.cinema.CinemaChannel), (r10v13 com.zcplay.ext.cinema.CinemaChannel) binds: [B:41:0x0160, B:46:0x017e] A[DONT_GENERATE, DONT_INLINE]] */
    public static final CinemaSourceSnapshot fpOpReplacing(CinemaSourceSnapshot cinemaSourceSnapshot, CinemaSource cinemaSource) {
        Object next;
        Intrinsics.checkNotNullParameter(cinemaSourceSnapshot, "<this>");
        Intrinsics.checkNotNullParameter(cinemaSource, "source");
        Iterator<T> it = cinemaSourceSnapshot.getSources().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CinemaSource) next).getId(), cinemaSource.getId()));
        final CinemaSource cinemaSource2 = (CinemaSource) next;
        if (cinemaSource2 == null) {
            return CinemaSourceSnapshot.copy$default(cinemaSourceSnapshot, CollectionsKt.plus(cinemaSourceSnapshot.getSources(), cinemaSource), null, 2, null);
        }
        List<CinemaChannel> channels = cinemaSource2.getChannels();
        HashSet hashSet = new HashSet();
        Iterator<T> it2 = channels.iterator();
        while (it2.hasNext()) {
            hashSet.add(((CinemaChannel) it2.next()).fpFetchBookmarkTok());
        }
        HashSet hashSet2 = hashSet;
        Sequence sequenceFlatMap = SequencesKt.flatMap(SequencesKt.filter(CollectionsKt.asSequence(cinemaSourceSnapshot.getSources()), new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourceLibraryKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CinemaSourceLibraryKt.replacing$lambda$2(cinemaSource2, (CinemaSource) obj));
            }
        }), new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourceLibraryKt$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return CinemaSourceLibraryKt.replacing$lambda$3((CinemaSource) obj);
            }
        });
        HashSet hashSet3 = new HashSet();
        Iterator it3 = sequenceFlatMap.iterator();
        while (it3.hasNext()) {
            hashSet3.add(((CinemaChannel) it3.next()).fpFetchBookmarkTok());
        }
        HashSet hashSet4 = hashSet3;
        List<CinemaChannel> channels2 = cinemaSource.getChannels();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(channels2, 10)), 16));
        for (Object obj : channels2) {
            linkedHashMap.put(((CinemaChannel) obj).fpFetchBookmarkTok(), obj);
        }
        List<CinemaChannel> channels3 = cinemaSource.getChannels();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : channels3) {
            CinemaChannel cinemaChannel = (CinemaChannel) obj2;
            Pair pair = TuplesKt.to(cinemaChannel.getTitle(), cinemaChannel.getGroup());
            Object obj3 = linkedHashMap2.get(pair);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap2.put(pair, obj3);
            }
            ((List) obj3).add(obj2);
        }
        List<CinemaChannel> listFpFetchFavorites = cinemaSourceSnapshot.fpFetchFavorites();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFpFetchFavorites, 10));
        for (CinemaChannel cinemaChannel2 : listFpFetchFavorites) {
            if (hashSet2.contains(cinemaChannel2.fpFetchBookmarkTok()) && !hashSet4.contains(cinemaChannel2.fpFetchBookmarkTok())) {
                CinemaChannel cinemaChannel3 = (CinemaChannel) linkedHashMap.get(cinemaChannel2.fpFetchBookmarkTok());
                if (cinemaChannel3 != null) {
                    cinemaChannel2 = cinemaChannel3;
                } else {
                    List list = (List) linkedHashMap2.get(TuplesKt.to(cinemaChannel2.getTitle(), cinemaChannel2.getGroup()));
                    cinemaChannel3 = list != null ? (CinemaChannel) CollectionsKt.singleOrNull(list) : null;
                    if (cinemaChannel3 != null) {
                        cinemaChannel2 = cinemaChannel3;
                    }
                }
            }
            arrayList.add(cinemaChannel2);
        }
        HashSet hashSet5 = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : arrayList) {
            if (hashSet5.add(((CinemaChannel) obj4).fpFetchBookmarkTok())) {
                arrayList2.add(obj4);
            }
        }
        ArrayList arrayList3 = arrayList2;
        List<CinemaSource> sources = cinemaSourceSnapshot.getSources();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sources, 10));
        for (CinemaSource cinemaSource3 : sources) {
            if (Intrinsics.areEqual(cinemaSource3.getId(), cinemaSource2.getId())) {
                cinemaSource3 = cinemaSource;
            }
            arrayList4.add(cinemaSource3);
        }
        return cinemaSourceSnapshot.copy(arrayList4, arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean replacing$lambda$2(CinemaSource cinemaSource, CinemaSource cinemaSource2) {
        Intrinsics.checkNotNullParameter(cinemaSource2, "it");
        return !Intrinsics.areEqual(cinemaSource2.getId(), cinemaSource.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Sequence replacing$lambda$3(CinemaSource cinemaSource) {
        Intrinsics.checkNotNullParameter(cinemaSource, "it");
        return CollectionsKt.asSequence(cinemaSource.getChannels());
    }
}
