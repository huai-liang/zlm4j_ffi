package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * Socket 信息对象
 * 对应 SockInfo 对象的 C 映射
 * 用于获取网络连接的相关信息（IP、端口等）
 */
public final class MK_SOCK_INFO extends  Struct<MK_SOCK_INFO> {
    private MK_SOCK_INFO(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_SOCK_INFO of(MemorySegment ptr) {
        return new MK_SOCK_INFO(ptr);
    }
    @Override
    protected void freeNative() {

    }

}