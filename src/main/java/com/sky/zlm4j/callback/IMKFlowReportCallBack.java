package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_BUFFER;
import com.sky.zlm4j.structure.MK_MEDIA_INFO;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.MemorySegment;

/**
 * 停止rtsp/rtmp/http-flv会话后流量汇报事件广播
 */
@CallbackMeta(value = "FLOW_REPORT", returnType = void.class)
public interface IMKFlowReportCallBack {
    /**
     * 停止rtsp/rtmp/http-flv会话后流量汇报事件广播
     * @param url_info 播放url相关信息
     * @param total_bytes 耗费上下行总流量，单位字节数
     * @param total_seconds 本次tcp会话时长，单位秒
     * @param is_player 客户端是否为播放器
     */
    void invokeExact(MemorySegment url_info, long total_bytes, long total_seconds, int is_player, MemorySegment sender) ;

    static IMKFlowReportCallBack of(AdapterFunction adapter) {
        return (url_info,total_bytes,total_seconds,is_player, sender) ->
                adapter.accept(new MK_MEDIA_INFO(url_info),total_bytes,total_seconds,is_player,new MK_SOCK_INFO(sender));
    }
    @FunctionalInterface
    interface AdapterFunction {
        void accept(MK_MEDIA_INFO url_info, long total_bytes, long total_seconds, int is_player, MK_SOCK_INFO sender) ;
    }

}