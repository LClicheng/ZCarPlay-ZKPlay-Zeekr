package com.zcplay.shell.api;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellDelegates.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\u0012\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/zcplay/shell/api/AccessibilityDelegate;", "", "onServiceConnected", "", NotificationCompat.CATEGORY_SERVICE, "Landroid/accessibilityservice/AccessibilityService;", "onAccessibilityEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "onKeyEvent", "", "Landroid/view/KeyEvent;", "onInterrupt", "onUnbind", AccessibilityNodeInfoCompat.MathInfoCompat.MATH_ATTRIBUTE_INTENT, "Landroid/content/Intent;", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AccessibilityDelegate {
    default void onAccessibilityEvent(AccessibilityEvent event) {
    }

    default void onInterrupt() {
    }

    default boolean onKeyEvent(KeyEvent event) {
        return false;
    }

    default void onServiceConnected(AccessibilityService service) {
        Intrinsics.checkNotNullParameter(service, "service");
    }

    default boolean onUnbind(Intent intent) {
        return false;
    }

    /* JADX INFO: compiled from: ShellDelegates.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onServiceConnected(AccessibilityDelegate accessibilityDelegate, AccessibilityService service) {
            Intrinsics.checkNotNullParameter(service, "service");
            AccessibilityDelegate.super.onServiceConnected(service);
        }

        @Deprecated
        public static void onAccessibilityEvent(AccessibilityDelegate accessibilityDelegate, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegate.super.onAccessibilityEvent(accessibilityEvent);
        }

        @Deprecated
        public static boolean onKeyEvent(AccessibilityDelegate accessibilityDelegate, KeyEvent keyEvent) {
            return AccessibilityDelegate.super.onKeyEvent(keyEvent);
        }

        @Deprecated
        public static void onInterrupt(AccessibilityDelegate accessibilityDelegate) {
            AccessibilityDelegate.super.onInterrupt();
        }

        @Deprecated
        public static boolean onUnbind(AccessibilityDelegate accessibilityDelegate, Intent intent) {
            return AccessibilityDelegate.super.onUnbind(intent);
        }
    }
}
