package com.shilapi.xcertplay;

import android.content.Context;
import android.os.SystemClock;
import com.shilapi.xcertplay.transport.Iap2LocationProvider;
import com.shilapi.xcertplay.transport.LocationReportingSnapshot;
import com.shilapi.xcertplay.transport.VehicleGear;
import com.shilapi.xcertplay.transport.VehicleSpeedReading;
import com.shilapi.xcertplay.transport.VehicleSpeedSample;
import com.shilapi.xcertplay.transport.VehicleSpeedSource;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EcarxWheelSpeed.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0003\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001NB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u00105\u001a\u00020(J\u000e\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u00020\u001bJ\b\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u000209H\u0016J\n\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u000f\u0010=\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0002\u0010>J\b\u0010?\u001a\u00020\nH\u0016J\b\u0010@\u001a\u00020\u0005H\u0016J\u0017\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010A\u001a\u00020\nH\u0000¢\u0006\u0002\bBJ\u0019\u0010C\u001a\u0004\u0018\u00010\u00132\u0006\u0010D\u001a\u000201H\u0000¢\u0006\u0004\bE\u0010FJ\b\u0010G\u001a\u000209H\u0002J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0010\u0010H\u001a\u00020\u00052\u0006\u0010I\u001a\u00020JH\u0002J\"\u0010K\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020\u00052\u0006\u0010M\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\"0!j\b\u0012\u0004\u0012\u00020\"`#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0004\n\u0002\u00102R\u0012\u00103\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u00104¨\u0006O"}, d2 = {"Lcom/shilapi/xcertplay/EcarxWheelSpeed;", "Lcom/shilapi/xcertplay/transport/VehicleSpeedSource;", "<init>", "()V", "TAG", "", "CAR", "ICAR", "SENSOR", "SENSOR_TYPE_CAR_SPEED", "", "SENSOR_TYPE_GEAR", "GEAR_PARK", "GEAR_REVERSE", "GEAR_NEUTRAL", "GEAR_DRIVE", "GEAR_FORWARD", "Lkotlin/ranges/IntRange;", "MAX_METERS_PER_SECOND", "", "READ_MILLIS", "", "GEAR_EVERY_READS", "MAX_SAMPLES", "MAX_FAILURE_CHARS", "MAX_REPORT_CHARS", "context", "Landroid/content/Context;", "sensor", "", "executor", "Ljava/util/concurrent/ScheduledExecutorService;", "samples", "Ljava/util/ArrayList;", "Lcom/shilapi/xcertplay/transport/VehicleSpeedSample;", "Lkotlin/collections/ArrayList;", "gear", "Lcom/shilapi/xcertplay/transport/VehicleGear;", "reads", "firstSampleLogged", "", "failureLogged", "failure", "step", "supportUnverified", "hidden", "movementSeen", "speedReads", "lastRaw", "", "Ljava/lang/Float;", "lastGearEvent", "Ljava/lang/Integer;", "present", "attach", "appContext", "start", "", "stop", "drain", "Lcom/shilapi/xcertplay/transport/VehicleSpeedReading;", "latest", "()Ljava/lang/Double;", "pendingSampleCount", "status", "event", "gear$common", "metersPerSecond", "raw", "metersPerSecond$common", "(F)Ljava/lang/Double;", "poll", "describe", "error", "", "call", "method", "type", "NoPosition", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EcarxWheelSpeed implements VehicleSpeedSource {
    private static final String CAR = "com.ecarx.xui.adaptapi.car.Car";
    private static final int GEAR_DRIVE = 2097696;
    private static final int GEAR_EVERY_READS = 10;
    private static final int GEAR_NEUTRAL = 2097680;
    private static final int GEAR_PARK = 2097712;
    private static final int GEAR_REVERSE = 2097728;
    private static final String ICAR = "com.ecarx.xui.adaptapi.car.ICar";
    private static final int MAX_FAILURE_CHARS = 120;
    private static final double MAX_METERS_PER_SECOND = 90.0d;
    private static final int MAX_REPORT_CHARS = 700;
    private static final int MAX_SAMPLES = 40;
    private static final long READ_MILLIS = 100;
    private static final String SENSOR = "com.ecarx.xui.adaptapi.car.sensor.ISensor";
    private static final int SENSOR_TYPE_CAR_SPEED = 1048832;
    private static final int SENSOR_TYPE_GEAR = 2097664;
    private static final String TAG = "DiPlay-EcarxSpeed";
    private static Context context;
    private static ScheduledExecutorService executor;
    private static volatile String failure;
    private static boolean failureLogged;
    private static boolean firstSampleLogged;
    private static VehicleGear gear;
    private static boolean hidden;
    private static volatile Integer lastGearEvent;
    private static volatile Float lastRaw;
    private static boolean movementSeen;
    private static int reads;
    private static Object sensor;
    private static volatile int speedReads;
    private static boolean supportUnverified;
    public static final EcarxWheelSpeed INSTANCE = new EcarxWheelSpeed();
    private static final IntRange GEAR_FORWARD = new IntRange(2097665, 2097674);
    private static final ArrayList<VehicleSpeedSample> samples = new ArrayList<>();
    private static String step = "";

    private EcarxWheelSpeed() {
    }

    /* JADX INFO: compiled from: EcarxWheelSpeed.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/EcarxWheelSpeed$NoPosition;", "Lcom/shilapi/xcertplay/transport/Iap2LocationProvider;", "<init>", "()V", "start", "", "stop", "", "latestNmea", "", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NoPosition implements Iap2LocationProvider {
        public static final NoPosition INSTANCE = new NoPosition();

        public String latestNmea() {
            return null;
        }

        public boolean start() {
            return false;
        }

        public void stop() {
        }

        private NoPosition() {
        }

        public void close() {
            super.close();
        }

        public String diagnostics() {
            return super.diagnostics();
        }

        public Long getNewFixPollMillis() {
            return super.getNewFixPollMillis();
        }

        public boolean hasNewFix() {
            return super.hasNewFix();
        }

        public void onReportSent(String str) {
            super.onReportSent(str);
        }

        public void onRequested(Set<Integer> set) {
            super.onRequested(set);
        }

        public void onVehicleSpeed(double d) {
            super.onVehicleSpeed(d);
        }

        public LocationReportingSnapshot reportingSnapshot() {
            return super.reportingSnapshot();
        }
    }

    public final boolean present() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            EcarxWheelSpeed ecarxWheelSpeed = this;
            Class.forName(CAR);
            obj = Result.constructor-impl(Class.forName(SENSOR));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Result.isSuccess-impl(obj);
    }

    public final EcarxWheelSpeed attach(Context appContext) {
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
        reads = 0;
        firstSampleLogged = false;
        failure = null;
        hidden = false;
        movementSeen = false;
        speedReads = 0;
        lastRaw = null;
        lastGearEvent = null;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.shilapi.xcertplay.EcarxWheelSpeed$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return EcarxWheelSpeed.start$lambda$3(runnable);
            }
        });
        final EcarxWheelSpeed ecarxWheelSpeed = INSTANCE;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new Runnable() { // from class: com.shilapi.xcertplay.EcarxWheelSpeed$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.poll();
            }
        }, 0L, READ_MILLIS, TimeUnit.MILLISECONDS);
        executor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        DiagnosticLog.i(TAG, "wheel speed started");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread start$lambda$3(Runnable runnable) {
        Thread thread = new Thread(runnable, "diplay-ecarx-speed");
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
        scheduledExecutorService.shutdown();
        DiagnosticLog.i(TAG, "wheel speed stopped");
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
        if (executor == null || (supportUnverified && !movementSeen)) {
            return null;
        }
        return dMetersPerSecond$common;
    }

    public synchronized int pendingSampleCount() {
        return samples.size();
    }

    public String status() {
        String str = failure;
        if (str == null) {
            str = sensor != null ? "ready" : "none";
        }
        int i = reads;
        int i2 = speedReads;
        Object obj = lastRaw;
        if (obj == null) {
            obj = "none";
        }
        Integer num = lastGearEvent;
        return "sensor=" + str + " polls=" + i + " speedReads=" + i2 + " lastRaw=" + obj + " gearEvent=" + (num != null ? num : "none");
    }

    public final VehicleGear gear$common(int event) {
        if (event == GEAR_PARK) {
            return VehicleGear.PARK;
        }
        if (event == GEAR_REVERSE) {
            return VehicleGear.REVERSE;
        }
        if (event == GEAR_NEUTRAL) {
            return VehicleGear.NEUTRAL;
        }
        if (event != GEAR_DRIVE) {
            IntRange intRange = GEAR_FORWARD;
            int first = intRange.getFirst();
            if (event > intRange.getLast() || first > event) {
                return null;
            }
        }
        return VehicleGear.DRIVE;
    }

    public final Double metersPerSecond$common(float raw) {
        Double dValueOf = Double.valueOf(raw);
        double dDoubleValue = dValueOf.doubleValue();
        if (Math.abs(dDoubleValue) > Double.MAX_VALUE || 0.0d > dDoubleValue || dDoubleValue > MAX_METERS_PER_SECOND) {
            return null;
        }
        return dValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void poll() {
        Object obj;
        boolean z;
        Object obj2;
        Double dMetersPerSecond$common;
        Object objSensor = sensor();
        if (objSensor == null) {
            return;
        }
        int i = reads;
        reads = i + 1;
        if (i % GEAR_EVERY_READS == 0) {
            try {
                Result.Companion companion = Result.Companion;
                EcarxWheelSpeed ecarxWheelSpeed = this;
                Object objCall = call(objSensor, "getSensorEvent", SENSOR_TYPE_GEAR);
                Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Int");
                Integer num = (Integer) objCall;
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
            lastGearEvent = num2;
            VehicleGear vehicleGearGear$common = num2 != null ? gear$common(num2.intValue()) : null;
            synchronized (this) {
                z = gear != vehicleGearGear$common;
                gear = vehicleGearGear$common;
            }
            if (z) {
                DiagnosticLog.i(TAG, "gear " + vehicleGearGear$common + " (event " + num2 + ")");
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            Result.Companion companion3 = Result.Companion;
            EcarxWheelSpeed ecarxWheelSpeed2 = this;
            Object objCall2 = call(objSensor, "getSensorLatestValue", SENSOR_TYPE_CAR_SPEED);
            Intrinsics.checkNotNull(objCall2, "null cannot be cast to non-null type kotlin.Float");
            Float f = (Float) objCall2;
            f.floatValue();
            obj2 = Result.constructor-impl(f);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj2);
        if (th3 != null) {
            failure = INSTANCE.describe(th3);
        }
        Float f2 = (Float) (Result.isFailure-impl(obj2) ? null : obj2);
        if (f2 != null) {
            float fFloatValue = f2.floatValue();
            lastRaw = f2;
            if (fFloatValue > 0.0f) {
                movementSeen = true;
            }
            if ((!supportUnverified || movementSeen) && (dMetersPerSecond$common = metersPerSecond$common(fFloatValue)) != null) {
                double dDoubleValue = dMetersPerSecond$common.doubleValue();
                speedReads++;
                VehicleSpeedSample vehicleSpeedSample = new VehicleSpeedSample((jElapsedRealtime + SystemClock.elapsedRealtime()) / ((long) 2), dDoubleValue);
                synchronized (this) {
                    ArrayList<VehicleSpeedSample> arrayList = samples;
                    if (arrayList.size() == 40) {
                        arrayList.remove(0);
                    }
                    arrayList.add(vehicleSpeedSample);
                    Unit unit = Unit.INSTANCE;
                }
                if (firstSampleLogged) {
                    return;
                }
                firstSampleLogged = true;
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue * 3.6d)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                DiagnosticLog.i(TAG, "first wheel speed raw " + fFloatValue + " = " + str + " km/h");
            }
        }
    }

    private final Object sensor() {
        Object obj;
        Throwable targetException;
        Object obj2 = sensor;
        if (obj2 != null) {
            return obj2;
        }
        if (hidden) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            EcarxWheelSpeed ecarxWheelSpeed = this;
            Context context2 = context;
            if (context2 == null) {
                return null;
            }
            step = "Car.create";
            Object objInvoke = Class.forName(CAR).getMethod("create", Context.class).invoke(null, context2);
            step = "ICar.getSensorManager";
            Object objInvoke2 = Class.forName(ICAR).getMethod("getSensorManager", null).invoke(objInvoke, null);
            Intrinsics.checkNotNull(objInvoke2);
            step = "ISensor.isSensorSupported";
            try {
                Object objCall = call(objInvoke2, "isSensorSupported", SENSOR_TYPE_CAR_SPEED);
                String string = objCall != null ? objCall.toString() : null;
                if (string == null || Intrinsics.areEqual(string, "notavailable") || Intrinsics.areEqual(string, "error")) {
                    throw new IllegalStateException(("speed sensor " + string).toString());
                }
                DiagnosticLog.i(TAG, "ECARX speed sensor " + string);
                obj = Result.constructor-impl(objInvoke2);
            } catch (NoSuchMethodException unused) {
                supportUnverified = true;
                DiagnosticLog.i(TAG, "ECARX firmware has no isSensorSupported; using the speed once it reads above 0");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isSuccess-impl(obj)) {
            sensor = obj;
            failure = null;
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            if (!failureLogged) {
                DiagnosticLog.w(TAG, "ECARX sensors unavailable, retrying", th2);
            }
            EcarxWheelSpeed ecarxWheelSpeed2 = INSTANCE;
            failureLogged = true;
            failure = ecarxWheelSpeed2.describe(th2);
            InvocationTargetException invocationTargetException = th2 instanceof InvocationTargetException ? (InvocationTargetException) th2 : null;
            if (invocationTargetException != null && (targetException = invocationTargetException.getTargetException()) != null) {
                th2 = targetException;
            }
            hidden = th2 instanceof NoSuchMethodException;
        }
        if (Result.isFailure-impl(obj)) {
            return null;
        }
        return obj;
    }

    private final String describe(Throwable error) {
        String str;
        Throwable targetException;
        InvocationTargetException invocationTargetException = error instanceof InvocationTargetException ? (InvocationTargetException) error : null;
        if (invocationTargetException != null && (targetException = invocationTargetException.getTargetException()) != null) {
            error = targetException;
        }
        if (error instanceof NoSuchMethodException) {
            str = " has=" + CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{CAR, ICAR, SENSOR}), ";", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.shilapi.xcertplay.EcarxWheelSpeed$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return EcarxWheelSpeed.describe$lambda$24((String) obj);
                }
            }, 30, (Object) null);
        } else {
            str = "";
        }
        String str2 = step;
        String simpleName = error.getClass().getSimpleName();
        String message = error.getMessage();
        return StringsKt.take(str2 + ":" + simpleName + ":" + StringsKt.take(message != null ? message : "", MAX_FAILURE_CHARS) + str, MAX_REPORT_CHARS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence describe$lambda$24(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "name");
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(str, '.', (String) null, 2, (Object) null);
        try {
            Result.Companion companion = Result.Companion;
            Method[] methods = Class.forName(str).getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            ArrayList arrayList = new ArrayList();
            for (Method method : methods) {
                if (Intrinsics.areEqual(method.getDeclaringClass().getName(), str)) {
                    arrayList.add(method);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, GEAR_EVERY_READS));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((Method) it.next()).getName());
            }
            obj = Result.constructor-impl(CollectionsKt.joinToString$default(CollectionsKt.sorted(CollectionsKt.distinct(arrayList3)), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = "missing";
        }
        return strSubstringAfterLast$default + ":" + obj;
    }

    private final Object call(Object sensor2, String method, int type) {
        return Class.forName(SENSOR).getMethod(method, Integer.TYPE).invoke(sensor2, Integer.valueOf(type));
    }
}
