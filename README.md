

# zlm4j_FFI

[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

## 介绍

zlm4j_FFI 是一个基于 Java FFM API（Project Panama）实现的 ZLMediaKit 库调用方案。通过 Java 22+ 提供的 FFM 接口，可以实现对 ZLMediaKit 原生库的高效调用，让 Java 开发视频流媒体应用更加简单便捷。

相比传统的 JNA 调用方式，FFM API 提供更接近原生的性能表现，能够更直接地操作内存和调用 native 函数。

## 软件架构

- **JDK 版本**: JDK 22+ (推荐 JDK 25)
- **依赖库**: ZLMediaKit (原生动态库)
- **构建工具**: Maven

## 功能特性

- ✅ HTTP/RTSP/RTMP/RTC 服务器管理
- ✅ 媒体播放器 (MK_PLAYER)
- ✅ 代理播放器 (MK_PROXY_PLAYER)
- ✅ 媒体录制 (MP4/TS)
- ✅ 流媒体推流 (Pusher)
- ✅ RTP 服务器
- ✅ WebRTC 支持
- ✅ 完整的回调事件机制
- ✅ 跨平台支持 (Windows/Linux/macOS)

## 项目结构

```
src/main/java/com/sky/zlm4j/
├── core/                  # 核心 FFM 绑定
│   ├── InitEnv.java       # 库加载与环境初始化
│   └── ZLMediaKit.java   # ZLMediaKit C库函数绑定
├── structure/            # 数据结构封装
│   ├── MK_CONFIG.java   # 配置结构
│   ├── MK_EVENTS.java   # 事件回调结构
│   ├── MK_FRAME.java    # 帧数据结构
│   ├── MK_INI.java      # 配置文件操作
│   ├── MK_MEDIA.java    # 媒体源管理
│   ├── MK_PLAYER.java   # 播放器
│   ├── MK_PROXY_PLAYER.java  # 代理播放器
│   ├── MK_TRACK.java     # 音视频轨道
│   └── CodecArgs.java   # 编解码参数
├── callback/             # 回调接口定义 (60+ 回调接口)
│   ├── IMKPlayCallBack.java
│   ├── IMKPublishCallBack.java
│   └── ...
└── Util/                 # 工具类
    ├── Util.java
    └── ZLM_API.java
```

## 快速开始

### 环境要求

- JDK 22 或更高版本
- ZLMediaKit 动态库 (项目已内置各平台预编译库)

### 基础用法

```java
public class QuickStart {
    public static void main(String[] args) throws Throwable {
        // 1. 初始化环境
        MK_CONFIG.mk_env_init(8, 1, 1, null, 0, 0, null, 0, null, null);
        
        // 2. 启动 RTMP 服务器
        ZLM_API.mk_rtmp_server_start(1935, false);
        
        // 3. 创建代理播放器
        MK_INI option = MK_INI.mk_ini_default();
        option.setInt("enable_rtmp", 1);
        option.setInt("enable_hls", 1);
        
        try (MK_PROXY_PLAYER proxy = MK_PROXY_PLAYER.mk_proxy_player_create2(
                "__defaultVhost__", "live", "test_stream", option)) {
            
            // 设置播放结果回调
            proxy.mk_proxy_player_set_on_play_result((ptr, code, url, time) -> {
                if (code == 0) {
                    System.out.println("播放成功: rtmp://localhost:1935/live/test_stream");
                }
            }, MemorySegment.NULL, null);
            
            // 开始拉取远程流
            proxy.mk_proxy_player_play("rtsp://example.com/live/stream");
            
            // 保持运行
            Thread.sleep(60000L);
        }
        
        ZLM_API.mk_stop_all_server();
    }
}
```

### 创建媒体源

```java
// 创建媒体源并推送 H264 视频
MK_MEDIA media = MK_MEDIA.mk_media_create("__defaultVhost__", "live", "stream", 0, 1, 0);
media.mk_media_init_video(27, 1920, 1080, 25, 2000000);  // H.265, 1080p, 25fps
media.mk_media_init_audio(1, 48000, 2, 16);               // AAC, 48kHz, stereo
media.mk_media_init_complete();

// 输入 H264 数据
media.mk_media_input_h264(h264Data, dataLen, dts, pts);
```

### 播放远程流

```java
try (MK_PLAYER player = MK_PLAYER.mk_player_create()) {
    player.setOption("rtmp_type", "play");
    player.setOption("first_key_frame", "1");
    player.play("rtsp://localhost:554/live/stream");
    
    // 等待播放完成
    Thread.sleep(30000L);
}
```

## 配置说明

### 服务器配置

```java
MK_INI config = MK_INI.mk_ini_create();
config.set("general.mediaServerId", "JMediaServer");
config.setInt("protocol.enable_rtmp", 1);
config.setInt("protocol.enable_rtsp", 1);
config.setInt("protocol.enable_hls", 1);
config.setInt("protocol.enable_mp4", 1);
config.setInt("protocol.auto_close", 0);
```

### 播放器配置

```java
player.setOption("rtmp_type", "play");
player.setOption("enable_tc", "1");
player.setOption("auto_check", "1");
player.setOption("timeout", "10000");
```

## 回调事件

项目提供了丰富的回调接口来处理各种事件：

```java
MK_EVENTS events = new MK_EVENTS();

// 流注册/注销回调
events.on_mk_media_changed = (regist, sender) -> {
    System.out.println("媒体变更: " + sender);
};

// 无人观看回调
events.on_mk_media_no_reader = sender -> {
    System.out.println("无人观看，关闭流");
    ZLMediaKit.mk_media_source_close.invoke(sender, 1);
};

// 播放事件回调
events.on_mk_media_play = (sender, results) -> {
    System.out.println("播放回调");
};

events.mk_events_listen();
```

## 贡献者

- [ZLMediaKit](https://github.com/ZLMediaKit/ZLMediaKit) - 核心流媒体库
- [zlm4j](https://gitee.com/aizuda/zlm4j) - 参考项目

## 许可协议

本项目基于 MIT 协议开源，欢迎社区贡献与改进。

## 相关资源

- [ZLMediaKit 官方文档](https://github.com/ZLMediaKit/ZLMediaKit)
- [Java FFM API 文档](https://docs.oracle.com/en/java/javase/22/docs/api/java.base/java/lang/foreign/package-summary.html)