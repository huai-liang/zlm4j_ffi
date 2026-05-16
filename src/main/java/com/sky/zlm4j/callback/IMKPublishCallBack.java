package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 收到rtsp/rtmp推流事件广播，通过该事件控制推流鉴权
 *
 * @author lidaofu
 * @since 2023/11/23
 **/
public interface IMKPublishCallBack extends BaseCallback  {
    /**
     * 收到rtsp/rtmp推流事件广播，通过该事件控制推流鉴权
     *
     * @param url_info 推流url相关信息
     * @param invoker  执行invoker返回鉴权结果
     * @param sender   该tcp客户端相关信息
     * @see mk_publish_auth_invoker_do
     */

    public void invoke(MemorySegment url_info, MemorySegment invoker, MemorySegment sender);
}
