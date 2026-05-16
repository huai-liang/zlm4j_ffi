package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * GB28181 RTP 服务器接收流超时时触发
 *
 * @author lidaofu
 * @since 2023/11/23
 **/
public interface IMKRtpServerDetachCallBack  extends BaseCallback{

    /**
     *  GB28181 RTP 服务器接收流超时时触发
     * @param user_data
     */
    public void invoke(MemorySegment user_data);
}
