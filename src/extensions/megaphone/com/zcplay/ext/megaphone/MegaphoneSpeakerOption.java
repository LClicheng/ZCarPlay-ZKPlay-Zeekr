package com.zcplay.ext.megaphone;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MegaphoneSpeakerSet.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneSpeakerOption;", "", "address", "", "productName", "type", "", "isDefaultOuter", "", "isLikelyOuter", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZZ)V", "getAddress", "()Ljava/lang/String;", "getProductName", "getType", "()I", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final /* data */ class MegaphoneSpeakerOption {
    private final String address;
    private final boolean isDefaultOuter;
    private final boolean isLikelyOuter;
    private final String productName;
    private final int type;

    public static /* synthetic */ MegaphoneSpeakerOption copy$default(MegaphoneSpeakerOption megaphoneSpeakerOption, String str, String str2, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = megaphoneSpeakerOption.address;
        }
        if ((i2 & 2) != 0) {
            str2 = megaphoneSpeakerOption.productName;
        }
        if ((i2 & 4) != 0) {
            i = megaphoneSpeakerOption.type;
        }
        if ((i2 & 8) != 0) {
            z = megaphoneSpeakerOption.isDefaultOuter;
        }
        if ((i2 & 16) != 0) {
            z2 = megaphoneSpeakerOption.isLikelyOuter;
        }
        boolean z3 = z2;
        int i3 = i;
        return megaphoneSpeakerOption.copy(str, str2, i3, z, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsDefaultOuter() {
        return this.isDefaultOuter;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsLikelyOuter() {
        return this.isLikelyOuter;
    }

    public final MegaphoneSpeakerOption copy(String address, String productName, int type, boolean isDefaultOuter, boolean isLikelyOuter) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(productName, "productName");
        return new MegaphoneSpeakerOption(address, productName, type, isDefaultOuter, isLikelyOuter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MegaphoneSpeakerOption)) {
            return false;
        }
        MegaphoneSpeakerOption megaphoneSpeakerOption = (MegaphoneSpeakerOption) other;
        return Intrinsics.areEqual(this.address, megaphoneSpeakerOption.address) && Intrinsics.areEqual(this.productName, megaphoneSpeakerOption.productName) && this.type == megaphoneSpeakerOption.type && this.isDefaultOuter == megaphoneSpeakerOption.isDefaultOuter && this.isLikelyOuter == megaphoneSpeakerOption.isLikelyOuter;
    }

    public int hashCode() {
        return (((((((this.address.hashCode() * 31) + this.productName.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + Boolean.hashCode(this.isDefaultOuter)) * 31) + Boolean.hashCode(this.isLikelyOuter);
    }

    public String toString() {
        return "MegaphoneSpeakerOption(address=" + this.address + ", productName=" + this.productName + ", type=" + this.type + ", isDefaultOuter=" + this.isDefaultOuter + ", isLikelyOuter=" + this.isLikelyOuter + ")";
    }

    public MegaphoneSpeakerOption(String str, String str2, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "address");
        Intrinsics.checkNotNullParameter(str2, "productName");
        this.address = str;
        this.productName = str2;
        this.type = i;
        this.isDefaultOuter = z;
        this.isLikelyOuter = z2;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean fpVerifyBaseOuter() {
        return this.isDefaultOuter;
    }

    public final boolean fpVerifyLikelyOuter() {
        return this.isLikelyOuter;
    }
}
