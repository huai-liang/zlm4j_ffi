package com.sky.zlm4j.callback;

import java.lang.foreign.MemorySegment;

/**
 * rtc sctp连接关闭回调
 *
 * @author lidaofu
 * @since 2024/5/7
 **/
public interface IMKRtcSctpClosed  {

    /**
     * rtc sctp连接关闭回调
     *
     * @param mkRtcTransport
     */
    public void invoke(MemorySegment mkRtcTransport);
}
