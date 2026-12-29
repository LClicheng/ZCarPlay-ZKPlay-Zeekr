package com.freeplay.telemetry;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import com.shilapi.xcertplay.transport.VehicleGear;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/**
 * 极氪 8295 CarSensorManager 反射只读后端（与极氪 001 / 7X / 007GT / 9X SA8295P 实车验证对齐）。
 *
 * <p>实车证据：新 8295 固件常已移除旧版 ECARX AdaptAPI，且标准 CarPropertyManager 动态项多为假桩，
 * 真正持续出数的原生通道为 android.car.Car.getCarManager("sensor")（CarSensorManager），提供：
 * 0x11600207 车速（km/h，换算 m/s）、0x11400400 挡位（0=P/1=R/2=N/3=D）、0x11600204 总里程（km）、
 * 0x6000002C SOC（%）、0x60000009 续航（km）、0x60000003/05 内外温（°C）、0x60000017~1A 四轮胎压（kPa）。
 * 仅在检测到 0x6000xxxx 极氪厂商传感器时激活，不干扰非极氪通用 AAOS 车机。
 */
public final class CarSensorSignalChannel implements SignalChannel {
    private static final String CAR_CLASS = "android.car.Car";
    private static final long RETRY_COOLDOWN_MS = 5000L;
    private static final long SPEED_PUSH_FRESH_MS = 1500L;
    private static final long SPEED_POLL_FRESH_MS = 80L;
    private static final long GEAR_PUSH_FRESH_MS = 1000L;
    private static final long GEAR_POLL_FRESH_MS = 500L;
    private static final long SLOW_CACHE_FRESH_MS = 10_000L;
    private static final float MOVING_SPEED_KMH_THRESHOLD = 0.05f;

    // 极氪 8295 CarSensorManager 实车验证传感器 ID
    static final int VENDOR_SPEED_KMH = 0x11600207;
    static final int VENDOR_GEAR = 0x11400400;
    static final int VENDOR_ODOMETER_KM = 0x11600204;
    static final int VENDOR_AMBIENT_TEMP_C = 0x60000003;
    static final int VENDOR_CABIN_TEMP_C = 0x60000005;
    static final int VENDOR_RANGE_KM = 0x60000009;
    static final int VENDOR_TIRE_FL_KPA = 0x60000017;
    static final int VENDOR_TIRE_FR_KPA = 0x60000018;
    static final int VENDOR_TIRE_RL_KPA = 0x60000019;
    static final int VENDOR_TIRE_RR_KPA = 0x6000001A;
    static final int VENDOR_SOC_PCT = 0x6000002C;

    private static final int[] SUBSCRIBED_SENSORS = {
            VENDOR_SPEED_KMH,
            VENDOR_GEAR,
            VENDOR_ODOMETER_KM,
            VENDOR_SOC_PCT,
            VENDOR_RANGE_KM,
            VENDOR_AMBIENT_TEMP_C,
            VENDOR_CABIN_TEMP_C,
            VENDOR_TIRE_FL_KPA,
            VENDOR_TIRE_FR_KPA,
            VENDOR_TIRE_RL_KPA,
            VENDOR_TIRE_RR_KPA
    };

    private static final class CachedEvent {
        final Float floatVal;
        final Integer intVal;
        final long eventTimestampNs;
        final long updatedAtMs;

        CachedEvent(Float floatVal, Integer intVal, long eventTimestampNs, long updatedAtMs) {
            this.floatVal = floatVal;
            this.intVal = intVal;
            this.eventTimestampNs = eventTimestampNs;
            this.updatedAtMs = updatedAtMs;
        }
    }

    private final Object lock = new Object();
    private final LongSupplier clockMs;
    private Context appContext;
    private boolean started;
    private Object carInstance;
    private volatile Object sensorManager;
    private volatile Object sensorListener;
    private volatile Method getLatestEventMethod;
    private volatile Set<Integer> supportedSensors = new HashSet<>();
    private volatile Set<Integer> registeredSensors = new HashSet<>();
    private final ConcurrentHashMap<Integer, CachedEvent> cache = new ConcurrentHashMap<>();
    private volatile long lastAcceptedMovingSpeedTsNs;
    private long nextAttemptAtMs;
    private volatile String lastError;
    private volatile Boolean presentCache;
    private volatile boolean permanentlyUnavailable;

    public CarSensorSignalChannel() {
        this(SystemClock::elapsedRealtime);
    }

    CarSensorSignalChannel(LongSupplier clockMs) {
        this.clockMs = clockMs != null ? clockMs : SystemClock::elapsedRealtime;
    }

    @Override
    public String name() {
        return "zeekr_car_sensor";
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
            fpUnregisterListenerLocked();
            fpReleaseCarLocked();
            sensorManager = null;
            getLatestEventMethod = null;
            supportedSensors = new HashSet<>();
            registeredSensors = new HashSet<>();
            cache.clear();
            lastAcceptedMovingSpeedTsNs = 0L;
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
        if (manager == null) {
            return null;
        }
        switch (sensorId) {
            case SignalCatalog.SENSOR_SPEED: {
                long freshMs = registeredSensors.contains(VENDOR_SPEED_KMH)
                        ? SPEED_PUSH_FRESH_MS : SPEED_POLL_FRESH_MS;
                Float kmh = fpReadSensorFloat(manager, VENDOR_SPEED_KMH, false, freshMs);
                return fpConvertZeekrSensorSpeedKmhToMps(kmh);
            }
            case SignalCatalog.SENSOR_ODOMETER:
                return fpReadSensorFloat(manager, VENDOR_ODOMETER_KM, true, SLOW_CACHE_FRESH_MS);
            case SignalCatalog.SENSOR_BATTERY_SOC:
                return fpReadSensorFloat(manager, VENDOR_SOC_PCT, false, SLOW_CACHE_FRESH_MS);
            case SignalCatalog.SENSOR_RANGE:
                return fpReadSensorFloat(manager, VENDOR_RANGE_KM, true, SLOW_CACHE_FRESH_MS);
            case SignalCatalog.SENSOR_OUTSIDE_TEMP:
                return fpReadSensorFloat(manager, VENDOR_AMBIENT_TEMP_C, false, SLOW_CACHE_FRESH_MS);
            case SignalCatalog.SENSOR_INSIDE_TEMP:
                return fpReadSensorFloat(manager, VENDOR_CABIN_TEMP_C, false, SLOW_CACHE_FRESH_MS);
            case SignalCatalog.SENSOR_TIRE_FL:
                return fpReadTireKpa(manager, VENDOR_TIRE_FL_KPA);
            case SignalCatalog.SENSOR_TIRE_FR:
                return fpReadTireKpa(manager, VENDOR_TIRE_FR_KPA);
            case SignalCatalog.SENSOR_TIRE_RL:
                return fpReadTireKpa(manager, VENDOR_TIRE_RL_KPA);
            case SignalCatalog.SENSOR_TIRE_RR:
                return fpReadTireKpa(manager, VENDOR_TIRE_RR_KPA);
            default:
                return null;
        }
    }

    @Override
    public VehicleGear fpQueryGear() {
        Object manager = fpResolveSensorHub();
        if (manager == null || !supportedSensors.contains(VENDOR_GEAR)) {
            return null;
        }
        long freshMs = registeredSensors.contains(VENDOR_GEAR)
                ? GEAR_PUSH_FRESH_MS : GEAR_POLL_FRESH_MS;
        CachedEvent ev = fpObtainEvent(manager, VENDOR_GEAR, freshMs);
        if (ev == null || ev.intVal == null) {
            return null;
        }
        return SignalCatalog.fpParseZeekrSensorGear(ev.intVal);
    }

    @Override
    public String fpChannelState() {
        if (sensorManager != null) {
            return "已连接(" + supportedSensors.size() + "项/订阅" + registeredSensors.size() + ")";
        }
        if (!started) {
            return "未启动";
        }
        return lastError != null ? "不可用(" + lastError + ")" : "初始化中";
    }

    /** 仅当 CarSensorManager 暴露极氪 0x6000xxxx 厂商传感器时才启用本通道，避免误匹配其他厂商 0x6001xxxx+。 */
    static boolean fpHasZeekrVendorSensors(int[] supportedIds) {
        if (supportedIds == null || supportedIds.length == 0) {
            return false;
        }
        for (int id : supportedIds) {
            if ((id & 0xFFFF0000) == 0x60000000) {
                return true;
            }
        }
        return false;
    }

    /** 极氪 8295 实车 0x6000xxxx 厂商传感器合法 availability 为 0/-1/1，其余传感器仅放行 0/-1。 */
    static boolean fpIsAllowedAvailability(int sensorId, Integer availability) {
        if (availability == null) {
            return true;
        }
        int av = availability;
        if ((sensorId & 0xFFFF0000) == 0x60000000) {
            return av == 0 || av == -1 || av == 1;
        }
        return av == 0 || av == -1;
    }

    /** 极氪 8295 0x11600207 实车报 km/h（0~260），折算为宿主约定的 m/s。 */
    static Float fpConvertZeekrSensorSpeedKmhToMps(Float kmh) {
        if (kmh == null || !Float.isFinite(kmh)) {
            return null;
        }
        float v = kmh;
        if (v < 0.0f || v > 260.0f) {
            return null;
        }
        return v / 3.6f;
    }

    /** 过滤极氪 8295 胎压驻车休眠哨兵值（-2.0 kPa），其余归一化交由 SignalCatalog 处理。 */
    static Float fpFilterZeekrTirePressure(Float rawKpa) {
        if (rawKpa == null || !Float.isFinite(rawKpa)) {
            return null;
        }
        if (Math.abs(rawKpa + 2.0f) < 1e-4f) {
            return null;
        }
        return SignalCatalog.fpNormTireKpa(rawKpa);
    }

    /** 供 JVM 单元测试直接挂载受控模拟 CarSensorManager，验证断流过期、轮询降级与逐项注销。 */
    void fpAttachManagerForTest(Object manager, int[] rawSupported) {
        synchronized (lock) {
            permanentlyUnavailable = false;
            started = true;
            presentCache = Boolean.TRUE;
            Set<Integer> supSet = new HashSet<>();
            if (rawSupported != null) {
                for (int id : rawSupported) {
                    supSet.add(id);
                }
            }
            Method latestMethod = null;
            try {
                latestMethod = manager.getClass().getMethod("getLatestSensorEvent", int.class);
            } catch (Throwable ignored) {
            }
            Set<Integer> regSet = new HashSet<>();
            Object listenerProxy = fpRegisterSensorListeners(manager, supSet, regSet);
            sensorManager = manager;
            sensorListener = listenerProxy;
            getLatestEventMethod = latestMethod;
            supportedSensors = supSet;
            registeredSensors = regSet;
            cache.clear();
            lastAcceptedMovingSpeedTsNs = 0L;
            lastError = null;
        }
    }

    /** CarService 断连时立即失效旧会话和缓存，并在锁外安全释放旧 Car 句柄，允许下一次读取重建连接。 */
    void fpHandleCarDisconnected(Object disconnectedCar) {
        Object carToClose = null;
        synchronized (lock) {
            if (disconnectedCar != null && carInstance != null && carInstance != disconnectedCar) {
                return;
            }
            fpUnregisterListenerLocked();
            sensorManager = null;
            sensorListener = null;
            getLatestEventMethod = null;
            supportedSensors = new HashSet<>();
            registeredSensors = new HashSet<>();
            cache.clear();
            lastAcceptedMovingSpeedTsNs = 0L;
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

    private Float fpReadTireKpa(Object manager, int vendorId) {
        Float raw = fpReadSensorFloat(manager, vendorId, false, SLOW_CACHE_FRESH_MS);
        return fpFilterZeekrTirePressure(raw);
    }

    private Float fpReadSensorFloat(Object manager, int vendorId, boolean preferInt, long freshMs) {
        if (!supportedSensors.contains(vendorId)) {
            return null;
        }
        CachedEvent ev = fpObtainEvent(manager, vendorId, freshMs);
        if (ev == null) {
            return null;
        }
        if (preferInt) {
            if (ev.intVal != null) {
                return ev.intVal.floatValue();
            }
            return ev.floatVal;
        }
        if (ev.floatVal != null) {
            return ev.floatVal;
        }
        return ev.intVal != null ? ev.intVal.floatValue() : null;
    }

    private CachedEvent fpObtainEvent(Object manager, int vendorId, long freshMs) {
        long now = clockMs.getAsLong();
        CachedEvent cached = cache.get(vendorId);
        if (cached != null && now >= cached.updatedAtMs && (now - cached.updatedAtMs) <= freshMs) {
            return cached;
        }
        Method getter = getLatestEventMethod;
        if (getter != null) {
            try {
                Object rawEvent = getter.invoke(manager, vendorId);
                CachedEvent parsed = fpParseAndStoreEvent(vendorId, rawEvent, now, true);
                if (parsed != null) {
                    return parsed;
                }
            } catch (Throwable ignored) {
            }
        }
        // 刷新失败且缓存已过期时，立即淘汰过期样本并返回 null，防止断流后旧车速/旧车况被无限续期
        if (cached != null) {
            cache.remove(vendorId, cached);
        }
        return null;
    }

    private CachedEvent fpParseAndStoreEvent(int expectedId, Object eventObj, long nowMs, boolean fromGetter) {
        if (eventObj == null) {
            return null;
        }
        try {
            int sensorType = expectedId;
            Object typeRaw = fpReadField(eventObj, "sensorType");
            if (typeRaw instanceof Number) {
                sensorType = ((Number) typeRaw).intValue();
            }
            if (sensorType == 0) {
                return null;
            }
            long eventTs = 0L;
            Object tsRaw = fpReadField(eventObj, "timestamp");
            if (tsRaw instanceof Number) {
                eventTs = ((Number) tsRaw).longValue();
                if (eventTs <= 0L) {
                    return null;
                }
            }
            Integer availability = null;
            Object avRaw = fpReadField(eventObj, "availability");
            if (avRaw instanceof Number) {
                availability = ((Number) avRaw).intValue();
            }
            if (!fpIsAllowedAvailability(sensorType, availability)) {
                return null;
            }
            Float fVal = null;
            Object floatsObj = fpReadField(eventObj, "floatValues");
            if (floatsObj instanceof float[]) {
                float[] arr = (float[]) floatsObj;
                if (arr.length > 0 && Float.isFinite(arr[0])) {
                    fVal = arr[0];
                }
            }
            Integer iVal = null;
            Object intsObj = fpReadField(eventObj, "intValues");
            if (intsObj instanceof int[]) {
                int[] arr = (int[]) intsObj;
                if (arr.length > 0) {
                    iVal = arr[0];
                }
            }
            if (fVal == null && iVal == null) {
                return null;
            }

            // 运动车速经 getLatestSensorEvent 拉取到与最近一次已接受运动样本完全相同 timestamp 的旧 lastEvent 时，
            // 说明硬件尚未产出新 CAN 帧（轮询频率高于车速帧率或发生断流），拒绝把旧样本再次续期为新样本
            if (sensorType == VENDOR_SPEED_KMH && fVal != null) {
                if (fVal > MOVING_SPEED_KMH_THRESHOLD) {
                    long prevTs = lastAcceptedMovingSpeedTsNs;
                    if (fromGetter && eventTs > 0L && prevTs > 0L && eventTs == prevTs) {
                        return null;
                    }
                    if (eventTs > 0L) {
                        lastAcceptedMovingSpeedTsNs = eventTs;
                    }
                } else {
                    lastAcceptedMovingSpeedTsNs = 0L;
                }
            }

            CachedEvent parsed = new CachedEvent(fVal, iVal, eventTs, nowMs);
            cache.put(sensorType, parsed);
            return parsed;
        } catch (Throwable ignored) {
            return null;
        }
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
            long now = clockMs.getAsLong();
            if (now < nextAttemptAtMs) {
                return null;
            }
            nextAttemptAtMs = now + RETRY_COOLDOWN_MS;
            ctx = appContext;
        }

        // 在锁外执行可能耗时 1.5s 的 Car.createCar 建连，避免阻塞主线程生命周期回调与 stop()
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
                    lastError = "Car创建为空";
                }
                return null;
            }
            Method getCarManager = carCls.getMethod("getCarManager", String.class);
            Object manager = getCarManager.invoke(localCar, "sensor");
            if (manager == null) {
                lastError = "sensor服务为空";
                return null;
            }
            Method getSupported = manager.getClass().getMethod("getSupportedSensors");
            int[] rawSupported = (int[]) getSupported.invoke(manager);
            if (!fpHasZeekrVendorSensors(rawSupported)) {
                lastError = (rawSupported == null || rawSupported.length == 0) ? "传感器表为空" : "非极氪8295传感器表";
                // 仅当明确返回非空且不含 0x6000xxxx 的非极氪传感器表时才持久锁定；空数组视作冷启动服务未就绪可重试
                if (rawSupported != null && rawSupported.length > 0) {
                    permanentlyUnavailable = true;
                }
                return null;
            }
            Set<Integer> supSet = new HashSet<>();
            for (int id : rawSupported) {
                supSet.add(id);
            }
            Method latestMethod = null;
            try {
                latestMethod = manager.getClass().getMethod("getLatestSensorEvent", int.class);
            } catch (Throwable ignored) {
            }
            Set<Integer> regSet = new HashSet<>();
            Object listenerProxy = fpRegisterSensorListeners(manager, supSet, regSet);
            synchronized (lock) {
                if (!started || sensorManager != null) {
                    return sensorManager;
                }
                carInstance = localCar;
                sensorManager = manager;
                sensorListener = listenerProxy;
                getLatestEventMethod = latestMethod;
                supportedSensors = supSet;
                registeredSensors = regSet;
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

    private Object fpRegisterSensorListeners(Object manager, Set<Integer> supSet, Set<Integer> outRegistered) {
        try {
            Method regMethod = null;
            for (Method m : manager.getClass().getMethods()) {
                if ("registerListener".equals(m.getName())) {
                    Class<?>[] params = m.getParameterTypes();
                    if (params.length == 3 && params[0].isInterface() && params[1] == int.class && params[2] == int.class) {
                        regMethod = m;
                        break;
                    }
                }
            }
            if (regMethod == null) {
                return null;
            }
            Class<?> listenerCls = regMethod.getParameterTypes()[0];
            Object proxy = Proxy.newProxyInstance(
                    listenerCls.getClassLoader(),
                    new Class<?>[] { listenerCls },
                    new InvocationHandler() {
                        @Override
                        public Object invoke(Object p, Method method, Object[] args) {
                            String name = method.getName();
                            if ("onSensorChanged".equals(name) && args != null && args.length > 0) {
                                fpParseAndStoreEvent(0, args[0], clockMs.getAsLong(), false);
                                return null;
                            }
                            if ("toString".equals(name)) return "FpZeekrCarSensorListener";
                            if ("hashCode".equals(name)) return System.identityHashCode(p);
                            if ("equals".equals(name)) return args != null && args.length == 1 && p == args[0];
                            return null;
                        }
                    });
            for (int id : SUBSCRIBED_SENSORS) {
                if (supSet.contains(id)) {
                    try {
                        Object ret = regMethod.invoke(manager, proxy, id, 3);
                        boolean accepted = (ret == null) || Boolean.TRUE.equals(ret);
                        if (accepted) {
                            outRegistered.add(id);
                        }
                    } catch (Throwable ignored) {
                    }
                }
            }
            return outRegistered.isEmpty() ? null : proxy;
        } catch (Throwable ignored) {
            return null;
        }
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
                            if ("toString".equals(n)) return "FpSensorCarLifecycle";
                            if ("hashCode".equals(n)) return System.identityHashCode(p);
                            if ("equals".equals(n)) return args != null && args.length == 1 && p == args[0];
                            return null;
                        }
                    });
            // waitTimeoutMs 传 0L 避免系统阻塞与 latch.await 叠加，统一由 latch.await(1500ms) 控制超时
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
                // 4 参 API 可用但遇到瞬时运行异常，交由退避重试而非降级丢失生命周期回调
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

    private static Object fpReadField(Object target, String fieldName) {
        try {
            Field f = target.getClass().getField(fieldName);
            return f.get(target);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private void fpUnregisterListenerLocked() {
        Object mgr = sensorManager;
        Object listener = sensorListener;
        Set<Integer> regSnapshot = new HashSet<>(registeredSensors);
        sensorListener = null;
        registeredSensors = new HashSet<>();
        if (mgr == null || listener == null) {
            return;
        }
        try {
            // 优先逐项调用两参 unregisterListener(listener, sensorId)，规避部分 8295 固件单参遍历 SparseArray 跳项缺陷
            Method twoArg = null;
            Method oneArg = null;
            for (Method m : mgr.getClass().getMethods()) {
                if (!"unregisterListener".equals(m.getName())) {
                    continue;
                }
                Class<?>[] params = m.getParameterTypes();
                if (params.length == 2 && params[1] == int.class) {
                    twoArg = m;
                } else if (params.length == 1) {
                    oneArg = m;
                }
            }
            if (twoArg != null && !regSnapshot.isEmpty()) {
                for (Integer sensorId : regSnapshot) {
                    try {
                        twoArg.invoke(mgr, listener, sensorId);
                    } catch (Throwable ignored) {
                    }
                }
                return;
            }
            if (oneArg != null) {
                oneArg.invoke(mgr, listener);
            }
        } catch (Throwable ignored) {
        }
    }

    private void fpReleaseCarLocked() {
        Object car = carInstance;
        carInstance = null;
        fpCloseCarHandle(car);
    }

    private static void fpCloseCarHandle(Object car) {
        if (car == null) {
            return;
        }
        try {
            car.getClass().getMethod("disconnect").invoke(car);
        } catch (Throwable ignored) {
        }
    }
}
