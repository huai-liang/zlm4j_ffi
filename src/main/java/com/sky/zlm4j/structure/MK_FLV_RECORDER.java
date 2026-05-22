package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public final class MK_FLV_RECORDER extends  Struct<MK_FLV_RECORDER> {
    private MK_FLV_RECORDER(MemorySegment ptr) {
        super(ptr,null);
    }

    public static MK_FLV_RECORDER of(MemorySegment ptr) {
        return of(ptr, MK_FLV_RECORDER::new);
    }
    @Override
    protected void freeNative() {

    }
}