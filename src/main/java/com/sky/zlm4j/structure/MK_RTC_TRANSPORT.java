package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * WebRTC 数据通道传输对象
 * 对应 WebRtcTransport 对象的 C 映射
 * 用于 WebRTC 数据通道的发送和接收
 */
public final class MK_RTC_TRANSPORT extends  Struct<MK_RTC_TRANSPORT>{
    private MK_RTC_TRANSPORT(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_RTC_TRANSPORT of(MemorySegment ptr) {
        return new MK_RTC_TRANSPORT(ptr);
    }
    @Override
    protected void freeNative() {

    }

}