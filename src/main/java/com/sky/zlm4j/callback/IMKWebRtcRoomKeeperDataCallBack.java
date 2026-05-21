package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;

/**
 * 获取WebRTC-Peer查看注册信息、WebRTC-信令服务器查看注册信息回调
 */
@CallbackMeta(value = "WEBRTC_ROOM_KEEPER_INFO", returnType = void.class)
public interface IMKWebRtcRoomKeeperDataCallBack{
    /**
     * 获取WebRTC-Peer查看注册信息、WebRTC-信令服务器查看注册信息回调
     */
     void invokeExact(MemorySegment data);


    static IMKWebRtcRoomKeeperDataCallBack of(AdapterFunction adapter) {
        return ( data) ->
                adapter.accept(readCString(data));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(String data) ;
    }
}