package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AdbClusterActivity.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\r\u0010\u001d\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u001eJ\r\u0010\u001f\u001a\u00020\u0014H\u0000¢\u0006\u0002\b J\r\u0010!\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\"J\u001a\u0010#\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010\u00162\u0006\u0010%\u001a\u00020\u0011H\u0002J\b\u0010&\u001a\u00020\u0014H\u0002J\r\u0010'\u001a\u00020\u0014H\u0000¢\u0006\u0002\b(J\b\u0010)\u001a\u00020\u0014H\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006*"}, d2 = {"Lcom/shilapi/xcertplay/AdbClusterActivity;", "Landroid/app/Activity;", "<init>", "()V", "waiting", "Landroid/widget/TextView;", "surface", "Landroid/view/Surface;", "videoTexture", "Lcom/shilapi/xcertplay/ClusterVideoTexture;", "turnCard", "Lcom/shilapi/xcertplay/ClusterTurnCardView;", "safeAreaPreview", "Lcom/shilapi/xcertplay/SafeAreaEditorView;", "pluginOverlayContainer", "Landroid/widget/FrameLayout;", "overlayDisplayId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pluginRegistryListener", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "routeStatus", "getRouteStatus$common", "()Ljava/lang/String;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "updateStream", "updateStream$common", "updateTurnCard", "updateTurnCard$common", "updateSafeAreaPreview", "updateSafeAreaPreview$common", "confirmDisplay", "token", "display", "refreshPluginOverlays", "route", "route$common", "onDestroy", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdbClusterActivity extends android.app.Activity {
    private android.widget.FrameLayout pluginOverlayContainer;
    private com.shilapi.xcertplay.SafeAreaEditorView safeAreaPreview;
    private android.view.Surface surface;
    private com.shilapi.xcertplay.ClusterTurnCardView turnCard;
    private com.shilapi.xcertplay.ClusterVideoTexture videoTexture;
    private android.widget.TextView waiting;
    private int overlayDisplayId = -1;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> pluginRegistryListener = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.AdbClusterActivity$$ExternalSyntheticLambda2
        public final java.lang.Object invoke() {
            return com.shilapi.xcertplay.AdbClusterActivity.pluginRegistryListener$lambda$1(this.f$0);
        }
    };
    private java.lang.String routeStatus = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit pluginRegistryListener$lambda$1(final com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity) {
        adbClusterActivity.runOnUiThread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.AdbClusterActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.AdbClusterActivity.pluginRegistryListener$lambda$1$lambda$0(this.f$0);
            }
        });
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pluginRegistryListener$lambda$1$lambda$0(com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity) {
        if (adbClusterActivity.isFinishing() || adbClusterActivity.isDestroyed()) {
            return;
        }
        adbClusterActivity.refreshPluginOverlays();
    }

    /* JADX INFO: renamed from: getRouteStatus$common, reason: from getter */
    public final java.lang.String getRouteStatus() {
        return this.routeStatus;
    }

    @Override // android.app.Activity
    protected void onCreate(android.os.Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity = this;
        if (!com.shilapi.xcertplay.AdbClusterRouter.INSTANCE.enabled(adbClusterActivity)) {
            finish();
            return;
        }
        final java.lang.String stringExtra = getIntent().getStringExtra("cluster_launch_token");
        if (!com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.fpOpAcceptsToken(stringExtra)) {
            finish();
            return;
        }
        getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        getWindow().clearFlags(2);
        getWindow().addFlags(8);
        getWindow().addFlags(128);
        getWindow().getDecorView().setSystemUiVisibility(4102);
        final android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(adbClusterActivity);
        frameLayout.setBackgroundColor(0);
        com.shilapi.xcertplay.ClusterVideoTexture clusterVideoTexture = new com.shilapi.xcertplay.ClusterVideoTexture(adbClusterActivity, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.AdbClusterActivity$$ExternalSyntheticLambda4
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.AdbClusterActivity.onCreate$lambda$3(this.f$0);
            }
        }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.AdbClusterActivity$$ExternalSyntheticLambda5
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.AdbClusterActivity.onCreate$lambda$5(this.f$0, (android.view.Surface) obj);
            }
        });
        this.videoTexture = clusterVideoTexture;
        final boolean zFpPullLegacyDashEnabled = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullLegacyDashEnabled(adbClusterActivity);
        final android.widget.FrameLayout frameLayout2 = new android.widget.FrameLayout(adbClusterActivity);
        frameLayout2.addView(clusterVideoTexture, new android.widget.FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new android.widget.FrameLayout.LayoutParams(-1, -1));
        if (zFpPullLegacyDashEnabled) {
            frameLayout.addOnLayoutChangeListener(new android.view.View.OnLayoutChangeListener() { // from class: com.shilapi.xcertplay.AdbClusterActivity$$ExternalSyntheticLambda6
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(android.view.View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    com.shilapi.xcertplay.AdbClusterActivity.onCreate$lambda$9(frameLayout, frameLayout2, view, i, i2, i3, i4, i5, i6, i7, i8);
                }
            });
        }
        android.widget.TextView textView = new android.widget.TextView(adbClusterActivity);
        textView.setBackgroundColor(com.shilapi.xcertplay.MapTuning.NIGHT_MASK);
        textView.setTextColor(-1);
        textView.setTextSize(22.0f);
        textView.setGravity(17);
        textView.setPadding(24, 24, 24, 24);
        this.waiting = textView;
        frameLayout2.addView(textView, new android.widget.FrameLayout.LayoutParams(-1, -1));
        com.shilapi.xcertplay.ClusterTurnCardView clusterTurnCardView = new com.shilapi.xcertplay.ClusterTurnCardView(adbClusterActivity);
        clusterTurnCardView.setVisibility(8);
        this.turnCard = clusterTurnCardView;
        frameLayout.addView(clusterTurnCardView, new android.widget.FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(new com.shilapi.xcertplay.ClusterMusicView(adbClusterActivity), new android.widget.FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(new com.shilapi.xcertplay.ClusterSpeedometerView(adbClusterActivity, null, 2, null), new android.widget.FrameLayout.LayoutParams(-1, -1));
        android.widget.FrameLayout frameLayout3 = new android.widget.FrameLayout(adbClusterActivity);
        frameLayout.addView(frameLayout3, new android.widget.FrameLayout.LayoutParams(-1, -1));
        this.pluginOverlayContainer = frameLayout3;
        com.shilapi.xcertplay.SafeAreaEditorView safeAreaEditorView = new com.shilapi.xcertplay.SafeAreaEditorView(adbClusterActivity, null, 2, null);
        safeAreaEditorView.setVisibility(8);
        safeAreaEditorView.setInteractive(false);
        safeAreaEditorView.fpAssignDimOutside(false);
        this.safeAreaPreview = safeAreaEditorView;
        frameLayout.addView(safeAreaEditorView, new android.widget.FrameLayout.LayoutParams(-1, -1));
        setContentView(frameLayout);
        com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.addChangeListener(this.pluginRegistryListener);
        refreshPluginOverlays();
        frameLayout.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.AdbClusterActivity$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.AdbClusterActivity.onCreate$lambda$16(frameLayout, zFpPullLegacyDashEnabled, this, stringExtra);
            }
        });
        updateStream$common();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onCreate$lambda$3(com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity) {
        com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.fpOpPresented(adbClusterActivity);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onCreate$lambda$5(com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity, android.view.Surface surface) {
        android.view.Surface surface2 = adbClusterActivity.surface;
        if (surface2 != null) {
            com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.detach(adbClusterActivity, surface2);
        }
        adbClusterActivity.surface = surface;
        if (surface != null && com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.getActivity().get() == adbClusterActivity) {
            com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.attach(adbClusterActivity, surface);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$9(android.widget.FrameLayout frameLayout, android.widget.FrameLayout frameLayout2, android.view.View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        com.shilapi.xcertplay.LegacyClusterLayout.Plan planPlan$default = com.shilapi.xcertplay.LegacyClusterLayout.plan$default(com.shilapi.xcertplay.LegacyClusterLayout.INSTANCE, frameLayout.getWidth(), frameLayout.getHeight(), null, 4, null);
        if (planPlan$default != null) {
            android.view.ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
            kotlin.jvm.internal.Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            android.widget.FrameLayout.LayoutParams layoutParams2 = (android.widget.FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.width == planPlan$default.getWidth() && layoutParams2.height == planPlan$default.getHeight() && layoutParams2.leftMargin == planPlan$default.getLeft() && layoutParams2.topMargin == planPlan$default.getTop()) {
                return;
            }
            android.widget.FrameLayout.LayoutParams layoutParams3 = new android.widget.FrameLayout.LayoutParams(planPlan$default.getWidth(), planPlan$default.getHeight());
            layoutParams3.leftMargin = planPlan$default.getLeft();
            layoutParams3.topMargin = planPlan$default.getTop();
            frameLayout2.setLayoutParams(layoutParams3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$16(android.widget.FrameLayout frameLayout, boolean z, final com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity, final java.lang.String str) {
        android.view.Display display = frameLayout.getDisplay();
        int displayId = display != null ? display.getDisplayId() : -1;
        if (displayId > 0 && !z) {
            adbClusterActivity.fpConfirmPanel(str, displayId);
        } else {
            new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.AdbClusterActivity$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.AdbClusterActivity.onCreate$lambda$16$lambda$15(this.f$0, str);
                }
            }, "cluster-display-check").start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$16$lambda$15(final com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity, final java.lang.String str) {
        com.shilapi.xcertplay.AdbClusterRouter adbClusterRouter = com.shilapi.xcertplay.AdbClusterRouter.INSTANCE;
        android.content.Context applicationContext = adbClusterActivity.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final java.lang.Integer numVerify = adbClusterRouter.verify(applicationContext, adbClusterActivity.getTaskId());
        adbClusterActivity.runOnUiThread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.AdbClusterActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.AdbClusterActivity.onCreate$lambda$16$lambda$15$lambda$14(this.f$0, str, numVerify);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$16$lambda$15$lambda$14(com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity, java.lang.String str, java.lang.Integer num) {
        adbClusterActivity.fpConfirmPanel(str, num != null ? num.intValue() : -1);
    }

    public final void updateStream$common() {
        android.widget.TextView textView = this.waiting;
        if (textView != null) {
            textView.setVisibility(com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.fpFetchStreamLive() ? 8 : 0);
        }
        android.widget.TextView textView2 = this.waiting;
        if (textView2 != null) {
            textView2.setText(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO);
        }
        updateTurnCard$common();
    }

    public final void updateTurnCard$common() {
        com.shilapi.xcertplay.ClusterTurnCardView clusterTurnCardView = this.turnCard;
        if (clusterTurnCardView != null) {
            clusterTurnCardView.setLayout(com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.fpFetchTileX(), com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.fpFetchTileY(), com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.fpFetchTileDim());
        }
        com.shilapi.xcertplay.ClusterTurnCardView clusterTurnCardView2 = this.turnCard;
        if (clusterTurnCardView2 != null) {
            clusterTurnCardView2.setOpacity(com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.fpFetchTileOpacity());
        }
        com.shilapi.xcertplay.ClusterTurnCardView clusterTurnCardView3 = this.turnCard;
        if (clusterTurnCardView3 != null) {
            clusterTurnCardView3.setNightMode(com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.fpFetchTileDark());
        }
        com.shilapi.xcertplay.ClusterTurnCardView clusterTurnCardView4 = this.turnCard;
        if (clusterTurnCardView4 != null) {
            clusterTurnCardView4.setGuidance(com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.fpFetchStreamLive() ? com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.fpFetchGuidance() : null);
        }
        updateSafeAreaPreview$common();
    }

    public final void updateSafeAreaPreview$common() {
        com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRectFpFetchPreviewRect = com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.fpFetchPreviewRect();
        com.shilapi.xcertplay.SafeAreaEditorView safeAreaEditorView = this.safeAreaPreview;
        if (safeAreaEditorView != null) {
            safeAreaEditorView.setVisibility(safeAreaRectFpFetchPreviewRect == null ? 8 : 0);
            if (safeAreaRectFpFetchPreviewRect != null) {
                safeAreaEditorView.setRect(safeAreaRectFpFetchPreviewRect, com.shilapi.xcertplay.GeelyClusterDisplay.STREAM_WIDTH, 720);
                safeAreaEditorView.bringToFront();
            }
        }
    }

    private final void fpConfirmPanel(java.lang.String str, int i) {
        if (isFinishing() || isDestroyed() || !com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.confirm(this, str, i)) {
            if (str == null || com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.fpHoldsConfirmedCourse()) {
                return;
            }
            finish();
            return;
        }
        java.lang.String string = getString(com.shilapi.xcertplay.host.R.string.adb_cluster_routed);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.routeStatus = string;
        this.overlayDisplayId = i;
        refreshPluginOverlays();
        android.view.Surface surface = this.surface;
        if (surface != null) {
            com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.attach(this, surface);
        }
        updateStream$common();
    }

    private final void refreshPluginOverlays() {
        android.view.View decorView;
        android.view.Display display;
        android.widget.FrameLayout frameLayout = this.pluginOverlayContainer;
        if (frameLayout == null) {
            return;
        }
        frameLayout.removeAllViews();
        int displayId = this.overlayDisplayId;
        if (displayId <= 0) {
            android.view.Window window = getWindow();
            displayId = (window == null || (decorView = window.getDecorView()) == null || (display = decorView.getDisplay()) == null) ? -1 : display.getDisplayId();
        }
        com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity = this;
        for (android.view.View view : com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.createSecondaryOverlays(adbClusterActivity, displayId, com.shilapi.xcertplay.AppAppearanceKt.resolveAppNightNow$default(adbClusterActivity, null, 1, null))) {
            android.view.ViewParent parent = view.getParent();
            android.view.ViewGroup viewGroup = parent instanceof android.view.ViewGroup ? (android.view.ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            frameLayout.addView(view, new android.widget.FrameLayout.LayoutParams(-1, -1));
        }
        com.shilapi.xcertplay.SafeAreaEditorView safeAreaEditorView = this.safeAreaPreview;
        if (safeAreaEditorView != null) {
            com.shilapi.xcertplay.SafeAreaEditorView safeAreaEditorView2 = safeAreaEditorView.getVisibility() == 0 ? safeAreaEditorView : null;
            if (safeAreaEditorView2 != null) {
                safeAreaEditorView2.bringToFront();
            }
        }
    }

    public final void route$common() {
        com.shilapi.xcertplay.ClusterActivityOutput.retry$default(com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE, false, 1, null);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.removeChangeListener(this.pluginRegistryListener);
        android.widget.FrameLayout frameLayout = this.pluginOverlayContainer;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.pluginOverlayContainer = null;
        com.shilapi.xcertplay.ClusterVideoTexture clusterVideoTexture = this.videoTexture;
        if (clusterVideoTexture != null) {
            clusterVideoTexture.close();
        }
        this.videoTexture = null;
        if (com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.getActivity().get() == this) {
            getIntent().getStringExtra("cluster_launch_token");
            com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.getActivity().clear();
            com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE.fpAssignLaunchQueued(false);
            com.shilapi.xcertplay.ClusterActivityOutput.retry$default(com.shilapi.xcertplay.ClusterActivityOutput.INSTANCE, false, 1, null);
        }
        super.onDestroy();
    }
}
