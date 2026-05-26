package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_FRAME;
import com.sky.zlm4j.structure.MK_MEDIA_INFO;
import com.sky.zlm4j.structure.MK_PUBLISH_AUTH_INVOKER;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.MemorySegment;

/**
 * 收到rtsp/rtmp推流事件广播，通过该事件控制推流鉴权
 *
 * @author lidaofu
 * @since 2023/11/23
 **/
@CallbackMeta(value = "PUBLISH", returnType = void.class)
public interface IMKPublishCallBack extends BaseCallBack  {
    /**
     * 收到rtsp/rtmp推流事件广播，通过该事件控制推流鉴权
     *
     * @param url_info 推流url相关信息
     * @param invoker  执行invoker返回鉴权结果
     * @param sender   该tcp客户端相关信息
     * @see mk_publish_auth_invoker_do
     */
     void invokeExact(MemorySegment url_info, MemorySegment invoker, MemorySegment sender);



    static IMKPublishCallBack of(AdapterFunction adapter) {
        return ( url_info,invoker,sender) ->
                adapter.accept(new MK_MEDIA_INFO(url_info),new MK_PUBLISH_AUTH_INVOKER(invoker),new  MK_SOCK_INFO(sender));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MK_MEDIA_INFO url_info, MK_PUBLISH_AUTH_INVOKER invoker, MK_SOCK_INFO sender) ;
    }


}
