package com.freeplay.telemetry;

import com.shilapi.xcertplay.transport.VehicleGear;

/**
 * 车辆信号 ID 与数值归一化规范。
 * ID 定义与宿主 VehicleSignal、极氪 CarService 及 ECARX ISensor 保持一致。
 */
public final class SignalCatalog {
    /** 车速（m/s），对应 ISensor.SENSOR_TYPE_CAR_SPEED */
    public static final int SENSOR_SPEED = 0x00100100;
    /** 仪表车速备用通道（m/s） */
    public static final int SENSOR_SPEED_IPK = 0x00101A00;
    /** 动力电池电量 SOC（%），宿主 VehicleSignal.BATTERY 标准 ID */
    public static final int SENSOR_BATTERY_SOC = 0x00404000;
    /** 动力电池电量备用通道（%） */
    public static final int SENSOR_BATTERY_EV_LEVEL = 0x00100A00;
    /** 剩余续航里程（km），宿主 VehicleSignal.RANGE 标准 ID */
    public static final int SENSOR_RANGE = 0x00100800;
    /** 纯电剩余续航备用通道（km） */
    public static final int SENSOR_RANGE_EV = 0x00101900;
    /** 总里程（km），宿主 VehicleSignal.ODOMETER 标准 ID */
    public static final int SENSOR_ODOMETER = 0x00100700;
    /** 车外环境温度（°C），宿主 VehicleSignal.OUTSIDE_TEMP 标准 ID */
    public static final int SENSOR_OUTSIDE_TEMP = 0x00100B00;
    /** 车内温度（°C），宿主 VehicleSignal.INSIDE_TEMP 标准 ID */
    public static final int SENSOR_INSIDE_TEMP = 0x00100C00;
    /** 四轮胎压（kPa），对应左前/右前/左后/右后 */
    public static final int SENSOR_TIRE_FL = 0x00500100;
    public static final int SENSOR_TIRE_FR = 0x00500200;
    public static final int SENSOR_TIRE_RL = 0x00500300;
    public static final int SENSOR_TIRE_RR = 0x00500400;
    /** 档位事件传感器 ID */
    public static final int SENSOR_GEAR = 0x00200200;

    // ECARX / 极氪档位事件码
    public static final int ECARX_GEAR_NEUTRAL = 0x00200210;
    public static final int ECARX_GEAR_DRIVE = 0x00200220;
    public static final int ECARX_GEAR_PARK = 0x00200230;
    public static final int ECARX_GEAR_REVERSE = 0x00200240;
    public static final int ECARX_GEAR_FORWARD_MIN = 0x00200201;
    public static final int ECARX_GEAR_FORWARD_MAX = 0x0020020A;

    // AAOS 档位枚举码
    public static final int AAOS_GEAR_NEUTRAL = 1;
    public static final int AAOS_GEAR_REVERSE = 2;
    public static final int AAOS_GEAR_PARK = 4;
    public static final int AAOS_GEAR_DRIVE = 8;
    public static final int AAOS_GEAR_FIRST = 16;

    /** 宿主可接受的最大车速上限（m/s，约 324 km/h） */
    public static final float MAX_SPEED_MPS = 90.0f;

    private SignalCatalog() {
    }

    public static Float fpClampVelocityMps(Float raw) {
        if (raw == null || !Float.isFinite(raw)) {
            return null;
        }
        float v = raw;
        if (v < 0.0f || v > MAX_SPEED_MPS) {
            return null;
        }
        return v;
    }

    public static Float fpClampSocPercent(Float raw) {
        if (raw == null || !Float.isFinite(raw)) {
            return null;
        }
        float v = raw;
        if (v < 0.0f || v > 100.0f) {
            return null;
        }
        return v;
    }

    public static Float fpClampRangeKm(Float raw) {
        if (raw == null || !Float.isFinite(raw)) {
            return null;
        }
        float v = raw;
        if (v < 0.0f || v > 2500.0f) {
            return null;
        }
        return v;
    }

    public static Float fpClampOdometerKm(Float raw) {
        if (raw == null || !Float.isFinite(raw)) {
            return null;
        }
        float v = raw;
        if (v < 0.0f || v > 5_000_000.0f) {
            return null;
        }
        return v;
    }

    public static Float fpClampTempCelsius(Float raw) {
        if (raw == null || !Float.isFinite(raw)) {
            return null;
        }
        float v = raw;
        if (v < -60.0f || v > 100.0f) {
            return null;
        }
        return v;
    }

    /**
     * 胎压统一归一化为 kPa（宿主显示时会除以 100 转为 bar）。
     * 兼容固件直接报 kPa（如 250.0）或报 bar（如 2.5）；过滤 0 等未就绪哨兵值。
     */
    public static Float fpNormTireKpa(Float raw) {
        if (raw == null || !Float.isFinite(raw)) {
            return null;
        }
        float v = raw;
        if (v >= 0.5f && v < 10.0f) {
            v = v * 100.0f;
        }
        if (v < 10.0f || v > 600.0f) {
            return null;
        }
        return v;
    }

    public static VehicleGear fpParseNativeGear(Integer eventCode) {
        if (eventCode == null) {
            return null;
        }
        int code = eventCode;
        if (code == ECARX_GEAR_PARK) {
            return VehicleGear.PARK;
        }
        if (code == ECARX_GEAR_REVERSE) {
            return VehicleGear.REVERSE;
        }
        if (code == ECARX_GEAR_NEUTRAL) {
            return VehicleGear.NEUTRAL;
        }
        if (code == ECARX_GEAR_DRIVE || (code >= ECARX_GEAR_FORWARD_MIN && code <= ECARX_GEAR_FORWARD_MAX)) {
            return VehicleGear.DRIVE;
        }
        return null;
    }

    public static VehicleGear fpParseAaosGear(Integer selection) {
        if (selection == null) {
            return null;
        }
        int code = selection;
        if (code == AAOS_GEAR_PARK) {
            return VehicleGear.PARK;
        }
        if (code == AAOS_GEAR_REVERSE) {
            return VehicleGear.REVERSE;
        }
        if (code == AAOS_GEAR_NEUTRAL) {
            return VehicleGear.NEUTRAL;
        }
        if (code == AAOS_GEAR_DRIVE || code >= AAOS_GEAR_FIRST) {
            return VehicleGear.DRIVE;
        }
        return null;
    }

    /** 极氪 8295 CarSensorManager 0x11400400 实车挡位枚举：0=P、1=R、2=N、3=D。 */
    public static VehicleGear fpParseZeekrSensorGear(Integer code) {
        if (code == null) {
            return null;
        }
        switch (code) {
            case 0:
                return VehicleGear.PARK;
            case 1:
                return VehicleGear.REVERSE;
            case 2:
                return VehicleGear.NEUTRAL;
            case 3:
                return VehicleGear.DRIVE;
            default:
                return null;
        }
    }
}
