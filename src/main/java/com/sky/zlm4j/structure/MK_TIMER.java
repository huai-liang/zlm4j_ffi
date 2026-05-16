package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_TIMER {
    private final long ptr;

    private MK_TIMER(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_TIMER of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_TIMER(ptr.address());
    }

    public static MK_TIMER of(long ptr) {
        return ptr == 0 ? null : new MK_TIMER(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    /**
     * 销毁和取消定时器
     */
    public void release() throws Throwable {
        mk_timer_release.invokeExact(MemorySegment.ofAddress(ptr));
    }
}