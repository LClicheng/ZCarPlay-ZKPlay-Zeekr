package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MtkDecoderTuning.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/media/MtkDecoderCandidate;", "", "name", "", "lowLatency", "", "<init>", "(Ljava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getLowLatency", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MtkDecoderCandidate {
    private final boolean lowLatency;
    private final String name;

    public static /* synthetic */ MtkDecoderCandidate copy$default(MtkDecoderCandidate mtkDecoderCandidate, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mtkDecoderCandidate.name;
        }
        if ((i & 2) != 0) {
            z = mtkDecoderCandidate.lowLatency;
        }
        return mtkDecoderCandidate.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getLowLatency() {
        return this.lowLatency;
    }

    public final MtkDecoderCandidate copy(String name, boolean lowLatency) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new MtkDecoderCandidate(name, lowLatency);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MtkDecoderCandidate)) {
            return false;
        }
        MtkDecoderCandidate mtkDecoderCandidate = (MtkDecoderCandidate) other;
        return Intrinsics.areEqual(this.name, mtkDecoderCandidate.name) && this.lowLatency == mtkDecoderCandidate.lowLatency;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + Boolean.hashCode(this.lowLatency);
    }

    public String toString() {
        return "MtkDecoderCandidate(name=" + this.name + ", lowLatency=" + this.lowLatency + ")";
    }

    public MtkDecoderCandidate(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.name = str;
        this.lowLatency = z;
    }

    public /* synthetic */ MtkDecoderCandidate(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }

    public final boolean fpFetchLowLatency() {
        return this.lowLatency;
    }

    public final String getName() {
        return this.name;
    }
}
