package com.shilapi.xcertplay;

import android.content.Context;
import android.content.pm.PermissionInfo;
import android.os.Build;
import android.os.SystemClock;
import com.shilapi.xcertplay.transport.VehicleGear;
import com.shilapi.xcertplay.transport.VehicleSpeedReading;
import com.shilapi.xcertplay.transport.VehicleSpeedSample;
import com.shilapi.xcertplay.transport.VehicleSpeedSource;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AaosWheelSpeed.kt */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0003\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001VB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u00109\u001a\u00020.J\u000e\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u001cJ\b\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020=H\u0016J\n\u0010?\u001a\u0004\u0018\u00010@H\u0016J\u000f\u0010A\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010BJ\b\u0010C\u001a\u00020\u000bH\u0016J\b\u0010D\u001a\u00020\u0005H\u0016J\u000e\u0010E\u001a\u00020F2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010G\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cJ\u0017\u0010H\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002¢\u0006\u0002\u0010IJ\u0017\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010J\u001a\u00020\u000bH\u0000¢\u0006\u0002\bKJ\u0019\u0010L\u001a\u0004\u0018\u00010\u00142\u0006\u0010M\u001a\u000205H\u0000¢\u0006\u0004\bN\u0010OJ\b\u0010P\u001a\u00020=H\u0002J\b\u00101\u001a\u00020.H\u0002J\n\u0010!\u001a\u0004\u0018\u00010 H\u0002J\b\u0010Q\u001a\u00020=H\u0002J\u0018\u0010R\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u00052\u0006\u0010T\u001a\u00020UH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010&\u001a\u0012\u0012\u0004\u0012\u00020(0'j\b\u0012\u0004\u0012\u00020(`)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0004\n\u0002\u00106R\u0012\u00107\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u00108¨\u0006W"}, d2 = {"Lcom/shilapi/xcertplay/AaosWheelSpeed;", "Lcom/shilapi/xcertplay/transport/VehicleSpeedSource;", "<init>", "()V", "TAG", "", "CAR", "PROPERTY_MANAGER", "PERMISSION_SPEED", "PROPERTY_SERVICE", "PERF_VEHICLE_SPEED", "", "GEAR_SELECTION", "GLOBAL_AREA", "GEAR_NEUTRAL", "GEAR_REVERSE", "GEAR_PARK", "GEAR_DRIVE", "GEAR_FIRST", "MAX_METERS_PER_SECOND", "", "READ_MILLIS", "", "GEAR_EVERY_READS", "RETRY_MILLIS", "MAX_SAMPLES", "MAX_FAILURE_CHARS", "context", "Landroid/content/Context;", "executor", "Ljava/util/concurrent/ScheduledExecutorService;", "car", "", "manager", "readFloat", "Ljava/lang/reflect/Method;", "readInt", "nextAttemptMillis", "samples", "Ljava/util/ArrayList;", "Lcom/shilapi/xcertplay/transport/VehicleSpeedSample;", "Lkotlin/collections/ArrayList;", "gear", "Lcom/shilapi/xcertplay/transport/VehicleGear;", "reads", "firstSampleLogged", "", "failureLogged", "permissionCheckedMillis", "speedPermitted", "failure", "speedReads", "lastRaw", "", "Ljava/lang/Float;", "lastGear", "Ljava/lang/Integer;", "present", "attach", "appContext", "start", "", "stop", "drain", "Lcom/shilapi/xcertplay/transport/VehicleSpeedReading;", "latest", "()Ljava/lang/Double;", "pendingSampleCount", "status", "speedPermission", "Lcom/shilapi/xcertplay/AaosWheelSpeed$SpeedPermission;", "permissionState", "protection", "(Landroid/content/Context;)Ljava/lang/Integer;", "selection", "gear$common", "metersPerSecond", "raw", "metersPerSecond$common", "(F)Ljava/lang/Double;", "poll", "release", "describe", "step", "error", "", "SpeedPermission", "common"}, k = AaosWheelSpeed.GEAR_NEUTRAL, mv = {AaosWheelSpeed.GEAR_REVERSE, AaosWheelSpeed.GEAR_REVERSE, AaosWheelSpeed.GLOBAL_AREA}, xi = 48)
public final class AaosWheelSpeed implements VehicleSpeedSource {
    private static final String CAR = "android.car.Car";
    private static final int GEAR_DRIVE = 8;
    private static final int GEAR_EVERY_READS = 10;
    private static final int GEAR_FIRST = 16;
    private static final int GEAR_NEUTRAL = 1;
    private static final int GEAR_PARK = 4;
    private static final int GEAR_REVERSE = 2;
    private static final int GEAR_SELECTION = 289408000;
    private static final int GLOBAL_AREA = 0;
    private static final int MAX_FAILURE_CHARS = 160;
    private static final double MAX_METERS_PER_SECOND = 90.0d;
    private static final int MAX_SAMPLES = 40;
    private static final int PERF_VEHICLE_SPEED = 291504647;
    public static final String PERMISSION_SPEED = "android.car.permission.CAR_SPEED";
    private static final String PROPERTY_MANAGER = "android.car.hardware.property.CarPropertyManager";
    private static final String PROPERTY_SERVICE = "property";
    private static final long READ_MILLIS = 100;
    private static final long RETRY_MILLIS = 5000;
    private static final String TAG = "DiPlay-CarSpeed";
    private static Object car;
    private static Context context;
    private static ScheduledExecutorService executor;
    private static volatile String failure;
    private static boolean failureLogged;
    private static boolean firstSampleLogged;
    private static VehicleGear gear;
    private static volatile Integer lastGear;
    private static volatile Float lastRaw;
    private static Object manager;
    private static long nextAttemptMillis;
    private static Method readFloat;
    private static Method readInt;
    private static int reads;
    private static boolean speedPermitted;
    private static volatile int speedReads;
    public static final AaosWheelSpeed INSTANCE = new AaosWheelSpeed();
    private static final ArrayList<VehicleSpeedSample> samples = new ArrayList<>();
    private static long permissionCheckedMillis = -4611686018427387904L;

    /* JADX INFO: compiled from: AaosWheelSpeed.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/AaosWheelSpeed$SpeedPermission;", "", "<init>", "(Ljava/lang/String;I)V", "GRANTED", "REQUESTABLE", "UNAVAILABLE", "common"}, k = AaosWheelSpeed.GEAR_NEUTRAL, mv = {AaosWheelSpeed.GEAR_REVERSE, AaosWheelSpeed.GEAR_REVERSE, AaosWheelSpeed.GLOBAL_AREA}, xi = 48)
    public enum SpeedPermission {
        GRANTED,
        REQUESTABLE,
        UNAVAILABLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<SpeedPermission> getEntries() {
            return $ENTRIES;
        }
    }

    private AaosWheelSpeed() {
    }

    public final boolean present() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            AaosWheelSpeed aaosWheelSpeed = this;
            obj = Result.constructor-impl(Class.forName(CAR));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Result.isSuccess-impl(obj);
    }

    public final AaosWheelSpeed attach(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        context = appContext.getApplicationContext();
        return this;
    }

    public synchronized void start() {
        if (executor != null) {
            return;
        }
        samples.clear();
        gear = null;
        reads = GLOBAL_AREA;
        firstSampleLogged = false;
        failure = null;
        nextAttemptMillis = 0L;
        permissionCheckedMillis = -4611686018427387904L;
        speedReads = GLOBAL_AREA;
        lastRaw = null;
        lastGear = null;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.shilapi.xcertplay.AaosWheelSpeed$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return AaosWheelSpeed.start$lambda$3(runnable);
            }
        });
        final AaosWheelSpeed aaosWheelSpeed = INSTANCE;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new Runnable() { // from class: com.shilapi.xcertplay.AaosWheelSpeed$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.poll();
            }
        }, 0L, READ_MILLIS, TimeUnit.MILLISECONDS);
        executor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        DiagnosticLog.i(TAG, "car speed started");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread start$lambda$3(Runnable runnable) {
        Thread thread = new Thread(runnable, "diplay-car-speed");
        thread.setDaemon(true);
        return thread;
    }

    public void stop() {
        ScheduledExecutorService scheduledExecutorService;
        synchronized (this) {
            scheduledExecutorService = executor;
            executor = null;
        }
        if (scheduledExecutorService == null) {
            return;
        }
        scheduledExecutorService.execute(new Runnable() { // from class: com.shilapi.xcertplay.AaosWheelSpeed$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.release();
            }
        });
        scheduledExecutorService.shutdown();
        DiagnosticLog.i(TAG, "car speed stopped");
    }

    public synchronized VehicleSpeedReading drain() {
        ArrayList<VehicleSpeedSample> arrayList = samples;
        if (arrayList.isEmpty()) {
            return null;
        }
        VehicleGear vehicleGear = gear;
        if (vehicleGear == null) {
            vehicleGear = VehicleGear.DRIVE;
        }
        VehicleSpeedReading vehicleSpeedReading = new VehicleSpeedReading(vehicleGear, CollectionsKt.toList(arrayList));
        arrayList.clear();
        return vehicleSpeedReading;
    }

    public Double latest() {
        Float f = lastRaw;
        Double dMetersPerSecond$common = f != null ? metersPerSecond$common(f.floatValue()) : null;
        if (executor != null) {
            return dMetersPerSecond$common;
        }
        return null;
    }

    public synchronized int pendingSampleCount() {
        return samples.size();
    }

    public String status() {
        String strPermissionState;
        String str = failure;
        if (str == null) {
            str = manager != null ? "ready" : "none";
        }
        Context context2 = context;
        if (context2 == null || (strPermissionState = permissionState(context2)) == null) {
            strPermissionState = "none";
        }
        int i = reads;
        int i2 = speedReads;
        Object obj = lastRaw;
        if (obj == null) {
            obj = "none";
        }
        Integer num = lastGear;
        return "car=" + str + " permission=" + strPermissionState + " polls=" + i + " speedReads=" + i2 + " lastRaw=" + obj + " gear=" + (num != null ? num : "none");
    }

    public final SpeedPermission speedPermission(Context context2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        if (context2.checkSelfPermission(PERMISSION_SPEED) == 0) {
            return SpeedPermission.GRANTED;
        }
        Integer numFpOpProtection = fpOpProtection(context2);
        return (numFpOpProtection != null && numFpOpProtection.intValue() == GEAR_NEUTRAL) ? SpeedPermission.REQUESTABLE : SpeedPermission.UNAVAILABLE;
    }

    public final String permissionState(Context context2) {
        String str;
        Intrinsics.checkNotNullParameter(context2, "context");
        boolean z = context2.checkSelfPermission(PERMISSION_SPEED) == 0 ? GEAR_NEUTRAL : false;
        Integer numFpOpProtection = fpOpProtection(context2);
        if (numFpOpProtection == null) {
            str = "undefined";
        } else if (numFpOpProtection.intValue() == 0) {
            str = "normal";
        } else if (numFpOpProtection.intValue() == GEAR_NEUTRAL) {
            str = "dangerous";
        } else if (numFpOpProtection.intValue() == GEAR_REVERSE) {
            str = "signature";
        } else {
            str = "level" + numFpOpProtection;
        }
        return (z ? "granted" : "denied") + "/" + str;
    }

    private final Integer fpOpProtection(Context context2) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            AaosWheelSpeed aaosWheelSpeed = this;
            PermissionInfo permissionInfo = context2.getPackageManager().getPermissionInfo(PERMISSION_SPEED, GLOBAL_AREA);
            obj = Result.constructor-impl(Integer.valueOf(Build.VERSION.SDK_INT >= 28 ? permissionInfo.getProtection() : permissionInfo.protectionLevel & 15));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (Integer) obj;
    }

    public final VehicleGear gear$common(int selection) {
        if (selection == GEAR_PARK) {
            return VehicleGear.PARK;
        }
        if (selection == GEAR_REVERSE) {
            return VehicleGear.REVERSE;
        }
        if (selection == GEAR_NEUTRAL) {
            return VehicleGear.NEUTRAL;
        }
        if (selection == GEAR_DRIVE || selection >= GEAR_FIRST) {
            return VehicleGear.DRIVE;
        }
        return null;
    }

    public final Double metersPerSecond$common(float raw) {
        Double dValueOf = Double.valueOf(Math.abs(raw));
        double dDoubleValue = dValueOf.doubleValue();
        if (Math.abs(dDoubleValue) > Double.MAX_VALUE || dDoubleValue > MAX_METERS_PER_SECOND) {
            return null;
        }
        return dValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void poll() {
        Object obj;
        boolean z;
        Object obj2;
        Object objManager = manager();
        if (objManager == null) {
            return;
        }
        int i = reads;
        reads = i + GEAR_NEUTRAL;
        if (i % GEAR_EVERY_READS == 0) {
            try {
                Result.Companion companion = Result.Companion;
                AaosWheelSpeed aaosWheelSpeed = this;
                Method method = readInt;
                Object objInvoke = method != null ? method.invoke(objManager, Integer.valueOf(GEAR_SELECTION), Integer.valueOf(GLOBAL_AREA)) : null;
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                Integer num = (Integer) objInvoke;
                num.intValue();
                obj = Result.constructor-impl(num);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Integer num2 = (Integer) obj;
            lastGear = num2;
            VehicleGear vehicleGearGear$common = num2 != null ? gear$common(num2.intValue()) : null;
            synchronized (this) {
                z = gear != vehicleGearGear$common ? GEAR_NEUTRAL : GLOBAL_AREA;
                gear = vehicleGearGear$common;
            }
            if (z) {
                DiagnosticLog.i(TAG, "gear " + vehicleGearGear$common + " (selection " + num2 + ")");
            }
        }
        if (fpVelPermitted()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                Result.Companion companion3 = Result.Companion;
                AaosWheelSpeed aaosWheelSpeed2 = this;
                Method method2 = readFloat;
                Object objInvoke2 = method2 != null ? method2.invoke(objManager, Integer.valueOf(PERF_VEHICLE_SPEED), Integer.valueOf(GLOBAL_AREA)) : null;
                Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.Float");
                Float f = (Float) objInvoke2;
                f.floatValue();
                obj2 = Result.constructor-impl(f);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj2);
            if (th3 != null) {
                AaosWheelSpeed aaosWheelSpeed3 = INSTANCE;
                failure = aaosWheelSpeed3.describe("read", th3);
                aaosWheelSpeed3.release();
            }
            Float f2 = (Float) (Result.isFailure-impl(obj2) ? null : obj2);
            if (f2 != null) {
                float fFloatValue = f2.floatValue();
                lastRaw = f2;
                Double dMetersPerSecond$common = metersPerSecond$common(fFloatValue);
                if (dMetersPerSecond$common != null) {
                    double dDoubleValue = dMetersPerSecond$common.doubleValue();
                    speedReads += GEAR_NEUTRAL;
                    VehicleSpeedSample vehicleSpeedSample = new VehicleSpeedSample((jElapsedRealtime + SystemClock.elapsedRealtime()) / ((long) GEAR_REVERSE), dDoubleValue);
                    synchronized (this) {
                        ArrayList<VehicleSpeedSample> arrayList = samples;
                        if (arrayList.size() == 40) {
                            arrayList.remove(GLOBAL_AREA);
                        }
                        arrayList.add(vehicleSpeedSample);
                        Unit unit = Unit.INSTANCE;
                    }
                    if (firstSampleLogged) {
                        return;
                    }
                    firstSampleLogged = true;
                    String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue * 3.6d)}, GEAR_NEUTRAL));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    DiagnosticLog.i(TAG, "first car speed " + fFloatValue + " m/s = " + str + " km/h");
                }
            }
        }
    }

    private final boolean fpVelPermitted() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - permissionCheckedMillis >= 5000) {
            permissionCheckedMillis = jElapsedRealtime;
            Context context2 = context;
            boolean z = false;
            if (context2 != null && context2.checkSelfPermission(PERMISSION_SPEED) == 0) {
                z = true;
            }
            speedPermitted = z;
        }
        return speedPermitted;
    }

    private final Object manager() {
        Object obj;
        Object obj2 = manager;
        if (obj2 != null) {
            return obj2;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime < nextAttemptMillis) {
            return null;
        }
        nextAttemptMillis = jElapsedRealtime + 5000;
        Context context2 = context;
        if (context2 == null) {
            return null;
        }
        String str = "Car.createCar";
        try {
            Result.Companion companion = Result.Companion;
            AaosWheelSpeed aaosWheelSpeed = this;
            Class<?> cls = Class.forName(CAR);
            Object objInvoke = cls.getMethod("createCar", Context.class).invoke(null, context2);
            if (objInvoke == null) {
                throw new IllegalStateException("no car service".toString());
            }
            car = objInvoke;
            str = "Car.getCarManager";
            Object objInvoke2 = cls.getMethod("getCarManager", String.class).invoke(objInvoke, PROPERTY_SERVICE);
            if (objInvoke2 == null) {
                throw new IllegalStateException("no property service".toString());
            }
            Class<?> cls2 = Class.forName(PROPERTY_MANAGER);
            Class cls3 = Integer.TYPE;
            readFloat = cls2.getMethod("getFloatProperty", cls3, cls3);
            readInt = cls2.getMethod("getIntProperty", cls3, cls3);
            obj = Result.constructor-impl(objInvoke2);
            if (Result.isSuccess-impl(obj)) {
                manager = obj;
                failure = null;
                DiagnosticLog.i(TAG, "car property service connected");
            }
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                if (!failureLogged) {
                    DiagnosticLog.w(TAG, "car speed unavailable, retrying", th);
                }
                AaosWheelSpeed aaosWheelSpeed2 = INSTANCE;
                failureLogged = true;
                failure = aaosWheelSpeed2.describe(str, th);
                aaosWheelSpeed2.release();
            }
            if (Result.isFailure-impl(obj)) {
                return null;
            }
            return obj;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void release() {
        manager = null;
        Object obj = car;
        car = null;
        if (obj == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            AaosWheelSpeed aaosWheelSpeed = this;
            Result.constructor-impl(obj.getClass().getMethod("disconnect", null).invoke(obj, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final String describe(String step, Throwable error) {
        Throwable targetException;
        InvocationTargetException invocationTargetException = error instanceof InvocationTargetException ? (InvocationTargetException) error : null;
        if (invocationTargetException != null && (targetException = invocationTargetException.getTargetException()) != null) {
            error = targetException;
        }
        String simpleName = error.getClass().getSimpleName();
        String message = error.getMessage();
        if (message == null) {
            message = "";
        }
        return step + ":" + simpleName + ":" + StringsKt.take(message, MAX_FAILURE_CHARS);
    }
}
