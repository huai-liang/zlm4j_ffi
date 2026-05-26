package com.sky.zlm4j.callback;

import com.sky.zlm4j.structure.MK_MEDIA_INFO;
import com.sky.zlm4j.structure.MK_MPEG_MUXER;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.MemorySegment;

/**
 * 未找到流后会广播该事件，请在监听该事件后去拉流或其他方式产生流，这样就能按需拉流了
 *
 * @author lidaofu
 * @since 2023/11/23
 **/
@CallbackMeta(value = "NO_FOUND", returnType = void.class)
public interface IMKNoFoundCallBack  {
    /**
     * 未找到流后会广播该事件，请在监听该事件后去拉流或其他方式产生流，这样就能按需拉流了
     *
     * @param url_info 播放url相关信息
     * @param sender   播放客户端相关信息
     * @return 1 直接关闭
     * 0 等待流注册
     */
     int invoke(MemorySegment url_info, MemorySegment sender);


    static IMKNoFoundCallBack of(AdapterFunction adapter) {
        return (url_info, sender) ->
                adapter.accept(new MK_MEDIA_INFO(url_info), new MK_SOCK_INFO(sender));
    }

    @FunctionalInterface
    interface AdapterFunction {
        int accept(MK_MEDIA_INFO url_info, MK_SOCK_INFO sender) ;
    }



}
