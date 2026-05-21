package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;

/**
 * 获取webrtc proxy player 信息回调函数
 */
@CallbackMeta(value = "WEBRTC_GET_PROXY_PLAYER_INFO", returnType = void.class)
public interface IMKWebRtcGetProxyPlayerInfoCallBack {
    /**
     * 获取webrtc proxy player信息回调函数
     */
     void invokeExact(MemorySegment info_json, MemorySegment err);



    static IMKWebRtcGetProxyPlayerInfoCallBack of(AdapterFunction adapter) {
        return ( info_json,err) ->
                adapter.accept(readCString(info_json),readCString(err));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(String info_json, String err) ;
    }
}