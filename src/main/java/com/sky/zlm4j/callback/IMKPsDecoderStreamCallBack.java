package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

@CallbackMeta(value = "PS_DECODER_STREAM", returnType = void.class)
public interface IMKPsDecoderStreamCallBack extends BaseCallBack{

    /**
     * ps流回调可选
     */
     void invokeExact(MemorySegment user_data, int stream, int codecid, MemorySegment ext, long ext_len, int finish);
}
