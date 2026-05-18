package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;


public interface IMKFrameOutCallBack extends BaseCallback{
    /**
     * 输出frame回调
     */
     void invokeExact(MemorySegment user_data, MemorySegment frame) throws Throwable;
}