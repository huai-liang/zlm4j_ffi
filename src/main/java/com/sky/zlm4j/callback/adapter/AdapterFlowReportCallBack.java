package com.sky.zlm4j.callback.adapter;

import com.sky.zlm4j.callback.IMKFlowReportCallBack;
import com.sky.zlm4j.structure.MK_MEDIA_INFO;
import com.sky.zlm4j.structure.MK_MEDIA_SOURCE;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.MemorySegment;

public abstract class AdapterFlowReportCallBack implements IMKFlowReportCallBack {
    @Override
    public void invokeExact(MemorySegment url_info, long total_bytes, long total_seconds, int is_player, MemorySegment sender) throws Throwable {
        adapter(MK_MEDIA_INFO.of(url_info),total_bytes,total_seconds,is_player,MK_SOCK_INFO.of(sender));
    }
    /**
     * 用户实现这个方法处理业务逻辑
     */
    public abstract void adapter(MK_MEDIA_INFO url_info, long total_bytes, long total_seconds, int is_player, MK_SOCK_INFO sender) throws Throwable;
}
