package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * 录制信息对象
 * 对应 RecordInfo 对象的 C 映射（兼容旧版 mp4_info）
 * 用于描述录像文件的相关信息
 */
public final class MK_RECORD_INFO extends  Struct<MK_RECORD_INFO>{
    private MK_RECORD_INFO(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_RECORD_INFO of(MemorySegment ptr) {
        return of(ptr, MK_RECORD_INFO::new);
    }
    @Override
    protected void freeNative() {

    }
}