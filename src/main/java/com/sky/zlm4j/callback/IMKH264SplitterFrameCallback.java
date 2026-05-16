package com.sky.zlm4j.callback;

import com.sky.zlm4j.structure.MK_H264_SPLITTER;

import java.lang.foreign.MemorySegment;

public interface IMKH264SplitterFrameCallback extends BaseCallback{

    /**
     * 分帧回调
     * @param userData 用户数据指针
     * @param splitter 分帧器对象
     * @param frame 帧数据指针
     * @param size 帧数据长度
     */
    void onSplitterFrame(MemorySegment userData, MK_H264_SPLITTER splitter, MemorySegment frame, int size);
}
