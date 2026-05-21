package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 用户自定义free回调函数
 *
 * @author lidaofu
 * @since 2023/12/12
 **/
@CallbackMeta(value = "FRAME_DATA_RELEASE", returnType = void.class)
public interface IMKFrameDataReleaseCallBack extends BaseCallBack {

    /**
     * 用户自定义free回调函数
     */
    void invokeExact(MemorySegment user_data, MemorySegment ptr);



}
