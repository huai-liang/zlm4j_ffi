package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_RTC_TRANSPORT;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;

/**
 * TCP 主动模式时连接到服务器是否成功的回调
 */
@CallbackMeta(value = "SERVER_CONNECTED", returnType = void.class)
public interface IMKRtpServerConnectedCallBack  extends BaseCallBack {
    /**
     * TCP 主动模式时连接到服务器是否成功的回调
     */
     void invokeExact(MemorySegment user_data, int err, MemorySegment what, int sys_err);



    static IMKRtpServerConnectedCallBack of(AdapterFunction adapter) {
        return ( user_data,err,what,sys_err) ->
                adapter.accept(user_data,err,readCString(what),sys_err);
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MemorySegment user_data, int err, String what, int sys_err) ;
    }



}