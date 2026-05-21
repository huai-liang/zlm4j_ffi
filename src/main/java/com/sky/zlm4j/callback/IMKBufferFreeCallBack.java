package com.sky.zlm4j.callback;

import java.lang.foreign.MemorySegment;

@CallbackMeta(value = "BUFFER_FREE", returnType = void.class)
public interface IMKBufferFreeCallBack extends  BaseCallBack{

    void invokeExact(MemorySegment userData, MemorySegment data);
}
