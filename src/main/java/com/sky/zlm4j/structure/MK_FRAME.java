package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.*;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.MemorySegment;
import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.core.ZLMediaKit.mk_frame_get_flags;

public final class MK_FRAME extends Struct<MK_FRAME>{

    private MK_FRAME(MemorySegment ptr) {
        super(ptr,null);
    }

    public static MK_FRAME of(MemorySegment ptr) {
        return of(ptr, MK_FRAME::new);
    }
    @Override
    protected void freeNative() {

    }
}