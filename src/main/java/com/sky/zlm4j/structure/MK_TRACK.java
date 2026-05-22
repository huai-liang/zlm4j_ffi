package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFrameOutCallBack;
import com.sky.zlm4j.config.CodecArgs;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public final class MK_TRACK extends  Struct<MK_TRACK>{
    private MK_TRACK(MemorySegment ptr) {
        super(ptr);
    }
    public static MK_TRACK of(MemorySegment ptr) {
        return new MK_TRACK(ptr);
    }

    @Override
    protected void freeNative() {

    }
}