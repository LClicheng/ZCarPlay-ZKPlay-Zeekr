package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayController.kt */
@kotlin.Metadata(d1 = {"\u0000O\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J.\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001bH\u0016J\u0010\u0010\u001d\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J.\u0010\u001e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00132\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001bH\u0016J\u0010\u0010!\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\""}, d2 = {"com/shilapi/xcertplay/orchestration/CarPlayController$sessionListener$1", "Lcom/shilapi/xcertplay/airplay/AirPlaySessionListener;", "wantsTrace", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getWantsTrace", "()Z", "onVideoFrameRendered", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "session", "Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "onCornerMask", "png", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "displayWidth", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onSessionActive", "onSessionEnded", "onTransportError", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onDeviceInfo", "info", "Lcom/shilapi/xcertplay/airplay/AirPlayDeviceInfo;", "onHostUiRequested", "onRemoteControlMessage", "streamId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onVideoPlaybackUiRequested", "onCommand", "type", "params", "onDebugLog", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayController$sessionListener$1 implements com.shilapi.xcertplay.airplay.AirPlaySessionListener {
    final /* synthetic */ com.shilapi.xcertplay.orchestration.CarPlayController this$0;

    CarPlayController$sessionListener$1(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        this.this$0 = carPlayController;
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
    public void onTcpAccepted(com.shilapi.xcertplay.airplay.AirPlayTcpAccepted airPlayTcpAccepted) {
        super.onTcpAccepted(airPlayTcpAccepted);
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
    public boolean getWantsTrace() {
        com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener = this.this$0.uiListener;
        return (airPlaySessionListener != null && airPlaySessionListener.getWantsTrace()) || com.shilapi.xcertplay.DiagnosticLog.isLoggable("DiPlayTrace", 2);
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
    public void onVideoFrameRendered(com.shilapi.xcertplay.airplay.AirPlaySession session) {
        com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        if (this.this$0.closed || session.isClosed$shared() || this.this$0.activeSession != session || (airPlaySessionListener = this.this$0.uiListener) == null) {
            return;
        }
        airPlaySessionListener.onVideoFrameRendered(session);
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
    public void onCornerMask(com.shilapi.xcertplay.airplay.AirPlaySession session, byte[] png, int displayWidth) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(png, "png");
        if (this.this$0.closed || session.isClosed$shared()) {
            return;
        }
        if (this.this$0.activeSession == null || this.this$0.activeSession == session) {
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this.this$0;
            byte[] bArrCopyOf = java.util.Arrays.copyOf(png, png.length);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            carPlayController.currentCornerMask = new com.shilapi.xcertplay.orchestration.CarPlayController.SessionCornerMask(session, bArrCopyOf, displayWidth);
            com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener = this.this$0.uiListener;
            if (airPlaySessionListener != null) {
                airPlaySessionListener.onCornerMask(session, png, displayWidth);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
    public void onSessionActive(final com.shilapi.xcertplay.airplay.AirPlaySession session) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        this.this$0.wiredSessionActive = true;
        com.shilapi.xcertplay.orchestration.WiredStartWatchdog wiredStartWatchdog = this.this$0.wiredStartWatchdog;
        if (wiredStartWatchdog != null) {
            wiredStartWatchdog.sessionActive();
        }
        com.shilapi.xcertplay.orchestration.CarPlayController.SessionCornerMask sessionCornerMask = this.this$0.currentCornerMask;
        if ((sessionCornerMask != null ? sessionCornerMask.getSession() : null) != session) {
            this.this$0.currentCornerMask = null;
        }
        boolean z = this.this$0.activeSession != session;
        if (z) {
            if (this.this$0.config.getTransport() == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRED) {
                this.this$0.wiredBluetoothHandoffRequested.set(false);
                java.lang.Object obj = this.this$0.wirelessResourceLock;
                com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this.this$0;
                synchronized (obj) {
                    com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff = carPlayController.bluetoothMediaHandoff;
                    if (carPlayBluetoothMediaHandoff != null) {
                        carPlayBluetoothMediaHandoff.close();
                    }
                    carPlayController.bluetoothMediaHandoff = null;
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                }
            }
            com.shilapi.xcertplay.hud.NavigationOutputs navigationOutputs = com.shilapi.xcertplay.hud.NavigationOutputs.INSTANCE;
            android.content.Context context = this.this$0.appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "access$getAppContext$p(...)");
            navigationOutputs.start(context);
            com.shilapi.xcertplay.hud.NavigationOutputs.INSTANCE.fpAutoStreamSessStarted();
            com.shilapi.xcertplay.glance.CarPlayGlance.INSTANCE.fpAssignConnected(true);
            if (this.this$0.getVideoListener() != null) {
                com.shilapi.xcertplay.airplay.VideoPlaybackDelivery videoPlaybackAllowed$shared = session.setVideoPlaybackAllowed$shared(com.shilapi.xcertplay.airplay.VideoInCar.INSTANCE.getAllowed());
                this.this$0.debugLog("video in car session allowed=" + com.shilapi.xcertplay.airplay.VideoInCar.INSTANCE.getAllowed() + " delivery=" + videoPlaybackAllowed$shared);
            }
        }
        this.this$0.activeSession = session;
        android.content.SharedPreferences sharedPreferences = this.this$0.appContext.getSharedPreferences("xcertplay_airplay", 0);
        if (sharedPreferences.getBoolean("bt_suspend_during_carplay", false)) {
            com.shilapi.xcertplay.hud.BluetoothRadioPause bluetoothRadioPause = com.shilapi.xcertplay.hud.BluetoothRadioPause.INSTANCE;
            android.content.Context context2 = this.this$0.appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context2, "access$getAppContext$p(...)");
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController2 = this.this$0;
            kotlin.jvm.internal.Intrinsics.checkNotNull(sharedPreferences);
            long jFpBtSuspendWaitMs = carPlayController2.fpBtSuspendWaitMs(sharedPreferences);
            final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController3 = this.this$0;
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$sessionListener$1$$ExternalSyntheticLambda1
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.orchestration.CarPlayController$sessionListener$1.onSessionActive$lambda$1(carPlayController3, (java.lang.String) obj2);
                }
            };
            final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController4 = this.this$0;
            bluetoothRadioPause.suspend(context2, carPlayController2, jFpBtSuspendWaitMs, function1, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$sessionListener$1$$ExternalSyntheticLambda2
                public final java.lang.Object invoke() {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.orchestration.CarPlayController$sessionListener$1.onSessionActive$lambda$2(carPlayController4, session));
                }
            });
        }
        if (z) {
            this.this$0.fpRecoverDashboardContent(session);
        }
        com.shilapi.xcertplay.orchestration.CarPlayController carPlayController5 = this.this$0;
        java.lang.String strFpFetchCtlUid = session.fpFetchCtlUid();
        if (strFpFetchCtlUid == null) {
            strFpFetchCtlUid = "unknown";
        }
        carPlayController5.debugLog("AirPlay session active controller=" + strFpFetchCtlUid + " peer=" + session.getHost());
        com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener = this.this$0.uiListener;
        if (airPlaySessionListener != null) {
            airPlaySessionListener.onSessionActive(session);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onSessionActive$lambda$1(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        carPlayController.debugLog(str);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onSessionActive$lambda$2(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
        return (carPlayController.closed || carPlayController.activeSession != airPlaySession || airPlaySession.isClosed$shared()) ? false : true;
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
    public void onSessionEnded(com.shilapi.xcertplay.airplay.AirPlaySession session) {
        kotlin.Pair pair;
        kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> function1FpFetchPlaybackSink;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        com.shilapi.xcertplay.orchestration.CarPlayController.SessionCornerMask sessionCornerMask = this.this$0.currentCornerMask;
        if ((sessionCornerMask != null ? sessionCornerMask.getSession() : null) == session) {
            this.this$0.currentCornerMask = null;
        }
        if (this.this$0.activeSession == session) {
            this.this$0.activeSession = null;
            if (this.this$0.config.getTransport() == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRED) {
                this.this$0.wiredBluetoothHandoffRequested.set(false);
                this.this$0.wiredPeerDeviceName = null;
                java.lang.Object obj = this.this$0.wirelessResourceLock;
                com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this.this$0;
                synchronized (obj) {
                    com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff = carPlayController.bluetoothMediaHandoff;
                    if (carPlayBluetoothMediaHandoff != null) {
                        carPlayBluetoothMediaHandoff.close();
                    }
                    carPlayController.bluetoothMediaHandoff = null;
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                }
            }
            java.lang.Object obj2 = this.this$0.albumReplayLock;
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController2 = this.this$0;
            synchronized (obj2) {
                carPlayController2.initialArtworkReplay = null;
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            }
            com.shilapi.xcertplay.hud.NavigationOutputs.INSTANCE.fpOpEndNow(!this.this$0.closed && this.this$0.config.getTransport() == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRELESS);
            com.shilapi.xcertplay.hud.BluetoothRadioPause bluetoothRadioPause = com.shilapi.xcertplay.hud.BluetoothRadioPause.INSTANCE;
            android.content.Context context = this.this$0.appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "access$getAppContext$p(...)");
            final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController3 = this.this$0;
            bluetoothRadioPause.resume(context, carPlayController3, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$sessionListener$1$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj3) {
                    return com.shilapi.xcertplay.orchestration.CarPlayController$sessionListener$1.onSessionEnded$lambda$5(carPlayController3, (java.lang.String) obj3);
                }
            });
            com.shilapi.xcertplay.glance.CarPlayGlance.INSTANCE.fpAssignConnected(false);
            com.shilapi.xcertplay.orchestration.CarPlayVideoListener videoListener = this.this$0.getVideoListener();
            if (videoListener != null) {
                videoListener.onVideoSessionEnded();
            }
            com.shilapi.xcertplay.media.CarPlayPlaybackStatus carPlayPlaybackStatus = this.this$0.playbackStatus;
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController4 = this.this$0;
            synchronized (carPlayPlaybackStatus) {
                boolean playing = carPlayController4.playbackStatus.getPlaying();
                com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlayingClearAll = carPlayController4.playbackStatus.clearAll();
                pair = carPlayNowPlayingClearAll != null ? kotlin.TuplesKt.to(carPlayNowPlayingClearAll, java.lang.Boolean.valueOf(playing)) : null;
            }
            if (pair != null) {
                com.shilapi.xcertplay.orchestration.CarPlayController carPlayController5 = this.this$0;
                com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying = (com.shilapi.xcertplay.media.CarPlayNowPlaying) pair.component1();
                boolean zBooleanValue = ((java.lang.Boolean) pair.component2()).booleanValue();
                kotlin.jvm.functions.Function1<com.shilapi.xcertplay.media.CarPlayNowPlaying, kotlin.Unit> function1FpFetchNowPlayingSink = carPlayController5.fpFetchNowPlayingSink();
                if (function1FpFetchNowPlayingSink != null) {
                    function1FpFetchNowPlayingSink.invoke(carPlayNowPlaying);
                }
                if (zBooleanValue && (function1FpFetchPlaybackSink = carPlayController5.fpFetchPlaybackSink()) != null) {
                    function1FpFetchPlaybackSink.invoke(false);
                }
            }
        }
        this.this$0.debugLog("AirPlay session ended peer=" + session.getHost());
        com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener = this.this$0.uiListener;
        if (airPlaySessionListener != null) {
            airPlaySessionListener.onSessionEnded(session);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onSessionEnded$lambda$5(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        carPlayController.debugLog(str);
        return kotlin.Unit.INSTANCE;
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
    public void onTransportError(java.lang.String message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        this.this$0.debugLog("AirPlay transport error: " + message);
        com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener = this.this$0.uiListener;
        if (airPlaySessionListener != null) {
            airPlaySessionListener.onTransportError(message);
        }
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
    public void onDeviceInfo(com.shilapi.xcertplay.airplay.AirPlaySession session, com.shilapi.xcertplay.airplay.AirPlayDeviceInfo info) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(info, "info");
        if (this.this$0.config.getTransport() == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRED) {
            this.this$0.wiredPeerDeviceName = info.getName();
        }
        this.this$0.debugLog("AirPlay device info name=" + info.getName() + " deviceId=" + info.getDeviceId() + " wifiMac=" + info.fpFetchWlanMac() + " model=" + info.getModel());
        com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener = this.this$0.uiListener;
        if (airPlaySessionListener != null) {
            airPlaySessionListener.onDeviceInfo(session, info);
        }
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
    public void onHostUiRequested(com.shilapi.xcertplay.airplay.AirPlaySession session) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        this.this$0.debugLog("CarPlay requested the car UI; opening the head-unit home screen");
        com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this.this$0;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.orchestration.CarPlayController$sessionListener$1 carPlayController$sessionListener$1 = this;
            carPlayController.appContext.startActivity(new android.content.Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME").addFlags(268435456));
            obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        com.shilapi.xcertplay.orchestration.CarPlayController carPlayController2 = this.this$0;
        java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            carPlayController2.debugLog("Car home screen could not open: " + th2.getClass().getSimpleName());
        }
        com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener = this.this$0.uiListener;
        if (airPlaySessionListener != null) {
            airPlaySessionListener.onHostUiRequested(session);
        }
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
    public void onRemoteControlMessage(com.shilapi.xcertplay.airplay.AirPlaySession session, long streamId, java.util.Map<java.lang.String, ? extends java.lang.Object> message) {
        com.shilapi.xcertplay.orchestration.CarPlayVideoListener videoListener;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        if (this.this$0.activeSession != session || (videoListener = this.this$0.getVideoListener()) == null) {
            return;
        }
        videoListener.onVideoMessage(streamId, message);
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
    public void onVideoPlaybackUiRequested(com.shilapi.xcertplay.airplay.AirPlaySession session) {
        com.shilapi.xcertplay.orchestration.CarPlayVideoListener videoListener;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        this.this$0.debugLog("CarPlay requested the car's video player");
        if (this.this$0.activeSession != session || (videoListener = this.this$0.getVideoListener()) == null) {
            return;
        }
        videoListener.onVideoUiRequested();
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
    public void onCommand(com.shilapi.xcertplay.airplay.AirPlaySession session, java.lang.String type, java.util.Map<java.lang.String, ? extends java.lang.Object> params) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(type, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(params, "params");
        this.this$0.debugLog("AirPlay command type=" + type + " params=" + kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.sorted(params.keySet()), ",", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null));
        if (kotlin.jvm.internal.Intrinsics.areEqual(type, "modesChanged")) {
            this.this$0.debugLog(com.shilapi.xcertplay.airplay.AirPlayControlDiagnostics.INSTANCE.modes(params));
        }
        if (this.this$0.config.getTransport() != com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRELESS || this.this$0.closed || this.this$0.activeSession != session || !this.this$0.fpVerifyBtHandoffCommand(type) || !this.this$0.wirelessHandoffRequested.compareAndSet(false, true)) {
            if (this.this$0.config.getTransport() == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRED && !this.this$0.closed && this.this$0.activeSession == session && this.this$0.fpVerifyBtHandoffCommand(type)) {
                if (this.this$0.airPlayConfig.fpFetchSuspendSoundOut()) {
                    this.this$0.debugLog("wired CarPlay Bluetooth handoff skipped: car Bluetooth audio enabled");
                } else if (this.this$0.wiredBluetoothHandoffRequested.compareAndSet(false, true)) {
                    this.this$0.fpLaunchCableBtHandoff(session, params.get("deviceID"));
                }
            }
        } else {
            this.this$0.debugLog("wireless CarPlay Bluetooth handoff requested; waiting for tunnel iAP2 readiness");
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this.this$0;
            carPlayController.fpArmRadioHandoffWatchdog(carPlayController.wirelessGeneration.get());
            this.this$0.fpMaybeCompleteRadioHandoff();
        }
        com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener = this.this$0.uiListener;
        if (airPlaySessionListener != null) {
            airPlaySessionListener.onCommand(session, type, params);
        }
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
    public void onDebugLog(java.lang.String message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        this.this$0.debugLog(message);
    }
}
