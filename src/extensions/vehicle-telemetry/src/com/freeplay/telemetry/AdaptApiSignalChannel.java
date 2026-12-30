package com.freeplay.telemetry;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import com.shilapi.xcertplay.transport.VehicleGear;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * ECARX AdaptAPI 反射只读后端（第二优先级）。
 * 通过 com.ecarx.xui.adaptapi.car.Car -> ICar.getSensorManager -> ISensor 读取车况和档位。
 */
public final class AdaptApiSignalChannel implements SignalChannel {
    private static final String CAR_CLASS = "com.ecarx.xui.adaptapi.car.Car";
    private static final String ICAR_CLASS = "com.ecarx.xui.adaptapi.car.ICar";
    private static final String ISENSOR_CLASS = "com.ecarx.xui.adaptapi.car.sensor.ISensor";
    private static final long RETRY_COOLDOWN_MS = 5000L;

    private final Object lock = new Object();
    private Context appContext;
    private boolean started;
    private Object carInstance;
    private volatile Object sensorManager;
    private volatile Method getSensorLatestValueMethod;
    private volatile Method getSensorEventMethod;
    private long nextAttemptAtMs;
    private volatile String lastError;
    private volatile Boolean presentCache;
    private volatile boolean permanentlyUnavailable;

    @Override
    public String name() {
        return "ecarx_adaptapi";
    }

    @Override
    public boolean fpProbeAvailable(Context context) {
        Boolean cached = presentCache;
        if (cached != null) {
            return cached;
        }
        boolean found;
        try {
            Class.forName(CAR_CLASS);
            found = true;
        } catch (Throwable ignored) {
            found = false;
        }
        presentCache = found;
        return found;
    }

    @Override
    public void start(Context context) {
        if (context == null) {
            return;
        }
        synchronized (lock) {
            appContext = context.getApplicationContext();
            if (appContext == null) {
                appContext = context;
            }
            started = true;
            if (sensorManager == null) {
                nextAttemptAtMs = 0L;
            }
        }
        // 不在 Activity.onStart() 主线程同步执行 AdaptAPI 反射建连，交由后台线程首次采样建连
    }

    @Override
    public void stop() {
        synchronized (lock) {
            started = false;
            nextAttemptAtMs = 0L;
            if (!permanentlyUnavailable) {
                lastError = null;
            }
            fpReleaseCarLocked();
            sensorManager = null;
            getSensorLatestValueMethod = null;
            getSensorEventMethod = null;
            appContext = null;
        }
    }

    @Override
    public boolean isReady() {
        return fpResolveSensorHub() != null;
    }

    @Override
    public Float fpQueryFloat(int sensorId) {
        Object manager = fpResolveSensorHub();
        Method method = getSensorLatestValueMethod;
        if (manager == null || method == null) {
            return null;
        }
        try {
            Object raw = method.invoke(manager, sensorId);
            if (raw instanceof Number) {
                float value = ((Number) raw).floatValue();
                return Float.isFinite(value) ? value : null;
            }
            return null;
        } catch (Throwable ignored) {
            return null;
        }
    }

    @Override
    public VehicleGear fpQueryGear() {
        Object manager = fpResolveSensorHub();
        Method method = getSensorEventMethod;
        if (manager == null || method == null) {
            return null;
        }
        try {
            Object raw = method.invoke(manager, SignalCatalog.SENSOR_GEAR);
            if (raw instanceof Number) {
                return SignalCatalog.fpParseNativeGear(((Number) raw).intValue());
            }
            return null;
        } catch (Throwable ignored) {
            return null;
        }
    }

    @Override
    public String fpChannelState() {
        if (sensorManager != null) {
            return "已连接";
        }
        if (!started) {
            return "未启动";
        }
        return lastError != null ? "不可用(" + lastError + ")" : "初始化中";
    }

    private Object fpResolveSensorHub() {
        Object current = sensorManager;
        if (current != null) {
            return current;
        }
        if (permanentlyUnavailable || fpIsMainThread()) {
            return null;
        }
        Context ctx;
        synchronized (lock) {
            if (sensorManager != null) {
                return sensorManager;
            }
            if (permanentlyUnavailable || !started || appContext == null || !fpProbeAvailable(appContext)) {
                return null;
            }
            long now = SystemClock.elapsedRealtime();
            if (now < nextAttemptAtMs) {
                return null;
            }
            nextAttemptAtMs = now + RETRY_COOLDOWN_MS;
            ctx = appContext;
        }
        Object localCar = null;
        boolean committed = false;
        try {
            Class<?> carCls = Class.forName(CAR_CLASS);
            Method createMethod = carCls.getMethod("create", Context.class);
            localCar = createMethod.invoke(null, ctx);
            if (localCar == null) {
                lastError = "Car.create为空";
                return null;
            }
            fpConnectCarIfPresent(localCar);
            Class<?> iCarCls = Class.forName(ICAR_CLASS);
            Method getSensorManagerMethod = iCarCls.getMethod("getSensorManager");
            Object manager = getSensorManagerMethod.invoke(localCar);
            if (manager == null) {
                lastError = "SensorManager为空";
                return null;
            }
            Class<?> iSensorCls = Class.forName(ISENSOR_CLASS);
            Method latestMethod = iSensorCls.getMethod("getSensorLatestValue", int.class);
            Method eventMethod = iSensorCls.getMethod("getSensorEvent", int.class);
            synchronized (lock) {
                if (!started || sensorManager != null) {
                    return sensorManager;
                }
                carInstance = localCar;
                sensorManager = manager;
                getSensorLatestValueMethod = latestMethod;
                getSensorEventMethod = eventMethod;
                lastError = null;
                committed = true;
                return manager;
            }
        } catch (Throwable t) {
            Throwable cause = (t instanceof InvocationTargetException && t.getCause() != null) ? t.getCause() : t;
            lastError = cause.getClass().getSimpleName();
            if (cause instanceof NoSuchMethodException
                    || cause instanceof ClassNotFoundException
                    || cause instanceof SecurityException) {
                // Android 12+ 隐藏 API 拦截或接口不存在属于进程级持久不可用，永久锁定避免周期性重试刷日志
                permanentlyUnavailable = true;
            }
            return null;
        } finally {
            if (!committed && localCar != null) {
                fpCloseCarHandle(localCar);
            }
        }
    }

    private static boolean fpIsMainThread() {
        try {
            Looper main = Looper.getMainLooper();
            return main != null && Looper.myLooper() == main;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private void fpConnectCarIfPresent(Object car) {
        try {
            Method connect = car.getClass().getMethod("connect");
            connect.invoke(car);
        } catch (Throwable ignored) {
        }
    }

    private void fpReleaseCarLocked() {
        Object car = carInstance;
        carInstance = null;
        fpCloseCarHandle(car);
    }

    private void fpCloseCarHandle(Object car) {
        if (car == null) {
            return;
        }
        try {
            Method disconnect = car.getClass().getMethod("disconnect");
            disconnect.invoke(car);
        } catch (Throwable ignored) {
        }
    }
}
