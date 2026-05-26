package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_BUFFER;
import com.sky.zlm4j.structure.MK_FRAME;

import java.lang.foreign.MemorySegment;

@CallbackMeta(value = "FRAME_MERGER", returnType = void.class)
public interface IMKFrameMergerCallBack extends BaseCallBack {

    /**
     * 合并帧回调函数
     *
     * @param user_data      用户数据指针
     * @param dts            解码时间戳
     * @param pts            显示时间戳
     * @param buffer         合并后数据buffer对象
     * @param have_key_frame 合并后数据中是否包含关键帧
     *                       [AUTO-TRANSLATED:ff78df4f]
     */
     void invokeExact(MemorySegment user_data, long dts, long pts, MemorySegment buffer, int have_key_frame);

    // 辅助方法：接收 MK_MEDIA_SOURCE 类型
    static IMKFrameMergerCallBack of(AdapterFunction adapter) {
        return (user_data,dts,pts,buffer, have_key_frame) ->
                adapter.accept(user_data,dts,pts, new MK_BUFFER(buffer),have_key_frame);
    }
    @FunctionalInterface
    interface AdapterFunction {
        void accept(MemorySegment user_data, long dts, long pts, MK_BUFFER buffer, int have_key_frame) ;
    }

}
