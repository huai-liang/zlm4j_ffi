package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKPsDecoderFrameCallBack;
import com.sky.zlm4j.callback.IMKPsDecoderStreamCallBack;
import com.sky.zlm4j.core.ZLMediaKit;


import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * PS 流解析器
 * 用于解析 MPEG-PS (Program Stream) 格式的数据，提取出视频和音频帧
 * 需要编译时启用 ENABLE_RTPPROXY 选项
 */
public final class MK_PS_DECODER extends  Struct<MK_PS_DECODER>{
    private MK_PS_DECODER(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_PS_DECODER of(MemorySegment ptr) {
        return of(ptr, MK_PS_DECODER::new);
    }
    @Override
    protected void freeNative() {

    }
}