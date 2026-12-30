# Changelog

## v1.0.15 (`versionCode = 10015`)

### 五路并行深度核查修复：组件崩溃隔离、离屏缓冲释放、P2P 清理防崩、权限提示与脱敏加固
- **修复 `ZCarPlayComponentFactory` 扩展组件反射实例化缺异常隔离（主壳 `classes2.dex`）**：
  - 对 `instantiateActivity`（两处）与 `instantiateService`（一处）调用 `getDeclaredConstructor().newInstance()` 的扩展插件实例化路径统一补齐 `try/catch (Throwable)` 并记录日志，单扩展故障安全降级至 `MissingExtensionStubActivity` / `CoreBootstrapActivity` / `NoOpShellService`，不再拖垮宿主进程。
- **修复后台释放停靠解码器时的 `ParkingOutput` 资源泄漏与队列溢出跨屏障丢帧（`zcplay-video 1322`）**：
  - `VideoDecoder.fpCloseParkingIfUnused()` 支持在 `outputSurface == null` 时关闭并置空 `parking`，并在 `fpOpChangeSurface(null)` 与 `detach()` 的 `RELEASED`/失败分支补齐调用，及时释放 6 帧全分辨率图形缓冲与 `carplay-video-parking` 线程；
  - `VideoDecodeQueue.offer()` 溢出丢帧后，若队列仍留有控制屏障（`Config`/`SurfaceChanged`）且队首非 `DetachSurface`，将 `Resync` 插入队首而非队尾，避免误拆新建解码器并丢弃新 IDR。
- **修复 Wi-Fi P2P 异步清理崩溃（`zcplay-core 1331`）**：
  - `WifiP2pGroupManager.removeGroup$lambda$67` 包裹 `p2pManager.removeGroup()` 的 `RuntimeException`，记录告警日志并保证调用 `countDownLatch.countDown()`，消除后台线程未捕获异常崩溃与 2 秒阻塞等待。
- **加固音频上行可见性与硬件 Opus 编码器异常释放（`zcplay-audio 1320`）**：
  - `MicrophoneUplink.thread` 字段增加 `volatile`，修复启动瞬间调用 `close()` 可能跳过 `join()` 的竞态；
  - `OpusEncoder.<init>` 在 `configure()`/`start()` 异常分支释放已创建的 `MediaCodec`，避免重复失败泄漏 native 编码器。
- **修复 `AdaptApiSignalChannel` 主线程持锁阻塞 IPC（`ext-vehicle-telemetry 20104`）**：
  - 对齐同模块 `CarPropertySignalChannel` / `CarSensorSignalChannel`，增加主线程早退保护并将 `Car.create`/`connect`/`getSensorManager` 反射建连移出锁外，提交前复核 `started` 并在未提交时释放句柄。
- **修复 v1.0.14 反馈缺权限提醒口径偏差、日志脱敏缺口与过度降噪（`zcplay-core 1331`）**：
  - `FeedbackDialogController.fpBuildMissingCorePermissionsHint()` 在 Android 13+（API 33+，含极氪 8295）改为检查 `NEARBY_WIFI_DEVICES` 而非无条件要求 `ACCESS_FINE_LOCATION`，与 `WirelessPermissions` 口径对齐；
  - `AnalyticsPolicy.fpScrubSensitive()` 新增 `ssid=` 有界与键值对脱敏、移除引号设备名 64 字符上限、兼容 JSON 转义引号 `\"` 含空格密钥/SSID、补齐昵称内含 `model=` 时的严格边界脱敏；
  - `FreePlayAnalytics.fpBuildMinimalFeedbackPayload()` 对取消附带诊断日志路径的 `reason` 补齐脱敏；`fpHandleSessionEvent()` 在 `ended`/`transport_error` 清空 `lastPeerModel` 并在锁内维护 `currentSessionStartMs`；`SESSION_BREADCRUMBS` 移至 `logs` 数组尾部以免 400KB 超限从头裁剪时先丢失时间线；`Codec2Client`/`Adreno-GSL_RPC` 改为保留含错误/失败/崩溃/超时的关键线索。
- **全量校验门禁**：
  - 17 个 DEX 全量 158,900 个方法静态寄存器流校验 0 错误、15/15 项 ECDSA 签名与内部 SHA-256、APK v3 签名、`classes.dex`/`classes3.dex` 与 `AnalyticsConfig` 零改动核验，以及 `AnalyticsPolicyTests`（153 项断言）、`SplitScreenLayoutTests`（135 项检查）、`TelemetryBridgeTests`（243 项断言）全部通过。

## v1.0.14 (`versionCode = 10014`)

### 线上反馈与诊断日志降噪、会话统计修复与缺权限自查提醒
- **修复用户反馈与异常诊断日志被 UI/HAL 刷屏噪音淹没的问题（`zcplay-core 1330`）**：
  - `FreePlayAnalytics` 将自有进程 `logcat` 抓取窗口由 `120` 行扩至 `500` 行，并在白名单前置过滤 `ViewRootImpl`（`playSoundEffect`、`processKeyEvent`、`use blastSync`）、`SurfaceControl`（`setPosition`、`transaction mNativeObject`）、`OpenGLRenderer` 无帧回读、`PhoneWindow`、`AudioManager`（精准限定 `granted request` / `notifyResult=1` / `wait time`，保留拒绝与异常日志）、`ColorUtils`、`CCodec` 常规提示、`requestLayout() improperly called` 与 `SLF4J` 噪音；
  - 白名单补齐宿主核心 `xcertplay` 标签，并在 `AnalyticsPolicy.fpScrubSensitive()` 中新增 `BARE_PEER_NAME_BOUNDED_PATTERN` 与 `BARE_PEER_NAME_FALLBACK_PATTERN`，确保蓝牙目标与 AirPlay 设备信息中的裸 `name=` 个人设备昵称在截断前完整脱敏为 `<REDACTED_NAME>`；
  - 新增上限 24 条的轻量内存会话时间线面包屑（`SESSION_BREADCRUMBS`），随意见反馈与传输异常自动附在日志前端，解决未开 `diplay.log` 且仅选分类提交反馈时的排障盲区。
- **修复 CarPlay 首帧耗时虚高与 0 秒幽灵会话结束上报（`zcplay-core 1330`）**：
  - 新增 `currentSessionFirstFrameReported` 状态守卫，每个活跃会话仅在首次 `video_ready` 上报一次 `carplay_connected`，消除切回 CarPlay 重建 Surface 触发二次 `video_ready` 导致的 3～4 分钟虚假首帧耗时与重复连接事件；
  - `ended` 分支过滤 `durSec <= 0` 的 0 秒幽灵 `carplay_session_end` 上报（仍保留在内存面包屑供排障）。
- **意见反馈弹窗新增缺权限自查提醒（`zcplay-core 1330`）**：
  - `FeedbackDialogController.fpShowFeedbackDialog()` 自动检查蓝牙（API 31+）/麦克风/定位核心权限，仅在缺失时于弹窗顶部展示单条温和自查提示条，帮助首次装机车主即时定位连接或无声原因。
- **全量校验门禁**：
  - 17 个 DEX 全量 158,898 个方法静态寄存器流校验 0 错误、15 项 ECDSA 签名与内部 SHA-256、APK v3 签名、`AnalyticsConfig` 零改动与 `sget-object` 引用核验，以及 `AnalyticsPolicyTests`（144 项断言）与 `SplitScreenLayoutTests`（135 项检查）全部通过。

## v1.0.13 (`versionCode = 10013`)

### 全套图标与静态资源完全重绘 + 基于线上实车日志的 5 项稳定性修复
- **全套 69 项静态资源与图标从零原创重绘（零遗留旧图、零 `W/PathParser` 警告）**：
  - 全新设计「极光曜黑 × 冰川青金」ZCarPlay 2.0 雕塑感徽标，重绘全套 14 项桌面与自适应启动图标（`mdpi`～`xxxhdpi`、`adaptive_bg/fg`、`circle`、`rounded` 及仓库 `assets/icon.png`、`assets/banner.svg`）；
  - 彻底替换原版遗留的双卡片与粗锯齿位图：重绘 `ic_carplay.png`、`ic_zeekr_media_source.png`（圆形声学均衡徽标）、`zcplay_media_icon.png`、CarPlay 内返回极氪原车图标 `ic_car_home.png` 以及 1024×1024 座舱占位封面 `placeholder_icon.png`；
  - 统一几何汽车座舱视觉语言，从零重绘全部 48 项矢量图标与形状（22 项 `ic_dp_*` 设置与导航图标、11 项 `ic_maneuver_*` HUD 转向图标、12 项 `ic_turn_card_*` 仪表卡片转向图标、单色通知栏图标 `ic_diplay_notification`、音乐占位矢量 `art_now_playing_placeholder` 与小组件背景 `widget_navigation_background`），全部采用精确三次贝塞尔路径消除线上 `W/PathParser: Points are too far apart` 警告；
  - 同步刷新本地配置备份与验证码网页（`assets/settings-code.html`、`assets/settings-backup.html`）为一致的深空曜黑极光主题与内联矢量品牌头标。
- **修复 `PhoneAudioConnectionService` 前台服务超时崩溃（`zcplay-core 1328`）**：
  - `AndroidManifest.xml` 为 `PhoneAudioConnectionService` 声明 `android:foregroundServiceType="dataSync"`，并覆写 `onStartCommand()`：在 API 29+ 优先携带 `FOREGROUND_SERVICE_TYPE_DATA_SYNC` 调用 `startForeground()`（兼容 2 参降级并记录告警日志），随即 `stopForeground(true)` 并 `stopSelf(startId)` 返回 `START_NOT_STICKY`，彻底消除线上实车 `ForegroundServiceDidNotStartInTimeException` 闪退及 Android 14+ 前台类型缺失问题。
- **彻底消除极氪 8295 车机蓝牙 `Bluetooth binder is null` / `A2DP & HEADSET isn't supported` 刷屏报错（`zcplay-core 1328`）**：
  - 为 `CarPlayHostActivity.logCarBluetoothAudio$probe()` 与 `CarPlayBluetoothMediaHandoff$Companion.create$lambda$1()` 补齐手机角色 Profile（`A2DP=2`、`HEADSET=1`）的 `getProfileConnectionState()` 前置检查，避免在仅支持 Car 角色（A2DP Sink / HFP Client）的 8295 车机上反复实例化不受支持的代理类。
- **修复有线 CarPlay lwIP 监听层 `Socket closed` 传输异常误报（`zcplay-core 1328`）**：
  - 为 `WiredLwipAirPlayServer.acceptLoop()` 补齐与 `CarPlayVpnService` 一致的单条入站 `LwipSocket` 选项配置异常隔离，并在外层 `catch (IOException)` 加锁使用入口只读副本寄存器核验 `active`、`attachGeneration`、`!server.isClosed()` 与 `serverSocket` 归属。
- **缓解 SA8295P 有线 USB NCM 偶发 `Android returned no NCM read request` 断流（`zcplay-core 1328`）**：
  - `NcmUsbBridge.readChunk()` 在 `requestWait()` 偶发返回 `null` 时加锁复位 `readQueued = false`、摘除旧 `readRequest = null` 并校验 `checkOpenLocked()`，锁外安全 `cancel()`/`close()` 回收旧 `UsbRequest`（避免 Android 12 对未出队对象重复 `queue()` 抛出 `IllegalStateException`），允许最多 2 次瞬态重建自恢复后再判定设备断连（成功读回后清零计数）。
- **扩展诊断日志 `detachBuffer` 降噪过滤（`zcplay-core 1328`）**：
  - `FreePlayAnalytics.fpIsRelevantLogcatLine()` 将过滤规则由 `detachBuffer: slot ` 扩展为 `detachBuffer: `，一并过滤 `BufferQueueProducer detachBuffer: BufferQueue has no connected producer` 高频噪音。
- **设置页顶栏与「关于」页新增官网入口（`zcplay-core 1329`，CarPlay 投屏零改动）**：
  - 在设置页顶栏（`DiPlayActivity.fpPrefsTop`）紧邻标题右侧新增低干扰极光半透明胶囊 `官网 zeekrplay.cyou`（自动适配昼夜主题），搜索展开、窄分屏（`< 500dp`）及非宽屏扩展页自动避让，不影响返回/搜索/昼夜/导入按钮；
  - 在「关于」页卡片内同步新增 `官方网站：https://zeekrplay.cyou` 入口，点击尝试拉起浏览器（无默认浏览器时自动回退复制剪贴板并给出准确中文提示，长按亦可直接复制）；`CarPlayHostActivity` / `SameTaskCarPlayHostActivity` 投屏界面保持零改动。
- **全量校验门禁**：
  - 17 个 DEX 全量 158,897 个方法静态寄存器流校验（含每类末尾方法与本次全部改动方法）、异常表与锁释放配对核查、15 项 ECDSA 签名与内部 SHA-256、APK v3 签名、69 项静态资源完整性及既有 JVM 单测全部通过。

## v1.0.12 (`versionCode = 10012`)

### 修复极氪 8295 返回车机桌面崩溃与更新弹窗防静默失效加固
- **修复点击顶栏「返回车机桌面」触发 `IllegalStateException` 闪退（`zcplay-core 1327`）**：
  - `DiPlayActivity.openCarHome()` 启动 `ACTION_MAIN` + `CATEGORY_HOME` 时补齐 `Intent.FLAG_ACTIVITY_NEW_TASK`（`0x10000000`），与 `CarPlayController` 会话侧保持一致，消除极氪 8295 定制窗口管理校验 `Can't change activity type once set`（`mActivityType=home` 与 `standard` 任务栈冲突）导致的直接闪退；
  - 外层增加 `try/catch (Throwable)`，捕获异常时记录警告日志并平滑降级调用 `moveTaskToBack(true)` 回到车机桌面。
- **加固应用内更新弹窗降级兜底（`zcplay-core 1327`）**：
  - `AppUpdateController.fpShowUpdateDialog()` 对 `AuroraDialogBuilder.fpCreateModalDialog()` 调用增加独立异常捕获；若主题弹窗类因任何运行环境或类加载异常失败，自动降级为原生 `android.app.Dialog` 展示更新卡片，杜绝未来再次静默吞掉新版本更新提示。
- **全量校验门禁**：
  - 安装包内全部 17 个 DEX（3 个主壳 DEX + 4 个底包模块 DEX + 10 个内置扩展 DEX）寄存器类型流静态校验全部 0 错误通过；全部 15 项 ECDSA 模块/底包签名与内部文件 SHA-256 校验、APK v3 签名校验及既有 JVM 单测全部通过。

## v1.0.11 (`versionCode = 10011`)

### 基于 v1.0.10 极氪 8295 实车线上日志的稳定性、视频缓冲与补盲诊断修复
- **修复无线 CarPlay 断连重连期间 `Socket closed` 传输异常误报（`zcplay-core 1326`）**：
  - `CarPlayController.fpShutRadioStack()` 调整无线协议栈关闭顺序，改为在关闭 Wi-Fi 热点（`WirelessHotspotManager.close()`）之前先卸载 `CarPlayVpnService` 监听，消除先拆热点网卡触发监听 `ServerSocket` 抛出 `Socket closed` 的竞态；
  - `CarPlayVpnService.acceptLoop()` 将单条入站客户端 Socket 的 `setTcpNoDelay`/`setKeepAlive`/`setSoLinger` 参数配置与外层监听异常解耦，单个对端瞬断复位不再误杀整个 `ServerSocket` 监听线程；外层异常捕获改为加锁二次校验 `active`、`attachGeneration`、`!server.isClosed()` 与 `server` 归属后再回调传输错误；`fpDropLocked()` 为每个 `ServerSocket.close()` 补齐独立异常隔离防止会话清理中断。
- **修复诊断日志过滤绕过、0 秒幽灵会话与车机蓝牙空指针刷屏（`zcplay-core 1326`）**：
  - `FreePlayAnalytics.fpIsRelevantLogcatLine()` 将高频 HAL 噪音黑名单（`detachBuffer: slot `、`Choreographer Frame time is`、`Codec2Client`、`Adreno-GSL_RPC`）前置至关键词白名单之前，修复 `SameTaskCarPlayHostActivity` 中的 `CarPlay` 子串短路绕过过滤导致 1100+ 条 `detachBuffer` 挤爆近期诊断窗口的问题；
  - `FreePlayAnalytics.fpHandleSessionEvent()` 在 `ended` 分支跳过从未进入 `active` 的 `0s` 幽灵 `carplay_session_end` 事件上报；
  - `CarPlayController.fpConnectedBtDevices()` 对 `BluetoothHeadset(1)` 与 `BluetoothA2dp(2)` 补齐与 `11`/`16` 一致的 `getProfileConnectionState(profile) == 2` 前置判断，消除极氪 8295 车机（Car 角色无 HFP AG / A2DP Source）每次连接刷出的 `Bluetooth binder is null` / `profile isn't supported` 报错日志。
- **缓解视频解码器后台停放 `ImageReader dequeueBuffer,TIMED_OUT`（`zcplay-video 1321`）**：
  - `ParkingOutput` 将离屏 `ImageReader` 缓冲槽 `maxImages` 从 `3` 提升至 `6`，缓解高通 SA8295P CCodec 在切后台停放至 `ParkingOutput` 期间缓冲池不足导致的 `dequeueBuffer,TIMED_OUT` 刷屏与输出管线阻塞。
- **修复转向补盲 GL 帧率统计寄存器污染与停车每 2 分钟误判断连重绑（`ext-blind-spot 10026`）**：
  - `BlindSpotDewarpGlEngine.fpLaunchGlSess()` 在重置 `perfWindowStartMs` / `perfLastFrameMs` / `perfMaxIntervalMs` / `perfMaxDrawMs` 前显式清零 `v0 = 0L`，修复 v1.0.8 调整 `fpHaltGlSess(180L)` 复用寄存器导致线上输出 `GL perf(2s): 0.0fps frames=2 maxGap=390552199ms maxDraw=180ms` 的字节码回归；
  - `BlindSpotRecoveryKt.fpNeedsSideZoneRebind()` 移除 Binder 存活且车辆静止未打转向灯时的 120 秒静默强制重绑分支（仅在 Binder 失活或行驶/打灯状态下超时静默时触发重绑），消除停车期间每 2 分钟无故解绑重绑 `PilotService` 及其 2.5 秒重绑空窗漏触发补盲风险。
- **全量校验门禁**：
  - 安装包内全部 17 个 DEX（3 个主壳 DEX + 4 个底包模块 DEX + 10 个内置扩展 DEX）寄存器类型流静态校验全部 0 错误通过；全部 15 项 ECDSA 模块/底包签名与内部文件 SHA-256 校验、APK v3 签名校验及 JVM 单测全部通过。

## v1.0.10 (`versionCode = 10010`)

### 紧急热修复与架构精简：修复 v1.0.9 对话框 `VerifyError`、全面移除 ADB 探测及主程序悬浮窗
- **修复 `AuroraDialogBuilder.fpMakeDialogButton()` 字节码寄存器冲突（`zcplay-core 1325`）**：
  - 修复 v1.0.9 补齐 `TextUtils.TruncateAt.END` 省略保护时在字节码层面误复用 `v1`（该寄存器后续被 `aput` 数组下标、`fpDp(context, 1)` 与 `Math.max(1, stroke)` 作为整型常量 `1` 使用）导致的 Android ART 类校验失败（`java.lang.VerifyError: [0x4A] Invalid reg type for array index` / `NoClassDefFoundError`），彻底消除所有对话框弹窗（选择 iPhone、填写热点密码、流媒体翻转选择等）触发闪退的问题；
  - 改用空闲寄存器 `v2` 传递 `TruncateAt.END`，保持 `v1=1` 与其余方法寄存器流完全一致。
- **全面停止本地 ADB 探测并隐藏设置页全部 ADB 按钮**：
  - `LocalAdb.connect(boolean)` 直接短路返回 `UNREACHABLE`，不再对 `127.0.0.1:5555` 等端口发起任何 Socket 探测；`AdbClusterRouter.enabled(Context)` 直接短路返回 `false`；
  - 隐藏设置页所有基于 ADB 的按钮与入口：USB 免弹窗一键 ADB 授权（`fpBusSmartConfirmControls`）、方向盘按键服务「开启方向盘按键服务 · ADB」按钮（2 处）、BYD 热点 ADB 自动化分支（`fpApAutomationPrefs`）、车机热点 ADB 配置写入与自动加入控件（`CarHotspotConfigWrite` / `HotspotJoinControls`），以及开机自启开关中的 ADB 检查触发（`allSettingsSections$lambda$372$lambda$368`）。
- **移除主程序桌面悬浮窗，保留内置扩展浮窗并优化授权引导**：
  - 停用并隐藏主程序桌面悬浮地图卡片（`CenterMapOverlay` 及设置页 `center_map_card` / `follows_dashboard` / `auto_hide` 开关）与主程序桌面悬浮球（`LauncherBubble` 及设置页 `LAUNCHER_BUBBLE` 分组）；
  - 完整保留转向补盲、流媒体后视镜、车外喊话、车况面板、AirPlay 影院、性能测试等内置扩展浮窗能力；
  - 更新 APK 中英文资源文案及 `ext-airplay-cinema`（`10207`）、`ext-performance`（`10105`）中的悬浮窗/无障碍未授权提示，统一引导用户前往车友群或小红书查找授权方式，不再提示开启 ADB。
- **全量字节码静态验证门禁**：
  - 对安装包内全部 17 个 DEX（3 个主壳 DEX + 4 个底包模块 DEX + 10 个内置扩展 DEX，共 137,676 个方法）执行寄存器类型流静态校验，全部 0 错误通过；全量 15 项 ECDSA 模块/底包签名与内部文件 SHA-256 校验、APK v3 签名校验及既有 `SplitScreenLayoutTests`（135 项断言）与 `AnalyticsPolicyTests`（118 项断言）全部通过。

## v1.0.9 (`versionCode = 10009`)

### 极氪 8295 全屏 / 三分之二屏 / 三分之一屏实时分屏适配与缩放修复
- **核心缩放与分屏断点修复（`zcplay-core 1324`）**：
  - 新增纯 JVM 策略工具 `SplitScreenPolicy` 与视图助手 `SplitScreenHelper`，修复 `InterfaceSize.scale$common()` 整数除法（`smallestWidthDp / 720`）导致 `2560×1464` / `1700×1464` 档位从 `1.0x` 骤跳至 `2.0x` 并触发 `Activity.recreate()` 的严重缺陷；改为连续浮点缩放并统一将自动模式上限收口为 `1.5x`，同时在横屏宽窗口（`>= 960dp`）追加 `>= 880dp` 等效宽度保护，确保 `160dpi` 与 `240dpi` 下三分之二屏（`1650–1750 × 1260–1464`）均维持展开双栏且同高度下不大于全屏；
  - 修复 `InterfaceSize.configurationChange$common()` 在 Activity 已覆盖 `densityDpi` 时未将系统回调 dp 尺寸换算回系统密度的振荡反馈环（消除 `240 -> 198 -> 240` 反复重建）；
  - `SettingsLayoutPolicy.isExpanded()` 增加窄竖条三分之一屏保护（`heightDp > widthDp && widthDp < 960` 时强制收敛为紧凑单栏可滚动布局），即便用户手动锁死 `100%` 缩放，三分之一屏（`780–900 × 1260–1464`）也不会误保留侧边导航栏挤压正文；
  - 移除 `DiPlayActivity` 扩展商店试用横幅与扩展卡片网格中两处硬编码 `isInMultiWindowMode()` 单栏强制分支，使三分之二屏按可用宽度自适应多列排版；
  - `ZCarPlayDashboard.HeroActionsRow` 在窄屏双按钮（连接 + 断开）宽度不足时自动切换为纵向全宽堆叠，防止 `singleLine` 裁切或挤出视野；
  - `AuroraDialogBuilder.fpMakeDialogButton()` 补齐 `TruncateAt.END` 省略保护，`FolderUiScaler.resolveScale()` 改用实时 `decorView` 窗口尺寸并收口自动缩放上限至 `1.5x`。
- **内置扩展分屏实时重排与弹窗动态缩放**：
  - `ext-car-dsp-eq`（`20405`）：声学调音台双栏/顶栏断点由 `760dp` 上调至 `1040dp`（轮廓行 `540dp → 620dp`），确保三分之二屏保持舒适双栏而三分之一屏切换为单栏紧凑堆叠；补齐 `onConfigurationChanged()` / `onMultiWindowModeChanged()` 实时重排；
  - `ext-airplay-cinema`（`10206`）：`CinemaTheme` 与 `CinemaUiScaler` 改为读取实时 `decorView` 尺寸并统一收口自动缩放至 `1.5x`（含 `240dpi` 横屏宽窗口保护）；`CinemaStageActivityDelegate` 接入布局变化监听与延迟 `post` 刷新（避免配置回调期间读取旧 `decorView` 尺寸，销毁时安全解绑并增加 `isFinishing/isDestroyed` 守卫），分屏切换无损重建待机层（保持 `TextureView`/`Surface` 与播放不断流），窄屏主操作按钮纵向全宽堆叠，顶部 HUD 控制条清理内层背景/内边距并外包 `HorizontalScrollView` 防止三分之一屏按钮裁切；
  - `ext-blind-spot`（`10025`）、`ext-megaphone`（`10005`）、`ext-streaming-mirror`（`20111`）：统一改为实时 `decorView` 窗口尺寸并走统一 `fpAutoScale`（上限 `1.5x` 含 `240dpi` 宽窗口保护）；为补盲实时调校、HUD 调校与车外喊话扬声器选择弹窗补齐无泄漏 `OnLayoutChangeListener` 动态缩放（随宿主窗口分离自动注销）。
- **Manifest 与单测校验**：
  - `AndroidManifest.xml` 为主界面、`PluginHostActivity`、`PluginSecondaryDisplay*Activity`、`CarPlayHostActivity`、`SameTaskCarPlayHostActivity`、`StreamingMirrorActivity` 与 `CarPlayVideoActivity` 补齐 `layoutDirection|fontScale` `configChanges`，并为 `CarPlayVideoActivity` 补齐 `resizeableActivity="true"`；
  - 新增 `src/core/tests/SplitScreenLayoutTests.java`（135 项断言，覆盖 `160dpi` / `240dpi` 下全屏、7 组三分之二屏、三分之一屏的缩放一致性、防单栏误判、往返无震荡、断点、按钮堆叠、CarPlay 宽高比匹配与弹窗边界）及既有 `AnalyticsPolicyTests`（118 项断言）全部通过。

## v1.0.8 (`versionCode = 10008`)

### 四路深度体检与实车线上日志修复（稳定性 / 编解码内存 / 脱敏合规）
- **USB 权限授权与本地 ADB 恢复加固（`zcplay-core 1323`）**：
  - 修复 `IphoneUsbHost` 与 `Ch341UsbHost` 申请 USB 权限时误用 `PendingIntent.FLAG_IMMUTABLE`（`0x0C000000`）的问题，Android 12+ 改为 `FLAG_MUTABLE | FLAG_UPDATE_CURRENT`（低版本 `FLAG_UPDATE_CURRENT`），消除拒绝授权后空转轮询 120 秒与 CH341 授权广播丢失；
  - `CarPlayController.pollIphonePermission$check$1` 为主线程 `UsbManager.hasPermission()` 轮询补齐异常捕获并走 `fail$default` 收口，防止热拔插或定制 ROM 异常导致主线程闪退；
  - 区分瞬态 `ADB_UNAVAILABLE` 与 `UNSUPPORTED`，车机冷启动/休眠唤醒瞬间 `adbd` 未就绪不再永久禁用整个进程生命周期的本地 ADB USB 自动授权。
- **视频离屏缓冲回收与 EGL / Binder / 浮窗稳定性加固（`zcplay-video 1320`、`zcplay-core 1323`、`ext-blind-spot 10024`）**：
  - `VideoDecoder` 的 `outputSurface` 与 `parking` 标记为 `volatile`，并在切回真实前台渲染面后立即关闭释放 `ParkingOutput`（`ImageReader(w, h, 34, 3)` 及后台 `HandlerThread`），直接应对实车线上日志暴露的 `ImageReader dequeueBuffer,TIMED_OUT` 与 Native PSS 冲高；
  - `SharedMapOutput` 增加 `eglInitialized` 标记避免未初始化成功时误调 `eglTerminate(DEFAULT_DISPLAY)`，在 shader 编译失败分支释放句柄，并将连续慢帧降级阈值从 6 帧放宽至 12 帧以减少多屏瞬间抖动导致整会话永久停用共享渲染；
  - `BlindSpotDewarpGlEngine.fpLaunchGlSess()` 将异步 `fpHaltGlSess(0L)` 改为有界等待 `fpHaltGlSess(180L)`，避免快速重建表面时旧线程尚未销毁 EGLSurface 触发 `EGL_BAD_ALLOC`；
  - `MapEmbedService` 保存并配对在 `Embed.release()` 中执行 `unlinkToDeath`，防止桌面地图反复重连泄漏 `DeathRecipient`；
  - `LauncherBubble.hide()` 主动取消长按动画并移除残留 `BubbleLabel` 浮窗，同时在动画结束回调校验当前活跃气泡避免误翻转锁定状态。
- **前台服务、mDNS 超时与连接/广播健壮性修复**：
  - `DiPlaySessionService.onStartCommand()` 将 `startForeground()` 提前至 `ensureLocalExtensionsLoaded()` 之前并补充 `NotificationManager` 判空与三级安全回退（全量类型 → `mediaPlayback` → 2 参传统启动），避免冷启动扩展加载挤压 5 秒前台契约或引发未捕获崩溃；
  - `CarPlayBackgroundSession.stop()` 捕获回调异常并确保复位 `stopping`、唤醒全部 `stopWaiters`；
  - `CarPlayBonjour.start()` 为多网卡注册线程增加 5 秒有界总超时并中断超时线程，`CarPlayController.fpRunRadio()` 为 `carplay-bonjour-start` 增加 6 秒有界 `join`；
  - `HotspotLanAssistServer.handleClient()` 在已关闭分支移除并直接返回；`ExistingWifiManager.close()` 捕获 `IllegalArgumentException`；`PhoneBluetoothReceiver.onReceive()` 改用异步 `apply()`。
- **诊断脱敏增强、日志降噪与最小权限收敛**：
  - `AnalyticsPolicy.fpScrubSensitive()` 新增 MAC/BSSID、IPv4/IPv6（含单段前缀压缩地址）、VIN、双/单引号含空格且不限长度 `psk`/`passphrase`/`wifi_password`/`x-api-key`/`auth_code`/`private_key`/`client_secret`/`session_id` 及 `phoneName`/`deviceName`/`peerName`/`hostName`（含 JSON 格式）脱敏，并通过新增 JVM 单测验证（`AnalyticsPolicyTests` 共 118 项断言）；
  - `FreePlayAnalytics.fpIsRelevantLogcatLine()` 保留 `TIMED_OUT`/异常/业务标签，过滤 `Choreographer` `Frame time is`（兼容 `logcat -v time` 带 PID 格式）、`detachBuffer: slot `、`Codec2Client`、`Adreno-GSL_RPC` 高频噪音，防止关键上下文被挤出窗口；
  - `AndroidManifest.xml` 移除未引用的 `android.car.permission.CONTROL_CAR_CLIMATE` 并为 `READ_EXTERNAL_STORAGE` 补齐 `maxSdkVersion="32"`，同步更新 `README.md` 诊断采集说明。

## v1.0.7 (`versionCode = 10007`)

### 基于 v1.0.6 极氪 007GT 实车线上日志的流媒体后视镜前台服务崩溃修复
- **彻底修复 `StreamingMirrorService` 前台服务超时崩溃（`ForegroundServiceDidNotStartInTimeException`）**：
  - `AndroidManifest.xml` 为 `StreamingMirrorService` 补齐 `foregroundServiceType="dataSync|camera"`，与 `PluginHostService` 保持一致；
  - `ext-streaming-mirror`（`vCode 20109 → 20110`）中的 `StreamingMirrorService` 新增 `onCreate()` 立即调用 `fpEnsureForeground()`，消除 `startForegroundService()` 后紧跟 `stopService()` 或收到 `ACTION_STOP` 时的 Android 12+ 前台服务契约竞态；
  - `fpEnsureForeground()` 实现三级平滑回退（`camera (0x40)` → `dataSync (0x1)` → 2 参传统 `startForeground`），避免系统在后台/浮窗切换期拒绝 `camera` 前台类型时直接 `stopSelf()` 触发 5 秒主线程崩溃；
  - `onStartCommand()` 统一返回 `START_NOT_STICKY`，杜绝进程重启或热关闭流媒体后视镜扩展后系统幽灵拉起服务引发的次生异常。

## v1.0.6 (`versionCode = 10006`)

### 跨模块与四路深度审计修复（含扩展字节码与车况链路全面加固）
- **修复 3 项扩展浮窗/副屏日夜主题同步失效**：在 `AppAppearanceRuntime` 补齐 `isNight()` 反射兼容委托（转发至 `fpPeerDark()`），使 AirPlay 影院、车外喊话与流媒体后视镜在浮窗/副屏/服务 Context 下也能正确跟随应用内手动或定时日夜主题，不再回退系统 `uiMode`。
- **修复全应用弹窗、更新弹窗与扩展页交互缺陷**：
  - `AuroraDialogBuilder` 与 `AppUpdateController` 优先读取宿主 `getCurrentAppNight()` 与 `AppAppearanceRuntime.fpPeerDark()`，2 参 `themeResId` 构造尊重显式深浅主题；修复单选列表点击高亮误用 `childOffset` 错位问题；
  - `ExtensionSwitchController` 改为先移除 `IN_FLIGHT` 再触发 UI 刷新，并为「一键启用全部」补齐并发占位保护；
  - `DiPlayActivity` 隐藏扩展管理页中因离线版移除远程下发逻辑而失效的远程导入按钮（`zcplay-ext-remote-import`）。
- **修复 3 项内置扩展跨插件与生命周期缺陷**：
  - `ext-blind-spot`（`vCode 10023`）：为 `BlindSpotCalibrationDialog` 补齐 `setOwnerActivity(activity)`，并将 `fpReleaseSharedCamThread()` 移至 `BlindSpotController.detach$lambda$5` 异步关相机完成后释放，消除热卸载反向泄漏与退出竞态；
  - `ext-streaming-mirror`（`vCode 20109`）：补齐公开委托 `currentMirrorCameraId()` 恢复转向补盲与流媒体后视镜并行切相机联动，并在 `fpDismissOldPresentation()` 中置空 `activePresentation` 防止失效句柄残留；
  - `ext-performance`（`vCode 10104`）：将 `Screen.onStart()` / `onStop()` 中的 `removeCallbacksAndMessages(null)` 恢复为精准 `removeCallbacks(watch)`，避免误清 `onActivityResult` 与其他 UI 回调。
- **修复诊断上报、日志抓取与队列可靠性问题**：
  - `FreePlayAnalytics` 改调公开方法 `CoreBootLoader.extensionRestoreErrors()`，同步保护 logcat `ArrayDeque` 避免并发 `ConcurrentModificationException`，并将进程日志过滤修正为同时匹配 `FreePlay` 与 `ZCarPlay`；
  - `DeviceProfileCollector` 补齐 `fpProbeEcarxSilent` `finally` 中 `dev.disconnect()` 与 `Car.createCar` 单次等待防泄漏；
  - `TelemetryQueueClient` 为交互式问题反馈收紧超时总预算（12 秒），重传队列改为按优先级降序与原子替换落盘并对系统时钟回跳做退避钳制。
- **加固车况与轮速后端（`ext-vehicle-telemetry vCode 20103`）**：
  - `CarSensorSignalChannel`、`CarPropertySignalChannel` 与 `AdaptApiSignalChannel` 移除 `start()` 中的主线程同步建连，避免 `Activity.onStart()` 主线程调用 `Car.createCar(..., 0L, listener)` 阻塞主 Looper 引发 1.5s–6s 自死锁；`fpCreateCarSafe` 移出同步锁并在主线程直接跳过、4 参建连超时后不再穿透丢失断连监听的 1/2 参旧重载，仅在非空非极氪传感器表或确定性权限/隐藏 API 异常时持久锁定 `permanentlyUnavailable`，防止冷启动空表误锁；
  - `CabinStatusPanel` 保留异常胎压黄色警示色不被日夜切换覆盖，并在重附着窗口时重放最新状态；`VelocityStreamSource` 为 `latest()` 增加 2 秒过期判断与 `sessionGen` 启停代次保护；`BinderSignalChannel` 补齐 `onNullBinding` 30 秒退避。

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
