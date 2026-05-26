package com.sky.zlm4j.callback;

import com.sky.zlm4j.structure.MK_RECORD_INFO;
import com.sky.zlm4j.structure.MK_RTC_TRANSPORT;

import java.lang.foreign.MemorySegment;

/**
 * rtc sctp连接关闭回调
 *
 **/
@CallbackMeta(value = "RTC_SCTP_CLOSED", returnType = void.class)
public interface IMKRtcSctpClosedCallBack  {

    /**
     * rtc sctp连接关闭回调
     *
     * @param mkRtcTransport
     */
     void invokeExact(MemorySegment mkRtcTransport);


    static IMKRtcSctpClosedCallBack of(AdapterFunction adapter) {
        return ( mkRtcTransport) ->
                adapter.accept(new MK_RTC_TRANSPORT(mkRtcTransport));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MK_RTC_TRANSPORT mkRtcTransport) ;
    }



}
