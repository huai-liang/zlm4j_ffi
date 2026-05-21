package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 播放关闭回调
 */
@CallbackMeta(value = "CLOSE_EVENT", returnType = void.class)
public interface IMKCloseEventCallBack  {
    /**
     * 播放关闭回调
     */
    void invokeExact(MemorySegment user_data);
}