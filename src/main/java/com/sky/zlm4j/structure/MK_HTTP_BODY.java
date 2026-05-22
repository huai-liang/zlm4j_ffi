package com.sky.zlm4j.structure;



import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * HTTP Body 对象
 * 用于表示 HTTP 请求或响应的消息体
 */
public final class MK_HTTP_BODY extends  Struct<MK_HTTP_BODY>{
    private MK_HTTP_BODY(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_HTTP_BODY of(MemorySegment ptr) {
        return of(ptr, MK_HTTP_BODY::new);
    }
    @Override
    protected void freeNative() {

    }
}
