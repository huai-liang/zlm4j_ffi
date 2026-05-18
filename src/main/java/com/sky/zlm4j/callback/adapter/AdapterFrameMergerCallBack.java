package com.sky.zlm4j.callback.adapter;

import com.sky.zlm4j.callback.IMKFrameMergerCallBack;
import com.sky.zlm4j.structure.MK_BUFFER;
import java.lang.foreign.MemorySegment;
public abstract class AdapterFrameMergerCallBack implements IMKFrameMergerCallBack {
    @Override
    public void invokeExact(MemorySegment user_data, long dts, long pts, MemorySegment buffer, int have_key_frame) {
        adapter(user_data,dts,pts,MK_BUFFER.of(pts),have_key_frame);
    }
    public abstract void adapter(MemorySegment user_data, long dts, long pts, MK_BUFFER buffer, int have_key_frame);
}
