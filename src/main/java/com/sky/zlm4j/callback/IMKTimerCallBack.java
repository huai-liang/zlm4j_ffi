package com.sky.zlm4j.callback;

import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;


@CallbackMeta(value = "TIMER", returnType = long.class)
public interface IMKTimerCallBack extends BaseCallBack {
    /**
     * 定时器触发事件
     * @return 下一次触发延时(单位毫秒)，返回0则不再重复
     */
    long invokeExact (MemorySegment userData);


}