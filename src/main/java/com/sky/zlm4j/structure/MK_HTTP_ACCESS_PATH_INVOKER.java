package com.sky.zlm4j.structure;


import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * HTTP 文件访问路径鉴权 Invoker
 * 对应 HttpSession::HttpAccessPathInvoker
 * 用于控制HTTP文件服务器的目录访问权限
 */
public final class MK_HTTP_ACCESS_PATH_INVOKER extends  Struct<MK_HTTP_ACCESS_PATH_INVOKER>{
    private MK_HTTP_ACCESS_PATH_INVOKER(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_HTTP_ACCESS_PATH_INVOKER of(MemorySegment ptr) {
        return new MK_HTTP_ACCESS_PATH_INVOKER(ptr);
    }
    @Override
    protected void freeNative() {

    }

}
