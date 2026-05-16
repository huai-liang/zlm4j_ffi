package com.sky.zlm4j.callback;

import java.lang.foreign.MemorySegment;

public interface IMKBufferFreeCallback extends  BaseCallback{

    void onFree(MemorySegment userData, MemorySegment data);
}
