package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_MEDIA_SOURCE;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;

/**
 * rtp推流成功与否的回调(第一次成功后，后面将一直重试)
 */
@CallbackMeta(value = "SOURCE_SEND_RTP_RESULT", returnType = void.class)
public interface IMKSourceSendRtpResultCallBack {


    /**
     * rtp推流成功与否的回调(第一次成功后，后面将一直重试)
     */
     void invokeExact(MemorySegment user_data, short local_port, int err, MemorySegment msg);

    static IMKSourceSendRtpResultCallBack of(AdapterFunction adapter) {
        return ( user_data,local_port,err,msg) ->
                adapter.accept(user_data,local_port,err,readCString(msg));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MemorySegment user_data,short local_port, int err, String msg) ;
    }




}