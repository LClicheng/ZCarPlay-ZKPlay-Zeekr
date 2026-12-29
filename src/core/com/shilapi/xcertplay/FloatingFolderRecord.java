package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayFloatingFolderStore.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JC\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/FloatingFolderRecord;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "customName", "items", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "customPosition", "Lcom/shilapi/xcertplay/RememberedFolderPosition;", "autoCreated", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/shilapi/xcertplay/RememberedFolderPosition;Z)V", "getId", "()Ljava/lang/String;", "getCustomName", "getItems", "()Ljava/util/List;", "getCustomPosition", "()Lcom/shilapi/xcertplay/RememberedFolderPosition;", "getAutoCreated", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FloatingFolderRecord {
    private final boolean autoCreated;
    private final java.lang.String customName;
    private final com.shilapi.xcertplay.RememberedFolderPosition customPosition;
    private final java.lang.String id;
    private final java.util.List<java.lang.String> items;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.FloatingFolderRecord copy$default(com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecord, java.lang.String str, java.lang.String str2, java.util.List list, com.shilapi.xcertplay.RememberedFolderPosition rememberedFolderPosition, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = floatingFolderRecord.id;
        }
        if ((i & 2) != 0) {
            str2 = floatingFolderRecord.customName;
        }
        if ((i & 4) != 0) {
            list = floatingFolderRecord.items;
        }
        if ((i & 8) != 0) {
            rememberedFolderPosition = floatingFolderRecord.customPosition;
        }
        if ((i & 16) != 0) {
            z = floatingFolderRecord.autoCreated;
        }
        boolean z2 = z;
        java.util.List list2 = list;
        return floatingFolderRecord.copy(str, str2, list2, rememberedFolderPosition, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getCustomName() {
        return this.customName;
    }

    public final java.util.List<java.lang.String> component3() {
        return this.items;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final com.shilapi.xcertplay.RememberedFolderPosition getCustomPosition() {
        return this.customPosition;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAutoCreated() {
        return this.autoCreated;
    }

    public final com.shilapi.xcertplay.FloatingFolderRecord copy(java.lang.String id, java.lang.String customName, java.util.List<java.lang.String> items, com.shilapi.xcertplay.RememberedFolderPosition customPosition, boolean autoCreated) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(customName, "customName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(items, "items");
        return new com.shilapi.xcertplay.FloatingFolderRecord(id, customName, items, customPosition, autoCreated);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.FloatingFolderRecord)) {
            return false;
        }
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecord = (com.shilapi.xcertplay.FloatingFolderRecord) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.id, floatingFolderRecord.id) && kotlin.jvm.internal.Intrinsics.areEqual(this.customName, floatingFolderRecord.customName) && kotlin.jvm.internal.Intrinsics.areEqual(this.items, floatingFolderRecord.items) && kotlin.jvm.internal.Intrinsics.areEqual(this.customPosition, floatingFolderRecord.customPosition) && this.autoCreated == floatingFolderRecord.autoCreated;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.customName.hashCode()) * 31) + this.items.hashCode()) * 31;
        com.shilapi.xcertplay.RememberedFolderPosition rememberedFolderPosition = this.customPosition;
        return ((iHashCode + (rememberedFolderPosition == null ? 0 : rememberedFolderPosition.hashCode())) * 31) + java.lang.Boolean.hashCode(this.autoCreated);
    }

    public java.lang.String toString() {
        return "FloatingFolderRecord(id=" + this.id + ", customName=" + this.customName + ", items=" + this.items + ", customPosition=" + this.customPosition + ", autoCreated=" + this.autoCreated + ")";
    }

    public FloatingFolderRecord(java.lang.String str, java.lang.String str2, java.util.List<java.lang.String> list, com.shilapi.xcertplay.RememberedFolderPosition rememberedFolderPosition, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "customName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "items");
        this.id = str;
        this.customName = str2;
        this.items = list;
        this.customPosition = rememberedFolderPosition;
        this.autoCreated = z;
    }

    public final java.lang.String getId() {
        return this.id;
    }

    public /* synthetic */ FloatingFolderRecord(java.lang.String str, java.lang.String str2, java.util.List list, com.shilapi.xcertplay.RememberedFolderPosition rememberedFolderPosition, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str2, list, (i & 8) != 0 ? null : rememberedFolderPosition, (i & 16) != 0 ? false : z);
    }

    public final java.lang.String fpFetchCustomTag() {
        return this.customName;
    }

    public final java.util.List<java.lang.String> getItems() {
        return this.items;
    }

    public final com.shilapi.xcertplay.RememberedFolderPosition fpFetchCustomPos() {
        return this.customPosition;
    }

    public final boolean fpFetchSmartCreated() {
        return this.autoCreated;
    }
}
