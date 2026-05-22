package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public final class MK_THREAD_POOL extends  Struct<MK_THREAD_POOL>{
    private MK_THREAD_POOL(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_THREAD_POOL of(MemorySegment ptr) {
        return of(ptr, MK_THREAD_POOL::new);
    }
    @Override
    protected void freeNative() {

    }

}
