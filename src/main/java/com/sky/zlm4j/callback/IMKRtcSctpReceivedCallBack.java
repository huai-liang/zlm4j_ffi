package com.sky.zlm4j.callback;



import com.sky.zlm4j.structure.MK_RTC_TRANSPORT;

import java.lang.foreign.MemorySegment;

/**
 * rtc数据通道接收数据回调
 **/
@CallbackMeta(value = "RTC_SCTP_RECEIVED", returnType = void.class)
public interface IMKRtcSctpReceivedCallBack {

    /**
     * rtc数据通道接收数据回调
     *
     * @param mkRtcTransport
     */
     void invokeExact(MemorySegment mkRtcTransport, short streamId, int ppid, byte msg, long len);


    static IMKRtcSctpReceivedCallBack of(AdapterFunction adapter) {
        return ( mkRtcTransport,streamId,ppid,msg,len) ->
                adapter.accept(new MK_RTC_TRANSPORT(mkRtcTransport),streamId,ppid,msg,len);
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MK_RTC_TRANSPORT mkRtcTransport, short streamId, int ppid, byte msg, long len) ;
    }

}
