package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ClusterNavigation.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001:\u0001-B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010\u001b\u001a\u00020\u0007J\u000e\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u000fJ\u0006\u0010&\u001a\u00020\u0007J\b\u0010'\u001a\u00020\u0007H\u0002J\b\u0010(\u001a\u00020\u0007H\u0002J\b\u0010*\u001a\u00020\u0007H\u0002J\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0018\u00010\u0016R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001eR\u000e\u0010)\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/shilapi/xcertplay/ClusterNavigationOutput;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "attach", "Lkotlin/Function1;", "Landroid/view/Surface;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "detach", "changed", "Lkotlin/Function0;", "log", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "busy", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "textureSafe", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "handler", "Landroid/os/Handler;", "current", "Lcom/shilapi/xcertplay/ClusterNavigationOutput$MapWindow;", "waiting", "retry", "Ljava/lang/Runnable;", "requested", "applySettings", "visible", "getVisible", "()Z", com.shilapi.xcertplay.MapEmbedService.KEY_DISPLAY_ID, "getDisplayId", "()Ljava/lang/Integer;", "covered", "getCovered", "sync", "ready", "stop", "closeWindow", "refresh", "watch", "checkWindows", "occupied", "id", "MapWindow", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterNavigationOutput {
    private final kotlin.jvm.functions.Function1<android.view.Surface, kotlin.Unit> attach;
    private final kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.Boolean> busy;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> changed;
    private final android.content.Context context;
    private com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow current;
    private final kotlin.jvm.functions.Function1<android.view.Surface, kotlin.Unit> detach;
    private final android.os.Handler handler;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> log;
    private boolean requested;
    private final java.lang.Runnable retry;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> textureSafe;
    private boolean waiting;
    private final java.lang.Runnable watch;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClusterNavigationOutput(android.content.Context context, kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> function2, kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function3, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> function4, kotlin.jvm.functions.Function0<java.lang.Boolean> function5) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "attach");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "detach");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "changed");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "log");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function5, "textureSafe");
        this.context = context;
        this.attach = function1;
        this.detach = function2;
        this.changed = function0;
        this.log = function3;
        this.busy = function4;
        this.textureSafe = function5;
        this.handler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.retry = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.ClusterNavigationOutput$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.refresh();
            }
        };
        this.watch = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.ClusterNavigationOutput$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fpAuditWindows();
            }
        };
    }

    public /* synthetic */ ClusterNavigationOutput(android.content.Context context, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function1 function3, kotlin.jvm.functions.Function1 function4, kotlin.jvm.functions.Function0 function5, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function1, function2, function0, function3, (i & 32) != 0 ? null : function4, (i & 64) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.ClusterNavigationOutput$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.ClusterNavigationOutput._init_$lambda$0());
            }
        } : function5);
    }

    public final void fpCommitPrefs() {
        com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow mapWindow = this.current;
        if (mapWindow != null) {
            mapWindow.fpCommitTuning();
        }
    }

    public final boolean fpFetchVisible() {
        android.view.Surface output;
        com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow mapWindow = this.current;
        return (mapWindow == null || !mapWindow.isShowing() || mapWindow.getCovered() || (output = mapWindow.getOutput()) == null || !output.isValid()) ? false : true;
    }

    public final java.lang.Integer getDisplayId() {
        com.shilapi.xcertplay.ClusterNavigation.Panel panel;
        com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow mapWindow = this.current;
        if (mapWindow != null) {
            if (!mapWindow.isShowing()) {
                mapWindow = null;
            }
            if (mapWindow != null && (panel = mapWindow.getPanel()) != null) {
                return java.lang.Integer.valueOf(panel.getId());
            }
        }
        return null;
    }

    public final boolean fpFetchCovered() {
        com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow mapWindow = this.current;
        return mapWindow != null && mapWindow.getCovered();
    }

    public final void sync(boolean ready) {
        this.requested = ready;
        if (ready) {
            com.shilapi.xcertplay.InstrumentControls.INSTANCE.attach(this);
            refresh();
        } else {
            stop();
        }
    }

    public final void stop() {
        this.requested = false;
        com.shilapi.xcertplay.InstrumentControls.INSTANCE.detach(this);
        this.handler.removeCallbacks(this.retry);
        this.waiting = false;
        fpShutViewport();
    }

    private final void fpShutViewport() {
        com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow mapWindow = this.current;
        if (mapWindow == null) {
            return;
        }
        this.handler.removeCallbacks(this.watch);
        this.current = null;
        mapWindow.releaseOutput();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.ClusterNavigationOutput clusterNavigationOutput = this;
            mapWindow.dismiss();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        this.changed.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refresh() {
        this.handler.removeCallbacks(this.retry);
        if (this.requested) {
            com.shilapi.xcertplay.ClusterNavigation.Panel panelResolve$default = com.shilapi.xcertplay.ClusterNavigation.resolve$default(com.shilapi.xcertplay.ClusterNavigation.INSTANCE, this.context, null, 2, null);
            com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow mapWindow = this.current;
            if (panelResolve$default != null && mapWindow != null && mapWindow.isShowing() && kotlin.jvm.internal.Intrinsics.areEqual(mapWindow.getPanel().getKey(), panelResolve$default.getKey()) && mapWindow.getPanel().getDisplay().isValid()) {
                fpAuditWindows();
                return;
            }
            fpShutViewport();
            if (panelResolve$default == null) {
                this.waiting = false;
                return;
            }
            if (fpOpOccupied(panelResolve$default.getId())) {
                if (!this.waiting) {
                    this.log.invoke("Cluster navigation: display #" + panelResolve$default.getId() + " in use, waiting");
                }
                this.waiting = true;
                this.handler.postDelayed(this.retry, 400L);
                return;
            }
            if (this.waiting) {
                this.waiting = false;
                this.handler.postDelayed(this.retry, 300L);
                return;
            }
            try {
                final com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow mapWindow2 = new com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow(this, panelResolve$default);
                this.current = mapWindow2;
                mapWindow2.setOnDismissListener(new android.content.DialogInterface.OnDismissListener() { // from class: com.shilapi.xcertplay.ClusterNavigationOutput$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(android.content.DialogInterface dialogInterface) {
                        com.shilapi.xcertplay.ClusterNavigationOutput.refresh$lambda$5(this.f$0, mapWindow2, dialogInterface);
                    }
                });
                mapWindow2.show();
                this.handler.postDelayed(this.watch, 250L);
                this.log.invoke("Cluster navigation: display #" + panelResolve$default.getId() + " " + panelResolve$default.getWidth() + "x" + panelResolve$default.getHeight() + ", viewport " + com.shilapi.xcertplay.ClusterNavigation.INSTANCE.viewport(panelResolve$default.getWidth(), panelResolve$default.getHeight()));
            } catch (java.lang.RuntimeException e) {
                fpShutViewport();
                this.log.invoke("Cluster navigation: cannot show display #" + panelResolve$default.getId() + ": " + e.getClass().getSimpleName());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refresh$lambda$5(com.shilapi.xcertplay.ClusterNavigationOutput clusterNavigationOutput, com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow mapWindow, android.content.DialogInterface dialogInterface) {
        if (clusterNavigationOutput.current == mapWindow) {
            clusterNavigationOutput.handler.removeCallbacks(clusterNavigationOutput.watch);
            clusterNavigationOutput.current = null;
            mapWindow.releaseOutput();
            clusterNavigationOutput.changed.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpAuditWindows() {
        this.handler.removeCallbacks(this.watch);
        com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow mapWindow = this.current;
        if (mapWindow != null && this.requested && mapWindow.isShowing()) {
            boolean zFpOpOccupied = fpOpOccupied(mapWindow.getPanel().getId());
            if (zFpOpOccupied || !mapWindow.getCovered() || mapWindow.getClearOnce()) {
                mapWindow.fpAssignPurgeOnce(false);
                if (mapWindow.getCovered() != zFpOpOccupied) {
                    mapWindow.fpAssignCovered(zFpOpOccupied);
                    if (!zFpOpOccupied) {
                        mapWindow.fpCommitTuning();
                    }
                    android.view.Window window = mapWindow.getWindow();
                    if (window != null) {
                        android.view.WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.alpha = zFpOpOccupied ? 0.0f : 1.0f;
                        window.setAttributes(attributes);
                    }
                    this.changed.invoke();
                }
            } else {
                mapWindow.fpAssignPurgeOnce(true);
            }
            this.handler.postDelayed(this.watch, 250L);
        }
    }

    private final boolean fpOpOccupied(int i) {
        java.lang.Object obj;
        android.view.Display display;
        android.view.Window window;
        kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.Boolean> function1 = this.busy;
        if (function1 != null) {
            return ((java.lang.Boolean) function1.invoke(java.lang.Integer.valueOf(i))).booleanValue();
        }
        boolean z = false;
        if (android.os.Build.VERSION.SDK_INT < 29) {
            return com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.loadStreamingMirrorDisplayId(this.context) == i && com.shilapi.xcertplay.StreamingMirrorPresenter.INSTANCE.isRunning();
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.ClusterNavigationOutput clusterNavigationOutput = this;
            java.util.List<android.view.View> globalWindowViews = android.view.inspector.WindowInspector.getGlobalWindowViews();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(globalWindowViews, "getGlobalWindowViews(...)");
            java.util.List<android.view.View> list = globalWindowViews;
            if (!(list instanceof java.util.Collection) || !list.isEmpty()) {
                for (android.view.View view : list) {
                    com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow mapWindow = this.current;
                    if (view != ((mapWindow == null || (window = mapWindow.getWindow()) == null) ? null : window.peekDecorView()) && view.isAttachedToWindow() && (display = view.getDisplay()) != null && display.getDisplayId() == i && view.getVisibility() == 0) {
                        z = true;
                        break;
                    }
                }
            }
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(z));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = true;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ClusterNavigation.kt */
    @kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0018\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\nH\u0002J\u0006\u0010.\u001a\u00020\u0018J\u0010\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u0013H\u0002J\u0010\u00101\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u0013H\u0002J\u0010\u00102\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u000203H\u0016J(\u00104\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u0002032\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u000206H\u0016J\u0010\u00109\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u000203H\u0016J\u0006\u0010:\u001a\u00020\u0018R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010$\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b%\u0010\fR\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/shilapi/xcertplay/ClusterNavigationOutput$MapWindow;", "Landroid/app/Presentation;", "Landroid/view/SurfaceHolder$Callback;", "panel", "Lcom/shilapi/xcertplay/ClusterNavigation$Panel;", "<init>", "(Lcom/shilapi/xcertplay/ClusterNavigationOutput;Lcom/shilapi/xcertplay/ClusterNavigation$Panel;)V", "getPanel", "()Lcom/shilapi/xcertplay/ClusterNavigation$Panel;", "covered", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getCovered", "()Z", "setCovered", "(Z)V", "clearOnce", "getClearOnce", "setClearOnce", "value", "Landroid/view/Surface;", "output", "getOutput", "()Landroid/view/Surface;", "onCreate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "savedInstanceState", "Landroid/os/Bundle;", "holder", "Landroid/widget/FrameLayout;", "stage", "videoFrame", "mask", "Lcom/shilapi/xcertplay/ClusterEdgeMask;", "video", "Landroid/view/View;", "textureFailed", "canCrop", "getCanCrop", "canCrop$delegate", "Lkotlin/Lazy;", "skipCrop", "reason", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "zoomed", "last", "Lcom/shilapi/xcertplay/MapTuning;", "applyTuning", "connect", "surface", "disconnect", "surfaceCreated", "Landroid/view/SurfaceHolder;", "surfaceChanged", "format", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "surfaceDestroyed", "releaseOutput", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class MapWindow extends android.app.Presentation implements android.view.SurfaceHolder.Callback {

        /* JADX INFO: renamed from: canCrop$delegate, reason: from kotlin metadata */
        private final kotlin.Lazy canCrop;
        private boolean clearOnce;
        private boolean covered;
        private android.widget.FrameLayout holder;
        private com.shilapi.xcertplay.MapTuning last;
        private com.shilapi.xcertplay.ClusterEdgeMask mask;
        private android.view.Surface output;
        private final com.shilapi.xcertplay.ClusterNavigation.Panel panel;
        private android.widget.FrameLayout stage;
        private boolean textureFailed;
        final /* synthetic */ com.shilapi.xcertplay.ClusterNavigationOutput this$0;
        private android.view.View video;
        private android.widget.FrameLayout videoFrame;

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(android.view.SurfaceHolder holder, int format, int width, int height) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(holder, "holder");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapWindow(final com.shilapi.xcertplay.ClusterNavigationOutput clusterNavigationOutput, com.shilapi.xcertplay.ClusterNavigation.Panel panel) {
            super(clusterNavigationOutput.context, panel.getDisplay());
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(panel, "panel");
            this.this$0 = clusterNavigationOutput;
            this.panel = panel;
            this.canCrop = kotlin.LazyKt.lazy(kotlin.LazyThreadSafetyMode.NONE, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.ClusterNavigationOutput$MapWindow$$ExternalSyntheticLambda0
                public final java.lang.Object invoke() {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow.canCrop_delegate$lambda$1(clusterNavigationOutput));
                }
            });
        }

        /* JADX INFO: renamed from: fpFetchPanel, reason: from getter */
        public final com.shilapi.xcertplay.ClusterNavigation.Panel getPanel() {
            return this.panel;
        }

        public final void fpAssignCovered(boolean z) {
            this.covered = z;
        }

        /* JADX INFO: renamed from: fpFetchCovered, reason: from getter */
        public final boolean getCovered() {
            return this.covered;
        }

        public final void fpAssignPurgeOnce(boolean z) {
            this.clearOnce = z;
        }

        /* JADX INFO: renamed from: fpFetchPurgeOnce, reason: from getter */
        public final boolean getClearOnce() {
            return this.clearOnce;
        }

        public final android.view.Surface getOutput() {
            return this.output;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.shilapi.xcertplay.ClusterNavigationOutput$MapWindow$onCreate$holder$1] */
        @Override // android.app.Dialog
        protected void onCreate(android.os.Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            android.view.Window window = getWindow();
            if (window != null) {
                window.addFlags(com.shilapi.xcertplay.adb.AdbPacket.VERSION);
                window.setFormat(-3);
                window.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
                window.clearFlags(2);
                window.addFlags(1048);
            }
            final android.content.Context context = getContext();
            final com.shilapi.xcertplay.ClusterNavigationOutput clusterNavigationOutput = this.this$0;
            ?? r0 = new android.widget.FrameLayout(context) { // from class: com.shilapi.xcertplay.ClusterNavigationOutput$MapWindow$onCreate$holder$1
                @Override // android.widget.FrameLayout, android.view.View
                protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                    com.shilapi.xcertplay.MapTuning mapTuningFpFetchDraft = com.shilapi.xcertplay.InstrumentControls.INSTANCE.fpFetchDraft();
                    if (mapTuningFpFetchDraft == null) {
                        mapTuningFpFetchDraft = com.shilapi.xcertplay.ClusterNavigation.INSTANCE.fpOpTuning(clusterNavigationOutput.context);
                    }
                    kotlin.Pair<java.lang.Integer, java.lang.Integer> pairViewport = com.shilapi.xcertplay.ClusterNavigation.INSTANCE.viewport(android.view.View.MeasureSpec.getSize(widthMeasureSpec), android.view.View.MeasureSpec.getSize(heightMeasureSpec), mapTuningFpFetchDraft.fpFetchSpanExpand());
                    int iIntValue = ((java.lang.Number) pairViewport.component1()).intValue();
                    int iIntValue2 = ((java.lang.Number) pairViewport.component2()).intValue();
                    android.widget.FrameLayout frameLayout = this.stage;
                    android.widget.FrameLayout frameLayout2 = null;
                    if (frameLayout == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("stage");
                        frameLayout = null;
                    }
                    frameLayout.getLayoutParams().width = iIntValue;
                    android.widget.FrameLayout frameLayout3 = this.stage;
                    if (frameLayout3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("stage");
                    } else {
                        frameLayout2 = frameLayout3;
                    }
                    frameLayout2.getLayoutParams().height = iIntValue2;
                    super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                }
            };
            this.holder = (android.widget.FrameLayout) r0;
            this.stage = new android.widget.FrameLayout(getContext());
            this.videoFrame = new android.widget.FrameLayout(getContext());
            android.content.Context context2 = getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.mask = new com.shilapi.xcertplay.ClusterEdgeMask(context2);
            android.widget.FrameLayout frameLayout = this.stage;
            android.widget.FrameLayout frameLayout2 = null;
            if (frameLayout == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("stage");
                frameLayout = null;
            }
            android.widget.FrameLayout frameLayout3 = this.videoFrame;
            if (frameLayout3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("videoFrame");
                frameLayout3 = null;
            }
            frameLayout.addView(frameLayout3, new android.widget.FrameLayout.LayoutParams(-1, -1));
            android.widget.FrameLayout frameLayout4 = this.stage;
            if (frameLayout4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("stage");
                frameLayout4 = null;
            }
            com.shilapi.xcertplay.ClusterEdgeMask clusterEdgeMask = this.mask;
            if (clusterEdgeMask == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mask");
                clusterEdgeMask = null;
            }
            frameLayout4.addView(clusterEdgeMask, new android.widget.FrameLayout.LayoutParams(-1, -1));
            android.widget.FrameLayout frameLayout5 = this.stage;
            if (frameLayout5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("stage");
            } else {
                frameLayout2 = frameLayout5;
            }
            r0.addView(frameLayout2, new android.widget.FrameLayout.LayoutParams(-1, -1, 17));
            fpCommitTuning();
            setContentView((android.view.View) r0);
            android.view.Window window2 = getWindow();
            if (window2 != null) {
                window2.setLayout(-1, -1);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean canCrop_delegate$lambda$1(com.shilapi.xcertplay.ClusterNavigationOutput clusterNavigationOutput) {
            return ((java.lang.Boolean) clusterNavigationOutput.textureSafe.invoke()).booleanValue();
        }

        private final boolean fpFetchCanClip() {
            return ((java.lang.Boolean) this.canCrop.getValue()).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void fpSkipClip(java.lang.String str, boolean z) {
            java.lang.Object obj;
            this.textureFailed = true;
            this.this$0.log.invoke("Cluster navigation: " + str + ", using direct output");
            if (z) {
                android.content.Context context = this.this$0.context;
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow mapWindow = this;
                    obj = kotlin.Result.constructor-impl(context.getString(com.shilapi.xcertplay.host.R.string.settings_instrument_no_crop));
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = null;
                }
                java.lang.String str2 = (java.lang.String) obj;
                if (str2 == null) {
                    return;
                }
                android.widget.Toast.makeText(context, str2, 1).show();
            }
        }

        public final void fpCommitTuning() {
            android.view.SurfaceView surfaceView;
            if (this.stage == null) {
                return;
            }
            com.shilapi.xcertplay.MapTuning mapTuningFpFetchDraft = com.shilapi.xcertplay.InstrumentControls.INSTANCE.fpFetchDraft();
            com.shilapi.xcertplay.MapTuning mapTuningFpOpTuning = mapTuningFpFetchDraft == null ? com.shilapi.xcertplay.ClusterNavigation.INSTANCE.fpOpTuning(this.this$0.context) : mapTuningFpFetchDraft;
            com.shilapi.xcertplay.MapTuning mapTuning = this.last;
            android.widget.FrameLayout frameLayout = this.stage;
            if (frameLayout == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("stage");
                frameLayout = null;
            }
            frameLayout.setBackgroundColor(com.shilapi.xcertplay.MapTuning.NIGHT_MASK);
            com.shilapi.xcertplay.ClusterEdgeMask clusterEdgeMask = this.mask;
            if (clusterEdgeMask == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mask");
                clusterEdgeMask = null;
            }
            clusterEdgeMask.fpAssignTuning(mapTuningFpOpTuning);
            com.shilapi.xcertplay.ClusterEdgeMask clusterEdgeMask2 = this.mask;
            if (clusterEdgeMask2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mask");
                clusterEdgeMask2 = null;
            }
            clusterEdgeMask2.setVisibility(mapTuningFpOpTuning.fpFetchFade() == 0 ? 8 : 0);
            if (mapTuning == null || mapTuning.fpFetchSpanExpand() != mapTuningFpOpTuning.fpFetchSpanExpand()) {
                android.widget.FrameLayout frameLayout2 = this.holder;
                if (frameLayout2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("holder");
                    frameLayout2 = null;
                }
                frameLayout2.requestLayout();
            }
            if (this.covered && this.video != null) {
                this.last = mapTuningFpOpTuning;
                return;
            }
            boolean z = true;
            if (mapTuningFpOpTuning.fpFetchNeedsTexture() && !this.textureFailed && !fpFetchCanClip()) {
                fpSkipClip("incompatible decoder", mapTuningFpOpTuning.getZoom() > 100);
            }
            if (this.textureFailed || (!mapTuningFpOpTuning.fpFetchNeedsTexture() && (mapTuningFpFetchDraft == null || !(this.video instanceof com.shilapi.xcertplay.CroppedMap)))) {
                z = false;
            }
            android.view.View view = this.video;
            if (view == null || z != (view instanceof com.shilapi.xcertplay.CroppedMap)) {
                if (view instanceof android.view.SurfaceView) {
                    ((android.view.SurfaceView) view).getHolder().removeCallback(this);
                }
                releaseOutput();
                if (view != null) {
                    android.widget.FrameLayout frameLayout3 = this.videoFrame;
                    if (frameLayout3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("videoFrame");
                        frameLayout3 = null;
                    }
                    frameLayout3.removeView(view);
                }
                if (z) {
                    android.content.Context context = getContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    com.shilapi.xcertplay.CroppedMap croppedMap = new com.shilapi.xcertplay.CroppedMap(context, new com.shilapi.xcertplay.ClusterNavigationOutput$MapWindow$applyTuning$next$1(this), new com.shilapi.xcertplay.ClusterNavigationOutput$MapWindow$applyTuning$next$2(this));
                    croppedMap.addOnAttachStateChangeListener(new com.shilapi.xcertplay.ClusterNavigationOutput$MapWindow$applyTuning$next$3$1(this.this$0, this, mapTuningFpOpTuning));
                    surfaceView = croppedMap;
                } else {
                    android.view.SurfaceView surfaceView2 = new android.view.SurfaceView(getContext());
                    surfaceView2.getHolder().addCallback(this);
                    surfaceView = surfaceView2;
                }
                this.video = surfaceView;
                android.widget.FrameLayout frameLayout4 = this.videoFrame;
                if (frameLayout4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("videoFrame");
                    frameLayout4 = null;
                }
                frameLayout4.addView(surfaceView, 0, new android.widget.FrameLayout.LayoutParams(-1, -1));
                this.last = null;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.last, mapTuningFpOpTuning)) {
                android.view.View view2 = this.video;
                com.shilapi.xcertplay.CroppedMap croppedMap2 = view2 instanceof com.shilapi.xcertplay.CroppedMap ? (com.shilapi.xcertplay.CroppedMap) view2 : null;
                if (croppedMap2 != null) {
                    croppedMap2.update(mapTuningFpOpTuning);
                }
            }
            this.last = mapTuningFpOpTuning;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void connect(android.view.Surface surface) {
            android.view.Surface surface2;
            if (this.this$0.current == this && this.this$0.requested && surface.isValid() && (surface2 = this.output) != surface) {
                if (surface2 != null) {
                    this.this$0.detach.invoke(surface2);
                }
                this.output = surface;
                this.this$0.attach.invoke(surface);
                this.this$0.changed.invoke();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void disconnect(android.view.Surface surface) {
            if (this.output != surface) {
                return;
            }
            this.output = null;
            this.this$0.detach.invoke(surface);
            this.this$0.changed.invoke();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(android.view.SurfaceHolder holder) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(holder, "holder");
            android.view.View view = this.video;
            android.view.SurfaceView surfaceView = view instanceof android.view.SurfaceView ? (android.view.SurfaceView) view : null;
            if ((surfaceView != null ? surfaceView.getHolder() : null) == holder) {
                android.view.Surface surface = holder.getSurface();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
                connect(surface);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(android.view.SurfaceHolder holder) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(holder, "holder");
            android.view.Surface surface = holder.getSurface();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
            disconnect(surface);
        }

        public final void releaseOutput() {
            android.view.View view = this.video;
            com.shilapi.xcertplay.CroppedMap croppedMap = view instanceof com.shilapi.xcertplay.CroppedMap ? (com.shilapi.xcertplay.CroppedMap) view : null;
            if (croppedMap != null) {
                croppedMap.closeOutput();
            }
            android.view.Surface surface = this.output;
            if (surface != null) {
                disconnect(surface);
            }
        }
    }
}
