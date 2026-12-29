package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlaySessionService.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/DiPlaySessionService;", "Landroid/app/Service;", "<init>", "()V", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "flags", "startId", "onTaskRemoved", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rootIntent", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiPlaySessionService extends android.app.Service {
    public static final java.lang.String ACTION_STOP = "com.shihab.diplay.DISCONNECT";
    private static final java.lang.String CHANNEL = "diplay_connection";

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(android.content.Intent intent, int flags, int startId) {
        android.app.Notification.Builder priority;
        com.shilapi.xcertplay.StandardMediaSessionAdapter standard;
        android.support.v4.media.session.MediaSessionCompat session;
        android.support.v4.media.session.MediaSessionCompat.Token sessionToken;
        com.shilapi.xcertplay.DiPlaySessionService diPlaySessionService = this;
        com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.syncDiagnosticReportingState(diPlaySessionService);
        if (kotlin.jvm.internal.Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_STOP)) {
            com.shilapi.xcertplay.CarPlayBackgroundSession.stop$default(com.shilapi.xcertplay.CarPlayBackgroundSession.INSTANCE, null, 1, null);
            stopSelf();
            return 2;
        }
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            android.app.NotificationManager nm = (android.app.NotificationManager) getSystemService(android.app.NotificationManager.class);
            if (nm != null) {
                nm.createNotificationChannel(new android.app.NotificationChannel(CHANNEL, "CarPlay connection", 2));
            }
            priority = new android.app.Notification.Builder(diPlaySessionService, CHANNEL);
        } else {
            priority = new android.app.Notification.Builder(diPlaySessionService).setPriority(-1);
        }
        android.app.PendingIntent activity = android.app.PendingIntent.getActivity(diPlaySessionService, 0, com.shilapi.xcertplay.CarPlayScreen.INSTANCE.intent(diPlaySessionService), 201326592);
        android.app.PendingIntent service = android.app.PendingIntent.getService(diPlaySessionService, 1, new android.content.Intent(diPlaySessionService, (java.lang.Class<?>) com.shilapi.xcertplay.DiPlaySessionService.class).setAction(ACTION_STOP), 201326592);
        com.shilapi.xcertplay.CarPlayMediaBridge bridge$common = com.shilapi.xcertplay.CarPlayMediaKeys.INSTANCE.getBridge$common();
        java.lang.Object token = (bridge$common == null || (standard = bridge$common.getStandard()) == null || (session = standard.getSession()) == null || (sessionToken = session.getSessionToken()) == null) ? null : sessionToken.getToken();
        android.media.session.MediaSession.Token token2 = token instanceof android.media.session.MediaSession.Token ? (android.media.session.MediaSession.Token) token : null;
        if (token2 != null) {
            priority.setStyle(new android.app.Notification.MediaStyle().setMediaSession(token2));
        }
        android.app.Notification notificationBuild = priority.setSmallIcon(com.shilapi.xcertplay.host.R.drawable.ic_diplay_notification).setContentTitle(com.freeplay.analytics.AnalyticsConfig.APP_DISPLAY_NAME).setContentText("CarPlay connection running").setContentIntent(activity).setOngoing(true).addAction(new android.app.Notification.Action.Builder((android.graphics.drawable.Icon) null, "Disconnect", service).build()).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        boolean fgOk;
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            int i = (android.os.Build.VERSION.SDK_INT < 30 || checkSelfPermission("android.permission.RECORD_AUDIO") != 0) ? 18 : 146;
            if (com.shilapi.xcertplay.media.VehicleTelemetryPluginManager.INSTANCE.isInstalled(diPlaySessionService) && com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullGeoReportingEnabled(diPlaySessionService) && checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                i |= 8;
            }
            fgOk = fpStartForegroundSafe(1, notificationBuild, i);
        } else {
            fgOk = fpStartForegroundSafe(1, notificationBuild, 0);
        }
        if (!fgOk) {
            stopSelf();
            return 2;
        }
        com.shilapi.xcertplay.modular.ModuleManagerHostBridge.INSTANCE.ensureLocalExtensionsLoaded(diPlaySessionService);
        return 2;
    }

    private boolean fpStartForegroundSafe(int id, android.app.Notification notification, int fgType) {
        if (android.os.Build.VERSION.SDK_INT >= 29 && fgType != 0) {
            try {
                startForeground(id, notification, fgType);
                return true;
            } catch (Throwable th) {
                com.shilapi.xcertplay.DiagnosticLog.w("ZCarPlay-Session", "startForeground(full) failed: " + th.getMessage());
                try {
                    startForeground(id, notification, 2);
                    return true;
                } catch (Throwable ignored) {
                }
            }
        }
        try {
            startForeground(id, notification);
            return true;
        } catch (Throwable th) {
            com.shilapi.xcertplay.DiagnosticLog.w("ZCarPlay-Session", "startForeground failed: " + th.getMessage());
            return false;
        }
    }

    @Override // android.app.Service
    public void onTaskRemoved(android.content.Intent rootIntent) {
        com.shilapi.xcertplay.hud.NavigationOutputs.endNow$default(com.shilapi.xcertplay.hud.NavigationOutputs.INSTANCE, false, 1, null);
        com.shilapi.xcertplay.CarPlayBackgroundSession.stop$default(com.shilapi.xcertplay.CarPlayBackgroundSession.INSTANCE, null, 1, null);
        stopSelf();
    }
}
