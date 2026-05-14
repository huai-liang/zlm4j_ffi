package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 录制ts分片文件成功后广播
 */
public interface IMKRecordTsCallBack {
    /**
     * 录制ts分片文件成功后广播
     */
    public void invoke(MemorySegment record);
}
