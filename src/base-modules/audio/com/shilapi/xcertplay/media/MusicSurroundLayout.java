package com.shilapi.xcertplay.media;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusicSurroundLayout.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/media/MusicSurroundLayout;", "", "channels", "", "mask", "label", "", "<init>", "(IILjava/lang/String;)V", "getChannels", "()I", "getMask", "getLabel", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final /* data */ class MusicSurroundLayout {
    private final int channels;
    private final String label;
    private final int mask;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final MusicSurroundLayout SURROUND_714 = new MusicSurroundLayout(12, 743676, "7.1.4");
    private static final MusicSurroundLayout SURROUND_71 = new MusicSurroundLayout(8, 6396, "7.1");
    private static final MusicSurroundLayout SURROUND_51 = new MusicSurroundLayout(6, 252, "5.1");
    private static final MusicSurroundLayout STEREO = new MusicSurroundLayout(2, 12, "stereo");
    private static final MusicSurroundLayout MONO = new MusicSurroundLayout(1, 4, "mono");

    public static /* synthetic */ MusicSurroundLayout copy$default(MusicSurroundLayout musicSurroundLayout, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = musicSurroundLayout.channels;
        }
        if ((i3 & 2) != 0) {
            i2 = musicSurroundLayout.mask;
        }
        if ((i3 & 4) != 0) {
            str = musicSurroundLayout.label;
        }
        return musicSurroundLayout.copy(i, i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getChannels() {
        return this.channels;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMask() {
        return this.mask;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final MusicSurroundLayout copy(int channels, int mask, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new MusicSurroundLayout(channels, mask, label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MusicSurroundLayout)) {
            return false;
        }
        MusicSurroundLayout musicSurroundLayout = (MusicSurroundLayout) other;
        return this.channels == musicSurroundLayout.channels && this.mask == musicSurroundLayout.mask && Intrinsics.areEqual(this.label, musicSurroundLayout.label);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.channels) * 31) + Integer.hashCode(this.mask)) * 31) + this.label.hashCode();
    }

    public String toString() {
        return "MusicSurroundLayout(channels=" + this.channels + ", mask=" + this.mask + ", label=" + this.label + ")";
    }

    /* JADX INFO: compiled from: MusicSurroundLayout.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u0012J,\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/media/MusicSurroundLayout$Companion;", "", "<init>", "()V", "SURROUND_714", "Lcom/shilapi/xcertplay/media/MusicSurroundLayout;", "getSURROUND_714", "()Lcom/shilapi/xcertplay/media/MusicSurroundLayout;", "SURROUND_71", "getSURROUND_71", "SURROUND_51", "getSURROUND_51", "STEREO", "getSTEREO", "MONO", "getMONO", "fromMask", "mask", "", "forChannels", "channels", "candidates", "", "enabled", "", "audioType", "", "inputChannels", "sdk", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MusicSurroundLayout fpFetch714() {
            return MusicSurroundLayout.SURROUND_714;
        }

        public final MusicSurroundLayout fpFetch71() {
            return MusicSurroundLayout.SURROUND_71;
        }

        public final MusicSurroundLayout fpFetch51() {
            return MusicSurroundLayout.SURROUND_51;
        }

        public final MusicSurroundLayout fpFetchStereo() {
            return MusicSurroundLayout.STEREO;
        }

        public final MusicSurroundLayout fpFetchMono() {
            return MusicSurroundLayout.MONO;
        }

        public final MusicSurroundLayout fpOpFromMask(int i) {
            String label;
            int iBitCount = Integer.bitCount(i);
            if (i == 4) {
                label = "mono";
            } else if (i == 12) {
                label = "stereo";
            } else if (i == 252) {
                label = "5.1";
            } else if (i == 6396) {
                label = "7.1";
            } else if (i == 743676) {
                label = "7.1.4";
            } else {
                Object obj = null;
                for (Object obj2 : AudioOutputCapabilities.candidates$default(AudioOutputCapabilities.INSTANCE, null, 1, null)) {
                    if (((AudioOutputCapabilities.Layout) obj2).getMask() == i) {
                        obj = obj2;
                        break;
                    }
                }
                AudioOutputCapabilities.Layout layout = (AudioOutputCapabilities.Layout) obj;
                if (layout == null || (label = layout.getLabel()) == null) {
                    label = Integer.bitCount(i) + "ch";
                }
            }
            return new MusicSurroundLayout(iBitCount, i, label);
        }

        public final MusicSurroundLayout fpOpForChannels(int i) {
            if (i == 1) {
                return fpFetchMono();
            }
            if (i == 2) {
                return fpFetchStereo();
            }
            if (i == 6) {
                return fpFetch51();
            }
            if (i == 8) {
                return fpFetch71();
            }
            if (i == 10) {
                return fpOpFromMask(737532);
            }
            if (i == 12) {
                return fpFetch714();
            }
            if (i == 14) {
                return fpOpFromMask(202070268);
            }
            if (i != 16) {
                return null;
            }
            return fpOpFromMask(205215996);
        }

        public final List<MusicSurroundLayout> candidates(boolean enabled, String audioType, int inputChannels, int sdk) {
            Intrinsics.checkNotNullParameter(audioType, "audioType");
            if (!enabled || !Intrinsics.areEqual(audioType, "media") || inputChannels != 2) {
                return CollectionsKt.listOf(inputChannels == 1 ? fpFetchMono() : fpFetchStereo());
            }
            List<AudioOutputCapabilities.Layout> listFpFetchLayouts = AudioOutputCapabilities.INSTANCE.getSnapshot().fpFetchLayouts();
            if (listFpFetchLayouts.isEmpty()) {
                listFpFetchLayouts = AudioOutputCapabilities.candidates$default(AudioOutputCapabilities.INSTANCE, null, 1, null);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listFpFetchLayouts) {
                if (((AudioOutputCapabilities.Layout) obj).getChannels() > 2) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(MusicSurroundLayout.INSTANCE.fpOpFromMask(((AudioOutputCapabilities.Layout) it.next()).getMask()));
            }
            List listPlus = CollectionsKt.plus(arrayList3, fpFetchStereo());
            HashSet hashSet = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : listPlus) {
                if (hashSet.add(Integer.valueOf(((MusicSurroundLayout) obj2).getMask()))) {
                    arrayList4.add(obj2);
                }
            }
            return arrayList4;
        }
    }

    public MusicSurroundLayout(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "label");
        this.channels = i;
        this.mask = i2;
        this.label = str;
    }

    public final int getChannels() {
        return this.channels;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getMask() {
        return this.mask;
    }
}
