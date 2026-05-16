package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_THREAD_POOL {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_THREAD_POOL(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_THREAD_POOL of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_THREAD_POOL(ptr.address());
    }

    public static MK_THREAD_POOL of(long ptr) {
        return ptr == 0 ? null : new MK_THREAD_POOL(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    /**
     * 创建线程池
     * @param name 线程池名称，方便调试
     * @param nThread 线程个数，0时为cpu个数
     * @param priority 线程优先级: 0=LOWEST, 1=LOW, 2=NORMAL, 3=HIGH, 4=HIGHEST
     * @return 线程池对象
     */
    public static MK_THREAD_POOL create(String name, long nThread, int priority) throws Throwable {
        MemorySegment nameSegment = SHARED_ARENA.allocateFrom(name);
        MemorySegment result = (MemorySegment) mk_thread_pool_create.invokeExact(nameSegment, nThread, priority);
        return of(result);
    }

    /**
     * 销毁线程池
     * @return 0:成功
     */
    public int release() throws Throwable {
        return (int) mk_thread_pool_release.invokeExact(MemorySegment.ofAddress(ptr));
    }
}
