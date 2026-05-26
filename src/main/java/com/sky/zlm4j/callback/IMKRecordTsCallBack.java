package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_RECORD_INFO;

import java.lang.foreign.MemorySegment;

/**
 * 录制ts分片文件成功后广播
 */
@CallbackMeta(value = "RECORD_TS", returnType = void.class)
public interface IMKRecordTsCallBack {
    /**
     * 录制ts分片文件成功后广播
     */
     void invokeExact(MemorySegment record);



    static IMKRecordTsCallBack of(AdapterFunction adapter) {
        return ( record) ->
                adapter.accept(new MK_RECORD_INFO(record));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MK_RECORD_INFO record) ;
    }

}
