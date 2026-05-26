package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_FRAME;
import com.sky.zlm4j.structure.MK_MEDIA_SOURCE;

import java.lang.foreign.MemorySegment;

@CallbackMeta(value = "FRAME_OUT", returnType = void.class)
public interface IMKFrameOutCallBack extends BaseCallBack{
    /**
     * 输出frame回调
     */
     void invokeExact(MemorySegment user_data, MemorySegment frame) ;

    // 辅助方法：接收 MK_MEDIA_SOURCE 类型
    static IMKFrameOutCallBack of(AdapterFunction adapter) {
        return (user_data, frame) -> adapter.accept(user_data, new MK_FRAME(frame));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MemorySegment user_data, MK_FRAME frame) ;
    }
}