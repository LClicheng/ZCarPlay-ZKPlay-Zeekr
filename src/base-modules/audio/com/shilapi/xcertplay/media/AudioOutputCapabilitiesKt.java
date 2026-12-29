package com.shilapi.xcertplay.media;

import com.shilapi.xcertplay.airplay.CarPlayNativeProfile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: AudioOutputCapabilities.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"largestApacInput", "", "manualApacFormats", "", "mask", "isMusicOutputMask", "", "shared"}, k = 2, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class AudioOutputCapabilitiesKt {
    private static final int largestApacInput;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fpVerifyTrackOutMask(int i) {
        if (i != 4) {
            return i > 0 && (i & 3) == 0 && (i & 12) == 12;
        }
        return true;
    }

    static {
        List listOffer = CarPlayNativeProfile.INSTANCE.offer(Integer.MAX_VALUE);
        CarPlayNativeProfile carPlayNativeProfile = CarPlayNativeProfile.INSTANCE;
        ArrayList arrayList = new ArrayList();
        Iterator it = listOffer.iterator();
        while (it.hasNext()) {
            Integer numChannels = carPlayNativeProfile.channels(((Number) it.next()).intValue());
            if (numChannels != null) {
                arrayList.add(numChannels);
            }
        }
        Integer num = (Integer) CollectionsKt.maxOrNull(arrayList);
        largestApacInput = num != null ? num.intValue() : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> fpCustomApacFormats(int i) {
        int iMin = Math.min(Integer.bitCount(i), largestApacInput);
        return CarPlayNativeProfile.INSTANCE.supportsChannels(iMin) ? CarPlayNativeProfile.INSTANCE.offer(iMin) : CollectionsKt.emptyList();
    }
}
