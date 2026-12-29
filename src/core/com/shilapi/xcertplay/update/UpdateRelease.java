package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateCatalog.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/update/UpdateRelease;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "tagName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "apkName", "apkUrl", "checksumsUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTagName", "()Ljava/lang/String;", "getApkName", "getApkUrl", "getChecksumsUrl", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UpdateRelease {
    private final java.lang.String apkName;
    private final java.lang.String apkUrl;
    private final java.lang.String checksumsUrl;
    private final java.lang.String tagName;

    public static /* synthetic */ com.shilapi.xcertplay.update.UpdateRelease copy$default(com.shilapi.xcertplay.update.UpdateRelease updateRelease, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = updateRelease.tagName;
        }
        if ((i & 2) != 0) {
            str2 = updateRelease.apkName;
        }
        if ((i & 4) != 0) {
            str3 = updateRelease.apkUrl;
        }
        if ((i & 8) != 0) {
            str4 = updateRelease.checksumsUrl;
        }
        return updateRelease.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getTagName() {
        return this.tagName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getApkName() {
        return this.apkName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.String getApkUrl() {
        return this.apkUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final java.lang.String getChecksumsUrl() {
        return this.checksumsUrl;
    }

    public final com.shilapi.xcertplay.update.UpdateRelease copy(java.lang.String tagName, java.lang.String apkName, java.lang.String apkUrl, java.lang.String checksumsUrl) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tagName, "tagName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apkName, "apkName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(checksumsUrl, "checksumsUrl");
        return new com.shilapi.xcertplay.update.UpdateRelease(tagName, apkName, apkUrl, checksumsUrl);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.update.UpdateRelease)) {
            return false;
        }
        com.shilapi.xcertplay.update.UpdateRelease updateRelease = (com.shilapi.xcertplay.update.UpdateRelease) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.tagName, updateRelease.tagName) && kotlin.jvm.internal.Intrinsics.areEqual(this.apkName, updateRelease.apkName) && kotlin.jvm.internal.Intrinsics.areEqual(this.apkUrl, updateRelease.apkUrl) && kotlin.jvm.internal.Intrinsics.areEqual(this.checksumsUrl, updateRelease.checksumsUrl);
    }

    public int hashCode() {
        return (((((this.tagName.hashCode() * 31) + this.apkName.hashCode()) * 31) + this.apkUrl.hashCode()) * 31) + this.checksumsUrl.hashCode();
    }

    public java.lang.String toString() {
        return "UpdateRelease(tagName=" + this.tagName + ", apkName=" + this.apkName + ", apkUrl=" + this.apkUrl + ", checksumsUrl=" + this.checksumsUrl + ")";
    }

    public UpdateRelease(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "tagName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "apkName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "apkUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "checksumsUrl");
        this.tagName = str;
        this.apkName = str2;
        this.apkUrl = str3;
        this.checksumsUrl = str4;
    }

    public final java.lang.String getTagName() {
        return this.tagName;
    }

    public final java.lang.String fpFetchApkTag() {
        return this.apkName;
    }

    public final java.lang.String fpFetchApkUri() {
        return this.apkUrl;
    }

    public final java.lang.String fpFetchChecksumsUri() {
        return this.checksumsUrl;
    }
}
