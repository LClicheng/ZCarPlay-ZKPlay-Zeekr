package com.shilapi.xcertplay.media;

import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AudioOutputCapabilities.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013J \u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017J\"\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000b2\u0006\u0010\u001b\u001a\u00020\u001cR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/media/MediaBusLayouts;", "", "<init>", "()V", "route", "Lcom/shilapi/xcertplay/media/MediaBusLayouts$Route;", "channelLimit", "", "getChannelLimit", "()Ljava/lang/Integer;", "positionalMasks", "", "getPositionalMasks", "()Ljava/util/List;", "observe", "", "track", "Landroid/media/AudioTrack;", "prime", "", "sampleRate", "streamOverride", "attributes", "Landroid/media/AudioAttributes;", "candidates", "Lcom/shilapi/xcertplay/media/MusicSurroundLayout;", "probed", "selection", "Lcom/shilapi/xcertplay/media/MusicOutputSelection;", "Route", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class MediaBusLayouts {
    private volatile Route route;

    /* JADX INFO: compiled from: AudioOutputCapabilities.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/media/MediaBusLayouts$Route;", "", "id", "", "masks", "", "maxChannels", "<init>", "(ILjava/util/List;I)V", "getId", "()I", "getMasks", "()Ljava/util/List;", "getMaxChannels", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final /* data */ class Route {
        private final int id;
        private final List<Integer> masks;
        private final int maxChannels;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Route copy$default(Route route, int i, List list, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = route.id;
            }
            if ((i3 & 2) != 0) {
                list = route.masks;
            }
            if ((i3 & 4) != 0) {
                i2 = route.maxChannels;
            }
            return route.copy(i, list, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        public final List<Integer> component2() {
            return this.masks;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMaxChannels() {
            return this.maxChannels;
        }

        public final Route copy(int id, List<Integer> masks, int maxChannels) {
            Intrinsics.checkNotNullParameter(masks, "masks");
            return new Route(id, masks, maxChannels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Route)) {
                return false;
            }
            Route route = (Route) other;
            return this.id == route.id && Intrinsics.areEqual(this.masks, route.masks) && this.maxChannels == route.maxChannels;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.id) * 31) + this.masks.hashCode()) * 31) + Integer.hashCode(this.maxChannels);
        }

        public String toString() {
            return "Route(id=" + this.id + ", masks=" + this.masks + ", maxChannels=" + this.maxChannels + ")";
        }

        public Route(int i, List<Integer> list, int i2) {
            Intrinsics.checkNotNullParameter(list, "masks");
            this.id = i;
            this.masks = list;
            this.maxChannels = i2;
        }

        public final List<Integer> fpFetchMasks() {
            return this.masks;
        }

        public final int fpFetchMaxChannels() {
            return this.maxChannels;
        }

        public final int getId() {
            return this.id;
        }
    }

    public final Integer fpFetchChLimit() {
        Route route = this.route;
        if (route != null) {
            return Integer.valueOf(route.fpFetchMaxChannels());
        }
        return null;
    }

    public final List<Integer> fpFetchPositionalMasks() {
        Route route = this.route;
        List<Integer> listFpFetchMasks = route != null ? route.fpFetchMasks() : null;
        return listFpFetchMasks == null ? CollectionsKt.emptyList() : listFpFetchMasks;
    }

    public static /* synthetic */ String observe$default(MediaBusLayouts mediaBusLayouts, AudioTrack audioTrack, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return mediaBusLayouts.observe(audioTrack, z);
    }

    public final String observe(AudioTrack track, boolean prime) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(track, "track");
        AudioDeviceInfo routedDevice = track.getRoutedDevice();
        if (routedDevice == null) {
            return null;
        }
        int[] channelMasks = routedDevice.getChannelMasks();
        Intrinsics.checkNotNullExpressionValue(channelMasks, "getChannelMasks(...)");
        ArrayList arrayList = new ArrayList();
        for (int i : channelMasks) {
            if (AudioOutputCapabilitiesKt.fpVerifyTrackOutMask(i)) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(CollectionsKt.distinct(arrayList), new Comparator() { // from class: com.shilapi.xcertplay.media.MediaBusLayouts$observe$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(Integer.bitCount(((Number) t2).intValue())), Integer.valueOf(Integer.bitCount(((Number) t).intValue())));
            }
        });
        int[] channelCounts = routedDevice.getChannelCounts();
        Intrinsics.checkNotNullExpressionValue(channelCounts, "getChannelCounts(...)");
        ArrayList arrayList2 = new ArrayList();
        for (int i2 : channelCounts) {
            if (i2 > 0) {
                arrayList2.add(Integer.valueOf(i2));
            }
        }
        Integer num = (Integer) CollectionsKt.maxOrNull(arrayList2);
        if (num == null) {
            Iterator it = listSortedWith.iterator();
            if (it.hasNext()) {
                numValueOf = Integer.valueOf(Integer.bitCount(((Number) it.next()).intValue()));
                while (it.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(Integer.bitCount(((Number) it.next()).intValue()));
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
            } else {
                numValueOf = null;
            }
            num = numValueOf;
        }
        Route route = num != null ? new Route(routedDevice.getId(), listSortedWith, num.intValue()) : null;
        if (Intrinsics.areEqual(route, this.route)) {
            return null;
        }
        this.route = route;
        if (route == null) {
            return null;
        }
        return "Audio: media bus routeId=" + route.getId() + " reportedMasks=" + CollectionsKt.joinToString$default(route.fpFetchMasks(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + (prime ? " (prime)" : "") + " maxChannels=" + route.fpFetchMaxChannels();
    }

    public final String prime(final int sampleRate, final int streamOverride, AudioAttributes attributes) throws Throwable {
        AudioTrack audioTrackPrime$build;
        Throwable th;
        Object obj;
        Throwable th2;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        AudioTrack audioTrack = null;
        if (this.route != null) {
            return null;
        }
        final int i = 12;
        final int i2 = 2;
        try {
            try {
                int minBufferSize = AudioTrack.getMinBufferSize(sampleRate, 12, 2);
                if (minBufferSize <= 0) {
                    return null;
                }
                final int iMax = Math.max(minBufferSize, (sampleRate * 4) / 20);
                audioTrackPrime$build = streamOverride == 0 ? prime$build(attributes, 2, sampleRate, 12, iMax) : (AudioTrack) LegacyAudioFallback.INSTANCE.build(new Function0() { // from class: com.shilapi.xcertplay.media.MediaBusLayouts$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return MediaBusLayouts.prime$lambda$5(streamOverride, sampleRate, i, i2, iMax);
                    }
                }, new Function1() { // from class: com.shilapi.xcertplay.media.MediaBusLayouts$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj4) {
                        return Boolean.valueOf(MediaBusLayouts.prime$lambda$6((AudioTrack) obj4));
                    }
                }, new Function1() { // from class: com.shilapi.xcertplay.media.MediaBusLayouts$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj4) {
                        return MediaBusLayouts.prime$lambda$7((AudioTrack) obj4);
                    }
                }, new MediaBusLayouts$prime$built$4(attributes, 2, sampleRate, 12, iMax));
                try {
                    if (audioTrackPrime$build.getState() != 1) {
                        if (audioTrackPrime$build != null) {
                            try {
                                Result.Companion companion = Result.Companion;
                                MediaBusLayouts mediaBusLayouts = this;
                                audioTrackPrime$build.release();
                                obj3 = Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th3) {
                                Result.Companion companion2 = Result.Companion;
                                obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
                            }
                            Result.box-impl(obj3);
                        }
                        return null;
                    }
                    audioTrackPrime$build.setVolume(0.0f);
                    audioTrackPrime$build.write(new byte[iMax], 0, iMax, 1);
                    audioTrackPrime$build.play();
                    for (int i3 = 0; i3 < 5; i3++) {
                        String strObserve = observe(audioTrackPrime$build, true);
                        if (strObserve != null) {
                            if (audioTrackPrime$build != null) {
                                Result.Companion companion3 = Result.Companion;
                                audioTrackPrime$build.release();
                                Result.box-impl(Result.constructor-impl(Unit.INSTANCE));
                            }
                            return strObserve;
                        }
                        if (i3 < 4) {
                            Thread.sleep(10L);
                        }
                    }
                    if (audioTrackPrime$build != null) {
                        try {
                            Result.Companion companion4 = Result.Companion;
                            MediaBusLayouts mediaBusLayouts2 = this;
                            audioTrackPrime$build.release();
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th4) {
                            th2 = th4;
                            Result.Companion companion5 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                        }
                        Result.box-impl(obj2);
                    }
                    return null;
                } catch (InterruptedException e) {
                    throw e;
                } catch (Exception unused) {
                    if (audioTrackPrime$build != null) {
                        try {
                            Result.Companion companion6 = Result.Companion;
                            audioTrackPrime$build.release();
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th5) {
                            th2 = th5;
                            Result.Companion companion7 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                        }
                        Result.box-impl(obj2);
                    }
                } catch (Throwable th6) {
                    audioTrack = audioTrackPrime$build;
                    th = th6;
                    if (audioTrack == null) {
                        throw th;
                    }
                    try {
                        Result.Companion companion8 = Result.Companion;
                        audioTrack.release();
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th7) {
                        Result.Companion companion9 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th7));
                    }
                    Result.box-impl(obj);
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (InterruptedException e2) {
            throw e2;
        } catch (Exception unused2) {
            audioTrackPrime$build = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioTrack prime$build(AudioAttributes audioAttributes, int i, int i2, int i3, int i4) {
        AudioTrack audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(audioAttributes).setAudioFormat(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(i3).build()).setTransferMode(1).setBufferSizeInBytes(i4).build();
        Intrinsics.checkNotNullExpressionValue(audioTrackBuild, "build(...)");
        return audioTrackBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioTrack prime$lambda$5(int i, int i2, int i3, int i4, int i5) {
        return new AudioTrack(i, i2, i3, i4, i5, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean prime$lambda$6(AudioTrack audioTrack) {
        Intrinsics.checkNotNullParameter(audioTrack, "it");
        return audioTrack.getState() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prime$lambda$7(AudioTrack audioTrack) {
        Intrinsics.checkNotNullParameter(audioTrack, "it");
        audioTrack.release();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0073  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:34:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cc A[LOOP:5: B:42:0x00c6->B:44:0x00cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:56:0x0110 A[LOOP:0: B:54:0x010a->B:56:0x0110, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0149  */
    /* JADX WARN: Code duplicated, block: B:69:0x017f  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:93:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x01e0 A[SYNTHETIC] */
    public final List<MusicSurroundLayout> candidates(List<MusicSurroundLayout> probed, MusicOutputSelection selection) {
        Integer numValueOf;
        int iFpFetchMaxChannels;
        ArrayList arrayList;
        ArrayList arrayListEmptyList;
        int channels;
        List<Integer> listFpFetchMasks;
        ArrayList arrayList2;
        Iterator<T> it;
        HashSet hashSet;
        ArrayList arrayList3;
        List<MusicSurroundLayout> listPlus;
        ArrayList arrayList4;
        MusicSurroundLayout musicSurroundLayout;
        Intrinsics.checkNotNullParameter(probed, "probed");
        Intrinsics.checkNotNullParameter(selection, "selection");
        Route route = this.route;
        Integer numValueOf2 = Integer.valueOf(selection.getMask());
        int iIntValue = numValueOf2.intValue();
        if (selection.getMode() != MusicOutputMode.MANUAL || !AudioOutputCapabilitiesKt.fpVerifyTrackOutMask(iIntValue)) {
            numValueOf2 = null;
        }
        MusicSurroundLayout musicSurroundLayoutFpOpFromMask = numValueOf2 != null ? MusicSurroundLayout.INSTANCE.fpOpFromMask(numValueOf2.intValue()) : null;
        Route route2 = selection.getMode() == MusicOutputMode.PLAYBACK_ROUTE ? route : null;
        if (musicSurroundLayoutFpOpFromMask != null) {
            iFpFetchMaxChannels = musicSurroundLayoutFpOpFromMask.getChannels();
        } else {
            if (route2 != null) {
                iFpFetchMaxChannels = route2.fpFetchMaxChannels();
            } else {
                numValueOf = null;
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                return CollectionsKt.listOf(MusicSurroundLayout.INSTANCE.fpFetchMono());
            }
            if (numValueOf == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List listCandidates$default = AudioOutputCapabilities.candidates$default(AudioOutputCapabilities.INSTANCE, null, 1, null);
                ArrayList arrayList5 = new ArrayList();
                for (Object obj : listCandidates$default) {
                    AudioOutputCapabilities.Layout layout = (AudioOutputCapabilities.Layout) obj;
                    channels = layout.getChannels();
                    if (3 > channels && channels <= numValueOf.intValue() && AudioOutputCapabilitiesKt.fpVerifyTrackOutMask(layout.getMask())) {
                        arrayList5.add(obj);
                    }
                }
                ArrayList<AudioOutputCapabilities.Layout> arrayList6 = arrayList5;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
                for (AudioOutputCapabilities.Layout layout2 : arrayList6) {
                    arrayList.add(new MusicSurroundLayout(layout2.getChannels(), layout2.getMask(), layout2.getLabel()));
                }
                arrayListEmptyList = arrayList;
            }
            if (musicSurroundLayoutFpOpFromMask == null) {
                route = route2;
            }
            listFpFetchMasks = route != null ? route.fpFetchMasks() : null;
            if (listFpFetchMasks == null) {
                listFpFetchMasks = CollectionsKt.emptyList();
            }
            List<Integer> list = listFpFetchMasks;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(MusicSurroundLayout.INSTANCE.fpOpFromMask(((Number) it.next()).intValue()));
            }
            List listPlus2 = CollectionsKt.plus(CollectionsKt.plus(arrayList2, probed), arrayListEmptyList);
            ArrayList arrayList7 = new ArrayList();
            for (Object obj2 : listPlus2) {
                musicSurroundLayout = (MusicSurroundLayout) obj2;
                if (musicSurroundLayout.getChannels() <= 2 && (numValueOf == null || musicSurroundLayout.getChannels() <= numValueOf.intValue())) {
                    arrayList7.add(obj2);
                }
            }
            hashSet = new HashSet();
            arrayList3 = new ArrayList();
            for (Object obj3 : arrayList7) {
                if (hashSet.add(Integer.valueOf(((MusicSurroundLayout) obj3).getMask()))) {
                    arrayList3.add(obj3);
                }
            }
            listPlus = CollectionsKt.plus(CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.shilapi.xcertplay.media.MediaBusLayouts$candidates$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((MusicSurroundLayout) t2).getChannels()), Integer.valueOf(((MusicSurroundLayout) t).getChannels()));
                }
            }), MusicSurroundLayout.INSTANCE.fpFetchStereo());
            if (musicSurroundLayoutFpOpFromMask == null) {
                return listPlus;
            }
            List listListOf = CollectionsKt.listOf(musicSurroundLayoutFpOpFromMask);
            arrayList4 = new ArrayList();
            for (Object obj4 : listPlus) {
                if (((MusicSurroundLayout) obj4).getMask() != musicSurroundLayoutFpOpFromMask.getMask()) {
                    arrayList4.add(obj4);
                }
            }
            return CollectionsKt.plus(listListOf, arrayList4);
        }
        numValueOf = Integer.valueOf(iFpFetchMaxChannels);
        if (numValueOf != null) {
            return CollectionsKt.listOf(MusicSurroundLayout.INSTANCE.fpFetchMono());
        }
        if (numValueOf == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            List listCandidates$default2 = AudioOutputCapabilities.candidates$default(AudioOutputCapabilities.INSTANCE, null, 1, null);
            ArrayList arrayList8 = new ArrayList();
            while (r3.hasNext()) {
                AudioOutputCapabilities.Layout layout3 = (AudioOutputCapabilities.Layout) obj;
                channels = layout3.getChannels();
                if (3 > channels) {
                }
            }
            ArrayList<AudioOutputCapabilities.Layout> arrayList9 = arrayList8;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
            while (r6.hasNext()) {
                arrayList.add(new MusicSurroundLayout(layout2.getChannels(), layout2.getMask(), layout2.getLabel()));
            }
            arrayListEmptyList = arrayList;
        }
        if (musicSurroundLayoutFpOpFromMask == null) {
            route = route2;
        }
        if (route != null) {
        }
        if (listFpFetchMasks == null) {
            listFpFetchMasks = CollectionsKt.emptyList();
        }
        List<Integer> list2 = listFpFetchMasks;
        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(MusicSurroundLayout.INSTANCE.fpOpFromMask(((Number) it.next()).intValue()));
        }
        List listPlus3 = CollectionsKt.plus(CollectionsKt.plus(arrayList2, probed), arrayListEmptyList);
        ArrayList arrayList10 = new ArrayList();
        while (r12.hasNext()) {
            musicSurroundLayout = (MusicSurroundLayout) obj2;
            if (musicSurroundLayout.getChannels() <= 2) {
            }
        }
        hashSet = new HashSet();
        arrayList3 = new ArrayList();
        while (r13.hasNext()) {
            if (hashSet.add(Integer.valueOf(((MusicSurroundLayout) obj3).getMask()))) {
                arrayList3.add(obj3);
            }
        }
        listPlus = CollectionsKt.plus(CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.shilapi.xcertplay.media.MediaBusLayouts$candidates$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((MusicSurroundLayout) t2).getChannels()), Integer.valueOf(((MusicSurroundLayout) t).getChannels()));
            }
        }), MusicSurroundLayout.INSTANCE.fpFetchStereo());
        if (musicSurroundLayoutFpOpFromMask == null) {
            return listPlus;
        }
        List listListOf2 = CollectionsKt.listOf(musicSurroundLayoutFpOpFromMask);
        arrayList4 = new ArrayList();
        while (r12.hasNext()) {
            if (((MusicSurroundLayout) obj4).getMask() != musicSurroundLayoutFpOpFromMask.getMask()) {
                arrayList4.add(obj4);
            }
        }
        return CollectionsKt.plus(listListOf2, arrayList4);
    }
}
