package com.zcplay.shell.api;

import android.accessibilityservice.AccessibilityService;
import android.app.Activity;
import android.app.Service;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellEnvironment.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u000bH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/shell/api/KernelEntry;", "", "kernelVersion", "", "getKernelVersion", "()Ljava/lang/String;", "kernelVersionCode", "", "getKernelVersionCode", "()I", "onKernelInit", "", "env", "Lcom/zcplay/shell/api/ShellEnvironment;", "createActivityDelegate", "Lcom/zcplay/shell/api/ActivityDelegate;", "slotName", "activity", "Landroid/app/Activity;", "createServiceDelegate", "Lcom/zcplay/shell/api/ServiceDelegate;", NotificationCompat.CATEGORY_SERVICE, "Landroid/app/Service;", "createReceiverDelegate", "Lcom/zcplay/shell/api/ReceiverDelegate;", "createAccessibilityDelegate", "Lcom/zcplay/shell/api/AccessibilityDelegate;", "Landroid/accessibilityservice/AccessibilityService;", "onKernelShutdown", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface KernelEntry {
    default AccessibilityDelegate createAccessibilityDelegate(String slotName, AccessibilityService service) {
        Intrinsics.checkNotNullParameter(slotName, "slotName");
        Intrinsics.checkNotNullParameter(service, "service");
        return null;
    }

    default ActivityDelegate createActivityDelegate(String slotName, Activity activity) {
        Intrinsics.checkNotNullParameter(slotName, "slotName");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return null;
    }

    default ReceiverDelegate createReceiverDelegate(String slotName) {
        Intrinsics.checkNotNullParameter(slotName, "slotName");
        return null;
    }

    default ServiceDelegate createServiceDelegate(String slotName, Service service) {
        Intrinsics.checkNotNullParameter(slotName, "slotName");
        Intrinsics.checkNotNullParameter(service, "service");
        return null;
    }

    String getKernelVersion();

    int getKernelVersionCode();

    void onKernelInit(ShellEnvironment env);

    default void onKernelShutdown() {
    }

    /* JADX INFO: compiled from: ShellEnvironment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static ActivityDelegate createActivityDelegate(KernelEntry kernelEntry, String slotName, Activity activity) {
            Intrinsics.checkNotNullParameter(slotName, "slotName");
            Intrinsics.checkNotNullParameter(activity, "activity");
            return KernelEntry.super.createActivityDelegate(slotName, activity);
        }

        @Deprecated
        public static ServiceDelegate createServiceDelegate(KernelEntry kernelEntry, String slotName, Service service) {
            Intrinsics.checkNotNullParameter(slotName, "slotName");
            Intrinsics.checkNotNullParameter(service, "service");
            return KernelEntry.super.createServiceDelegate(slotName, service);
        }

        @Deprecated
        public static ReceiverDelegate createReceiverDelegate(KernelEntry kernelEntry, String slotName) {
            Intrinsics.checkNotNullParameter(slotName, "slotName");
            return KernelEntry.super.createReceiverDelegate(slotName);
        }

        @Deprecated
        public static AccessibilityDelegate createAccessibilityDelegate(KernelEntry kernelEntry, String slotName, AccessibilityService service) {
            Intrinsics.checkNotNullParameter(slotName, "slotName");
            Intrinsics.checkNotNullParameter(service, "service");
            return KernelEntry.super.createAccessibilityDelegate(slotName, service);
        }

        @Deprecated
        public static void onKernelShutdown(KernelEntry kernelEntry) {
            KernelEntry.super.onKernelShutdown();
        }
    }
}
