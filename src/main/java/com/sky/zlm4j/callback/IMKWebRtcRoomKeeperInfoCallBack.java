package com.sky.zlm4j.callback;

import java.lang.foreign.MemorySegment;

/**
 * WebRTC-注册到信令服务器、WebRTC-从信令服务器注销回调函数
 */
public interface IMKWebRtcRoomKeeperInfoCallBack {
    /**
     * WebRTC-注册到信令服务器、WebRTC-从信令服务器注销回调函数
     */
    public void invoke(MemorySegment user_data, String room_key, String err);
}
