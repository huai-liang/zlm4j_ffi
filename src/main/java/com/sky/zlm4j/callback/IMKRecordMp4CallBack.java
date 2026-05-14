package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 录制mp4分片文件成功后广播
 */
public interface IMKRecordMp4CallBack {
    /**
     * 录制mp4分片文件成功后广播
     */
    public void invoke(MemorySegment record);
}
