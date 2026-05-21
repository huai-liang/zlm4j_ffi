package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 推流结果或推流中断事件的回调
 */
@CallbackMeta(value = "PUSH_EVENT", returnType = void.class)
public interface IMKPushEventCallBack  {
    /**
     * 推流结果或推流中断事件的回调
     * @param user_data 用户数据指针
     * @param err_code 错误代码，0为成功
     * @param err_msg 错误提示
     */
     void invokeExact(MemorySegment user_data, int err_code, String err_msg);
}