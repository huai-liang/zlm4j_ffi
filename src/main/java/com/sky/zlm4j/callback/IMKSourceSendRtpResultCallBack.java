package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * rtp推流成功与否的回调(第一次成功后，后面将一直重试)
 */
public interface IMKSourceSendRtpResultCallBack {


    /**
     * rtp推流成功与否的回调(第一次成功后，后面将一直重试)
     */
    public void invoke(MemorySegment user_data, short local_port, int err, String msg);
}