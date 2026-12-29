package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoDecoder.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/media/DecoderCandidate;", "", "name", "", "hardware", "", "alias", "lowLatency", "<init>", "(Ljava/lang/String;ZZZ)V", "getName", "()Ljava/lang/String;", "getHardware", "()Z", "getAlias", "getLowLatency", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DecoderCandidate {
    private final boolean alias;
    private final boolean hardware;
    private final boolean lowLatency;
    private final String name;

    public static /* synthetic */ DecoderCandidate copy$default(DecoderCandidate decoderCandidate, String str, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = decoderCandidate.name;
        }
        if ((i & 2) != 0) {
            z = decoderCandidate.hardware;
        }
        if ((i & 4) != 0) {
            z2 = decoderCandidate.alias;
        }
        if ((i & 8) != 0) {
            z3 = decoderCandidate.lowLatency;
        }
        return decoderCandidate.copy(str, z, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHardware() {
        return this.hardware;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAlias() {
        return this.alias;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getLowLatency() {
        return this.lowLatency;
    }

    public final DecoderCandidate copy(String name, boolean hardware, boolean alias, boolean lowLatency) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new DecoderCandidate(name, hardware, alias, lowLatency);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DecoderCandidate)) {
            return false;
        }
        DecoderCandidate decoderCandidate = (DecoderCandidate) other;
        return Intrinsics.areEqual(this.name, decoderCandidate.name) && this.hardware == decoderCandidate.hardware && this.alias == decoderCandidate.alias && this.lowLatency == decoderCandidate.lowLatency;
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + Boolean.hashCode(this.hardware)) * 31) + Boolean.hashCode(this.alias)) * 31) + Boolean.hashCode(this.lowLatency);
    }

    public String toString() {
        return "DecoderCandidate(name=" + this.name + ", hardware=" + this.hardware + ", alias=" + this.alias + ", lowLatency=" + this.lowLatency + ")";
    }

    public DecoderCandidate(String str, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.name = str;
        this.hardware = z;
        this.alias = z2;
        this.lowLatency = z3;
    }

    public final boolean fpFetchLowLatency() {
        return this.lowLatency;
    }

    public final boolean getAlias() {
        return this.alias;
    }

    public final boolean getHardware() {
        return this.hardware;
    }

    public final String getName() {
        return this.name;
    }
}
