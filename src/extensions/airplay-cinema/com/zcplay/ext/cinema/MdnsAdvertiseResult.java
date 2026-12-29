package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaMdnsAdvertiser.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/zcplay/ext/cinema/MdnsAdvertiseResult;", "", "active", "", "primaryIpv4", "", "summary", "modeTag", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActive", "()Z", "getPrimaryIpv4", "()Ljava/lang/String;", "getSummary", "getModeTag", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MdnsAdvertiseResult {
    private final boolean active;
    private final String modeTag;
    private final String primaryIpv4;
    private final String summary;

    public static /* synthetic */ MdnsAdvertiseResult copy$default(MdnsAdvertiseResult mdnsAdvertiseResult, boolean z, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = mdnsAdvertiseResult.active;
        }
        if ((i & 2) != 0) {
            str = mdnsAdvertiseResult.primaryIpv4;
        }
        if ((i & 4) != 0) {
            str2 = mdnsAdvertiseResult.summary;
        }
        if ((i & 8) != 0) {
            str3 = mdnsAdvertiseResult.modeTag;
        }
        return mdnsAdvertiseResult.copy(z, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrimaryIpv4() {
        return this.primaryIpv4;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getModeTag() {
        return this.modeTag;
    }

    public final MdnsAdvertiseResult copy(boolean active, String primaryIpv4, String summary, String modeTag) {
        Intrinsics.checkNotNullParameter(primaryIpv4, "primaryIpv4");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(modeTag, "modeTag");
        return new MdnsAdvertiseResult(active, primaryIpv4, summary, modeTag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MdnsAdvertiseResult)) {
            return false;
        }
        MdnsAdvertiseResult mdnsAdvertiseResult = (MdnsAdvertiseResult) other;
        return this.active == mdnsAdvertiseResult.active && Intrinsics.areEqual(this.primaryIpv4, mdnsAdvertiseResult.primaryIpv4) && Intrinsics.areEqual(this.summary, mdnsAdvertiseResult.summary) && Intrinsics.areEqual(this.modeTag, mdnsAdvertiseResult.modeTag);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.active) * 31) + this.primaryIpv4.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.modeTag.hashCode();
    }

    public String toString() {
        return "MdnsAdvertiseResult(active=" + this.active + ", primaryIpv4=" + this.primaryIpv4 + ", summary=" + this.summary + ", modeTag=" + this.modeTag + ")";
    }

    public MdnsAdvertiseResult(boolean z, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "primaryIpv4");
        Intrinsics.checkNotNullParameter(str2, "summary");
        Intrinsics.checkNotNullParameter(str3, "modeTag");
        this.active = z;
        this.primaryIpv4 = str;
        this.summary = str2;
        this.modeTag = str3;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final String fpFetchMainIpv4() {
        return this.primaryIpv4;
    }

    public final String getSummary() {
        return this.summary;
    }

    public /* synthetic */ MdnsAdvertiseResult(boolean z, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, str2, (i & 8) != 0 ? "" : str3);
    }

    public final String fpFetchProfileTag() {
        return this.modeTag;
    }
}
