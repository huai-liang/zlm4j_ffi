package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public final class MK_TIMER extends  Struct<MK_TIMER>{
    private MK_TIMER(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_TIMER of(MemorySegment ptr) {
        return of(ptr, MK_TIMER::new);
    }

    @Override
    protected void freeNative() {

    }

}