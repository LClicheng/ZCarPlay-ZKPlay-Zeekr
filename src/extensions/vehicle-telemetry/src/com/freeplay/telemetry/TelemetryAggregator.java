package com.freeplay.telemetry;

import android.content.Context;
import android.os.SystemClock;
import com.shilapi.xcertplay.transport.VehicleGear;
import com.zcplay.plugin.sdk.VehicleReadingSnapshot;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.LongSupplier;

/**
 * 多通道只读车况聚合读取器。
 * 优先级：极氪 CarService Binder -> ECARX AdaptAPI -> 极氪 8295 CarSensorManager -> AAOS CarPropertyManager。
 * 当极氪原生通道（含 8295 CarSensorManager）就绪时，不混用可能为静态假桩的 AAOS CarProperty 数据；各字段按独立时间戳保鲜。
 */
public final class TelemetryAggregator {
    public static final long FIELD_STALE_MS = 15_000L;

    private final List<SignalChannel> backends;
    private final LongSupplier clockMs;

    private final Object stateLock = new Object();
    private Float batteryPercent;
    private long batteryAtMs;
    private boolean batteryFromAaos;
    private Float rangeKm;
    private long rangeAtMs;
    private boolean rangeFromAaos;
    private Float odometerKm;
    private long odometerAtMs;
    private boolean odometerFromAaos;
    private Float outsideCelsius;
    private long outsideAtMs;
    private boolean outsideFromAaos;
    private Float insideCelsius;
    private long insideAtMs;
    private boolean insideFromAaos;
    private final Float[] tirePressureKpa = new Float[4];
    private final long[] tireAtMs = new long[4];
    private final boolean[] tireFromAaos = new boolean[4];
    private long latestAnyUpdateMs;

    private volatile String activeSpeedBackend = "none";
    private volatile String activeTelemetryBackend = "none";

    public TelemetryAggregator(List<SignalChannel> backends, LongSupplier clockMs) {
        List<SignalChannel> clean = new ArrayList<>();
        if (backends != null) {
            for (SignalChannel b : backends) {
                if (b != null) {
                    clean.add(b);
                }
            }
        }
        this.backends = Collections.unmodifiableList(clean);
        this.clockMs = clockMs != null ? clockMs : SystemClock::elapsedRealtime;
    }

    public static TelemetryAggregator fpCreatePipeline(LongSupplier clockMs) {
        return new TelemetryAggregator(
                Arrays.asList(
                        new BinderSignalChannel(),
                        new AdaptApiSignalChannel(),
                        new CarSensorSignalChannel(),
                        new CarPropertySignalChannel()
                ),
                clockMs
        );
    }

    public boolean fpDetectAnyChannel(Context context) {
        for (SignalChannel backend : backends) {
            if (backend.fpProbeAvailable(context)) {
                return true;
            }
        }
        return false;
    }

    public void fpActivateChannels(Context context) {
        for (SignalChannel backend : backends) {
            try {
                if (backend.fpProbeAvailable(context)) {
                    backend.start(context);
                }
            } catch (Throwable ignored) {
            }
        }
    }

    public void fpDeactivateChannels() {
        for (SignalChannel backend : backends) {
            try {
                backend.stop();
            } catch (Throwable ignored) {
            }
        }
        synchronized (stateLock) {
            fpResetAllCacheLocked();
        }
        activeSpeedBackend = "none";
        activeTelemetryBackend = "none";
    }

    /** 轮询读取一次车速（m/s），按后端优先级取首个有效值。 */
    public Float fpSampleVelocityMps() {
        boolean preferNative = fpHasNativeChannelReady();
        for (SignalChannel backend : backends) {
            if (preferNative && fpIsFallbackChannel(backend)) {
                continue;
            }
            if (!backend.isReady()) {
                continue;
            }
            Float primary = SignalCatalog.fpClampVelocityMps(backend.fpQueryFloat(SignalCatalog.SENSOR_SPEED));
            if (primary != null) {
                activeSpeedBackend = backend.name();
                return primary;
            }
            if (!fpIsFallbackChannel(backend)) {
                Float ipk = SignalCatalog.fpClampVelocityMps(backend.fpQueryFloat(SignalCatalog.SENSOR_SPEED_IPK));
                if (ipk != null) {
                    activeSpeedBackend = backend.name();
                    return ipk;
                }
            }
        }
        return null;
    }

    /** 轮询读取一次档位。 */
    public VehicleGear fpQueryGear() {
        boolean preferNative = fpHasNativeChannelReady();
        for (SignalChannel backend : backends) {
            if (preferNative && fpIsFallbackChannel(backend)) {
                continue;
            }
            if (!backend.isReady()) {
                continue;
            }
            VehicleGear gear = backend.fpQueryGear();
            if (gear != null) {
                return gear;
            }
        }
        return null;
    }

    /** 轮询读取完整车况快照，并按单字段 15 秒有效期合并缓存。 */
    public VehicleReadingSnapshot fpCaptureTelemetry() {
        long now = clockMs.getAsLong();
        boolean preferNative = fpHasNativeChannelReady();

        ReadOutcome freshBattery = fpQueryNormalized(preferNative, SignalCatalog.SENSOR_BATTERY_SOC,
                SignalCatalog.SENSOR_BATTERY_EV_LEVEL, SignalCatalog::fpClampSocPercent);
        ReadOutcome freshRange = fpQueryNormalized(preferNative, SignalCatalog.SENSOR_RANGE,
                SignalCatalog.SENSOR_RANGE_EV, SignalCatalog::fpClampRangeKm);
        ReadOutcome freshOdo = fpQueryNormalized(preferNative, SignalCatalog.SENSOR_ODOMETER,
                0, SignalCatalog::fpClampOdometerKm);
        ReadOutcome freshOutside = fpQueryNormalized(preferNative, SignalCatalog.SENSOR_OUTSIDE_TEMP,
                0, SignalCatalog::fpClampTempCelsius);
        ReadOutcome freshInside = fpQueryNormalized(preferNative, SignalCatalog.SENSOR_INSIDE_TEMP,
                0, SignalCatalog::fpClampTempCelsius);

        ReadOutcome freshFl = fpQueryNormalized(preferNative, SignalCatalog.SENSOR_TIRE_FL,
                0, SignalCatalog::fpNormTireKpa);
        ReadOutcome freshFr = fpQueryNormalized(preferNative, SignalCatalog.SENSOR_TIRE_FR,
                0, SignalCatalog::fpNormTireKpa);
        ReadOutcome freshRl = fpQueryNormalized(preferNative, SignalCatalog.SENSOR_TIRE_RL,
                0, SignalCatalog::fpNormTireKpa);
        ReadOutcome freshRr = fpQueryNormalized(preferNative, SignalCatalog.SENSOR_TIRE_RR,
                0, SignalCatalog::fpNormTireKpa);

        synchronized (stateLock) {
            if (preferNative) {
                fpPurgeAaosCacheLocked();
            }
            boolean anyUpdated = false;
            if (freshBattery != null) {
                batteryPercent = freshBattery.value;
                batteryAtMs = now;
                batteryFromAaos = freshBattery.fromAaos;
                anyUpdated = true;
            }
            if (freshRange != null) {
                rangeKm = freshRange.value;
                rangeAtMs = now;
                rangeFromAaos = freshRange.fromAaos;
                anyUpdated = true;
            }
            if (freshOdo != null) {
                odometerKm = freshOdo.value;
                odometerAtMs = now;
                odometerFromAaos = freshOdo.fromAaos;
                anyUpdated = true;
            }
            if (freshOutside != null) {
                outsideCelsius = freshOutside.value;
                outsideAtMs = now;
                outsideFromAaos = freshOutside.fromAaos;
                anyUpdated = true;
            }
            if (freshInside != null) {
                insideCelsius = freshInside.value;
                insideAtMs = now;
                insideFromAaos = freshInside.fromAaos;
                anyUpdated = true;
            }
            ReadOutcome[] tires = new ReadOutcome[]{freshFl, freshFr, freshRl, freshRr};
            for (int i = 0; i < 4; i++) {
                if (tires[i] != null) {
                    tirePressureKpa[i] = tires[i].value;
                    tireAtMs[i] = now;
                    tireFromAaos[i] = tires[i].fromAaos;
                    anyUpdated = true;
                }
            }
            if (anyUpdated) {
                latestAnyUpdateMs = now;
            }
            return fpComposeSnapshotLocked(now);
        }
    }

    /** 返回当前缓存的最新车况快照（自动过滤超期字段）。 */
    public VehicleReadingSnapshot fpCachedTelemetry() {
        long now = clockMs.getAsLong();
        synchronized (stateLock) {
            return fpComposeSnapshotLocked(now);
        }
    }

    public String fpFormatSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("speedBackend=").append(activeSpeedBackend);
        sb.append(" telemetryBackend=").append(activeTelemetryBackend);
        for (SignalChannel backend : backends) {
            sb.append(' ').append(backend.name()).append('=').append(backend.fpChannelState());
        }
        return sb.toString();
    }

    private static final class ReadOutcome {
        final float value;
        final boolean fromAaos;

        ReadOutcome(float value, boolean fromAaos) {
            this.value = value;
            this.fromAaos = fromAaos;
        }
    }

    private interface FloatNormalizer {
        Float normalize(Float raw);
    }

    private ReadOutcome fpQueryNormalized(
            boolean preferNative,
            int primarySensorId,
            int fallbackSensorId,
            FloatNormalizer normalizer) {
        for (SignalChannel backend : backends) {
            boolean aaos = fpIsFallbackChannel(backend);
            if (preferNative && aaos) {
                continue;
            }
            if (!backend.isReady()) {
                continue;
            }
            Float primary = normalizer.normalize(backend.fpQueryFloat(primarySensorId));
            if (primary != null) {
                activeTelemetryBackend = backend.name();
                return new ReadOutcome(primary, aaos);
            }
            if (fallbackSensorId != 0 && !aaos) {
                Float fallback = normalizer.normalize(backend.fpQueryFloat(fallbackSensorId));
                if (fallback != null) {
                    activeTelemetryBackend = backend.name();
                    return new ReadOutcome(fallback, false);
                }
            }
        }
        return null;
    }

    /** 停止全部后端后清空所有缓存字段，防止重启后残留上次会话的旧数据。 */
    private void fpResetAllCacheLocked() {
        batteryPercent = null;
        batteryAtMs = 0L;
        batteryFromAaos = false;
        rangeKm = null;
        rangeAtMs = 0L;
        rangeFromAaos = false;
        odometerKm = null;
        odometerAtMs = 0L;
        odometerFromAaos = false;
        outsideCelsius = null;
        outsideAtMs = 0L;
        outsideFromAaos = false;
        insideCelsius = null;
        insideAtMs = 0L;
        insideFromAaos = false;
        for (int i = 0; i < 4; i++) {
            tirePressureKpa[i] = null;
            tireAtMs[i] = 0L;
            tireFromAaos[i] = false;
        }
        latestAnyUpdateMs = 0L;
    }

    /** 原生通道（极氪 Binder / ECARX）就绪后清除历史上来自 AAOS 兜底的缓存，避免假桩混入。 */
    private void fpPurgeAaosCacheLocked() {
        if (batteryFromAaos) {
            batteryPercent = null;
            batteryAtMs = 0L;
            batteryFromAaos = false;
        }
        if (rangeFromAaos) {
            rangeKm = null;
            rangeAtMs = 0L;
            rangeFromAaos = false;
        }
        if (odometerFromAaos) {
            odometerKm = null;
            odometerAtMs = 0L;
            odometerFromAaos = false;
        }
        if (outsideFromAaos) {
            outsideCelsius = null;
            outsideAtMs = 0L;
            outsideFromAaos = false;
        }
        if (insideFromAaos) {
            insideCelsius = null;
            insideAtMs = 0L;
            insideFromAaos = false;
        }
        for (int i = 0; i < 4; i++) {
            if (tireFromAaos[i]) {
                tirePressureKpa[i] = null;
                tireAtMs[i] = 0L;
                tireFromAaos[i] = false;
            }
        }
    }

    private boolean fpHasNativeChannelReady() {
        for (SignalChannel backend : backends) {
            if (!fpIsFallbackChannel(backend) && backend.isReady()) {
                return true;
            }
        }
        return false;
    }

    private boolean fpIsFallbackChannel(SignalChannel backend) {
        return "aaos_property".equals(backend.name());
    }

    private VehicleReadingSnapshot fpComposeSnapshotLocked(long now) {
        Float bat = fpTakeFreshMetric(batteryPercent, batteryAtMs, now);
        Float rng = fpTakeFreshMetric(rangeKm, rangeAtMs, now);
        Float odo = fpTakeFreshMetric(odometerKm, odometerAtMs, now);
        Float out = fpTakeFreshMetric(outsideCelsius, outsideAtMs, now);
        Float in = fpTakeFreshMetric(insideCelsius, insideAtMs, now);
        List<Float> tires = Collections.unmodifiableList(Arrays.asList(
                fpTakeFreshMetric(tirePressureKpa[0], tireAtMs[0], now),
                fpTakeFreshMetric(tirePressureKpa[1], tireAtMs[1], now),
                fpTakeFreshMetric(tirePressureKpa[2], tireAtMs[2], now),
                fpTakeFreshMetric(tirePressureKpa[3], tireAtMs[3], now)
        ));
        boolean hasAny = bat != null || rng != null || odo != null || out != null || in != null
                || tires.get(0) != null || tires.get(1) != null || tires.get(2) != null || tires.get(3) != null;
        long elapsed = hasAny ? latestAnyUpdateMs : 0L;
        return new VehicleReadingSnapshot(bat, rng, odo, out, in, tires, elapsed);
    }

    private Float fpTakeFreshMetric(Float value, long updatedAtMs, long now) {
        if (value == null || updatedAtMs <= 0L) {
            return null;
        }
        long age = now - updatedAtMs;
        if (age < 0L || age > FIELD_STALE_MS) {
            return null;
        }
        return value;
    }
}
