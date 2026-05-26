


让我基于提供的CODE MAP信息来优化这份README。我注意到原始README已经相当完整，我将对一些细节进行调整和补充。

# zlm4j_FFI

[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

## 介绍

zlm4j_FFI 是一个基于 Java FFM API（Project Panama）实现的 ZLMediaKit 库调用方案。通过 Java 22+ 提供的 FFM 接口，可以实现对 ZLMediaKit 原生库的高效调用，让 Java 开发视频流媒体应用更加简单便捷。

相比传统的 JNA 调用方式，FFM API 提供更接近原生的性能表现，能够更直接地操作内存和调用 native 函数。

## 软件架构

| 组件 | 说明 |
|------|------|
| **JDK 版本** | JDK 22+（推荐 JDK 25） |
| **依赖库** | ZLMediaKit（原生动静态库） |
| **构建工具** | Maven |

## 功能特性

- ✅ HTTP/RTSP/RTMP/RTC 服务器管理
- ✅ 媒体播放器（MK_PLAYER）
- ✅ 代理播放器（MK_PROXY_PLAYER）
- ✅ 媒体录制（MP4/TS）
- ✅ 流媒体推流（Pusher）
- ✅ RTP 服务器
- ✅ WebRTC 支持
- ✅ 完整的回调事件机制（60+ 回调接口）
- ✅ 跨平台支持（Windows/Linux/macOS）

## 项目结构

```
src/main/java/com/sky/zlm4j/
├── core/                      # 核心 FFM 绑定
│   ├── InitEnv.java           # 库加载与环境初始化
│   ├── ZLMApi.java           # ZLMediaKit API 封装
│   └── ZLMediaKit.java       # ZLMediaKit C库函数绑定
├── structure/                # 数据结构封装
│   ├── MK_CONFIG.java        # 配置结构
│   ├── MK_EVENTS.java        # 事件回调结构
│   ├── MK_FRAME.java        # 帧数据结构
│   ├── MK_INI.java          # 配置文件操作
│   ├── MK_MEDIA.java        # 媒体源管理
│   ├── MK_PLAYER.java       # 播放器
│   ├── MK_PROXY_PLAYER.java # 代理播放器
│   ├── MK_TRACK.java        # 音视频轨道
│   └── CodecArgs.java       # 编解码参数
├── callback/                 # 回调接口定义（60+）
│   ├── IMKPlayCallBack.java
│   ├── IMKPublishCallBack.java
│   └── ...
├── config/
│   └── MK_EVENTS.java       # 全局事件配置
├── Util/
│   └── Util.java           # 工具类
└── WebRTCController.java  # WebRTC 控制器
```

## 快速开始

### 环境要求

- JDK 22 或更高版本
- ZLMediaKit 动态库（项目已内置各平台预编译库）

### 引入依赖

```xml