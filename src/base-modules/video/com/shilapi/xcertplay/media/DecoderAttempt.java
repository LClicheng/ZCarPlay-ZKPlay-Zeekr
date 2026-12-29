package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoDecoder.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/media/DecoderAttempt;", "", "codecName", "", "tuned", "", "operatingRate", "", "mtkMode", "Lcom/shilapi/xcertplay/media/MtkDecoderMode;", "<init>", "(Ljava/lang/String;ZILcom/shilapi/xcertplay/media/MtkDecoderMode;)V", "getCodecName", "()Ljava/lang/String;", "getTuned", "()Z", "getOperatingRate", "()I", "getMtkMode", "()Lcom/shilapi/xcertplay/media/MtkDecoderMode;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DecoderAttempt {
    private final String codecName;
    private final MtkDecoderMode mtkMode;
    private final int operatingRate;
    private final boolean tuned;

    public static /* synthetic */ DecoderAttempt copy$default(DecoderAttempt decoderAttempt, String str, boolean z, int i, MtkDecoderMode mtkDecoderMode, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = decoderAttempt.codecName;
        }
        if ((i2 & 2) != 0) {
            z = decoderAttempt.tuned;
        }
        if ((i2 & 4) != 0) {
            i = decoderAttempt.operatingRate;
        }
        if ((i2 & 8) != 0) {
            mtkDecoderMode = decoderAttempt.mtkMode;
        }
        return decoderAttempt.copy(str, z, i, mtkDecoderMode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCodecName() {
        return this.codecName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getTuned() {
        return this.tuned;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getOperatingRate() {
        return this.operatingRate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MtkDecoderMode getMtkMode() {
        return this.mtkMode;
    }

    public final DecoderAttempt copy(String codecName, boolean tuned, int operatingRate, MtkDecoderMode mtkMode) {
        Intrinsics.checkNotNullParameter(mtkMode, "mtkMode");
        return new DecoderAttempt(codecName, tuned, operatingRate, mtkMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DecoderAttempt)) {
            return false;
        }
        DecoderAttempt decoderAttempt = (DecoderAttempt) other;
        return Intrinsics.areEqual(this.codecName, decoderAttempt.codecName) && this.tuned == decoderAttempt.tuned && this.operatingRate == decoderAttempt.operatingRate && this.mtkMode == decoderAttempt.mtkMode;
    }

    public int hashCode() {
        String str = this.codecName;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.tuned)) * 31) + Integer.hashCode(this.operatingRate)) * 31) + this.mtkMode.hashCode();
    }

    public String toString() {
        return "DecoderAttempt(codecName=" + this.codecName + ", tuned=" + this.tuned + ", operatingRate=" + this.operatingRate + ", mtkMode=" + this.mtkMode + ")";
    }

    public DecoderAttempt(String str, boolean z, int i, MtkDecoderMode mtkDecoderMode) {
        Intrinsics.checkNotNullParameter(mtkDecoderMode, "mtkMode");
        this.codecName = str;
        this.tuned = z;
        this.operatingRate = i;
        this.mtkMode = mtkDecoderMode;
    }

    public final String getCodecName() {
        return this.codecName;
    }

    public final boolean fpFetchTuned() {
        return this.tuned;
    }

    public final int fpFetchOperatingFreq() {
        return this.operatingRate;
    }

    public /* synthetic */ DecoderAttempt(String str, boolean z, int i, MtkDecoderMode mtkDecoderMode, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? MtkDecoderMode.NONE : mtkDecoderMode);
    }

    public final MtkDecoderMode fpFetchMtkProfile() {
        return this.mtkMode;
    }
}
