package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_AUTH_INVOKER;
import com.sky.zlm4j.structure.MK_FRAME;
import com.sky.zlm4j.structure.MK_MEDIA_INFO;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.MemorySegment;

/**
 * 播放rtsp/rtmp/http-flv/hls事件广播，通过该事件控制播放鉴权
 *
 * @author lidaofu
 * @since 2023/11/23
 **/
@CallbackMeta(value = "PLAY", returnType = void.class)
public interface IMKPlayCallBack {
    /**
     * 播放rtsp/rtmp/http-flv/hls事件广播，通过该事件控制播放鉴权
     *
     * @param url_info 播放url相关信息
     * @param invoker  执行invoker返回鉴权结果
     * @param sender   播放客户端相关信息
     * @see mk_auth_invoker_do
     */
     void invoke(MemorySegment url_info, MemorySegment invoker, MemorySegment sender);



    static IMKPlayCallBack of(AdapterFunction adapter) {
        return ( url_info,invoker,sender) ->
                adapter.accept(MK_MEDIA_INFO.of(url_info),MK_AUTH_INVOKER.of(invoker) ,MK_SOCK_INFO.of(sender));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MK_MEDIA_INFO url_info, MK_AUTH_INVOKER invoker, MK_SOCK_INFO sender) ;
    }




}
