package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

@CallbackMeta(value = "PS_DECODER", returnType = void.class)
public interface IMKPsDecoderFrameCallBack  extends BaseCallBack{

    /**
     * ps帧回调可选
     */

    void invokeExact(MemorySegment user_data, int stream, int codecid, int flags, long pts, long dts, MemorySegment data, long bytes);
}
