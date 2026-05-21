package com.sky.zlm4j.callback;

import java.lang.foreign.MemorySegment;
@CallbackMeta(value = "ASYNC", returnType = void.class)
public interface IMKAsyncCallBack extends BaseCallBack {
    void invokeExact(MemorySegment userData);
}