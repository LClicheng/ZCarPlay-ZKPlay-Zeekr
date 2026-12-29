package com.shilapi.xcertplay.host;

import android.content.Context;
import android.util.Log;
import androidx.work.ListenableWorker;
import androidx.work.WorkerFactory;
import androidx.work.WorkerParameters;
import java.lang.reflect.Constructor;

public final class CoreDelegatingWorkerFactory extends WorkerFactory {
    private static final String TAG = "ZCarPlay-WorkFactory";

    @Override // androidx.work.WorkerFactory
    public ListenableWorker createWorker(Context context, String str, WorkerParameters workerParameters) {
        Class<? extends ListenableWorker> clsResolveWorkerClass = resolveWorkerClass(context, str);
        if (clsResolveWorkerClass == null) {
            return null;
        }
        try {
            Constructor<? extends ListenableWorker> declaredConstructor = clsResolveWorkerClass.getDeclaredConstructor(Context.class, WorkerParameters.class);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(context, workerParameters);
        } catch (Throwable th) {
            Log.w(TAG, "Failed to instantiate worker " + str, th);
            return null;
        }
    }

    private static Class<? extends ListenableWorker> resolveWorkerClass(Context context, String str) {
        Class<? extends ListenableWorker> clsTryLoad = tryLoad(obtainCoreClassLoader(), str);
        if (clsTryLoad != null) {
            return clsTryLoad;
        }
        Class<? extends ListenableWorker> clsTryLoad2 = tryLoad(context.getClassLoader(), str);
        return clsTryLoad2 != null ? clsTryLoad2 : tryLoad(CoreDelegatingWorkerFactory.class.getClassLoader(), str);
    }

    private static ClassLoader obtainCoreClassLoader() {
        try {
            Class<?> cls = Class.forName("com.zcplay.shell.runtime.CoreBootLoader");
            Object objInvoke = cls.getMethod("getCoreClassLoader", new Class[0]).invoke(cls.getField("INSTANCE").get(null), new Object[0]);
            if (objInvoke instanceof ClassLoader) {
                return (ClassLoader) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static Class<? extends ListenableWorker> tryLoad(ClassLoader classLoader, String str) {
        if (classLoader == null) {
            return null;
        }
        try {
            Class<?> clsLoadClass = classLoader.loadClass(str);
            if (ListenableWorker.class.isAssignableFrom(clsLoadClass)) {
                return clsLoadClass.asSubclass(ListenableWorker.class);
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
