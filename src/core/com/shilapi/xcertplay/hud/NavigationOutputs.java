package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: NavigationOutputs.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0010J\u000e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0010J\u000e\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\rJ\u000e\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\rJ\u000e\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0016J\u001a\u0010\"\u001a\u00020\u00142\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00140\u0012J\u001a\u0010$\u001a\u00020\u00142\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00140\u0012J\u000e\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u0016J\u000e\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020)J\u001e\u0010*\u001a\u00020\u00142\u0016\u0010+\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0012J\u0006\u0010,\u001a\u00020\u0014J\u0006\u0010-\u001a\u00020\u0014J\b\u0010.\u001a\u0004\u0018\u00010/J\b\u00100\u001a\u00020\u0019H\u0002J\b\u00101\u001a\u00020\u0014H\u0002J\u0010\u00102\u001a\u00020\u00142\b\b\u0002\u00103\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/shilapi/xcertplay/hud/NavigationOutputs;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "lock", "route", "Lcom/shilapi/xcertplay/hud/RouteGuidanceState;", "song", "Lcom/shilapi/xcertplay/hud/ClusterSongState;", "call", "Lcom/shilapi/xcertplay/hud/CarPlayCallState;", "outputs", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/shilapi/xcertplay/hud/VehicleNavigationOutput;", "Lcom/shilapi/xcertplay/hud/NavigationOutputWorker;", "app", "Landroid/content/Context;", "overlayListener", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/hud/ClusterTurnGuidance;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "streamControl", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "mapVisible", "published", "Lcom/shilapi/xcertplay/hud/NavigationOutputState;", "onAppOpened", "context", "start", "register", "output", "unregister", "setClusterMapShown", "shown", "setClusterStreamControl", "control", "clearClusterStreamControl", "requestClusterStreamVisible", "visible", "onFrame", "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "setTurnOverlayListener", "listener", "refreshTurnOverlay", "carPlaySessionStarted", "carPlayCall", "Lcom/shilapi/xcertplay/hud/CarPlayCallCard;", "snapshot", "publish", "endNow", "preserveTurnOverlay", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NavigationOutputs {
    private static volatile android.content.Context app;
    private static boolean mapVisible;
    private static volatile kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.hud.ClusterTurnGuidance, kotlin.Unit> overlayListener;
    private static com.shilapi.xcertplay.hud.NavigationOutputState published;
    private static volatile kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> streamControl;
    public static final com.shilapi.xcertplay.hud.NavigationOutputs INSTANCE = new com.shilapi.xcertplay.hud.NavigationOutputs();
    private static final java.lang.Object lock = new java.lang.Object();
    private static final com.shilapi.xcertplay.hud.RouteGuidanceState route = new com.shilapi.xcertplay.hud.RouteGuidanceState(null, 120000000000L, 8000000000L, true, 0, 17, null);
    private static final com.shilapi.xcertplay.hud.ClusterSongState song = new com.shilapi.xcertplay.hud.ClusterSongState();
    private static final com.shilapi.xcertplay.hud.CarPlayCallState call = new com.shilapi.xcertplay.hud.CarPlayCallState(null, 1, null);
    private static final java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.hud.VehicleNavigationOutput, com.shilapi.xcertplay.hud.NavigationOutputWorker> outputs = new java.util.concurrent.ConcurrentHashMap<>();

    private NavigationOutputs() {
    }

    public final void fpOnClientOpened(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        app = context.getApplicationContext();
        com.shilapi.xcertplay.network.WifiScanPause.INSTANCE.fpRecoverIfNeeded(context);
    }

    public final void start(final android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        app = context.getApplicationContext();
        com.shilapi.xcertplay.telecom.PhoneAudioRoute phoneAudioRoute = com.shilapi.xcertplay.telecom.PhoneAudioRoute.INSTANCE;
        android.content.Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        phoneAudioRoute.attach(applicationContext);
        for (java.util.Map.Entry<com.shilapi.xcertplay.hud.VehicleNavigationOutput, com.shilapi.xcertplay.hud.NavigationOutputWorker> entry : outputs.entrySet()) {
            final com.shilapi.xcertplay.hud.VehicleNavigationOutput key = entry.getKey();
            entry.getValue().start(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.NavigationOutputs$$ExternalSyntheticLambda3
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.hud.NavigationOutputs.start$lambda$1$lambda$0(key, context);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit start$lambda$1$lambda$0(com.shilapi.xcertplay.hud.VehicleNavigationOutput vehicleNavigationOutput, android.content.Context context) {
        android.content.Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        vehicleNavigationOutput.initialize(applicationContext);
        return kotlin.Unit.INSTANCE;
    }

    public final void register(final com.shilapi.xcertplay.hud.VehicleNavigationOutput output) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(output, "output");
        final android.content.Context context = app;
        if (context == null) {
            return;
        }
        com.shilapi.xcertplay.hud.NavigationOutputWorker navigationOutputWorker = new com.shilapi.xcertplay.hud.NavigationOutputWorker("zcplay-navigation-output", new com.shilapi.xcertplay.hud.NavigationOutputs$register$worker$1(output));
        if (outputs.putIfAbsent(output, navigationOutputWorker) != null) {
            return;
        }
        navigationOutputWorker.start(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.NavigationOutputs$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.hud.NavigationOutputs.register$lambda$2(output, context);
            }
        });
        navigationOutputWorker.submit(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.NavigationOutputs$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.hud.NavigationOutputs.register$lambda$3(output);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit register$lambda$2(com.shilapi.xcertplay.hud.VehicleNavigationOutput vehicleNavigationOutput, android.content.Context context) {
        vehicleNavigationOutput.initialize(context);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit register$lambda$3(com.shilapi.xcertplay.hud.VehicleNavigationOutput vehicleNavigationOutput) {
        vehicleNavigationOutput.update(INSTANCE.snapshot());
        return kotlin.Unit.INSTANCE;
    }

    public final void unregister(com.shilapi.xcertplay.hud.VehicleNavigationOutput output) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(output, "output");
        com.shilapi.xcertplay.hud.NavigationOutputWorker navigationOutputWorkerRemove = outputs.remove(output);
        if (navigationOutputWorkerRemove != null) {
            navigationOutputWorkerRemove.clear();
        }
    }

    public final void fpAssignDashAtlasShown(boolean z) {
        synchronized (lock) {
            mapVisible = z;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        publish();
    }

    public final void fpAssignDashStreamControl(kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "control");
        streamControl = function1;
    }

    public final void fpPurgeDashStreamControl(kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "control");
        if (kotlin.jvm.internal.Intrinsics.areEqual(streamControl, function1)) {
            streamControl = null;
        }
    }

    public final void fpReqDashStreamVisible(boolean z) {
        kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1 = streamControl;
        if (function1 != null) {
            function1.invoke(java.lang.Boolean.valueOf(z));
        }
    }

    public final void onFrame(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame) {
        boolean zAccept;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        synchronized (lock) {
            int messageId = frame.getMessageId();
            if (messageId != 16725) {
                if (messageId == 20481) {
                    song.accept(frame);
                } else if (messageId != 20993 && messageId != 20994) {
                    return;
                } else {
                    route.accept(frame.getMessageId(), frame.getPayload());
                }
                zAccept = false;
            } else {
                zAccept = call.accept(frame);
            }
            if (zAccept) {
                com.shilapi.xcertplay.telecom.PhoneAudioRoute.INSTANCE.carPlayCall(carPlayCall() != null);
            }
            publish();
        }
    }

    public final void fpAssignTurnLayerSink(kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.hud.ClusterTurnGuidance, kotlin.Unit> function1) {
        kotlin.Unit unit;
        overlayListener = function1;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.NavigationOutputs navigationOutputs = this;
            if (function1 != null) {
                function1.invoke(snapshot().fpFetchGuidance());
                unit = kotlin.Unit.INSTANCE;
            } else {
                unit = null;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    public final void fpSyncTurnLayer() {
        publish();
    }

    public final void fpAutoStreamSessStarted() {
        publish();
    }

    public final com.shilapi.xcertplay.hud.CarPlayCallCard carPlayCall() {
        com.shilapi.xcertplay.hud.CarPlayCallCard last;
        synchronized (lock) {
            last = call.getLast();
        }
        return last;
    }

    private final com.shilapi.xcertplay.hud.NavigationOutputState snapshot() {
        com.shilapi.xcertplay.hud.NavigationOutputState navigationOutputState;
        synchronized (lock) {
            com.shilapi.xcertplay.hud.AppleRouteManeuver appleRouteManeuverFpActiveApple = route.fpActiveApple();
            navigationOutputState = new com.shilapi.xcertplay.hud.NavigationOutputState(appleRouteManeuverFpActiveApple != null ? com.shilapi.xcertplay.hud.ClusterTurnGuidance.copy$default(com.shilapi.xcertplay.hud.ClusterTurnGuidance.INSTANCE.from$shared(com.shilapi.xcertplay.hud.NavigationManeuverFrame.INSTANCE.from(appleRouteManeuverFpActiveApple)), 0, 0, 0, null, appleRouteManeuverFpActiveApple.fpFetchArrivalEpochSeconds(), appleRouteManeuverFpActiveApple.getRemainingSeconds(), appleRouteManeuverFpActiveApple.getRemainingMeters(), 15, null) : null, song.getLast(), call.getLast(), mapVisible);
        }
        return navigationOutputState;
    }

    private final void publish() {
        synchronized (lock) {
            final com.shilapi.xcertplay.hud.NavigationOutputState navigationOutputStateSnapshot = INSTANCE.snapshot();
            if (kotlin.jvm.internal.Intrinsics.areEqual(navigationOutputStateSnapshot, published)) {
                return;
            }
            published = navigationOutputStateSnapshot;
            com.zcplay.plugin.sdk.PluginRegistry pluginRegistry = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE;
            com.shilapi.xcertplay.hud.ClusterTurnGuidance clusterTurnGuidanceFpFetchGuidance = navigationOutputStateSnapshot.fpFetchGuidance();
            kotlin.Unit unit = null;
            pluginRegistry.setNavigationGuidance(clusterTurnGuidanceFpFetchGuidance != null ? new com.zcplay.plugin.sdk.NavigationGuidance(clusterTurnGuidanceFpFetchGuidance.getIcon(), clusterTurnGuidanceFpFetchGuidance.getRoundaboutExit(), clusterTurnGuidanceFpFetchGuidance.getDistanceMeters(), clusterTurnGuidanceFpFetchGuidance.getRoad(), clusterTurnGuidanceFpFetchGuidance.getRemainingMeters(), clusterTurnGuidanceFpFetchGuidance.getRemainingSeconds()) : null);
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.hud.NavigationOutputs navigationOutputs = this;
                kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.hud.ClusterTurnGuidance, kotlin.Unit> function1 = overlayListener;
                if (function1 != null) {
                    function1.invoke(navigationOutputStateSnapshot.fpFetchGuidance());
                    unit = kotlin.Unit.INSTANCE;
                }
                kotlin.Result.constructor-impl(unit);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            for (java.util.Map.Entry<com.shilapi.xcertplay.hud.VehicleNavigationOutput, com.shilapi.xcertplay.hud.NavigationOutputWorker> entry : outputs.entrySet()) {
                final com.shilapi.xcertplay.hud.VehicleNavigationOutput key = entry.getKey();
                entry.getValue().submit(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.NavigationOutputs$$ExternalSyntheticLambda2
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.hud.NavigationOutputs.publish$lambda$14$lambda$13(key, navigationOutputStateSnapshot);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit publish$lambda$14$lambda$13(com.shilapi.xcertplay.hud.VehicleNavigationOutput vehicleNavigationOutput, com.shilapi.xcertplay.hud.NavigationOutputState navigationOutputState) {
        vehicleNavigationOutput.update(navigationOutputState);
        return kotlin.Unit.INSTANCE;
    }

    public static /* synthetic */ void endNow$default(com.shilapi.xcertplay.hud.NavigationOutputs navigationOutputs, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        navigationOutputs.fpOpEndNow(z);
    }

    public final void fpOpEndNow(boolean z) {
        synchronized (lock) {
            try {
                if (z) {
                    route.fpOpHoldAcrossDrop();
                } else {
                    route.clear();
                }
                song.clear();
                call.clear();
                mapVisible = false;
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        com.shilapi.xcertplay.telecom.PhoneAudioRoute.INSTANCE.carPlayCall(false);
        publish();
        java.util.Collection<com.shilapi.xcertplay.hud.NavigationOutputWorker> collectionValues = outputs.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((com.shilapi.xcertplay.hud.NavigationOutputWorker) it.next()).clear();
        }
    }
}
