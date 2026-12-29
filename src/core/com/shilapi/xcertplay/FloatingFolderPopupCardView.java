package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayFloatingFolderCoordinator.kt */
@kotlin.Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0000\u0018\u0000 ?2\u00020\u0001:\u0001?B¿\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f0\u0012\u0012\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u0014\u0012\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u0017\u0012\u001e\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\tH\u0000¢\u0006\u0002\b/J\u001e\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fJ,\u00104\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u00105\u001a\u00020\u00052\u0006\u00103\u001a\u00020\fJ\u0016\u00106\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005J\u0006\u00109\u001a\u00020\u000fJ\u001e\u0010:\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u00103\u001a\u00020\fH\u0002J\u0018\u0010;\u001a\u00020\u00012\u0006\u0010<\u001a\u00020\n2\u0006\u0010=\u001a\u00020\fH\u0002J\b\u0010>\u001a\u00020\u000fH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\u00020#X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020#X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u000e\u0010(\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010*\u001a\u0012\u0012\u0004\u0012\u00020,0+j\b\u0012\u0004\u0012\u00020,`-X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/shilapi/xcertplay/FloatingFolderPopupCardView;", "Landroid/widget/LinearLayout;", "activity", "Landroid/app/Activity;", "initialNight", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "folder", "Lcom/shilapi/xcertplay/FloatingFolderRecord;", "members", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/FloatingPluginItemEntry;", "initialIconSizePx", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onRequestClose", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onRequestRename", "onItemClick", "Lkotlin/Function1;", "onItemDragOutStart", "Lkotlin/Function3;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onItemDragOutMove", "Lkotlin/Function2;", "onItemDragOutEnd", "<init>", "(Landroid/app/Activity;ZLcom/shilapi/xcertplay/FloatingFolderRecord;Ljava/util/List;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V", com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE, "uiHandler", "Landroid/os/Handler;", "ui", "Lcom/shilapi/xcertplay/FolderUiScaler;", "night", "headerBar", "titleBtn", "Landroid/widget/TextView;", "getTitleBtn$common", "()Landroid/widget/TextView;", "closeBtn", "getCloseBtn$common", "gridContainer", "footerHint", "iconViews", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "currentIconViews", "currentIconViews$common", "preferredWidthPx", "viewportW", "itemCount", "memberIconSizePx", "updateState", "isNight", "setDraggingOutHint", "active", "outsideCard", "invalidateIcons", "rebuildGrid", "buildItemCell", "entry", "fallbackIconSizePx", "onDetachedFromWindow", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FloatingFolderPopupCardView extends android.widget.LinearLayout {
    private static final com.shilapi.xcertplay.FloatingFolderPopupCardView.Companion Companion = new com.shilapi.xcertplay.FloatingFolderPopupCardView.Companion(null);

    @java.lang.Deprecated
    public static final long DRAG_OUT_LONG_PRESS_MS = 320;
    private final android.app.Activity activity;
    private final android.widget.TextView closeBtn;
    private final android.widget.TextView footerHint;
    private final android.widget.LinearLayout gridContainer;
    private final android.widget.LinearLayout headerBar;
    private final java.util.ArrayList<android.view.View> iconViews;
    private boolean night;
    private final kotlin.jvm.functions.Function1<com.shilapi.xcertplay.FloatingPluginItemEntry, kotlin.Unit> onItemClick;
    private final kotlin.jvm.functions.Function3<java.lang.Float, java.lang.Float, java.lang.Boolean, kotlin.Unit> onItemDragOutEnd;
    private final kotlin.jvm.functions.Function2<java.lang.Float, java.lang.Float, kotlin.Unit> onItemDragOutMove;
    private final kotlin.jvm.functions.Function3<com.shilapi.xcertplay.FloatingPluginItemEntry, java.lang.Float, java.lang.Float, kotlin.Unit> onItemDragOutStart;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onRequestClose;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onRequestRename;
    private final android.widget.TextView titleBtn;
    private final com.shilapi.xcertplay.FolderUiScaler ui;
    private final android.os.Handler uiHandler;
    private final boolean zh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FloatingFolderPopupCardView(android.app.Activity activity, boolean z, com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecord, java.util.List<com.shilapi.xcertplay.FloatingPluginItemEntry> list, int i, kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.jvm.functions.Function0<kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.FloatingPluginItemEntry, kotlin.Unit> function2, kotlin.jvm.functions.Function3<? super com.shilapi.xcertplay.FloatingPluginItemEntry, ? super java.lang.Float, ? super java.lang.Float, kotlin.Unit> function3, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, kotlin.Unit> function4, kotlin.jvm.functions.Function3<? super java.lang.Float, ? super java.lang.Float, ? super java.lang.Boolean, kotlin.Unit> function5) {
        super(activity);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(floatingFolderRecord, "folder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "members");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "onRequestClose");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onRequestRename");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "onItemClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "onItemDragOutStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function4, "onItemDragOutMove");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function5, "onItemDragOutEnd");
        this.activity = activity;
        this.onRequestClose = function0;
        this.onRequestRename = function1;
        this.onItemClick = function2;
        this.onItemDragOutStart = function3;
        this.onItemDragOutMove = function4;
        this.onItemDragOutEnd = function5;
        boolean zFpOpFolderUiChinese = com.shilapi.xcertplay.CarPlayFloatingFolderStoreKt.fpOpFolderUiChinese(activity);
        this.zh = zFpOpFolderUiChinese;
        this.uiHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        com.shilapi.xcertplay.FolderUiScaler folderUiScaler = new com.shilapi.xcertplay.FolderUiScaler(activity);
        this.ui = folderUiScaler;
        this.night = z;
        this.iconViews = new java.util.ArrayList<>();
        setOrientation(1);
        setClipToOutline(true);
        setElevation(folderUiScaler.dpF(18.0f));
        setClickable(true);
        setFocusable(true);
        final android.widget.TextView textView = new android.widget.TextView(activity);
        textView.setGravity(8388627);
        textView.setTextSize(0, folderUiScaler.spPx(13.0f));
        textView.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 1));
        textView.setMaxLines(1);
        textView.setEllipsize(android.text.TextUtils.TruncateAt.END);
        textView.setPadding(folderUiScaler.dp(2), folderUiScaler.dp(3), folderUiScaler.dp(6), folderUiScaler.dp(3));
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.FloatingFolderPopupCardView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.shilapi.xcertplay.FloatingFolderPopupCardView.lambda$2$lambda$1(textView, this, view);
            }
        });
        this.titleBtn = textView;
        final android.widget.TextView textView2 = new android.widget.TextView(activity);
        textView2.setText(zFpOpFolderUiChinese ? "收起" : "Hide");
        textView2.setGravity(17);
        textView2.setTextSize(0, folderUiScaler.spPx(11.5f));
        textView2.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 1));
        textView2.setPadding(folderUiScaler.dp(10), folderUiScaler.dp(4), folderUiScaler.dp(10), folderUiScaler.dp(4));
        textView2.setClickable(true);
        textView2.setFocusable(true);
        textView2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.FloatingFolderPopupCardView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.shilapi.xcertplay.FloatingFolderPopupCardView.lambda$5$lambda$4(textView2, this, view);
            }
        });
        this.closeBtn = textView2;
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(folderUiScaler.dp(12), folderUiScaler.dp(7), folderUiScaler.dp(8), folderUiScaler.dp(7));
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginEnd(folderUiScaler.dp(8));
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayout.addView(textView, layoutParams);
        linearLayout.addView(textView2, new android.widget.LinearLayout.LayoutParams(-2, -2));
        this.headerBar = linearLayout;
        addView(linearLayout, new android.widget.LinearLayout.LayoutParams(-1, -2));
        android.widget.LinearLayout linearLayout2 = new android.widget.LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(folderUiScaler.dp(12), folderUiScaler.dp(12), folderUiScaler.dp(12), folderUiScaler.dp(6));
        this.gridContainer = linearLayout2;
        addView(linearLayout2, new android.widget.LinearLayout.LayoutParams(-1, -2));
        android.widget.TextView textView3 = new android.widget.TextView(activity);
        textView3.setGravity(17);
        textView3.setTextSize(0, folderUiScaler.spPx(10.5f));
        textView3.setPadding(folderUiScaler.dp(12), folderUiScaler.dp(2), folderUiScaler.dp(12), folderUiScaler.dp(10));
        textView3.setMaxLines(1);
        textView3.setEllipsize(android.text.TextUtils.TruncateAt.END);
        this.footerHint = textView3;
        addView(textView3, new android.widget.LinearLayout.LayoutParams(-1, -2));
        updateState(floatingFolderRecord, list, this.night, i);
    }

    /* JADX INFO: renamed from: getTitleBtn$common, reason: from getter */
    public final android.widget.TextView getTitleBtn() {
        return this.titleBtn;
    }

    /* JADX INFO: renamed from: getCloseBtn$common, reason: from getter */
    public final android.widget.TextView getCloseBtn() {
        return this.closeBtn;
    }

    static final void lambda$2$lambda$1(android.widget.TextView textView, com.shilapi.xcertplay.FloatingFolderPopupCardView floatingFolderPopupCardView, android.view.View view) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(textView.performHapticFeedback(4)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        floatingFolderPopupCardView.onRequestRename.invoke();
    }

    static final void lambda$5$lambda$4(android.widget.TextView textView, com.shilapi.xcertplay.FloatingFolderPopupCardView floatingFolderPopupCardView, android.view.View view) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(textView.performHapticFeedback(4)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        floatingFolderPopupCardView.onRequestClose.invoke();
    }

    public final java.util.List<android.view.View> currentIconViews$common() {
        return kotlin.collections.CollectionsKt.toList(this.iconViews);
    }

    public final int fpPreferredSpanPx(int i, int i2, int i3) {
        int i4 = i2 >= 5 ? 3 : 2;
        return kotlin.ranges.RangesKt.coerceAtMost(java.lang.Math.max((i4 * java.lang.Math.max(i3 + this.ui.dp(16), this.ui.dp(82))) + (this.ui.dp(8) * (i4 - 1)) + (this.ui.dp(12) * 2), this.ui.dp(i4 == 3 ? 276 : 216)), kotlin.ranges.RangesKt.coerceAtLeast(i - this.ui.dp(24), this.ui.dp(180)));
    }

    public final void updateState(com.shilapi.xcertplay.FloatingFolderRecord folder, java.util.List<com.shilapi.xcertplay.FloatingPluginItemEntry> members, boolean isNight, int memberIconSizePx) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(folder, "folder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(members, "members");
        this.night = isNight;
        setBackground(com.shilapi.xcertplay.CarPlayFloatingFolderCoordinatorKt.fpFolderGlassTileDrawable(this.ui.dpF(20.0f), kotlin.ranges.RangesKt.coerceAtLeast(this.ui.dpF(1.0f), 1.0f), this.night));
        android.widget.LinearLayout linearLayout = this.headerBar;
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.LEFT_RIGHT, this.night ? new int[]{1158286867, 722211095} : new int[]{-1761607681, 1338495969});
        gradientDrawable.setStroke(kotlin.ranges.RangesKt.coerceAtLeast(this.ui.dp(1), 1), this.night ? 415881966 : -654311425);
        linearLayout.setBackground(gradientDrawable);
        java.lang.String strFpLocateFolderPanelTag = com.shilapi.xcertplay.CarPlayFloatingFolderStoreKt.fpLocateFolderPanelTag(folder, this.zh);
        this.titleBtn.setText(strFpLocateFolderPanelTag + " ✎");
        this.titleBtn.setTextColor(this.night ? -1117191 : -14932944);
        this.titleBtn.setBackground(null);
        this.closeBtn.setTextColor(this.night ? -1117191 : -14932944);
        android.widget.TextView textView = this.closeBtn;
        android.graphics.drawable.GradientDrawable gradientDrawable2 = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, this.night ? new int[]{-870044618, -870571220} : new int[]{com.shilapi.xcertplay.SidePanelRestoreArrowView.CHEVRON_COLOR_NORMAL, -1393757706});
        gradientDrawable2.setCornerRadius(this.ui.dpF(8.0f));
        gradientDrawable2.setStroke(kotlin.ranges.RangesKt.coerceAtLeast(this.ui.dp(1), 1), this.night ? 483714036 : 713662648);
        textView.setBackground(gradientDrawable2);
        fpAssignDraggingOutHint(false, false);
        fpOpRebuildGrid(members, memberIconSizePx);
    }

    public final void fpAssignDraggingOutHint(boolean z, boolean z2) {
        java.lang.String str;
        int i;
        android.widget.TextView textView = this.footerHint;
        if (z && z2) {
            str = this.zh ? "松手即可移出文件夹" : "Release to remove from folder";
        } else if (z) {
            str = this.zh ? "继续拖到框外以移出文件夹" : "Drag outside panel to remove";
        } else {
            str = this.zh ? "点标题改名 · 长按图标拖出可移出" : "Tap title to rename · Drag icon out to remove";
        }
        textView.setText(str);
        android.widget.TextView textView2 = this.footerHint;
        if (z && z2) {
            i = this.night ? -798810 : -6925272;
        } else {
            i = this.night ? -6773067 : -10654854;
        }
        textView2.setTextColor(i);
    }

    public final void fpOpInvalidateIcons() {
        java.util.Iterator<android.view.View> it = this.iconViews.iterator();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            android.view.View next = it.next();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.invalidate();
        }
    }

    private final void fpOpRebuildGrid(java.util.List<com.shilapi.xcertplay.FloatingPluginItemEntry> list, int i) {
        this.gridContainer.removeAllViews();
        this.iconViews.clear();
        int i2 = list.size() >= 5 ? 3 : 2;
        int size = ((list.size() + i2) - 1) / i2;
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(i, this.ui.dp(56));
        for (int i3 = 0; i3 < size; i3++) {
            android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this.activity);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(1);
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = (i3 * i2) + i4;
                if (i5 >= list.size()) {
                    linearLayout.addView(new android.view.View(this.activity), new android.widget.LinearLayout.LayoutParams(0, 1, 1.0f));
                } else {
                    android.widget.LinearLayout linearLayoutFpComposeEntryCell = fpComposeEntryCell(list.get(i5), iCoerceAtLeast);
                    android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f);
                    if (i4 > 0) {
                        layoutParams.setMarginStart(this.ui.dp(8));
                    }
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    linearLayout.addView(linearLayoutFpComposeEntryCell, layoutParams);
                }
            }
            android.widget.LinearLayout linearLayout2 = this.gridContainer;
            android.widget.LinearLayout linearLayout3 = linearLayout;
            android.widget.LinearLayout.LayoutParams layoutParams2 = new android.widget.LinearLayout.LayoutParams(-1, -2);
            if (i3 > 0) {
                layoutParams2.topMargin = this.ui.dp(12);
            }
            kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            linearLayout2.addView(linearLayout3, layoutParams2);
        }
    }

    private final android.widget.LinearLayout fpComposeEntryCell(final com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry, int i) {
        int iIntValue;
        int iIntValue2;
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
        java.lang.Integer numValueOf3 = java.lang.Integer.valueOf(iIntValue);
        if (numValueOf3.intValue() <= 0) {
            numValueOf3 = null;
        }
        int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : i;
        java.lang.Integer numValueOf4 = java.lang.Integer.valueOf(iIntValue2);
        if (numValueOf4.intValue() <= 0) {
            numValueOf4 = null;
        }
        int iIntValue4 = numValueOf4 != null ? numValueOf4.intValue() : i;
        com.shilapi.xcertplay.FloatingMirrorIconView floatingMirrorIconView = new com.shilapi.xcertplay.FloatingMirrorIconView(this.activity, floatingPluginItemEntry.fpFetchCtrlWidget(), java.lang.Math.max(iIntValue3, iIntValue4));
        this.iconViews.add(floatingMirrorIconView);
        android.widget.TextView textView = new android.widget.TextView(this.activity);
        java.lang.String itemId = floatingPluginItemEntry.getItemId();
        java.lang.CharSequence contentDescription = floatingPluginItemEntry.fpFetchCtrlWidget().getContentDescription();
        java.lang.String string = contentDescription != null ? contentDescription.toString() : null;
        if (string == null) {
            string = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        textView.setText(com.shilapi.xcertplay.CarPlayFloatingFolderStoreKt.fpFloatEntryPanelTag(itemId, string, this.zh));
        textView.setGravity(17);
        textView.setTextSize(0, this.ui.spPx(11.5f));
        textView.setTextColor(this.night ? -2300432 : -14471104);
        textView.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 0));
        textView.setMaxLines(1);
        textView.setEllipsize(android.text.TextUtils.TruncateAt.END);
        final android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this.activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(this.ui.dp(4), this.ui.dp(2), this.ui.dp(4), this.ui.dp(4));
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.addView(floatingMirrorIconView, new android.widget.LinearLayout.LayoutParams(iIntValue3, iIntValue4));
        android.widget.LinearLayout.LayoutParams layoutParams3 = new android.widget.LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = this.ui.dp(4);
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayout.addView(textView, layoutParams3);
        final kotlin.jvm.internal.Ref.FloatRef floatRef = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.FloatRef floatRef2 = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.FloatRef floatRef3 = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.FloatRef floatRef4 = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.BooleanRef booleanRef = new kotlin.jvm.internal.Ref.BooleanRef();
        final kotlin.jvm.internal.Ref.BooleanRef booleanRef2 = new kotlin.jvm.internal.Ref.BooleanRef();
        final java.lang.Runnable runnable = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.FloatingFolderPopupCardView$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.FloatingFolderPopupCardView.buildItemCell$lambda$23(booleanRef, booleanRef2, linearLayout, this, floatingPluginItemEntry, floatRef3, floatRef4);
            }
        };
        linearLayout.setOnTouchListener(new android.view.View.OnTouchListener() { // from class: com.shilapi.xcertplay.FloatingFolderPopupCardView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
                return com.shilapi.xcertplay.FloatingFolderPopupCardView.buildItemCell$lambda$25(floatRef, floatRef2, floatRef3, floatRef4, booleanRef, booleanRef2, this, runnable, linearLayout, floatingPluginItemEntry, view, motionEvent);
            }
        });
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildItemCell$lambda$23(kotlin.jvm.internal.Ref.BooleanRef booleanRef, kotlin.jvm.internal.Ref.BooleanRef booleanRef2, android.widget.LinearLayout linearLayout, com.shilapi.xcertplay.FloatingFolderPopupCardView floatingFolderPopupCardView, com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry, kotlin.jvm.internal.Ref.FloatRef floatRef, kotlin.jvm.internal.Ref.FloatRef floatRef2) {
        if (booleanRef.element) {
            return;
        }
        booleanRef2.element = true;
        linearLayout.setAlpha(0.25f);
        android.view.ViewParent parent = linearLayout.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(linearLayout.performHapticFeedback(0)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        floatingFolderPopupCardView.onItemDragOutStart.invoke(floatingPluginItemEntry, java.lang.Float.valueOf(floatRef.element), java.lang.Float.valueOf(floatRef2.element));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildItemCell$lambda$25(kotlin.jvm.internal.Ref.FloatRef floatRef, kotlin.jvm.internal.Ref.FloatRef floatRef2, kotlin.jvm.internal.Ref.FloatRef floatRef3, kotlin.jvm.internal.Ref.FloatRef floatRef4, kotlin.jvm.internal.Ref.BooleanRef booleanRef, kotlin.jvm.internal.Ref.BooleanRef booleanRef2, com.shilapi.xcertplay.FloatingFolderPopupCardView floatingFolderPopupCardView, java.lang.Runnable runnable, android.widget.LinearLayout linearLayout, com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry, android.view.View view, android.view.MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            floatRef.element = motionEvent.getRawX();
            floatRef2.element = motionEvent.getRawY();
            floatRef3.element = floatRef.element;
            floatRef4.element = floatRef2.element;
            booleanRef.element = false;
            booleanRef2.element = false;
            view.setScaleX(0.94f);
            view.setScaleY(0.94f);
            floatingFolderPopupCardView.uiHandler.removeCallbacks(runnable);
            floatingFolderPopupCardView.uiHandler.postDelayed(runnable, 320L);
            return true;
        }
        if (actionMasked == 1) {
            floatingFolderPopupCardView.uiHandler.removeCallbacks(runnable);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            if (booleanRef2.element) {
                booleanRef2.element = false;
                linearLayout.setAlpha(1.0f);
                android.view.ViewParent parent = linearLayout.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
                floatingFolderPopupCardView.onItemDragOutEnd.invoke(java.lang.Float.valueOf(motionEvent.getRawX()), java.lang.Float.valueOf(motionEvent.getRawY()), true);
            } else if (!booleanRef.element) {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(view.performHapticFeedback(4)));
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                floatingFolderPopupCardView.onItemClick.invoke(floatingPluginItemEntry);
            }
            return true;
        }
        if (actionMasked == 2) {
            floatRef3.element = motionEvent.getRawX();
            floatRef4.element = motionEvent.getRawY();
            if (!booleanRef2.element) {
                if (((float) java.lang.Math.hypot(floatRef3.element - floatRef.element, floatRef4.element - floatRef2.element)) > java.lang.Math.max(android.view.ViewConfiguration.get(floatingFolderPopupCardView.activity).getScaledTouchSlop(), floatingFolderPopupCardView.ui.dpF(10.0f))) {
                    booleanRef.element = true;
                    floatingFolderPopupCardView.uiHandler.removeCallbacks(runnable);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
            } else {
                floatingFolderPopupCardView.onItemDragOutMove.invoke(java.lang.Float.valueOf(floatRef3.element), java.lang.Float.valueOf(floatRef4.element));
            }
            return true;
        }
        if (actionMasked != 3) {
            return false;
        }
        floatingFolderPopupCardView.uiHandler.removeCallbacks(runnable);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        if (booleanRef2.element) {
            booleanRef2.element = false;
            linearLayout.setAlpha(1.0f);
            android.view.ViewParent parent2 = linearLayout.getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(false);
            }
            floatingFolderPopupCardView.onItemDragOutEnd.invoke(java.lang.Float.valueOf(motionEvent.getRawX()), java.lang.Float.valueOf(motionEvent.getRawY()), false);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.uiHandler.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: compiled from: CarPlayFloatingFolderCoordinator.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/FloatingFolderPopupCardView$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DRAG_OUT_LONG_PRESS_MS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
