# zlm4j_FFI

#### 介绍
用Java FFM API(Project Panama)，完成对ZLMediaKit 库调用，让java对视频开发更简单
java22 对ffm api的完善，让本项目接近原生调用，远高于jna

#### 软件架构
jdk25

#### 使用说明

```

/**
 * MK_PROXY_PLAYER 独立测试类
 */
public class MK_PROXY_PLAYER_Test {
    static void main(String[] args) throws Throwable {
        // 1. 初始化环境
        //MK_CONFIG.mk_env_init2(8, 1, 1, null, 0, 0, null, 0, null, null);
        MK_CONFIG.mk_env_init(8, 1, 1, null, 0, 0, null, 0, null, null);
        // 2. 启动 RTMP 服务器
        MK_INI mkIni = MK_INI.mk_ini_create();
        mkIni.set("general.mediaServerId", "JMediaServer");
        mkIni.set( "http.notFound", "<h1 style=\"text-align:center;\">Media Server V1.0 By LiDaoFu</h1>");
        mkIni.setInt( "protocol.auto_close", 0);
        mkIni.setInt( "general.streamNoneReaderDelayMS", 30000);
        mkIni.setInt("general.maxStreamWaitMS", 30000);
        mkIni.setInt( "protocol.enable_ts", 1);
        mkIni.setInt("protocol.enable_hls", 1);
        mkIni.setInt("protocol.enable_fmp4", 1);
        mkIni.setInt("protocol.enable_rtsp", 1);
        mkIni.setInt("protocol.enable_rtmp", 1);
        mkIni.setInt("protocol.enable_mp4", 1);
        mkIni.setInt("protocol.enable_hls_fmp4", 1);
        mkIni.setInt("protocol.enable_audio", 1);
        mkIni.setInt("protocol.mp4_as_player", 1);
        mkIni.setInt("protocol.mp4_max_second", 3600);
        mkIni.set( "http.rootPath", "D:/www");
        mkIni.set("protocol.mp4_save_path", "D:/www");
        mkIni.set("protocol.hls_save_path", "D:/www");
        mkIni.setInt( "protocol.hls_demand", 0);
        mkIni.setInt("protocol.rtsp_demand", 0);
        mkIni.setInt("protocol.rtmp_demand", 0);
        mkIni.setInt("protocol.ts_demand", 0);
        mkIni.setInt("protocol.fmp4_demand", 0);
        MK_EVENTS mkEvents=new MK_EVENTS();
        mkEvents.on_mk_media_changed = (regist, sender) -> {
            System.out.println("这里是流改变回调通知:" + regist);
            System.out.println("app:" + mk_media_source_get_app.invoke(sender));
            System.out.println("stream:" + mk_media_source_get_stream.invoke(sender));
            System.out.println("schema:" + mk_media_source_get_schema.invoke(sender));
        };
        //无人观看回调
        mkEvents.on_mk_media_no_reader = sender -> {
            System.out.println("这里是无人观看回调通知");
            mk_media_source_close.invoke(sender, 1);
        };
        mkEvents.mk_events_listen();
        mk_http_server_start(7788,false);
        mk_rtsp_server_start(554,false);
        mk_rtmp_server_start(1935,false);
        mk_rtc_server_start(8000);
        MK_INI option = MK_INI.mk_ini_default();
        option.setInt( "enable_mp4", 0);
        option.setInt( "enable_audio", 0);
        option.setInt( "enable_fmp4", 0);
        option.setInt( "enable_ts", 0);
        option.setInt( "enable_hls", 0);
        option.setInt( "enable_rtsp", 1);
        option.setInt( "enable_rtmp", 1);
        option.setInt( "mp4_max_second", 3600);
        option.setInt( "add_mute_audio", 0);
        option.setInt( "auto_close", 0);  // 改为 0
        // 创建代理播放器，将远程 RTSP 流转为本地流
        try (MK_PROXY_PLAYER proxy = MK_PROXY_PLAYER.mk_proxy_player_create2("__defaultVhost__","live","test_stream",option )) {
            // 设置播放成功回调
            proxy.mk_proxy_player_set_on_play_result((ptr, code, url, time) -> {
                if (code == 0) {
                    System.out.println("  本地流地址: rtmp://localhost:1935/live/test_stream");
                } else {
                    System.err.println("❌ 拉流失败，错误码: " + code);
                }
            },MemorySegment.NULL,null);

            // 设置关闭回调
            proxy.mk_proxy_player_set_on_close((ptr, code, url, time) -> {
                System.out.println("🔴 拉流连接已关闭，错误码: " + code);
            },MemorySegment.NULL,null);

            // 开始拉取远程 RTSP 流
            String sourceUrl = "rtmp://liteavapp.qcloud.com/live/liteavdemoplayerstreamid";
            proxy.mk_proxy_player_play(sourceUrl);

            // 模拟程序运行 60 秒
            Thread.sleep(60000L);
            proxy.close();

            // 查看统计信息
            System.out.println("读者数量: " + proxy.mk_proxy_player_total_reader_count());
            mk_stop_all_server.invoke();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
```


#### 感谢

- https://gitee.com/aizuda/zlm4j
- 
- https://github.com/ZLMediaKit/ZLMediaKit


