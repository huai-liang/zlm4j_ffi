package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public final class MK_RTSP_GET_REALM_INVOKER extends  Struct<MK_RTSP_GET_REALM_INVOKER>{
    private MK_RTSP_GET_REALM_INVOKER(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_RTSP_GET_REALM_INVOKER of(MemorySegment ptr) {
        return of(ptr, MK_RTSP_GET_REALM_INVOKER::new);
    }
    @Override
    protected void freeNative() {

    }

}
