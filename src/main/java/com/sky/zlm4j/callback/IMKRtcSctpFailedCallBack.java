package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_RTC_TRANSPORT;

import java.lang.foreign.MemorySegment;

/**
 * rtc sctp连接失败回调
 **/
@CallbackMeta(value = "RTC_SCTP_FAILED", returnType = void.class)
public interface IMKRtcSctpFailedCallBack  {

    /**
     * rtc sctp连接失败回调
     *
     * @param mkRtcTransport
     */
     void invokeExact(MemorySegment mkRtcTransport);


    static IMKRtcSctpFailedCallBack of(AdapterFunction adapter) {
        return ( mkRtcTransport) ->
                adapter.accept(new MK_RTC_TRANSPORT(mkRtcTransport));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MK_RTC_TRANSPORT mkRtcTransport) ;
    }
}
