package com.sky.zlm4j.callback;

import java.lang.foreign.MemorySegment;
/**
 * 回调user_data回调函数
 */
public interface IMKFreeUserDataCallBack extends BaseCallback{
    /**
     * 回调user_data回调函数
     */
    public void invoke(MemorySegment user_data);
}
