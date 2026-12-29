package com.zcplay.ext.cinema;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.IBinder;
import com.zcplay.shell.api.ServiceDelegate;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaStageActivityDelegate.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaReceiverKeepAliveDelegate;", "Lcom/zcplay/shell/api/ServiceDelegate;", "service", "Landroid/app/Service;", "<init>", "(Landroid/app/Service;)V", "onStartCommand", "", "intent", "Landroid/content/Intent;", "flags", "startId", "onDestroy", "", "startQuietForeground", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaReceiverKeepAliveDelegate implements ServiceDelegate {
    private static final String CHANNEL_ID = "zcplay_airplay_cinema_rx";
    private static final int NOTIFICATION_ID = 41088;
    private final Service service;

    public CinemaReceiverKeepAliveDelegate(Service service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
    }

    public IBinder onBind(Intent intent) {
        return super.onBind(intent);
    }

    public void onCreate() {
        super.onCreate();
    }

    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
    }

    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }

    public int onStartCommand(Intent intent, int flags, int startId) {
        CinemaSessionController.INSTANCE.fpLaunchReceiver();
        startQuietForeground();
        return 1;
    }

    public void onDestroy() {
        try {
            Result.Companion companion = Result.Companion;
            CinemaReceiverKeepAliveDelegate cinemaReceiverKeepAliveDelegate = this;
            Object systemService = this.service.getSystemService("notification");
            Unit unit = null;
            NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
            if (notificationManager != null) {
                notificationManager.cancel(NOTIFICATION_ID);
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    private final void startQuietForeground() {
        int iIntValue;
        Notification.Builder builder;
        try {
            Result.Companion companion = Result.Companion;
            CinemaReceiverKeepAliveDelegate cinemaReceiverKeepAliveDelegate = this;
            if (Build.VERSION.SDK_INT >= 26) {
                Object systemService = this.service.getSystemService("notification");
                NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                if (notificationManager != null && notificationManager.getNotificationChannel(CHANNEL_ID) == null) {
                    NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, CinemaLanguageKt.fpTheaterChinese(this.service) ? "无线影院投屏接收" : "Wireless Cinema receiver", 1);
                    notificationChannel.setShowBadge(false);
                    notificationChannel.setSound(null, null);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            ApplicationInfo applicationInfo = this.service.getApplicationInfo();
            if (applicationInfo != null) {
                Integer numValueOf = Integer.valueOf(applicationInfo.icon);
                Integer num = numValueOf.intValue() != 0 ? numValueOf : null;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = R.drawable.ic_menu_slideshow;
                }
            } else {
                iIntValue = R.drawable.ic_menu_slideshow;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                builder = new Notification.Builder(this.service, CHANNEL_ID);
            } else {
                builder = new Notification.Builder(this.service);
            }
            Notification notificationBuild = builder.setContentTitle(CinemaLanguageKt.fpTheaterChinese(this.service) ? "无线影院投屏已就绪" : "Wireless Cinema is ready").setContentText(CinemaLanguageKt.fpTheaterChinese(this.service) ? "支持 iPhone 屏幕镜像、DLNA 与扫码直投" : "iPhone Screen Mirroring, DLNA and QR casting").setSmallIcon(iIntValue).setOngoing(true).build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            if (Build.VERSION.SDK_INT >= 34) {
                Service service = this.service;
                service.startForeground(NOTIFICATION_ID, notificationBuild, (RangesKt.coerceAtLeast(service.getForegroundServiceType(), 0) & 219) | 1);
            } else {
                this.service.startForeground(NOTIFICATION_ID, notificationBuild);
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
