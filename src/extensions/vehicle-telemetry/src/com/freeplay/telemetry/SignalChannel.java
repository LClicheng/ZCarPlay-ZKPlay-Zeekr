package com.freeplay.telemetry;

import android.content.Context;
import com.shilapi.xcertplay.transport.VehicleGear;

/**
 * 车机只读信号后端抽象。
 * 统一封装极氪 CarService Binder、ECARX AdaptAPI 反射、AAOS CarPropertyManager 反射三路实现。
 */
public interface SignalChannel {
    /** 后端简称（用于状态诊断输出）。 */
    String name();

    /** 判断当前车机环境是否具备该后端入口。 */
    boolean fpProbeAvailable(Context context);

    /** 启动并建立只读连接（幂等）。 */
    void start(Context context);

    /** 停止并释放连接资源（幂等）。 */
    void stop();

    /** 当前是否已就绪可读。 */
    boolean isReady();

    /** 读取指定标准传感器 ID 的浮点值（失败或不支持返回 null）。 */
    Float fpQueryFloat(int sensorId);

    /** 读取当前档位（失败或未知返回 null）。 */
    VehicleGear fpQueryGear();

    /** 返回精简状态摘要。 */
    String fpChannelState();
}
