package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_TIMER extends  Struct<MK_TIMER>{
    private MK_TIMER(long ptr) {
        super(ptr);
    }

    public static MK_TIMER of(MemorySegment ptr) {
        return of(ptr, MK_TIMER::new);
    }

    public static MK_TIMER of(long ptr) {
        return of(ptr, MK_TIMER::new);
    }

    /**
     * 销毁和取消定时器
     */
    public void mk_timer_release()  {
        try {
            mk_timer_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}