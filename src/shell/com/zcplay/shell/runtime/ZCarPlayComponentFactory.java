package com.zcplay.shell.runtime;

import android.app.Activity;
import android.app.AppComponentFactory;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.zcplay.plugin.sdk.PluginRegistry;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\"\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\u001a"}, d2 = {"Lcom/zcplay/shell/runtime/ZCarPlayComponentFactory;", "Landroid/app/AppComponentFactory;", "<init>", "()V", "instantiateClassLoader", "Ljava/lang/ClassLoader;", "cl", "aInfo", "Landroid/content/pm/ApplicationInfo;", "instantiateApplication", "Landroid/app/Application;", "className", "", "instantiateActivity", "Landroid/app/Activity;", AccessibilityNodeInfoCompat.MathInfoCompat.MATH_ATTRIBUTE_INTENT, "Landroid/content/Intent;", "instantiateService", "Landroid/app/Service;", "instantiateReceiver", "Landroid/content/BroadcastReceiver;", "instantiateProvider", "Landroid/content/ContentProvider;", "isShellBuiltInClass", "", "Companion", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZCarPlayComponentFactory extends AppComponentFactory {
    private static final Set<String> EXTENSION_OWNED_ACTIVITIES = SetsKt.setOf("com.shilapi.xcertplay.StreamingMirrorActivity");
    private static final Set<String> EXTENSION_OWNED_SERVICES = SetsKt.setOf("com.shilapi.xcertplay.StreamingMirrorService");

    @Override // android.app.AppComponentFactory
    public ClassLoader instantiateClassLoader(ClassLoader cl, ApplicationInfo aInfo) {
        Intrinsics.checkNotNullParameter(cl, "cl");
        Intrinsics.checkNotNullParameter(aInfo, "aInfo");
        return CoreBootLoader.INSTANCE.bootstrapClassLoader(cl, aInfo);
    }

    @Override // android.app.AppComponentFactory
    public Application instantiateApplication(ClassLoader cl, String className) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Intrinsics.checkNotNullParameter(cl, "cl");
        Intrinsics.checkNotNullParameter(className, "className");
        Application applicationInstantiateApplication = super.instantiateApplication(cl, className);
        Intrinsics.checkNotNullExpressionValue(applicationInstantiateApplication, "instantiateApplication(...)");
        return applicationInstantiateApplication;
    }

    @Override // android.app.AppComponentFactory
    public Activity instantiateActivity(ClassLoader cl, String className, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        CoreBootstrapActivity coreBootstrapActivityM511constructorimpl;
        Intrinsics.checkNotNullParameter(cl, "cl");
        Intrinsics.checkNotNullParameter(className, "className");
        if (fpVerifyHostBuiltInClass(className)) {
            Activity activityInstantiateActivity = super.instantiateActivity(cl, className, intent);
            Intrinsics.checkNotNullExpressionValue(activityInstantiateActivity, "instantiateActivity(...)");
            return activityInstantiateActivity;
        }
        if (EXTENSION_OWNED_ACTIVITIES.contains(className)) {
            if (StringsKt.contains$default((CharSequence) className, (CharSequence) "StreamingMirror", false, 2, (Object) null)) {
                CoreBootLoader.INSTANCE.awaitExtension("streaming_mirror");
            }
            Class<?> clsResolveExtensionClass = PluginRegistry.INSTANCE.resolveExtensionClass(className);
            if (clsResolveExtensionClass != null) {
                try {
                    Object objNewInstance = clsResolveExtensionClass.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type android.app.Activity");
                    return (Activity) objNewInstance;
                } catch (Throwable th) {
                    Log.e("ZCarPlayShell", "extension activity instantiate failed", th);
                }
            }
            return new MissingExtensionStubActivity();
        }
        if (CoreBootLoader.INSTANCE.isInSafeMode()) {
            return new SafeModeActivity();
        }
        if (!CoreBootLoader.INSTANCE.isCoreReady()) {
            return new CoreBootstrapActivity();
        }
        ClassLoader coreClassLoader = CoreBootLoader.INSTANCE.getCoreClassLoader();
        if (coreClassLoader != null) {
            cl = coreClassLoader;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ZCarPlayComponentFactory zcplayComponentFactory = this;
            coreBootstrapActivityM511constructorimpl = Result.m511constructorimpl(super.instantiateActivity(cl, className, intent));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            coreBootstrapActivityM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(coreBootstrapActivityM511constructorimpl);
        if (thM514exceptionOrNullimpl != null) {
            Log.e("ZCarPlayShell", "instantiateActivity failed for " + className, thM514exceptionOrNullimpl);
            if (StringsKt.contains$default((CharSequence) className, (CharSequence) "StreamingMirror", false, 2, (Object) null)) {
                CoreBootLoader.INSTANCE.awaitExtension("streaming_mirror");
            }
            Class<?> clsResolveExtensionClass2 = PluginRegistry.INSTANCE.resolveExtensionClass(className);
            if (clsResolveExtensionClass2 != null) {
                try {
                    Object objNewInstance2 = clsResolveExtensionClass2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    Intrinsics.checkNotNull(objNewInstance2, "null cannot be cast to non-null type android.app.Activity");
                    coreBootstrapActivityM511constructorimpl = (Activity) objNewInstance2;
                } catch (Throwable th3) {
                    Log.e("ZCarPlayShell", "fallback extension activity instantiate failed", th3);
                    coreBootstrapActivityM511constructorimpl = new CoreBootstrapActivity();
                }
            } else {
                coreBootstrapActivityM511constructorimpl = new CoreBootstrapActivity();
            }
        }
        return (Activity) coreBootstrapActivityM511constructorimpl;
    }

    @Override // android.app.AppComponentFactory
    public Service instantiateService(ClassLoader cl, String className, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        NoOpShellService noOpShellServiceM511constructorimpl;
        Intrinsics.checkNotNullParameter(cl, "cl");
        Intrinsics.checkNotNullParameter(className, "className");
        if (fpVerifyHostBuiltInClass(className)) {
            Service serviceInstantiateService = super.instantiateService(cl, className, intent);
            Intrinsics.checkNotNullExpressionValue(serviceInstantiateService, "instantiateService(...)");
            return serviceInstantiateService;
        }
        if (EXTENSION_OWNED_SERVICES.contains(className)) {
            if (StringsKt.contains$default((CharSequence) className, (CharSequence) "StreamingMirror", false, 2, (Object) null)) {
                CoreBootLoader.INSTANCE.awaitExtension("streaming_mirror");
            }
            Class<?> clsResolveExtensionClass = PluginRegistry.INSTANCE.resolveExtensionClass(className);
            if (clsResolveExtensionClass != null) {
                try {
                    Object objNewInstance = clsResolveExtensionClass.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type android.app.Service");
                    return (Service) objNewInstance;
                } catch (Throwable th) {
                    Log.e("ZCarPlayShell", "extension service instantiate failed", th);
                }
            }
            return new NoOpShellService();
        }
        if (!CoreBootLoader.INSTANCE.isCoreReady() || CoreBootLoader.INSTANCE.isInSafeMode()) {
            return new NoOpShellService();
        }
        ClassLoader coreClassLoader = CoreBootLoader.INSTANCE.getCoreClassLoader();
        if (coreClassLoader != null) {
            cl = coreClassLoader;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ZCarPlayComponentFactory zcplayComponentFactory = this;
            noOpShellServiceM511constructorimpl = Result.m511constructorimpl(super.instantiateService(cl, className, intent));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            noOpShellServiceM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m514exceptionOrNullimpl(noOpShellServiceM511constructorimpl) != null) {
            noOpShellServiceM511constructorimpl = new NoOpShellService();
        }
        return (Service) noOpShellServiceM511constructorimpl;
    }

    @Override // android.app.AppComponentFactory
    public BroadcastReceiver instantiateReceiver(ClassLoader cl, String className, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        NoOpShellReceiver noOpShellReceiverM511constructorimpl;
        Intrinsics.checkNotNullParameter(cl, "cl");
        Intrinsics.checkNotNullParameter(className, "className");
        if (fpVerifyHostBuiltInClass(className)) {
            BroadcastReceiver broadcastReceiverInstantiateReceiver = super.instantiateReceiver(cl, className, intent);
            Intrinsics.checkNotNullExpressionValue(broadcastReceiverInstantiateReceiver, "instantiateReceiver(...)");
            return broadcastReceiverInstantiateReceiver;
        }
        if (!CoreBootLoader.INSTANCE.isCoreReady() || CoreBootLoader.INSTANCE.isInSafeMode()) {
            return new NoOpShellReceiver();
        }
        ClassLoader coreClassLoader = CoreBootLoader.INSTANCE.getCoreClassLoader();
        if (coreClassLoader != null) {
            cl = coreClassLoader;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ZCarPlayComponentFactory zcplayComponentFactory = this;
            noOpShellReceiverM511constructorimpl = Result.m511constructorimpl(super.instantiateReceiver(cl, className, intent));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            noOpShellReceiverM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m514exceptionOrNullimpl(noOpShellReceiverM511constructorimpl) != null) {
            noOpShellReceiverM511constructorimpl = new NoOpShellReceiver();
        }
        return (BroadcastReceiver) noOpShellReceiverM511constructorimpl;
    }

    @Override // android.app.AppComponentFactory
    public ContentProvider instantiateProvider(ClassLoader cl, String className) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        NoOpShellProvider noOpShellProviderM511constructorimpl;
        Intrinsics.checkNotNullParameter(cl, "cl");
        Intrinsics.checkNotNullParameter(className, "className");
        if (fpVerifyHostBuiltInClass(className) || StringsKt.startsWith$default(className, "androidx.", false, 2, (Object) null)) {
            ContentProvider contentProviderInstantiateProvider = super.instantiateProvider(cl, className);
            Intrinsics.checkNotNullExpressionValue(contentProviderInstantiateProvider, "instantiateProvider(...)");
            return contentProviderInstantiateProvider;
        }
        if (!CoreBootLoader.INSTANCE.isCoreReady() || CoreBootLoader.INSTANCE.isInSafeMode()) {
            return new NoOpShellProvider();
        }
        ClassLoader coreClassLoader = CoreBootLoader.INSTANCE.getCoreClassLoader();
        if (coreClassLoader != null) {
            cl = coreClassLoader;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ZCarPlayComponentFactory zcplayComponentFactory = this;
            noOpShellProviderM511constructorimpl = Result.m511constructorimpl(super.instantiateProvider(cl, className));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            noOpShellProviderM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m514exceptionOrNullimpl(noOpShellProviderM511constructorimpl) != null) {
            noOpShellProviderM511constructorimpl = new NoOpShellProvider();
        }
        return (ContentProvider) noOpShellProviderM511constructorimpl;
    }

    private final boolean fpVerifyHostBuiltInClass(String str) {
        return StringsKt.startsWith$default(str, "com.zcplay.shell.", false, 2, (Object) null);
    }
}
