package com.sky.zlm4j.callback.adapter;

import com.sky.zlm4j.callback.IMKFrameOutCallBack;
import com.sky.zlm4j.structure.MK_FRAME;
import com.sky.zlm4j.structure.MK_MEDIA_SOURCE;

import java.lang.foreign.MemorySegment;

public abstract class AdapterFrameOutCallBack implements IMKFrameOutCallBack {
    @Override
    public void invokeExact(MemorySegment user_data, MemorySegment frame) throws Throwable {
         adapter(user_data,MK_FRAME.of(frame));
    }
    public abstract void adapter(MemorySegment user_data, MK_FRAME frame) throws Throwable;
}
