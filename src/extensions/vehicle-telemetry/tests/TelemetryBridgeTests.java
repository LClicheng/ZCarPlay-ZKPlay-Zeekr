package com.freeplay.telemetry;

import android.content.Context;
import com.shilapi.xcertplay.transport.VehicleGear;
import com.shilapi.xcertplay.transport.VehicleSpeedReading;
import com.shilapi.xcertplay.transport.VehicleSpeedSample;
import com.shilapi.xcertplay.transport.VehicleSpeedSource;
import com.zcplay.plugin.sdk.PluginMeta;
import com.zcplay.plugin.sdk.PluginSettingsAnchor;
import com.zcplay.plugin.sdk.PluginSettingsItem;
import com.zcplay.plugin.sdk.VehicleReadingSnapshot;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/**
 * 自研车况与轮速插件 JVM 单元测试（不依赖真机，覆盖协议编解码、归一化、多后端降级、生命周期与轮速缓冲）。
 */
public final class TelemetryBridgeTests {
    private static int passed = 0;

    private static final class FakeBackend implements SignalChannel {
        private final String name;
        boolean present = true;
        boolean ready = true;
        int startCount = 0;
        int stopCount = 0;
        final Map<Integer, Float> floats = new HashMap<>();
        VehicleGear gear = null;

        FakeBackend(String name) {
            this.name = name;
        }

        @Override
        public String name() {
            return name;
        }

        @Override
        public boolean fpProbeAvailable(Context context) {
            return present;
        }

        @Override
        public void start(Context context) {
            startCount++;
        }

        @Override
        public void stop() {
            stopCount++;
        }

        @Override
        public boolean isReady() {
            return ready;
        }

        @Override
        public Float fpQueryFloat(int sensorId) {
            return floats.get(sensorId);
        }

        @Override
        public VehicleGear fpQueryGear() {
            return gear;
        }

        @Override
        public String fpChannelState() {
            return ready ? "已连接" : "未就绪";
        }
    }

    public static void main(String[] args) throws Exception {
        testProtobufCodec();
        testSignalNormalizationAndGears();
        testZeekr8295CarSensorChannelLogic();
        testCompositePriorityAndStaleness();
        testAaosFallbackOnlyWhenNativeNotReady();
        testNativeReadyClearsStaleAaosCache();
        testControllerRefCountAndObservers();
        testWheelSpeedSourceSamplingAndDrain();
        testNullSafetyAndLifecycleCleanup();
        testPluginMetaAndSettingsContract();
        testMultiLeaseNonNullContextSingleActivate();
        System.out.println("全部 JVM 单元测试通过：共 " + passed + " 项断言");
    }

    private static void testProtobufCodec() {
        // 0x100100 = 1048832 -> varint [0x80, 0x82, 0x40]
        byte[] encoded = WireFrameCodec.fpPackChannelId(SignalCatalog.SENSOR_SPEED);
        assertEq(encoded.length, 4, "传感器 ID 编码长度");
        assertEq(encoded[0], (byte) 0x08, "field 1 varint tag");
        assertEq(WireFrameCodec.fpUnpackVarint(encoded), Integer.valueOf(SignalCatalog.SENSOR_SPEED), "varint 往返解码");

        // fixed32 float payload: 0x0D + 4 bytes LE
        ByteBuffer buf = ByteBuffer.allocate(5).order(ByteOrder.LITTLE_ENDIAN);
        buf.put((byte) 0x0D).putFloat(23.5f);
        assertEq(WireFrameCodec.fpUnpackFloat32(buf.array()), Float.valueOf(23.5f), "float 正常解码");

        // NaN 与截断保护
        ByteBuffer nanBuf = ByteBuffer.allocate(5).order(ByteOrder.LITTLE_ENDIAN);
        nanBuf.put((byte) 0x0D).putFloat(Float.NaN);
        assertNull(WireFrameCodec.fpUnpackFloat32(nanBuf.array()), "NaN 应拒绝");
        assertNull(WireFrameCodec.fpUnpackFloat32(new byte[]{0x0D, 1, 2}), "截断 float 应拒绝");
        assertNull(WireFrameCodec.fpUnpackVarint(new byte[]{0x08, (byte) 0x80}), "未结束 varint 应拒绝");
        assertNull(WireFrameCodec.fpUnpackVarint(new byte[]{0x08, 0x01, 0x02}), "带尾随字节 varint 应拒绝");
    }

    private static void testSignalNormalizationAndGears() {
        assertEq(SignalCatalog.fpClampVelocityMps(0.0f), Float.valueOf(0.0f), "零车速合法");
        assertEq(SignalCatalog.fpClampVelocityMps(33.3f), Float.valueOf(33.3f), "常规车速合法");
        assertNull(SignalCatalog.fpClampVelocityMps(-0.1f), "负车速应过滤");
        assertNull(SignalCatalog.fpClampVelocityMps(95.0f), "超上限车速应过滤");
        assertNull(SignalCatalog.fpClampVelocityMps(Float.NaN), "NaN 车速应过滤");

        assertEq(SignalCatalog.fpClampSocPercent(82.5f), Float.valueOf(82.5f), "电量合法");
        assertNull(SignalCatalog.fpClampSocPercent(105.0f), "电量超 100 应过滤");

        // 胎压同时支持 kPa 与 bar 自动归一，过滤 0 哨兵
        assertEq(SignalCatalog.fpNormTireKpa(250.0f), Float.valueOf(250.0f), "kPa 胎压保留");
        assertEq(SignalCatalog.fpNormTireKpa(2.55f), Float.valueOf(255.0f), "bar 胎压自动转 kPa");
        assertNull(SignalCatalog.fpNormTireKpa(0.0f), "0 胎压哨兵应过滤");
        assertNull(SignalCatalog.fpNormTireKpa(700.0f), "超上限胎压应过滤");

        // ECARX / AAOS 档位解码
        assertEq(SignalCatalog.fpParseNativeGear(SignalCatalog.ECARX_GEAR_PARK), VehicleGear.PARK, "ECARX P档");
        assertEq(SignalCatalog.fpParseNativeGear(SignalCatalog.ECARX_GEAR_REVERSE), VehicleGear.REVERSE, "ECARX R档");
        assertEq(SignalCatalog.fpParseNativeGear(SignalCatalog.ECARX_GEAR_NEUTRAL), VehicleGear.NEUTRAL, "ECARX N档");
        assertEq(SignalCatalog.fpParseNativeGear(SignalCatalog.ECARX_GEAR_DRIVE), VehicleGear.DRIVE, "ECARX D档");
        assertEq(SignalCatalog.fpParseNativeGear(0x00200203), VehicleGear.DRIVE, "ECARX 前进挡范围");
        assertEq(SignalCatalog.fpParseAaosGear(4), VehicleGear.PARK, "AAOS P档");
        assertEq(SignalCatalog.fpParseAaosGear(2), VehicleGear.REVERSE, "AAOS R档");
        assertEq(SignalCatalog.fpParseAaosGear(1), VehicleGear.NEUTRAL, "AAOS N档");
        assertEq(SignalCatalog.fpParseAaosGear(8), VehicleGear.DRIVE, "AAOS D档");
        assertEq(SignalCatalog.fpParseAaosGear(32), VehicleGear.DRIVE, "AAOS 高档位");

        // 极氪 8295 CarSensorManager 实车挡位枚举（0=P, 1=R, 2=N, 3=D）
        assertEq(SignalCatalog.fpParseZeekrSensorGear(0), VehicleGear.PARK, "8295 CarSensor P档");
        assertEq(SignalCatalog.fpParseZeekrSensorGear(1), VehicleGear.REVERSE, "8295 CarSensor R档");
        assertEq(SignalCatalog.fpParseZeekrSensorGear(2), VehicleGear.NEUTRAL, "8295 CarSensor N档");
        assertEq(SignalCatalog.fpParseZeekrSensorGear(3), VehicleGear.DRIVE, "8295 CarSensor D档");
        assertNull(SignalCatalog.fpParseZeekrSensorGear(4), "8295 CarSensor 未知挡位应返回 null");
        assertNull(SignalCatalog.fpParseZeekrSensorGear(-1), "8295 CarSensor 负挡位应返回 null");
    }

    private static void testZeekr8295CarSensorChannelLogic() {
        // 1. 仅当存在 0x6000xxxx 极氪厂商传感器时才激活 CarSensorSignalChannel（严格排除 0x6001xxxx+）
        assertTrue(CarSensorSignalChannel.fpHasZeekrVendorSensors(
                new int[]{0x11600207, 0x11400400, 0x6000002C, 0x60000009}), "8295 厂商传感器列表应识别为极氪");
        assertTrue(!CarSensorSignalChannel.fpHasZeekrVendorSensors(
                new int[]{0x11600207, 0x11400400, 0x11600204}), "通用 AAOS 无 0x6000xxxx 不应误触发");
        assertTrue(!CarSensorSignalChannel.fpHasZeekrVendorSensors(
                new int[]{0x60010001, 0x60FF0001}), "非 0x6000xxxx 段 ID 不应误识别为极氪");
        assertTrue(!CarSensorSignalChannel.fpHasZeekrVendorSensors(null), "null 列表不应触发");

        // 2. 实车 availability 规则：0x6000xxxx 放行 0/-1/1（如车外 -1.8°C 返回 1），其余仅放行 0/-1
        assertTrue(CarSensorSignalChannel.fpIsAllowedAvailability(0x60000003, 1), "8295 厂商传感器 availability=1 合法");
        assertTrue(CarSensorSignalChannel.fpIsAllowedAvailability(0x6000002C, -1), "8295 厂商传感器 availability=-1 合法");
        assertTrue(!CarSensorSignalChannel.fpIsAllowedAvailability(0x6000002C, 2), "8295 厂商传感器 availability=2 应拒绝");
        assertTrue(!CarSensorSignalChannel.fpIsAllowedAvailability(0x60010001, 1), "非 0x6000xxxx ID 的 availability=1 应拒绝");
        assertTrue(CarSensorSignalChannel.fpIsAllowedAvailability(0x11600207, 0), "标准传感器 availability=0 合法");
        assertTrue(!CarSensorSignalChannel.fpIsAllowedAvailability(0x11600207, 1), "标准传感器 availability=1 应拒绝");

        // 3. 车速 km/h -> m/s 精确换算与范围防护
        assertEq(CarSensorSignalChannel.fpConvertZeekrSensorSpeedKmhToMps(72.0f), Float.valueOf(20.0f), "72 km/h 应转为 20.0 m/s");
        assertEq(CarSensorSignalChannel.fpConvertZeekrSensorSpeedKmhToMps(0.0f), Float.valueOf(0.0f), "0 km/h 合法");
        assertNull(CarSensorSignalChannel.fpConvertZeekrSensorSpeedKmhToMps(-1.0f), "负车速应拒绝");
        assertNull(CarSensorSignalChannel.fpConvertZeekrSensorSpeedKmhToMps(300.0f), "超 260 km/h 异常值应拒绝");

        // 4. 胎压驻车休眠哨兵 -2.0 kPa 过滤
        assertNull(CarSensorSignalChannel.fpFilterZeekrTirePressure(-2.0f), "胎压 -2.0 驻车休眠哨兵应过滤");
        assertEq(CarSensorSignalChannel.fpFilterZeekrTirePressure(252.0f), Float.valueOf(252.0f), "正常 kPa 胎压保留");

        // 5. 断流缓存失效、相同旧时间戳运动车速拒绝续期、轮询降级与两参逐项注销测试
        testZeekrCarSensorDropoutPollingAndUnregister();

        // 5. 聚合器优先级验证：新 8295（Binder/AdaptAPI 均不可用）由 zeekr_car_sensor 接管并屏蔽 AAOS 假桩
        AtomicLong clock = new AtomicLong(150_000L);
        FakeBackend binder = new FakeBackend("zeekr_binder");
        binder.ready = false;
        FakeBackend ecarx = new FakeBackend("ecarx_adaptapi");
        ecarx.ready = false;
        FakeBackend carSensor = new FakeBackend("zeekr_car_sensor");
        carSensor.floats.put(SignalCatalog.SENSOR_SPEED, 16.5f);
        carSensor.floats.put(SignalCatalog.SENSOR_BATTERY_SOC, 81.0f);
        carSensor.floats.put(SignalCatalog.SENSOR_RANGE, 485.0f);
        carSensor.floats.put(SignalCatalog.SENSOR_OUTSIDE_TEMP, -1.8f);
        carSensor.floats.put(SignalCatalog.SENSOR_TIRE_FL, 248.0f);
        carSensor.gear = VehicleGear.DRIVE;
        FakeBackend aaos = new FakeBackend("aaos_property");
        aaos.floats.put(SignalCatalog.SENSOR_BATTERY_SOC, 9.0f);
        aaos.floats.put(SignalCatalog.SENSOR_ODOMETER, 999999.0f);

        TelemetryAggregator reader = new TelemetryAggregator(Arrays.asList(binder, ecarx, carSensor, aaos), clock::get);
        assertEq(reader.fpSampleVelocityMps(), Float.valueOf(16.5f), "8295 CarSensor 接管车速");
        assertEq(reader.fpQueryGear(), VehicleGear.DRIVE, "8295 CarSensor 接管挡位");
        VehicleReadingSnapshot snap = reader.fpCaptureTelemetry();
        assertEq(snap.getBatteryPercent(), Float.valueOf(81.0f), "8295 CarSensor 接管电量");
        assertEq(snap.getRangeKm(), Float.valueOf(485.0f), "8295 CarSensor 接管续航");
        assertEq(snap.getOutsideCelsius(), Float.valueOf(-1.8f), "8295 CarSensor 负温度正常保留");
        assertEq(snap.getTirePressureKpa().get(0), Float.valueOf(248.0f), "8295 CarSensor 接管胎压");
        assertNull(snap.getOdometerKm(), "8295 CarSensor 就绪时不应混入 AAOS 假桩里程");
    }

    public interface FakeSensorListener {
        void onSensorChanged(FakeSensorEvent event);
    }

    public static final class FakeSensorEvent {
        public final int sensorType;
        public final long timestamp;
        public final int availability;
        public final float[] floatValues;
        public final int[] intValues;

        FakeSensorEvent(int sensorType, long timestamp, int availability, float[] floatValues, int[] intValues) {
            this.sensorType = sensorType;
            this.timestamp = timestamp;
            this.availability = availability;
            this.floatValues = floatValues;
            this.intValues = intValues;
        }
    }

    public static final class FakeCarSensorManager {
        final Map<Integer, FakeSensorEvent> latest = new HashMap<>();
        final List<Integer> unregisteredIds = new ArrayList<>();
        boolean acceptRegister = true;
        int oneArgUnregisterCalls = 0;

        public boolean registerListener(FakeSensorListener listener, int sensorType, int rate) {
            return acceptRegister;
        }

        public void unregisterListener(FakeSensorListener listener) {
            oneArgUnregisterCalls++;
        }

        public void unregisterListener(FakeSensorListener listener, int sensorType) {
            unregisteredIds.add(sensorType);
        }

        public FakeSensorEvent getLatestSensorEvent(int sensorType) {
            return latest.get(sensorType);
        }
    }

    private static void testZeekrCarSensorDropoutPollingAndUnregister() {
        int[] sup = new int[]{
                CarSensorSignalChannel.VENDOR_SPEED_KMH,
                CarSensorSignalChannel.VENDOR_GEAR,
                CarSensorSignalChannel.VENDOR_SOC_PCT
        };

        // Case A: 断流场景（相同旧时间戳运动车速、availability=2、返回 null）均应正确过期为 null
        AtomicLong clock = new AtomicLong(10_000L);
        FakeCarSensorManager mgr = new FakeCarSensorManager();
        mgr.latest.put(CarSensorSignalChannel.VENDOR_SPEED_KMH,
                new FakeSensorEvent(CarSensorSignalChannel.VENDOR_SPEED_KMH, 100_000L, 0, new float[]{72.0f}, new int[0]));
        mgr.latest.put(CarSensorSignalChannel.VENDOR_SOC_PCT,
                new FakeSensorEvent(CarSensorSignalChannel.VENDOR_SOC_PCT, 100_000L, 0, new float[]{81.0f}, new int[0]));

        CarSensorSignalChannel ch = new CarSensorSignalChannel(clock::get);
        ch.fpAttachManagerForTest(mgr, sup);
        assertEq(ch.fpQueryFloat(SignalCatalog.SENSOR_SPEED), Float.valueOf(20.0f), "初始 72km/h 正常读取");
        assertEq(ch.fpQueryFloat(SignalCatalog.SENSOR_BATTERY_SOC), Float.valueOf(81.0f), "初始 SOC 正常读取");

        // 2 秒后运动车速仍是相同 timestamp=100_000L 的旧 lastEvent -> 必须持续 10 秒全部过期返回 null，绝不反复重放
        clock.addAndGet(2_000L);
        for (int tick = 0; tick < 100; tick++) {
            assertNull(ch.fpQueryFloat(SignalCatalog.SENSOR_SPEED), "运动车速持续断流第 " + tick + " 次轮询不得重放旧样本");
            clock.addAndGet(100L);
        }

        // 经过 TelemetryAggregator 与 VelocityStreamSource 联测：纯轮询降级模式下冻结 10 秒也不得产生伪新轮速样本
        AtomicLong streamClock = new AtomicLong(10_000L);
        FakeCarSensorManager freezeMgr = new FakeCarSensorManager();
        freezeMgr.acceptRegister = false;
        freezeMgr.latest.put(CarSensorSignalChannel.VENDOR_SPEED_KMH,
                new FakeSensorEvent(CarSensorSignalChannel.VENDOR_SPEED_KMH, 777_000L, 0, new float[]{72.0f}, new int[0]));
        CarSensorSignalChannel freezeCh = new CarSensorSignalChannel(streamClock::get);
        freezeCh.fpAttachManagerForTest(freezeMgr, sup);
        TelemetryAggregator freezeAgg = new TelemetryAggregator(Collections.singletonList(freezeCh), streamClock::get);
        VelocityStreamSource freezeSrc = new VelocityStreamSource(null, null, freezeAgg, streamClock::get);
        freezeSrc.start();
        freezeSrc.fpTickSampleForTest(); // t=10000ms 接受首帧 72km/h -> 20m/s
        streamClock.addAndGet(200L); // 推进超过 80ms 短轮询窗
        try {
            Thread.sleep(30L); // 等待 start() 延迟 0ms 触发的在途后台首帧采样完成，避免 t=10000 首帧落到 drain 之后
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
        VehicleSpeedReading first = freezeSrc.drain();
        assertTrue(first != null && !first.getSamples().isEmpty(), "首帧应正常产出样本");
        for (int i = 0; i < 100; i++) {
            streamClock.addAndGet(100L);
            freezeSrc.fpTickSampleForTest();
        }
        assertNull(freezeSrc.drain(), "纯轮询冻结 10 秒后轮速缓冲区新增旧样本数必须为 0");
        // 新时间戳到来后应立即恢复出数
        freezeMgr.latest.put(CarSensorSignalChannel.VENDOR_SPEED_KMH,
                new FakeSensorEvent(CarSensorSignalChannel.VENDOR_SPEED_KMH, 888_000L, 0, new float[]{54.0f}, new int[0]));
        streamClock.addAndGet(100L);
        freezeSrc.fpTickSampleForTest();
        VehicleSpeedReading recovered = freezeSrc.drain();
        assertTrue(recovered != null && !recovered.getSamples().isEmpty(), "新时间戳到来后应立即恢复产样");
        freezeSrc.stop();
        freezeCh.stop();

        // 新时间戳到来时应立刻恢复出数
        mgr.latest.put(CarSensorSignalChannel.VENDOR_SPEED_KMH,
                new FakeSensorEvent(CarSensorSignalChannel.VENDOR_SPEED_KMH, 200_000L, 0, new float[]{36.0f}, new int[0]));
        assertEq(ch.fpQueryFloat(SignalCatalog.SENSOR_SPEED), Float.valueOf(10.0f), "新时间戳车速应立刻恢复");

        // 静止零速在传感器在线时允许轮询续期
        mgr.latest.put(CarSensorSignalChannel.VENDOR_SPEED_KMH,
                new FakeSensorEvent(CarSensorSignalChannel.VENDOR_SPEED_KMH, 300_000L, 0, new float[]{0.0f}, new int[0]));
        clock.addAndGet(2_000L);
        assertEq(ch.fpQueryFloat(SignalCatalog.SENSOR_SPEED), Float.valueOf(0.0f), "零速采样正常");
        clock.addAndGet(2_000L);
        assertEq(ch.fpQueryFloat(SignalCatalog.SENSOR_SPEED), Float.valueOf(0.0f), "静止零速在线轮询允许续期");

        // availability=2 或返回 null 且超过缓存窗口后，SOC 必须返回 null
        mgr.latest.put(CarSensorSignalChannel.VENDOR_SOC_PCT,
                new FakeSensorEvent(CarSensorSignalChannel.VENDOR_SOC_PCT, 400_000L, 2, new float[]{81.0f}, new int[0]));
        clock.addAndGet(11_000L);
        assertNull(ch.fpQueryFloat(SignalCatalog.SENSOR_BATTERY_SOC), "SOC availability=2 过期后必须返回 null");

        // 停止时应逐项调用两参 unregisterListener(listener, sensorId)，避免单参 SparseArray 跳项
        ch.stop();
        assertEq(mgr.oneArgUnregisterCalls, 0, "存在两参反注册时不应调用单参 unregisterListener");
        assertEq(mgr.unregisteredIds.size(), 3, "应逐项注销全部 3 个已注册传感器");

        // Case B: registerListener 返回 false 时启用短轮询间隔，挡位切 R 挡 1 秒内立即生效
        AtomicLong pollClock = new AtomicLong(10_000L);
        FakeCarSensorManager pollMgr = new FakeCarSensorManager();
        pollMgr.acceptRegister = false;
        pollMgr.latest.put(CarSensorSignalChannel.VENDOR_GEAR,
                new FakeSensorEvent(CarSensorSignalChannel.VENDOR_GEAR, 100L, 0, new float[0], new int[]{0}));
        CarSensorSignalChannel pollCh = new CarSensorSignalChannel(pollClock::get);
        pollCh.fpAttachManagerForTest(pollMgr, sup);
        assertEq(pollCh.fpQueryGear(), VehicleGear.PARK, "纯轮询初始读取 P 挡");
        pollClock.addAndGet(600L);
        pollMgr.latest.put(CarSensorSignalChannel.VENDOR_GEAR,
                new FakeSensorEvent(CarSensorSignalChannel.VENDOR_GEAR, 200L, 0, new float[0], new int[]{1}));
        assertEq(pollCh.fpQueryGear(), VehicleGear.REVERSE, "注册失败降级短轮询应在 1 秒内读到 R 挡");
        pollCh.stop();
    }

    private static void testCompositePriorityAndStaleness() {
        AtomicLong clock = new AtomicLong(100_000L);
        FakeBackend binder = new FakeBackend("zeekr_binder");
        FakeBackend ecarx = new FakeBackend("ecarx_adaptapi");
        FakeBackend aaos = new FakeBackend("aaos_property");

        binder.floats.put(SignalCatalog.SENSOR_BATTERY_SOC, 78.0f);
        binder.floats.put(SignalCatalog.SENSOR_RANGE, 430.0f);
        binder.floats.put(SignalCatalog.SENSOR_ODOMETER, 12345.0f);
        binder.floats.put(SignalCatalog.SENSOR_TIRE_FL, 245.0f);
        binder.floats.put(SignalCatalog.SENSOR_TIRE_FR, 246.0f);
        binder.floats.put(SignalCatalog.SENSOR_TIRE_RL, 248.0f);
        binder.floats.put(SignalCatalog.SENSOR_TIRE_RR, 249.0f);
        ecarx.floats.put(SignalCatalog.SENSOR_OUTSIDE_TEMP, 18.5f);
        ecarx.floats.put(SignalCatalog.SENSOR_INSIDE_TEMP, 23.0f);
        // 即使 AAOS 存在静态假桩，原生通道就绪时也不应混用
        aaos.floats.put(SignalCatalog.SENSOR_BATTERY_SOC, 12.0f);
        aaos.floats.put(SignalCatalog.SENSOR_SPEED, 50.0f);

        TelemetryAggregator reader = new TelemetryAggregator(Arrays.asList(binder, ecarx, aaos), clock::get);
        VehicleReadingSnapshot snap = reader.fpCaptureTelemetry();
        assertTrue(snap.getHasAnything(), "快照应包含有效数据");
        assertEq(snap.getBatteryPercent(), Float.valueOf(78.0f), "电量优先取极氪 Binder");
        assertEq(snap.getRangeKm(), Float.valueOf(430.0f), "续航取极氪 Binder");
        assertEq(snap.getOutsideCelsius(), Float.valueOf(18.5f), "外温由 ECARX 补齐");
        assertEq(snap.getInsideCelsius(), Float.valueOf(23.0f), "内温由 ECARX 补齐");
        assertEq(snap.getTirePressureKpa().size(), 4, "四轮胎压列表长度固定为 4");
        assertEq(snap.getTirePressureKpa().get(0), Float.valueOf(245.0f), "左前胎压");
        assertNull(reader.fpSampleVelocityMps(), "原生就绪但无车速时不应误采 AAOS 假桩");

        // 10 秒后未过期，缓存仍有效
        clock.addAndGet(10_000L);
        binder.floats.clear();
        ecarx.floats.clear();
        VehicleReadingSnapshot withinWindow = reader.fpCaptureTelemetry();
        assertEq(withinWindow.getBatteryPercent(), Float.valueOf(78.0f), "15 秒内短时缺帧应保持缓存");

        // 超过 15 秒全部自然过期
        clock.addAndGet(6_000L);
        VehicleReadingSnapshot expired = reader.fpCaptureTelemetry();
        assertTrue(!expired.getHasAnything(), "超过 15 秒无刷新应清空过期数据");
        assertEq(expired.getElapsedMillis(), 0L, "过期后时间戳应归零");
    }

    private static void testAaosFallbackOnlyWhenNativeNotReady() {
        AtomicLong clock = new AtomicLong(200_000L);
        FakeBackend binder = new FakeBackend("zeekr_binder");
        binder.ready = false;
        FakeBackend ecarx = new FakeBackend("ecarx_adaptapi");
        ecarx.ready = false;
        FakeBackend aaos = new FakeBackend("aaos_property");
        aaos.floats.put(SignalCatalog.SENSOR_SPEED, 15.0f);
        aaos.floats.put(SignalCatalog.SENSOR_ODOMETER, 8888.0f);
        aaos.gear = VehicleGear.DRIVE;

        TelemetryAggregator reader = new TelemetryAggregator(Arrays.asList(binder, ecarx, aaos), clock::get);
        assertEq(reader.fpSampleVelocityMps(), Float.valueOf(15.0f), "原生未就绪时 AAOS 兜底车速生效");
        assertEq(reader.fpQueryGear(), VehicleGear.DRIVE, "原生未就绪时 AAOS 兜底档位生效");
        VehicleReadingSnapshot snap = reader.fpCaptureTelemetry();
        assertEq(snap.getOdometerKm(), Float.valueOf(8888.0f), "原生未就绪时 AAOS 兜底里程生效");
    }

    private static void testNativeReadyClearsStaleAaosCache() {
        AtomicLong clock = new AtomicLong(250_000L);
        FakeBackend binder = new FakeBackend("zeekr_binder");
        binder.ready = false;
        FakeBackend aaos = new FakeBackend("aaos_property");
        aaos.floats.put(SignalCatalog.SENSOR_ODOMETER, 99999.0f);
        aaos.floats.put(SignalCatalog.SENSOR_TIRE_FL, 200.0f);

        TelemetryAggregator reader = new TelemetryAggregator(Arrays.asList(binder, aaos), clock::get);
        VehicleReadingSnapshot aaosSnap = reader.fpCaptureTelemetry();
        assertEq(aaosSnap.getOdometerKm(), Float.valueOf(99999.0f), "原生未就绪时先由 AAOS 填充");

        // 2 秒后原生通道就绪并仅返回电量，旧 AAOS 里程与胎压缓存应被立即清除
        clock.addAndGet(2_000L);
        binder.ready = true;
        binder.floats.put(SignalCatalog.SENSOR_BATTERY_SOC, 88.0f);
        VehicleReadingSnapshot nativeSnap = reader.fpCaptureTelemetry();
        assertEq(nativeSnap.getBatteryPercent(), Float.valueOf(88.0f), "原生就绪后返回原生电量");
        assertNull(nativeSnap.getOdometerKm(), "原生就绪后不应残留 AAOS 历史里程");
        assertNull(nativeSnap.getTirePressureKpa().get(0), "原生就绪后不应残留 AAOS 历史胎压");
    }

    private static void testControllerRefCountAndObservers() throws Exception {
        AtomicLong clock = new AtomicLong(300_000L);
        FakeBackend binder = new FakeBackend("zeekr_binder");
        binder.floats.put(SignalCatalog.SENSOR_BATTERY_SOC, 65.0f);
        binder.floats.put(SignalCatalog.SENSOR_SPEED, 20.0f);

        TelemetryAggregator reader = new TelemetryAggregator(Collections.singletonList(binder), clock::get);
        TelemetryHubController controller = new TelemetryHubController(reader, clock::get);

        List<Float> receivedSpeeds = new ArrayList<>();
        List<VehicleReadingSnapshot> receivedSnaps = new ArrayList<>();
        Function0<Unit> unsubSnap = controller.observe(s -> {
            receivedSnaps.add(s);
            return Unit.INSTANCE;
        });
        Function0<Unit> unsubSpeed = controller.observeSpeed(v -> {
            receivedSpeeds.add(v);
            return Unit.INSTANCE;
        });

        AutoCloseable lease1 = controller.acquire(null, false);
        AutoCloseable lease2 = controller.acquire(null, true);
        assertEq(binder.startCount, 1, "多租约共享仅启动一次后端");

        controller.fpTriggerTelemetryForTest();
        controller.fpTriggerVelocityForTest();
        assertTrue(!receivedSnaps.isEmpty(), "车况观察者应收到回调");
        assertTrue(!receivedSpeeds.isEmpty(), "车速观察者应收到回调");
        assertEq(receivedSpeeds.get(receivedSpeeds.size() - 1), Float.valueOf(20.0f), "车速值单位为 m/s");

        // 新观察者应立即重放新鲜数据
        AtomicInteger replayCount = new AtomicInteger(0);
        Function0<Unit> unsubReplay = controller.observeSpeed(v -> {
            replayCount.incrementAndGet();
            return Unit.INSTANCE;
        });
        assertEq(replayCount.get(), 1, "新订阅者应立即获得新鲜车速重放");

        // 幂等释放测试
        lease1.close();
        lease1.close();
        assertEq(binder.stopCount, 0, "仍有活跃租约时不应停止后端");
        lease2.close();
        assertEq(binder.stopCount, 1, "全部租约归零后应停止后端");

        unsubSnap.invoke();
        unsubSpeed.invoke();
        unsubReplay.invoke();
        controller.fpTeardown();
    }

    private static void testWheelSpeedSourceSamplingAndDrain() {
        AtomicLong clock = new AtomicLong(400_000L);
        FakeBackend binder = new FakeBackend("zeekr_binder");
        binder.floats.put(SignalCatalog.SENSOR_SPEED, 12.5f);
        binder.gear = VehicleGear.REVERSE;

        TelemetryAggregator reader = new TelemetryAggregator(Collections.singletonList(binder), clock::get);
        TelemetryHubController controller = new TelemetryHubController(reader, clock::get);

        Object rawSource = controller.createWheelSpeedSource(null);
        assertTrue(rawSource instanceof VehicleSpeedSource, "createWheelSpeedSource 必须实现 VehicleSpeedSource");
        VelocityStreamSource source = (VelocityStreamSource) rawSource;

        source.start();
        for (int i = 0; i < 45; i++) {
            clock.addAndGet(100L);
            binder.floats.put(SignalCatalog.SENSOR_SPEED, 10.0f + (i % 5));
            source.fpTickSampleForTest();
        }
        assertEq(source.pendingSampleCount(), 40, "轮速缓冲区上限应严格限制为 40 条");
        assertTrue(source.latest() != null, "运行中应有 latest 车速");

        VehicleSpeedReading reading = source.drain();
        assertTrue(reading != null, "drain 应返回有效读数");
        assertEq(reading.getGear(), VehicleGear.REVERSE, "档位应正确透传");
        assertEq(reading.getSamples().size(), 40, "drain 应一次性取出全部 40 条样本");
        assertEq(source.pendingSampleCount(), 0, "drain 后缓冲区应清空");
        assertNull(source.drain(), "空缓冲区再次 drain 应返回 null");

        // 验证样本时间戳单调递增（满足 PascdEncoder 契约）
        List<VehicleSpeedSample> samples = reading.getSamples();
        assertTrue(samples.get(samples.size() - 1).getElapsedMillis() >= samples.get(0).getElapsedMillis(), "样本时间戳单调递增");

        source.stop();
        assertNull(source.latest(), "停止后 latest 应返回 null");

        // 复用同一轮速源实例再次启动：当档位暂不可读时不应残留上次会话的 REVERSE 档位
        binder.gear = null;
        source.start();
        clock.addAndGet(100L);
        binder.floats.put(SignalCatalog.SENSOR_SPEED, 8.0f);
        source.fpTickSampleForTest();
        VehicleSpeedReading secondSession = source.drain();
        assertTrue(secondSession != null, "二轮会话应正常采集");
        assertEq(secondSession.getGear(), VehicleGear.DRIVE, "重启后旧 R 档应清空并回落默认 D 档");
        source.stop();
        controller.fpTeardown();
    }

    private static void testNullSafetyAndLifecycleCleanup() {
        AtomicLong clock = new AtomicLong(500_000L);
        FakeBackend binder = new FakeBackend("zeekr_binder");
        binder.floats.put(SignalCatalog.SENSOR_BATTERY_SOC, 77.0f);
        binder.floats.put(SignalCatalog.SENSOR_SPEED, 18.0f);

        // 构造器应自动过滤 null 后端且不抛 NPE
        TelemetryAggregator reader = new TelemetryAggregator(Arrays.asList(null, binder, null), clock::get);
        VehicleReadingSnapshot snap = reader.fpCaptureTelemetry();
        assertEq(snap.getBatteryPercent(), Float.valueOf(77.0f), "过滤 null 后端后仍正常读取电量");

        // fpDeactivateChannels 应清空缓存快照，防止重启后残留上次会话数据
        reader.fpDeactivateChannels();
        VehicleReadingSnapshot afterStop = reader.fpCachedTelemetry();
        assertTrue(!afterStop.getHasAnything(), "fpDeactivateChannels 后缓存快照应清空");

        // fpTeardown 应清空 latestSpeedMps，避免新订阅者收到停机前的旧车速重放
        TelemetryHubController controller = new TelemetryHubController(reader, clock::get);
        controller.fpTriggerVelocityForTest();
        controller.fpTeardown();
        AtomicInteger replayAfterShutdown = new AtomicInteger(0);
        Function0<Unit> unsub = controller.observeSpeed(v -> {
            replayAfterShutdown.incrementAndGet();
            return Unit.INSTANCE;
        });
        assertEq(replayAfterShutdown.get(), 0, "fpTeardown 后新订阅者不应收到旧车速重放");
        unsub.invoke();

        // createVehiclePanel(null, ...) 应快速抛出明确异常而非深层 NPE
        boolean threwOnNullCtx = false;
        try {
            controller.createVehiclePanel(null, true, null);
        } catch (NullPointerException expected) {
            threwOnNullCtx = true;
        }
        assertTrue(threwOnNullCtx, "createVehiclePanel 传入 null context 应显式拒绝");

        // 独立模式（无 controller）下启动并停止轮速源：确认不会遗漏清理且可重复启停
        VelocityStreamSource standalone = new VelocityStreamSource(null, null, reader, clock::get);
        standalone.start();
        standalone.fpTickSampleForTest();
        assertTrue(standalone.latest() != null, "独立模式轮速源正常采集");
        standalone.stop();
        assertNull(standalone.latest(), "独立模式停止后 latest 为 null");
    }

    private static void testPluginMetaAndSettingsContract() {
        TelemetryBridgePlugin plugin = new TelemetryBridgePlugin();
        PluginMeta meta = plugin.getMeta();
        assertEq(meta.getExtensionId(), "vehicle_telemetry_gps", "extensionId 必须匹配宿主与性能测试");
        assertEq(meta.getModuleId(), "ext-vehicle-telemetry", "moduleId 必须匹配内置第 4 槽位");
        assertTrue(meta.getVersionCode() >= 20000, "versionCode 必须 >= 20000 以通过性能测试门槛");
        assertEq(plugin.getExtensionId(), "vehicle_telemetry_gps", "VehicleBusHook.extensionId 一致");
        assertTrue(plugin.vehicleTelemetryController() != null, "vehicleTelemetryController 不能为空");
        assertTrue(!plugin.onWheelKeyEvent(1, false), "默认不劫持方向盘按键");

        List<PluginSettingsItem> items = plugin.contributeSettings(PluginSettingsAnchor.VEHICLE_TELEMETRY, null);
        assertEq(items.size(), 1, "VEHICLE_TELEMETRY 锚点应提供状态诊断项");
        assertTrue(plugin.contributeSettings(PluginSettingsAnchor.AUDIO_DSP, null).isEmpty(), "无关锚点不注入设置项");
        plugin.onPluginDetach();
    }

    private static final class StubContext extends android.content.ContextWrapper {
        private StubContext() {
            super(null);
        }

        @Override
        public Context getApplicationContext() {
            return this;
        }
    }

    private static Context fpAllocateFakeContext() throws Exception {
        java.lang.reflect.Field f = sun.misc.Unsafe.class.getDeclaredField("theUnsafe");
        f.setAccessible(true);
        sun.misc.Unsafe u = (sun.misc.Unsafe) f.get(null);
        return (Context) u.allocateInstance(StubContext.class);
    }

    private static void testMultiLeaseNonNullContextSingleActivate() throws Exception {
        AtomicLong clock = new AtomicLong(600_000L);
        FakeBackend binder = new FakeBackend("zeekr_binder");
        TelemetryAggregator reader = new TelemetryAggregator(Collections.singletonList(binder), clock::get);
        TelemetryHubController controller = new TelemetryHubController(reader, clock::get);

        // 验证非空 Context 下多租约共享不会重复触发 backend.start()
        Context fakeCtx = fpAllocateFakeContext();
        AutoCloseable lease1 = controller.acquire(fakeCtx, false);
        AutoCloseable lease2 = controller.acquire(fakeCtx, true);
        AutoCloseable lease3 = controller.acquire(fakeCtx, false);
        assertEq(binder.startCount, 1, "非空 Context 多租约共享只应启动一次后端");

        lease3.close();
        lease2.close();
        assertEq(binder.stopCount, 0, "仍有存活租约时不应停用后端");
        lease1.close();
        assertEq(binder.stopCount, 1, "最后一份租约释放后应停用后端");

        // 释放完毕后再重新申请，应可再次正常启动一次
        AutoCloseable lease4 = controller.acquire(fakeCtx, false);
        assertEq(binder.startCount, 2, "全部释放后重新申请应再次启动后端");
        lease4.close();
        controller.fpTeardown();

        // 验证 AdaptApiSignalChannel 在类不存在/隐藏 API 拦截后永久锁定不可用，stop/start 后不重复探测
        AdaptApiSignalChannel adapt = new AdaptApiSignalChannel();
        assertTrue(!adapt.fpProbeAvailable(fakeCtx), "非车机 JVM 环境下 AdaptAPI 探测应为 false");
        adapt.start(fakeCtx);
        assertTrue(!adapt.isReady(), "AdaptAPI 不可用时 isReady 应为 false");
        adapt.stop();

        // 验证 CarSensorSignalChannel / CarPropertySignalChannel 真实反射分支：
        // 1) 非车机 JVM 下探针为 false 且 stop 后保持持久锁定；
        // 2) 真实 fpHandleCarDisconnected 释放旧 Car 句柄计数精确；
        // 3) VelocityStreamSource.latest() 在断流超 2s 后返回 null（不返回陈旧高速值）。
        CarSensorSignalChannel sensorCh = new CarSensorSignalChannel(clock::get);
        assertTrue(!sensorCh.fpProbeAvailable(fakeCtx), "非车机 JVM 环境下 CarSensor 探测应为 false");
        sensorCh.start(fakeCtx);
        assertTrue(!sensorCh.isReady(), "CarSensor 不可用时 isReady 应为 false");
        final AtomicInteger sensorCarDisc = new AtomicInteger(0);
        Object fakeSensorCar = new Object() {
            @SuppressWarnings("unused")
            public void disconnect() {
                sensorCarDisc.incrementAndGet();
            }
        };
        java.lang.reflect.Field sensorCarField = CarSensorSignalChannel.class.getDeclaredField("carInstance");
        sensorCarField.setAccessible(true);
        sensorCarField.set(sensorCh, fakeSensorCar);
        sensorCh.fpHandleCarDisconnected(fakeSensorCar);
        assertEq(sensorCarDisc.get(), 1, "CarSensor 断连回调必须主动释放旧 Car 句柄");
        assertNull(sensorCarField.get(sensorCh), "CarSensor 断连回调后 carInstance 必须清空");
        sensorCh.fpHandleCarDisconnected(fakeSensorCar);
        assertEq(sensorCarDisc.get(), 1, "重复断连回调不得重复释放同一旧句柄");

        java.lang.reflect.Field permSensorField = CarSensorSignalChannel.class.getDeclaredField("permanentlyUnavailable");
        permSensorField.setAccessible(true);
        permSensorField.setBoolean(sensorCh, true);
        java.lang.reflect.Field errSensorField = CarSensorSignalChannel.class.getDeclaredField("lastError");
        errSensorField.setAccessible(true);
        errSensorField.set(sensorCh, "非极氪8295传感器表");
        sensorCh.stop();
        assertTrue(permSensorField.getBoolean(sensorCh), "CarSensor stop 后仍应保持 permanentlyUnavailable 锁定");
        assertEq(errSensorField.get(sensorCh), "非极氪8295传感器表", "CarSensor 持久不可用 stop 后应保留原因");

        CarPropertySignalChannel propCh = new CarPropertySignalChannel();
        assertTrue(!propCh.fpProbeAvailable(fakeCtx), "非车机 JVM 环境下 CarProperty 探测应为 false");
        propCh.start(fakeCtx);
        assertTrue(!propCh.isReady(), "CarProperty 不可用时 isReady 应为 false");
        final AtomicInteger propCarDisc = new AtomicInteger(0);
        Object fakePropCar = new Object() {
            @SuppressWarnings("unused")
            public void disconnect() {
                propCarDisc.incrementAndGet();
            }
        };
        java.lang.reflect.Field propCarField = CarPropertySignalChannel.class.getDeclaredField("carInstance");
        propCarField.setAccessible(true);
        propCarField.set(propCh, fakePropCar);
        propCh.fpHandleCarDisconnected(fakePropCar);
        assertEq(propCarDisc.get(), 1, "CarProperty 断连回调必须主动释放旧 Car 句柄");
        assertNull(propCarField.get(propCh), "CarProperty 断连回调后 carInstance 必须清空");

        java.lang.reflect.Field permPropField = CarPropertySignalChannel.class.getDeclaredField("permanentlyUnavailable");
        permPropField.setAccessible(true);
        permPropField.setBoolean(propCh, true);
        java.lang.reflect.Field errPropField = CarPropertySignalChannel.class.getDeclaredField("lastError");
        errPropField.setAccessible(true);
        errPropField.set(propCh, "SecurityException");
        propCh.stop();
        assertTrue(permPropField.getBoolean(propCh), "CarProperty stop 后仍应保持 permanentlyUnavailable 锁定");
        assertEq(errPropField.get(propCh), "SecurityException", "CarProperty 持久不可用 stop 后应保留原因");

        // 验证 VelocityStreamSource.latest() 过期校验（断流 > 2000ms 返回 null）
        FakeBackend speedOnly = new FakeBackend("zeekr_binder");
        speedOnly.floats.put(SignalCatalog.SENSOR_SPEED, 18.0f);
        TelemetryAggregator spdReader = new TelemetryAggregator(Collections.singletonList(speedOnly), clock::get);
        VelocityStreamSource vss = new VelocityStreamSource(null, null, spdReader, clock::get);
        vss.start();
        vss.fpTickSampleForTest();
        assertEq(vss.latest(), 18.0d, "刚采样时 VelocityStreamSource.latest() 应返回实时车速");
        clock.addAndGet(2500L);
        assertNull(vss.latest(), "断流超过 2000ms 后 VelocityStreamSource.latest() 应返回 null");
        vss.stop();
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError("断言失败：" + msg);
        }
        passed++;
    }

    private static void assertNull(Object value, String msg) {
        if (value != null) {
            throw new AssertionError("断言失败（期望 null，实际 " + value + "）：" + msg);
        }
        passed++;
    }

    private static void assertEq(Object actual, Object expected, String msg) {
        if (actual == null ? expected != null : !actual.equals(expected)) {
            throw new AssertionError("断言失败（期望 " + expected + "，实际 " + actual + "）：" + msg);
        }
        passed++;
    }
}
