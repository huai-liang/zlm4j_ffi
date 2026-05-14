package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 该rtsp流是否需要认证？是的话调用invoker并传入realm,否则传入空的realm
 */
public interface IMKRtspGetRealmCallBack {
    /**
     * 该rtsp流是否需要认证？是的话调用invoker并传入realm,否则传入空的realm
     * @param url_info 请求rtsp url相关信息
     * @param invoker 执行invoker返回是否需要rtsp专属认证
     * @param sender rtsp客户端相关信息
     */
    public void invoke(MemorySegment url_info, String realm, String user_name, int must_no_encrypt, MemorySegment invoker, MemorySegment sender);
}
