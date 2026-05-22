package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.core.ZLMediaKit.mk_recorder_is_recording;

/**
 * 录制器工具类
 * 用于 HLS/MP4 录制
 * 注意：FLV 录制请使用 MK_FLV_RECORDER
 */
public final class MK_RECORDER extends  Struct<MK_RECORDER>{
    private MK_RECORDER(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_RECORDER of(MemorySegment ptr) {
        return of(ptr, MK_RECORDER::new);
    }
    @Override
    protected void freeNative() {

    }

}