package com.sky.zlm4j.structure;



import com.sky.zlm4j.callback.IMKBufferFreeCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_BUFFER extends  Struct<MK_BUFFER> {
    private MK_BUFFER(MemorySegment ptr) {
        super(ptr);
    }

    public static MK_BUFFER of(MemorySegment ptr) {
        return of(ptr, MK_BUFFER::new);
    }


}
