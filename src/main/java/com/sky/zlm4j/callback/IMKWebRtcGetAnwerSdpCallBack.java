package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 获取webrtc answer sdp回调函数
 */
public interface IMKWebRtcGetAnwerSdpCallBack  {
    /**
     * 获取webrtc answer sdp回调函数
     */
    public void invoke(MemorySegment user_data, String answer, String err);
}