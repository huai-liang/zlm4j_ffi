package com.sky.zlm4j.callback;



import com.sky.zlm4j.structure.MK_RTC_TRANSPORT;

import java.lang.foreign.MemorySegment;

/**
 * rtc数据通道发送数据回调
 **/
@CallbackMeta(value = "RTC_SCTP_SEND", returnType = void.class)
public interface IMKRtcSctpSendCallBack {

    /**
     * rtc数据通道发送数据回调
     *
     * @param mkRtcTransport
     */
     void invokeExact(MemorySegment mkRtcTransport, byte msg, long len);


    static IMKRtcSctpSendCallBack of(AdapterFunction adapter) {
        return ( mkRtcTransport,msg,len) ->
                adapter.accept(new MK_RTC_TRANSPORT(mkRtcTransport),msg,len);
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MK_RTC_TRANSPORT mkRtcTransport, byte msg, long len) ;
    }



}
