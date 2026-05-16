package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

public interface IMKPsDecoderFrameCallBack  extends BaseCallback{

    /**
     * ps帧回调可选
     */

    public void invoke(MemorySegment user_data, int stream, int codecid, int flags, long pts, long dts, MemorySegment data, long bytes);
}
