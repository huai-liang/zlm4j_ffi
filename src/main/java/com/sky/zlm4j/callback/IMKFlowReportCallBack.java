package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 停止rtsp/rtmp/http-flv会话后流量汇报事件广播
 */
public interface IMKFlowReportCallBack {
    /**
     * 停止rtsp/rtmp/http-flv会话后流量汇报事件广播
     * @param url_info 播放url相关信息
     * @param total_bytes 耗费上下行总流量，单位字节数
     * @param total_seconds 本次tcp会话时长，单位秒
     * @param is_player 客户端是否为播放器
     */
    void invokeExact(MemorySegment url_info, long total_bytes, long total_seconds, int is_player, MemorySegment sender) throws Throwable;
}