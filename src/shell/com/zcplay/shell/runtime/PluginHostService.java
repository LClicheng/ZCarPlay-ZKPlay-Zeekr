package com.zcplay.shell.runtime;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.shell.api.ServiceDelegate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ShellProxyComponents.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\"\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H\u0016J\u0018\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0013H\u0002J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u001e\u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010 \u001a\u00020\u0010H\u0016J\u001a\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002J\u0010\u0010$\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0006H\u0002J\b\u0010%\u001a\u00020\u0010H\u0002J\u0010\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013H\u0002R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00060\nj\b\u0012\u0004\u0012\u00020\u0006`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/zcplay/shell/runtime/PluginHostService;", "Landroid/app/Service;", "<init>", "()V", "delegates", "Ljava/util/LinkedHashMap;", "", "Lcom/zcplay/shell/api/ServiceDelegate;", "Lkotlin/collections/LinkedHashMap;", "stickyDelegates", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "mainHandler", "Landroid/os/Handler;", "registryListener", "Lkotlin/Function0;", "", "onCreate", "onStartCommand", "", AccessibilityNodeInfoCompat.MathInfoCompat.MATH_ATTRIBUTE_INTENT, "Landroid/content/Intent;", "flags", "startId", "stopSafelyIfIdle", "isForegroundStart", "", "onBind", "Landroid/os/IBinder;", "onUnbind", "onTaskRemoved", "rootIntent", "onDestroy", "getOrCreateDelegate", "extId", "action", "destroyDelegate", "pruneUnloadedDelegates", "currentRestartMode", "latest", "Companion", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PluginHostService extends Service {
    public static final String ACTION_STOP_DELEGATE = "zcplay.plugin.action.STOP_DELEGATE";
    public static final String EXTRA_EXTENSION_ID = "zcplay.plugin.extension_id";
    public static final String EXTRA_FOREGROUND = "zcplay.plugin.foreground";
    public static final String EXTRA_PAYLOAD = "zcplay.plugin.payload";
    public static final String EXTRA_STOP_DELEGATE = "zcplay.plugin.stop_delegate";
    private static final String TRANSIENT_FG_CHANNEL_ID = "zcplay_plugin_service_guard";
    private static final int TRANSIENT_FG_NOTIFICATION_ID = 1514885121;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> activeExtensionIds = Collections.synchronizedSet(new LinkedHashSet());
    private final LinkedHashMap<String, ServiceDelegate> delegates = new LinkedHashMap<>();
    private final HashSet<String> stickyDelegates = new HashSet<>();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final Function0<Unit> registryListener = new Function0() { // from class: com.zcplay.shell.runtime.PluginHostService$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PluginHostService.registryListener$lambda$1(this.f$0);
        }
    };

    /* JADX INFO: compiled from: ShellProxyComponents.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R2\u0010\r\u001a&\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00050\u0005 \u000f*\u0012\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zcplay/shell/runtime/PluginHostService$Companion;", "", "<init>", "()V", "EXTRA_EXTENSION_ID", "", "EXTRA_PAYLOAD", "EXTRA_STOP_DELEGATE", "EXTRA_FOREGROUND", "ACTION_STOP_DELEGATE", "TRANSIENT_FG_CHANNEL_ID", "TRANSIENT_FG_NOTIFICATION_ID", "", "activeExtensionIds", "", "kotlin.jvm.PlatformType", "", "isRunningFor", "", "extensionId", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isRunningFor(String extensionId) {
            Intrinsics.checkNotNullParameter(extensionId, "extensionId");
            return !StringsKt.isBlank(extensionId) && PluginHostService.activeExtensionIds.contains(extensionId);
        }
    }

    static final Unit registryListener$lambda$1(final PluginHostService pluginHostService) {
        pluginHostService.mainHandler.post(new Runnable() { // from class: com.zcplay.shell.runtime.PluginHostService$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fpOpPruneUnloadedDelegates();
            }
        });
        return Unit.INSTANCE;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        PluginRegistry.INSTANCE.addChangeListener(this.registryListener);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Object objM511constructorimpl;
        if (intent == null) {
            return !this.stickyDelegates.isEmpty() ? 1 : 2;
        }
        boolean booleanExtra = intent.getBooleanExtra(EXTRA_FOREGROUND, false);
        String stringExtra = intent.getStringExtra("zcplay.plugin.extension_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String string = StringsKt.trim((CharSequence) stringExtra).toString();
        String action = intent.getAction();
        String str = action != null ? action : "";
        if (StringsKt.isBlank(string)) {
            fpHaltSafelyIfIdle(booleanExtra, startId);
            return fpActiveRestartProfile(2);
        }
        if (intent.getBooleanExtra(EXTRA_STOP_DELEGATE, false) || Intrinsics.areEqual(str, ACTION_STOP_DELEGATE)) {
            fpOpDestroyDelegate(string);
            fpHaltSafelyIfIdle(booleanExtra, startId);
            return fpActiveRestartProfile(2);
        }
        if (!PluginRegistry.INSTANCE.allowed(string)) {
            fpHaltSafelyIfIdle(booleanExtra, startId);
            return fpActiveRestartProfile(2);
        }
        boolean zContainsKey = this.delegates.containsKey(string);
        ServiceDelegate serviceDelegateFpFetchOrSpawnDelegate = fpFetchOrSpawnDelegate(string, str);
        if (serviceDelegateFpFetchOrSpawnDelegate == null) {
            fpHaltSafelyIfIdle(booleanExtra, startId);
            return fpActiveRestartProfile(2);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostService pluginHostService = this;
            objM511constructorimpl = Result.m511constructorimpl(Integer.valueOf(serviceDelegateFpFetchOrSpawnDelegate.onStartCommand(intent, flags, startId)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            if (!zContainsKey) {
                fpOpDestroyDelegate(string);
            }
            fpHaltSafelyIfIdle(booleanExtra, startId);
            return fpActiveRestartProfile(2);
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = 2;
        }
        int iIntValue = ((Number) objM511constructorimpl).intValue();
        if (iIntValue == 1 || iIntValue == 3) {
            this.stickyDelegates.add(string);
        } else {
            this.stickyDelegates.remove(string);
        }
        return fpActiveRestartProfile(iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    private final void fpHaltSafelyIfIdle(boolean z, int i) {
        int iIntValue;
        if (this.delegates.isEmpty()) {
            if (z && Build.VERSION.SDK_INT >= 26) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PluginHostService pluginHostService = this;
                    NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                    if (notificationManager != null && notificationManager.getNotificationChannel(TRANSIENT_FG_CHANNEL_ID) == null) {
                        NotificationChannel notificationChannel = new NotificationChannel(TRANSIENT_FG_CHANNEL_ID, "ZCarPlay Plugin Service", 1);
                        notificationChannel.setShowBadge(false);
                        notificationChannel.setSound(null, null);
                        notificationManager.createNotificationChannel(notificationChannel);
                    }
                    ApplicationInfo applicationInfo = getApplicationInfo();
                    if (applicationInfo != null) {
                        Integer numValueOf = Integer.valueOf(applicationInfo.icon);
                        Integer num = numValueOf.intValue() != 0 ? numValueOf : null;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = android.R.drawable.stat_sys_data_bluetooth;
                        }
                    } else {
                        iIntValue = android.R.drawable.stat_sys_data_bluetooth;
                    }
                    Notification notificationBuild = new Notification.Builder(this, TRANSIENT_FG_CHANNEL_ID).setContentTitle("ZCarPlay").setSmallIcon(iIntValue).setOngoing(false).build();
                    Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
                    if (Build.VERSION.SDK_INT >= 29) {
                        startForeground(TRANSIENT_FG_NOTIFICATION_ID, notificationBuild, 1);
                    } else {
                        startForeground(TRANSIENT_FG_NOTIFICATION_ID, notificationBuild);
                    }
                    stopForeground(1);
                    Result.m511constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m511constructorimpl(ResultKt.createFailure(th));
                }
            }
            stopSelf(i);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        ServiceDelegate serviceDelegateFpFetchOrSpawnDelegate;
        Object objM511constructorimpl;
        String stringExtra = intent != null ? intent.getStringExtra("zcplay.plugin.extension_id") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        String string = StringsKt.trim((CharSequence) stringExtra).toString();
        String action = intent != null ? intent.getAction() : null;
        String str = action != null ? action : "";
        if (StringsKt.isBlank(string) || !PluginRegistry.INSTANCE.allowed(string) || (serviceDelegateFpFetchOrSpawnDelegate = fpFetchOrSpawnDelegate(string, str)) == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostService pluginHostService = this;
            objM511constructorimpl = Result.m511constructorimpl(serviceDelegateFpFetchOrSpawnDelegate.onBind(intent));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        return (IBinder) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        Object objM511constructorimpl;
        Object objM511constructorimpl2;
        String stringExtra = intent != null ? intent.getStringExtra("zcplay.plugin.extension_id") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        String string = StringsKt.trim((CharSequence) stringExtra).toString();
        boolean zIsBlank = StringsKt.isBlank(string);
        LinkedHashMap<String, ServiceDelegate> linkedHashMap = this.delegates;
        if (!zIsBlank) {
            ServiceDelegate serviceDelegate = linkedHashMap.get(string);
            if (serviceDelegate == null) {
                return super.onUnbind(intent);
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                PluginHostService pluginHostService = this;
                objM511constructorimpl2 = Result.m511constructorimpl(Boolean.valueOf(serviceDelegate.onUnbind(intent)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl2 = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m517isFailureimpl(objM511constructorimpl2)) {
                objM511constructorimpl2 = false;
            }
            return ((Boolean) objM511constructorimpl2).booleanValue();
        }
        Collection<ServiceDelegate> collectionValues = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        boolean z = false;
        for (Object obj : CollectionsKt.toList(collectionValues)) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            ServiceDelegate serviceDelegate2 = (ServiceDelegate) obj;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                PluginHostService pluginHostService2 = this;
                objM511constructorimpl = Result.m511constructorimpl(Boolean.valueOf(serviceDelegate2.onUnbind(intent)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m517isFailureimpl(objM511constructorimpl)) {
                objM511constructorimpl = false;
            }
            if (((Boolean) objM511constructorimpl).booleanValue()) {
                z = true;
            }
        }
        return z || super.onUnbind(intent);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        Collection<ServiceDelegate> collectionValues = this.delegates.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (Object obj : CollectionsKt.toList(collectionValues)) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            ServiceDelegate serviceDelegate = (ServiceDelegate) obj;
            try {
                Result.Companion companion = Result.INSTANCE;
                PluginHostService pluginHostService = this;
                serviceDelegate.onTaskRemoved(rootIntent);
                Result.m511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m511constructorimpl(ResultKt.createFailure(th));
            }
        }
        super.onTaskRemoved(rootIntent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        PluginRegistry.INSTANCE.removeChangeListener(this.registryListener);
        this.mainHandler.removeCallbacksAndMessages(null);
        Set<String> setKeySet = this.delegates.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator it = CollectionsKt.toList(setKeySet).iterator();
        while (it.hasNext()) {
            fpOpDestroyDelegate((String) it.next());
        }
        this.delegates.clear();
        this.stickyDelegates.clear();
        super.onDestroy();
    }

    private final ServiceDelegate fpFetchOrSpawnDelegate(String str, String str2) {
        Object objM511constructorimpl;
        ServiceDelegate serviceDelegate = this.delegates.get(str);
        if (serviceDelegate != null) {
            return serviceDelegate;
        }
        CoreBootLoader.INSTANCE.awaitExtension(str);
        ServiceDelegate serviceDelegateCreatePluginServiceDelegate = PluginRegistry.INSTANCE.createPluginServiceDelegate(str, str2, this);
        if (serviceDelegateCreatePluginServiceDelegate == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostService pluginHostService = this;
            serviceDelegateCreatePluginServiceDelegate.onCreate();
            objM511constructorimpl = Result.m511constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m518isSuccessimpl(objM511constructorimpl)) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                PluginHostService pluginHostService2 = this;
                serviceDelegateCreatePluginServiceDelegate.onDestroy();
                Result.m511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m511constructorimpl(ResultKt.createFailure(th2));
            }
            return null;
        }
        this.delegates.put(str, serviceDelegateCreatePluginServiceDelegate);
        activeExtensionIds.add(str);
        return serviceDelegateCreatePluginServiceDelegate;
    }

    private final void fpOpDestroyDelegate(String str) {
        Object objM511constructorimpl;
        this.stickyDelegates.remove(str);
        activeExtensionIds.remove(str);
        ServiceDelegate serviceDelegateRemove = this.delegates.remove(str);
        if (serviceDelegateRemove != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                PluginHostService pluginHostService = this;
                serviceDelegateRemove.onDestroy();
                objM511constructorimpl = Result.m511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            Result.m510boximpl(objM511constructorimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpPruneUnloadedDelegates() {
        Set<String> setKeySet = this.delegates.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            PluginRegistry pluginRegistry = PluginRegistry.INSTANCE;
            Intrinsics.checkNotNull(str);
            if (!pluginRegistry.registered(str)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            fpOpDestroyDelegate((String) it.next());
        }
        if (this.delegates.isEmpty()) {
            stopSelf();
        }
    }

    private final int fpActiveRestartProfile(int i) {
        if (!this.stickyDelegates.isEmpty() || i == 1 || i == 3) {
            return i == 3 ? 3 : 1;
        }
        return i;
    }
}
