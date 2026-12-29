# Changelog

## v1.0.5 (`versionCode = 10005`)

### 基于 v1.0.4 真车线上日志的崩溃与 SELinux 刷屏修复
- **修复手动热点 / 已有 Wi-Fi 未完成配置时的主线程闪退**：`CarPlayHostActivity.fpLaunchAutoStream()` 在构造 `CarPlayRuntimeConfig` 时捕获 `IllegalArgumentException`（如手动热点未填写 SSID、密码或信道不合法等），记录日志并引导回到连接设置页，彻底杜绝未捕获异常闪退；同步为 `fpSwitchToRadioFromBusAwait()` 补齐 `EXISTING_WIFI` 切换前校验。
- **消除真车 `bluetooth_prop` 周期性 SELinux 刷屏**：`DiPlayBluetooth.fpDetectSysAddr()` 在普通应用权限（`UID >= 10000`）下跳过受限的 `persist.service.bdroid.bdaddr` / `ro.boot.btmacaddr` / `persist.bluetooth.bdaddr` 属性探测并增加进程级单次缓存，彻底消除真车每 16 秒刷出 3 条 `avc: denied` 的日志噪声。
- **消除建连阶段 `sysfs_net` / `proc_net` SELinux 拒绝**：`WirelessReceiveDiagnosticsKt.readBoundedDiagnosticFile()` 在非特权应用下直接拒绝访问 `/sys/class/net/*` 与 `/proc/net/snmp*`，由上层优雅降级且不再产生内核审计告警。
- **收敛冷启动受限系统属性探测**：`DeviceProfileCollector` 移除在极氪 8295 车机上已证实全量无权读取的 6 项私有 `persist_*` / `vendor_*` 属性，保留公开可读的车型与平台属性。

## v1.0.4 (`versionCode = 10004`)

### 基于真车线上诊断日志的稳定性与底层修复
- **修复有线/无线断连与重连竞态**：
  - `NcmUsbBridge.readChunk()` 在 `requestWait` 返回 `null` 前先执行 `checkOpen()`，避免主动关闭通道取消 URB 时误报 `Android returned no NCM read request`。
  - `WiredLwipAirPlayServer` 与 `CarPlayVpnService` 的 `acceptLoop` 异常回调增加 `generation == attachGeneration` 校验，杜绝快速重连切换代次时旧监听线程误触发 `Socket closed` 传输异常。
  - `FreePlayAnalytics` 修复活跃会话在重连/异常结束/进程退后台时的在线时长累计逻辑，消除连接中上报 `session_connected_duration_sec = 0` 的统计偏差。
- **消除 Android 10+ SELinux `sysfs_net` 刷屏**：`ManualHotspotInterfaces.sample()` 在非特权应用（`UID >= 10000`）下跳过 `/sys/class/net/<iface>/wireless` 探测，彻底消除 `zcplay-wifi-ip-probe` 每 2 秒刷出 `avc: denied` 淹没真车诊断日志的问题。
- **消除极氪 8295 车机隐藏 API 反射拦截告警与重复探测**：
  - `EdgeRouteManager.SniPinnedSslSocket` 在标准 API 24+ `SSLParameters.setServerNames` 生效后不再无条件反射调用 `ConscryptEngineSocket.setHostname`，并对受限环境持久锁定，消除单次优选探测 36 条反射拦截日志。
  - `AdaptApiSignalChannel` 与 `EcarxWheelSpeed` 在遇到 `NoSuchMethodException` / 隐藏 API 拦截后持久锁定不可用状态（跨 `stop()`/`start()` 不再反复重试 `Car.create`）；`TelemetryHubController.acquire()` 修复非空 `Context` 多租约重复激活后端的缺陷。
  - `DeviceProfileCollector` 在遇到 `Device.create` 隐藏 API 拦截后持久锁定，且在已由 `car_device` 成功获取真实 VIN 时不再对 `zeekr_coreservice` 的 `no_device_service` 做无效重试。

## v1.0.3 (`versionCode = 10003`)

### 品牌视觉与完整度升级
- **全新 ZCarPlay 视觉体系**：全新极光液态碳黑（Aurora Liquid Carbon）几何 `Z` 车规应用图标，统一桌面名、12 套多语言资源、应用内品牌徽标、热点自动填入手机页、AirPlay 影院、转向补盲、性能战报长图与备份导出体验。
- **独立模块签名与完整性加固**：全面升级底包及全部 10 大内置扩展的 `SHA256withECDSA` 签名校验体系，并同步更新模块版本码以确保覆盖升级平滑刷新。

### 稳定性与并发资源修复
- **修复二级菜单与弹窗闪退**：彻底修复连接页选择 iPhone、MFi 证书、签名目标及全应用弹窗的递归构造崩溃问题。
- **内存、回调与热卸载加固**：修复 AirPlay 影院卸载网络回调注销遗漏、补盲调校弹窗销毁清理、流媒体副屏重定向防重入、性能战报延迟回调释放，以及 4 项扩展热卸载时的线程池 / `HandlerThread` 回收。
- **边界异常与路径修复**：修复备份页切网空候选地址导致的集合异常崩溃、热点辅助服务空闲停服后二维码状态同步、局域网上传客户端断开异常隔离，以及诊断导出 `FileProvider` 公共目录映射。
- **系统兼容基线**：最低系统要求明确为 Android 10（`minSdkVersion = 29`），适配极氪 8295 及主流 Android 10+ 车机。
