package com.sky.zlm4j.structure;



import com.sky.zlm4j.callback.IMKAsyncCallBack;
import com.sky.zlm4j.callback.IMKTimerCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_THREAD  extends  Struct<MK_THREAD>{
    private MK_THREAD(MemorySegment ptr) {
        super(ptr);
    }

    public static MK_THREAD of(MemorySegment ptr) {
        return of(ptr, MK_THREAD::new);
    }




}
