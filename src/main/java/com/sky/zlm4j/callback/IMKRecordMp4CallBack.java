package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_MEDIA_INFO;
import com.sky.zlm4j.structure.MK_PUBLISH_AUTH_INVOKER;
import com.sky.zlm4j.structure.MK_RECORD_INFO;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.MemorySegment;

/**
 * 录制mp4分片文件成功后广播
 */
@CallbackMeta(value = "RECORD_MP4", returnType = void.class)
public interface IMKRecordMp4CallBack {
    /**
     * 录制mp4分片文件成功后广播
     */
     void invokeExact(MemorySegment record);


    static IMKRecordMp4CallBack of(AdapterFunction adapter) {
        return ( record) ->
                adapter.accept(new MK_RECORD_INFO(record));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MK_RECORD_INFO record) ;
    }

}
