package com.sky.zlm4j.callback;

import java.lang.foreign.MemorySegment;

public interface IMKBufferFreeCallBack extends  BaseCallBack{

    void invokeExact(MemorySegment userData, MemorySegment data);
}
