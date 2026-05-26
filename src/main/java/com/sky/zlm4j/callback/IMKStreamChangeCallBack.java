package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_MEDIA_SOURCE;

import java.lang.foreign.MemorySegment;

/**
 * 注册或反注册MediaSource事件广播
 *
 * @author lidaofu
 * @since 2023/11/23
 **/
@CallbackMeta(value = "STREAM_CHANGE", returnType = void.class)
public interface IMKStreamChangeCallBack  extends BaseCallBack{
    /**
     * 注册或反注册MediaSource事件广播
     * @param regist 注册为1，注销为0
     * @param sender 该MediaSource对象
     */
    // 核心方法：接收 MemorySegment
    void invokeExact(int regist, MemorySegment sender) ;

    // 辅助方法：接收 MK_MEDIA_SOURCE 类型
    static IMKStreamChangeCallBack of(AdapterFunction adapter) {
        return (regist, sender) -> adapter.accept(regist, new MK_MEDIA_SOURCE(sender));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(int regist, MK_MEDIA_SOURCE sender) ;
    }

}

