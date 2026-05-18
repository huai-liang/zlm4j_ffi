package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_MEDIA_SOURCE;

import java.lang.foreign.MemorySegment;

/**
 * 注册或反注册MediaSource事件广播
 *
 * @author lidaofu
 * @since 2023/11/23
 **/
public interface IMKStreamChangeCallBack  extends BaseCallback{
    /**
     * 注册或反注册MediaSource事件广播
     * @param regist 注册为1，注销为0
     * @param sender 该MediaSource对象
     */
     void invokeExact(int regist, MemorySegment sender) throws Throwable;

}

