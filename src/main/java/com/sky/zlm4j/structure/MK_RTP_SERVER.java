package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.*;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * GB28181 RTP 服务器
 * 用于接收 GB28181 的 RTP 推流
 */
public final class MK_RTP_SERVER extends  Struct<MK_RTP_SERVER>{
    private MK_RTP_SERVER(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_RTP_SERVER of(MemorySegment ptr) {
        return of(ptr, MK_RTP_SERVER::new);
    }
    @Override
    protected void freeNative() {

    }
}