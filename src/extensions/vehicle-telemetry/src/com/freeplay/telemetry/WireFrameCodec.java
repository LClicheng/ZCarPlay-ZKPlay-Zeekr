package com.freeplay.telemetry;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * 极氪 CarService（IZeekrSupportService）传感器调用的 Protobuf 编解码工具。
 * 格式与极氪原生 SDK 及性能测试扩展（TrackSensor）保持一致。
 */
public final class WireFrameCodec {
    private static final int FIELD_1_VARINT_TAG = 0x08;
    private static final int FIELD_1_FIXED32_TAG = 0x0D;

    private WireFrameCodec() {
    }

    /** 将传感器 ID 编码为 field 1 varint 请求参数。 */
    public static byte[] fpPackChannelId(int sensorId) {
        ByteArrayOutputStream out = new ByteArrayOutputStream(6);
        out.write(FIELD_1_VARINT_TAG);
        int value = sensorId;
        while (true) {
            int low = value & 0x7F;
            value >>>= 7;
            if (value != 0) {
                out.write(low | 0x80);
            } else {
                out.write(low);
                return out.toByteArray();
            }
        }
    }

    /** 解析 field 1 fixed32（小端 IEEE-754 float）返回值。 */
    public static Float fpUnpackFloat32(byte[] payload) {
        if (payload == null || payload.length != 5 || payload[0] != FIELD_1_FIXED32_TAG) {
            return null;
        }
        float value = ByteBuffer.wrap(payload, 1, 4).order(ByteOrder.LITTLE_ENDIAN).getFloat();
        if (!Float.isFinite(value)) {
            return null;
        }
        return value;
    }

    /** 解析 field 1 varint 整数事件码返回值。 */
    public static Integer fpUnpackVarint(byte[] payload) {
        if (payload == null || payload.length < 2 || payload[0] != FIELD_1_VARINT_TAG) {
            return null;
        }
        long result = 0L;
        int shift = 0;
        for (int i = 1; i < payload.length; i++) {
            int b = payload[i] & 0xFF;
            result |= (long) (b & 0x7F) << shift;
            if ((b & 0x80) == 0) {
                if (i != payload.length - 1) {
                    return null;
                }
                if (result < 0L || result > Integer.MAX_VALUE) {
                    return null;
                }
                return (int) result;
            }
            shift += 7;
            if (shift >= 35) {
                return null;
            }
        }
        return null;
    }
}
