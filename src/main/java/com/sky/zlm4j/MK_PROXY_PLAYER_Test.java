package com.sky.zlm4j;

import com.sky.zlm4j.callback.IMKNoReaderCallBack;
import com.sky.zlm4j.callback.IMKProxyPlayerCallBack;
import com.sky.zlm4j.callback.IMKStreamChangeCallBack;
import com.sky.zlm4j.config.MK_CONFIG;
import com.sky.zlm4j.config.MK_EVENTS;
import com.sky.zlm4j.core.ZLMApi;
import com.sky.zlm4j.structure.MK_INI;
import com.sky.zlm4j.structure.*;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import static com.sky.zlm4j.core.ZLMApi.*;

/**
 * MK_PROXY_PLAYER 独立测试类
 */
public class MK_PROXY_PLAYER_Test {

    public static void main(String[] args) {
        // 使用一个全局 Arena，整个程序生命周期
       try(Arena arena=Arena.ofConfined()) {
           // 1. 初始化环境
           MK_CONFIG mk_config = new MK_CONFIG(8, 1, 1, null, 0, 0, null, 0, null, null);
           mk_config.mk_env_init(mk_config);
           // 2. 配置服务器
           MK_INI mkIni = ZLMApi.mk_ini_default();
           mkIni.mk_ini_set_option("general.mediaServerId", "JMediaServer");
           mkIni.mk_ini_set_option("http.notFound", "<h1 style=\"text-align:center;\">Media Server V1.0 By LiDaoFu</h1>");
           mkIni.mk_ini_set_option_int("protocol.auto_close", 0);
           mkIni.mk_ini_set_option_int("general.streamNoneReaderDelayMS", 10000);
           mkIni.mk_ini_set_option_int("general.maxStreamWaitMS", 30000);
           mkIni.mk_ini_set_option_int("protocol.enable_ts", 1);
           mkIni.mk_ini_set_option_int("protocol.enable_hls", 1);
           mkIni.mk_ini_set_option_int("protocol.enable_fmp4", 1);
           mkIni.mk_ini_set_option_int("protocol.enable_rtsp", 1);
           mkIni.mk_ini_set_option_int("protocol.enable_rtmp", 1);
           mkIni.mk_ini_set_option_int("protocol.enable_mp4", 1);
           mkIni.mk_ini_set_option_int("protocol.enable_hls_fmp4", 1);
           mkIni.mk_ini_set_option_int("protocol.enable_audio", 1);
           mkIni.mk_ini_set_option_int("protocol.mp4_as_player", 1);
           mkIni.mk_ini_set_option_int("protocol.mp4_max_second", 3600);
           mkIni.mk_ini_set_option("http.rootPath", "D:/www");
           mkIni.mk_ini_set_option("protocol.mp4_save_path", "D:/www");
           mkIni.mk_ini_set_option("protocol.hls_save_path", "D:/www");
           mkIni.mk_ini_set_option_int("protocol.hls_demand", 0);
           mkIni.mk_ini_set_option_int("protocol.rtsp_demand", 0);
           mkIni.mk_ini_set_option_int("protocol.rtmp_demand", 0);
           mkIni.mk_ini_set_option_int("protocol.ts_demand", 0);
           mkIni.mk_ini_set_option_int("protocol.fmp4_demand", 0);

           // 3. 设置事件回调
           MK_EVENTS mkEvents = new MK_EVENTS();
           mkEvents.on_mk_media_changed = IMKStreamChangeCallBack.of((regist, mkMediaSource) -> {
               System.out.println("状态: " + (regist == 1 ? "注册" : "注销"));
               System.out.println("app: " + mkMediaSource.mk_media_source_get_app());
               System.out.println("stream: " + mkMediaSource.mk_media_source_get_stream());
           });

           mkEvents.on_mk_media_no_reader = IMKNoReaderCallBack.of((sender) -> {
               System.out.println("无人观看，关闭流");
               try {
                   sender.mk_media_source_close(true);
               } catch (Throwable e) {
                   e.printStackTrace();
               }
           });
           mkEvents.mk_events_listen();

           // 4. 启动服务器
           mk_http_server_start(7788, false);
           mk_rtsp_server_start(554, false);
           mk_rtmp_server_start(1935, false);
           mk_rtc_server_start(8000);

           // 5. 创建配置
           MK_INI option = ZLMApi.mk_ini_create();
           option.mk_ini_set_option_int("enable_mp4", 0);
           option.mk_ini_set_option_int("enable_audio", 0);
           option.mk_ini_set_option_int("enable_fmp4", 1);
           option.mk_ini_set_option_int("enable_ts", 1);
           option.mk_ini_set_option_int("enable_hls", 1);
           option.mk_ini_set_option_int("enable_rtsp", 1);
           option.mk_ini_set_option_int("enable_rtmp", 1);
           option.mk_ini_set_option_int("mp4_max_second", 3600);
           option.mk_ini_set_option_int("add_mute_audio", 0);
           option.mk_ini_set_option_int("auto_close", 0);

           // 6. 创建代理播放器 - 使用全局 Arena
           System.out.println("创建代理播放器...");
           MK_PROXY_PLAYER proxy = ZLMApi.mk_proxy_player_create2("__defaultVhost__", "live", "test_stream", option, arena);
           option.mk_ini_release();
           if (proxy == null) {
               System.err.println("代理播放器创建失败！");
               return;
           }

           // 7. 设置回调 - 使用全局 Arena
           IMKProxyPlayerCallBack onPlayResult = (pUser, err, what, sys_err) -> {
               if (err == 0) {
                   System.out.println("✅ 播放成功");
               } else {
                   System.out.println("❌ 播放失败: " + what);
               }
           };
           proxy.mk_proxy_player_set_on_play_result(onPlayResult, MemorySegment.NULL, null,arena);

           // 8. 设置关闭回调 - 注意不要立即释放
           IMKProxyPlayerCallBack onClose = (pUser, err, what, sys_err) -> {
               System.out.println("设置关闭回调");
               // 13. 再次查询
               int readerCount = proxy.mk_proxy_player_total_reader_count();
               System.out.println("最终读者数量: " + readerCount);


           };
           proxy.mk_proxy_player_set_on_close(onClose, MemorySegment.NULL,arena);

           // 9. 开始播放 - 使用全局 Arena
           String sourceUrl = "rtmp://liteavapp.qcloud.com/live/liteavdemoplayerstreamid";
           System.out.println("开始拉流: " + sourceUrl);
           proxy.mk_proxy_player_play(sourceUrl,arena);
           // 11. 查询读者数量（这个调用是安全的）
           int readerCount = proxy.mk_proxy_player_total_reader_count();
           System.out.println("当前读者数量: " + readerCount);
           try {
               Thread.sleep(60000);
           } catch (InterruptedException ex) {
               throw new RuntimeException(ex);
           }



           // 14. 清理
           mk_stop_all_server();
       }


    }


}