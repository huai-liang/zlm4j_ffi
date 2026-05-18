package com.sky.zlm4j.callback;



import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.MemorySegment;

public interface IMKAsyncCallback extends BaseCallback {
    void invokeExact(MemorySegment userData);
}