package com.sky.zlm4j.callback;

import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public interface IMKTimerCallback extends BaseCallback {
    /**
     * 定时器触发事件
     * @return 下一次触发延时(单位毫秒)，返回0则不再重复
     */
    long IMKTimerCallback (MemorySegment userData);


}