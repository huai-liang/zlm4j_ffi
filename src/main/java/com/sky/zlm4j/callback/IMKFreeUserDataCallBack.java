package com.sky.zlm4j.callback;

import java.lang.foreign.MemorySegment;
/**
 * 回调user_data回调函数
 */
public interface IMKFreeUserDataCallBack extends BaseCallBack{
    /**
     * 回调user_data回调函数
     */
    void invokeExact(MemorySegment user_data);
}
