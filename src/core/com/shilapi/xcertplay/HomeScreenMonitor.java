package com.shilapi.xcertplay;

/* JADX INFO: compiled from: HomeScreenMonitor.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\r\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001d\u001a\u00020\u0007J\u0006\u0010\u001e\u001a\u00020\u0007J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0013H\u0002J\u0010\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0013H\u0002J\b\u0010\"\u001a\u00020\u0007H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\n \n*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006$"}, d2 = {"Lcom/shilapi/xcertplay/HomeScreenMonitor;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "onChange", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "kotlin.jvm.PlatformType", "main", "Landroid/os/Handler;", "executor", "Ljava/util/concurrent/ScheduledExecutorService;", "since", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "newestTime", "newestPackage", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "reported", "Ljava/lang/Boolean;", "homePackages", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "listener", "active", "running", "getRunning", "()Z", "start", "stop", "handleForegroundPackage", "pkg", "isHomePackage", "poll", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HomeScreenMonitor {
    private static final long FIRST_LOOK_BACK_MILLIS = 600000;
    private static final long OVERLAP_MILLIS = 2000;
    private static final long POLL_MILLIS = 500;
    private static volatile kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> foregroundListener;
    private volatile boolean active;
    private final android.content.Context context;
    private java.util.concurrent.ScheduledExecutorService executor;
    private volatile java.util.Set<java.lang.String> homePackages;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> listener;
    private final android.os.Handler main;
    private java.lang.String newestPackage;
    private long newestTime;
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> onChange;
    private volatile java.lang.Boolean reported;
    private long since;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.HomeScreenMonitor.Companion INSTANCE = new com.shilapi.xcertplay.HomeScreenMonitor.Companion(null);
    private static final java.util.Set<java.lang.String> HOME_PACKAGES = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"com.android.launcher3", "com.byd.launchermap", "com.byd.naviauto", "com.byd.mycar"});
    private static final java.util.Set<java.lang.String> KNOWN_CAR_LAUNCHERS = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"com.smg.dydesktop", "com.smg.dydesktop.pro", "com.dy.launcher", "com.king.dyzm", "com.king.diyou", "com.dudu.android.launcher", "com.dudu.android.launcher.mini", "com.tencent.autolauncher", "com.mx.launcher"});

    /* JADX WARN: Multi-variable type inference failed */
    public HomeScreenMonitor(android.content.Context context, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onChange");
        this.onChange = function1;
        this.context = context.getApplicationContext();
        this.main = new android.os.Handler(android.os.Looper.getMainLooper());
        this.homePackages = kotlin.collections.SetsKt.plus(HOME_PACKAGES, KNOWN_CAR_LAUNCHERS);
        this.listener = new com.shilapi.xcertplay.HomeScreenMonitor$listener$1(this);
    }

    public final boolean fpFetchRunning() {
        return this.active || this.executor != null;
    }

    public final void start() {
        if (fpFetchRunning()) {
            return;
        }
        this.active = true;
        this.reported = null;
        com.shilapi.xcertplay.HomeScreenMonitor.Companion companion = INSTANCE;
        android.content.Context context = this.context;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "context");
        this.homePackages = companion.fpProbeHomePackages(context);
        foregroundListener = this.listener;
        android.content.Context context2 = this.context;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context2, "context");
        if (companion.fpHoldsAccess(context2)) {
            this.since = java.lang.System.currentTimeMillis() - 600000;
            this.newestTime = 0L;
            this.newestPackage = null;
            java.util.concurrent.ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.HomeScreenMonitor$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.ThreadFactory
                public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                    return com.shilapi.xcertplay.HomeScreenMonitor.start$lambda$1(runnable);
                }
            });
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.HomeScreenMonitor$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.poll();
                }
            }, 0L, 500L, java.util.concurrent.TimeUnit.MILLISECONDS);
            this.executor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread start$lambda$1(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "diplay-home-monitor");
        thread.setDaemon(true);
        return thread;
    }

    public final void stop() {
        this.active = false;
        if (foregroundListener == this.listener) {
            foregroundListener = null;
        }
        java.util.concurrent.ScheduledExecutorService scheduledExecutorService = this.executor;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
        this.executor = null;
        this.main.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleForegroundPackage(java.lang.String pkg) {
        if (fpFetchRunning()) {
            final boolean zFpVerifyHomePackage = fpVerifyHomePackage(pkg);
            if (kotlin.jvm.internal.Intrinsics.areEqual(java.lang.Boolean.valueOf(zFpVerifyHomePackage), this.reported)) {
                return;
            }
            this.reported = java.lang.Boolean.valueOf(zFpVerifyHomePackage);
            this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.HomeScreenMonitor$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.HomeScreenMonitor.handleForegroundPackage$lambda$3(this.f$0, zFpVerifyHomePackage);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleForegroundPackage$lambda$3(com.shilapi.xcertplay.HomeScreenMonitor homeScreenMonitor, boolean z) {
        if (homeScreenMonitor.fpFetchRunning()) {
            homeScreenMonitor.onChange.invoke(java.lang.Boolean.valueOf(z));
        }
    }

    private final boolean fpVerifyHomePackage(java.lang.String str) {
        return this.homePackages.contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void poll() {
        java.lang.Object obj;
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.HomeScreenMonitor homeScreenMonitor = this;
            obj = kotlin.Result.constructor-impl(((android.app.usage.UsageStatsManager) this.context.getSystemService(android.app.usage.UsageStatsManager.class)).queryEvents(this.since, jCurrentTimeMillis));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        android.app.usage.UsageEvents usageEvents = (android.app.usage.UsageEvents) obj;
        if (usageEvents == null) {
            return;
        }
        android.app.usage.UsageEvents.Event event = new android.app.usage.UsageEvents.Event();
        while (usageEvents.hasNextEvent()) {
            usageEvents.getNextEvent(event);
            if (event.getEventType() == 1 && event.getTimeStamp() >= this.newestTime) {
                java.lang.String packageName = event.getPackageName();
                this.newestTime = event.getTimeStamp();
                this.newestPackage = packageName;
            }
        }
        this.since = kotlin.ranges.RangesKt.coerceAtLeast(jCurrentTimeMillis - 2000, this.since);
        java.lang.String str = this.newestPackage;
        if (str == null) {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        handleForegroundPackage(str);
    }

    /* JADX INFO: compiled from: HomeScreenMonitor.kt */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\nJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/HomeScreenMonitor$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "POLL_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "OVERLAP_MILLIS", "FIRST_LOOK_BACK_MILLIS", "foregroundListener", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "notifyForegroundPackage", "pkg", "HOME_PACKAGES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getHOME_PACKAGES", "()Ljava/util/Set;", "KNOWN_CAR_LAUNCHERS", "getKNOWN_CAR_LAUNCHERS", "hasAccess", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "queryHomePackages", "defaultHome", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void fpSignalFgPackage(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "pkg");
            kotlin.jvm.functions.Function1 function1 = com.shilapi.xcertplay.HomeScreenMonitor.foregroundListener;
            if (function1 != null) {
                function1.invoke(str);
            }
        }

        public final java.util.Set<java.lang.String> fpFetchPackages() {
            return com.shilapi.xcertplay.HomeScreenMonitor.HOME_PACKAGES;
        }

        public final java.util.Set<java.lang.String> fpFetchLaunchers() {
            return com.shilapi.xcertplay.HomeScreenMonitor.KNOWN_CAR_LAUNCHERS;
        }

        public final boolean fpHoldsAccess(android.content.Context context) {
            java.lang.Object obj;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.HomeScreenMonitor.Companion companion2 = this;
                obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(((android.app.AppOpsManager) context.getSystemService(android.app.AppOpsManager.class)).checkOpNoThrow("android:get_usage_stats", android.os.Process.myUid(), context.getPackageName()) == 0));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = false;
            }
            return ((java.lang.Boolean) obj).booleanValue();
        }

        public final java.util.Set<java.lang.String> fpProbeHomePackages(android.content.Context context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            java.util.Set<java.lang.String> mutableSet = kotlin.collections.CollectionsKt.toMutableSet(kotlin.collections.SetsKt.plus(fpFetchPackages(), fpFetchLaunchers()));
            java.lang.String strFpBaseHome = fpBaseHome(context);
            if (strFpBaseHome != null) {
                mutableSet.add(strFpBaseHome);
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.HomeScreenMonitor.Companion companion2 = this;
                android.content.pm.PackageManager packageManager = context.getPackageManager();
                android.content.Intent intentAddCategory = new android.content.Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(intentAddCategory, "addCategory(...)");
                java.util.List<android.content.pm.ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intentAddCategory, 131072);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
                java.util.Iterator<android.content.pm.ResolveInfo> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    android.content.pm.ActivityInfo activityInfo = it.next().activityInfo;
                    java.lang.String str = activityInfo != null ? activityInfo.packageName : null;
                    java.lang.String str2 = str;
                    if (str2 != null && str2.length() != 0 && !kotlin.jvm.internal.Intrinsics.areEqual(str, "android") && !kotlin.jvm.internal.Intrinsics.areEqual(str, context.getPackageName())) {
                        mutableSet.add(str);
                    }
                }
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                return mutableSet;
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                return mutableSet;
            }
        }

        public final java.lang.String fpBaseHome(android.content.Context context) {
            java.lang.Object obj;
            android.content.pm.ActivityInfo activityInfo;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.HomeScreenMonitor.Companion companion2 = this;
                android.content.pm.ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(new android.content.Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME"), 65536);
                obj = kotlin.Result.constructor-impl((resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? null : activityInfo.packageName);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = null;
            }
            java.lang.String str = (java.lang.String) obj;
            if (str == null || kotlin.jvm.internal.Intrinsics.areEqual(str, "android") || kotlin.jvm.internal.Intrinsics.areEqual(str, context.getPackageName())) {
                return null;
            }
            return str;
        }
    }
}
