package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: MediaFormatProbe.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 (2\u00020\u0001:\u0001(B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\u0014\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\nR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\fR\u0014\u0010\u0018\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\fR\u0014\u0010\u001a\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\fR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020%8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/shilapi/xcertplay/airplay/MediaFormatProbe;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "index", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "includeLegacyBit", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "streamType", "<init>", "(IZI)V", "getIndex", "()I", "getIncludeLegacyBit", "()Z", "getStreamType", "realtime", "getRealtime$shared", "stereoIndex", "getStereoIndex$shared", "claimed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "claim", "claim$shared", "nativeProfile", "getNativeProfile$shared", "pcmProfile", "getPcmProfile$shared", "compatibleProfile", "getCompatibleProfile$shared", "offeredIndices", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getOfferedIndices$shared", "()Ljava/util/List;", "mask", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getMask$shared", "()J", "declaration", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getDeclaration$shared", "()Ljava/lang/String;", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MediaFormatProbe {
    public static final long DURATION_MILLIS = 90000;
    private final java.util.concurrent.atomic.AtomicBoolean claimed;
    private final boolean includeLegacyBit;
    private final int index;
    private final int streamType;

    public MediaFormatProbe(int i, boolean z, int i2) {
        this.index = i;
        this.includeLegacyBit = z;
        this.streamType = i2;
        if (i < 0 || i >= 128) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (!kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{100, 102, 103}).contains(java.lang.Integer.valueOf(i2))) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (i2 != 103 && com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.INSTANCE.fromIndex(i) == null) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        this.claimed = new java.util.concurrent.atomic.AtomicBoolean(false);
    }

    public /* synthetic */ MediaFormatProbe(int i, boolean z, int i2, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? true : z, (i3 & 4) != 0 ? 103 : i2);
    }

    /* JADX INFO: renamed from: fpFetchIncludeLegacyBit, reason: from getter */
    public final boolean getIncludeLegacyBit() {
        return this.includeLegacyBit;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getStreamType() {
        return this.streamType;
    }

    public final boolean getRealtime$shared() {
        return this.streamType != 103;
    }

    public final int getStereoIndex$shared() {
        return getRealtime$shared() ? 15 : 23;
    }

    public final boolean claim$shared() {
        return this.claimed.compareAndSet(false, true);
    }

    public final boolean getNativeProfile$shared() {
        return (getRealtime$shared() || !this.includeLegacyBit || com.shilapi.xcertplay.airplay.CarPlayNativeProfile.INSTANCE.channels(this.index) == null) ? false : true;
    }

    public final boolean getPcmProfile$shared() {
        return com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.INSTANCE.fromIndex(this.index) != null;
    }

    public final boolean getCompatibleProfile$shared() {
        return getNativeProfile$shared() || getPcmProfile$shared();
    }

    public final java.util.List<java.lang.Integer> getOfferedIndices$shared() {
        return (getNativeProfile$shared() || (getPcmProfile$shared() && this.includeLegacyBit)) ? kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{java.lang.Integer.valueOf(this.index), java.lang.Integer.valueOf(getStereoIndex$shared())}) : kotlin.collections.CollectionsKt.listOf(java.lang.Integer.valueOf(this.index));
    }

    public final long getMask$shared() {
        int i;
        if (getRealtime$shared()) {
            return com.shilapi.xcertplay.airplay.BufferedPcmFormats.BITS;
        }
        if (getCompatibleProfile$shared()) {
            return 4194304L;
        }
        if (!this.includeLegacyBit || (i = this.index) >= 63) {
            return 0L;
        }
        return 1 << i;
    }

    public final java.lang.String getDeclaration$shared() {
        if (getRealtime$shared()) {
            return "realtime-" + this.streamType + "-lpcm-experiment";
        }
        if (getPcmProfile$shared() && !this.includeLegacyBit) {
            return "carplay-lpcm-only-experiment";
        }
        if (getPcmProfile$shared()) {
            return "carplay-lpcm-experiment";
        }
        if (getNativeProfile$shared()) {
            return "carplay-native-reference";
        }
        return getMask$shared() == 0 ? "extended-only" : "bit-and-extended";
    }
}
