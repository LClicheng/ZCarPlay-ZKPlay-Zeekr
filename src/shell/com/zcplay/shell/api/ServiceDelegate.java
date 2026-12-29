package com.zcplay.shell.api;

import android.content.Intent;
import android.os.IBinder;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.Metadata;

/* JADX INFO: compiled from: ShellDelegates.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\"\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/zcplay/shell/api/ServiceDelegate;", "", "onCreate", "", "onStartCommand", "", AccessibilityNodeInfoCompat.MathInfoCompat.MATH_ATTRIBUTE_INTENT, "Landroid/content/Intent;", "flags", "startId", "onBind", "Landroid/os/IBinder;", "onUnbind", "", "onTaskRemoved", "rootIntent", "onDestroy", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ServiceDelegate {
    default IBinder onBind(Intent intent) {
        return null;
    }

    default void onCreate() {
    }

    default void onDestroy() {
    }

    default int onStartCommand(Intent intent, int flags, int startId) {
        return 2;
    }

    default void onTaskRemoved(Intent rootIntent) {
    }

    default boolean onUnbind(Intent intent) {
        return false;
    }

    /* JADX INFO: compiled from: ShellDelegates.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onCreate(ServiceDelegate serviceDelegate) {
            ServiceDelegate.super.onCreate();
        }

        @Deprecated
        public static int onStartCommand(ServiceDelegate serviceDelegate, Intent intent, int i, int i2) {
            return ServiceDelegate.super.onStartCommand(intent, i, i2);
        }

        @Deprecated
        public static IBinder onBind(ServiceDelegate serviceDelegate, Intent intent) {
            return ServiceDelegate.super.onBind(intent);
        }

        @Deprecated
        public static boolean onUnbind(ServiceDelegate serviceDelegate, Intent intent) {
            return ServiceDelegate.super.onUnbind(intent);
        }

        @Deprecated
        public static void onTaskRemoved(ServiceDelegate serviceDelegate, Intent intent) {
            ServiceDelegate.super.onTaskRemoved(intent);
        }

        @Deprecated
        public static void onDestroy(ServiceDelegate serviceDelegate) {
            ServiceDelegate.super.onDestroy();
        }
    }
}
