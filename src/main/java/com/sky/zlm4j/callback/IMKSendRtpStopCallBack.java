package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_AUTH_INVOKER;
import com.sky.zlm4j.structure.MK_MEDIA_INFO;
import com.sky.zlm4j.structure.MK_RTSP_AUTH_INVOKER;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.MemorySegment;
import java.util.stream.Stream;

import static com.sky.zlm4j.Util.Util.readCString;

/**
 * 发送rtp流失败回调，适用于mk_media_source_start_send_rtp/mk_media_start_send_rtp接口触发的rtp发送
 */
@CallbackMeta(value = "SEND_RTP_STOP", returnType = void.class)
public interface IMKSendRtpStopCallBack  {
    /**
     * 发送rtp流失败回调，适用于mk_media_source_start_send_rtp/mk_media_start_send_rtp接口触发的rtp发送
     *
     * @param vhost  虚拟主机
     * @param app    应用名
     * @param stream 流id
     * @param ssrc   ssrc的10进制打印，通过atoi转换为整型
     * @param err    错误代码
     * @param msg    错误提示
     */
     void invokeExact(MemorySegment vhost, MemorySegment app, MemorySegment stream, MemorySegment ssrc, int err, MemorySegment msg);

    static IMKSendRtpStopCallBack of(AdapterFunction adapter) {
        return ( vhost,app,stream,ssrc,err,msg) ->
                adapter.accept(readCString(vhost),readCString(app),readCString(stream),readCString(ssrc),err,readCString(msg));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(String vhost, String app, String stream, String ssrc, int err, String msg) ;


    }



}