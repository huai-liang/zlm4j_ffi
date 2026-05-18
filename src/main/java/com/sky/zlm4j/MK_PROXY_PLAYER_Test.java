package com.sky.zlm4j;

import com.sky.zlm4j.callback.IMKProxyPlayerCallBack;
import com.sky.zlm4j.callback.adapter.AdapterStreamChangeCallback;
import com.sky.zlm4j.structure.*;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.ZLM_API.*;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * MK_PROXY_PLAYER 独立测试类
 */
public class MK_PROXY_PLAYER_Test {
    static void main(String[] args) throws Throwable {
        // 1. 初始化环境
        //MK_CONFIG.mk_env_init2(8, 1, 1, null, 0, 0, null, 0, null, null);
        MK_CONFIG.mk_env_init2(8, 1, 1, null, 0, 0, null, 0, null, null);
        // 2. 启动 RTMP 服务器
        MK_INI mkIni = MK_INI.mk_ini_default();
        mkIni.mk_ini_set_option("general.mediaServerId", "JMediaServer");
        mkIni.mk_ini_set_option( "http.notFound", "<h1 style=\"text-align:center;\">Media Server V1.0 By LiDaoFu</h1>");
        mkIni.mk_ini_set_option_int( "protocol.auto_close", 0);
        mkIni.mk_ini_set_option_int( "general.streamNoneReaderDelayMS", 30000);
        mkIni.mk_ini_set_option_int("general.maxStreamWaitMS", 30000);
        mkIni.mk_ini_set_option_int( "protocol.enable_ts", 1);
        mkIni.mk_ini_set_option_int("protocol.enable_hls", 1);
        mkIni.mk_ini_set_option_int("protocol.enable_fmp4", 1);
        mkIni.mk_ini_set_option_int("protocol.enable_rtsp", 1);
        mkIni.mk_ini_set_option_int("protocol.enable_rtmp", 1);
        mkIni.mk_ini_set_option_int("protocol.enable_mp4", 1);
        mkIni.mk_ini_set_option_int("protocol.enable_hls_fmp4", 1);
        mkIni.mk_ini_set_option_int("protocol.enable_audio", 1);
        mkIni.mk_ini_set_option_int("protocol.mp4_as_player", 1);
        mkIni.mk_ini_set_option_int("protocol.mp4_max_second", 3600);
        mkIni.mk_ini_set_option( "http.rootPath", "D:/www");
        mkIni.mk_ini_set_option("protocol.mp4_save_path", "D:/www");
        mkIni.mk_ini_set_option("protocol.hls_save_path", "D:/www");
        mkIni.mk_ini_set_option_int( "protocol.hls_demand", 0);
        mkIni.mk_ini_set_option_int("protocol.rtsp_demand", 0);
        mkIni.mk_ini_set_option_int("protocol.rtmp_demand", 0);
        mkIni.mk_ini_set_option_int("protocol.ts_demand", 0);
        mkIni.mk_ini_set_option_int("protocol.fmp4_demand", 0);
        System.out.println(mkIni.dumpString());
        MK_EVENTS mkEvents =new MK_EVENTS();
//        mkEvents.on_mk_media_changed = (regist, sender) -> {
//            System.out.println("这里是流改变回调通知:" + regist);
//            MK_MEDIA_SOURCE mkMediaSource = MK_MEDIA_SOURCE.of(sender);
//            System.out.println("状态: " + (regist==1 ? "注册" : "注销"));
//            System.out.println("app: " +  mkMediaSource.mk_media_source_get_app());
//            System.out.println("vhost: " +  mkMediaSource.mk_media_source_get_vhost());
//            System.out.println("stream: " +  mkMediaSource.mk_media_source_get_stream());
//            System.out.println("schema: " +mkMediaSource.mk_media_source_get_schema());
//        };
        mkEvents.on_mk_media_changed=new AdapterStreamChangeCallback() {
            @Override
            public void onStreamChange(int regist, MK_MEDIA_SOURCE mkMediaSource) throws Throwable {
                System.out.println("状态: " + (regist==1 ? "注册" : "注销"));
                System.out.println("app: " +  mkMediaSource.mk_media_source_get_app());
                System.out.println("vhost: " +  mkMediaSource.mk_media_source_get_vhost());
                System.out.println("stream: " +  mkMediaSource.mk_media_source_get_stream());
                System.out.println("schema: " +mkMediaSource.mk_media_source_get_schema());
            }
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
        MK_INI option = MK_INI.mk_ini_create();
        option.mk_ini_set_option_int( "enable_mp4", 0);
        option.mk_ini_set_option_int( "enable_audio", 0);
        option.mk_ini_set_option_int( "enable_fmp4", 1);
        option.mk_ini_set_option_int( "enable_ts", 1);
        option.mk_ini_set_option_int( "enable_hls", 1);
        option.mk_ini_set_option_int( "enable_rtsp", 1);
        option.mk_ini_set_option_int( "enable_rtmp", 1);
        option.mk_ini_set_option_int( "mp4_max_second", 3600);
        option.mk_ini_set_option_int( "add_mute_audio", 0);
        option.mk_ini_set_option_int( "auto_close", 0);  // 改为 0
        System.out.println(option.dumpString());
        // 创建代理播放器，将远程 RTSP 流转为本地流
        MK_PROXY_PLAYER proxy = MK_PROXY_PLAYER.mk_proxy_player_create2("__defaultVhost__","live","test_stream",option );
        IMKProxyPlayerCallBack imkProxyPlayerCallBack = ( pUser,  err,  what,  sys_err)-> {
            if (err == 0){
                System.out.println("代理播放成功");
            }else{
                System.out.println("代理播放失败："+what);
            }
        };
        // 设置播放成功回调
        proxy.mk_proxy_player_set_on_play_result(imkProxyPlayerCallBack,MemorySegment.NULL,null);
        IMKProxyPlayerCallBack imkProxyPlayerCallBack1=( pUser,  err,  what,  sys_err) -> {
            System.out.println("🔴 拉流连接已关闭 ");
            proxy.mk_proxy_player_release();
        };
        // 设置关闭回调
        proxy.mk_proxy_player_set_on_close(imkProxyPlayerCallBack1,MemorySegment.NULL);

        // 开始拉取远程 RTSP 流
        String sourceUrl = "rtmp://liteavapp.qcloud.com/live/liteavdemoplayerstreamid";
        proxy.mk_proxy_player_play(sourceUrl);
        // 模拟程序运行 60 秒
        Thread.sleep(60000L);

        // 查看统计信息
        System.out.println("读者数量: " + proxy.mk_proxy_player_total_reader_count());
        mk_stop_all_server();

    }





}