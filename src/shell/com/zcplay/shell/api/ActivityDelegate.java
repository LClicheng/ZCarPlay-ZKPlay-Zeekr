package com.zcplay.shell.api;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellDelegates.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0013H\u0016J\u0018\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\"\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a2\b\u0010 \u001a\u0004\u0018\u00010\rH\u0016J-\u0010!\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001a2\u000e\u0010\"\u001a\n\u0012\u0006\b\u0001\u0012\u00020$0#2\u0006\u0010%\u001a\u00020&H\u0016¢\u0006\u0002\u0010'J\b\u0010(\u001a\u00020\u0013H\u0016¨\u0006)À\u0006\u0003"}, d2 = {"Lcom/zcplay/shell/api/ActivityDelegate;", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "onResume", "onPause", "onStop", "onDestroy", "onNewIntent", AccessibilityNodeInfoCompat.MathInfoCompat.MATH_ATTRIBUTE_INTENT, "Landroid/content/Intent;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onMultiWindowModeChanged", "isInMultiWindowMode", "", "onPictureInPictureModeChanged", "isInPictureInPictureMode", "onWindowFocusChanged", "hasFocus", "onKeyDown", "keyCode", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "onActivityResult", "requestCode", "resultCode", "data", "onRequestPermissionsResult", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onBackPressed", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ActivityDelegate {
    default void onActivityResult(int requestCode, int resultCode, Intent data) {
    }

    default boolean onBackPressed() {
        return false;
    }

    default void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    default void onCreate(Bundle savedInstanceState) {
    }

    default void onDestroy() {
    }

    default boolean onKeyDown(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    default void onMultiWindowModeChanged(boolean isInMultiWindowMode, Configuration newConfig) {
    }

    default void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    default void onPause() {
    }

    default void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, Configuration newConfig) {
    }

    default void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
    }

    default void onResume() {
    }

    default void onStart() {
    }

    default void onStop() {
    }

    default void onWindowFocusChanged(boolean hasFocus) {
    }

    /* JADX INFO: compiled from: ShellDelegates.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onCreate(ActivityDelegate activityDelegate, Bundle bundle) {
            ActivityDelegate.super.onCreate(bundle);
        }

        @Deprecated
        public static void onStart(ActivityDelegate activityDelegate) {
            ActivityDelegate.super.onStart();
        }

        @Deprecated
        public static void onResume(ActivityDelegate activityDelegate) {
            ActivityDelegate.super.onResume();
        }

        @Deprecated
        public static void onPause(ActivityDelegate activityDelegate) {
            ActivityDelegate.super.onPause();
        }

        @Deprecated
        public static void onStop(ActivityDelegate activityDelegate) {
            ActivityDelegate.super.onStop();
        }

        @Deprecated
        public static void onDestroy(ActivityDelegate activityDelegate) {
            ActivityDelegate.super.onDestroy();
        }

        @Deprecated
        public static void onNewIntent(ActivityDelegate activityDelegate, Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            ActivityDelegate.super.onNewIntent(intent);
        }

        @Deprecated
        public static void onConfigurationChanged(ActivityDelegate activityDelegate, Configuration newConfig) {
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            ActivityDelegate.super.onConfigurationChanged(newConfig);
        }

        @Deprecated
        public static void onMultiWindowModeChanged(ActivityDelegate activityDelegate, boolean z, Configuration configuration) {
            ActivityDelegate.super.onMultiWindowModeChanged(z, configuration);
        }

        @Deprecated
        public static void onPictureInPictureModeChanged(ActivityDelegate activityDelegate, boolean z, Configuration configuration) {
            ActivityDelegate.super.onPictureInPictureModeChanged(z, configuration);
        }

        @Deprecated
        public static void onWindowFocusChanged(ActivityDelegate activityDelegate, boolean z) {
            ActivityDelegate.super.onWindowFocusChanged(z);
        }

        @Deprecated
        public static boolean onKeyDown(ActivityDelegate activityDelegate, int i, KeyEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            return ActivityDelegate.super.onKeyDown(i, event);
        }

        @Deprecated
        public static void onActivityResult(ActivityDelegate activityDelegate, int i, int i2, Intent intent) {
            ActivityDelegate.super.onActivityResult(i, i2, intent);
        }

        @Deprecated
        public static void onRequestPermissionsResult(ActivityDelegate activityDelegate, int i, String[] permissions, int[] grantResults) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            Intrinsics.checkNotNullParameter(grantResults, "grantResults");
            ActivityDelegate.super.onRequestPermissionsResult(i, permissions, grantResults);
        }

        @Deprecated
        public static boolean onBackPressed(ActivityDelegate activityDelegate) {
            return ActivityDelegate.super.onBackPressed();
        }
    }
}
