# mx-addon 2.1.4 静态分析笔记

> Minecraft Fabric 客户端模组 **mx-addon 2.1.4** 的静态分析笔记：反编译源码、原生层结构、双通道外联行为观察与净化构建。
>
> 所有结论均标注证据来源；未验证项单独列出。

> **归档说明**：本文档为静态分析笔记的归档版本。为降低公开传播风险，文中服务器地址、令牌、样本哈希、补丁偏移等均已替换为占位符；原生镜像、观察台实现与补丁工具未随仓库分发。

---

## 目录

- [1. 项目概览](#1-项目概览)
- [2. 仓库结构](#2-仓库结构)
- [3. 研究对象身份](#3-研究对象身份)
- [4. 保护结构分析](#4-保护结构分析)
- [5. 外联行为观察](#5-外联行为观察)
  - [5.1 通道 A：IRC 信标（Java 层）](#51-通道-airc-信标java-层)
  - [5.2 通道 B：原生验证系统](#52-通道-b原生验证系统)
  - [5.3 修改版下的实际行为](#53-修改版下的实际行为)
- [6. 协议文档](#6-协议文档)
- [7. HWID 算法还原](#7-hwid-算法还原)
- [8. 净化构建](#8-净化构建)
- [9. 观测证据](#9-观测证据)
- [10. 复现方法](#10-复现方法)
- [11. 文件与证据索引](#11-文件与证据索引)
- [12. 限制与未验证项](#12-限制与未验证项)
- [13. 时间线](#13-时间线)
- [14. 免责声明](#14-免责声明)

---

## 1. 项目概览

本仓库记录对 mx-addon 2.1.4 的完整静态与动态分析过程：

| 维度 | 内容 |
|---|---|
| 样本 | mx-addon 2.1.4（Fabric 客户端模组，MC 1.21.1） |
| 分析方式 | JADX 反编译 + ASM 字节码核对 + JNA 进程内转储 + 运行时 JVM 加载观测 |
| 核心结论 | 存在两条独立外联通道：IRC 数据回传（Java 层）+ 原生验证/QQ 收集（原生层） |
| 处置结果 | 产出仅改 2 个方法的净化构建，其余 1226 条目字节不变 |
| 交付物 | 源码 / 脱壳镜像 / 字符串表 / 分析报告 / 净化 jar（Release） |

### 关键发现速览

1. **授权校验全部在原生层**：Java 层没有任何关键判定代码，字符串常量也全部通过 JNI 按索引解密。
2. **IRC 信标默认开启且不可关闭**：`K.bo(boolean)` 被覆写为强制 `super.bo(true)`。
3. **原生验证系统收集 QQ 号**：读取本机 QQ 客户端的 QQ 号列表与昵称，扫描 `Tencent Files`。
4. **验证逻辑在 Themida VM 内**：字符串可定位，但普通 x86 代码中交叉引用为 0，静态审计需反虚拟化。
5. **修改补丁使验证系统成为死代码**：登录不发出、心跳不启动，实测 30 分钟 0 外联。
6. **唯一仍在活动的是 IRC 通道**：因此净化构建只针对该通道，效果可验证。

---

## 2. 仓库结构

```
mx-addon-2.1.4-sources/          反编译 Java 源码（2491 个 .java）
  libs/                          捆绑库（SignalR / OkHttp / JavaCV 等）
  plugin/                        插件自有代码（864 个文件）
  resources/                     原包资源（152 项：fabric.mod.json、mixin 配置、refmap、accesswidener、贴图/字体、验证语言文件）
  jars/                          原包内嵌依赖 jar（10 项，源自 META-INF/jars/）
docs/
  逆向分析报告.md                 完整分析记录（中文）
unpacked/                        脱壳与还原产物
  PhantomShieldX64-unpacked.dll  运行时内存镜像（288MB，Git LFS 托管）
  strings-K.txt                  IRC 模块字符串表（34 条）
  strings-hwid.txt               HWID 算法字符串表（32 条）
tools/                           分析工具源码
  DumpStrings.java               原生字符串表遍历器
  StubGen.java                   缺失类型桩生成器（已修复包路径缺陷）
  PatchK.java                    净化构建器（ASM，仅改 2 个方法）
  PatchIRC.java / PatchIRC3.java 更激进的多点补丁（历史版本，见第 8 节）
monitor/                         遥测观察台（已脱敏）
  supabase/monitor-api.ts        Edge Function：抓取 + 统计
  supabase/setup.sql             建表 + pg_cron 调度
  cloudflare/worker.js           前端仪表盘（地图/轨迹/服务器推断）
  local/listener.py           本地监听器（零依赖）
```

### 2.1 资源补全

原反编译源码来自 `mx-addon-2.1.4-sources.zip`，该 zip 只含 `.java`，不含任何资源。
本次从样本 jar 直接按原始字节补全以下资源，使源码档案可以独立还原模组元数据与运行时资源：

| 目录 | 内容 | 说明 |
|---|---|---|
| `mx-addon-2.1.4-sources/resources/` | `fabric.mod.json`（入口 `dev.mx.addon.Addon`，MC 1.21.1，Fabric loader ≥0.15.0）、`addon.mixins.json`、`mx-addon-refmap.json`、`addon.accesswidener`、`assets/**`（141 项贴图与字体）、`tech/skidonion/verification/lang*.properties`、`skidonion/**`、`META-INF/**` | 共 152 项，保留原包原始类名，与仓库内的原始混淆源码一致 |
| `mx-addon-2.1.4-sources/jars/` | ffmpeg / javacv / javacpp / okhttp / okio / rxjava / signalr / satin / reactive-streams | 原包 `META-INF/jars/` 内嵌依赖，共 10 个 |

`skidonion/ZZovm/PhantomShieldX64.diy`（约 112 MiB）由仓库既有 `.gitattributes` 规则自动走 Git LFS；
该载荷是静态分析对象，与 `unpacked/PhantomShieldX64-unpacked.dll` 脱壳镜像配套。

> 注意：这里提交的是**原包原始配置**（mixin 类名仍为 `accessors.oa` 等混淆名）。
> 若用于已做语义化重命名的 fork，须同步重映射 `addon.mixins.json` 与 `mx-addon-refmap.json`，否则 mixin 注册会指向不存在的类。

---

## 3. 研究对象身份

| 项 | 值 |
|---|---|
| 名称 | MxAddon 2.1.4 |
| SHA-256 | `<SAMPLE_SHA256>` |
| 大小 | <SAMPLE_SIZE> |
| 条目数 | 1,227（1,136 个文件） |
| 模组入口 | `dev.mx.addon.Addon` |
| 运行环境 | Fabric，Minecraft 1.21.1，客户端侧 |
| Mixin 数量 | 101 |
| 原生载荷 | `skidonion/ZZovm/PhantomShieldX64.diy`（<PAYLOAD_SIZE>） |
| 修改层 | `dev.mx.addon.compat.NativeLocalBridge`（JNA 运行时补丁） |

---

## 4. 保护结构分析

### 4.1 Java 层混淆

- 包名与类名混淆为 `a/a/a/...` 形式，关键字符串全部不落常量池。
- 每个自有类声明一个 `static native Object X(char)` 解密函数，按索引返回字符串。
- 因此静态搜索 `access_token`、`hub`、域名片段等关键字在 Java 层**无结果**。

### 4.2 原生加载链路（`skidonion.ZZovm.___`）

```
class `___` static 初始化
 ├─ 按 os.name / os.arch 选择载荷名（Windows → PhantomShieldX64.diy）
 ├─ 从 jar 资源读取整个 .diy 到内存
 ├─ 前 1024 字节 XOR 0x01（其余字节原样）
 ├─ 写入临时文件 lib*.zip
 ├─ 追加 100 行 "TXT<随机数>" 与一个含 "DIY<随机数>" 的 data.txt 条目（干扰特征）
 ├─ System.load(临时文件)
 └─ NativeLocalBridge.install(路径)   ← 修改层在这里写内存补丁
```

**实测**：`.diy` 去 XOR 后为合法 PE32+（`MZ`、`PE\0\0`、x64、`e_lfanew=0x78`、12 个节区），说明壳只是头部异或，载荷本身为标准 PE。

### 4.3 PE 结构（脱壳镜像）

| 项 | 值 |
|---|---|
| ImageBase | `0x10000000` |
| SizeOfImage | `0x1203C000`（288 MB） |
| 节区 | 6 个匿名代码/数据节 + `.edata` / `.idata` / `.tls` / `.themida`（147MB）/ `.boot`（100.9MB）/ `.reloc` |
| 壳类型 | **Themida**（`.themida` + `.boot` 节区名、入口位于 `.boot`） |
| VM 函数 | 572 个（见 `out.vms.json`） |
| 导出 | 26 个（`JNI_OnLoad` + libunwind 运行时），编译器特征 MinGW-GCC |
| 加密 | ChaCha20（`expand 32-byte k` 常数）+ 自研 DES 表 |

### 4.4 修改补丁位置

`NativeLocalBridge.install()` 要求：

- `JNI_OnLoad` 导出偏移 == `<OFFSET_A>`（作为版本/完整性校验点）
- 将模块内偏移 `<OFFSET_B>` 处的 6 字节改写为 `mov eax,1; ret`（验证入口恒返回成功）

偏移不匹配时补丁不生效——这是修改版与原生构建绑定的原因。

---

## 5. 外联行为观察

两条通道互相独立：A 在 Java 层，B 在原生层。

### 5.1 通道 A：IRC 信标（Java 层）

#### 定位

| 项 | 内容 |
|---|---|
| 类 | `a.a.a.b.a.a.i.K`（547 行反编译） |
| 连接构造 | `K.java:133-135`：`HubConnectionBuilder.create(Gr() + "/" + hubUrl + "?access_token=" + Gs() + "&hwid=" + <HWID>)` |
| 连接发起 | `K.java:505-531` `FZ()`：建连接 → 注册 6 个处理器 → `start()` → 日志打印地址与 token 前缀 |
| 重连 | `am()` 每 5 秒检查状态，断开则重新 `FZ()` |
| 开关 | `K.java:534-536`：`bo(boolean state) { super.bo(true); }` —— 忽略传入值，**强制开启** |
| 服务器 | `ws://<HOST>:<PORT>`，hub 路径 `hub`（`strings-K.txt` 第 6、28 条） |
| 令牌 | `strings-K.txt` 第 7 条，形如 `<TOKEN>`（本 README 脱敏） |

#### 上行（客户端 → 服务器）

| 方法 | 参数 | 触发时机 |
|---|---|---|
| `UpdatePlayerC2S` | name, uuid, worldId, pos{x,y,z}, prevPos, health | 玩家状态变化 |
| `UpdatePlayerBatchC2S` | 玩家对象数组 | 批量同步 |
| `RemovePlayerC2S` | name | 玩家离开 |
| `SetTitleC2S` | name, title | 设置称号 |
| `ClearTitleC2S` | name | 清除称号 |
| `SetEnemyC2S` | name | 标记敌人 |

#### 下行（服务器 → 客户端）

| 方法 | 参数 | 用途 |
|---|---|---|
| `UpdatePlayerS2C` | 同上行结构 | 其他用户位置 |
| `UpdatePlayerBatchS2C` | 数组 | 批量位置 |
| `RemovePlayerS2C` | name | 目标离开 |
| `SetEnemyS2C` | name | 敌人标记 |
| `SetTitleS2C` | name, title | 称号下发 |
| `TitleListS2C` | 映射表 | 全量称号 |

#### 影响评估

- 上报内容包含**玩家名、UUID、世界、精确坐标、血量、进出与击杀事件**
- 所有使用者数据汇聚到同一中继，形成跨服玩家位置数据库
- 下行仅写入显示层（ESP 名牌/称号），**未发现可触发执行路径**
- 服务端为纯广播中继：59 个方法名探测全部 `Method does not exist`，无历史查询/管理接口

### 5.2 通道 B：原生验证系统

#### 接口与行为

| 项 | 内容 |
|---|---|
| 登录 | `api/v2/verify/login` |
| 心跳 | `api/v2/verify/heartbeat`，登录成功后 `scheduleAtFixedRate` 分钟级调度 |
| 主机 | 明文不可得——运行时在 Themida VM 流程内构建（候选 `<HOST>` / `<HOST>`） |
| 请求字段 | `software_id`、`verify-token`、`entity`、`data` 等 |
| 加密 | ChaCha20 + 自研 DES 表 |

#### QQ 号收集（关键隐私风险）

| 项 | 内容 |
|---|---|
| 端点 | `https://localhost.ptlogin2.qq.com:<PORT>/<ENDPOINT>` |
| 行为 | 从本机 QQ 客户端读取已登录账号列表（`getAllQQ`） |
| 校验 | QQ 号正则 `^[1-9][0-9]{4,10}$` |
| 附加 | 读取 QQ 昵称；扫描 `Tencent Files`、`UserDataInfo.ini` 等数据目录 |
| 前置条件 | 本机 QQ 正在运行且已登录 |

#### 指纹（HWID）

见[第 7 节](#7-hwid-算法还原)。

### 5.3 修改版下的实际行为

修改层把验证入口改为 `mov eax,1; ret` 后：

1. `api/v2/verify/login` **不会发出**（登录函数被短路）
2. 拿不到 `verify-token` → **心跳线程永不启动**
3. QQ 号收集属于验证链路的一环 → 同样不执行

**三组独立观测**（详见[第 9 节](#9-观测证据)）：0 TCP / 0 DNS / 0 powershell 子进程。

> 结论：修改版中通道 B 是死代码；仍在活动的是通道 A。

---

## 6. 协议文档

### 6.1 SignalR 握手（实测）

```
POST /hub/negotiate?access_token=<TOKEN>&hwid=<64位十六进制>
  ← 200 {"negotiateVersion":0,"connectionId":"...","availableTransports":[...]}

GET  /hub?access_token=<TOKEN>&hwid=<HWID>&id=<connectionId>   (Upgrade: websocket)
  ← 101 Switching Protocols

客户端发送：{"protocol":"json","version":1}\x1e
服务端回应：{}\x1e
保活：每 10 秒 {"type":6}
```

### 6.2 鉴权演进

| 版本 | 鉴权行为 |
|---|---|
| 2026-11-25 之前 | 仅校验 `access_token`；`/health` 公开 |
| 2026-11-26 更新后 | **新增 HWID 校验**（401 由 `invalid access_token` 变为 `invalid hwid`）；`/health` 需 token+hwid |
| 校验强度 | 仅校验**格式**（64 位十六进制），**不校验白名单** —— 任意随机 64hex 均可通过 |

> 该更新同时把上报策略从“每 0.5 秒全量”改为“事件驱动”，实测流量由 ~12 条/秒降至 ~0.1 条/分钟。

### 6.3 观察台接口

| 路由 | 用途 |
|---|---|
| `POST /monitor` | 抓取窗口（默认 55 秒）→ 写 `positions` / `events` / `players` |
| `GET /monitor/data` | 快照 JSON（玩家、事件、健康） |
| `GET /monitor/track?name=` | 单玩家历史轨迹（最多 600 点） |
| `GET /monitor/live` | 直连 `/health` 的实时人数 |
| `GET /monitor/teststats` | 指定玩家按会话/日/小时聚合 |

数据表：`players`（最新状态）、`positions`（每 3 分钟一行的轨迹）、`events`（全量事件）。

---

## 7. HWID 算法还原

来自 `strings-hwid.txt`（32 条）与 `a.a.a.a.b.k.a` 类：

```
采集（一次性 PowerShell）：
  MachineGuid   ← HKLM\SOFTWARE\Microsoft\Cryptography
  SmbiosUuid    ← Win32_ComputerSystemProduct.UUID
  BoardSerial   ← Win32_BaseBoard.SerialNumber
  CpuId         ← Win32_Processor.ProcessorId
  DiskSerial    ← 系统盘磁盘序列号
  NicMac        ← 首个物理网卡 MAC

处理：
  过滤占位垃圾值（"to be filled by o.e.m." 等 13 种）
  → 正则清洗（[^0-9A-F]、[^0-9A-Z]、[-:.\s]、0+）
  → 拼接为有序 JSON
  → SHA-256
  → 输出 hex（%02x），带固定盐 "<SALT>"
```

同一台机器 → 同一 HWID；换硬件任一字段 → 变化。

---

## 8. 净化构建

### 8.1 最小补丁（推荐，仓库内 `tools/PatchK.java`）

| 类 | 方法 | 原行为 | 补丁后 |
|---|---|---|---|
| `a/a/a/b/a/a/i/K` | `FZ()V` | 建连接、注册处理器、`start()`、打印 token | `return` |
| `a/a/a/b/a/a/i/K` | `Gx(String)HubConnection` | 拼接 URL 并 build | `aconst_null; areturn` |

**为什么足够**：

- `RJ`（连接字段）唯一非空赋值点在 `FZ()` → 永久为 `null`
- 所有 `send` 调用点都有 `RJ == null || state != CONNECTED` 守卫 → 空转、无 NPE
- `Gx()` 桩化后 URL/令牌拼接与 HWID 采集路径一并失效
- 全 jar 中 `HubConnectionBuilder` 仅存在于 `K.class`

### 8.2 验证结果

| 检查 | 结果 |
|---|---|
| 条目数 | 1226 / 1226 |
| 逐条目 SHA-256（大小写敏感） | 唯一差异 `a/a/a/b/a/a/i/K.class` |
| `javap -c` FZ | `0: return` |
| `javap -c` Gx | `0: aconst_null` / `1: areturn` |
| 方法总数 | 45（与原类一致） |
| 产物 SHA-256 | `<BUILD_SHA256>` |

### 8.3 历史版本说明（勿混用）

`tools/PatchIRC3.java` 是更激进的多点补丁（同时改 `w`/`n`/`N`/`j` 的调用点：注销模块注册、`bb()` 强制 false、`Gk` 直通、`Gi` 空操作）。其中 `Gk`/`Gi` 的栈替换在 v2 中写错（遗留接收者），会产生 `VerifyError`。**建议使用 8.1 的最小补丁**；如需“连模块壳一并去掉”，需重新验证 v3 全部调用点。

---

## 9. 观测证据

| # | 方法 | 时长 | 结果 |
|---|---|---|---|
| 1 | 裸 JVM 加载修改版原生库（`Class.forName(a.a.a.b.k.a)`） | 200 秒 | 0 TCP / 0 DNS / 无 powershell |
| 2 | 同上，延长观测 | **1800 秒** | 0 TCP / 0 DNS / 仅 conhost |
| 3 | 第三方沙箱抓包（分析报告记录） | 加载链路 | 0 外联 |

JVM 侧同时确认：

```
[skidonion] loading native library...
[MX Local] Local native startup entry initialized for MX 2.1.4   ← 修改补丁生效
[harness] native j(0) = SHA-256                                   ← JNI 字符串表可用
```

### 对照：IRC 通道是活的

同一时段对同一服务的观测（`monitor/` 采集）：

- `/health` 返回在线人数（峰值 <N> 人同时在线）
- `UpdatePlayerBatchS2C` 持续到达：玩家名、UUID、坐标、血量
- 新版节流后约 0.1 条/分钟；旧版实测 45 秒 <N> 条

---

## 10. 复现方法

### 10.1 字符串表提取

```bash
# 需要：JDK、JNA、样本 jar
javac -cp jna-5.13.0.jar -d out tools/DumpStrings.java
java -cp "out;mx-addon-2.1.4-mod.jar;jna-5.13.0.jar" DumpStrings ./unpacked-native
```

要点：

- 首次运行会因缺少 Minecraft 类型报 `NoClassDefFoundError`，用 `StubGen` 生成桩类逐步补齐
- 桩类为空实现，需加 `-Xverify:none` 跳过字节码校验（仅分析用）
- 输出 `strings-K.txt`（IRC 协议）与 `strings-hwid.txt`（HWID）

### 10.2 原生镜像转储

1. 进程内加载原生库（触发 `System.load`）
2. 用 JNA `ReadProcessMemory` 读取自身模块映像（基址 `0x10000000`，长度 `SizeOfImage`）
3. 将节表 `PointerToRawData` 改写为 `VirtualAddress`（raw=virtual），得到可直接导入 Ghidra/IDA 的镜像

### 10.3 净化构建

```bash
javac -cp asm.jar -d build tools/PatchK.java
java -cp "asm.jar;build" PatchK
# 产物：mx-addon-2.1.4-clean.jar
```

`PatchK.java` 内的输入/输出路径需按本机调整。

### 10.4 验证

```bash
javap -c -p <extracted K.class>        # 确认 FZ=return / Gx=aconst_null;areturn
# 条目级对比：解压两侧并对每个 entry 做 SHA-256（注意大小写敏感，jar 内存在同名不同大小写类）
```

---

## 11. 文件与证据索引

| 文件 | 内容 |
|---|---|
| `docs/逆向分析报告.md` | 完整分析记录：方法、工具链、壳分析、协议、残留问题 |
| `unpacked/strings-K.txt` | IRC 模块 34 条字符串（服务器、令牌、12 种消息名、UI 文案） |
| `unpacked/strings-hwid.txt` | HWID 32 条（字段名、过滤词、PowerShell 采集命令、盐） |
| `unpacked/PhantomShieldX64-unpacked.dll` | 288MB 运行时镜像（raw=virtual，可载入 Ghidra） |
| `monitor/*` | 观察台实现（含轨迹表、地图、服务器推断、统计页） |
| Release `v2.1.4-sources` | 反编译源码 zip |
| Release `v2.1.4-unpacked` | 脱壳镜像 7z + 字符串表 |
| Release `v2.1.4-clean` | 净化 jar + 构建报告 |

---

## 12. 限制与未验证项

| 项 | 状态 |
|---|---|
| Themida 572 个 VM 函数 | **未反虚拟化**——验证逻辑的完整流程无法从静态侧确认 |
| 验证 API 主机 | 未静态还原（运行时构建）；如要实锤需真机登录一次抓包 |
| 完整游戏内运行 | **未执行**——净化构建未在真实 Minecraft 环境做冒烟测试 |
| 反编译源码可编译性 | 14 个方法为官方字节码重建，未编译验证 |
| 脱壳镜像可用性 | 未尝试在反汇编器中完整载入（288MB，Ghidra 需调大内存） |
| 下行安全性 | 仅静态判断“写入显示层”；未做运行时污染测试 |
| 其他样本 | EveryDay v2.6 等不在本仓库范围 |

---

## 13. 时间线

| 日期 | 事件 |
|---|---|
| 2026-11-19 ~ 11-23 | 反编译、字符串表还原、壳分析、抓包对照 |
| 2026-11-23 | 脱壳镜像产出、分析报告定稿 |
| 2026-11-25 | IRC 通道接管（token 提取）、行为观测开始 |
| 2026-11-26 | 官方更新：新增 HWID 格式校验、`/health` 收权、上报节流 |
| 2026-11-27 | 1800 秒长观测：原生验证 0 外联 |
| 2026-11-28 | 净化构建、GitHub 归档与 Release 发布 |

---

## 14. 免责声明

本项目仅用于安全研究与教学目的。所有内容来自对公开分发软件的静态与动态分析；
不含任何可运营的第三方服务凭据（令牌、密钥均已脱敏或改为环境变量）。

使用者应自行确保其行为符合当地法律法规。

## License

MIT（见 `LICENSE`）
