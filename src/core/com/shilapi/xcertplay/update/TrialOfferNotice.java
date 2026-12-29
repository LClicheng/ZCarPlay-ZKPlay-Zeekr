package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateNotices.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001e\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\tJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003JO\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0007HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0010¨\u0006*"}, d2 = {"Lcom/shilapi/xcertplay/update/TrialOfferNotice;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", "nameEn", "minutes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "campaign", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "campaignId", "untilMs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getName", "getNameEn", "getMinutes", "()I", "getCampaign", "()Z", "getCampaignId", "getUntilMs", "()J", "displayName", com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE, "token", "getToken", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TrialOfferNotice {
    private final boolean campaign;
    private final java.lang.String campaignId;
    private final java.lang.String id;
    private final int minutes;
    private final java.lang.String name;
    private final java.lang.String nameEn;
    private final long untilMs;

    public static /* synthetic */ com.shilapi.xcertplay.update.TrialOfferNotice copy$default(com.shilapi.xcertplay.update.TrialOfferNotice trialOfferNotice, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, boolean z, java.lang.String str4, long j, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            str = trialOfferNotice.id;
        }
        if ((i2 & 2) != 0) {
            str2 = trialOfferNotice.name;
        }
        if ((i2 & 4) != 0) {
            str3 = trialOfferNotice.nameEn;
        }
        if ((i2 & 8) != 0) {
            i = trialOfferNotice.minutes;
        }
        if ((i2 & 16) != 0) {
            z = trialOfferNotice.campaign;
        }
        if ((i2 & 32) != 0) {
            str4 = trialOfferNotice.campaignId;
        }
        if ((i2 & 64) != 0) {
            j = trialOfferNotice.untilMs;
        }
        long j2 = j;
        boolean z2 = z;
        java.lang.String str5 = str4;
        return trialOfferNotice.copy(str, str2, str3, i, z2, str5, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.String getNameEn() {
        return this.nameEn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMinutes() {
        return this.minutes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCampaign() {
        return this.campaign;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final java.lang.String getCampaignId() {
        return this.campaignId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getUntilMs() {
        return this.untilMs;
    }

    public final com.shilapi.xcertplay.update.TrialOfferNotice copy(java.lang.String id, java.lang.String name, java.lang.String nameEn, int minutes, boolean campaign, java.lang.String campaignId, long untilMs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nameEn, "nameEn");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        return new com.shilapi.xcertplay.update.TrialOfferNotice(id, name, nameEn, minutes, campaign, campaignId, untilMs);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.update.TrialOfferNotice)) {
            return false;
        }
        com.shilapi.xcertplay.update.TrialOfferNotice trialOfferNotice = (com.shilapi.xcertplay.update.TrialOfferNotice) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.id, trialOfferNotice.id) && kotlin.jvm.internal.Intrinsics.areEqual(this.name, trialOfferNotice.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.nameEn, trialOfferNotice.nameEn) && this.minutes == trialOfferNotice.minutes && this.campaign == trialOfferNotice.campaign && kotlin.jvm.internal.Intrinsics.areEqual(this.campaignId, trialOfferNotice.campaignId) && this.untilMs == trialOfferNotice.untilMs;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.nameEn.hashCode()) * 31) + java.lang.Integer.hashCode(this.minutes)) * 31) + java.lang.Boolean.hashCode(this.campaign)) * 31) + this.campaignId.hashCode()) * 31) + java.lang.Long.hashCode(this.untilMs);
    }

    public java.lang.String toString() {
        return "TrialOfferNotice(id=" + this.id + ", name=" + this.name + ", nameEn=" + this.nameEn + ", minutes=" + this.minutes + ", campaign=" + this.campaign + ", campaignId=" + this.campaignId + ", untilMs=" + this.untilMs + ")";
    }

    public TrialOfferNotice(java.lang.String str, java.lang.String str2, java.lang.String str3, int i, boolean z, java.lang.String str4, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "nameEn");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "campaignId");
        this.id = str;
        this.name = str2;
        this.nameEn = str3;
        this.minutes = i;
        this.campaign = z;
        this.campaignId = str4;
        this.untilMs = j;
    }

    public final java.lang.String getId() {
        return this.id;
    }

    public final java.lang.String getName() {
        return this.name;
    }

    public final java.lang.String getNameEn() {
        return this.nameEn;
    }

    public final int getMinutes() {
        return this.minutes;
    }

    public final boolean fpFetchCampaign() {
        return this.campaign;
    }

    public /* synthetic */ TrialOfferNotice(java.lang.String str, java.lang.String str2, java.lang.String str3, int i, boolean z, java.lang.String str4, long j, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i, z, (i2 & 32) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str4, (i2 & 64) != 0 ? 0L : j);
    }

    public final java.lang.String fpFetchCampaignUid() {
        return this.campaignId;
    }

    public final long fpFetchUntilMs() {
        return this.untilMs;
    }

    public final java.lang.String displayName(boolean zh) {
        if (zh) {
            return this.name;
        }
        java.lang.String str = this.nameEn;
        if (kotlin.text.StringsKt.isBlank(str)) {
            str = this.name;
        }
        return str;
    }

    public final java.lang.String getToken() {
        if (this.campaign) {
            java.lang.String strValueOf = this.campaignId;
            if (kotlin.text.StringsKt.isBlank(strValueOf)) {
                strValueOf = java.lang.String.valueOf(this.untilMs);
            }
            return "camp:" + this.id + ":" + strValueOf;
        }
        return "reg:" + this.id;
    }
}
