package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.core.ZLMediaKit.mk_publish_auth_invoker_do;
import static com.sky.zlm4j.core.ZLMediaKit.mk_publish_auth_invoker_do2;

public class MK_PUBLISH_AUTH_INVOKER extends  Struct<MK_PUBLISH_AUTH_INVOKER>{
    private MK_PUBLISH_AUTH_INVOKER(MemorySegment ptr) {
        super(ptr);
    }

    public static MK_PUBLISH_AUTH_INVOKER of(MemorySegment ptr) {
        return of(ptr, MK_PUBLISH_AUTH_INVOKER::new);
    }


}
