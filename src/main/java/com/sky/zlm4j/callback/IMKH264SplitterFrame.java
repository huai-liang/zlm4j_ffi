package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

public interface IMKH264SplitterFrame  {

    /**
     *
     * h264 分帧器输出回调函数
     * @param user_data 设置回调时的用户数据指针
     * @param splitter 对象
     * @param frame 帧数据
     * @param size 帧数据长度
     */
    public void invoke(MemorySegment user_data, MemorySegment splitter, MemorySegment frame, int size);
}
