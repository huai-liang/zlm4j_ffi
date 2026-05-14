package com.sky.zlm4j.Util;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public class ZLM_API {
    /**
     * 创建http[s]服务器
     *
     * @param port htt监听端口，推荐80，传入0则随机分配
     * @param ssl  是否为ssl类型服务器
     * @return 0:失败,非0:端口号
     */
    public static int mk_http_server_start(int port, boolean ssl) {
        try {
            return ((short) mk_http_server_start.invoke((short) port, ssl ? 1 : 0)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start HTTP server", e);
        }
    }
    /**
     * 创建rtsp[s]服务器
     *
     * @param port rtsp监听端口，推荐554，传入0则随机分配
     * @param ssl  是否为ssl类型服务器
     * @return 0:失败,非0:端口号
     */
    public static int mk_rtsp_server_start(int port, boolean ssl) {
        try {
            return ((short) mk_rtsp_server_start.invoke((short) port, ssl ? 1 : 0)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start RTSP server", e);
        }
    }

    /**
     * 创建rtmp[s]服务器
     *
     * @param port rtmp监听端口，推荐1935，传入0则随机分配
     * @param ssl  是否为ssl类型服务器
     * @return 0:失败,非0:端口号
     */
    public static int mk_rtmp_server_start(int port, boolean ssl) {
        try {
            return ((short) mk_rtmp_server_start.invoke((short) port, ssl ? 1 : 0)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start RTMP server", e);
        }
    }
    /**
     * 创建rtp服务器
     *
     * @param port rtp监听端口(包括udp/tcp)
     * @return 0:失败,非0:端口号
     */
    public static int mk_rtp_server_start(int port, boolean ssl) {
        try {
            return ((short) mk_rtp_server_start.invoke((short) port, ssl ? 1 : 0)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start RTMP server", e);
        }
    }
    /**
     * 创建rtp服务器
     *
     * @param port rtp监听端口(包括udp/tcp)
     * @return 0:失败,非0:端口号
     */
    public static int mk_rtp_server_start(int port) {
        try {
            return ((short) mk_rtp_server_start.invoke((short) port)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start RTP server", e);
        }
    }

    /**
     * 创建rtc服务器
     *
     * @param port rtc监听端口
     * @return 0:失败,非0:端口号
     */
    public static int mk_rtc_server_start(int port) {
        try {
            return ((short) mk_rtc_server_start.invoke((short) port)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start RTC server", e);
        }
    }

    /**
     * 创建websocket[s]信令服务器
     *
     * @param port websocket监听端口
     * @return 0:失败,非0:端口号
     */
    public static int mk_signaling_server_start(int port) {
        try {
            return ((short) mk_signaling_server_start.invoke((short) port)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start Signaling server", e);
        }
    }

    /**
     * 创建ice服务器
     *
     * @param port ice监听端口
     * @return 0:失败,非0:端口号
     */
    public static int mk_ice_server_start(int port) {
        try {
            return ((short) mk_ice_server_start.invoke((short) port)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start ICE server", e);
        }
    }

    /**
     * 创建srt服务器
     *
     * @param port srt监听端口
     * @return 0:失败,非0:端口号
     */
    public static int mk_srt_server_start(int port) {
        try {
            return ((short) mk_srt_server_start.invoke((short) port)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start SRT server", e);
        }
    }

    /**
     * 创建shell服务器
     *
     * @param port shell监听端口
     * @return 0:失败,非0:端口号
     */
    public static int mk_shell_server_start(int port) {
        try {
            return ((short) mk_shell_server_start.invoke((short) port)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start Shell server", e);
        }
    }

    public static void mk_stop_all_server() {
        try {
            mk_stop_all_server.invoke();
            System.out.println("All servers stopped");
        } catch (Throwable e) {
            throw new RuntimeException("Failed to stop servers", e);
        }
    }
}
