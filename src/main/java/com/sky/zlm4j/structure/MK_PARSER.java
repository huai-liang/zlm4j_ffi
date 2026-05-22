package com.sky.zlm4j.structure;



import com.sky.zlm4j.callback.IMKParserHeaderCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * HTTP 请求解析器
 * 对应 Parser 对象的 C 映射
 * 用于解析 HTTP 请求，获取请求方法、URL、参数、头部等信息
 */
public final class MK_PARSER extends  Struct<MK_PARSER>{
    private MK_PARSER(MemorySegment ptr) {
        super(ptr,null);
    }

    public static MK_PARSER of(MemorySegment ptr) {
        return of(ptr, MK_PARSER::new);
    }
    @Override
    protected void freeNative() {

    }

}