package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AdbClusterActivity.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0006J\u0010\u0010 \u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u0016J\u0006\u0010\"\u001a\u00020\fJ\u0006\u0010#\u001a\u00020\fJ \u0010$\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u00162\u0006\u0010%\u001a\u00020\u0014J\u0010\u0010&\u001a\u00020\u001e2\b\b\u0002\u0010'\u001a\u00020\fJ8\u0010D\u001a\u00020\u001e2\b\u0010E\u001a\u0004\u0018\u0001062\u0006\u0010F\u001a\u00020\u00142\u0006\u0010G\u001a\u00020\u00142\u0006\u0010H\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00142\u0006\u0010J\u001a\u00020\fJ\"\u0010Q\u001a\u00020\u001e2\u0006\u0010R\u001a\u00020\u00012\u0006\u0010S\u001a\u00020M2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u0019J\u0016\u0010U\u001a\u00020\u001e2\u0006\u0010R\u001a\u00020\u00012\u0006\u0010S\u001a\u00020MJ\u000e\u0010V\u001a\u00020\u001e2\u0006\u0010R\u001a\u00020\u0001J,\u0010W\u001a\u00020\u001e2\u0006\u0010R\u001a\u00020\u00012\u0006\u0010X\u001a\u00020\u00142\u0014\u0010Y\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010,\u0012\u0004\u0012\u00020\u001e03J\u000e\u0010Z\u001a\u00020\u001e2\u0006\u0010T\u001a\u00020\u0019J3\u0010[\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\\\u001a\u00020\f2\u0006\u0010]\u001a\u00020\f2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u001e0_H\u0000¢\u0006\u0002\b`J\u0016\u0010a\u001a\u00020\u001e2\u0006\u0010R\u001a\u00020\u00012\u0006\u0010E\u001a\u00020,J\u0016\u0010b\u001a\u00020\u001e2\u0006\u0010R\u001a\u00020\u00012\u0006\u0010c\u001a\u00020,J\u000e\u0010d\u001a\u00020\u001e2\u0006\u0010e\u001a\u00020\fJ\u0006\u0010f\u001a\u00020\u001eJ\u000e\u0010g\u001a\u00020\u001e2\u0006\u0010R\u001a\u00020\u0001J\b\u0010h\u001a\u00020\u001eH\u0002R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010)\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\"\u0010-\u001a\u0004\u0018\u00010,2\b\u0010(\u001a\u0004\u0018\u00010,@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0010\u00100\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00102\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010,\u0012\u0004\u0012\u00020\u001e\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00104\u001a\u00020\f2\u0006\u0010(\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u000eR\"\u00107\u001a\u0004\u0018\u0001062\b\u0010(\u001a\u0004\u0018\u000106@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u001e\u0010:\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010+R\u001e\u0010<\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010+R\u001e\u0010>\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010+R\u001e\u0010@\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bA\u0010+R\u001e\u0010B\u001a\u00020\f2\u0006\u0010(\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u000eR\u0010\u0010K\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00190\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010N\u001a\u0004\u0018\u00010M2\b\u0010(\u001a\u0004\u0018\u00010M@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bO\u0010P¨\u0006i"}, d2 = {"Lcom/shilapi/xcertplay/ClusterActivityOutput;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/shilapi/xcertplay/AdbClusterActivity;", "getActivity", "()Ljava/lang/ref/WeakReference;", "setActivity", "(Ljava/lang/ref/WeakReference;)V", "launchPending", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getLaunchPending", "()Z", "setLaunchPending", "(Z)V", "main", "Landroid/os/Handler;", "generation", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "launchToken", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "expectedDisplay", "launchHost", "Landroid/app/Activity;", "legacyPresented", "retryTick", "Ljava/lang/Runnable;", "presented", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "window", "acceptsToken", "token", "hasConfirmedRoute", "routeSettling", "confirm", "display", "retry", "force", "value", "mainTaskId", "getMainTaskId", "()I", "Landroid/view/Surface;", "surface", "getSurface", "()Landroid/view/Surface;", "surfaceOwner", "hostOwner", "onSurface", "Lkotlin/Function1;", com.shilapi.xcertplay.MapEmbedService.KEY_STREAM_ACTIVE, "getStreamActive", "Lcom/shilapi/xcertplay/hud/ClusterTurnGuidance;", "guidance", "getGuidance", "()Lcom/shilapi/xcertplay/hud/ClusterTurnGuidance;", "cardX", "getCardX", "cardY", "getCardY", "cardSize", "getCardSize", "cardOpacity", "getCardOpacity", "cardNight", "getCardNight", "setTurnCard", "next", "x", "y", "size", "opacity", "night", "previewOwner", "previewHost", "Lcom/shilapi/xcertplay/airplay/SafeAreaRect;", "previewRect", "getPreviewRect", "()Lcom/shilapi/xcertplay/airplay/SafeAreaRect;", "beginSafeAreaPreview", "owner", "rect", "host", "updateSafeAreaPreview", "endSafeAreaPreview", "bind", "taskId", "callback", "ensure", "completeLaunch", "current", "accepted", "release", "Lkotlin/Function0;", "completeLaunch$common", "attach", "detach", "old", "setStreamActive", "active", "stopForSettings", "stop", "closeRoute", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterActivityOutput {
    private static boolean cardNight;
    private static volatile int generation;
    private static com.shilapi.xcertplay.hud.ClusterTurnGuidance guidance;
    private static java.lang.Object hostOwner;
    private static boolean launchPending;
    private static volatile java.lang.String launchToken;
    private static boolean legacyPresented;
    private static kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> onSurface;
    private static java.lang.Object previewOwner;
    private static com.shilapi.xcertplay.airplay.SafeAreaRect previewRect;
    private static boolean streamActive;
    private static android.view.Surface surface;
    private static java.lang.Object surfaceOwner;
    public static final com.shilapi.xcertplay.ClusterActivityOutput INSTANCE = new com.shilapi.xcertplay.ClusterActivityOutput();
    private static java.lang.ref.WeakReference<com.shilapi.xcertplay.AdbClusterActivity> activity = new java.lang.ref.WeakReference<>(null);
    private static final android.os.Handler main = new android.os.Handler(android.os.Looper.getMainLooper());
    private static volatile int expectedDisplay = -1;
    private static java.lang.ref.WeakReference<android.app.Activity> launchHost = new java.lang.ref.WeakReference<>(null);
    private static final java.lang.Runnable retryTick = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.ClusterActivityOutput$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            com.shilapi.xcertplay.ClusterActivityOutput.retryTick$lambda$1();
        }
    };
    private static int mainTaskId = -1;
    private static int cardX = 76;
    private static int cardY = 30;
    private static int cardSize = 55;
    private static int cardOpacity = 85;
    private static java.lang.ref.WeakReference<android.app.Activity> previewHost = new java.lang.ref.WeakReference<>(null);

    private ClusterActivityOutput() {
    }

    public final java.lang.ref.WeakReference<com.shilapi.xcertplay.AdbClusterActivity> getActivity() {
        return activity;
    }

    public final void setActivity(java.lang.ref.WeakReference<com.shilapi.xcertplay.AdbClusterActivity> weakReference) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        activity = weakReference;
    }

    public final void fpAssignLaunchQueued(boolean z) {
        launchPending = z;
    }

    public final boolean fpFetchLaunchQueued() {
        return launchPending;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void retryTick$lambda$1() {
        android.app.Activity activity2 = launchHost.get();
        if (activity2 != null) {
            com.shilapi.xcertplay.ClusterActivityOutput clusterActivityOutput = INSTANCE;
            clusterActivityOutput.fpGuard(activity2);
            if (!com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullLegacyDashEnabled(activity2) || legacyPresented) {
                return;
            }
            retry$default(clusterActivityOutput, false, 1, null);
        }
    }

    public final void fpOpPresented(com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity) {
        android.view.Surface surface2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(adbClusterActivity, "window");
        if (!legacyPresented && activity.get() == adbClusterActivity && com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullLegacyDashEnabled(adbClusterActivity) && streamActive && surfaceOwner == adbClusterActivity && (surface2 = surface) != null && surface2.isValid() && fpHoldsConfirmedCourse()) {
            legacyPresented = true;
            main.removeCallbacks(retryTick);
        }
    }

    public final boolean fpOpAcceptsToken(java.lang.String str) {
        if (str == null || !kotlin.jvm.internal.Intrinsics.areEqual(str, launchToken)) {
            return false;
        }
        return (hostOwner == null && previewHost.get() == null) ? false : true;
    }

    public final boolean fpHoldsConfirmedCourse() {
        com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity = activity.get();
        return (adbClusterActivity == null || adbClusterActivity.isFinishing() || adbClusterActivity.isDestroyed() || expectedDisplay <= 0) ? false : true;
    }

    public final boolean fpCourseSettling() {
        if (fpHoldsConfirmedCourse()) {
            return false;
        }
        if (launchPending) {
            return true;
        }
        return launchToken != null && expectedDisplay > 0;
    }

    public final boolean confirm(com.shilapi.xcertplay.AdbClusterActivity window, java.lang.String token, int display) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(window, "window");
        if (fpOpAcceptsToken(token) && display > 0 && display == expectedDisplay && window.getSharedPreferences("zcplay_cluster", 0).getInt("display_id", -1) == display) {
            com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity = window;
            if (com.shilapi.xcertplay.AdbClusterRouter.INSTANCE.enabled(adbClusterActivity)) {
                com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity2 = activity.get();
                if (adbClusterActivity2 != null) {
                    if (adbClusterActivity2 == window) {
                        adbClusterActivity2 = null;
                    }
                    if (adbClusterActivity2 != null) {
                        adbClusterActivity2.finish();
                    }
                }
                activity = new java.lang.ref.WeakReference<>(window);
                launchPending = false;
                main.removeCallbacks(retryTick);
                if (com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullLegacyDashEnabled(adbClusterActivity) && !legacyPresented) {
                    retry$default(this, false, 1, null);
                }
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void retry$default(com.shilapi.xcertplay.ClusterActivityOutput clusterActivityOutput, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        clusterActivityOutput.retry(z);
    }

    public final void retry(boolean force) {
        if (force) {
            legacyPresented = false;
        }
        android.os.Handler handler = main;
        java.lang.Runnable runnable = retryTick;
        handler.removeCallbacks(runnable);
        android.app.Activity activity2 = launchHost.get();
        if (activity2 == null) {
            return;
        }
        if (com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullLegacyDashEnabled(activity2) && legacyPresented) {
            return;
        }
        if (hostOwner == null && previewHost.get() == null) {
            return;
        }
        handler.postDelayed(runnable, 5000L);
    }

    public final int fpFetchMainJobUid() {
        return mainTaskId;
    }

    public final android.view.Surface getSurface() {
        return surface;
    }

    public final boolean fpFetchStreamLive() {
        return streamActive;
    }

    public final com.shilapi.xcertplay.hud.ClusterTurnGuidance fpFetchGuidance() {
        return guidance;
    }

    public final int fpFetchTileX() {
        return cardX;
    }

    public final int fpFetchTileY() {
        return cardY;
    }

    public final int fpFetchTileDim() {
        return cardSize;
    }

    public final int fpFetchTileOpacity() {
        return cardOpacity;
    }

    public final boolean fpFetchTileDark() {
        return cardNight;
    }

    public final void fpAssignTurnTile(com.shilapi.xcertplay.hud.ClusterTurnGuidance clusterTurnGuidance, int i, int i2, int i3, int i4, boolean z) {
        guidance = clusterTurnGuidance;
        cardX = i;
        cardY = i2;
        cardSize = i3;
        cardOpacity = i4;
        cardNight = z;
        com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity = activity.get();
        if (adbClusterActivity != null) {
            adbClusterActivity.updateTurnCard$common();
        }
    }

    public final com.shilapi.xcertplay.airplay.SafeAreaRect fpFetchPreviewRect() {
        return previewRect;
    }

    public static /* synthetic */ void beginSafeAreaPreview$default(com.shilapi.xcertplay.ClusterActivityOutput clusterActivityOutput, java.lang.Object obj, com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect, android.app.Activity activity2, int i, java.lang.Object obj2) {
        if ((i & 4) != 0) {
            activity2 = null;
        }
        clusterActivityOutput.fpBeginGuardedAreaPreview(obj, safeAreaRect, activity2);
    }

    public final void fpBeginGuardedAreaPreview(java.lang.Object obj, com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect, android.app.Activity activity2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(safeAreaRect, "rect");
        previewOwner = obj;
        previewHost = new java.lang.ref.WeakReference<>(activity2);
        fpPatchGuardedAreaPreview(obj, safeAreaRect);
        if (hostOwner != null || activity2 == null) {
            return;
        }
        fpGuard(activity2);
    }

    public final void fpPatchGuardedAreaPreview(java.lang.Object obj, com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(safeAreaRect, "rect");
        if (previewOwner != obj) {
            return;
        }
        previewRect = safeAreaRect.fpBoundTo(com.shilapi.xcertplay.GeelyClusterDisplay.STREAM_WIDTH, 720);
        com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity = activity.get();
        if (adbClusterActivity != null) {
            adbClusterActivity.updateSafeAreaPreview$common();
        }
    }

    public final void fpEndGuardedAreaPreview(java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "owner");
        if (previewOwner != obj) {
            return;
        }
        previewOwner = null;
        previewHost.clear();
        previewRect = null;
        com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity = activity.get();
        if (adbClusterActivity != null) {
            adbClusterActivity.updateSafeAreaPreview$common();
        }
        if (hostOwner == null) {
            fpShutCourse();
        }
    }

    public final void bind(java.lang.Object owner, int taskId, kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> callback) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
        if (hostOwner != owner && !fpHoldsConfirmedCourse() && previewHost.get() == null) {
            generation++;
            launchToken = null;
            expectedDisplay = -1;
            launchPending = false;
        }
        hostOwner = owner;
        if (owner instanceof android.app.Activity) {
            launchHost = new java.lang.ref.WeakReference<>(owner);
        }
        mainTaskId = taskId;
        onSurface = callback;
        callback.invoke(surface);
    }

    public final void fpGuard(android.app.Activity activity2) {
        com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity2, "host");
        android.app.Activity activity3 = activity2;
        if (!com.shilapi.xcertplay.AdbClusterRouter.INSTANCE.enabled(activity3) || activity2.isFinishing() || activity2.isDestroyed()) {
            return;
        }
        if (com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullLegacyDashEnabled(activity3) && legacyPresented && ((adbClusterActivity = activity.get()) == null || adbClusterActivity.isFinishing() || adbClusterActivity.isDestroyed())) {
            return;
        }
        java.lang.Object obj = hostOwner;
        if (obj == activity2 || (obj == null && previewHost.get() == activity2)) {
            launchHost = new java.lang.ref.WeakReference<>(activity2);
            com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity2 = activity.get();
            if ((adbClusterActivity2 == null || adbClusterActivity2.isFinishing() || adbClusterActivity2.isDestroyed()) && !launchPending) {
                launchPending = true;
                generation++;
                final int i = generation;
                final java.lang.String string = java.util.UUID.randomUUID().toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                launchToken = string;
                expectedDisplay = -1;
                final android.content.Context applicationContext = activity2.getApplicationContext();
                final boolean z = hostOwner != null;
                new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.ClusterActivityOutput$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.ClusterActivityOutput.ensure$lambda$9(applicationContext, string, z, i);
                    }
                }, "adb-cluster-launch").start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensure$lambda$9(android.content.Context context, final java.lang.String str, boolean z, final int i) {
        com.shilapi.xcertplay.AdbClusterRouter adbClusterRouter = com.shilapi.xcertplay.AdbClusterRouter.INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(context);
        final com.shilapi.xcertplay.AdbClusterRouter.Result resultLaunch = adbClusterRouter.launch(context, str, z, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.ClusterActivityOutput$$ExternalSyntheticLambda3
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.ClusterActivityOutput.ensure$lambda$9$lambda$6(i, str, ((java.lang.Integer) obj).intValue()));
            }
        });
        main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.ClusterActivityOutput$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.ClusterActivityOutput.ensure$lambda$9$lambda$8(str, i, resultLaunch);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ensure$lambda$9$lambda$6(int i, java.lang.String str, int i2) {
        if (generation != i || !kotlin.jvm.internal.Intrinsics.areEqual(launchToken, str)) {
            return false;
        }
        expectedDisplay = i2;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensure$lambda$9$lambda$8(java.lang.String str, int i, com.shilapi.xcertplay.AdbClusterRouter.Result result) {
        INSTANCE.completeLaunch$common(str, generation == i, result.getSuccess(), new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.ClusterActivityOutput$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return kotlin.Unit.INSTANCE;
            }
        });
    }

    public final void completeLaunch$common(java.lang.String token, boolean current, boolean accepted, kotlin.jvm.functions.Function0<kotlin.Unit> release) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(release, "release");
        if (!current) {
            release.invoke();
            return;
        }
        launchPending = false;
        if (fpHoldsConfirmedCourse()) {
            return;
        }
        if (!accepted) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(launchToken, token)) {
                launchToken = null;
                expectedDisplay = -1;
            }
            release.invoke();
        }
        retry$default(this, false, 1, null);
    }

    public final void attach(java.lang.Object owner, android.view.Surface next) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(next, "next");
        surfaceOwner = owner;
        surface = next;
        kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> function1 = onSurface;
        if (function1 != null) {
            function1.invoke(next);
        }
    }

    public final void detach(java.lang.Object owner, android.view.Surface old) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(old, "old");
        if (surfaceOwner == owner && surface == old) {
            surfaceOwner = null;
            surface = null;
            kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> function1 = onSurface;
            if (function1 != null) {
                function1.invoke((java.lang.Object) null);
            }
        }
    }

    public final void fpAssignStreamLive(boolean z) {
        streamActive = z;
        com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity = activity.get();
        if (adbClusterActivity != null) {
            adbClusterActivity.updateStream$common();
        }
    }

    public final void fpHaltForPrefs() {
        fpShutCourse();
    }

    public final void stop(java.lang.Object owner) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        if (hostOwner != owner) {
            return;
        }
        fpShutCourse();
    }

    private final void fpShutCourse() {
        android.app.Activity activity2 = launchHost.get();
        android.content.Context applicationContext = activity2 != null ? activity2.getApplicationContext() : null;
        generation++;
        legacyPresented = false;
        launchToken = null;
        expectedDisplay = -1;
        launchHost.clear();
        if (applicationContext != null) {
            main.removeCallbacks(retryTick);
        }
        kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> function1 = onSurface;
        if (function1 != null) {
            function1.invoke((java.lang.Object) null);
        }
        onSurface = null;
        hostOwner = null;
        mainTaskId = -1;
        surface = null;
        surfaceOwner = null;
        launchPending = false;
        guidance = null;
        previewOwner = null;
        previewHost.clear();
        previewRect = null;
        fpAssignStreamLive(false);
        com.shilapi.xcertplay.AdbClusterActivity adbClusterActivity = activity.get();
        activity.clear();
        if (adbClusterActivity != null) {
            adbClusterActivity.finish();
        }
    }
}
