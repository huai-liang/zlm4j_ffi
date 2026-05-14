package com.sky.zlm4j.callback;



import java.lang.foreign.MemorySegment;

/**
 * rtc数据通道发送数据回调
 *
 * @author lidaofu
 * @since 2024/5/7
 **/
public interface IMKRtcSctpSend {

    /**
     * rtc数据通道发送数据回调
     *
     * @param mkRtcTransport
     */
    public void invoke(MemorySegment mkRtcTransport, byte msg, long len);
}
