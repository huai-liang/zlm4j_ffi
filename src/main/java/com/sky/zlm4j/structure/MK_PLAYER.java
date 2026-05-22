package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Objects;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;


/**
 * 负责管理播放器的生命周期和基本操作
 */
public final class MK_PLAYER extends  Struct<MK_PLAYER> {
    private MK_PLAYER(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_PLAYER of(MemorySegment ptr) {
        return of(ptr, MK_PLAYER::new);
    }

    @Override
    protected void freeNative() {

    }
}