# 运动世界校园 APK 逆向分析工程

> **分析引擎**: DeepSeek-V4 + Claude Code (Anthropic Opus 4.7)
> **分析日期**: 2026-05-17 ~ 2026-05-18
> **APK 版本**: 7.2.70 (APKPure)

## 项目背景

对"运动世界校园"Android 应用进行全量逆向工程，研究其跑步检测逻辑、反作弊机制和人脸抽查系统，评估刷跑的可行性。

## 目录结构

```
sport_world/
├── README.md                       # 项目总览
├── ANALYSIS_REPORT.md              # 详细分析报告
├── .gitignore
│
├── 00_original/                    # 原始 APK
│   └── 运动世界校园_7.2.70_APKPure.apk  (570MB)
│
├── 01_unpacked/                    # APK 解包内容
│   ├── classes.dex                 # 壳 DEX（67KB, NIS 加密负载入口）
│   ├── AndroidManifest.xml         # 清单文件（含包名/权限/组件）
│   ├── lib/arm64-v8a/              # ARM64 Native 库
│   │   └── libnesec.so             # 网易易盾 NIS v7.6.1_817
│   ├── lib/armeabi-v7a/            # ARM32 Native 库
│   └── assets/                     # 资源文件
│
├── 02_decrypted_dex/               # 脱壳后的 9 个 DEX（总计 81MB）
│   ├── classes.dex  ~ classes9.dex
│
├── 03_decompiled/                  # jadx 反编译输出
│   └── sources/                    # 38739 个 Java/Kotlin 源文件 (292MB)
│
├── 04_native_analysis/             # SO 层分析
│   ├── ghidra_project/             # Ghidra v12.1 项目
│   │   └── NIS_Analysis.gpr        # libnesec.so 分析
│   └── ghidra_scripts/             # Ghidra Java 脚本
│       ├── NisFindJNI.java         # 定位 JNI 函数注册
│       └── NisExportFuncs.java     # 导出函数分析
│
└── tools/                          # 辅助脚本
    ├── find_jni.py                 # Python JNI 匹配工具
    └── FindJNI.java                # Java 版 JNI 匹配工具
```

## 关键数据

| 指标 | 值 |
|------|-----|
| 原始 APK 大小 | 570 MB |
| 脱壳后 DEX 总大小 | 81 MB |
| 反编译 Java 文件数 | 38,739 个 |
| 反编译源码总大小 | 292 MB |
| 网易易盾版本 | NIS v7.6.1_817 |
| 壳 DEX 大小 | 67 KB（加密负载入口） |
| Native 库架构 | arm64-v8a + armeabi-v7a |

## 逆向流程

```text
APK 解包 (unzip)
  → 识别 NIS 加固（壳 DEX 仅 67KB, libnesec.so）
  → DEX Header 解析 → 定位加密负载边界（偏移 0x10710）
  → 运行时脱壳 → 9 个解密 DEX (81MB)
  → jadx 全量反编译 → 38,739 个 Java 文件
  → Ghidra 离线分析 libnesec.so（受限于加密符号表）
  → 源码级分析跑步检测/反作弊/人脸验证逻辑
```

## 技术栈分析

- **加固**: 网易易盾 NIS v7.6.1_817（DEX 加密 + SO 保护）
- **框架**: Kotlin + Flutter 混合架构
- **架构**: MVP/MVI (Contract-Presenter-ViewModel)
- **地图**: 高德地图 SDK（GCJ-02 坐标系）
- **定位**: AMapLocationClient（5 秒间隔）
- **人脸**: 商汤 SenseTime + 支付宝人脸 SDK
- **蓝牙**: XBeacon BLE 信标系统
- **网络**: Retrofit + OkHttp，数据签名 + AES JNI 加密
- **存储**: Room 数据库（轨迹点、分段分析、蓝牙记录、人脸记录）
- **反作弊**: 多层 SIM 检测 + Native 点有效性和验证 + DeepKnow 会话证明

## 分析成果

详见 [ANALYSIS_REPORT.md](ANALYSIS_REPORT.md)，核心发现包括：

1. **GPS 采集**: 高德 SDK，5 秒间隔，4 层模拟检测（含 Native JNI 验证）
2. **步频采集**: 3 传感器融合（计步器+步检测器+加速度计），每秒采样
3. **BLE 信标**: XBeacon 系统，Major 值匹配机构，JNI 加密上传
4. **人脸抽查**: 服务端配置 `enable` 开关，跑步中随机触发+终点验证
5. **分段分析**: 每 10 秒采样，检测配速/步频异常，标记代步工具
6. **上传保护**: 双阶段（OSS + 服务端），`SignCode` 签名 + `SWAesUtils` JNI 加密
7. **刷跑核心障碍**: Native 层请求签名和 GPS 点有效性验证

## 工具清单

| 工具 | 用途 |
|------|------|
| jadx v1.5.3 | DEX → Java 反编译 |
| Ghidra v12.1 | libnesec.so 静态分析 |
| zsh/unzip | APK 解包 |
| DEX Header 解析 | 壳分析、加密边界定位 |
| Frida (待用) | 动态 Hook 验证 |

---

*本分析仅供逆向工程研究和教育目的。*
