package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 播放结果或播放中断事件的回调
 */
@CallbackMeta(value = "PLAY_EVENT", returnType = void.class)
public interface IMKPlayEventCallBack{
    /**
     * 播放结果或播放中断事件的回调
     */
     void invokeExact(MemorySegment user_data, int err_code, String err_msg, MemorySegment  tracks, int track_count);
}