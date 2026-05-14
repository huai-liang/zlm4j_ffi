package com.sky.zlm4j.callback;



/**
 * 获取webrtc proxy player 信息回调函数
 */
public interface IMKWebRtcGetProxyPlayerInfoCallBack {
    /**
     * 获取webrtc proxy player信息回调函数
     */
    public void invoke(String info_json, String err);
}