package com.sky.zlm4j.callback;

import com.sky.zlm4j.structure.MK_H264_SPLITTER;

import java.lang.foreign.MemorySegment;


@CallbackMeta(value = "H264_SPLITTER_FRAME", returnType = void.class)
public interface IMKH264SplitterFrameCallBack extends BaseCallBack{

    /**
     *
     * h264 分帧器输出回调函数
     * @param user_data 设置回调时的用户数据指针
     * @param splitter 对象
     * @param frame 帧数据
     * @param size 帧数据长度
     */
    void invoke(MemorySegment user_data, MemorySegment splitter, MemorySegment frame, int size);

    static IMKH264SplitterFrameCallBack of(AdapterFunction adapter) {
        return (user_data, splitter,frame,size) -> adapter.accept(user_data, new MK_H264_SPLITTER(splitter),frame,size);
    }
    @FunctionalInterface
    interface AdapterFunction {
        void accept(MemorySegment user_data,  MK_H264_SPLITTER splitter, MemorySegment frame, int size) ;
    }
}
