package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * GB28181 RTP 服务器接收流超时时触发
 *
 * @author lidaofu
 * @since 2023/11/23
 **/
@CallbackMeta(value = "RTP_SERVER_DETACH", returnType = void.class)
public interface IMKRtpServerDetachCallBack  extends BaseCallBack{

    /**
     *  GB28181 RTP 服务器接收流超时时触发
     * @param user_data
     */
     void invokeExact(MemorySegment user_data);
}
