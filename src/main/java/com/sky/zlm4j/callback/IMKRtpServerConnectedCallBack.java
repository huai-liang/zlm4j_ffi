package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * TCP 主动模式时连接到服务器是否成功的回调
 */
public interface IMKRtpServerConnectedCallBack  extends BaseCallback {
    /**
     * TCP 主动模式时连接到服务器是否成功的回调
     */
    public void invoke(MemorySegment user_data, int err, String what, int sys_err);
}