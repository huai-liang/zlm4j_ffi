package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
@CallbackMeta(value = "RTP_GET_INFO", returnType = void.class)
public interface IMKRtpGetInfoCallBack  {

    /**
     * rtp信息获取回调
     *
     * @param exist      存在rtp信息 0: 不存在 1: 存在
     * @param peer_ip    连接ip
     * @param peer_port  连接端口
     * @param local_ip   本地ip
     * @param local_port 本地端口
     * @param identifier 身份信息
     */
     void invokeExact(int exist, MemorySegment peer_ip, short peer_port, MemorySegment local_ip, short local_port, MemorySegment identifier);



    static IMKRtpGetInfoCallBack of(AdapterFunction adapter) {
        return (exist,peer_ip,peer_port,local_ip,local_port,identifier) ->
                adapter.accept(exist,readCString(peer_ip),peer_port,readCString(local_ip),local_port,readCString(identifier));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(int exist, String peer_ip, short peer_port, String local_ip, short local_port, String identifier) ;
    }


}
