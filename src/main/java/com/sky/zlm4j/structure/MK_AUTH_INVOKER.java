package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.core.ZLMediaKit.mk_auth_invoker_do;

public class MK_AUTH_INVOKER extends  Struct<MK_AUTH_INVOKER>{
    private MK_AUTH_INVOKER(MemorySegment ptr) {
        super(ptr);
    }
    public static MK_AUTH_INVOKER of(MemorySegment ptr) {
        return of(ptr, MK_AUTH_INVOKER::new);
    }

}
