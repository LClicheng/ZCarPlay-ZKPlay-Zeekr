package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayFloatingFolderStore.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 12\u00020\u0001:\u00011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u000bJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u000bJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0017J\u001e\u0010\u0018\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\rJ$\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0018\u0010 \u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bJ\u0018\u0010!\u001a\u0004\u0018\u00010\b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000bJ\u0018\u0010$\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u0015J\u0018\u0010&\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000bJ\u001a\u0010(\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u001fJ\u0006\u0010*\u001a\u00020+J\u0010\u0010,\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J\b\u0010-\u001a\u00020\u000bH\u0002J\b\u0010.\u001a\u00020+H\u0002J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0017H\u0002J\u000e\u00100\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayFloatingFolderStore;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sp", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "folders", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/FloatingFolderRecord;", "manuallyRemovedItems", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nextSeq", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "allFolders", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "folderById", "folderId", "folderContaining", "itemId", "isItemFoldered", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isManuallyRemoved", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "autoGroupEligibleItems", "eligibleItemIds", "minCount", "createFolder", "targetItemId", "draggedItemId", "initialPosition", "Lcom/shilapi/xcertplay/RememberedFolderPosition;", "addItemToFolder", "mergeFolders", "targetFolderId", "draggedFolderId", "removeItemFromFolder", "manual", "renameFolder", "rawName", "updateFolderPosition", "position", "clearAll", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "detachItemInternal", "allocateFolderId", "persist", "loadManuallyRemovedFromPrefs", "loadFromPrefs", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayFloatingFolderStore {
    public static final int AUTO_FOLDER_MIN_ITEMS = 3;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.CarPlayFloatingFolderStore.Companion INSTANCE = new com.shilapi.xcertplay.CarPlayFloatingFolderStore.Companion(null);
    private static final java.lang.String KEY_FOLDERS_JSON = "folders_v1";
    private static final java.lang.String KEY_MANUALLY_REMOVED_JSON = "manually_removed_v1";
    private static final java.lang.String KEY_NEXT_SEQ = "folder_next_seq";
    private static final int MAX_NAME_LEN = 16;
    private static final java.lang.String PREFS_NAME = "diplay_carplay_folders";
    private java.util.List<com.shilapi.xcertplay.FloatingFolderRecord> folders;
    private final java.util.Set<java.lang.String> manuallyRemovedItems;
    private int nextSeq;
    private final android.content.SharedPreferences sp;

    public CarPlayFloatingFolderStore(android.content.SharedPreferences sharedPreferences) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sharedPreferences, "sp");
        this.sp = sharedPreferences;
        this.folders = kotlin.collections.CollectionsKt.toMutableList(fpPullFromPrefs());
        this.manuallyRemovedItems = kotlin.collections.CollectionsKt.toMutableSet(fpPullManuallyRemovedFromPrefs());
        this.nextSeq = kotlin.ranges.RangesKt.coerceAtLeast(sharedPreferences.getInt(KEY_NEXT_SEQ, 1), 1);
    }

    /* JADX INFO: compiled from: CarPlayFloatingFolderStore.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayFloatingFolderStore$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PREFS_NAME", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "KEY_FOLDERS_JSON", "KEY_MANUALLY_REMOVED_JSON", "KEY_NEXT_SEQ", "MAX_NAME_LEN", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "AUTO_FOLDER_MIN_ITEMS", "open", "Lcom/shilapi/xcertplay/CarPlayFloatingFolderStore;", "context", "Landroid/content/Context;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.CarPlayFloatingFolderStore open(android.content.Context context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            android.content.SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(com.shilapi.xcertplay.CarPlayFloatingFolderStore.PREFS_NAME, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return new com.shilapi.xcertplay.CarPlayFloatingFolderStore(sharedPreferences);
        }
    }

    public final java.util.List<com.shilapi.xcertplay.FloatingFolderRecord> fpEveryFolders() {
        return kotlin.collections.CollectionsKt.toList(this.folders);
    }

    public final com.shilapi.xcertplay.FloatingFolderRecord fpFolderByUid(java.lang.String str) {
        java.lang.Object next;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "folderId");
        java.util.Iterator<T> it = this.folders.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.FloatingFolderRecord) next).getId(), str)) {
                return (com.shilapi.xcertplay.FloatingFolderRecord) next;
            }
        }
        next = null;
        return (com.shilapi.xcertplay.FloatingFolderRecord) next;
    }

    public final com.shilapi.xcertplay.FloatingFolderRecord fpOpFolderContaining(java.lang.String str) {
        java.lang.Object next;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "itemId");
        java.util.Iterator<T> it = this.folders.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((com.shilapi.xcertplay.FloatingFolderRecord) next).getItems().contains(str)) {
                return (com.shilapi.xcertplay.FloatingFolderRecord) next;
            }
        }
        next = null;
        return (com.shilapi.xcertplay.FloatingFolderRecord) next;
    }

    public final boolean fpVerifyEntryFoldered(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "itemId");
        java.util.List<com.shilapi.xcertplay.FloatingFolderRecord> list = this.folders;
        if ((list instanceof java.util.Collection) && list.isEmpty()) {
            return false;
        }
        java.util.Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((com.shilapi.xcertplay.FloatingFolderRecord) it.next()).getItems().contains(str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean fpVerifyManuallyRemoved(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "itemId");
        return this.manuallyRemovedItems.contains(str);
    }

    public final java.util.Set<java.lang.String> fpManuallyRemovedEntries() {
        return kotlin.collections.CollectionsKt.toSet(this.manuallyRemovedItems);
    }

    public static /* synthetic */ boolean autoGroupEligibleItems$default(com.shilapi.xcertplay.CarPlayFloatingFolderStore carPlayFloatingFolderStore, java.util.List list, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 3;
        }
        return carPlayFloatingFolderStore.fpSmartGroupEligibleEntries(list, i);
    }

    public final boolean fpSmartGroupEligibleEntries(java.util.List<java.lang.String> list, int i) throws org.json.JSONException {
        int i2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "eligibleItemIds");
        java.util.List list2 = kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.distinct(kotlin.sequences.SequencesKt.filter(kotlin.sequences.SequencesKt.map(kotlin.collections.CollectionsKt.asSequence(list), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderStore$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.CarPlayFloatingFolderStore.autoGroupEligibleItems$lambda$3((java.lang.String) obj);
            }
        }), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderStore$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.CarPlayFloatingFolderStore.autoGroupEligibleItems$lambda$4((java.lang.String) obj));
            }
        })));
        if (list2.size() < i) {
            return false;
        }
        java.util.List list3 = list2;
        java.util.HashSet hashSet = kotlin.collections.CollectionsKt.toHashSet(list3);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : list3) {
            java.lang.String str = (java.lang.String) obj;
            if (!fpVerifyEntryFoldered(str) && !this.manuallyRemovedItems.contains(str)) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return false;
        }
        java.util.Iterator<com.shilapi.xcertplay.FloatingFolderRecord> it = this.folders.iterator();
        int i3 = 0;
        loop1: while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            com.shilapi.xcertplay.FloatingFolderRecord next = it.next();
            if (next.fpFetchSmartCreated()) {
                java.util.List<java.lang.String> items = next.getItems();
                if (!(items instanceof java.util.Collection) || !items.isEmpty()) {
                    java.util.Iterator<T> it2 = items.iterator();
                    while (it2.hasNext()) {
                        if (hashSet.contains((java.lang.String) it2.next())) {
                            break loop1;
                        }
                    }
                }
            }
            i3++;
        }
        if (i3 >= 0) {
            com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecord = this.folders.get(i3);
            java.util.List<java.lang.String> items2 = floatingFolderRecord.getItems();
            if ((items2 instanceof java.util.Collection) && items2.isEmpty()) {
                i2 = 0;
            } else {
                java.util.Iterator<T> it3 = items2.iterator();
                i2 = 0;
                while (it3.hasNext()) {
                    if (hashSet.contains((java.lang.String) it3.next()) && (i2 = i2 + 1) < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (i2 + arrayList2.size() < i) {
                return false;
            }
            java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet(floatingFolderRecord.getItems());
            linkedHashSet.addAll(arrayList2);
            this.folders.set(i3, com.shilapi.xcertplay.FloatingFolderRecord.copy$default(floatingFolderRecord, null, null, kotlin.collections.CollectionsKt.toList(linkedHashSet), null, false, 27, null));
            persist();
            return true;
        }
        if (arrayList2.size() < i) {
            return false;
        }
        this.folders.add(new com.shilapi.xcertplay.FloatingFolderRecord(fpAllocateFolderUid(), com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, arrayList2, null, true));
        persist();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String autoGroupEligibleItems$lambda$3(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.text.StringsKt.trim(str).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean autoGroupEligibleItems$lambda$4(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return str.length() > 0;
    }

    public static /* synthetic */ com.shilapi.xcertplay.FloatingFolderRecord createFolder$default(com.shilapi.xcertplay.CarPlayFloatingFolderStore carPlayFloatingFolderStore, java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.RememberedFolderPosition rememberedFolderPosition, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            rememberedFolderPosition = null;
        }
        return carPlayFloatingFolderStore.fpSpawnFolder(str, str2, rememberedFolderPosition);
    }

    public final com.shilapi.xcertplay.FloatingFolderRecord fpSpawnFolder(java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.RememberedFolderPosition rememberedFolderPosition) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "targetItemId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "draggedItemId");
        if (kotlin.text.StringsKt.isBlank(str) || kotlin.text.StringsKt.isBlank(str2) || kotlin.jvm.internal.Intrinsics.areEqual(str, str2)) {
            return null;
        }
        this.manuallyRemovedItems.remove(str);
        this.manuallyRemovedItems.remove(str2);
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordFpOpFolderContaining = fpOpFolderContaining(str);
        if (floatingFolderRecordFpOpFolderContaining != null) {
            return fpAppendEntryToFolder(floatingFolderRecordFpOpFolderContaining.getId(), str2);
        }
        fpUnmountEntryInner(str2);
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecord = new com.shilapi.xcertplay.FloatingFolderRecord(fpAllocateFolderUid(), com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{str, str2}), rememberedFolderPosition, false);
        this.folders.add(floatingFolderRecord);
        persist();
        return floatingFolderRecord;
    }

    public final com.shilapi.xcertplay.FloatingFolderRecord fpAppendEntryToFolder(java.lang.String str, java.lang.String str2) throws org.json.JSONException {
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordFpFolderByUid;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "folderId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "itemId");
        if (kotlin.text.StringsKt.isBlank(str2) || (floatingFolderRecordFpFolderByUid = fpFolderByUid(str)) == null) {
            return null;
        }
        this.manuallyRemovedItems.remove(str2);
        if (floatingFolderRecordFpFolderByUid.getItems().contains(str2)) {
            persist();
            return floatingFolderRecordFpFolderByUid;
        }
        fpUnmountEntryInner(str2);
        java.util.Iterator<com.shilapi.xcertplay.FloatingFolderRecord> it = this.folders.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(it.next().getId(), str)) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return null;
        }
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordCopy$default = com.shilapi.xcertplay.FloatingFolderRecord.copy$default(this.folders.get(i), null, null, kotlin.collections.CollectionsKt.plus(this.folders.get(i).getItems(), str2), null, false, 27, null);
        this.folders.set(i, floatingFolderRecordCopy$default);
        persist();
        return floatingFolderRecordCopy$default;
    }

    public final com.shilapi.xcertplay.FloatingFolderRecord fpCombineFolders(java.lang.String str, final java.lang.String str2) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "targetFolderId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "draggedFolderId");
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, str2)) {
            return fpFolderByUid(str);
        }
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordFpFolderByUid = fpFolderByUid(str2);
        if (floatingFolderRecordFpFolderByUid == null) {
            return null;
        }
        java.util.Iterator<com.shilapi.xcertplay.FloatingFolderRecord> it = this.folders.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(it.next().getId(), str)) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return null;
        }
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet(this.folders.get(i).getItems());
        linkedHashSet.addAll(floatingFolderRecordFpFolderByUid.getItems());
        this.manuallyRemovedItems.removeAll(linkedHashSet);
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordCopy$default = com.shilapi.xcertplay.FloatingFolderRecord.copy$default(this.folders.get(i), null, null, kotlin.collections.CollectionsKt.toList(linkedHashSet), null, false, 27, null);
        this.folders.set(i, floatingFolderRecordCopy$default);
        kotlin.collections.CollectionsKt.removeAll(this.folders, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderStore$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.CarPlayFloatingFolderStore.mergeFolders$lambda$11(str2, (com.shilapi.xcertplay.FloatingFolderRecord) obj));
            }
        });
        persist();
        return floatingFolderRecordCopy$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean mergeFolders$lambda$11(java.lang.String str, com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecord) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(floatingFolderRecord, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.jvm.internal.Intrinsics.areEqual(floatingFolderRecord.getId(), str);
    }

    public static /* synthetic */ boolean removeItemFromFolder$default(com.shilapi.xcertplay.CarPlayFloatingFolderStore carPlayFloatingFolderStore, java.lang.String str, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return carPlayFloatingFolderStore.fpDropEntryFromFolder(str, z);
    }

    public final boolean fpDropEntryFromFolder(java.lang.String str, boolean z) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "itemId");
        boolean zFpUnmountEntryInner = fpUnmountEntryInner(str);
        if (zFpUnmountEntryInner) {
            if (z && !kotlin.text.StringsKt.isBlank(str)) {
                this.manuallyRemovedItems.add(str);
            }
            persist();
        }
        return zFpUnmountEntryInner;
    }

    public final com.shilapi.xcertplay.FloatingFolderRecord fpOpRenameFolder(java.lang.String str, java.lang.String str2) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "folderId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "rawName");
        java.util.Iterator<com.shilapi.xcertplay.FloatingFolderRecord> it = this.folders.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(it.next().getId(), str)) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return null;
        }
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordCopy$default = com.shilapi.xcertplay.FloatingFolderRecord.copy$default(this.folders.get(i), null, kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(str2).toString(), 16), null, null, false, 29, null);
        this.folders.set(i, floatingFolderRecordCopy$default);
        persist();
        return floatingFolderRecordCopy$default;
    }

    public final com.shilapi.xcertplay.FloatingFolderRecord fpPatchFolderPos(java.lang.String str, com.shilapi.xcertplay.RememberedFolderPosition rememberedFolderPosition) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "folderId");
        java.util.Iterator<com.shilapi.xcertplay.FloatingFolderRecord> it = this.folders.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(it.next().getId(), str)) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return null;
        }
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordCopy$default = com.shilapi.xcertplay.FloatingFolderRecord.copy$default(this.folders.get(i), null, null, null, rememberedFolderPosition, false, 23, null);
        this.folders.set(i, floatingFolderRecordCopy$default);
        persist();
        return floatingFolderRecordCopy$default;
    }

    public final void clearAll() throws org.json.JSONException {
        this.folders.clear();
        this.manuallyRemovedItems.clear();
        persist();
    }

    private final boolean fpUnmountEntryInner(java.lang.String str) {
        java.util.Iterator<com.shilapi.xcertplay.FloatingFolderRecord> it = this.folders.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().getItems().contains(str)) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return false;
        }
        java.util.List<java.lang.String> items = this.folders.get(i).getItems();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : items) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual((java.lang.String) obj, str)) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        if (arrayList2.size() < 2) {
            this.folders.remove(i);
            return true;
        }
        java.util.List<com.shilapi.xcertplay.FloatingFolderRecord> list = this.folders;
        list.set(i, com.shilapi.xcertplay.FloatingFolderRecord.copy$default(list.get(i), null, null, arrayList2, null, false, 27, null));
        return true;
    }

    private final java.lang.String fpAllocateFolderUid() {
        while (true) {
            int i = this.nextSeq;
            this.nextSeq = i + 1;
            java.lang.String str = "folder_" + i;
            java.util.List<com.shilapi.xcertplay.FloatingFolderRecord> list = this.folders;
            if ((list instanceof java.util.Collection) && list.isEmpty()) {
                return str;
            }
            java.util.Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.FloatingFolderRecord) it.next()).getId(), str)) {
                }
            }
            return str;
        }
    }

    private final void persist() throws org.json.JSONException {
        org.json.JSONArray jSONArray = new org.json.JSONArray();
        for (com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecord : this.folders) {
            if (floatingFolderRecord.getItems().size() >= 2) {
                org.json.JSONObject jSONObjectPut = new org.json.JSONObject().put("id", floatingFolderRecord.getId()).put("name", floatingFolderRecord.fpFetchCustomTag()).put("items", new org.json.JSONArray((java.util.Collection) floatingFolderRecord.getItems())).put(com.shilapi.xcertplay.ClusterNavigation.AUTO, floatingFolderRecord.fpFetchSmartCreated());
                com.shilapi.xcertplay.RememberedFolderPosition rememberedFolderPositionFpFetchCustomPos = floatingFolderRecord.fpFetchCustomPos();
                if (rememberedFolderPositionFpFetchCustomPos != null) {
                    jSONObjectPut.put("pos", new org.json.JSONObject().put("l", rememberedFolderPositionFpFetchCustomPos.getLeftPx()).put("t", rememberedFolderPositionFpFetchCustomPos.getTopPx()).put("vw", rememberedFolderPositionFpFetchCustomPos.getViewWidthPx()).put("vh", rememberedFolderPositionFpFetchCustomPos.getViewHeightPx()).put("rd", rememberedFolderPositionFpFetchCustomPos.getRightDistPx()).put("bd", rememberedFolderPositionFpFetchCustomPos.getBottomDistPx()).put("nx", rememberedFolderPositionFpFetchCustomPos.getNormX()).put("ny", rememberedFolderPositionFpFetchCustomPos.getNormY()));
                }
                jSONArray.put(jSONObjectPut);
            }
        }
        org.json.JSONArray jSONArray2 = new org.json.JSONArray();
        java.util.Iterator it = kotlin.collections.CollectionsKt.sorted(this.manuallyRemovedItems).iterator();
        while (it.hasNext()) {
            jSONArray2.put((java.lang.String) it.next());
        }
        this.sp.edit().putString(KEY_FOLDERS_JSON, jSONArray.toString()).putString(KEY_MANUALLY_REMOVED_JSON, jSONArray2.toString()).putInt(KEY_NEXT_SEQ, this.nextSeq).apply();
    }

    private final java.util.Set<java.lang.String> fpPullManuallyRemovedFromPrefs() {
        java.lang.Object obj;
        java.lang.String string = this.sp.getString(KEY_MANUALLY_REMOVED_JSON, null);
        java.lang.String string2 = string != null ? kotlin.text.StringsKt.trim(string).toString() : null;
        if (string2 == null) {
            string2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        if (string2.length() == 0) {
            return kotlin.collections.SetsKt.emptySet();
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayFloatingFolderStore carPlayFloatingFolderStore = this;
            org.json.JSONArray jSONArray = new org.json.JSONArray(string2);
            java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet(jSONArray.length());
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                java.lang.String strOptString = jSONArray.optString(i, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                java.lang.String string3 = kotlin.text.StringsKt.trim(strOptString).toString();
                if (string3.length() > 0) {
                    linkedHashSet.add(string3);
                }
            }
            obj = kotlin.Result.constructor-impl(linkedHashSet);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.util.Set setEmptySet = kotlin.collections.SetsKt.emptySet();
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = setEmptySet;
        }
        return (java.util.Set) obj;
    }

    private final java.util.List<com.shilapi.xcertplay.FloatingFolderRecord> fpPullFromPrefs() {
        java.lang.Object obj;
        org.json.JSONArray jSONArrayOptJSONArray;
        java.lang.String string = this.sp.getString(KEY_FOLDERS_JSON, null);
        java.lang.String string2 = string != null ? kotlin.text.StringsKt.trim(string).toString() : null;
        if (string2 == null) {
            string2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        if (string2.length() == 0) {
            return kotlin.collections.CollectionsKt.emptyList();
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayFloatingFolderStore carPlayFloatingFolderStore = this;
            org.json.JSONArray jSONArray = new org.json.JSONArray(string2);
            java.util.HashSet hashSet = new java.util.HashSet();
            java.util.HashSet hashSet2 = new java.util.HashSet();
            java.util.ArrayList arrayList = new java.util.ArrayList(jSONArray.length());
            int length = jSONArray.length();
            int i = 0;
            while (i < length) {
                org.json.JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject == null) {
                    jSONArray = jSONArray;
                    hashSet2 = hashSet2;
                    arrayList = arrayList;
                    length = length;
                } else {
                    java.lang.String strOptString = jSONObjectOptJSONObject.optString("id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    java.lang.String string3 = kotlin.text.StringsKt.trim(strOptString).toString();
                    if (string3.length() != 0 && hashSet2.add(string3) && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("items")) != null) {
                        java.util.ArrayList arrayList2 = new java.util.ArrayList(jSONArrayOptJSONArray.length());
                        int length2 = jSONArrayOptJSONArray.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            java.lang.String strOptString2 = jSONArrayOptJSONArray.optString(i2, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            java.lang.String string4 = kotlin.text.StringsKt.trim(strOptString2).toString();
                            if (string4.length() > 0 && hashSet.add(string4)) {
                                arrayList2.add(string4);
                            }
                        }
                        if (arrayList2.size() >= 2) {
                            org.json.JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("pos");
                            com.shilapi.xcertplay.RememberedFolderPosition rememberedFolderPosition = jSONObjectOptJSONObject2 != null ? new com.shilapi.xcertplay.RememberedFolderPosition(jSONObjectOptJSONObject2.optInt("l", 0), jSONObjectOptJSONObject2.optInt("t", 0), jSONObjectOptJSONObject2.optInt("vw", 0), jSONObjectOptJSONObject2.optInt("vh", 0), jSONObjectOptJSONObject2.optInt("rd", 0), jSONObjectOptJSONObject2.optInt("bd", 0), (float) jSONObjectOptJSONObject2.optDouble("nx", 0.0d), (float) jSONObjectOptJSONObject2.optDouble("ny", 0.0d)) : null;
                            java.lang.String strOptString3 = jSONObjectOptJSONObject.optString("name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                            arrayList.add(new com.shilapi.xcertplay.FloatingFolderRecord(string3, kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString3).toString(), 16), arrayList2, rememberedFolderPosition, jSONObjectOptJSONObject.optBoolean(com.shilapi.xcertplay.ClusterNavigation.AUTO, false)));
                        }
                    }
                    jSONArray = jSONArray;
                    hashSet2 = hashSet2;
                    arrayList = arrayList;
                    length = length;
                }
                i++;
                jSONArray = jSONArray;
                hashSet2 = hashSet2;
                arrayList = arrayList;
                length = length;
            }
            obj = kotlin.Result.constructor-impl(arrayList);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.util.List listEmptyList = kotlin.collections.CollectionsKt.emptyList();
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (java.util.List) obj;
    }
}
