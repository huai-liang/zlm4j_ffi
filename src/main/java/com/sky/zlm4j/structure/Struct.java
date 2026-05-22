package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.function.Function;

/**
 * Native对象抽象基类
 * @param <T> 子类类型，用于链式调用
 */
public abstract class Struct<T extends Struct<T>> implements AutoCloseable {
    protected final MemorySegment ptr;
    protected final Arena arena;

    protected Struct(MemorySegment ptr, Arena arena) {
        this.ptr = ptr;
        this.arena = arena;
    }

    /**
     * 获取 MemorySegment 表示
     */
    public MemorySegment getPointer() {
        return ptr;
    }

    /**
     * 获取原始指针地址
     */
    public long getAddress() {
        return ptr.address();
    }

    /**
     * 检查对象是否有效
     */
    public boolean isValid() {
        return ptr != null && ptr != MemorySegment.NULL;
    }

    /**
     * 子类实现具体的 native 资源释放逻辑
     */
    protected abstract void freeNative();

    /**
     * 关闭并释放所有资源
     * 模板方法：先释放 native 资源，再关闭 arena
     */
    @Override
    public void close() {
        try {
            if (isValid()) {
                freeNative();  // 多态调用子类实现
            }
        } finally {
            if (arena != null && arena.scope().isAlive()) {
                arena.close();
            }
        }
    }

    /**
     * 工厂方法辅助函数
     */
    protected static <T extends Struct<T>> T of(MemorySegment segment,
                                                Function<MemorySegment, T> constructor) {
        return segment == null || segment.address() == 0 ? null : constructor.apply(segment);
    }

    // ==================== 比较和哈希 ====================
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Struct<?> that = (Struct<?>) obj;
        return ptr.equals(that.ptr);
    }

    @Override
    public int hashCode() {
        return Long.hashCode(ptr.address());
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{ptr=0x" + Long.toHexString(ptr.address()) + "}";
    }
}