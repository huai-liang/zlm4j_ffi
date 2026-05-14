package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 播放rtsp/rtmp/http-flv/hls事件广播，通过该事件控制播放鉴权
 *
 * @author lidaofu
 * @since 2023/11/23
 **/
public interface IMKPlayCallBack {
    /**
     * 播放rtsp/rtmp/http-flv/hls事件广播，通过该事件控制播放鉴权
     *
     * @param url_info 播放url相关信息
     * @param invoker  执行invoker返回鉴权结果
     * @param sender   播放客户端相关信息
     * @see mk_auth_invoker_do
     */
    public void invoke(MemorySegment url_info, MemorySegment invoker, MemorySegment sender);
}
