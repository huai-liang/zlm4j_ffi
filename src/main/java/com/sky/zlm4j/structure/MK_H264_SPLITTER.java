package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.callback.IMKH264SplitterFrameCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * H264/H265 分帧器
 * 用于从H264/H265码流中提取完整的一帧数据
 */
public final class MK_H264_SPLITTER  extends  Struct<MK_H264_SPLITTER>{
    private MK_H264_SPLITTER(MemorySegment ptr) {
        super(ptr,null);
    }

    public static MK_H264_SPLITTER of(MemorySegment ptr) {
        return of(ptr, MK_H264_SPLITTER::new);
    }
    @Override
    protected void freeNative() {

    }
}