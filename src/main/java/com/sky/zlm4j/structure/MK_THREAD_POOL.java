package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_THREAD_POOL extends  Struct<MK_THREAD_POOL>{
    private MK_THREAD_POOL(long ptr) {
        super(ptr);
    }

    public static MK_THREAD_POOL of(MemorySegment ptr) {
        return of(ptr, MK_THREAD_POOL::new);
    }

    public static MK_THREAD_POOL of(long ptr) {
        return of(ptr, MK_THREAD_POOL::new);
    }

    /**
     * 创建线程池
     * @param name 线程池名称，方便调试
     * @param nThread 线程个数，0时为cpu个数
     * @param priority 线程优先级: 0=LOWEST, 1=LOW, 2=NORMAL, 3=HIGH, 4=HIGHEST
     * @return 线程池对象
     */
    public static MK_THREAD_POOL mk_thread_pool_create(String name, long nThread, int priority) {
        MemorySegment nameSegment = writeCString(SHARED_ARENA,name);
        MemorySegment result;
        try {
            result = (MemorySegment) ZLMediaKit.mk_thread_pool_create.invokeExact(nameSegment, nThread, priority);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 销毁线程池
     * @return 0:成功
     */
    public int mk_thread_pool_release() {
        try {
            return (int) mk_thread_pool_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
