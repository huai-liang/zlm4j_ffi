package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

public interface IMKPsDecoderStreamCallBack extends BaseCallback{

    /**
     * ps流回调可选
     */
    public void invoke(MemorySegment user_data, int stream, int codecid, MemorySegment ext, long ext_len, int finish);
}
