package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayFloatingFolderCoordinator.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/FolderDropTarget;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "targetView", "Landroid/view/View;", "getTargetView", "()Landroid/view/View;", "targetRect", "Landroid/graphics/RectF;", "getTargetRect", "()Landroid/graphics/RectF;", "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getKey", "()Ljava/lang/String;", "Standalone", "Folder", "Lcom/shilapi/xcertplay/FolderDropTarget$Folder;", "Lcom/shilapi/xcertplay/FolderDropTarget$Standalone;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
abstract class FolderDropTarget {
    public /* synthetic */ FolderDropTarget(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: CarPlayFloatingFolderCoordinator.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/FolderDropTarget$Standalone;", "Lcom/shilapi/xcertplay/FolderDropTarget;", "itemId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "buttonView", "Landroid/view/View;", "rect", "Landroid/graphics/RectF;", "<init>", "(Ljava/lang/String;Landroid/view/View;Landroid/graphics/RectF;)V", "getItemId", "()Ljava/lang/String;", "getButtonView", "()Landroid/view/View;", "getRect", "()Landroid/graphics/RectF;", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Standalone extends com.shilapi.xcertplay.FolderDropTarget {
        private final android.view.View buttonView;
        private final java.lang.String itemId;
        private final android.graphics.RectF rect;

        public static /* synthetic */ com.shilapi.xcertplay.FolderDropTarget.Standalone copy$default(com.shilapi.xcertplay.FolderDropTarget.Standalone standalone, java.lang.String str, android.view.View view, android.graphics.RectF rectF, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = standalone.itemId;
            }
            if ((i & 2) != 0) {
                view = standalone.buttonView;
            }
            if ((i & 4) != 0) {
                rectF = standalone.rect;
            }
            return standalone.copy(str, view, rectF);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getItemId() {
            return this.itemId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final android.view.View getButtonView() {
            return this.buttonView;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final android.graphics.RectF getRect() {
            return this.rect;
        }

        public final com.shilapi.xcertplay.FolderDropTarget.Standalone copy(java.lang.String itemId, android.view.View buttonView, android.graphics.RectF rect) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(itemId, "itemId");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buttonView, "buttonView");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rect, "rect");
            return new com.shilapi.xcertplay.FolderDropTarget.Standalone(itemId, buttonView, rect);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.FolderDropTarget.Standalone)) {
                return false;
            }
            com.shilapi.xcertplay.FolderDropTarget.Standalone standalone = (com.shilapi.xcertplay.FolderDropTarget.Standalone) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.itemId, standalone.itemId) && kotlin.jvm.internal.Intrinsics.areEqual(this.buttonView, standalone.buttonView) && kotlin.jvm.internal.Intrinsics.areEqual(this.rect, standalone.rect);
        }

        public int hashCode() {
            return (((this.itemId.hashCode() * 31) + this.buttonView.hashCode()) * 31) + this.rect.hashCode();
        }

        public java.lang.String toString() {
            return "Standalone(itemId=" + this.itemId + ", buttonView=" + this.buttonView + ", rect=" + this.rect + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Standalone(java.lang.String str, android.view.View view, android.graphics.RectF rectF) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "itemId");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "buttonView");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rectF, "rect");
            this.itemId = str;
            this.buttonView = view;
            this.rect = rectF;
        }

        public final android.view.View fpFetchCtrlWidget() {
            return this.buttonView;
        }

        public final java.lang.String getItemId() {
            return this.itemId;
        }

        public final android.graphics.RectF getRect() {
            return this.rect;
        }
    }

    private FolderDropTarget() {
    }

    /* JADX INFO: compiled from: CarPlayFloatingFolderCoordinator.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/FolderDropTarget$Folder;", "Lcom/shilapi/xcertplay/FolderDropTarget;", "folderId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "folderView", "Landroid/view/View;", "rect", "Landroid/graphics/RectF;", "<init>", "(Ljava/lang/String;Landroid/view/View;Landroid/graphics/RectF;)V", "getFolderId", "()Ljava/lang/String;", "getFolderView", "()Landroid/view/View;", "getRect", "()Landroid/graphics/RectF;", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Folder extends com.shilapi.xcertplay.FolderDropTarget {
        private final java.lang.String folderId;
        private final android.view.View folderView;
        private final android.graphics.RectF rect;

        public static /* synthetic */ com.shilapi.xcertplay.FolderDropTarget.Folder copy$default(com.shilapi.xcertplay.FolderDropTarget.Folder folder, java.lang.String str, android.view.View view, android.graphics.RectF rectF, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = folder.folderId;
            }
            if ((i & 2) != 0) {
                view = folder.folderView;
            }
            if ((i & 4) != 0) {
                rectF = folder.rect;
            }
            return folder.copy(str, view, rectF);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getFolderId() {
            return this.folderId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final android.view.View getFolderView() {
            return this.folderView;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final android.graphics.RectF getRect() {
            return this.rect;
        }

        public final com.shilapi.xcertplay.FolderDropTarget.Folder copy(java.lang.String folderId, android.view.View folderView, android.graphics.RectF rect) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(folderId, "folderId");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(folderView, "folderView");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rect, "rect");
            return new com.shilapi.xcertplay.FolderDropTarget.Folder(folderId, folderView, rect);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.FolderDropTarget.Folder)) {
                return false;
            }
            com.shilapi.xcertplay.FolderDropTarget.Folder folder = (com.shilapi.xcertplay.FolderDropTarget.Folder) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.folderId, folder.folderId) && kotlin.jvm.internal.Intrinsics.areEqual(this.folderView, folder.folderView) && kotlin.jvm.internal.Intrinsics.areEqual(this.rect, folder.rect);
        }

        public int hashCode() {
            return (((this.folderId.hashCode() * 31) + this.folderView.hashCode()) * 31) + this.rect.hashCode();
        }

        public java.lang.String toString() {
            return "Folder(folderId=" + this.folderId + ", folderView=" + this.folderView + ", rect=" + this.rect + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Folder(java.lang.String str, android.view.View view, android.graphics.RectF rectF) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "folderId");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "folderView");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rectF, "rect");
            this.folderId = str;
            this.folderView = view;
            this.rect = rectF;
        }

        public final java.lang.String fpFetchFolderUid() {
            return this.folderId;
        }

        public final android.view.View fpFetchFolderWidget() {
            return this.folderView;
        }

        public final android.graphics.RectF getRect() {
            return this.rect;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final android.view.View getTargetView() throws kotlin.NoWhenBranchMatchedException {
        if (this instanceof com.shilapi.xcertplay.FolderDropTarget.Standalone) {
            return ((com.shilapi.xcertplay.FolderDropTarget.Standalone) this).fpFetchCtrlWidget();
        }
        if (this instanceof com.shilapi.xcertplay.FolderDropTarget.Folder) {
            return ((com.shilapi.xcertplay.FolderDropTarget.Folder) this).fpFetchFolderWidget();
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final android.graphics.RectF getTargetRect() throws kotlin.NoWhenBranchMatchedException {
        if (this instanceof com.shilapi.xcertplay.FolderDropTarget.Standalone) {
            return ((com.shilapi.xcertplay.FolderDropTarget.Standalone) this).getRect();
        }
        if (this instanceof com.shilapi.xcertplay.FolderDropTarget.Folder) {
            return ((com.shilapi.xcertplay.FolderDropTarget.Folder) this).getRect();
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String getKey() throws kotlin.NoWhenBranchMatchedException {
        if (this instanceof com.shilapi.xcertplay.FolderDropTarget.Standalone) {
            return "item:" + ((com.shilapi.xcertplay.FolderDropTarget.Standalone) this).getItemId();
        }
        if (!(this instanceof com.shilapi.xcertplay.FolderDropTarget.Folder)) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return "folder:" + ((com.shilapi.xcertplay.FolderDropTarget.Folder) this).fpFetchFolderUid();
    }
}
