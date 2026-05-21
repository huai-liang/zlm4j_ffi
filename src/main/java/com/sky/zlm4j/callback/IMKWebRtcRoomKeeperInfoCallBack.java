package com.sky.zlm4j.callback;

import com.sky.zlm4j.structure.MK_MEDIA_SOURCE;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;

/**
 * WebRTC-注册到信令服务器、WebRTC-从信令服务器注销回调函数
 */
@CallbackMeta(value = "WEBRTC_ROOM_KEEPER_INFO", returnType = void.class)
public interface IMKWebRtcRoomKeeperInfoCallBack {
    /**
     * WebRTC-注册到信令服务器、WebRTC-从信令服务器注销回调函数
     */
     void invokeExact(MemorySegment user_data, MemorySegment room_key, MemorySegment err);



    static IMKWebRtcRoomKeeperInfoCallBack of(AdapterFunction adapter) {
        return ( user_data,room_key,err) ->
                adapter.accept(user_data,readCString(room_key),readCString(err));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MemorySegment user_data, String room_key, String err) ;
    }
}
