package com.zcplay.ext.cinema;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaChannelHealth.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\u001a2\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\f\u0010\n\u001a\u00020\u0004*\u00020\u0002H\u0000\u001a:\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\f\u001a\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"matchingChannels", "", "Lcom/zcplay/ext/cinema/CinemaChannel;", "group", "", "query", "availability", "Lcom/zcplay/ext/cinema/CinemaAvailability;", "stationSeparator", "Lkotlin/text/Regex;", "stationKey", "cinemaFallbackChannels", "selected", "allChannels", "visibleChannels", "skipUnavailable", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CinemaChannelHealthKt {
    private static final Regex stationSeparator = new Regex("[\\s_-]+");

    public static final List<CinemaChannel> fpOpMatchingChannels(List<CinemaChannel> list, String str, String str2, CinemaAvailability cinemaAvailability) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str2, "query");
        Intrinsics.checkNotNullParameter(cinemaAvailability, "availability");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            CinemaChannel cinemaChannel = (CinemaChannel) obj;
            if (str == null || Intrinsics.areEqual(cinemaChannel.getGroup(), str)) {
                String str3 = str2;
                if (StringsKt.isBlank(str3) || StringsKt.contains(cinemaChannel.getTitle(), str3, true) || StringsKt.contains(cinemaChannel.getGroup(), str3, true)) {
                    if (cinemaAvailability == CinemaAvailability.ALL || cinemaAvailability.accepts(CinemaChannelHealth.INSTANCE.get(cinemaChannel))) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    public static final String fpStationTok(CinemaChannel cinemaChannel) {
        Intrinsics.checkNotNullParameter(cinemaChannel, "<this>");
        String title = cinemaChannel.getTitle();
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String upperCase = title.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return StringsKt.replace$default(stationSeparator.replace(upperCase, ""), "PLUS", "+", false, 4, (Object) null);
    }

    public static final List<CinemaChannel> fpTheaterDegradeChannels(final CinemaChannel cinemaChannel, List<CinemaChannel> list, List<CinemaChannel> list2, boolean z) {
        List listEmptyList;
        Sequence sequenceEmptySequence;
        Intrinsics.checkNotNullParameter(cinemaChannel, "selected");
        Intrinsics.checkNotNullParameter(list, "allChannels");
        Intrinsics.checkNotNullParameter(list2, "visibleChannels");
        String strFpStationTok = fpStationTok(cinemaChannel);
        int i = 0;
        if (StringsKt.isBlank(strFpStationTok) || StringsKt.endsWith$default(strFpStationTok, ".M3U8", false, 2, (Object) null) || StringsKt.endsWith$default(strFpStationTok, ".M3U", false, 2, (Object) null)) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                CinemaChannel cinemaChannel2 = (CinemaChannel) obj;
                if (Intrinsics.areEqual(fpStationTok(cinemaChannel2), strFpStationTok) && !Intrinsics.areEqual(cinemaChannel2.fpFetchBookmarkTok(), cinemaChannel.fpFetchBookmarkTok())) {
                    arrayList.add(obj);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (hashSet.add(((CinemaChannel) obj2).fpFetchBookmarkTok())) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : arrayList2) {
                CinemaChannelCheck cinemaChannelCheck = CinemaChannelHealth.INSTANCE.get((CinemaChannel) obj3);
                if (!((cinemaChannelCheck == null || cinemaChannelCheck.fpFetchReachable()) ? false : true)) {
                    arrayList3.add(obj3);
                }
            }
            listEmptyList = CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.zcplay.ext.cinema.CinemaChannelHealthKt$cinemaFallbackChannels$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    CinemaChannelCheck cinemaChannelCheck2 = CinemaChannelHealth.INSTANCE.get((CinemaChannel) t2);
                    Boolean boolValueOf = Boolean.valueOf(cinemaChannelCheck2 != null && cinemaChannelCheck2.fpFetchReachable());
                    CinemaChannelCheck cinemaChannelCheck3 = CinemaChannelHealth.INSTANCE.get((CinemaChannel) t);
                    return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(cinemaChannelCheck3 != null && cinemaChannelCheck3.fpFetchReachable()));
                }
            });
        }
        Iterator<CinemaChannel> it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(it.next().fpFetchBookmarkTok(), cinemaChannel.fpFetchBookmarkTok())) {
                break;
            }
            i++;
        }
        if (z && i >= 0) {
            sequenceEmptySequence = SequencesKt.sequence(new CinemaChannelHealthKt$cinemaFallbackChannels$following$1(list2, i, null));
        } else {
            sequenceEmptySequence = SequencesKt.emptySequence();
        }
        return SequencesKt.toList(SequencesKt.take(SequencesKt.filter(SequencesKt.distinctBy(SequencesKt.filter(SequencesKt.plus(CollectionsKt.asSequence(listEmptyList), sequenceEmptySequence), new Function1() { // from class: com.zcplay.ext.cinema.CinemaChannelHealthKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj4) {
                return Boolean.valueOf(CinemaChannelHealthKt.cinemaFallbackChannels$lambda$6(cinemaChannel, (CinemaChannel) obj4));
            }
        }), new Function1() { // from class: com.zcplay.ext.cinema.CinemaChannelHealthKt$$ExternalSyntheticLambda1
            public final Object invoke(Object obj4) {
                return CinemaChannelHealthKt.cinemaFallbackChannels$lambda$7((CinemaChannel) obj4);
            }
        }), new Function1() { // from class: com.zcplay.ext.cinema.CinemaChannelHealthKt$$ExternalSyntheticLambda2
            public final Object invoke(Object obj4) {
                return Boolean.valueOf(CinemaChannelHealthKt.cinemaFallbackChannels$lambda$8((CinemaChannel) obj4));
            }
        }), 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean cinemaFallbackChannels$lambda$6(CinemaChannel cinemaChannel, CinemaChannel cinemaChannel2) {
        Intrinsics.checkNotNullParameter(cinemaChannel2, "it");
        return !Intrinsics.areEqual(cinemaChannel2.fpFetchBookmarkTok(), cinemaChannel.fpFetchBookmarkTok());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair cinemaFallbackChannels$lambda$7(CinemaChannel cinemaChannel) {
        Intrinsics.checkNotNullParameter(cinemaChannel, "it");
        return cinemaChannel.fpFetchBookmarkTok();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean cinemaFallbackChannels$lambda$8(CinemaChannel cinemaChannel) {
        Intrinsics.checkNotNullParameter(cinemaChannel, "it");
        CinemaChannelCheck cinemaChannelCheck = CinemaChannelHealth.INSTANCE.get(cinemaChannel);
        boolean z = false;
        if (cinemaChannelCheck != null && !cinemaChannelCheck.fpFetchReachable()) {
            z = true;
        }
        return !z;
    }
}
