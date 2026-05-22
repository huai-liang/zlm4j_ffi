package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.function.Function;

import static com.sky.zlm4j.core.ZLMediaKit.mk_free;

/**
 * Native对象抽象基类
 * @param <T> 子类类型，用于链式调用
 */
public abstract class Struct<T extends Struct<T>> implements AutoCloseable {
    public static final MemorySegment NULL_PTR = MemorySegment.NULL;
    protected MemorySegment ptr;
    protected  Arena arena;
    protected Struct(MemorySegment ptr, Arena arena) {
        this.ptr = ptr;
        this.arena = arena;
    }

    public Struct() {
    }

    protected Struct(MemorySegment ptr) {
        this(ptr, null);
    }

    /**
     * 获取 MemorySegment 表示
     */
    public MemorySegment getPointer() {
        return ptr;
    }
    /**
     * 检查对象是否有效
     */
    public boolean isValid() {
        return ptr != null && !ptr.equals(NULL_PTR);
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

    protected void resetPointer(MemorySegment newPtr) {
        this.ptr = newPtr;
    }

    /**
     * 释放 C 层分配的内存
     */
    public void mk_free() {
        try {
            if (isValid()) {
                mk_free.invokeExact(ptr);
            }
        } catch (Throwable e) {
            throw new RuntimeException("[mk_free]: " + e.getMessage(), e);
        }finally {
            if (arena != null && arena.scope().isAlive()) {
                arena.close(); // 关闭 Arena，释放 Java 管理的内存
            }
        }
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