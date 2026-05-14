package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 播放关闭回调
 */
public interface IMKCloseEventCallBack  {
    /**
     * 播放关闭回调
     */
    public void invoke(MemorySegment user_data);
}