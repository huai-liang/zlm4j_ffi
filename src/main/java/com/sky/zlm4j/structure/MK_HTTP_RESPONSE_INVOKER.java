package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * HTTP 响应 Invoker
 * 对应 HttpSession::HttpResponseInvoker
 * 用于返回 HTTP 响应给客户端
 */
public final class MK_HTTP_RESPONSE_INVOKER extends  Struct<MK_HTTP_RESPONSE_INVOKER>{
    private MK_HTTP_RESPONSE_INVOKER(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_HTTP_RESPONSE_INVOKER of(MemorySegment ptr) {
        return of(ptr, MK_HTTP_RESPONSE_INVOKER::new);
    }
    @Override
    protected void freeNative() {

    }

}