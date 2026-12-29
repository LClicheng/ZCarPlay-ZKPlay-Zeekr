package com.shilapi.xcertplay;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.IBinder;
import com.shilapi.xcertplay.host.R;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamingMirrorService.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorService;", "Landroid/app/Service;", "<init>", "()V", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "onTaskRemoved", "", "rootIntent", "onDestroy", "Companion", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StreamingMirrorService extends Service {
    public static final String ACTION_START = "com.shilapi.xcertplay.STREAMING_MIRROR_START";
    public static final String ACTION_STOP = "com.shilapi.xcertplay.STREAMING_MIRROR_STOP";
    private static final String CHANNEL = "zcplay_streaming_mirror";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int NOTIFICATION_ID = 79;
    private static final String TAG = "ZCarPlay-MirrorSvc";

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        // 即使 startForegroundService() 后紧跟 stopService()，先在 onCreate() 满足 Android 12+ 前台服务契约，杜绝 ForegroundServiceDidNotStartInTimeException
        fpEnsureForeground();
    }

    private boolean fpEnsureForeground() {
        Notification notificationBuild;
        StreamingMirrorService streamingMirrorService = this;
        try {
            Notification.Builder builder;
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationManager nm = (NotificationManager) getSystemService(NotificationManager.class);
                if (nm != null) {
                    nm.createNotificationChannel(new NotificationChannel(CHANNEL, getString(R.string.settings_streaming_mirror), 2));
                }
                builder = new Notification.Builder(streamingMirrorService, CHANNEL);
            } else {
                builder = new Notification.Builder(streamingMirrorService).setPriority(-1);
            }
            notificationBuild = builder
                    .setSmallIcon(R.drawable.ic_diplay_notification)
                    .setContentTitle(getString(R.string.settings_streaming_mirror_notification_title))
                    .setContentText(getString(R.string.settings_streaming_mirror_notification_text))
                    .setContentIntent(PendingIntent.getActivity(streamingMirrorService, NOTIFICATION_ID, new Intent(streamingMirrorService, (Class<?>) DiPlayActivity.class).addFlags(536870912), 201326592))
                    .setOngoing(true)
                    .addAction(new Notification.Action.Builder((Icon) null, getString(R.string.settings_streaming_mirror_stop_action), PendingIntent.getService(streamingMirrorService, 80, new Intent(streamingMirrorService, (Class<?>) StreamingMirrorService.class).setAction(ACTION_STOP), 201326592)).build())
                    .build();
        } catch (Throwable th) {
            DiagnosticLog.w(TAG, "build notification failed: " + th.getMessage());
            Notification.Builder fallback = Build.VERSION.SDK_INT >= 26
                    ? new Notification.Builder(streamingMirrorService, CHANNEL)
                    : new Notification.Builder(streamingMirrorService);
            notificationBuild = fallback.setSmallIcon(R.drawable.ic_diplay_notification).setContentTitle("ZCarPlay").setOngoing(true).build();
        }
        boolean hasCamera = checkSelfPermission("android.permission.CAMERA") == 0;
        if (Build.VERSION.SDK_INT >= 30 && hasCamera) {
            try {
                startForeground(NOTIFICATION_ID, notificationBuild, 64);
                return true;
            } catch (Throwable th) {
                DiagnosticLog.w(TAG, "startForeground(camera) failed, fallback to dataSync: " + th.getMessage());
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                startForeground(NOTIFICATION_ID, notificationBuild, 1);
                return true;
            } catch (Throwable th) {
                DiagnosticLog.w(TAG, "startForeground(dataSync) failed, fallback to legacy: " + th.getMessage());
            }
        }
        try {
            startForeground(NOTIFICATION_ID, notificationBuild);
            return true;
        } catch (Throwable th) {
            DiagnosticLog.w(TAG, "startForeground failed: " + th.getMessage());
            return false;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        StreamingMirrorService streamingMirrorService = this;
        AirPlayPersistence.INSTANCE.syncDiagnosticReportingState(streamingMirrorService);
        boolean fgOk = fpEnsureForeground();
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_STOP)) {
            AirPlayPersistence.INSTANCE.saveStreamingMirrorEnabled(streamingMirrorService, false);
            StreamingMirrorPresenterImpl.INSTANCE.stop(false);
            try {
                stopForeground(true);
            } catch (Throwable ignored) {
            }
            stopSelf();
            return 2;
        }
        if (!fgOk) {
            stopSelf();
        }
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        if (AirPlayPersistence.INSTANCE.loadStreamingMirrorEnabled(this)) {
            return;
        }
        StreamingMirrorPresenterImpl.INSTANCE.stop(false);
        stopSelf();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: compiled from: StreamingMirrorService.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorService$Companion;", "", "<init>", "()V", "TAG", "", "CHANNEL", "NOTIFICATION_ID", "", "ACTION_START", "ACTION_STOP", "start", "", "context", "Landroid/content/Context;", "stop", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void start(Context context) {
            Object obj;
            ComponentName componentNameStartService;
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            Intent action = new Intent(context, (Class<?>) StreamingMirrorService.class).setAction(StreamingMirrorService.ACTION_START);
            Intrinsics.checkNotNullExpressionValue(action, "setAction(...)");
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                if (Build.VERSION.SDK_INT >= 26) {
                    componentNameStartService = context.startForegroundService(action);
                } else {
                    componentNameStartService = context.startService(action);
                }
                obj = Result.constructor-impl(componentNameStartService);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                DiagnosticLog.w(StreamingMirrorService.TAG, "Could not start StreamingMirrorService: " + th2.getMessage());
            }
        }

        public final void stop(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                Result.constructor-impl(Boolean.valueOf(context.stopService(new Intent(context, (Class<?>) StreamingMirrorService.class))));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }
}
