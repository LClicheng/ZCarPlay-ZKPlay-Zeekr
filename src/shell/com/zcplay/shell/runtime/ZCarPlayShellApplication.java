package com.zcplay.shell.runtime;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZCarPlayShellApplication.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0002¨\u0006\n"}, d2 = {"Lcom/zcplay/shell/runtime/ZCarPlayShellApplication;", "Landroid/app/Application;", "<init>", "()V", "attachBaseContext", "", TtmlNode.RUBY_BASE, "Landroid/content/Context;", "onCreate", "installWatchdogCrashHook", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZCarPlayShellApplication extends Application {
    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super.attachBaseContext(base);
        try {
            Result.Companion companion = Result.INSTANCE;
            ZCarPlayShellApplication zcplayShellApplication = this;
            CoreBootLoader coreBootLoader = CoreBootLoader.INSTANCE;
            ClassLoader classLoader = base.getClassLoader();
            Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
            ApplicationInfo applicationInfo = base.getApplicationInfo();
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Result.m511constructorimpl(coreBootLoader.bootstrapClassLoader(classLoader, applicationInfo));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        Object objM511constructorimpl;
        super.onCreate();
        fpDeployWatchdogCrashHook();
        ZCarPlayShellApplication zcplayShellApplication = this;
        CoreBootLoader.INSTANCE.refreshBundledExtensionsFlag(zcplayShellApplication);
        CoreBootLoader.INSTANCE.defaultPluginHost(zcplayShellApplication);
        if (CoreBootLoader.INSTANCE.isCoreReady()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ZCarPlayShellApplication zcplayShellApplication2 = this;
                ClassLoader coreClassLoader = CoreBootLoader.INSTANCE.getCoreClassLoader();
                if (coreClassLoader == null) {
                    coreClassLoader = getClassLoader();
                }
                Class<?> clsLoadClass = coreClassLoader.loadClass("com.shilapi.xcertplay.modular.ModuleManagerHostBridge");
                objM511constructorimpl = Result.m511constructorimpl(clsLoadClass.getMethod("ensureLocalExtensionsLoaded", Context.class).invoke(clsLoadClass.getField("INSTANCE").get(null), this));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(objM511constructorimpl);
            if (thM514exceptionOrNullimpl != null) {
                Log.w("ZCarPlayShell", "Early local extension preload skipped", thM514exceptionOrNullimpl);
                if (CoreBootLoader.INSTANCE.getAllowBundledExtensions()) {
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        ZCarPlayShellApplication zcplayShellApplication3 = this;
                        Result.m511constructorimpl(CoreBootLoader.bootstrapSelfBundledExtensions$default(CoreBootLoader.INSTANCE, this, null, 2, null));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m511constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            }
            CoreBootLoader.INSTANCE.markBootHealthy();
        }
    }

    private final void fpDeployWatchdogCrashHook() {
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.zcplay.shell.runtime.ZCarPlayShellApplication$$ExternalSyntheticLambda0
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                ZCarPlayShellApplication.installWatchdogCrashHook$lambda$5(this.f$0, defaultUncaughtExceptionHandler, thread, th);
            }
        });
    }

    static final void installWatchdogCrashHook$lambda$5(ZCarPlayShellApplication zcplayShellApplication, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        try {
            Result.Companion companion = Result.INSTANCE;
            Result.m511constructorimpl(Boolean.valueOf(CoreBootLoader.INSTANCE.recordUnhandledCrash()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th2));
        }
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
