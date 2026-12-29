package com.freeplay.telemetry;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import com.shilapi.xcertplay.transport.VehicleGear;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * 标准 AAOS CarPropertyManager 反射只读后端（第三优先级，兜底）。
 * 仅在极氪 Binder 与 ECARX AdaptAPI 不可用或未返回数据时补位。
 */
public final class CarPropertySignalChannel implements SignalChannel {
    private static final String CAR_CLASS = "android.car.Car";
    private static final String PROPERTY_MANAGER_CLASS = "android.car.hardware.property.CarPropertyManager";
    private static final long RETRY_COOLDOWN_MS = 5000L;

    // AAOS VehiclePropertyIds 标准常量
    private static final int PROP_PERF_VEHICLE_SPEED = 0x11600207;
    private static final int PROP_PERF_ODOMETER = 0x11600204;
    private static final int PROP_GEAR_SELECTION = 0x11400400;
    private static final int PROP_RANGE_REMAINING = 0x11600308;
    private static final int PROP_EV_BATTERY_LEVEL = 0x11600309;
    private static final int PROP_INFO_EV_BATTERY_CAPACITY = 0x11600106;
    private static final int PROP_ENV_OUTSIDE_TEMP = 0x11600703;
    private static final int PROP_HVAC_TEMP_CURRENT = 0x15600502;
    private static final int PROP_TIRE_PRESSURE = 0x17600309;

    // 车轮区域位掩码（VehicleAreaWheel）
    private static final int WHEEL_LEFT_FRONT = 0x1;
    private static final int WHEEL_RIGHT_FRONT = 0x2;
    private static final int WHEEL_LEFT_REAR = 0x4;
    private static final int WHEEL_RIGHT_REAR = 0x8;

    private final Object lock = new Object();
    private Context appContext;
    private boolean started;
    private Object carInstance;
    private volatile Object propertyManager;
    private volatile Method getFloatPropertyMethod;
    private volatile Method getIntPropertyMethod;
    private volatile Float cachedBatteryCapacityWh;
    private long nextAttemptAtMs;
    private volatile String lastError;
    private volatile Boolean presentCache;
    private volatile boolean permanentlyUnavailable;

    @Override
    public String name() {
        return "aaos_property";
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
            if (propertyManager == null) {
                nextAttemptAtMs = 0L;
            }
        }
        // 不在 Activity.onStart() 主线程同步执行 Car.createCar，交由遥测后台线程立即建连，避免主线程 Looper 自死锁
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
            propertyManager = null;
            getFloatPropertyMethod = null;
            getIntPropertyMethod = null;
            cachedBatteryCapacityWh = null;
            appContext = null;
        }
    }

    @Override
    public boolean isReady() {
        return fpResolvePropertyHub() != null;
    }

    @Override
    public Float fpQueryFloat(int sensorId) {
        Object manager = fpResolvePropertyHub();
        if (manager == null) {
            return null;
        }
        switch (sensorId) {
            case SignalCatalog.SENSOR_SPEED:
                return fpReadPropertyFloat(manager, PROP_PERF_VEHICLE_SPEED, 0);
            case SignalCatalog.SENSOR_ODOMETER:
                return fpReadPropertyFloat(manager, PROP_PERF_ODOMETER, 0);
            case SignalCatalog.SENSOR_RANGE: {
                Float meters = fpReadPropertyFloat(manager, PROP_RANGE_REMAINING, 0);
                if (meters == null || meters < 0.0f) {
                    return null;
                }
                // AAOS RANGE_REMAINING 标准单位固定为米，统一折算 km
                return meters / 1000.0f;
            }
            case SignalCatalog.SENSOR_BATTERY_SOC:
                return fpComputeSocPercent(manager);
            case SignalCatalog.SENSOR_OUTSIDE_TEMP:
                return fpReadPropertyFloat(manager, PROP_ENV_OUTSIDE_TEMP, 0);
            case SignalCatalog.SENSOR_INSIDE_TEMP: {
                Float seat1 = fpReadPropertyFloat(manager, PROP_HVAC_TEMP_CURRENT, 1);
                return seat1 != null ? seat1 : fpReadPropertyFloat(manager, PROP_HVAC_TEMP_CURRENT, 0);
            }
            case SignalCatalog.SENSOR_TIRE_FL:
                return fpReadPropertyFloat(manager, PROP_TIRE_PRESSURE, WHEEL_LEFT_FRONT);
            case SignalCatalog.SENSOR_TIRE_FR:
                return fpReadPropertyFloat(manager, PROP_TIRE_PRESSURE, WHEEL_RIGHT_FRONT);
            case SignalCatalog.SENSOR_TIRE_RL:
                return fpReadPropertyFloat(manager, PROP_TIRE_PRESSURE, WHEEL_LEFT_REAR);
            case SignalCatalog.SENSOR_TIRE_RR:
                return fpReadPropertyFloat(manager, PROP_TIRE_PRESSURE, WHEEL_RIGHT_REAR);
            default:
                return null;
        }
    }

    @Override
    public VehicleGear fpQueryGear() {
        Object manager = fpResolvePropertyHub();
        Method method = getIntPropertyMethod;
        if (manager == null || method == null) {
            return null;
        }
        try {
            Object raw = method.invoke(manager, PROP_GEAR_SELECTION, 0);
            if (raw instanceof Number) {
                return SignalCatalog.fpParseAaosGear(((Number) raw).intValue());
            }
            return null;
        } catch (Throwable ignored) {
            return null;
        }
    }

    @Override
    public String fpChannelState() {
        if (propertyManager != null) {
            return "已连接";
        }
        if (!started) {
            return "未启动";
        }
        return lastError != null ? "不可用(" + lastError + ")" : "初始化中";
    }

    private Float fpComputeSocPercent(Object manager) {
        Float levelWh = fpReadPropertyFloat(manager, PROP_EV_BATTERY_LEVEL, 0);
        if (levelWh == null || levelWh < 0.0f) {
            return null;
        }
        Float capacityWh = cachedBatteryCapacityWh;
        if (capacityWh == null) {
            capacityWh = fpReadPropertyFloat(manager, PROP_INFO_EV_BATTERY_CAPACITY, 0);
            if (capacityWh != null && capacityWh > 100.0f) {
                cachedBatteryCapacityWh = capacityWh;
            }
        }
        if (capacityWh != null && capacityWh > 100.0f) {
            float pct = (levelWh / capacityWh) * 100.0f;
            if (pct >= 0.0f && pct <= 100.0f) {
                return pct;
            }
        }
        if (levelWh <= 100.0f) {
            return levelWh;
        }
        return null;
    }

    private Float fpReadPropertyFloat(Object manager, int propertyId, int areaId) {
        Method method = getFloatPropertyMethod;
        if (method == null) {
            return null;
        }
        try {
            Object raw = method.invoke(manager, propertyId, areaId);
            if (raw instanceof Number) {
                float value = ((Number) raw).floatValue();
                return Float.isFinite(value) ? value : null;
            }
            return null;
        } catch (Throwable ignored) {
            return null;
        }
    }

    private Object fpResolvePropertyHub() {
        Object current = propertyManager;
        if (current != null) {
            return current;
        }
        if (permanentlyUnavailable || fpIsMainThread()) {
            return null;
        }
        Context ctx;
        synchronized (lock) {
            if (propertyManager != null) {
                return propertyManager;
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
            Throwable[] createErr = new Throwable[1];
            localCar = fpCreateCarSafe(carCls, ctx, createErr);
            if (localCar == null) {
                Throwable cause = createErr[0];
                if (cause != null) {
                    lastError = cause.getClass().getSimpleName();
                    if (fpIsPermanentFailure(cause)) {
                        permanentlyUnavailable = true;
                    }
                } else {
                    lastError = "Car.createCar为空";
                }
                return null;
            }
            Method getCarManager = carCls.getMethod("getCarManager", String.class);
            Object manager = getCarManager.invoke(localCar, "property");
            if (manager == null) {
                lastError = "property服务为空";
                return null;
            }
            Class<?> propCls = Class.forName(PROPERTY_MANAGER_CLASS);
            Method floatMethod = propCls.getMethod("getFloatProperty", int.class, int.class);
            Method intMethod = propCls.getMethod("getIntProperty", int.class, int.class);
            synchronized (lock) {
                if (!started || propertyManager != null) {
                    return propertyManager;
                }
                carInstance = localCar;
                propertyManager = manager;
                getFloatPropertyMethod = floatMethod;
                getIntPropertyMethod = intMethod;
                lastError = null;
                committed = true;
                return manager;
            }
        } catch (Throwable t) {
            Throwable cause = (t instanceof InvocationTargetException && t.getCause() != null) ? t.getCause() : t;
            lastError = cause.getClass().getSimpleName();
            if (fpIsPermanentFailure(cause)) {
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

    private static boolean fpIsPermanentFailure(Throwable cause) {
        return cause instanceof NoSuchMethodException
                || cause instanceof ClassNotFoundException
                || cause instanceof SecurityException;
    }

    private Object fpCreateCarSafe(Class<?> carCls, Context app, Throwable[] outLastErr) {
        Throwable permanentErr = null;
        boolean sawTransientFailure = false;
        try {
            Class<?> listenerCls = Class.forName("android.car.Car$CarServiceLifecycleListener");
            final CountDownLatch latch = new CountDownLatch(1);
            Object listener = Proxy.newProxyInstance(
                    listenerCls.getClassLoader(),
                    new Class<?>[] { listenerCls },
                    new InvocationHandler() {
                        @Override
                        public Object invoke(Object p, Method m, Object[] args) {
                            String n = m.getName();
                            if ("onLifecycleChanged".equals(n) && args != null && args.length >= 2) {
                                if (Boolean.TRUE.equals(args[1])) {
                                    latch.countDown();
                                } else {
                                    fpHandleCarDisconnected(args[0]);
                                }
                                return null;
                            }
                            if ("toString".equals(n)) return "FpPropertyCarLifecycle";
                            if ("hashCode".equals(n)) return System.identityHashCode(p);
                            if ("equals".equals(n)) return args != null && args.length == 1 && p == args[0];
                            return null;
                        }
                    });
            Method m4 = carCls.getMethod("createCar", Context.class, Handler.class, long.class, listenerCls);
            Object car = m4.invoke(null, app, null, 0L, listener);
            if (car != null) {
                boolean ready = false;
                try {
                    ready = latch.await(1500L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException ignored) {
                    Thread.currentThread().interrupt();
                }
                if (ready || fpIsCarConnected(car)) {
                    return car;
                }
                fpCloseCarHandle(car);
                // 4 参 API 已存在但本次 CarService 冷启动超时，直接返回 null 交由退避重试，不再穿透丢失断连监听的 1/2 参旧重载
                return null;
            }
            return null;
        } catch (Throwable t) {
            Throwable cause = (t instanceof InvocationTargetException && t.getCause() != null) ? t.getCause() : t;
            if (cause instanceof NoSuchMethodException || cause instanceof ClassNotFoundException) {
                permanentErr = cause;
            } else if (cause instanceof SecurityException) {
                if (outLastErr != null && outLastErr.length > 0) {
                    outLastErr[0] = cause;
                }
                return null;
            } else {
                return null;
            }
        }
        try {
            Object car = carCls.getMethod("createCar", Context.class).invoke(null, app);
            if (car != null) {
                if (fpIsCarConnected(car)) {
                    return car;
                }
                fpCloseCarHandle(car);
            }
            sawTransientFailure = true;
        } catch (Throwable t) {
            Throwable cause = (t instanceof InvocationTargetException && t.getCause() != null) ? t.getCause() : t;
            if (fpIsPermanentFailure(cause)) {
                if (permanentErr == null || cause instanceof SecurityException) {
                    permanentErr = cause;
                }
            } else {
                sawTransientFailure = true;
            }
        }
        try {
            final CountDownLatch connLatch = new CountDownLatch(1);
            final Object[] carHolder = new Object[1];
            ServiceConnection conn = new ServiceConnection() {
                @Override
                public void onServiceConnected(ComponentName name, IBinder service) {
                    connLatch.countDown();
                }

                @Override
                public void onServiceDisconnected(ComponentName name) {
                    fpHandleCarDisconnected(carHolder[0]);
                }
            };
            Object car = carCls.getMethod("createCar", Context.class, ServiceConnection.class).invoke(null, app, conn);
            carHolder[0] = car;
            if (car != null) {
                try {
                    carCls.getMethod("connect").invoke(car);
                } catch (Throwable ignored) {
                }
                boolean ready = false;
                try {
                    ready = connLatch.await(1500L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException ignored) {
                    Thread.currentThread().interrupt();
                }
                if (ready || fpIsCarConnected(car)) {
                    return car;
                }
                sawTransientFailure = true;
                fpCloseCarHandle(car);
            }
        } catch (Throwable t) {
            Throwable cause = (t instanceof InvocationTargetException && t.getCause() != null) ? t.getCause() : t;
            if (fpIsPermanentFailure(cause)) {
                if (permanentErr == null || cause instanceof SecurityException) {
                    permanentErr = cause;
                }
            } else {
                sawTransientFailure = true;
            }
        }
        if (outLastErr != null && outLastErr.length > 0 && !sawTransientFailure && permanentErr != null) {
            outLastErr[0] = permanentErr;
        }
        return null;
    }

    private static boolean fpIsCarConnected(Object car) {
        if (car == null) {
            return false;
        }
        try {
            Object ret = car.getClass().getMethod("isConnected").invoke(car);
            return Boolean.TRUE.equals(ret);
        } catch (Throwable ignored) {
            return false;
        }
    }

    void fpHandleCarDisconnected(Object disconnectedCar) {
        Object carToClose = null;
        synchronized (lock) {
            if (disconnectedCar != null && carInstance != null && carInstance != disconnectedCar) {
                return;
            }
            propertyManager = null;
            getFloatPropertyMethod = null;
            getIntPropertyMethod = null;
            cachedBatteryCapacityWh = null;
            if (disconnectedCar == null || carInstance == disconnectedCar) {
                carToClose = carInstance;
                carInstance = null;
            }
            nextAttemptAtMs = 0L;
            lastError = "服务已断开";
        }
        if (carToClose != null) {
            fpCloseCarHandle(carToClose);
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
