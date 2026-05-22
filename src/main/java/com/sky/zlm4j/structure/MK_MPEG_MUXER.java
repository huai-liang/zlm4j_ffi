package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKMpegMuxerFrameCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * MPEG-PS/TS 打包器
 */
public final class MK_MPEG_MUXER extends  Struct<MK_MPEG_MUXER> {
    private MK_MPEG_MUXER(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_MPEG_MUXER of(MemorySegment ptr) {
        return of(ptr, MK_MPEG_MUXER::new);
    }
    @Override
    protected void freeNative() {

    }
}