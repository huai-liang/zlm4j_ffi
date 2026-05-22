package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * TCP会话强引用对象
 */
public final class MK_TCP_SESSION_REF extends  Struct<MK_TCP_SESSION_REF>{
    private MK_TCP_SESSION_REF(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_TCP_SESSION_REF of(MemorySegment ptr) {
        return new MK_TCP_SESSION_REF(ptr);
    }

    @Override
    protected void freeNative() {

    }
}