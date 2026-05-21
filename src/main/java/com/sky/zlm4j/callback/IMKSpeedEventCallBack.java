package com.sky.zlm4j.callback;
import java.lang.foreign.MemorySegment;

/**
 * 收到客户端的speed请求时触发该回调
 */
@CallbackMeta(value = "SPEED_EVENT", returnType = void.class)
public interface IMKSpeedEventCallBack {
    /**
     * 收到客户端的speed请求时触发该回调
     * @param user_data 用户数据指针,通过mk_media_set_on_pause设置
     * @param speed 0.5 1.0 2.0
     */
     void invoke(MemorySegment user_data, float speed);
}