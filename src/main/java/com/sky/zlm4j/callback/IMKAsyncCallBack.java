package com.sky.zlm4j.callback;



import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.MemorySegment;

public interface IMKAsyncCallBack extends BaseCallBack {
    void invokeExact(MemorySegment userData);
}