package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 收到客户端的pause或resume请求时触发该回调
 */
@CallbackMeta(value = "PAUSE_EVENT", returnType = void.class)
public interface IMKPauseEventCallBack  {
    /**
     * 收到客户端的pause或resume请求时触发该回调
     * @param user_data 用户数据指针,通过mk_media_set_on_pause设置
     * @param pause 1:暂停, 0: 恢复
     */
     void invoke(MemorySegment user_data, int pause);
}