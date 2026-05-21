package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;

/**
 * 获取webrtc answer sdp回调函数
 */
@CallbackMeta(value = "WEBRTC_GET_ANWER_SDP", returnType = void.class)
public interface IMKWebRtcGetAnwerSdpCallBack extends BaseCallBack  {
    /**
     * 获取webrtc answer sdp回调函数
     */
     void invokeExact(MemorySegment user_data, MemorySegment answer, MemorySegment err);



    static IMKWebRtcGetAnwerSdpCallBack of(AdapterFunction adapter) {
        return ( user_data,answer,err) ->
                adapter.accept(user_data,readCString(answer),readCString(err));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MemorySegment user_data, String answer, String err) ;
    }
}