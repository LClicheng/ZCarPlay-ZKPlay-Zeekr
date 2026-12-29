package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WirelessHotspotManager.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\u001a\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0003\u001a#\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\u0010\u0007\u001a\u0019\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\u0010\n\u001a\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\u0010\f\u001a3\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00012\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"wifiFrequencyMhzToChannel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frequencyMHz", "(I)Ljava/lang/Integer;", "wifiChannelToFrequencyMhz", "channel", "band", "(ILjava/lang/Integer;)Ljava/lang/Integer;", "wifiBandLabel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/lang/Integer;)Ljava/lang/String;", "legacyHotspotBandToSoftApBand", "(Ljava/lang/Integer;)Ljava/lang/Integer;", "observedManualHotspotChannel", "apChannel", "connectionFrequencyMHz", "scanFrequencyMHz", "apFrequencyMHz", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)I", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class WirelessHotspotManagerKt {
    public static final java.lang.Integer fpWlanFrequencyMhzToCh(int i) {
        if (2412 <= i && i < 2473) {
            int i2 = i - 2407;
            if (i2 % 5 == 0) {
                return java.lang.Integer.valueOf(i2 / 5);
            }
        }
        if (i == 2484) {
            return 14;
        }
        if (5160 <= i && i < 5896) {
            int i3 = i - 5000;
            if (i3 % 5 == 0) {
                return java.lang.Integer.valueOf(i3 / 5);
            }
        }
        if (5955 > i || i >= 7116) {
            return null;
        }
        int i4 = i - 5950;
        if (i4 % 5 == 0) {
            return java.lang.Integer.valueOf(i4 / 5);
        }
        return null;
    }

    public static /* synthetic */ java.lang.Integer wifiChannelToFrequencyMhz$default(int i, java.lang.Integer num, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        return fpWlanChToFrequencyMhz(i, num);
    }

    public static final java.lang.Integer fpWlanChToFrequencyMhz(int i, java.lang.Integer num) {
        if (i == 0) {
            return null;
        }
        if (num != null && num.intValue() == 1 && 1 <= i && i < 14) {
            return java.lang.Integer.valueOf((i * 5) + 2407);
        }
        if (num != null && num.intValue() == 1 && i == 14) {
            return 2484;
        }
        if (num != null && num.intValue() == 2 && 32 <= i && i < 178) {
            return java.lang.Integer.valueOf((i * 5) + com.shilapi.xcertplay.adb.LocalAdb.READ_TIMEOUT_MS);
        }
        if (num != null && num.intValue() == 4 && 1 <= i && i < 234) {
            return java.lang.Integer.valueOf((i * 5) + 5950);
        }
        return null;
    }

    public static final java.lang.String fpWlanFreqCaption(java.lang.Integer num) {
        if (num != null && num.intValue() == 1) {
            return "2.4 GHz";
        }
        if (num != null && num.intValue() == 2) {
            return "5 GHz";
        }
        if (num != null && num.intValue() == 3) {
            return "2.4 / 5 GHz (auto)";
        }
        if (num != null && num.intValue() == 4) {
            return "6 GHz";
        }
        return null;
    }

    public static final java.lang.Integer fpLegacyApFreqToSoftApFreq(java.lang.Integer num) {
        if (num != null && num.intValue() == 0) {
            return 1;
        }
        if (num != null && num.intValue() == 1) {
            return 2;
        }
        return (num != null && num.intValue() == -1) ? 3 : null;
    }

    public static final int fpObservedCustomApCh(int i, java.lang.Integer num, java.lang.Integer num2, java.lang.Integer num3) {
        java.lang.Integer numFpWlanFrequencyMhzToCh;
        java.lang.Integer numFpWlanFrequencyMhzToCh2;
        java.lang.Integer numFpWlanFrequencyMhzToCh3;
        if (i > 0) {
            return i;
        }
        if (num != null && (numFpWlanFrequencyMhzToCh3 = fpWlanFrequencyMhzToCh(num.intValue())) != null) {
            return numFpWlanFrequencyMhzToCh3.intValue();
        }
        if (num2 != null && (numFpWlanFrequencyMhzToCh2 = fpWlanFrequencyMhzToCh(num2.intValue())) != null) {
            return numFpWlanFrequencyMhzToCh2.intValue();
        }
        if (num3 == null || (numFpWlanFrequencyMhzToCh = fpWlanFrequencyMhzToCh(num3.intValue())) == null) {
            return 0;
        }
        return numFpWlanFrequencyMhzToCh.intValue();
    }
}
