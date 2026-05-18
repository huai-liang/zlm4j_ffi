package com.sky.zlm4j.callback;



import java.lang.foreign.MemorySegment;

/**
 * rtc数据通道接收数据回调
 *
 * @author lidaofu
 * @since 2024/5/7
 **/
public interface IMKRtcSctpReceived  {

    /**
     * rtc数据通道接收数据回调
     *
     * @param mkRtcTransport
     */
     void invokeExact(MemorySegment mkRtcTransport, short streamId, int ppid, byte msg, long len);
}
