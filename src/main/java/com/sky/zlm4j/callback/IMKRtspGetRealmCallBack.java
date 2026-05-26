package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_MEDIA_INFO;
import com.sky.zlm4j.structure.MK_RTSP_AUTH_INVOKER;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;

/**
 * 该rtsp流是否需要认证？是的话调用invoker并传入realm,否则传入空的realm
 */
@CallbackMeta(value = "RTSP_GET_REALM", returnType = void.class)
public interface IMKRtspGetRealmCallBack {
    /**
     * 该rtsp流是否需要认证？是的话调用invoker并传入realm,否则传入空的realm
     * @param url_info 请求rtsp url相关信息
     * @param invoker 执行invoker返回是否需要rtsp专属认证
     * @param sender rtsp客户端相关信息
     */
     void invokeExact(MemorySegment url_info, MemorySegment realm, MemorySegment user_name, int must_no_encrypt, MemorySegment invoker, MemorySegment sender);


    static IMKRtspGetRealmCallBack of(AdapterFunction adapter) {
        return ( url_info,realm,user_name,must_no_encrypt,invoker,sender) ->
                adapter.accept(new MK_MEDIA_INFO(url_info),readCString(realm),readCString(user_name),must_no_encrypt,new MK_RTSP_AUTH_INVOKER(invoker),new MK_SOCK_INFO(sender));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MK_MEDIA_INFO url_info, String realm, String user_name, int must_no_encrypt, MK_RTSP_AUTH_INVOKER invoker, MK_SOCK_INFO sender) ;
    }



}
