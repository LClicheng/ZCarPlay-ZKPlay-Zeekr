package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayFloatingFolderCoordinator.kt */
@kotlin.Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000 µ\u00012\u00020\u0001:\u0002µ\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0002J4\u0010L\u001a\u0004\u0018\u00010\u00172\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u00012\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00120\u00072\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007J\u0006\u0010R\u001a\u00020\bJ\u0006\u0010S\u001a\u00020\bJ\u0006\u0010T\u001a\u00020&J\u0006\u0010U\u001a\u00020\bJN\u0010V\u001a\u00020\b2\u0006\u0010W\u001a\u00020\u00122\u0006\u0010X\u001a\u00020\u00122\u0006\u0010Y\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020&2\u0006\u0010[\u001a\u00020\u00122\u0006\u0010\\\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u00122\u0006\u0010^\u001a\u00020&2\u0006\u0010_\u001a\u00020&J\u0010\u0010`\u001a\u00020&2\b\u0010a\u001a\u0004\u0018\u00010\u0017J\u0018\u0010b\u001a\u00020\u00122\b\u0010a\u001a\u0004\u0018\u00010\u00172\u0006\u0010c\u001a\u00020\u0012J\u0006\u0010d\u001a\u00020\bJ\b\u0010e\u001a\u00020\bH\u0002J\u0016\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00180g2\u0006\u0010h\u001a\u00020iH\u0002J)\u0010j\u001a\u00020&2\u0006\u0010k\u001a\u00020l2\u0012\u0010m\u001a\u000e\u0012\u0004\u0012\u00020l\u0012\u0004\u0012\u00020&0nH\u0000¢\u0006\u0002\boJ\u0015\u0010p\u001a\u00020\b2\u0006\u0010q\u001a\u00020rH\u0000¢\u0006\u0002\bsJ4\u0010t\u001a\u00020\b2\u0006\u0010u\u001a\u00020\u00102\u0006\u0010v\u001a\u00020\u00102\b\u0010w\u001a\u0004\u0018\u00010\u00172\b\u0010x\u001a\u0004\u0018\u00010\u00172\u0006\u0010y\u001a\u00020&H\u0002J\b\u0010z\u001a\u00020\bH\u0002J\u001a\u0010{\u001a\u0004\u0018\u00010\u00182\u0006\u0010|\u001a\u00020\u00102\u0006\u0010}\u001a\u00020\u0010H\u0002J/\u0010~\u001a\u0004\u0018\u00010=2\u0006\u0010\u007f\u001a\u00020\u00102\u0007\u0010\u0080\u0001\u001a\u00020\u00102\b\u0010w\u001a\u0004\u0018\u00010\u00172\b\u0010x\u001a\u0004\u0018\u00010\u0017H\u0002J\u001a\u0010\u0081\u0001\u001a\u00020\b2\u0007\u0010\u0082\u0001\u001a\u00020\u00182\u0006\u0010O\u001a\u00020=H\u0002J\u001a\u0010\u0083\u0001\u001a\u00020\b2\u0007\u0010\u0084\u0001\u001a\u00020\u00172\u0006\u0010O\u001a\u00020=H\u0002J\u0012\u0010\u0085\u0001\u001a\u00020\u001b2\u0007\u0010\u0086\u0001\u001a\u00020\u0017H\u0002J\u0012\u0010\u0087\u0001\u001a\u00020\b2\u0007\u0010\u0086\u0001\u001a\u00020\u0017H\u0002J\t\u0010\u0088\u0001\u001a\u00020\bH\u0002J\u0012\u0010\u0089\u0001\u001a\u00020\b2\u0007\u0010\u008a\u0001\u001a\u00020\u0018H\u0002J-\u0010\u008b\u0001\u001a\u00020\b2\u0007\u0010\u0086\u0001\u001a\u00020\u00172\u0007\u0010\u008a\u0001\u001a\u00020\u00182\u0007\u0010\u008c\u0001\u001a\u00020\u00102\u0007\u0010\u008d\u0001\u001a\u00020\u0010H\u0002J\u001b\u0010\u008e\u0001\u001a\u00020\b2\u0007\u0010\u008c\u0001\u001a\u00020\u00102\u0007\u0010\u008d\u0001\u001a\u00020\u0010H\u0002J$\u0010\u008f\u0001\u001a\u00020\b2\u0007\u0010\u008c\u0001\u001a\u00020\u00102\u0007\u0010\u008d\u0001\u001a\u00020\u00102\u0007\u0010\u0090\u0001\u001a\u00020&H\u0002J\t\u0010\u0091\u0001\u001a\u00020\bH\u0002J\u0012\u0010\u0095\u0001\u001a\u00020\b2\u0007\u0010\u0086\u0001\u001a\u00020\u0017H\u0002J\u0012\u0010\u0096\u0001\u001a\u00020\b2\u0007\u0010\u0086\u0001\u001a\u00020\u0017H\u0002J/\u0010\u0097\u0001\u001a\u00030\u0098\u00012\b\u0010\u0099\u0001\u001a\u00030\u009a\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u00172\u0007\u0010\u009c\u0001\u001a\u00020&2\u0007\u0010\u009d\u0001\u001a\u00020&H\u0002J\u0012\u0010\u009e\u0001\u001a\u00020\b2\u0007\u0010\u0086\u0001\u001a\u00020\u0017H\u0002J\t\u0010\u009f\u0001\u001a\u00020\u0012H\u0002J\u001e\u0010 \u0001\u001a\u00020\u00122\r\u0010¡\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180gH\u0000¢\u0006\u0003\b¢\u0001J\u0016\u0010£\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120¤\u0001H\u0002J9\u0010¥\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120¤\u00012\u0006\u0010h\u001a\u00020i2\u0007\u0010¦\u0001\u001a\u00020\u00122\u0007\u0010§\u0001\u001a\u00020\u00122\u0007\u0010¨\u0001\u001a\u00020\u0012H\u0002J\u0012\u0010©\u0001\u001a\u00020I2\u0007\u0010ª\u0001\u001a\u00020NH\u0002J(\u0010«\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100¤\u00012\u0007\u0010\u008c\u0001\u001a\u00020\u00102\u0007\u0010\u008d\u0001\u001a\u00020\u0010H\u0002J#\u0010¬\u0001\u001a\u00020&2\u0007\u0010ª\u0001\u001a\u00020N2\u0006\u0010\u007f\u001a\u00020\u00102\u0007\u0010\u0080\u0001\u001a\u00020\u0010H\u0002J6\u0010\u00ad\u0001\u001a\u00020\b2\u0007\u0010ª\u0001\u001a\u00020N2\u0007\u0010®\u0001\u001a\u00020\u00122\u0007\u0010¯\u0001\u001a\u00020\u00122\u0007\u0010°\u0001\u001a\u00020\u00122\u0007\u0010±\u0001\u001a\u00020\u0012H\u0002J\u0012\u0010²\u0001\u001a\u00020\b2\u0007\u0010³\u0001\u001a\u00020NH\u0002J\t\u0010´\u0001\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001b0\u0016j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001b`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00120\u001dj\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0012`\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00170 j\b\u0012\u0004\u0012\u00020\u0017`!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0092\u0001\u001a\u0004\u0018\u0001018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001¨\u0006¶\u0001"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayFloatingFolderCoordinator;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "activity", "Landroid/app/Activity;", "container", "Lcom/shilapi/xcertplay/CarPlayPluginFolderContainer;", "requestHostRelayout", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/app/Activity;Lcom/shilapi/xcertplay/CarPlayPluginFolderContainer;Lkotlin/jvm/functions/Function0;)V", "store", "Lcom/shilapi/xcertplay/CarPlayFloatingFolderStore;", "uiHandler", "Landroid/os/Handler;", "density", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "dp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "v", "dpF", "entries", "Ljava/util/LinkedHashMap;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/FloatingPluginItemEntry;", "Lkotlin/collections/LinkedHashMap;", "folderButtons", "Lcom/shilapi/xcertplay/FloatingFolderButtonView;", "assignedDockOffsets", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "previouslyFolderedItems", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "viewportW", "viewportH", "dockEdge", "rightHandDrive", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "dockEdgeInsetPx", "dockButtonSizePx", "dockStackGapPx", "nightMode", "sessionVisible", "destroyed", "openFolderId", "openPopupBackdrop", "Landroid/widget/FrameLayout;", "openPopupCard", "Lcom/shilapi/xcertplay/FloatingFolderPopupCardView;", "dragOutGhost", "Lcom/shilapi/xcertplay/FloatingDragGhostView;", "dragOutItemId", "dragOutSourceFolderId", "trackedDragEntry", "trackedDownLeftPx", "trackedDownTopPx", "trackedDownX", "trackedDownY", "trackedConfirmedDrag", "activeHoverTarget", "Lcom/shilapi/xcertplay/FolderDropTarget;", "hoverStartedUptimeMs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hoverMergeReady", "hoverLabelText", "haloFillPaint", "Landroid/graphics/Paint;", "haloStrokePaint", "hintBgPaint", "hintStrokePaint", "hintTextPaint", "hintRect", "Landroid/graphics/RectF;", "preDrawListener", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "registerPluginOverlay", "overlayView", "Landroid/view/View;", "target", "floatingWidthCb", "floatingHeightCb", "clearPluginOverlays", "onDestroy", "onBackPressed", "invalidateFolderThumbnails", "prepareLayoutPass", "viewWidth", "viewHeight", "edgeGravity", "rhd", "edgeInsetPx", "buttonSizePx", "stackGapPx", "darkMode", "visible", "isItemActivelyFoldered", "itemId", "claimDockSlotIfAnchor", "cursorOffsetPx", "commitLayoutPass", "enforceFolderMemberSuppression", "activeMembersOf", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "folder", "Lcom/shilapi/xcertplay/FloatingFolderRecord;", "handleContainerDispatchTouch", "ev", "Landroid/view/MotionEvent;", "superDispatch", "Lkotlin/Function1;", "handleContainerDispatchTouch$common", "drawOverlayDecorations", "canvas", "Landroid/graphics/Canvas;", "drawOverlayDecorations$common", "updateMergeHoverForDrag", "dragCenterX", "dragCenterY", "excludeItemId", "excludeFolderId", "draggingFolder", "clearHoverTarget", "findStandaloneEntryAt", "x", "y", "findBestDropTarget", "cx", "cy", "commitStandaloneMerge", "dragged", "commitFolderDropMerge", "draggedFolderId", "createFolderButtonView", "folderId", "openFolderPopup", "closeOpenFolder", "handleFolderItemClick", "entry", "startDragOutFromFolder", "rawX", "rawY", "moveDragOutFromFolder", "finishDragOutFromFolder", "commit", "clearDragOutGhost", "activePopupCardForTest", "getActivePopupCardForTest$common", "()Lcom/shilapi/xcertplay/FloatingFolderPopupCardView;", "showRenameFolderDialog", "refreshOpenPopupTitle", "makeDialogPill", "Landroid/widget/TextView;", "ui", "Lcom/shilapi/xcertplay/FolderUiScaler;", "label", "primary", "night", "positionOpenPopupCard", "resolvedFolderButtonSizePx", "resolvedMemberButtonSizePx", "members", "resolvedMemberButtonSizePx$common", "liveViewportSizePx", "Lkotlin/Pair;", "computeFolderButtonTopLeft", "liveW", "liveH", "btnSize", "buttonRectInContainer", "view", "rawToContainerCoords", "isPointInsideViewInContainer", "applyAbsoluteViewRect", "w", "h", "leftPx", "topPx", "demoteFolderButtonToBaseLayer", "btn", "removeAllFolderButtonViews", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayFloatingFolderCoordinator {
    private static final com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.Companion Companion = new com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.Companion(null);

    @java.lang.Deprecated
    public static final long LONG_PRESS_DRAG_MS = 350;

    @java.lang.Deprecated
    public static final long MERGE_DWELL_MS = 120;
    private com.shilapi.xcertplay.FolderDropTarget activeHoverTarget;
    private final android.app.Activity activity;
    private final java.util.HashMap<java.lang.String, java.lang.Integer> assignedDockOffsets;
    private final com.shilapi.xcertplay.CarPlayPluginFolderContainer container;
    private boolean destroyed;
    private int dockButtonSizePx;
    private int dockEdge;
    private int dockEdgeInsetPx;
    private int dockStackGapPx;
    private com.shilapi.xcertplay.FloatingDragGhostView dragOutGhost;
    private java.lang.String dragOutItemId;
    private java.lang.String dragOutSourceFolderId;
    private final java.util.LinkedHashMap<java.lang.String, com.shilapi.xcertplay.FloatingPluginItemEntry> entries;
    private final java.util.LinkedHashMap<java.lang.String, com.shilapi.xcertplay.FloatingFolderButtonView> folderButtons;
    private final android.graphics.Paint haloFillPaint;
    private final android.graphics.Paint haloStrokePaint;
    private final android.graphics.Paint hintBgPaint;
    private final android.graphics.RectF hintRect;
    private final android.graphics.Paint hintStrokePaint;
    private final android.graphics.Paint hintTextPaint;
    private java.lang.String hoverLabelText;
    private boolean hoverMergeReady;
    private long hoverStartedUptimeMs;
    private boolean nightMode;
    private java.lang.String openFolderId;
    private android.widget.FrameLayout openPopupBackdrop;
    private com.shilapi.xcertplay.FloatingFolderPopupCardView openPopupCard;
    private final android.view.ViewTreeObserver.OnPreDrawListener preDrawListener;
    private final java.util.HashSet<java.lang.String> previouslyFolderedItems;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> requestHostRelayout;
    private boolean rightHandDrive;
    private boolean sessionVisible;
    private final com.shilapi.xcertplay.CarPlayFloatingFolderStore store;
    private boolean trackedConfirmedDrag;
    private int trackedDownLeftPx;
    private int trackedDownTopPx;
    private float trackedDownX;
    private float trackedDownY;
    private com.shilapi.xcertplay.FloatingPluginItemEntry trackedDragEntry;
    private final android.os.Handler uiHandler;
    private int viewportH;
    private int viewportW;

    public CarPlayFloatingFolderCoordinator(android.app.Activity activity, com.shilapi.xcertplay.CarPlayPluginFolderContainer carPlayPluginFolderContainer, kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayPluginFolderContainer, "container");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "requestHostRelayout");
        this.activity = activity;
        this.container = carPlayPluginFolderContainer;
        this.requestHostRelayout = function0;
        this.store = com.shilapi.xcertplay.CarPlayFloatingFolderStore.INSTANCE.open(activity);
        this.uiHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.entries = new java.util.LinkedHashMap<>();
        this.folderButtons = new java.util.LinkedHashMap<>();
        this.assignedDockOffsets = new java.util.HashMap<>();
        this.previouslyFolderedItems = new java.util.HashSet<>();
        this.dockEdge = 3;
        this.nightMode = true;
        this.sessionVisible = true;
        this.hoverLabelText = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.FILL);
        this.haloFillPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setStyle(android.graphics.Paint.Style.STROKE);
        this.haloStrokePaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setStyle(android.graphics.Paint.Style.FILL);
        this.hintBgPaint = paint3;
        android.graphics.Paint paint4 = new android.graphics.Paint(1);
        paint4.setStyle(android.graphics.Paint.Style.STROKE);
        this.hintStrokePaint = paint4;
        android.graphics.Paint paint5 = new android.graphics.Paint(1);
        paint5.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint5.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 1));
        this.hintTextPaint = paint5;
        this.hintRect = new android.graphics.RectF();
        android.view.ViewTreeObserver.OnPreDrawListener onPreDrawListener = new android.view.ViewTreeObserver.OnPreDrawListener() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda8
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.preDrawListener$lambda$5(this.f$0);
            }
        };
        this.preDrawListener = onPreDrawListener;
        carPlayPluginFolderContainer.setCoordinator$common(this);
        carPlayPluginFolderContainer.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
    }

    private final float density() {
        return kotlin.ranges.RangesKt.coerceAtLeast(this.activity.getResources().getDisplayMetrics().density, 0.75f);
    }

    private final int dp(int v) {
        return kotlin.math.MathKt.roundToInt(v * density());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float dpF(float v) {
        return v * density();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean preDrawListener$lambda$5(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator) {
        if (carPlayFloatingFolderCoordinator.destroyed) {
            return true;
        }
        carPlayFloatingFolderCoordinator.fpOpEnforceFolderMemberSuppression();
        return true;
    }

    public final java.lang.String fpEnrollModLayer(android.view.View view, java.lang.Object obj, final kotlin.jvm.functions.Function0<java.lang.Integer> function0, final kotlin.jvm.functions.Function0<java.lang.Integer> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "overlayView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "target");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "floatingWidthCb");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "floatingHeightCb");
        android.view.ViewGroup viewGroup = view instanceof android.view.ViewGroup ? (android.view.ViewGroup) view : null;
        if (viewGroup == null) {
            return null;
        }
        java.lang.String name = view.getClass().getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        java.lang.String name2 = obj.getClass().getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        java.lang.String strFpLocateFloatCtrlEntryUid = com.shilapi.xcertplay.CarPlayFloatingFolderStoreKt.fpLocateFloatCtrlEntryUid(name, name2);
        if (strFpLocateFloatCtrlEntryUid == null) {
            return null;
        }
        android.view.View childAt = viewGroup.getChildCount() > 0 ? viewGroup.getChildAt(0) : null;
        if (childAt == null) {
            return null;
        }
        this.entries.put(strFpLocateFloatCtrlEntryUid, new com.shilapi.xcertplay.FloatingPluginItemEntry(strFpLocateFloatCtrlEntryUid, viewGroup, childAt, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.registerPluginOverlay$lambda$8(this.f$0, function0, function1));
            }
        }));
        return strFpLocateFloatCtrlEntryUid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean registerPluginOverlay$lambda$8(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function0 function1) {
        java.lang.Object obj;
        java.lang.Object obj2;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(java.lang.Integer.valueOf(((java.lang.Number) function0.invoke()).intValue()));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = 0;
        }
        int iIntValue = ((java.lang.Number) obj).intValue();
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(java.lang.Integer.valueOf(((java.lang.Number) function1.invoke()).intValue()));
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = 0;
        }
        return iIntValue > 0 || ((java.lang.Number) obj2).intValue() > 0;
    }

    public final void fpPurgeModOverlays() {
        fpShutEnterFolder();
        fpPurgeHoverDest();
        fpPurgeDragOutGhost();
        this.trackedDragEntry = null;
        this.trackedConfirmedDrag = false;
        this.entries.clear();
        this.assignedDockOffsets.clear();
        this.previouslyFolderedItems.clear();
        fpDropEveryFolderCtrlViews();
    }

    public final void onDestroy() {
        this.destroyed = true;
        this.uiHandler.removeCallbacksAndMessages(null);
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator = this;
            this.container.getViewTreeObserver().removeOnPreDrawListener(this.preDrawListener);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        fpPurgeModOverlays();
        this.container.setCoordinator$common(null);
    }

    public final boolean onBackPressed() {
        if (this.openFolderId == null) {
            return false;
        }
        fpShutEnterFolder();
        return true;
    }

    public final void fpOpInvalidateFolderThumbnails() {
        for (com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView : this.folderButtons.values()) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(floatingFolderButtonView, "next(...)");
            floatingFolderButtonView.invalidate();
        }
        com.shilapi.xcertplay.FloatingFolderPopupCardView floatingFolderPopupCardView = this.openPopupCard;
        if (floatingFolderPopupCardView != null) {
            floatingFolderPopupCardView.fpOpInvalidateIcons();
        }
    }

    public final void fpStageGridPass(int i, int i2, int i3, boolean z, int i4, int i5, int i6, boolean z2, boolean z3) {
        if (i > 0) {
            this.viewportW = i;
        }
        if (i2 > 0) {
            this.viewportH = i2;
        }
        this.dockEdge = i3;
        this.rightHandDrive = z;
        this.dockEdgeInsetPx = i4;
        this.dockButtonSizePx = i5;
        this.dockStackGapPx = i6;
        this.nightMode = z2;
        this.sessionVisible = z3;
        this.assignedDockOffsets.clear();
    }

    public final boolean fpVerifyEntryActivelyFoldered(java.lang.String str) {
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordFpOpFolderContaining;
        return (str == null || (floatingFolderRecordFpOpFolderContaining = this.store.fpOpFolderContaining(str)) == null || fpLiveMembersOf(floatingFolderRecordFpOpFolderContaining).size() < 2) ? false : true;
    }

    public final int fpClaimTraySlotIfAnchor(java.lang.String str, int i) {
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordFpOpFolderContaining;
        if (str == null || !this.sessionVisible || (floatingFolderRecordFpOpFolderContaining = this.store.fpOpFolderContaining(str)) == null) {
            return 0;
        }
        java.util.List<com.shilapi.xcertplay.FloatingPluginItemEntry> listFpLiveMembersOf = fpLiveMembersOf(floatingFolderRecordFpOpFolderContaining);
        if (listFpLiveMembersOf.size() < 2 || !kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.FloatingPluginItemEntry) kotlin.collections.CollectionsKt.first(listFpLiveMembersOf)).getItemId(), str) || floatingFolderRecordFpOpFolderContaining.fpFetchCustomPos() != null) {
            return 0;
        }
        this.assignedDockOffsets.put(floatingFolderRecordFpOpFolderContaining.getId(), java.lang.Integer.valueOf(i));
        return fpResolvedFolderCtrlDimPx();
    }

    public final void fpCommitGridPass() {
        java.lang.Object obj;
        char c;
        int i;
        java.lang.Object obj2;
        com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry;
        if (this.destroyed) {
            return;
        }
        if (this.sessionVisible) {
            java.util.Collection<com.shilapi.xcertplay.FloatingPluginItemEntry> collectionValues = this.entries.values();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj3 : collectionValues) {
                if (((com.shilapi.xcertplay.FloatingPluginItemEntry) obj3).fpVerifyCtrlEligible()) {
                    arrayList.add(obj3);
                }
            }
            java.util.ArrayList arrayList2 = arrayList;
            java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            java.util.Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((com.shilapi.xcertplay.FloatingPluginItemEntry) it.next()).getItemId());
            }
            if (com.shilapi.xcertplay.CarPlayFloatingFolderStore.autoGroupEligibleItems$default(this.store, arrayList3, 0, 2, null)) {
                this.uiHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.commitLayoutPass$lambda$12(this.f$0);
                    }
                });
            }
        }
        java.util.ArrayList<kotlin.Pair> arrayList4 = new java.util.ArrayList();
        java.util.HashSet hashSet = new java.util.HashSet();
        for (com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecord : this.store.fpEveryFolders()) {
            java.util.List<com.shilapi.xcertplay.FloatingPluginItemEntry> listFpLiveMembersOf = fpLiveMembersOf(floatingFolderRecord);
            if (listFpLiveMembersOf.size() >= 2) {
                arrayList4.add(kotlin.TuplesKt.to(floatingFolderRecord, listFpLiveMembersOf));
                java.util.Iterator<com.shilapi.xcertplay.FloatingPluginItemEntry> it2 = listFpLiveMembersOf.iterator();
                while (it2.hasNext()) {
                    hashSet.add(it2.next().getItemId());
                }
            }
        }
        java.util.Iterator<java.lang.String> it3 = this.previouslyFolderedItems.iterator();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            java.lang.String next = it3.next();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            java.lang.String str = next;
            if (!hashSet.contains(str) && (floatingPluginItemEntry = this.entries.get(str)) != null && floatingPluginItemEntry.fpFetchLayerWidget().getVisibility() != 8 && !floatingPluginItemEntry.fpVerifyLayerWide() && floatingPluginItemEntry.fpFetchCtrlWidget().getVisibility() == 4) {
                floatingPluginItemEntry.fpFetchCtrlWidget().setVisibility(0);
            }
        }
        this.previouslyFolderedItems.clear();
        this.previouslyFolderedItems.addAll(hashSet);
        fpOpEnforceFolderMemberSuppression();
        java.util.ArrayList arrayList5 = arrayList4;
        java.util.HashSet hashSet2 = new java.util.HashSet();
        java.util.Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            hashSet2.add(((com.shilapi.xcertplay.FloatingFolderRecord) ((kotlin.Pair) it4.next()).getFirst()).getId());
        }
        java.util.HashSet hashSet3 = hashSet2;
        java.util.Set<java.lang.String> setKeySet = this.folderButtons.keySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        java.util.ArrayList<java.lang.String> arrayList6 = new java.util.ArrayList();
        for (java.lang.Object obj4 : setKeySet) {
            if (!hashSet3.contains((java.lang.String) obj4)) {
                arrayList6.add(obj4);
            }
        }
        for (java.lang.String str2 : arrayList6) {
            com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonViewRemove = this.folderButtons.remove(str2);
            if (floatingFolderButtonViewRemove != null) {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator = this;
                    this.container.removeView(floatingFolderButtonViewRemove);
                    obj2 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                kotlin.Result.box-impl(obj2);
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(this.openFolderId, str2)) {
                fpShutEnterFolder();
            }
        }
        int iFpResolvedFolderCtrlDimPx = fpResolvedFolderCtrlDimPx();
        kotlin.Pair<java.lang.Integer, java.lang.Integer> pairFpLiveViewportDimPx = fpLiveViewportDimPx();
        int iIntValue = ((java.lang.Number) pairFpLiveViewportDimPx.component1()).intValue();
        int iIntValue2 = ((java.lang.Number) pairFpLiveViewportDimPx.component2()).intValue();
        for (kotlin.Pair pair : arrayList4) {
            com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecord2 = (com.shilapi.xcertplay.FloatingFolderRecord) pair.component1();
            java.util.List<com.shilapi.xcertplay.FloatingPluginItemEntry> list = (java.util.List) pair.component2();
            java.util.LinkedHashMap<java.lang.String, com.shilapi.xcertplay.FloatingFolderButtonView> linkedHashMap = this.folderButtons;
            java.lang.String id = floatingFolderRecord2.getId();
            com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonViewFpSpawnFolderCtrlWidget = linkedHashMap.get(id);
            if (floatingFolderButtonViewFpSpawnFolderCtrlWidget == null) {
                floatingFolderButtonViewFpSpawnFolderCtrlWidget = fpSpawnFolderCtrlWidget(floatingFolderRecord2.getId());
                this.container.addView(floatingFolderButtonViewFpSpawnFolderCtrlWidget, 0, new android.widget.FrameLayout.LayoutParams(iFpResolvedFolderCtrlDimPx, iFpResolvedFolderCtrlDimPx, 51));
                linkedHashMap.put(id, floatingFolderButtonViewFpSpawnFolderCtrlWidget);
            }
            com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView = floatingFolderButtonViewFpSpawnFolderCtrlWidget;
            floatingFolderButtonView.fpPatchMembers(list, iFpResolvedFolderCtrlDimPx);
            if (!this.sessionVisible) {
                c = '\b';
                floatingFolderButtonView.setVisibility(8);
            } else {
                c = '\b';
                if (floatingFolderButtonView.getDragging()) {
                    i = iFpResolvedFolderCtrlDimPx;
                } else {
                    kotlin.Pair<java.lang.Integer, java.lang.Integer> pairFpDeriveFolderCtrlTopLh = fpDeriveFolderCtrlTopLh(floatingFolderRecord2, iIntValue, iIntValue2, iFpResolvedFolderCtrlDimPx);
                    i = iFpResolvedFolderCtrlDimPx;
                    fpCommitAbsoluteWidgetRect(floatingFolderButtonView, i, iFpResolvedFolderCtrlDimPx, ((java.lang.Number) pairFpDeriveFolderCtrlTopLh.component1()).intValue(), ((java.lang.Number) pairFpDeriveFolderCtrlTopLh.component2()).intValue());
                }
                floatingFolderButtonView.setVisibility(kotlin.jvm.internal.Intrinsics.areEqual(this.openFolderId, floatingFolderRecord2.getId()) ? 4 : 0);
                floatingFolderButtonView.invalidate();
                iFpResolvedFolderCtrlDimPx = i;
            }
        }
        java.lang.String str3 = this.openFolderId;
        if (str3 != null) {
            java.util.Iterator it5 = arrayList5.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    obj = null;
                    break;
                }
                java.lang.Object next2 = it5.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.FloatingFolderRecord) ((kotlin.Pair) next2).getFirst()).getId(), str3)) {
                    obj = next2;
                    break;
                }
            }
            kotlin.Pair pair2 = (kotlin.Pair) obj;
            if (pair2 == null || !this.sessionVisible) {
                fpShutEnterFolder();
                return;
            }
            int iResolvedMemberButtonSizePx$common = resolvedMemberButtonSizePx$common((java.util.List) pair2.getSecond());
            com.shilapi.xcertplay.FloatingFolderPopupCardView floatingFolderPopupCardView = this.openPopupCard;
            if (floatingFolderPopupCardView != null) {
                floatingFolderPopupCardView.updateState((com.shilapi.xcertplay.FloatingFolderRecord) pair2.getFirst(), (java.util.List) pair2.getSecond(), this.nightMode, iResolvedMemberButtonSizePx$common);
            }
            android.widget.FrameLayout frameLayout = this.openPopupBackdrop;
            if (frameLayout != null) {
                frameLayout.bringToFront();
            }
            fpPosEnterPopupTile(str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void commitLayoutPass$lambda$12(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator) {
        if (carPlayFloatingFolderCoordinator.destroyed) {
            return;
        }
        carPlayFloatingFolderCoordinator.requestHostRelayout.invoke();
    }

    private final void fpOpEnforceFolderMemberSuppression() {
        for (com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecord : this.store.fpEveryFolders()) {
            java.util.List<com.shilapi.xcertplay.FloatingPluginItemEntry> listFpLiveMembersOf = fpLiveMembersOf(floatingFolderRecord);
            if (listFpLiveMembersOf.size() >= 2) {
                for (com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry : listFpLiveMembersOf) {
                    if (floatingPluginItemEntry.fpFetchCtrlWidget().getVisibility() == 0) {
                        floatingPluginItemEntry.fpFetchCtrlWidget().setVisibility(4);
                        com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView = this.folderButtons.get(floatingFolderRecord.getId());
                        if (floatingFolderButtonView != null) {
                            floatingFolderButtonView.invalidate();
                        }
                    }
                }
            }
        }
    }

    private final java.util.List<com.shilapi.xcertplay.FloatingPluginItemEntry> fpLiveMembersOf(com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecord) {
        java.util.List<java.lang.String> items = floatingFolderRecord.getItems();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry = this.entries.get((java.lang.String) it.next());
            if (floatingPluginItemEntry == null || !floatingPluginItemEntry.fpVerifyCtrlEligible()) {
                floatingPluginItemEntry = null;
            }
            if (floatingPluginItemEntry != null) {
                arrayList.add(floatingPluginItemEntry);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    public final boolean handleContainerDispatchTouch$common(android.view.MotionEvent ev, kotlin.jvm.functions.Function1<? super android.view.MotionEvent, java.lang.Boolean> superDispatch) throws org.json.JSONException, kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ev, "ev");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(superDispatch, "superDispatch");
        if (this.destroyed) {
            return ((java.lang.Boolean) superDispatch.invoke(ev)).booleanValue();
        }
        if (this.openFolderId != null || this.dragOutItemId != null) {
            return ((java.lang.Boolean) superDispatch.invoke(ev)).booleanValue();
        }
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            fpPurgeHoverDest();
            this.trackedConfirmedDrag = false;
            com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntryFpLookupStandaloneEntryAt = fpLookupStandaloneEntryAt(ev.getX(), ev.getY());
            this.trackedDragEntry = floatingPluginItemEntryFpLookupStandaloneEntryAt;
            if (floatingPluginItemEntryFpLookupStandaloneEntryAt != null) {
                android.graphics.RectF rectFFpCtrlRectInContainer = fpCtrlRectInContainer(floatingPluginItemEntryFpLookupStandaloneEntryAt.fpFetchCtrlWidget());
                this.trackedDownLeftPx = kotlin.math.MathKt.roundToInt(rectFFpCtrlRectInContainer.left);
                this.trackedDownTopPx = kotlin.math.MathKt.roundToInt(rectFFpCtrlRectInContainer.top);
                this.trackedDownX = ev.getX();
                this.trackedDownY = ev.getY();
            }
            return ((java.lang.Boolean) superDispatch.invoke(ev)).booleanValue();
        }
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked == 3) {
                    this.trackedDragEntry = null;
                    this.trackedConfirmedDrag = false;
                    fpPurgeHoverDest();
                    return ((java.lang.Boolean) superDispatch.invoke(ev)).booleanValue();
                }
                return ((java.lang.Boolean) superDispatch.invoke(ev)).booleanValue();
            }
            boolean zBooleanValue = ((java.lang.Boolean) superDispatch.invoke(ev)).booleanValue();
            com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry = this.trackedDragEntry;
            if (floatingPluginItemEntry != null) {
                if (!this.trackedConfirmedDrag) {
                    android.graphics.RectF rectFFpCtrlRectInContainer2 = fpCtrlRectInContainer(floatingPluginItemEntry.fpFetchCtrlWidget());
                    boolean z = java.lang.Math.abs(rectFFpCtrlRectInContainer2.left - ((float) this.trackedDownLeftPx)) > dpF(5.0f) || java.lang.Math.abs(rectFFpCtrlRectInContainer2.top - ((float) this.trackedDownTopPx)) > dpF(5.0f);
                    if (floatingPluginItemEntry.fpFetchCtrlWidget().getScaleX() > 1.03f || z) {
                        this.trackedConfirmedDrag = true;
                    }
                }
                if (this.trackedConfirmedDrag) {
                    android.graphics.RectF rectFFpCtrlRectInContainer3 = fpCtrlRectInContainer(floatingPluginItemEntry.fpFetchCtrlWidget());
                    fpPatchCombineHoverForDrag(rectFFpCtrlRectInContainer3.centerX(), rectFFpCtrlRectInContainer3.centerY(), floatingPluginItemEntry.getItemId(), null, false);
                }
            }
            return zBooleanValue;
        }
        com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry2 = this.trackedDragEntry;
        com.shilapi.xcertplay.FolderDropTarget folderDropTarget = this.activeHoverTarget;
        boolean z2 = this.trackedConfirmedDrag && this.hoverMergeReady && floatingPluginItemEntry2 != null && folderDropTarget != null;
        this.trackedDragEntry = null;
        this.trackedConfirmedDrag = false;
        if (z2) {
            android.view.MotionEvent motionEventObtain = android.view.MotionEvent.obtain(ev);
            motionEventObtain.setAction(3);
            try {
                kotlin.jvm.internal.Intrinsics.checkNotNull(motionEventObtain);
                ((java.lang.Boolean) superDispatch.invoke(motionEventObtain)).booleanValue();
                motionEventObtain.recycle();
                fpPurgeHoverDest();
                kotlin.jvm.internal.Intrinsics.checkNotNull(floatingPluginItemEntry2);
                kotlin.jvm.internal.Intrinsics.checkNotNull(folderDropTarget);
                fpCommitStandaloneCombine(floatingPluginItemEntry2, folderDropTarget);
                return true;
            } catch (java.lang.Throwable th) {
                motionEventObtain.recycle();
                throw th;
            }
        }
        fpPurgeHoverDest();
        return ((java.lang.Boolean) superDispatch.invoke(ev)).booleanValue();
    }

    public final void drawOverlayDecorations$common(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        com.shilapi.xcertplay.FolderDropTarget folderDropTarget = this.activeHoverTarget;
        if (folderDropTarget != null && this.hoverMergeReady) {
            android.graphics.RectF targetRect = folderDropTarget.getTargetRect();
            float fCenterX = targetRect.centerX();
            float fCenterY = targetRect.centerY();
            float fMin = java.lang.Math.min(targetRect.width(), targetRect.height()) * 0.84f * 0.59f;
            this.haloFillPaint.setColor(this.nightMode ? 921749919 : 953917550);
            canvas.drawCircle(fCenterX, fCenterY, fMin, this.haloFillPaint);
            this.haloStrokePaint.setStrokeWidth(dpF(2.6f));
            this.haloStrokePaint.setColor(this.nightMode ? -336343130 : -342469592);
            canvas.drawCircle(fCenterX, fCenterY, fMin, this.haloStrokePaint);
            if (this.hoverLabelText.length() > 0) {
                this.hintTextPaint.setTextSize(dpF(11.5f));
                float fMeasureText = this.hintTextPaint.measureText(this.hoverLabelText) + (dpF(10.0f) * 2.0f);
                float fDpF = dpF(24.0f);
                kotlin.Pair<java.lang.Integer, java.lang.Integer> pairFpLiveViewportDimPx = fpLiveViewportDimPx();
                int iIntValue = ((java.lang.Number) pairFpLiveViewportDimPx.component1()).intValue();
                int iIntValue2 = ((java.lang.Number) pairFpLiveViewportDimPx.component2()).intValue();
                float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(fCenterX - (fMeasureText / 2.0f), dpF(8.0f), kotlin.ranges.RangesKt.coerceAtLeast((iIntValue - fMeasureText) - dpF(8.0f), dpF(8.0f)));
                float fDpF2 = ((fCenterY - fMin) - dpF(8.0f)) - fDpF;
                if (fDpF2 < dpF(8.0f)) {
                    fDpF2 = kotlin.ranges.RangesKt.coerceAtMost(fCenterY + fMin + dpF(8.0f), kotlin.ranges.RangesKt.coerceAtLeast((iIntValue2 - fDpF) - dpF(8.0f), dpF(8.0f)));
                }
                this.hintRect.set(fCoerceIn, fDpF2, fMeasureText + fCoerceIn, fDpF2 + fDpF);
                this.hintBgPaint.setColor(this.nightMode ? -434363603 : -335544321);
                this.hintStrokePaint.setStrokeWidth(dpF(1.0f));
                this.hintStrokePaint.setColor(this.nightMode ? 2060758407 : 1721127976);
                float f = fDpF / 2.0f;
                canvas.drawRoundRect(this.hintRect, f, f, this.hintBgPaint);
                canvas.drawRoundRect(this.hintRect, f, f, this.hintStrokePaint);
                this.hintTextPaint.setColor(this.nightMode ? -798810 : -8765157);
                android.graphics.Paint.FontMetrics fontMetrics = this.hintTextPaint.getFontMetrics();
                canvas.drawText(this.hoverLabelText, this.hintRect.centerX(), this.hintRect.centerY() - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), this.hintTextPaint);
            }
        }
    }

    private final void fpPatchCombineHoverForDrag(float f, float f2, java.lang.String str, java.lang.String str2, boolean z) {
        java.lang.String str3;
        com.shilapi.xcertplay.FolderDropTarget folderDropTargetFpLookupBestDropDest = fpLookupBestDropDest(f, f2, str, str2);
        if (folderDropTargetFpLookupBestDropDest == null) {
            fpPurgeHoverDest();
            return;
        }
        long jUptimeMillis = android.os.SystemClock.uptimeMillis();
        com.shilapi.xcertplay.FolderDropTarget folderDropTarget = this.activeHoverTarget;
        if (folderDropTarget == null || !kotlin.jvm.internal.Intrinsics.areEqual(folderDropTarget.getKey(), folderDropTargetFpLookupBestDropDest.getKey())) {
            fpPurgeHoverDest();
            this.activeHoverTarget = folderDropTargetFpLookupBestDropDest;
            this.hoverStartedUptimeMs = jUptimeMillis;
            this.hoverMergeReady = false;
        } else {
            this.activeHoverTarget = folderDropTargetFpLookupBestDropDest;
        }
        float fHypot = (float) java.lang.Math.hypot(f - folderDropTargetFpLookupBestDropDest.getTargetRect().centerX(), f2 - folderDropTargetFpLookupBestDropDest.getTargetRect().centerY());
        float fMin = java.lang.Math.min(folderDropTargetFpLookupBestDropDest.getTargetRect().width(), folderDropTargetFpLookupBestDropDest.getTargetRect().height()) * 0.44f;
        long j = jUptimeMillis - this.hoverStartedUptimeMs;
        if (!this.hoverMergeReady && (fHypot <= fMin || j >= 120)) {
            this.hoverMergeReady = true;
            boolean zFpOpFolderUiChinese = com.shilapi.xcertplay.CarPlayFloatingFolderStoreKt.fpOpFolderUiChinese(this.activity);
            if (z && (folderDropTargetFpLookupBestDropDest instanceof com.shilapi.xcertplay.FolderDropTarget.Folder)) {
                str3 = zFpOpFolderUiChinese ? "合并文件夹" : "Merge Folders";
            } else if (z || (folderDropTargetFpLookupBestDropDest instanceof com.shilapi.xcertplay.FolderDropTarget.Folder)) {
                str3 = zFpOpFolderUiChinese ? "加入文件夹" : "Add to Folder";
            } else {
                str3 = zFpOpFolderUiChinese ? "创建文件夹" : "Create Folder";
            }
            this.hoverLabelText = str3;
            folderDropTargetFpLookupBestDropDest.getTargetView().animate().scaleX(1.14f).scaleY(1.14f).setDuration(120L).start();
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator = this;
                kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(this.container.performHapticFeedback(4)));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
        this.container.invalidate();
    }

    private final void fpPurgeHoverDest() {
        com.shilapi.xcertplay.FolderDropTarget folderDropTarget = this.activeHoverTarget;
        this.activeHoverTarget = null;
        this.hoverMergeReady = false;
        this.hoverLabelText = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        if (folderDropTarget != null) {
            folderDropTarget.getTargetView().animate().scaleX(1.0f).scaleY(1.0f).setDuration(110L).start();
            this.container.invalidate();
        }
    }

    private final com.shilapi.xcertplay.FloatingPluginItemEntry fpLookupStandaloneEntryAt(float f, float f2) {
        for (com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry : this.entries.values()) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(floatingPluginItemEntry, "next(...)");
            com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry2 = floatingPluginItemEntry;
            if (!fpVerifyEntryActivelyFoldered(floatingPluginItemEntry2.getItemId()) && floatingPluginItemEntry2.fpVerifyStandaloneVisible() && fpCtrlRectInContainer(floatingPluginItemEntry2.fpFetchCtrlWidget()).contains(f, f2)) {
                return floatingPluginItemEntry2;
            }
        }
        return null;
    }

    private final com.shilapi.xcertplay.FolderDropTarget fpLookupBestDropDest(float f, float f2, java.lang.String str, java.lang.String str2) {
        com.shilapi.xcertplay.FolderDropTarget.Folder folder = null;
        float f3 = Float.MAX_VALUE;
        for (com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry : this.entries.values()) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(floatingPluginItemEntry, "next(...)");
            com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry2 = floatingPluginItemEntry;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(floatingPluginItemEntry2.getItemId(), str) && !fpVerifyEntryActivelyFoldered(floatingPluginItemEntry2.getItemId()) && floatingPluginItemEntry2.fpVerifyStandaloneVisible()) {
                android.graphics.RectF rectFFpCtrlRectInContainer = fpCtrlRectInContainer(floatingPluginItemEntry2.fpFetchCtrlWidget());
                float fMin = java.lang.Math.min(rectFFpCtrlRectInContainer.width(), rectFFpCtrlRectInContainer.height()) * 0.64f;
                float fHypot = (float) java.lang.Math.hypot(f - rectFFpCtrlRectInContainer.centerX(), f2 - rectFFpCtrlRectInContainer.centerY());
                if (fHypot <= fMin && fHypot < f3) {
                    folder = new com.shilapi.xcertplay.FolderDropTarget.Standalone(floatingPluginItemEntry2.getItemId(), floatingPluginItemEntry2.fpFetchCtrlWidget(), rectFFpCtrlRectInContainer);
                    f3 = fHypot;
                }
            }
        }
        for (java.util.Map.Entry<java.lang.String, com.shilapi.xcertplay.FloatingFolderButtonView> entry : this.folderButtons.entrySet()) {
            java.lang.String key = entry.getKey();
            com.shilapi.xcertplay.FloatingFolderButtonView value = entry.getValue();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(key, str2) && value.getVisibility() == 0) {
                com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView = value;
                android.graphics.RectF rectFFpCtrlRectInContainer2 = fpCtrlRectInContainer(floatingFolderButtonView);
                float fMin2 = java.lang.Math.min(rectFFpCtrlRectInContainer2.width(), rectFFpCtrlRectInContainer2.height()) * 0.68f;
                float fHypot2 = (float) java.lang.Math.hypot(f - rectFFpCtrlRectInContainer2.centerX(), f2 - rectFFpCtrlRectInContainer2.centerY());
                if (fHypot2 <= fMin2 && fHypot2 < f3) {
                    folder = new com.shilapi.xcertplay.FolderDropTarget.Folder(key, floatingFolderButtonView, rectFFpCtrlRectInContainer2);
                    f3 = fHypot2;
                }
            }
        }
        return folder;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpCommitStandaloneCombine(com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry, com.shilapi.xcertplay.FolderDropTarget folderDropTarget) throws org.json.JSONException, kotlin.NoWhenBranchMatchedException {
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordFpAppendEntryToFolder;
        kotlin.Pair<java.lang.Integer, java.lang.Integer> pairFpLiveViewportDimPx = fpLiveViewportDimPx();
        int iIntValue = ((java.lang.Number) pairFpLiveViewportDimPx.component1()).intValue();
        int iIntValue2 = ((java.lang.Number) pairFpLiveViewportDimPx.component2()).intValue();
        int iFpResolvedFolderCtrlDimPx = fpResolvedFolderCtrlDimPx();
        if (folderDropTarget instanceof com.shilapi.xcertplay.FolderDropTarget.Standalone) {
            com.shilapi.xcertplay.FolderDropTarget.Standalone standalone = (com.shilapi.xcertplay.FolderDropTarget.Standalone) folderDropTarget;
            com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry2 = this.entries.get(standalone.getItemId());
            floatingFolderRecordFpAppendEntryToFolder = this.store.fpSpawnFolder(standalone.getItemId(), floatingPluginItemEntry.getItemId(), (floatingPluginItemEntry2 == null || ((java.lang.Boolean) floatingPluginItemEntry2.fpFetchOccupiesBaseTraySlotCb().invoke()).booleanValue()) ? null : com.shilapi.xcertplay.CarPlayFloatingFolderStoreKt.fpSpawnRememberedFolderPos(kotlin.math.MathKt.roundToInt(standalone.getRect().left), kotlin.math.MathKt.roundToInt(standalone.getRect().top), iIntValue, iIntValue2, iFpResolvedFolderCtrlDimPx, iFpResolvedFolderCtrlDimPx));
        } else {
            if (!(folderDropTarget instanceof com.shilapi.xcertplay.FolderDropTarget.Folder)) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            floatingFolderRecordFpAppendEntryToFolder = this.store.fpAppendEntryToFolder(((com.shilapi.xcertplay.FolderDropTarget.Folder) folderDropTarget).fpFetchFolderUid(), floatingPluginItemEntry.getItemId());
        }
        if (floatingFolderRecordFpAppendEntryToFolder == null) {
            return;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator = this;
            kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(this.container.performHapticFeedback(0)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        this.requestHostRelayout.invoke();
        com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView = this.folderButtons.get(floatingFolderRecordFpAppendEntryToFolder.getId());
        if (floatingFolderButtonView != null) {
            floatingFolderButtonView.setScaleX(0.8f);
            floatingFolderButtonView.setScaleY(0.8f);
            floatingFolderButtonView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpCommitFolderDropCombine(java.lang.String str, com.shilapi.xcertplay.FolderDropTarget folderDropTarget) throws org.json.JSONException, kotlin.NoWhenBranchMatchedException {
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordFpCombineFolders;
        if (folderDropTarget instanceof com.shilapi.xcertplay.FolderDropTarget.Standalone) {
            floatingFolderRecordFpCombineFolders = this.store.fpAppendEntryToFolder(str, ((com.shilapi.xcertplay.FolderDropTarget.Standalone) folderDropTarget).getItemId());
        } else {
            if (!(folderDropTarget instanceof com.shilapi.xcertplay.FolderDropTarget.Folder)) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            floatingFolderRecordFpCombineFolders = this.store.fpCombineFolders(((com.shilapi.xcertplay.FolderDropTarget.Folder) folderDropTarget).fpFetchFolderUid(), str);
        }
        if (floatingFolderRecordFpCombineFolders == null) {
            return;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator = this;
            kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(this.container.performHapticFeedback(0)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        this.requestHostRelayout.invoke();
        com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView = this.folderButtons.get(floatingFolderRecordFpCombineFolders.getId());
        if (floatingFolderButtonView != null) {
            floatingFolderButtonView.setScaleX(0.84f);
            floatingFolderButtonView.setScaleY(0.84f);
            floatingFolderButtonView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(160L).start();
        }
    }

    private final com.shilapi.xcertplay.FloatingFolderButtonView fpSpawnFolderCtrlWidget(final java.lang.String str) {
        final com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView = new com.shilapi.xcertplay.FloatingFolderButtonView(this.activity, new com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$createFolderButtonView$btn$1(this));
        floatingFolderButtonView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.createFolderButtonView$lambda$29(this.f$0, floatingFolderButtonView, str, view);
            }
        });
        final kotlin.jvm.internal.Ref.FloatRef floatRef = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.FloatRef floatRef2 = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.FloatRef floatRef3 = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.FloatRef floatRef4 = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.FloatRef floatRef5 = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.FloatRef floatRef6 = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.IntRef intRef = new kotlin.jvm.internal.Ref.IntRef();
        final kotlin.jvm.internal.Ref.IntRef intRef2 = new kotlin.jvm.internal.Ref.IntRef();
        final kotlin.jvm.internal.Ref.IntRef intRef3 = new kotlin.jvm.internal.Ref.IntRef();
        final kotlin.jvm.internal.Ref.IntRef intRef4 = new kotlin.jvm.internal.Ref.IntRef();
        final kotlin.jvm.internal.Ref.BooleanRef booleanRef = new kotlin.jvm.internal.Ref.BooleanRef();
        final java.lang.Runnable runnable = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.createFolderButtonView$lambda$33(this.f$0, booleanRef, floatingFolderButtonView, intRef, intRef2, intRef3, intRef4, floatRef5, floatRef3, floatRef6, floatRef4);
            }
        };
        floatingFolderButtonView.setOnTouchListener(new android.view.View.OnTouchListener() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
                return com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.createFolderButtonView$lambda$39(this.f$0, floatRef, floatRef2, floatRef3, floatRef4, booleanRef, floatingFolderButtonView, runnable, floatRef5, floatRef6, intRef3, intRef, intRef4, intRef2, str, view, motionEvent);
            }
        });
        return floatingFolderButtonView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createFolderButtonView$lambda$29(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator, com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView, java.lang.String str, android.view.View view) {
        if (carPlayFloatingFolderCoordinator.destroyed) {
            return;
        }
        floatingFolderButtonView.animate().cancel();
        floatingFolderButtonView.setScaleX(0.91f);
        floatingFolderButtonView.setScaleY(0.91f);
        floatingFolderButtonView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(120L).start();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(floatingFolderButtonView.performHapticFeedback(4)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        carPlayFloatingFolderCoordinator.fpEnterFolderPopup(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createFolderButtonView$lambda$33(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator, kotlin.jvm.internal.Ref.BooleanRef booleanRef, com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView, kotlin.jvm.internal.Ref.IntRef intRef, kotlin.jvm.internal.Ref.IntRef intRef2, kotlin.jvm.internal.Ref.IntRef intRef3, kotlin.jvm.internal.Ref.IntRef intRef4, kotlin.jvm.internal.Ref.FloatRef floatRef, kotlin.jvm.internal.Ref.FloatRef floatRef2, kotlin.jvm.internal.Ref.FloatRef floatRef3, kotlin.jvm.internal.Ref.FloatRef floatRef4) {
        int iFpResolvedFolderCtrlDimPx;
        int iFpResolvedFolderCtrlDimPx2;
        if (carPlayFloatingFolderCoordinator.destroyed || carPlayFloatingFolderCoordinator.openFolderId != null || booleanRef.element || floatingFolderButtonView.getVisibility() != 0) {
            return;
        }
        android.view.ViewGroup.LayoutParams layoutParams = floatingFolderButtonView.getLayoutParams();
        android.widget.FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof android.widget.FrameLayout.LayoutParams ? (android.widget.FrameLayout.LayoutParams) layoutParams : null;
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(floatingFolderButtonView.getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iFpResolvedFolderCtrlDimPx = numValueOf.intValue();
        } else {
            iFpResolvedFolderCtrlDimPx = layoutParams2 != null ? layoutParams2.width : carPlayFloatingFolderCoordinator.fpResolvedFolderCtrlDimPx();
        }
        java.lang.Integer numValueOf2 = java.lang.Integer.valueOf(floatingFolderButtonView.getHeight());
        java.lang.Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        if (num != null) {
            iFpResolvedFolderCtrlDimPx2 = num.intValue();
        } else {
            iFpResolvedFolderCtrlDimPx2 = layoutParams2 != null ? layoutParams2.height : carPlayFloatingFolderCoordinator.fpResolvedFolderCtrlDimPx();
        }
        intRef.element = floatingFolderButtonView.getLeft();
        intRef2.element = floatingFolderButtonView.getTop();
        intRef3.element = intRef.element;
        intRef4.element = intRef2.element;
        floatRef.element = floatRef2.element;
        floatRef3.element = floatRef4.element;
        floatingFolderButtonView.setDragging(true);
        carPlayFloatingFolderCoordinator.fpCommitAbsoluteWidgetRect(floatingFolderButtonView, iFpResolvedFolderCtrlDimPx, iFpResolvedFolderCtrlDimPx2, intRef.element, intRef2.element);
        android.view.ViewParent parent = floatingFolderButtonView.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        floatingFolderButtonView.bringToFront();
        floatingFolderButtonView.animate().scaleX(1.12f).scaleY(1.12f).setDuration(110L).start();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(floatingFolderButtonView.performHapticFeedback(0)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean createFolderButtonView$lambda$39(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator, kotlin.jvm.internal.Ref.FloatRef floatRef, kotlin.jvm.internal.Ref.FloatRef floatRef2, kotlin.jvm.internal.Ref.FloatRef floatRef3, kotlin.jvm.internal.Ref.FloatRef floatRef4, kotlin.jvm.internal.Ref.BooleanRef booleanRef, com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView, java.lang.Runnable runnable, kotlin.jvm.internal.Ref.FloatRef floatRef5, kotlin.jvm.internal.Ref.FloatRef floatRef6, kotlin.jvm.internal.Ref.IntRef intRef, kotlin.jvm.internal.Ref.IntRef intRef2, kotlin.jvm.internal.Ref.IntRef intRef3, kotlin.jvm.internal.Ref.IntRef intRef4, java.lang.String str, android.view.View view, android.view.MotionEvent motionEvent) throws org.json.JSONException, kotlin.NoWhenBranchMatchedException {
        boolean z = false;
        if (carPlayFloatingFolderCoordinator.destroyed || carPlayFloatingFolderCoordinator.openFolderId != null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            floatRef.element = motionEvent.getRawX();
            floatRef2.element = motionEvent.getRawY();
            floatRef3.element = floatRef.element;
            floatRef4.element = floatRef2.element;
            booleanRef.element = false;
            floatingFolderButtonView.setDragging(false);
            view.setPressed(true);
            carPlayFloatingFolderCoordinator.uiHandler.removeCallbacks(runnable);
            carPlayFloatingFolderCoordinator.uiHandler.postDelayed(runnable, 350L);
            return true;
        }
        if (actionMasked == 1) {
            carPlayFloatingFolderCoordinator.uiHandler.removeCallbacks(runnable);
            view.setPressed(false);
            if (floatingFolderButtonView.getDragging()) {
                floatingFolderButtonView.setDragging(false);
                floatingFolderButtonView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(110L).start();
                android.view.ViewParent parent = floatingFolderButtonView.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
                carPlayFloatingFolderCoordinator.fpDemoteFolderCtrlToBaseLayer(floatingFolderButtonView);
                com.shilapi.xcertplay.FolderDropTarget folderDropTarget = carPlayFloatingFolderCoordinator.activeHoverTarget;
                if (carPlayFloatingFolderCoordinator.hoverMergeReady && folderDropTarget != null) {
                    z = true;
                }
                carPlayFloatingFolderCoordinator.fpPurgeHoverDest();
                if (z) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(folderDropTarget);
                    carPlayFloatingFolderCoordinator.fpCommitFolderDropCombine(str, folderDropTarget);
                } else {
                    kotlin.Pair<java.lang.Integer, java.lang.Integer> pairFpLiveViewportDimPx = carPlayFloatingFolderCoordinator.fpLiveViewportDimPx();
                    int iIntValue = ((java.lang.Number) pairFpLiveViewportDimPx.component1()).intValue();
                    int iIntValue2 = ((java.lang.Number) pairFpLiveViewportDimPx.component2()).intValue();
                    java.lang.Integer numValueOf = java.lang.Integer.valueOf(view.getWidth());
                    if (numValueOf.intValue() <= 0) {
                        numValueOf = null;
                    }
                    int iIntValue3 = numValueOf != null ? numValueOf.intValue() : carPlayFloatingFolderCoordinator.fpResolvedFolderCtrlDimPx();
                    java.lang.Integer numValueOf2 = java.lang.Integer.valueOf(view.getHeight());
                    java.lang.Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
                    carPlayFloatingFolderCoordinator.store.fpPatchFolderPos(str, com.shilapi.xcertplay.CarPlayFloatingFolderStoreKt.fpSpawnRememberedFolderPos(intRef.element, intRef3.element, iIntValue, iIntValue2, iIntValue3, num != null ? num.intValue() : carPlayFloatingFolderCoordinator.fpResolvedFolderCtrlDimPx()));
                    carPlayFloatingFolderCoordinator.requestHostRelayout.invoke();
                }
            } else if (!booleanRef.element) {
                view.performClick();
            }
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return false;
            }
            carPlayFloatingFolderCoordinator.uiHandler.removeCallbacks(runnable);
            view.setPressed(false);
            if (floatingFolderButtonView.getDragging()) {
                floatingFolderButtonView.setDragging(false);
                floatingFolderButtonView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(110L).start();
                android.view.ViewParent parent2 = floatingFolderButtonView.getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(false);
                }
                carPlayFloatingFolderCoordinator.fpDemoteFolderCtrlToBaseLayer(floatingFolderButtonView);
                carPlayFloatingFolderCoordinator.fpPurgeHoverDest();
                carPlayFloatingFolderCoordinator.requestHostRelayout.invoke();
            }
            return true;
        }
        floatRef3.element = motionEvent.getRawX();
        floatRef4.element = motionEvent.getRawY();
        if (!floatingFolderButtonView.getDragging()) {
            java.lang.Integer numValueOf3 = java.lang.Integer.valueOf(view.getWidth());
            java.lang.Integer num2 = numValueOf3.intValue() > 0 ? numValueOf3 : null;
            if (((float) java.lang.Math.hypot(floatRef3.element - floatRef.element, floatRef4.element - floatRef2.element)) > java.lang.Math.max(android.view.ViewConfiguration.get(carPlayFloatingFolderCoordinator.activity).getScaledTouchSlop(), java.lang.Math.max((num2 != null ? num2.intValue() : carPlayFloatingFolderCoordinator.fpResolvedFolderCtrlDimPx()) * 0.14f, 18.0f))) {
                booleanRef.element = true;
                carPlayFloatingFolderCoordinator.uiHandler.removeCallbacks(runnable);
                view.setPressed(false);
            }
            return true;
        }
        int iRoundToInt = kotlin.math.MathKt.roundToInt(floatRef3.element - floatRef5.element);
        int iRoundToInt2 = kotlin.math.MathKt.roundToInt(floatRef4.element - floatRef6.element);
        kotlin.Pair<java.lang.Integer, java.lang.Integer> pairFpLiveViewportDimPx2 = carPlayFloatingFolderCoordinator.fpLiveViewportDimPx();
        int iIntValue4 = ((java.lang.Number) pairFpLiveViewportDimPx2.component1()).intValue();
        int iIntValue5 = ((java.lang.Number) pairFpLiveViewportDimPx2.component2()).intValue();
        java.lang.Integer numValueOf4 = java.lang.Integer.valueOf(view.getWidth());
        if (numValueOf4.intValue() <= 0) {
            numValueOf4 = null;
        }
        int iIntValue6 = numValueOf4 != null ? numValueOf4.intValue() : carPlayFloatingFolderCoordinator.fpResolvedFolderCtrlDimPx();
        java.lang.Integer numValueOf5 = java.lang.Integer.valueOf(view.getHeight());
        java.lang.Integer num3 = numValueOf5.intValue() > 0 ? numValueOf5 : null;
        int iIntValue7 = num3 != null ? num3.intValue() : carPlayFloatingFolderCoordinator.fpResolvedFolderCtrlDimPx();
        intRef.element = kotlin.ranges.RangesKt.coerceIn(intRef2.element + iRoundToInt, 0, kotlin.ranges.RangesKt.coerceAtLeast(iIntValue4 - iIntValue6, 0));
        intRef3.element = kotlin.ranges.RangesKt.coerceIn(intRef4.element + iRoundToInt2, 0, kotlin.ranges.RangesKt.coerceAtLeast(iIntValue5 - iIntValue7, 0));
        carPlayFloatingFolderCoordinator.fpCommitAbsoluteWidgetRect(floatingFolderButtonView, iIntValue6, iIntValue7, intRef.element, intRef3.element);
        carPlayFloatingFolderCoordinator.fpPatchCombineHoverForDrag(intRef.element + (iIntValue6 / 2.0f), intRef3.element + (iIntValue7 / 2.0f), null, str, true);
        return true;
    }

    private final void fpEnterFolderPopup(final java.lang.String str) {
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordFpFolderByUid;
        if (this.destroyed || (floatingFolderRecordFpFolderByUid = this.store.fpFolderByUid(str)) == null) {
            return;
        }
        java.util.List<com.shilapi.xcertplay.FloatingPluginItemEntry> listFpLiveMembersOf = fpLiveMembersOf(floatingFolderRecordFpFolderByUid);
        if (listFpLiveMembersOf.size() < 2) {
            return;
        }
        fpShutEnterFolder();
        this.openFolderId = str;
        com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView = this.folderButtons.get(str);
        if (floatingFolderButtonView != null) {
            floatingFolderButtonView.setVisibility(4);
        }
        android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(this.activity);
        frameLayout.setBackgroundColor(this.nightMode ? 436207616 : 301989888);
        frameLayout.setClickable(true);
        frameLayout.setFocusable(true);
        frameLayout.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                this.f$0.fpShutEnterFolder();
            }
        });
        int iResolvedMemberButtonSizePx$common = resolvedMemberButtonSizePx$common(listFpLiveMembersOf);
        com.shilapi.xcertplay.FloatingFolderPopupCardView floatingFolderPopupCardView = new com.shilapi.xcertplay.FloatingFolderPopupCardView(this.activity, this.nightMode, floatingFolderRecordFpFolderByUid, listFpLiveMembersOf, iResolvedMemberButtonSizePx$common, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda14
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.openFolderPopup$lambda$42(this.f$0);
            }
        }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda15
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.openFolderPopup$lambda$43(this.f$0, str);
            }
        }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda16
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.openFolderPopup$lambda$44(this.f$0, (com.shilapi.xcertplay.FloatingPluginItemEntry) obj);
            }
        }, new kotlin.jvm.functions.Function3() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda17
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
                return com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.openFolderPopup$lambda$45(this.f$0, str, (com.shilapi.xcertplay.FloatingPluginItemEntry) obj, ((java.lang.Float) obj2).floatValue(), ((java.lang.Float) obj3).floatValue());
            }
        }, new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda18
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.openFolderPopup$lambda$46(this.f$0, ((java.lang.Float) obj).floatValue(), ((java.lang.Float) obj2).floatValue());
            }
        }, new kotlin.jvm.functions.Function3() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda19
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
                return com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.openFolderPopup$lambda$47(this.f$0, ((java.lang.Float) obj).floatValue(), ((java.lang.Float) obj2).floatValue(), ((java.lang.Boolean) obj3).booleanValue());
            }
        });
        this.openPopupBackdrop = frameLayout;
        this.openPopupCard = floatingFolderPopupCardView;
        frameLayout.addView(floatingFolderPopupCardView, new android.widget.FrameLayout.LayoutParams(floatingFolderPopupCardView.fpPreferredSpanPx(((java.lang.Number) fpLiveViewportDimPx().component1()).intValue(), listFpLiveMembersOf.size(), iResolvedMemberButtonSizePx$common), -2, 51));
        this.container.addView(frameLayout, new android.widget.FrameLayout.LayoutParams(-1, -1));
        fpPosEnterPopupTile(str);
        floatingFolderPopupCardView.setAlpha(0.0f);
        floatingFolderPopupCardView.setScaleX(0.88f);
        floatingFolderPopupCardView.setScaleY(0.88f);
        floatingFolderPopupCardView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        floatingFolderPopupCardView.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.openFolderPopup$lambda$48(this.f$0, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit openFolderPopup$lambda$42(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator) {
        carPlayFloatingFolderCoordinator.fpShutEnterFolder();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit openFolderPopup$lambda$43(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator, java.lang.String str) {
        carPlayFloatingFolderCoordinator.fpPresentRenameFolderModal(str);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit openFolderPopup$lambda$44(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator, com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(floatingPluginItemEntry, "item");
        carPlayFloatingFolderCoordinator.fpProcessFolderEntryClick(floatingPluginItemEntry);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit openFolderPopup$lambda$45(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator, java.lang.String str, com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry, float f, float f2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(floatingPluginItemEntry, "item");
        carPlayFloatingFolderCoordinator.fpLaunchDragOutFromFolder(str, floatingPluginItemEntry, f, f2);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit openFolderPopup$lambda$46(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator, float f, float f2) {
        carPlayFloatingFolderCoordinator.fpOpMoveDragOutFromFolder(f, f2);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final kotlin.Unit openFolderPopup$lambda$47(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator, float f, float f2, boolean z) throws org.json.JSONException, kotlin.NoWhenBranchMatchedException {
        carPlayFloatingFolderCoordinator.fpOpFinishDragOutFromFolder(f, f2, z);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openFolderPopup$lambda$48(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator, java.lang.String str) {
        if (carPlayFloatingFolderCoordinator.destroyed || !kotlin.jvm.internal.Intrinsics.areEqual(carPlayFloatingFolderCoordinator.openFolderId, str)) {
            return;
        }
        carPlayFloatingFolderCoordinator.fpPosEnterPopupTile(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpShutEnterFolder() {
        java.lang.Object obj;
        android.view.ViewPropertyAnimator viewPropertyAnimatorAnimate;
        java.lang.String str = this.openFolderId;
        if (str == null) {
            return;
        }
        this.openFolderId = null;
        fpPurgeDragOutGhost();
        fpPurgeHoverDest();
        com.shilapi.xcertplay.FloatingFolderPopupCardView floatingFolderPopupCardView = this.openPopupCard;
        if (floatingFolderPopupCardView != null && (viewPropertyAnimatorAnimate = floatingFolderPopupCardView.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        this.openPopupCard = null;
        android.widget.FrameLayout frameLayout = this.openPopupBackdrop;
        if (frameLayout != null) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator = this;
                this.container.removeView(frameLayout);
                obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            kotlin.Result.box-impl(obj);
        }
        this.openPopupBackdrop = null;
        if (this.destroyed || !this.sessionVisible) {
            return;
        }
        com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView = this.folderButtons.get(str);
        if (floatingFolderButtonView != null) {
            floatingFolderButtonView.setVisibility(0);
        }
        com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView2 = this.folderButtons.get(str);
        if (floatingFolderButtonView2 != null) {
            floatingFolderButtonView2.invalidate();
        }
    }

    private final void fpProcessFolderEntryClick(com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry) {
        boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(floatingPluginItemEntry.getItemId(), com.shilapi.xcertplay.media.HotUpdateExtensions.ID_CAR_DSP_EQ);
        if (!zAreEqual) {
            fpShutEnterFolder();
            floatingPluginItemEntry.fpFetchLayerWidget().bringToFront();
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator = this;
            kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(floatingPluginItemEntry.fpFetchCtrlWidget().performClick()));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (zAreEqual) {
            this.uiHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.fpOpInvalidateFolderThumbnails();
                }
            });
            this.uiHandler.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.fpOpInvalidateFolderThumbnails();
                }
            }, 120L);
        } else {
            this.uiHandler.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.handleFolderItemClick$lambda$54(this.f$0);
                }
            }, 80L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleFolderItemClick$lambda$54(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator) {
        if (carPlayFloatingFolderCoordinator.destroyed) {
            return;
        }
        carPlayFloatingFolderCoordinator.fpOpEnforceFolderMemberSuppression();
        carPlayFloatingFolderCoordinator.fpOpInvalidateFolderThumbnails();
    }

    private final void fpLaunchDragOutFromFolder(java.lang.String str, com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry, float f, float f2) {
        fpPurgeDragOutGhost();
        this.dragOutItemId = floatingPluginItemEntry.getItemId();
        this.dragOutSourceFolderId = str;
        int iFpResolvedFolderCtrlDimPx = fpResolvedFolderCtrlDimPx();
        com.shilapi.xcertplay.FloatingDragGhostView floatingDragGhostView = new com.shilapi.xcertplay.FloatingDragGhostView(this.activity, floatingPluginItemEntry.fpFetchCtrlWidget(), iFpResolvedFolderCtrlDimPx);
        this.dragOutGhost = floatingDragGhostView;
        kotlin.Pair<java.lang.Float, java.lang.Float> pairFpPlainToContainerCoords = fpPlainToContainerCoords(f, f2);
        float fFloatValue = ((java.lang.Number) pairFpPlainToContainerCoords.component1()).floatValue();
        float fFloatValue2 = ((java.lang.Number) pairFpPlainToContainerCoords.component2()).floatValue();
        float f3 = iFpResolvedFolderCtrlDimPx / 2.0f;
        int iRoundToInt = kotlin.math.MathKt.roundToInt(fFloatValue - f3);
        int iRoundToInt2 = kotlin.math.MathKt.roundToInt(fFloatValue2 - f3);
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(iFpResolvedFolderCtrlDimPx, iFpResolvedFolderCtrlDimPx, 51);
        layoutParams.leftMargin = iRoundToInt;
        layoutParams.topMargin = iRoundToInt2;
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        this.container.addView(floatingDragGhostView, layoutParams);
        floatingDragGhostView.bringToFront();
        floatingDragGhostView.setScaleX(1.12f);
        floatingDragGhostView.setScaleY(1.12f);
        com.shilapi.xcertplay.FloatingFolderPopupCardView floatingFolderPopupCardView = this.openPopupCard;
        if (floatingFolderPopupCardView != null) {
            floatingFolderPopupCardView.fpAssignDraggingOutHint(true, false);
        }
    }

    private final void fpOpMoveDragOutFromFolder(float f, float f2) {
        java.lang.String str;
        com.shilapi.xcertplay.FloatingDragGhostView floatingDragGhostView = this.dragOutGhost;
        if (floatingDragGhostView == null || (str = this.dragOutItemId) == null) {
            return;
        }
        java.lang.String str2 = this.dragOutSourceFolderId;
        kotlin.Pair<java.lang.Float, java.lang.Float> pairFpPlainToContainerCoords = fpPlainToContainerCoords(f, f2);
        float fFloatValue = ((java.lang.Number) pairFpPlainToContainerCoords.component1()).floatValue();
        float fFloatValue2 = ((java.lang.Number) pairFpPlainToContainerCoords.component2()).floatValue();
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(floatingDragGhostView.getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : fpResolvedFolderCtrlDimPx();
        kotlin.Pair<java.lang.Integer, java.lang.Integer> pairFpLiveViewportDimPx = fpLiveViewportDimPx();
        float f3 = iIntValue / 2.0f;
        fpCommitAbsoluteWidgetRect(floatingDragGhostView, iIntValue, iIntValue, kotlin.ranges.RangesKt.coerceIn(kotlin.math.MathKt.roundToInt(fFloatValue - f3), 0, kotlin.ranges.RangesKt.coerceAtLeast(((java.lang.Number) pairFpLiveViewportDimPx.component1()).intValue() - iIntValue, 0)), kotlin.ranges.RangesKt.coerceIn(kotlin.math.MathKt.roundToInt(fFloatValue2 - f3), 0, kotlin.ranges.RangesKt.coerceAtLeast(((java.lang.Number) pairFpLiveViewportDimPx.component2()).intValue() - iIntValue, 0)));
        com.shilapi.xcertplay.FloatingFolderPopupCardView floatingFolderPopupCardView = this.openPopupCard;
        boolean z = floatingFolderPopupCardView == null || !fpVerifyPointInsideWidgetInContainer(floatingFolderPopupCardView, fFloatValue, fFloatValue2);
        if (floatingFolderPopupCardView != null) {
            floatingFolderPopupCardView.fpAssignDraggingOutHint(true, z);
        }
        if (floatingFolderPopupCardView != null) {
            floatingFolderPopupCardView.setAlpha(z ? 0.28f : 1.0f);
        }
        if (z) {
            fpPatchCombineHoverForDrag(fFloatValue, fFloatValue2, str, str2, false);
        } else {
            fpPurgeHoverDest();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpOpFinishDragOutFromFolder(float f, float f2, boolean z) throws org.json.JSONException, kotlin.NoWhenBranchMatchedException {
        java.lang.String str = this.dragOutItemId;
        com.shilapi.xcertplay.FloatingFolderPopupCardView floatingFolderPopupCardView = this.openPopupCard;
        kotlin.Pair<java.lang.Float, java.lang.Float> pairFpPlainToContainerCoords = fpPlainToContainerCoords(f, f2);
        boolean z2 = z && str != null && (floatingFolderPopupCardView == null || !fpVerifyPointInsideWidgetInContainer(floatingFolderPopupCardView, ((java.lang.Number) pairFpPlainToContainerCoords.component1()).floatValue(), ((java.lang.Number) pairFpPlainToContainerCoords.component2()).floatValue()));
        com.shilapi.xcertplay.FolderDropTarget folderDropTarget = (z2 && this.hoverMergeReady) ? this.activeHoverTarget : null;
        fpPurgeDragOutGhost();
        fpPurgeHoverDest();
        if (floatingFolderPopupCardView != null) {
            floatingFolderPopupCardView.setAlpha(1.0f);
        }
        if (floatingFolderPopupCardView != null) {
            floatingFolderPopupCardView.fpAssignDraggingOutHint(false, false);
        }
        if (z2 && str != null) {
            fpShutEnterFolder();
            if (folderDropTarget != null) {
                com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry = this.entries.get(str);
                if (floatingPluginItemEntry != null) {
                    fpCommitStandaloneCombine(floatingPluginItemEntry, folderDropTarget);
                    return;
                }
                return;
            }
            this.store.fpDropEntryFromFolder(str, true);
            com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry2 = this.entries.get(str);
            if (floatingPluginItemEntry2 != null && floatingPluginItemEntry2.fpFetchLayerWidget().getVisibility() != 8 && !floatingPluginItemEntry2.fpVerifyLayerWide()) {
                floatingPluginItemEntry2.fpFetchCtrlWidget().setVisibility(0);
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator = this;
                kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(this.container.performHapticFeedback(4)));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            this.requestHostRelayout.invoke();
        }
    }

    private final void fpPurgeDragOutGhost() {
        java.lang.Object obj;
        this.dragOutItemId = null;
        this.dragOutSourceFolderId = null;
        com.shilapi.xcertplay.FloatingDragGhostView floatingDragGhostView = this.dragOutGhost;
        if (floatingDragGhostView != null) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator = this;
                this.container.removeView(floatingDragGhostView);
                obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            kotlin.Result.box-impl(obj);
        }
        this.dragOutGhost = null;
    }

    /* JADX INFO: renamed from: getActivePopupCardForTest$common, reason: from getter */
    public final com.shilapi.xcertplay.FloatingFolderPopupCardView getOpenPopupCard() {
        return this.openPopupCard;
    }

    private final void fpPresentRenameFolderModal(final java.lang.String str) {
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordFpFolderByUid;
        java.util.List listListOf;
        if (this.activity.isFinishing() || this.activity.isDestroyed() || (floatingFolderRecordFpFolderByUid = this.store.fpFolderByUid(str)) == null) {
            return;
        }
        boolean zFpOpFolderUiChinese = com.shilapi.xcertplay.CarPlayFloatingFolderStoreKt.fpOpFolderUiChinese(this.activity);
        boolean z = this.nightMode;
        com.shilapi.xcertplay.FolderUiScaler folderUiScaler = new com.shilapi.xcertplay.FolderUiScaler(this.activity);
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this.activity);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinatorKt.fpFolderGlassTileDrawable(folderUiScaler.dpF(20.0f), kotlin.ranges.RangesKt.coerceAtLeast(folderUiScaler.dpF(1.0f), 1.0f), z));
        linearLayout.setPadding(folderUiScaler.dp(18), folderUiScaler.dp(14), folderUiScaler.dp(18), folderUiScaler.dp(14));
        android.widget.TextView textView = new android.widget.TextView(this.activity);
        textView.setText(zFpOpFolderUiChinese ? "重命名文件夹" : "Rename Folder");
        int i = 0;
        textView.setTextSize(0, folderUiScaler.spPx(16.0f));
        textView.setTextColor(z ? -1117191 : -14932944);
        textView.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 1));
        linearLayout.addView(textView);
        java.lang.String strFpLocateFolderPanelTag = com.shilapi.xcertplay.CarPlayFloatingFolderStoreKt.fpLocateFolderPanelTag(floatingFolderRecordFpFolderByUid, zFpOpFolderUiChinese);
        final android.widget.EditText editText = new android.widget.EditText(this.activity);
        editText.setText(strFpLocateFolderPanelTag);
        editText.setSelection(editText.getText().length());
        editText.setHint(com.shilapi.xcertplay.CarPlayFloatingFolderStoreKt.fpSuggestFolderBaseTag(floatingFolderRecordFpFolderByUid.getItems(), zFpOpFolderUiChinese));
        editText.setHintTextColor(z ? -8681579 : -7694426);
        editText.setTextColor(z ? -1117191 : -14932944);
        editText.setTextSize(0, folderUiScaler.spPx(14.0f));
        editText.setInputType(1);
        editText.setSingleLine(true);
        int i2 = 16;
        editText.setFilters(new android.text.InputFilter.LengthFilter[]{new android.text.InputFilter.LengthFilter(16)});
        editText.setPadding(folderUiScaler.dp(12), folderUiScaler.dp(9), folderUiScaler.dp(12), folderUiScaler.dp(9));
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
        gradientDrawable.setColor(z ? 1426722324 : -922746881);
        gradientDrawable.setCornerRadius(folderUiScaler.dpF(10.0f));
        gradientDrawable.setStroke(kotlin.ranges.RangesKt.coerceAtLeast(folderUiScaler.dp(1), 1), z ? 1255452039 : 1435915304);
        editText.setBackground(gradientDrawable);
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = folderUiScaler.dp(12);
        layoutParams.bottomMargin = folderUiScaler.dp(10);
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayout.addView(editText, layoutParams);
        if (zFpOpFolderUiChinese) {
            listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"快捷工具", "影音娱乐", "行车工具", "扩展工具"});
        } else {
            listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"Shortcuts", "Media", "Driving", "Tools"});
        }
        android.widget.LinearLayout linearLayout2 = new android.widget.LinearLayout(this.activity);
        linearLayout2.setOrientation(1);
        int i3 = 0;
        while (true) {
            if (i3 >= 2) {
                break;
            }
            android.widget.LinearLayout linearLayout3 = new android.widget.LinearLayout(this.activity);
            linearLayout3.setOrientation(i);
            linearLayout3.setGravity(i2);
            int i4 = i;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                final java.lang.String str2 = (java.lang.String) listListOf.get((i3 * 2) + i4);
                android.widget.TextView textView2 = new android.widget.TextView(this.activity);
                textView2.setText(str2);
                textView2.setGravity(17);
                boolean z2 = zFpOpFolderUiChinese;
                textView2.setTextSize(0, folderUiScaler.spPx(12.5f));
                textView2.setTextColor(z ? -996961 : -7648480);
                textView2.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 1));
                int i6 = i4;
                java.util.List list = listListOf;
                int i7 = i3;
                textView2.setPadding(folderUiScaler.dp(10), folderUiScaler.dp(8), folderUiScaler.dp(10), folderUiScaler.dp(8));
                android.graphics.drawable.GradientDrawable gradientDrawable2 = new android.graphics.drawable.GradientDrawable();
                gradientDrawable2.setColor(z ? 718581127 : 583436885);
                gradientDrawable2.setCornerRadius(folderUiScaler.dpF(9.0f));
                gradientDrawable2.setStroke(kotlin.ranges.RangesKt.coerceAtLeast(folderUiScaler.dp(1), 1), z ? 987016583 : 949376040);
                textView2.setBackground(gradientDrawable2);
                textView2.setClickable(true);
                textView2.setFocusable(true);
                textView2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(android.view.View view) {
                        com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.showRenameFolderDialog$lambda$70$lambda$69(editText, str2, view);
                    }
                });
                android.widget.TextView textView3 = textView2;
                android.widget.LinearLayout.LayoutParams layoutParams2 = new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f);
                if (i6 > 0) {
                    layoutParams2.setMarginStart(folderUiScaler.dp(8));
                }
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                linearLayout3.addView(textView3, layoutParams2);
                i4 = i6 + 1;
                zFpOpFolderUiChinese = z2;
                listListOf = list;
                i3 = i7;
            }
            boolean z3 = zFpOpFolderUiChinese;
            java.util.List list2 = listListOf;
            int i8 = i3;
            android.widget.LinearLayout linearLayout4 = linearLayout3;
            android.widget.LinearLayout.LayoutParams layoutParams3 = new android.widget.LinearLayout.LayoutParams(-1, -2);
            if (i8 > 0) {
                layoutParams3.topMargin = folderUiScaler.dp(8);
            }
            kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
            linearLayout2.addView(linearLayout4, layoutParams3);
            i3 = i8 + 1;
            zFpOpFolderUiChinese = z3;
            listListOf = list2;
            i2 = 16;
            i = 0;
        }
        boolean z4 = zFpOpFolderUiChinese;
        android.widget.LinearLayout.LayoutParams layoutParams4 = new android.widget.LinearLayout.LayoutParams(-1, -2);
        layoutParams4.bottomMargin = folderUiScaler.dp(14);
        kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
        linearLayout.addView(linearLayout2, layoutParams4);
        android.widget.TextView textViewFpCraftModalPill = fpCraftModalPill(folderUiScaler, z4 ? "恢复自动命名" : "Auto", false, z);
        android.widget.TextView textViewFpCraftModalPill2 = fpCraftModalPill(folderUiScaler, z4 ? "取消" : "Cancel", false, z);
        android.widget.TextView textViewFpCraftModalPill3 = fpCraftModalPill(folderUiScaler, z4 ? "保存" : "Save", true, z);
        android.widget.LinearLayout linearLayout5 = new android.widget.LinearLayout(this.activity);
        linearLayout5.setOrientation(0);
        linearLayout5.setGravity(16);
        linearLayout5.addView(textViewFpCraftModalPill, new android.widget.LinearLayout.LayoutParams(-2, -2));
        linearLayout5.addView(new android.view.View(this.activity), new android.widget.LinearLayout.LayoutParams(0, 1, 1.0f));
        android.widget.LinearLayout.LayoutParams layoutParams5 = new android.widget.LinearLayout.LayoutParams(-2, -2);
        layoutParams5.setMarginEnd(folderUiScaler.dp(10));
        kotlin.Unit unit5 = kotlin.Unit.INSTANCE;
        linearLayout5.addView(textViewFpCraftModalPill2, layoutParams5);
        linearLayout5.addView(textViewFpCraftModalPill3, new android.widget.LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(linearLayout5, new android.widget.LinearLayout.LayoutParams(-1, -2));
        final android.app.Dialog dialog = new android.app.Dialog(this.activity);
        dialog.requestWindowFeature(1);
        dialog.setContentView(linearLayout);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        android.view.Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
            float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(this.activity.getResources().getDisplayMetrics().widthPixels, com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel.LONG_BUTTON);
            int iRoundToInt = kotlin.math.MathKt.roundToInt(0.9f * fCoerceAtLeast);
            window.setLayout(kotlin.ranges.RangesKt.coerceIn(kotlin.math.MathKt.roundToInt(fCoerceAtLeast * 0.46f), java.lang.Math.min(folderUiScaler.dp(com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel.LONG_BUTTON), iRoundToInt), iRoundToInt), -2);
            window.addFlags(2);
            window.setDimAmount(z ? 0.52f : 0.32f);
        }
        textViewFpCraftModalPill.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) throws org.json.JSONException {
                com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.showRenameFolderDialog$lambda$78(this.f$0, str, dialog, view);
            }
        });
        textViewFpCraftModalPill2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                dialog.dismiss();
            }
        });
        textViewFpCraftModalPill3.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) throws org.json.JSONException {
                com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator.showRenameFolderDialog$lambda$80(this.f$0, str, editText, dialog, view);
            }
        });
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator = this;
            dialog.show();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRenameFolderDialog$lambda$70$lambda$69(android.widget.EditText editText, java.lang.String str, android.view.View view) {
        editText.setText(str);
        editText.setSelection(str.length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRenameFolderDialog$lambda$78(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator, java.lang.String str, android.app.Dialog dialog, android.view.View view) throws org.json.JSONException {
        carPlayFloatingFolderCoordinator.store.fpOpRenameFolder(str, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO);
        carPlayFloatingFolderCoordinator.fpSyncEnterPopupHeading(str);
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRenameFolderDialog$lambda$80(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator, java.lang.String str, android.widget.EditText editText, android.app.Dialog dialog, android.view.View view) throws org.json.JSONException {
        com.shilapi.xcertplay.CarPlayFloatingFolderStore carPlayFloatingFolderStore = carPlayFloatingFolderCoordinator.store;
        android.text.Editable text = editText.getText();
        java.lang.String string = text != null ? text.toString() : null;
        if (string == null) {
            string = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        carPlayFloatingFolderStore.fpOpRenameFolder(str, string);
        carPlayFloatingFolderCoordinator.fpSyncEnterPopupHeading(str);
        dialog.dismiss();
    }

    private final void fpSyncEnterPopupHeading(java.lang.String str) {
        com.shilapi.xcertplay.FloatingFolderPopupCardView floatingFolderPopupCardView;
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordFpFolderByUid = this.store.fpFolderByUid(str);
        if (floatingFolderRecordFpFolderByUid == null) {
            return;
        }
        java.util.List<com.shilapi.xcertplay.FloatingPluginItemEntry> listFpLiveMembersOf = fpLiveMembersOf(floatingFolderRecordFpFolderByUid);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.openFolderId, str) || (floatingFolderPopupCardView = this.openPopupCard) == null) {
            return;
        }
        floatingFolderPopupCardView.updateState(floatingFolderRecordFpFolderByUid, listFpLiveMembersOf, this.nightMode, resolvedMemberButtonSizePx$common(listFpLiveMembersOf));
    }

    private final android.widget.TextView fpCraftModalPill(com.shilapi.xcertplay.FolderUiScaler folderUiScaler, java.lang.String str, boolean z, boolean z2) {
        int i;
        int[] iArr;
        android.graphics.drawable.GradientDrawable gradientDrawable;
        android.widget.TextView textView = new android.widget.TextView(this.activity);
        textView.setText(str);
        textView.setGravity(17);
        textView.setTextSize(0, folderUiScaler.spPx(13.0f));
        if (z) {
            i = -12899037;
        } else {
            i = z2 ? -1117191 : -14932944;
        }
        textView.setTextColor(i);
        textView.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 1));
        textView.setPadding(folderUiScaler.dp(15), folderUiScaler.dp(8), folderUiScaler.dp(15), folderUiScaler.dp(8));
        if (z) {
            android.graphics.drawable.GradientDrawable gradientDrawable2 = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TL_BR, new int[]{-996961, -1658752, -2383762});
            gradientDrawable2.setCornerRadius(folderUiScaler.dpF(10.0f));
            gradientDrawable2.setStroke(kotlin.ranges.RangesKt.coerceAtLeast(folderUiScaler.dp(1), 1), 1509941951);
            gradientDrawable = gradientDrawable2;
        } else {
            android.graphics.drawable.GradientDrawable.Orientation orientation = android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM;
            if (z2) {
                iArr = new int[]{-701877699, -702470094};
            } else {
                iArr = new int[]{-553648129, -991170314};
            }
            android.graphics.drawable.GradientDrawable gradientDrawable3 = new android.graphics.drawable.GradientDrawable(orientation, iArr);
            gradientDrawable3.setCornerRadius(folderUiScaler.dpF(10.0f));
            gradientDrawable3.setStroke(kotlin.ranges.RangesKt.coerceAtLeast(folderUiScaler.dp(1), 1), z2 ? 517268468 : 814325944);
            gradientDrawable = gradientDrawable3;
        }
        textView.setBackground(gradientDrawable);
        textView.setClickable(true);
        textView.setFocusable(true);
        return textView;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005a A[PHI: r5
      0x005a: PHI (r5v12 java.lang.Integer) = (r5v3 java.lang.Integer), (r5v6 java.lang.Integer) binds: [B:15:0x0058, B:21:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    private final void fpPosEnterPopupTile(java.lang.String str) {
        com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView;
        int iDp;
        int iRoundToInt;
        int iRoundToInt2;
        com.shilapi.xcertplay.FloatingFolderPopupCardView floatingFolderPopupCardView = this.openPopupCard;
        if (floatingFolderPopupCardView == null || (floatingFolderButtonView = this.folderButtons.get(str)) == null) {
            return;
        }
        kotlin.Pair<java.lang.Integer, java.lang.Integer> pairFpLiveViewportDimPx = fpLiveViewportDimPx();
        int iIntValue = ((java.lang.Number) pairFpLiveViewportDimPx.component1()).intValue();
        int iIntValue2 = ((java.lang.Number) pairFpLiveViewportDimPx.component2()).intValue();
        com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecordFpFolderByUid = this.store.fpFolderByUid(str);
        if (floatingFolderRecordFpFolderByUid == null) {
            return;
        }
        java.util.List<com.shilapi.xcertplay.FloatingPluginItemEntry> listFpLiveMembersOf = fpLiveMembersOf(floatingFolderRecordFpFolderByUid);
        int iFpPreferredSpanPx = floatingFolderPopupCardView.fpPreferredSpanPx(iIntValue, listFpLiveMembersOf.size(), resolvedMemberButtonSizePx$common(listFpLiveMembersOf));
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(floatingFolderPopupCardView.getHeight());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iDp = numValueOf.intValue();
        } else {
            numValueOf = java.lang.Integer.valueOf(floatingFolderPopupCardView.getMeasuredHeight());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iDp = numValueOf.intValue();
            } else {
                iDp = dp(260);
            }
        }
        android.graphics.RectF rectFFpCtrlRectInContainer = fpCtrlRectInContainer(floatingFolderButtonView);
        int iDp2 = dp(12);
        int iDp3 = dp(12);
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast((iIntValue - iFpPreferredSpanPx) - iDp2, iDp2);
        int iCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast((iIntValue2 - iDp) - iDp2, iDp2);
        if (this.dockEdge == 80 && floatingFolderRecordFpFolderByUid.fpFetchCustomPos() == null) {
            iRoundToInt = kotlin.math.MathKt.roundToInt(rectFFpCtrlRectInContainer.centerX() - (iFpPreferredSpanPx / 2.0f));
        } else if (rectFFpCtrlRectInContainer.centerX() > iIntValue / 2.0f) {
            iRoundToInt = kotlin.math.MathKt.roundToInt((rectFFpCtrlRectInContainer.left - iFpPreferredSpanPx) - iDp3);
        } else {
            iRoundToInt = kotlin.math.MathKt.roundToInt(rectFFpCtrlRectInContainer.right + iDp3);
        }
        if (this.dockEdge == 80 && floatingFolderRecordFpFolderByUid.fpFetchCustomPos() == null) {
            iRoundToInt2 = kotlin.math.MathKt.roundToInt((rectFFpCtrlRectInContainer.top - iDp) - iDp3);
        } else {
            iRoundToInt2 = kotlin.math.MathKt.roundToInt(rectFFpCtrlRectInContainer.centerY() - (iDp / 2.0f));
        }
        android.view.ViewGroup.LayoutParams layoutParams = floatingFolderPopupCardView.getLayoutParams();
        android.widget.FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof android.widget.FrameLayout.LayoutParams ? (android.widget.FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn(iRoundToInt, iDp2, iCoerceAtLeast);
        int iCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(iRoundToInt2, iDp2, iCoerceAtLeast2);
        if (layoutParams2.width == iFpPreferredSpanPx && layoutParams2.leftMargin == iCoerceIn && layoutParams2.topMargin == iCoerceIn2) {
            return;
        }
        layoutParams2.width = iFpPreferredSpanPx;
        layoutParams2.leftMargin = iCoerceIn;
        layoutParams2.topMargin = iCoerceIn2;
        floatingFolderPopupCardView.setLayoutParams(layoutParams2);
    }

    private final int fpResolvedFolderCtrlDimPx() {
        int i = this.dockButtonSizePx;
        if (i > 0) {
            return i;
        }
        return dp(this.dockEdge == 80 ? 74 : 70);
    }

    public final int resolvedMemberButtonSizePx$common(java.util.List<com.shilapi.xcertplay.FloatingPluginItemEntry> members) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(members, "members");
        java.util.Iterator<T> it = members.iterator();
        java.lang.Integer num = null;
        if (it.hasNext()) {
            com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry = (com.shilapi.xcertplay.FloatingPluginItemEntry) it.next();
            java.lang.Integer numValueOf = java.lang.Integer.valueOf(floatingPluginItemEntry.fpFetchCtrlWidget().getWidth());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                android.view.ViewGroup.LayoutParams layoutParams = floatingPluginItemEntry.fpFetchCtrlWidget().getLayoutParams();
                iIntValue = layoutParams != null ? layoutParams.width : 0;
            }
            java.lang.Integer numValueOf2 = java.lang.Integer.valueOf(floatingPluginItemEntry.fpFetchCtrlWidget().getHeight());
            if (numValueOf2.intValue() <= 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                iIntValue2 = numValueOf2.intValue();
            } else {
                android.view.ViewGroup.LayoutParams layoutParams2 = floatingPluginItemEntry.fpFetchCtrlWidget().getLayoutParams();
                iIntValue2 = layoutParams2 != null ? layoutParams2.height : 0;
            }
            java.lang.Integer numValueOf3 = java.lang.Integer.valueOf(java.lang.Math.max(iIntValue, iIntValue2));
            while (it.hasNext()) {
                com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry2 = (com.shilapi.xcertplay.FloatingPluginItemEntry) it.next();
                java.lang.Integer numValueOf4 = java.lang.Integer.valueOf(floatingPluginItemEntry2.fpFetchCtrlWidget().getWidth());
                if (numValueOf4.intValue() <= 0) {
                    numValueOf4 = null;
                }
                if (numValueOf4 != null) {
                    iIntValue3 = numValueOf4.intValue();
                } else {
                    android.view.ViewGroup.LayoutParams layoutParams3 = floatingPluginItemEntry2.fpFetchCtrlWidget().getLayoutParams();
                    iIntValue3 = layoutParams3 != null ? layoutParams3.width : 0;
                }
                java.lang.Integer numValueOf5 = java.lang.Integer.valueOf(floatingPluginItemEntry2.fpFetchCtrlWidget().getHeight());
                if (numValueOf5.intValue() <= 0) {
                    numValueOf5 = null;
                }
                if (numValueOf5 != null) {
                    iIntValue4 = numValueOf5.intValue();
                } else {
                    android.view.ViewGroup.LayoutParams layoutParams4 = floatingPluginItemEntry2.fpFetchCtrlWidget().getLayoutParams();
                    iIntValue4 = layoutParams4 != null ? layoutParams4.height : 0;
                }
                java.lang.Integer numValueOf6 = java.lang.Integer.valueOf(java.lang.Math.max(iIntValue3, iIntValue4));
                if (numValueOf3.compareTo(numValueOf6) < 0) {
                    numValueOf3 = numValueOf6;
                }
            }
            num = numValueOf3;
        }
        java.lang.Integer num2 = num;
        return kotlin.ranges.RangesKt.coerceAtLeast(java.lang.Math.max(num2 != null ? num2.intValue() : 0, fpResolvedFolderCtrlDimPx()), dp(48));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0022 A[PHI: r1
      0x0022: PHI (r1v11 java.lang.Integer) = (r1v3 java.lang.Integer), (r1v6 java.lang.Integer) binds: [B:6:0x0020, B:12:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    private final kotlin.Pair<java.lang.Integer, java.lang.Integer> fpLiveViewportDimPx() {
        int iIntValue;
        int iIntValue2;
        android.util.DisplayMetrics displayMetrics = this.activity.getResources().getDisplayMetrics();
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(this.container.getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            numValueOf = java.lang.Integer.valueOf(this.viewportW);
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = displayMetrics.widthPixels;
            }
        }
        java.lang.Integer numValueOf2 = java.lang.Integer.valueOf(this.container.getHeight());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            iIntValue2 = numValueOf2.intValue();
        } else {
            java.lang.Integer numValueOf3 = java.lang.Integer.valueOf(this.viewportH);
            java.lang.Integer num = numValueOf3.intValue() > 0 ? numValueOf3 : null;
            iIntValue2 = num != null ? num.intValue() : displayMetrics.heightPixels;
        }
        return kotlin.TuplesKt.to(java.lang.Integer.valueOf(iIntValue), java.lang.Integer.valueOf(iIntValue2));
    }

    private final kotlin.Pair<java.lang.Integer, java.lang.Integer> fpDeriveFolderCtrlTopLh(com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecord, int i, int i2, int i3) {
        com.shilapi.xcertplay.RememberedFolderPosition rememberedFolderPositionFpFetchCustomPos = floatingFolderRecord.fpFetchCustomPos();
        if (rememberedFolderPositionFpFetchCustomPos != null) {
            return com.shilapi.xcertplay.CarPlayFloatingFolderStoreKt.fpLocateRememberedFolderPos(rememberedFolderPositionFpFetchCustomPos, i, i2, i3, i3);
        }
        int iDp = dp(4);
        java.lang.Integer num = this.assignedDockOffsets.get(floatingFolderRecord.getId());
        int iIntValue = num != null ? num.intValue() : dp(129);
        int iDp2 = this.dockEdgeInsetPx;
        if (iDp2 <= 0) {
            iDp2 = this.dockEdge == 80 ? dp(98) : dp(16);
        }
        int i4 = this.dockEdge;
        if (i4 == 5) {
            int i5 = i - i3;
            return kotlin.TuplesKt.to(java.lang.Integer.valueOf(kotlin.ranges.RangesKt.coerceAtLeast(i5 - kotlin.ranges.RangesKt.coerceIn(iDp2, iDp, kotlin.ranges.RangesKt.coerceAtLeast(i5 - iDp, iDp)), 0)), java.lang.Integer.valueOf(kotlin.ranges.RangesKt.coerceIn(iIntValue, 0, kotlin.ranges.RangesKt.coerceAtLeast(i2 - i3, 0))));
        }
        if (i4 == 80) {
            int i6 = i - i3;
            int iCoerceIn = kotlin.ranges.RangesKt.coerceIn(iIntValue, 0, kotlin.ranges.RangesKt.coerceAtLeast(i6, 0));
            int i7 = i2 - i3;
            int iCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(iDp2, iDp, kotlin.ranges.RangesKt.coerceAtLeast(i7 - iDp, iDp));
            if (this.rightHandDrive && i > 0) {
                iCoerceIn = kotlin.ranges.RangesKt.coerceAtLeast(i6 - iCoerceIn, 0);
            }
            return kotlin.TuplesKt.to(java.lang.Integer.valueOf(iCoerceIn), java.lang.Integer.valueOf(kotlin.ranges.RangesKt.coerceAtLeast(i7 - iCoerceIn2, 0)));
        }
        return kotlin.TuplesKt.to(java.lang.Integer.valueOf(kotlin.ranges.RangesKt.coerceIn(iDp2, iDp, kotlin.ranges.RangesKt.coerceAtLeast((i - i3) - iDp, iDp))), java.lang.Integer.valueOf(kotlin.ranges.RangesKt.coerceIn(iIntValue, 0, kotlin.ranges.RangesKt.coerceAtLeast(i2 - i3, 0))));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    private final android.graphics.RectF fpCtrlRectInContainer(android.view.View view) {
        int iFpResolvedFolderCtrlDimPx;
        int iFpResolvedFolderCtrlDimPx2;
        float left = view.getLeft();
        float top = view.getTop();
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(view.getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iFpResolvedFolderCtrlDimPx = numValueOf.intValue();
        } else {
            android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                java.lang.Integer numValueOf2 = java.lang.Integer.valueOf(layoutParams.width);
                if (numValueOf2.intValue() <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    iFpResolvedFolderCtrlDimPx = numValueOf2.intValue();
                } else {
                    iFpResolvedFolderCtrlDimPx = fpResolvedFolderCtrlDimPx();
                }
            } else {
                iFpResolvedFolderCtrlDimPx = fpResolvedFolderCtrlDimPx();
            }
        }
        float f = iFpResolvedFolderCtrlDimPx;
        java.lang.Integer numValueOf3 = java.lang.Integer.valueOf(view.getHeight());
        if (numValueOf3.intValue() <= 0) {
            numValueOf3 = null;
        }
        if (numValueOf3 != null) {
            iFpResolvedFolderCtrlDimPx2 = numValueOf3.intValue();
        } else {
            android.view.ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                java.lang.Integer numValueOf4 = java.lang.Integer.valueOf(layoutParams2.height);
                if (numValueOf4.intValue() <= 0) {
                    numValueOf4 = null;
                }
                if (numValueOf4 != null) {
                    iFpResolvedFolderCtrlDimPx2 = numValueOf4.intValue();
                } else {
                    iFpResolvedFolderCtrlDimPx2 = fpResolvedFolderCtrlDimPx();
                }
            } else {
                iFpResolvedFolderCtrlDimPx2 = fpResolvedFolderCtrlDimPx();
            }
        }
        float f2 = iFpResolvedFolderCtrlDimPx2;
        android.view.ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        android.widget.FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof android.widget.FrameLayout.LayoutParams ? (android.widget.FrameLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null && layoutParams4.gravity == 51) {
            left = layoutParams4.leftMargin;
            top = layoutParams4.topMargin;
        }
        java.lang.Object parent = view.getParent();
        while ((parent instanceof android.view.View) && parent != this.container) {
            android.view.View view2 = (android.view.View) parent;
            left += view2.getLeft();
            top += view2.getTop();
            parent = view2.getParent();
        }
        return new android.graphics.RectF(left, top, f + left, f2 + top);
    }

    private final kotlin.Pair<java.lang.Float, java.lang.Float> fpPlainToContainerCoords(float f, float f2) {
        int[] iArr = new int[2];
        this.container.getLocationOnScreen(iArr);
        return kotlin.TuplesKt.to(java.lang.Float.valueOf(f - iArr[0]), java.lang.Float.valueOf(f2 - iArr[1]));
    }

    private final boolean fpVerifyPointInsideWidgetInContainer(android.view.View view, float f, float f2) {
        return fpCtrlRectInContainer(view).contains(f, f2);
    }

    private final void fpCommitAbsoluteWidgetRect(android.view.View view, int i, int i2, int i3, int i4) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        android.widget.FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof android.widget.FrameLayout.LayoutParams ? (android.widget.FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null && layoutParams2.width == i && layoutParams2.height == i2 && layoutParams2.gravity == 51 && layoutParams2.leftMargin == i3 && layoutParams2.topMargin == i4 && layoutParams2.rightMargin == 0 && layoutParams2.bottomMargin == 0) {
            return;
        }
        android.widget.FrameLayout.LayoutParams layoutParams3 = new android.widget.FrameLayout.LayoutParams(i, i2, 51);
        layoutParams3.leftMargin = i3;
        layoutParams3.topMargin = i4;
        layoutParams3.rightMargin = 0;
        layoutParams3.bottomMargin = 0;
        view.setLayoutParams(layoutParams3);
    }

    private final void fpDemoteFolderCtrlToBaseLayer(android.view.View view) {
        if (view.getParent() != this.container) {
            return;
        }
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator = this;
            this.container.removeView(view);
            this.container.addView(view, 0, layoutParams);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    private final void fpDropEveryFolderCtrlViews() {
        for (com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView : this.folderButtons.values()) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(floatingFolderButtonView, "next(...)");
            com.shilapi.xcertplay.FloatingFolderButtonView floatingFolderButtonView2 = floatingFolderButtonView;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.CarPlayFloatingFolderCoordinator carPlayFloatingFolderCoordinator = this;
                this.container.removeView(floatingFolderButtonView2);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
        this.folderButtons.clear();
    }

    /* JADX INFO: compiled from: CarPlayFloatingFolderCoordinator.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayFloatingFolderCoordinator$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "LONG_PRESS_DRAG_MS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MERGE_DWELL_MS", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
