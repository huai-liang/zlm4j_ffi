package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;

/**
 * 获取webrtc answer sdp回调函数
 */
public interface IMKWebRtcGetAnwerSdpCallBack  {
    /**
     * 获取webrtc answer sdp回调函数
     */
     void invokeExact(MemorySegment user_data, String answer, String err);



    static IMKWebRtcRoomKeeperInfoCallBack of(AdapterFunction adapter) {
        return ( user_data,answer,err) ->
                adapter.accept(user_data,readCString(answer),readCString(err));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MemorySegment user_data, String answer, String err) ;
    }
}