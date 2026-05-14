package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 输出frame回调
 */
public interface IMKFrameOutCallBack {
    /**
     * 输出frame回调
     */
    public void invoke(MemorySegment user_data, MemorySegment frame);
}