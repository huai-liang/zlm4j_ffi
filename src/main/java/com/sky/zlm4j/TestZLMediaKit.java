//package com.sky.zlm4j;
//
//import com.sky.zlm4j.na.*;
//import java.lang.foreign.*;
//
//import static com.sky.zlm4j.core.Init_Env.loadLibrary;
//import static com.sky.zlm4j.na.mk_common_h.mk_env_init;
//
//public class TestZLMediaKit {
//
//    static {
//        // 根据你的实际情况修改路径
//        loadLibrary();
//    }
//
//    public static void main(String[] args) throws Exception {
//        System.out.println("Starting ZLMediaKit...");
//
//        try (Arena arena = Arena.ofConfined()) {
//            // 初始化配置
//            MemorySegment cfg = mk_config.allocate(arena);
//            mk_config.thread_num(cfg, 2);
//            mk_config.log_level(cfg, 0);
//            mk_config.log_mask(cfg, 3);
//            mk_config.log_file_path(cfg, arena.allocateFrom("./log"));
//            mk_config.log_file_days(cfg, 7);
//            mk_config.ini_is_path(cfg, 0);
//            mk_config.ini(cfg, MemorySegment.NULL);
//            mk_config.ssl_is_path(cfg, 0);
//            mk_config.ssl(cfg, MemorySegment.NULL);
//            mk_config.ssl_pwd(cfg, MemorySegment.NULL);
//
//            // 初始化环境
//            mk_env_init(cfg);
//
//            // 启动 HTTP 服务器
//            short httpPort = mk_common_h.mk_http_server_start((short)8080, 0);
//            System.out.println("HTTP Server started on port: " + httpPort);
//
//            // 启动 RTSP 服务器
//            short rtspPort = mk_common_h.mk_rtsp_server_start((short)8554, 0);
//            System.out.println("RTSP Server started on port: " + rtspPort);
//
//            System.out.println("All servers started. Press Enter to stop...");
//            //System.in.read();
//
//            // 停止服务器
//            mk_common_h.mk_stop_all_server.makeInvoker().apply();
//            System.out.println("Servers stopped.");
//        }
//    }
//}