package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

public final class MK_THREAD  extends  Struct<MK_THREAD>{
    private MK_THREAD(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_THREAD of(MemorySegment ptr) {
        return of(ptr, MK_THREAD::new);
    }
    @Override
    protected void freeNative() {

    }
}
