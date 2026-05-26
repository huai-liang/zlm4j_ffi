package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_MEDIA_INFO;
import com.sky.zlm4j.structure.MK_RTSP_AUTH_INVOKER;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;

/**
 * 请求认证用户密码事件，user_name为用户名，must_no_encrypt如果为true，则必须提供明文密码(因为此时是base64认证方式),否则会导致认证失败
 */
@CallbackMeta(value = "RTSP_AUTH", returnType = void.class)
public interface IMKRtspAuthCallBack {
    /**
     * 请求认证用户密码事件，user_name为用户名，must_no_encrypt如果为true，则必须提供明文密码(因为此时是base64认证方式),否则会导致认证失败
     * 获取到密码后请调用invoker并输入对应类型的密码和密码类型，invoker执行时会匹配密码
     *
     * @param url_info        请求rtsp url相关信息
     * @param realm           rtsp认证realm
     * @param user_name       rtsp认证用户名
     * @param must_no_encrypt 如果为true，则必须提供明文密码(因为此时是base64认证方式),否则会导致认证失败
     * @param invoker         执行invoker返回rtsp专属认证的密码
     * @param sender          rtsp客户端信息
     */
     void invokeExact(MemorySegment url_info, MemorySegment realm, MemorySegment user_name, int must_no_encrypt, MemorySegment invoker, MemorySegment sender);



    static IMKRtspAuthCallBack of(AdapterFunction adapter) {
        return ( url_info,realm,user_name,must_no_encrypt,invoker,sender) ->
                adapter.accept(new MK_MEDIA_INFO(url_info),readCString(realm),readCString(user_name),must_no_encrypt,new MK_RTSP_AUTH_INVOKER(invoker),new MK_SOCK_INFO(sender));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MK_MEDIA_INFO url_info, String realm, String user_name, int must_no_encrypt, MK_RTSP_AUTH_INVOKER invoker, MK_SOCK_INFO sender) ;
    }


}
