package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * 媒体信息对象
 * 对应 MediaInfo 对象的 C 映射
 * 用于描述媒体流的相关信息，包括协议、虚拟主机、应用名、流ID等
 */
public final class MK_MEDIA_INFO extends Struct<MK_MEDIA_INFO> {
    private MK_MEDIA_INFO(MemorySegment ptr) {
        super(ptr,null);
    }

    public static MK_MEDIA_INFO of(MemorySegment ptr) {
        return of(ptr, MK_MEDIA_INFO::new);
    }

    @Override
    protected void freeNative() {

    }

}