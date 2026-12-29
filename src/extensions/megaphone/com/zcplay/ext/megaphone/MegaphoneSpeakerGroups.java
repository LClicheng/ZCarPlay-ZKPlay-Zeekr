package com.zcplay.ext.megaphone;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MegaphoneSpeakerDialog.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneSpeakerGroups;", "", "outer", "", "Lcom/zcplay/ext/megaphone/MegaphoneSpeakerOption;", "folded", "autoExpandFolded", "", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "getOuter", "()Ljava/util/List;", "getFolded", "getAutoExpandFolded", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final /* data */ class MegaphoneSpeakerGroups {
    private final boolean autoExpandFolded;
    private final List<MegaphoneSpeakerOption> folded;
    private final List<MegaphoneSpeakerOption> outer;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MegaphoneSpeakerGroups copy$default(MegaphoneSpeakerGroups megaphoneSpeakerGroups, List list, List list2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = megaphoneSpeakerGroups.outer;
        }
        if ((i & 2) != 0) {
            list2 = megaphoneSpeakerGroups.folded;
        }
        if ((i & 4) != 0) {
            z = megaphoneSpeakerGroups.autoExpandFolded;
        }
        return megaphoneSpeakerGroups.copy(list, list2, z);
    }

    public final List<MegaphoneSpeakerOption> component1() {
        return this.outer;
    }

    public final List<MegaphoneSpeakerOption> component2() {
        return this.folded;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAutoExpandFolded() {
        return this.autoExpandFolded;
    }

    public final MegaphoneSpeakerGroups copy(List<MegaphoneSpeakerOption> outer, List<MegaphoneSpeakerOption> folded, boolean autoExpandFolded) {
        Intrinsics.checkNotNullParameter(outer, "outer");
        Intrinsics.checkNotNullParameter(folded, "folded");
        return new MegaphoneSpeakerGroups(outer, folded, autoExpandFolded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MegaphoneSpeakerGroups)) {
            return false;
        }
        MegaphoneSpeakerGroups megaphoneSpeakerGroups = (MegaphoneSpeakerGroups) other;
        return Intrinsics.areEqual(this.outer, megaphoneSpeakerGroups.outer) && Intrinsics.areEqual(this.folded, megaphoneSpeakerGroups.folded) && this.autoExpandFolded == megaphoneSpeakerGroups.autoExpandFolded;
    }

    public int hashCode() {
        return (((this.outer.hashCode() * 31) + this.folded.hashCode()) * 31) + Boolean.hashCode(this.autoExpandFolded);
    }

    public String toString() {
        return "MegaphoneSpeakerGroups(outer=" + this.outer + ", folded=" + this.folded + ", autoExpandFolded=" + this.autoExpandFolded + ")";
    }

    public MegaphoneSpeakerGroups(List<MegaphoneSpeakerOption> list, List<MegaphoneSpeakerOption> list2, boolean z) {
        Intrinsics.checkNotNullParameter(list, "outer");
        Intrinsics.checkNotNullParameter(list2, "folded");
        this.outer = list;
        this.folded = list2;
        this.autoExpandFolded = z;
    }

    public final List<MegaphoneSpeakerOption> fpFetchOuter() {
        return this.outer;
    }

    public final List<MegaphoneSpeakerOption> fpFetchFolded() {
        return this.folded;
    }

    public final boolean fpFetchSmartExpandFolded() {
        return this.autoExpandFolded;
    }
}
