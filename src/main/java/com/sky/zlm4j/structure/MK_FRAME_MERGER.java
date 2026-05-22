package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFrameMergerCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * 帧合并器
 * 用于将多个帧合并成完整帧
 */
public final class MK_FRAME_MERGER extends  Struct<MK_FRAME_MERGER>{
    private MK_FRAME_MERGER(MemorySegment ptr) {
        super(ptr,null);
    }

    public static MK_FRAME_MERGER of(MemorySegment ptr) {
        return of(ptr, MK_FRAME_MERGER::new);
    }
    @Override
    protected void freeNative() {

    }
}