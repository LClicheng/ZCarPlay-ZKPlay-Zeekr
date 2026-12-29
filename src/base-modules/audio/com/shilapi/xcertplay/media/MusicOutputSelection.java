package com.shilapi.xcertplay.media;

import com.shilapi.xcertplay.airplay.CarPlayNativeProfile;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AudioOutputCapabilities.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0010J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/media/MusicOutputSelection;", "", "mode", "Lcom/shilapi/xcertplay/media/MusicOutputMode;", "mask", "", "<init>", "(Lcom/shilapi/xcertplay/media/MusicOutputMode;I)V", "getMode", "()Lcom/shilapi/xcertplay/media/MusicOutputMode;", "getMask", "()I", "apacFormats", "", "audioTrackMax", "routeMax", "(ILjava/lang/Integer;)Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final /* data */ class MusicOutputSelection {
    private final int mask;
    private final MusicOutputMode mode;

    /* JADX INFO: compiled from: AudioOutputCapabilities.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MusicOutputMode.values().length];
            try {
                iArr[MusicOutputMode.AUDIO_TRACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MusicOutputMode.PLAYBACK_ROUTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MusicOutputMode.MANUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ MusicOutputSelection copy$default(MusicOutputSelection musicOutputSelection, MusicOutputMode musicOutputMode, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            musicOutputMode = musicOutputSelection.mode;
        }
        if ((i2 & 2) != 0) {
            i = musicOutputSelection.mask;
        }
        return musicOutputSelection.copy(musicOutputMode, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MusicOutputMode getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMask() {
        return this.mask;
    }

    public final MusicOutputSelection copy(MusicOutputMode mode, int mask) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new MusicOutputSelection(mode, mask);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MusicOutputSelection)) {
            return false;
        }
        MusicOutputSelection musicOutputSelection = (MusicOutputSelection) other;
        return this.mode == musicOutputSelection.mode && this.mask == musicOutputSelection.mask;
    }

    public int hashCode() {
        return (this.mode.hashCode() * 31) + Integer.hashCode(this.mask);
    }

    public String toString() {
        return "MusicOutputSelection(mode=" + this.mode + ", mask=" + this.mask + ")";
    }

    public MusicOutputSelection(MusicOutputMode musicOutputMode, int i) {
        Intrinsics.checkNotNullParameter(musicOutputMode, "mode");
        this.mode = musicOutputMode;
        this.mask = i;
    }

    public /* synthetic */ MusicOutputSelection(MusicOutputMode musicOutputMode, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(musicOutputMode, (i2 & 2) != 0 ? 0 : i);
    }

    public final int getMask() {
        return this.mask;
    }

    public final MusicOutputMode getMode() {
        return this.mode;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<Integer> apacFormats(int audioTrackMax, Integer routeMax) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()];
        if (i == 1) {
            return CarPlayNativeProfile.INSTANCE.offer(audioTrackMax);
        }
        if (i != 2) {
            if (i == 3) {
                return AudioOutputCapabilitiesKt.fpCustomApacFormats(this.mask);
            }
            throw new NoWhenBranchMatchedException();
        }
        CarPlayNativeProfile carPlayNativeProfile = CarPlayNativeProfile.INSTANCE;
        if (routeMax != null) {
            audioTrackMax = routeMax.intValue();
        }
        return carPlayNativeProfile.offer(audioTrackMax);
    }
}
