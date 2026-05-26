package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_AUTH_INVOKER;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;

/**
 * shell登录鉴权
 *
 * @author lidaofu
 * @since 2023/11/23
 **/
@CallbackMeta(value = "SHELL_LOGIN", returnType = void.class)
public interface IMKShellLoginCallBack  {
    /**
     * shell登录鉴权
     */
     void invokeExact(MemorySegment user_name, MemorySegment passwd, MemorySegment invoker, MemorySegment sender);


    static IMKShellLoginCallBack of(AdapterFunction adapter) {
        return ( user_name,passwd,invoker,sender) ->
                adapter.accept(readCString(user_name),readCString(passwd),new MK_AUTH_INVOKER(invoker),new MK_SOCK_INFO(sender));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(String user_name, String passwd, MK_AUTH_INVOKER invoker, MK_SOCK_INFO sender) ;
    }



}
